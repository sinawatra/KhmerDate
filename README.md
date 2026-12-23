# KhmerDate

Khmer lunar calendar conversion. Java 17+, no runtime dependencies. Port of MomentKH 2.0.0 (TypeScript).

## Build

```bash
mvn install
```

This runs the tests, creates `target/khmerdate-2.0.0.jar` and installs it in your local Maven repository.

## Use

```xml
<dependency>
  <groupId>io.github.sinawatra</groupId>
  <artifactId>khmerdate</artifactId>
  <version>2.0.0</version>
</dependency>
```

See [examples/Example.java](examples/Example.java). To run it:

```bash
java -cp target/khmerdate-2.0.0.jar examples/Example.java
```

| TypeScript | Java |
| --- | --- |
| `fromGregorian(y, m, d, h, mi, s)` | `KhmerDate.fromGregorian(...)` |
| `fromDate(date)` | `KhmerDate.from(LocalDate)` / `from(LocalDateTime)` |
| `fromKhmer(...)`, `toDate(...)` | `KhmerDate.toGregorian(...)`, returns `LocalDate` |
| `getNewYear(year)` | `KhmerDate.getNewYear(year)`, returns `LocalDateTime` |
| `format(result, pattern)` | `date.format(pattern)` |
| `constants` | `khmerName()`, `abbreviation()`, `emoji()` on the enums |

Format tokens are documented on `KhmerDate.format`.

## Difference from the original

At exactly 00:00:00 on 1 រោច ខែពិសាខ (for example 2024-05-23), the TypeScript version returns the
animal year, Sak and JS year one too high; one second later it returns the right ones. The Java
version returns the right ones all day.

## License

MIT. Ported from [momentkh](https://github.com/ThyrithSor/momentkh), copyright (c) 2018 ThyrithSor; see [LICENSE](LICENSE).
