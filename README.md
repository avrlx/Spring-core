# Spring Core

A collection of Java practice programs and examples covering core concepts of the **Spring Framework**, including Inversion of Control (IoC), Dependency Injection (DI), and Bean lifecycle management.

## Concepts Covered

- **IoC Container:** `BeanFactory` and `ApplicationContext`
- **Dependency Injection (DI):** Constructor Injection, Setter Injection, and Field Injection (`@Autowired`)
- **Configuration Approaches:**
  - XML-based configuration (`applicationContext.xml`)
  - Annotation-based configuration (`@Component`, `@Service`, `@Repository`, `@Controller`)
  - Java-based configuration (`@Configuration`, `@Bean`, `@ComponentScan`)
- **Bean Scopes & Lifecycle:** Singleton, Prototype, `@PostConstruct`, and `@PreDestroy`
- **Spring Expression Language (SpEL) & Property Injection:** `@Value` and `.properties` files

## Tech Stack

- **Language:** Java (JDK 17+)
- **Framework:** Spring Core (`spring-context`)
- **Build Tool:** Maven

## Project Structure

```text
Spring-core/
├── src/
│   └── main/
│       ├── java/
│       │   └── com/avrlx/springcore/   # Beans, configs, and main runner classes
│       └── resources/
│           └── applicationContext.xml  # XML bean definitions (if applicable)
└── pom.xml                             # Maven dependencies and build configuration
```
