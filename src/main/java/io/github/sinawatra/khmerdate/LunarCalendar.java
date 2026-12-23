package io.github.sinawatra.khmerdate;

/** Leap-year rules and month lengths of the Khmer lunar calendar, by Buddhist Era year. */
final class LunarCalendar {

  enum LeapType {
    REGULAR(354),
    /** អធិកមាស: Asadh is replaced by two 30-day months. */
    LEAP_MONTH(384),
    /** ចន្ទ្រាធិមាស: Jesth has 30 days instead of 29. */
    LEAP_DAY(355);

    final int daysInYear;

    LeapType(int daysInYear) {
      this.daysInYear = daysInYear;
    }
  }

  private LunarCalendar() {}

  private static long aharkun(int beYear) {
    return Math.floorDiv(beYear * 292207L + 499, 800L) + 4;
  }

  private static long kromthupul(int beYear) {
    return 800 - (beYear * 292207L + 499) % 800;
  }

  private static long avoman(int beYear) {
    return (aharkun(beYear) * 11 + 25) % 692;
  }

  private static long bodithey(int beYear) {
    long aharkun = aharkun(beYear);
    return (Math.floorDiv(aharkun * 11 + 25, 692L) + aharkun + 29) % 30;
  }

  private static boolean isLeapDayByCalculation(int beYear) {
    long avoman = avoman(beYear);
    if (avoman == 0 && avoman(beYear - 1) == 137) {
      return true;
    }
    if (kromthupul(beYear) <= 207) { // solar leap year
      return avoman < 127;
    }
    if (avoman == 137 && avoman(beYear + 1) == 0) {
      return false;
    }
    return avoman < 138;
  }

  private static boolean isLeapMonth(int beYear) {
    long bodithey = bodithey(beYear);
    long next = bodithey(beYear + 1);
    if (bodithey == 25 && next == 5) {
      return false;
    }
    return (bodithey == 24 && next == 6) || bodithey >= 25 || bodithey < 6;
  }

  static LeapType leapType(int beYear) {
    if (isLeapMonth(beYear)) {
      return LeapType.LEAP_MONTH;
    }
    if (isLeapDayByCalculation(beYear)) {
      return LeapType.LEAP_DAY;
    }
    // A leap day that falls in a leap-month year is deferred to the next year without a leap month.
    for (int previous = beYear - 1; isLeapMonth(previous); previous--) {
      if (isLeapDayByCalculation(previous)) {
        return LeapType.LEAP_DAY;
      }
    }
    return LeapType.REGULAR;
  }

  static int daysInYear(int beYear) {
    return leapType(beYear).daysInYear;
  }

  static int daysInMonth(MonthIndex month, int beYear) {
    return switch (month) {
      case JESTH -> leapType(beYear) == LeapType.LEAP_DAY ? 30 : 29;
      case PATHAMASADH, TUTIYASADH -> leapType(beYear) == LeapType.LEAP_MONTH ? 30 : 0;
      default -> month.ordinal() % 2 == 0 ? 29 : 30;
    };
  }

  static MonthIndex nextMonth(MonthIndex month, int beYear) {
    return switch (month) {
      case JESTH ->
          leapType(beYear) == LeapType.LEAP_MONTH ? MonthIndex.PATHAMASADH : MonthIndex.ASADH;
      case KADEUK -> MonthIndex.MIGASIR;
      case PATHAMASADH -> MonthIndex.TUTIYASADH;
      case TUTIYASADH -> MonthIndex.SRAP;
      default -> MonthIndex.of(month.ordinal() + 1);
    };
  }
}
