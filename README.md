# jdk17

Java 17 practice project to help prepare for the Java SE 17 Developer exam (1Z0-829).

## Packages

Main module: `me.medev`

- `me.medev.primitives` (primitives and wrappers)
- `me.medev.strings` (string manipulation)
- `me.medev.datetime` (Date/Time API)
- `me.medev.flow` (flow control)
- `me.medev.oop` (OOP, records, enums)
- `me.medev.exceptions` (exception handling)
- `me.medev.collections` (collections framework)
- `me.medev.streams` (streams and lambdas)
- `me.medev.concurrent` (threads and concurrency)
- `me.medev.io` (I/O, NIO.2, serialization)
- `me.medev.jdbc` (JDBC examples)
- `me.medev.i18n` (localization / resource bundles)

Additional JPMS examples under `src/modules/`:

- `com.example.api`, `com.example.provider`, `com.example.consumer`, `com.example.reflection`

## Requirements

- JDK 17
- Maven

## Run

```bash
mvn -q clean package
```

Run `me.medev.Main` from your IDE, or from the command line using your preferred JPMS/classpath setup.

## Notes

- Main entrypoint: `src/main/java/me/medev/Main.java`
- H2 is included for the JDBC demos.
