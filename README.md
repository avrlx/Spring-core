# Spring Core

A small collection of Java examples for learning the fundamentals of the Spring Framework. The project demonstrates how Spring creates and configures objects (beans) from XML and how those beans can be wired together.

## What you'll learn

- Creating and retrieving beans with Spring's `ApplicationContext`
- Configuring beans and properties in XML
- Constructor and setter injection
- Referencing beans and injecting collections
- Autowiring
- Bean initialization and destruction lifecycle callbacks

## Project examples

Examples live under `src/main/java/com/springcore/`. Most topics have their own package, XML configuration, and `Test`/`test` class with a `main` method.

| Package | Example focus |
| --- | --- |
| `com.springcore` | Loading `config.xml` and retrieving `Student` beans |
| `com.springcore.ci` | Constructor injection |
| `com.springcore.refence` | References between beans |
| `com.springcore.collections` | Collection-valued properties |
| `com.springcore.auto.wire` | Autowiring |
| `com.springcore.lifeCycle` | Bean lifecycle callbacks |

> The package name `refence` is spelled that way in the source tree.

## Requirements

- JDK 26 (the Maven compiler release is set to 26)
- Apache Maven

The project uses Spring Core and Spring Context 7.0.9. Its Maven configuration also declares MySQL Connector/J and Jakarta Annotations.

## Build and test

From the repository root, run:

```bash
mvn clean package
```

This compiles the examples and runs the tests under `src/test/java`.

## Run the main example

```bash
mvn exec:java -Dexec.mainClass=com.springcore.App
```

The main example loads `config.xml` from the classpath and prints three configured `Student` beans. To try another topic, run its entry point instead, for example:

```bash
mvn exec:java -Dexec.mainClass=com.springcore.ci.Test
```

Each example uses its own Spring XML configuration; see the matching package for its configuration and entry-point class. Maven's Exec plugin is invoked by the command above and does not need to be added to the project configuration.

## Repository layout

```text
src/
├── main/java/
│   ├── config.xml                 # Configuration for com.springcore.App
│   └── com/springcore/
│       ├── App.java
│       ├── Student.java
│       ├── auto/wire/
│       ├── ci/
│       ├── collections/
│       ├── lifeCycle/
│       └── refence/
└── test/java/                     # Maven test sources

pom.xml                            # Maven project and dependency configuration
```
## Author

- **Aviral Singh** — [@avrlx](https://github.com/avrlx)

## License

Copyright © 2026 Aviral Singh (`avrlx`). All rights reserved.
