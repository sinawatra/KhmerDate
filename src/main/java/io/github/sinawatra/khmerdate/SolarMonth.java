package io.github.sinawatra.khmerdate;

/** Gregorian months in Khmer, January first. */
public enum SolarMonth {
  JANUARY("មករា", "មក"),
  FEBRUARY("កុម្ភៈ", "កម"),
  MARCH("មីនា", "មន"),
  APRIL("មេសា", "មស"),
  MAY("ឧសភា", "ឧស"),
  JUNE("មិថុនា", "មថ"),
  JULY("កក្កដា", "កដ"),
  AUGUST("សីហា", "សហ"),
  SEPTEMBER("កញ្ញា", "កញ"),
  OCTOBER("តុលា", "តល"),
  NOVEMBER("វិច្ឆិកា", "វក"),
  DECEMBER("ធ្នូ", "ធន");

  private static final SolarMonth[] VALUES = values();

  private final String khmerName;
  private final String abbreviation;

  SolarMonth(String khmerName, String abbreviation) {
    this.khmerName = khmerName;
    this.abbreviation = abbreviation;
  }

  /** Returns the constant for a zero-based index (the numeric value used by the TypeScript library). */
  public static SolarMonth of(int index) {
    if (index < 0 || index >= VALUES.length) {
      throw new IllegalArgumentException(
          "Invalid SolarMonth index: " + index + ". Must be between 0 and " + (VALUES.length - 1) + ".");
    }
    return VALUES[index];
  }

  /** Full Khmer name. */
  public String khmerName() {
    return khmerName;
  }

  /** Abbreviated Khmer name. */
  public String abbreviation() {
    return abbreviation;
  }
}
