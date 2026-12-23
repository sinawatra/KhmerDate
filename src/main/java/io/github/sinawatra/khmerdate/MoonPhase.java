package io.github.sinawatra.khmerdate;

/** Half of the lunar month. */
public enum MoonPhase {
  WAXING("កើត", "ក"),
  WANING("រោច", "រ");

  private static final MoonPhase[] VALUES = values();

  private final String khmerName;
  private final String abbreviation;

  MoonPhase(String khmerName, String abbreviation) {
    this.khmerName = khmerName;
    this.abbreviation = abbreviation;
  }

  /** Returns the constant for a zero-based index (the numeric value used by the TypeScript library). */
  public static MoonPhase of(int index) {
    if (index < 0 || index >= VALUES.length) {
      throw new IllegalArgumentException(
          "Invalid MoonPhase index: " + index + ". Must be between 0 and " + (VALUES.length - 1) + ".");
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
