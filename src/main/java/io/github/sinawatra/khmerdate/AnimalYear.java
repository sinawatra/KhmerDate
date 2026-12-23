package io.github.sinawatra.khmerdate;

/** The twelve animal years. */
public enum AnimalYear {
  CHHUT("ជូត", "🐀"),
  CHLOV("ឆ្លូវ", "🐂"),
  KHAL("ខាល", "🐅"),
  THOS("ថោះ", "🐇"),
  RONG("រោង", "🐉"),
  MASAGN("ម្សាញ់", "🐍"),
  MOMEE("មមី", "🐎"),
  MOMAE("មមែ", "🐐"),
  VOK("វក", "🐒"),
  ROKA("រកា", "🐓"),
  CHO("ច", "🐕"),
  KOR("កុរ", "🐖");

  private static final AnimalYear[] VALUES = values();

  private final String khmerName;
  private final String emoji;

  AnimalYear(String khmerName, String emoji) {
    this.khmerName = khmerName;
    this.emoji = emoji;
  }

  /** Returns the constant for a zero-based index (the numeric value used by the TypeScript library). */
  public static AnimalYear of(int index) {
    if (index < 0 || index >= VALUES.length) {
      throw new IllegalArgumentException(
          "Invalid AnimalYear index: " + index + ". Must be between 0 and " + (VALUES.length - 1) + ".");
    }
    return VALUES[index];
  }

  /** Full Khmer name. */
  public String khmerName() {
    return khmerName;
  }

  /** Emoji for the animal. */
  public String emoji() {
    return emoji;
  }
}
