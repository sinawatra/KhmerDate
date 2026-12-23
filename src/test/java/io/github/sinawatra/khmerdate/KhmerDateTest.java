package io.github.sinawatra.khmerdate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import org.junit.jupiter.api.Test;

class KhmerDateTest {

  @Test
  void convertsGregorianToKhmer() {
    KhmerDate date = KhmerDate.fromGregorian(2024, 5, 22);

    assertEquals(15, date.day());
    assertEquals(MoonPhase.WAXING, date.moonPhase());
    assertEquals(MonthIndex.PISAKH, date.month());
    assertEquals(2567, date.beYear());
    assertEquals(1386, date.jsYear());
    assertEquals(AnimalYear.RONG, date.animalYear());
    assertEquals(Sak.CHHA_SAK, date.sak());
    assertEquals(KhmerDayOfWeek.WEDNESDAY, date.dayOfWeek());
  }

  @Test
  void beYearChangesOnFirstWaningDayOfPisakhWithoutMovingAnimalYear() {
    KhmerDate midnight = KhmerDate.fromGregorian(2024, 5, 23);
    KhmerDate noon = KhmerDate.fromGregorian(2024, 5, 23, 12, 0, 0);

    assertEquals(2568, midnight.beYear());
    // The TypeScript original returns MASAGN / 1387 at exactly midnight.
    assertEquals(AnimalYear.RONG, midnight.animalYear());
    assertEquals(1386, midnight.jsYear());
    assertEquals(noon.animalYear(), midnight.animalYear());
  }

  @Test
  void animalYearChangesAtTheExactNewYearMoment() {
    assertEquals(LocalDateTime.of(2024, 4, 13, 22, 17), KhmerDate.getNewYear(2024));
    assertEquals(
        AnimalYear.THOS, KhmerDate.fromGregorian(2024, 4, 13, 22, 16, 59).animalYear());
    assertEquals(AnimalYear.RONG, KhmerDate.fromGregorian(2024, 4, 13, 22, 17, 0).animalYear());
  }

  @Test
  void roundTripsEveryDay() {
    LocalDate end = LocalDate.of(2027, 1, 1);
    for (LocalDate d = LocalDate.of(2023, 1, 1); d.isBefore(end); d = d.plusDays(1)) {
      KhmerDate khmer = KhmerDate.from(d);
      assertEquals(
          d, KhmerDate.toGregorian(khmer.day(), khmer.moonPhase(), khmer.month(), khmer.beYear()));
    }
  }

  @Test
  void formats() {
    KhmerDate date = KhmerDate.fromGregorian(2024, 5, 24);

    assertEquals("ថ្ងៃសុក្រ ២រោច ខែពិសាខ ឆ្នាំរោង ឆស័ក ពុទ្ធសករាជ ២៥៦៨", date.format());
    assertEquals("02រ/ពិ/2568 d ២៤ ឧស ២០២៤", date.format("Drn/ms/br [d] ds Ms c"));
  }

  @Test
  void rejectsInvalidInput() {
    assertThrows(DateTimeException.class, () -> KhmerDate.fromGregorian(2023, 2, 29));
    assertThrows(
        IllegalArgumentException.class,
        () -> KhmerDate.toGregorian(16, MoonPhase.WAXING, MonthIndex.PISAKH, 2568));
    assertThrows(
        IllegalArgumentException.class,
        () -> KhmerDate.toGregorian(1, MoonPhase.WAXING, MonthIndex.PISAKH, 1999));
    // BE 2568 has no leap month.
    assertThrows(
        IllegalArgumentException.class,
        () -> KhmerDate.toGregorian(1, MoonPhase.WAXING, MonthIndex.PATHAMASADH, 2568));
  }
}
