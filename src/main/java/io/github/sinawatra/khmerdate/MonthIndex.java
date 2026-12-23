package io.github.sinawatra.khmerdate;

/** Khmer lunar months. {@link #PATHAMASADH} and {@link #TUTIYASADH} replace {@link #ASADH} in leap-month years. */
public enum MonthIndex {
  MIGASIR("មិគសិរ", "មិ"),
  BOSS("បុស្ស", "បុ"),
  MEAK("មាឃ", "មា"),
  PHALKUN("ផល្គុន", "ផល"),
  CHEIT("ចេត្រ", "ចេ"),
  PISAKH("ពិសាខ", "ពិ"),
  JESTH("ជេស្ឋ", "ជេ"),
  ASADH("អាសាឍ", "អា"),
  SRAP("ស្រាពណ៍", "ស្រ"),
  PHATRABOT("ភទ្របទ", "ភ"),
  ASSOCH("អស្សុជ", "អ"),
  KADEUK("កត្ដិក", "ក"),
  PATHAMASADH("បឋមាសាឍ", "បឋ"),
  TUTIYASADH("ទុតិយាសាឍ", "ទុតិ");

  private static final MonthIndex[] VALUES = values();

  private final String khmerName;
  private final String abbreviation;

  MonthIndex(String khmerName, String abbreviation) {
    this.khmerName = khmerName;
    this.abbreviation = abbreviation;
  }

  /** Returns the constant for a zero-based index (the numeric value used by the TypeScript library). */
  public static MonthIndex of(int index) {
    if (index < 0 || index >= VALUES.length) {
      throw new IllegalArgumentException(
          "Invalid MonthIndex index: " + index + ". Must be between 0 and " + (VALUES.length - 1) + ".");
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
