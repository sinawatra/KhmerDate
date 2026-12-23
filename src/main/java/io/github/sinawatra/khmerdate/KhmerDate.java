package io.github.sinawatra.khmerdate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

/**
 * A Khmer lunar date together with the Gregorian date-time it was converted from, and the entry point
 * for conversions. Java port of the MomentKH 2.0.0 TypeScript library.
 *
 * <p>All methods are thread-safe. Dates are local calendar dates, with no time zone attached; to
 * convert "now", use {@code LocalDateTime.now(ZoneId.of("Asia/Phnom_Penh"))}.
 *
 * <pre>{@code
 * KhmerDate date = KhmerDate.fromGregorian(2024, 4, 14);
 * date.format();                  // full Khmer date
 * date.format("dN ថ្ងៃW ខែm");    // custom pattern
 * KhmerDate.getNewYear(2024);      // 2024-04-13T22:17
 * }</pre>
 *
 * @param gregorian the Gregorian date-time that was converted
 * @param day lunar day within the moon phase, 1-15
 * @param moonPhase waxing (កើត) or waning (រោច)
 * @param month lunar month
 * @param beYear Buddhist Era year (ពុទ្ធសករាជ)
 * @param jsYear Jolak Sakaraj year (ចុល្លសករាជ)
 * @param animalYear animal year
 * @param sak position in the ten-year Sak cycle
 * @param dayOfWeek day of the week
 */
public record KhmerDate(
    LocalDateTime gregorian,
    int day,
    MoonPhase moonPhase,
    MonthIndex month,
    int beYear,
    int jsYear,
    AnimalYear animalYear,
    Sak sak,
    KhmerDayOfWeek dayOfWeek) {

  /** Converts a Gregorian date at midnight. */
  public static KhmerDate fromGregorian(int year, int month, int day) {
    return from(LocalDate.of(year, month, day));
  }

  /**
   * Converts a Gregorian date-time. The time matters only on New Year's Day, when the animal year
   * changes at the exact moment of Moha Songkran.
   *
   * @throws java.time.DateTimeException if any value is out of range
   */
  public static KhmerDate fromGregorian(
      int year, int month, int day, int hour, int minute, int second) {
    return from(LocalDateTime.of(year, month, day, hour, minute, second));
  }

  /** Converts a Gregorian date at midnight. */
  public static KhmerDate from(LocalDate date) {
    return from(date.atStartOfDay());
  }

  /** Converts a Gregorian date-time. */
  public static KhmerDate from(LocalDateTime dateTime) {
    return LunarConverter.toKhmer(Objects.requireNonNull(dateTime, "dateTime"));
  }

  /**
   * Converts a Khmer lunar date to a Gregorian date.
   *
   * @param day lunar day within the moon phase, 1-15
   * @param beYear Buddhist Era year, 2000-3000
   * @throws IllegalArgumentException if a value is out of range, or the date does not exist (for
   *     example a leap month in a regular year)
   */
  public static LocalDate toGregorian(int day, MoonPhase phase, MonthIndex month, int beYear) {
    Objects.requireNonNull(phase, "phase");
    Objects.requireNonNull(month, "month");
    if (day < 1 || day > 15) {
      throw new IllegalArgumentException(
          "Invalid day: " + day + ". Lunar day must be between 1 and 15.");
    }
    if (beYear < 2000 || beYear > 3000) {
      throw new IllegalArgumentException(
          "Invalid beYear: " + beYear + ". beYear must be between 2000 and 3000.");
    }
    return LunarConverter.toGregorian(day, phase, month, beYear);
  }

  /** Returns the moment of Khmer New Year (Moha Songkran) in a Gregorian year. */
  public static LocalDateTime getNewYear(int ceYear) {
    return NewYearCalculator.forYear(ceYear).newYear();
  }

  /** Zero-based day within the lunar month, 0-29. */
  public int dayNumber() {
    return moonPhase == MoonPhase.WAXING ? day - 1 : 15 + day - 1;
  }

  /** Formats with the default Khmer format. */
  public String format() {
    return KhmerFormatter.format(this, null);
  }

  /**
   * Formats with a custom pattern. Text in {@code [brackets]} is copied as is.
   *
   * <pre>
   * W / w      weekday, full / short        d / D      lunar day, plain / two digits
   * N / n      moon phase, full / short     ds / Ds    Gregorian day, plain / two digits
   * m / ms     lunar month, full / short    M / Ms     Gregorian month, full / short
   * a / as     animal year, name / emoji    e          Sak
   * b, c, j    BE, Gregorian, JS year       o          moon day symbol
   * </pre>
   *
   * Numbers use Khmer digits; add {@code r} for Latin ones: {@code dr Dr dsr Dsr br cr jr}.
   */
  public String format(String pattern) {
    return KhmerFormatter.format(this, pattern);
  }

  @Override
  public String toString() {
    return day + moonPhase.khmerName() + " ខែ" + month.khmerName() + " ព.ស." + beYear;
  }
}
