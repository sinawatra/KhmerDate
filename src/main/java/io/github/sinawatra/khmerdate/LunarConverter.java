package io.github.sinawatra.khmerdate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Conversion between Gregorian and Khmer lunar dates. */
final class LunarConverter {

  /** Lunar month and zero-based day within it (0-29), without any year information. */
  record LunarDay(MonthIndex month, int dayNumber) {}

  /** 1 January 1900 was 1 កើត ខែបុស្ស. */
  private static final LocalDate EPOCH = LocalDate.of(1900, 1, 1);

  private static final int FIRST_WANING_DAY = 15;

  private static final Map<Integer, LocalDate> BE_YEAR_START_CACHE = new ConcurrentHashMap<>();

  private LunarConverter() {}

  static KhmerDate toKhmer(LocalDateTime dateTime) {
    LocalDate date = dateTime.toLocalDate();
    int year = date.getYear();
    LunarDay lunar = toLunarDay(date);

    boolean newBeYear = !date.isBefore(beYearStart(year));
    int beYear = newBeYear ? year + 544 : year + 543;
    int jsYear = beYear - 1182;
    int animalYear = Math.floorMod(beYear + 4, 12);

    // The animal year and JS year change at New Year, a few weeks before the BE year they are
    // derived from. In that gap they have to be moved on by one.
    //
    // Deviation from the TypeScript original: it also applies this at exactly 00:00:00 on the day
    // the BE year changes ("<=" instead of "<"), which counts the change twice.
    if (!newBeYear) {
      NewYearCalculator.NewYear newYear = NewYearCalculator.forYear(year);
      if (!dateTime.isBefore(newYear.newYear())) {
        animalYear = (animalYear + 1) % 12;
      }
      if (!dateTime.isBefore(newYear.lerngSak())) {
        jsYear++;
      }
    }

    boolean waxing = lunar.dayNumber() < FIRST_WANING_DAY;
    return new KhmerDate(
        dateTime,
        waxing ? lunar.dayNumber() + 1 : lunar.dayNumber() - FIRST_WANING_DAY + 1,
        waxing ? MoonPhase.WAXING : MoonPhase.WANING,
        lunar.month(),
        beYear,
        jsYear,
        AnimalYear.of(animalYear),
        Sak.of(Math.floorMod(jsYear, 10)),
        KhmerDayOfWeek.of(date.getDayOfWeek().getValue() % 7));
  }

  static LunarDay toLunarDay(LocalDate date) {
    LocalDate cursor = EPOCH;
    MonthIndex month = MonthIndex.BOSS;
    long remaining = ChronoUnit.DAYS.between(EPOCH, date);

    // Move by whole Khmer years.
    if (remaining > 0) {
      while (true) {
        int days = LunarCalendar.daysInYear(approximateBeYear(cursor) + 1);
        if (remaining <= days) {
          break;
        }
        remaining -= days;
        cursor = cursor.plusDays(days);
      }
    } else {
      while (remaining < 0) {
        int days = LunarCalendar.daysInYear(approximateBeYear(cursor));
        remaining += days;
        cursor = cursor.minusDays(days);
      }
    }

    // Move by whole Khmer months.
    while (remaining > 0) {
      int beYear = approximateBeYear(cursor);
      int days = LunarCalendar.daysInMonth(month, beYear);
      if (remaining <= days) {
        break;
      }
      remaining -= days;
      cursor = cursor.plusDays(days);
      month = LunarCalendar.nextMonth(month, beYear);
    }

    int dayNumber = (int) remaining;
    int beYear = approximateBeYear(date);
    int days = LunarCalendar.daysInMonth(month, beYear);
    if (dayNumber >= days) {
      dayNumber %= days;
      month = LunarCalendar.nextMonth(month, beYear);
    }
    return new LunarDay(month, dayNumber);
  }

  static LocalDate toGregorian(int day, MoonPhase phase, MonthIndex month, int beYear) {
    int dayNumber = phase == MoonPhase.WAXING ? day - 1 : FIRST_WANING_DAY + day - 1;

    // A BE year runs from 1 រោច ពិសាខ in one Gregorian year to 15 កើត ពិសាខ in the next.
    LocalDate start = beYearStart(beYear - 544);
    LocalDate end = beYearStart(beYear - 543);
    for (LocalDate date = start; date.isBefore(end); date = date.plusDays(1)) {
      LunarDay lunar = toLunarDay(date);
      if (lunar.month() == month && lunar.dayNumber() == dayNumber) {
        return date;
      }
    }
    throw new IllegalArgumentException(
        "No Gregorian date for Khmer date: "
            + day + phase.khmerName() + " ខែ" + month.khmerName() + " ព.ស." + beYear);
  }

  /** The day the Buddhist Era year changes in the given Gregorian year: 1 រោច ខែពិសាខ. */
  static LocalDate beYearStart(int year) {
    return BE_YEAR_START_CACHE.computeIfAbsent(year, LunarConverter::findBeYearStart);
  }

  private static LocalDate findBeYearStart(int year) {
    LocalDate end = LocalDate.of(year, 7, 1);
    for (LocalDate date = LocalDate.of(year, 4, 1); date.isBefore(end); date = date.plusDays(1)) {
      LunarDay lunar = toLunarDay(date);
      if (lunar.month() == MonthIndex.PISAKH && lunar.dayNumber() == FIRST_WANING_DAY) {
        return date;
      }
    }
    return LocalDate.of(year, 4, 15);
  }

  private static int approximateBeYear(LocalDate date) {
    return date.getMonthValue() <= 4 ? date.getYear() + 543 : date.getYear() + 544;
  }
}
