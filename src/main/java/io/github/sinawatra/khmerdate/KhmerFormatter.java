package io.github.sinawatra.khmerdate;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/** Pattern formatting for {@link KhmerDate}. */
final class KhmerFormatter {

  private static final String[] MOON_DAY_SYMBOLS = {
    "᧡", "᧢", "᧣", "᧤", "᧥", "᧦", "᧧", "᧨", "᧩", "᧪",
    "᧫", "᧬", "᧭", "᧮", "᧯", "᧱", "᧲", "᧳", "᧴", "᧵",
    "᧶", "᧷", "᧸", "᧹", "᧺", "᧻", "᧼", "᧽", "᧾", "᧿"
  };

  /** Group 1 is [escaped] text, group 2 a token. Longer tokens come first so that "Ms" wins over "M". */
  private static final Pattern TOKENS =
      Pattern.compile(
          "\\[([^\\]]+)\\]|(dsr|Dsr|dr|Dr|ds|Ds|as|br|cr|jr|Ms|ms|W|w|d|D|n|N|o|m|M|a|e|b|c|j)");

  private KhmerFormatter() {}

  static String format(KhmerDate date, String pattern) {
    if (pattern == null || pattern.isEmpty()) {
      return toKhmerNumeral(
          "ថ្ងៃ" + date.dayOfWeek().khmerName()
              + " " + date.day() + date.moonPhase().khmerName()
              + " ខែ" + date.month().khmerName()
              + " ឆ្នាំ" + date.animalYear().khmerName()
              + " " + date.sak().khmerName()
              + " ពុទ្ធសករាជ " + date.beYear());
    }
    return TOKENS
        .matcher(pattern)
        .replaceAll(
            match ->
                Matcher.quoteReplacement(
                    match.group(1) != null ? match.group(1) : value(date, match.group(2))));
  }

  private static String value(KhmerDate date, String token) {
    int solarDay = date.gregorian().getDayOfMonth();
    int solarYear = date.gregorian().getYear();
    return switch (token) {
      case "W" -> date.dayOfWeek().khmerName();
      case "w" -> date.dayOfWeek().abbreviation();
      case "d" -> toKhmerNumeral(date.day());
      case "D" -> toKhmerNumeral(twoDigits(date.day()));
      case "dr" -> String.valueOf(date.day());
      case "Dr" -> twoDigits(date.day());
      case "ds" -> toKhmerNumeral(solarDay);
      case "Ds" -> toKhmerNumeral(twoDigits(solarDay));
      case "dsr" -> String.valueOf(solarDay);
      case "Dsr" -> twoDigits(solarDay);
      case "n" -> date.moonPhase().abbreviation();
      case "N" -> date.moonPhase().khmerName();
      case "o" -> MOON_DAY_SYMBOLS[date.dayNumber()];
      case "m" -> date.month().khmerName();
      case "ms" -> date.month().abbreviation();
      case "M" -> solarMonth(date).khmerName();
      case "Ms" -> solarMonth(date).abbreviation();
      case "a" -> date.animalYear().khmerName();
      case "as" -> date.animalYear().emoji();
      case "e" -> date.sak().khmerName();
      case "b" -> toKhmerNumeral(date.beYear());
      case "br" -> String.valueOf(date.beYear());
      case "c" -> toKhmerNumeral(solarYear);
      case "cr" -> String.valueOf(solarYear);
      case "j" -> toKhmerNumeral(date.jsYear());
      case "jr" -> String.valueOf(date.jsYear());
      default -> throw new IllegalStateException("Unhandled token: " + token);
    };
  }

  private static SolarMonth solarMonth(KhmerDate date) {
    return SolarMonth.of(date.gregorian().getMonthValue() - 1);
  }

  private static String twoDigits(int number) {
    return number < 10 ? "0" + number : String.valueOf(number);
  }

  private static String toKhmerNumeral(int number) {
    return toKhmerNumeral(String.valueOf(number));
  }

  static String toKhmerNumeral(String text) {
    StringBuilder out = new StringBuilder(text.length());
    for (int i = 0; i < text.length(); i++) {
      char c = text.charAt(i);
      out.append(c >= '0' && c <= '9' ? (char) ('០' + (c - '0')) : c);
    }
    return out.toString();
  }
}
