package io.github.sinawatra.khmerdate;

/** The ten-year Sak cycle. */
public enum Sak {
  SAMRIDHI_SAK("សំរឹទ្ធិស័ក"),
  AEK_SAK("ឯកស័ក"),
  TO_SAK("ទោស័ក"),
  TREI_SAK("ត្រីស័ក"),
  CHATTVA_SAK("ចត្វាស័ក"),
  PANCHA_SAK("បញ្ចស័ក"),
  CHHA_SAK("ឆស័ក"),
  SAPPA_SAK("សប្តស័ក"),
  ATTHA_SAK("អដ្ឋស័ក"),
  NAPPA_SAK("នព្វស័ក");

  private static final Sak[] VALUES = values();

  private final String khmerName;

  Sak(String khmerName) {
    this.khmerName = khmerName;
  }

  /** Returns the constant for a zero-based index (the numeric value used by the TypeScript library). */
  public static Sak of(int index) {
    if (index < 0 || index >= VALUES.length) {
      throw new IllegalArgumentException(
          "Invalid Sak index: " + index + ". Must be between 0 and " + (VALUES.length - 1) + ".");
    }
    return VALUES[index];
  }

  /** Full Khmer name. */
  public String khmerName() {
    return khmerName;
  }
}
