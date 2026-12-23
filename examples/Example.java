import io.github.sinawatra.khmerdate.KhmerDate;
import io.github.sinawatra.khmerdate.MonthIndex;
import io.github.sinawatra.khmerdate.MoonPhase;
import java.time.LocalDateTime;
import java.time.ZoneId;

public class Example {
  public static void main(String[] args) {
    // Gregorian -> Khmer
    KhmerDate today = KhmerDate.from(LocalDateTime.now(ZoneId.of("Asia/Phnom_Penh")));
    System.out.println(today.format());
    System.out.println(today.format("ថ្ងៃW ទីds ខែM ឆ្នាំc"));

    // Individual values
    KhmerDate date = KhmerDate.fromGregorian(2024, 5, 22);
    System.out.println(date.day() + " " + date.moonPhase() + " " + date.month());
    System.out.println(date.beYear() + " " + date.animalYear().khmerName());

    // Khmer -> Gregorian: 15 កើត ខែពិសាខ ព.ស. 2567
    System.out.println(KhmerDate.toGregorian(15, MoonPhase.WAXING, MonthIndex.PISAKH, 2567));

    // Khmer New Year
    System.out.println(KhmerDate.getNewYear(2027));
  }
}
