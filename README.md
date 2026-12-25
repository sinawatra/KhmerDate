<p align="center">
  <img src="assets/logo.svg" alt="KhmerDate logo" width="160">
</p>

# KhmerDate

Khmer lunar calendar for Java: convert dates between Gregorian and Khmer, format them in Khmer, and find Khmer New Year.

ប្រតិទិនចន្ទគតិខ្មែរសម្រាប់ Java៖ បម្លែងកាលបរិច្ឆេទរវាងសុរិយគតិ និងចន្ទគតិ បង្ហាញជាអក្សរខ្មែរ និងរកថ្ងៃចូលឆ្នាំខ្មែរ។

**[English](#english) · [ភាសាខ្មែរ](#khmer)**

<a id="english"></a>

## English

### Install

Java 17 or later. No other dependencies.

Maven:

```xml
<dependency>
  <groupId>io.github.sinawatra</groupId>
  <artifactId>khmerdate</artifactId>
  <version>2.0.0</version>
</dependency>
```

Gradle:

```groovy
implementation 'io.github.sinawatra:khmerdate:2.0.0'
```

### Quick start

```java
import io.github.sinawatra.khmerdate.*;

KhmerDate date = KhmerDate.fromGregorian(2024, 5, 24);

System.out.println(date.format());
// ថ្ងៃសុក្រ ២រោច ខែពិសាខ ឆ្នាំរោង ឆស័ក ពុទ្ធសករាជ ២៥៦៨
```

### Gregorian to Khmer

```java
import java.time.*;

KhmerDate.fromGregorian(2024, 5, 24);
KhmerDate.fromGregorian(2024, 4, 13, 22, 17, 0);   // with a time
KhmerDate.from(LocalDate.now());
KhmerDate.from(LocalDateTime.now(ZoneId.of("Asia/Phnom_Penh")));
```

The time matters only on New Year's Day, when the animal year changes at the exact moment of Moha Songkran.

### Read single values

```java
date.day();                      // 2
date.moonPhase().khmerName();    // រោច
date.month().khmerName();        // ពិសាខ
date.beYear();                   // 2568
date.jsYear();                   // 1386
date.animalYear().khmerName();   // រោង
date.animalYear().emoji();       // 🐉
date.sak().khmerName();          // ឆស័ក
date.dayOfWeek().khmerName();    // សុក្រ
```

### Khmer to Gregorian

```java
// 15 កើត ខែពិសាខ ព.ស. 2567
KhmerDate.toGregorian(15, MoonPhase.WAXING, MonthIndex.PISAKH, 2567);   // 2024-05-22
```

It throws `IllegalArgumentException` if the date does not exist, for example a leap month in a regular year.

### Khmer New Year

```java
KhmerDate.getNewYear(2027);   // 2027-04-14T16:48
```

### Custom format

```java
date.format("ថ្ងៃW dN ខែm ព.ស. b");   // ថ្ងៃសុក្រ ២រោច ខែពិសាខ ព.ស. ២៥៦៨
date.format("ថ្ងៃទី ds ខែM ឆ្នាំc");     // ថ្ងៃទី ២៤ ខែឧសភា ឆ្នាំ២០២៤
date.format("[Date:] dr/br");         // Date: 2/2568
```

Put Latin text in `[brackets]` so that its letters are not read as tokens. The [token table](#tokens) lists them all.

<a id="khmer"></a>

## ភាសាខ្មែរ

### ដំឡើង

ត្រូវការ Java 17 ឡើងទៅ។ មិនត្រូវការបណ្ណាល័យផ្សេងទៀតទេ។

Maven៖

```xml
<dependency>
  <groupId>io.github.sinawatra</groupId>
  <artifactId>khmerdate</artifactId>
  <version>2.0.0</version>
</dependency>
```

Gradle៖

```groovy
implementation 'io.github.sinawatra:khmerdate:2.0.0'
```

### ចាប់ផ្តើមប្រើ

```java
import io.github.sinawatra.khmerdate.*;

KhmerDate date = KhmerDate.fromGregorian(2024, 5, 24);

System.out.println(date.format());
// ថ្ងៃសុក្រ ២រោច ខែពិសាខ ឆ្នាំរោង ឆស័ក ពុទ្ធសករាជ ២៥៦៨
```

### បម្លែងពីសុរិយគតិទៅចន្ទគតិ

```java
import java.time.*;

KhmerDate.fromGregorian(2024, 5, 24);
KhmerDate.fromGregorian(2024, 4, 13, 22, 17, 0);   // មានម៉ោង
KhmerDate.from(LocalDate.now());                   // ថ្ងៃនេះ
KhmerDate.from(LocalDateTime.now(ZoneId.of("Asia/Phnom_Penh")));
```

ម៉ោងមានសារៈសំខាន់តែនៅថ្ងៃចូលឆ្នាំប៉ុណ្ណោះ ព្រោះឆ្នាំសត្វប្តូរនៅវេលាមហាសង្ក្រាន្តចូលមកដល់។

### យកតម្លៃនីមួយៗ

| កូដ | លទ្ធផល | អត្ថន័យ |
| --- | --- | --- |
| `date.day()` | 2 | ថ្ងៃចន្ទគតិ |
| `date.moonPhase().khmerName()` | រោច | កើត ឬ រោច |
| `date.month().khmerName()` | ពិសាខ | ខែចន្ទគតិ |
| `date.beYear()` | 2568 | ពុទ្ធសករាជ |
| `date.jsYear()` | 1386 | ចុល្លសករាជ |
| `date.animalYear().khmerName()` | រោង | ឆ្នាំសត្វ |
| `date.sak().khmerName()` | ឆស័ក | ស័ក |
| `date.dayOfWeek().khmerName()` | សុក្រ | ថ្ងៃនៃសប្តាហ៍ |

### បម្លែងពីចន្ទគតិទៅសុរិយគតិ

```java
// ១៥កើត ខែពិសាខ ព.ស. ២៥៦៧
KhmerDate.toGregorian(15, MoonPhase.WAXING, MonthIndex.PISAKH, 2567);   // 2024-05-22
```

`MoonPhase.WAXING` គឺ កើត ហើយ `MoonPhase.WANING` គឺ រោច។ បើកាលបរិច្ឆេទនោះមិនមាន វានឹងបង្ហាញកំហុស `IllegalArgumentException`។

### ថ្ងៃចូលឆ្នាំខ្មែរ

```java
KhmerDate.getNewYear(2027);   // 2027-04-14T16:48
```

### កំណត់ទម្រង់ដោយខ្លួនឯង

```java
date.format("ថ្ងៃW dN ខែm ព.ស. b");   // ថ្ងៃសុក្រ ២រោច ខែពិសាខ ព.ស. ២៥៦៨
date.format("ថ្ងៃទី ds ខែM ឆ្នាំc");     // ថ្ងៃទី ២៤ ខែឧសភា ឆ្នាំ២០២៤
date.format("[Date:] dr/br");         // Date: 2/2568
```

សូមដាក់អក្សរឡាតាំងក្នុង `[ ]` ដើម្បីកុំឱ្យវាត្រូវបានប្តូរ។ សូមមើលតារាងខាងក្រោម។

<a id="tokens"></a>

## Format tokens / តារាងទម្រង់

Results are for 24 May 2024. / លទ្ធផលសម្រាប់ថ្ងៃទី ២៤ ខែឧសភា ឆ្នាំ២០២៤។

| Token | Result | Meaning | អត្ថន័យ |
| --- | --- | --- | --- |
| `W` | សុក្រ | Weekday | ថ្ងៃនៃសប្តាហ៍ |
| `w` | សុ | Weekday, short | ថ្ងៃនៃសប្តាហ៍ (អក្សរកាត់) |
| `d` | ២ | Lunar day | ថ្ងៃចន្ទគតិ |
| `D` | ០២ | Lunar day, two digits | ថ្ងៃចន្ទគតិ ២ខ្ទង់ |
| `N` | រោច | Moon phase | កើត ឬ រោច |
| `n` | រ | Moon phase, short | កើត ឬ រោច (អក្សរកាត់) |
| `o` | ᧲ | Moon day symbol | និមិត្តសញ្ញាថ្ងៃចន្ទគតិ |
| `m` | ពិសាខ | Lunar month | ខែចន្ទគតិ |
| `ms` | ពិ | Lunar month, short | ខែចន្ទគតិ (អក្សរកាត់) |
| `a` | រោង | Animal year | ឆ្នាំសត្វ |
| `as` | 🐉 | Animal year emoji | រូបសញ្ញាឆ្នាំសត្វ |
| `e` | ឆស័ក | Sak | ស័ក |
| `b` | ២៥៦៨ | Buddhist Era year | ពុទ្ធសករាជ |
| `j` | ១៣៨៦ | Jolak Sakaraj year | ចុល្លសករាជ |
| `ds` | ២៤ | Gregorian day | ថ្ងៃសុរិយគតិ |
| `Ds` | ២៤ | Gregorian day, two digits | ថ្ងៃសុរិយគតិ ២ខ្ទង់ |
| `M` | ឧសភា | Gregorian month | ខែសុរិយគតិ |
| `Ms` | ឧស | Gregorian month, short | ខែសុរិយគតិ (អក្សរកាត់) |
| `c` | ២០២៤ | Gregorian year | គ្រិស្តសករាជ |

Numbers use Khmer digits. For Latin digits, add `r`: `dr` `Dr` `dsr` `Dsr` `br` `cr` `jr`.

លេខបង្ហាញជាលេខខ្មែរ។ បើចង់បានលេខឡាតាំង សូមថែម `r`៖ `dr` `Dr` `dsr` `Dsr` `br` `cr` `jr`។

## More

- Complete example: [examples/Example.java](examples/Example.java)
- API reference: [javadoc.io](https://javadoc.io/doc/io.github.sinawatra/khmerdate)
- Build from source: `mvn install`

### Coming from the TypeScript library

This is a port of MomentKH 2.0.0.

| TypeScript | Java |
| --- | --- |
| `fromGregorian(y, m, d, h, mi, s)` | `KhmerDate.fromGregorian(...)` |
| `fromDate(date)` | `KhmerDate.from(LocalDate)` / `from(LocalDateTime)` |
| `fromKhmer(...)`, `toDate(...)` | `KhmerDate.toGregorian(...)`, returns `LocalDate` |
| `getNewYear(year)` | `KhmerDate.getNewYear(year)`, returns `LocalDateTime` |
| `format(result, pattern)` | `date.format(pattern)` |
| `constants` | `khmerName()`, `abbreviation()`, `emoji()` on the enums |

One result differs. At exactly 00:00:00 on 1 រោច ខែពិសាខ (for example 2024-05-23), the TypeScript
version returns the animal year, Sak and JS year one too high; one second later it returns the right
ones. The Java version returns the right ones all day.

## License

MIT. Ported from [momentkh](https://github.com/ThyrithSor/momentkh), copyright (c) 2018 ThyrithSor; see [LICENSE](LICENSE).
