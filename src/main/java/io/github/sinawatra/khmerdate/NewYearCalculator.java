package io.github.sinawatra.khmerdate;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/** Khmer New Year (Moha Songkran) and Lerng Sak calculation, by Jolak Sakaraj year. */
final class NewYearCalculator {

  /**
   * @param newYear exact moment of Moha Songkran, when the animal year changes
   * @param lerngSak midnight of Lerng Sak, the last New Year day, when the JS year and Sak change
   */
  record NewYear(LocalDateTime newYear, LocalDateTime lerngSak) {}

  /** Position of the sun: {@code reasey} zodiac signs, {@code angsar} degrees, {@code libda} minutes. */
  private record Sun(int angsar, int libda) {}

  /** Officially announced moments that differ from the calculation. */
  private static final Map<Integer, LocalDateTime> ANNOUNCED =
      Map.of(
          1879, LocalDateTime.of(1879, 4, 12, 11, 36),
          1897, LocalDateTime.of(1897, 4, 13, 2, 0),
          2011, LocalDateTime.of(2011, 4, 14, 13, 12),
          2012, LocalDateTime.of(2012, 4, 14, 19, 11),
          2013, LocalDateTime.of(2013, 4, 14, 2, 12),
          2014, LocalDateTime.of(2014, 4, 14, 8, 7),
          2015, LocalDateTime.of(2015, 4, 14, 14, 2),
          2024, LocalDateTime.of(2024, 4, 13, 22, 17));

  private static final int SIGN = 30 * 60; // libda in one reasey
  private static final int[] CHHAYA_MULTIPLICITY = {35, 32, 27, 22, 13, 5};
  private static final int[] CHHAYA = {0, 35, 67, 94, 116, 129};

  private static final Map<Integer, NewYear> CACHE = new ConcurrentHashMap<>();

  private NewYearCalculator() {}

  static NewYear forYear(int ceYear) {
    return CACHE.computeIfAbsent(ceYear, NewYearCalculator::calculate);
  }

  private static NewYear calculate(int ceYear) {
    int jsYear = ceYear - 638;
    Sun[] suns = newYearSuns(jsYear);
    int newYearDays = suns[0].angsar() == 0 ? 4 : 3;

    LocalDateTime newYear = ANNOUNCED.get(ceYear);
    if (newYear == null) {
      newYear = calculatedDate(ceYear, jsYear, newYearDays).atStartOfDay().plusMinutes(minuteOfDay(suns));
    }
    LocalDateTime lerngSak = newYear.toLocalDate().plusDays(newYearDays - 1).atStartOfDay();
    return new NewYear(newYear, lerngSak);
  }

  private static LocalDate calculatedDate(int ceYear, int jsYear, int newYearDays) {
    long bodithey = bodithey(jsYear);
    if (isLeapMonth(jsYear - 1) && isLeapDay(jsYear - 1)) {
      bodithey = (bodithey + 1) % 30;
    }
    // Lunar date of Lerng Sak, in days since the start of Cheit.
    long lerngSakDay = bodithey >= 6 ? bodithey - 1 : 29 + bodithey;

    LocalDate epoch = LocalDate.of(ceYear, 4, 17);
    LunarConverter.LunarDay lunarEpoch = LunarConverter.toLunarDay(epoch);
    int epochDay =
        (lunarEpoch.month().ordinal() - MonthIndex.CHEIT.ordinal()) * 29 + lunarEpoch.dayNumber();

    return epoch.minusDays(epochDay - lerngSakDay + newYearDays - 1);
  }

  private static int minuteOfDay(Sun[] suns) {
    for (Sun sun : suns) {
      if (sun.angsar() == 0) {
        return (24 * 60 - sun.libda() * 24) % (24 * 60);
      }
    }
    return 0;
  }

  private static Sun[] newYearSuns(int jsYear) {
    int firstSotin = has366Days(jsYear - 1) ? 363 : 362;
    Sun[] suns = new Sun[4];
    for (int i = 0; i < suns.length; i++) {
      suns[i] = sun(jsYear, firstSotin + i);
    }
    return suns;
  }

  private static Sun sun(int jsYear, int sotin) {
    int r2 = 800 * sotin + (int) kromthupul(jsYear - 1);
    int r3 = r2 % 24350;
    int average = SIGN * (r2 / 24350) + 60 * (r3 / 811) + (r3 % 811) / 14 - 3;

    int leftOver = average - (SIGN * 2 + 60 * 20);
    if (leftOver < 0) {
      leftOver += SIGN * 12;
    }

    int kaen = leftOver / SIGN;
    int rest;
    if (kaen <= 2) {
      rest = kaen; // as in the original; not reached for the sotins around New Year
    } else if (kaen <= 5) {
      rest = SIGN * 6 - leftOver;
    } else if (kaen <= 8) {
      rest = leftOver - SIGN * 6;
    } else {
      rest = SIGN * 12 - leftOver;
    }

    // Half signs (khan) and the remainder within the half sign.
    int khan = rest / (SIGN / 2);
    int pouichalip = rest % (SIGN / 2);
    int phol =
        khan <= 5 ? pouichalip * CHHAYA_MULTIPLICITY[khan] / 900 + CHHAYA[khan] : 134;

    int inauguration = kaen <= 5 ? average - phol : average + phol;
    return new Sun(inauguration % SIGN / 60, inauguration % 60);
  }

  private static long aharkun(int jsYear) {
    return Math.floorDiv(jsYear * 292207L + 373, 800L) + 1;
  }

  private static long avoman(int jsYear) {
    return (aharkun(jsYear) * 11 + 650) % 692;
  }

  private static long kromthupul(int jsYear) {
    return 800 - (292207L * jsYear + 373) % 800;
  }

  private static long bodithey(int jsYear) {
    long aharkun = aharkun(jsYear);
    return (aharkun + Math.floorDiv(11 * aharkun + 650, 692L)) % 30;
  }

  private static boolean has366Days(int jsYear) {
    return kromthupul(jsYear) <= 207;
  }

  private static boolean isLeapMonth(int jsYear) {
    long bodithey = bodithey(jsYear);
    long next = bodithey(jsYear + 1);
    if (bodithey == 24 && next == 6) {
      return true;
    }
    if (bodithey == 25 && next == 5) {
      return false;
    }
    return bodithey > 24 || bodithey < 6;
  }

  private static boolean isLeapDay(int jsYear) {
    long avoman = avoman(jsYear);
    if (avoman == 0 && avoman(jsYear - 1) == 137) {
      return true;
    }
    if (has366Days(jsYear)) {
      return avoman < 127;
    }
    if (avoman == 137 && avoman(jsYear + 1) == 0) {
      return false;
    }
    return avoman < 138;
  }
}
