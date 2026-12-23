package io.github.sinawatra.khmerdate;

/** Days of the week, Sunday first (unlike {@link java.time.DayOfWeek}). */
public enum KhmerDayOfWeek {
  SUNDAY("អាទិត្យ", "អា"),
  MONDAY("ចន្ទ", "ច"),
  TUESDAY("អង្គារ", "អ"),
  WEDNESDAY("ពុធ", "ព"),
  THURSDAY("ព្រហស្បតិ៍", "ព្រ"),
  FRIDAY("សុក្រ", "សុ"),
  SATURDAY("សៅរ៍", "ស");

  private static final KhmerDayOfWeek[] VALUES = values();

  private final String khmerName;
  private final String abbreviation;

  KhmerDayOfWeek(String khmerName, String abbreviation) {
    this.khmerName = khmerName;
    this.abbreviation = abbreviation;
  }

  /** Returns the constant for a zero-based index (the numeric value used by the TypeScript library). */
  public static KhmerDayOfWeek of(int index) {
    if (index < 0 || index >= VALUES.length) {
      throw new IllegalArgumentException(
          "Invalid KhmerDayOfWeek index: " + index + ". Must be between 0 and " + (VALUES.length - 1) + ".");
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
