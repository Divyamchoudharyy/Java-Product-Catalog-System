# Java Product Catalog & Management System

<p align="center">
  <img src="https://img.shields.io/badge/Java-17%2B-orange?style=for-the-badge&logo=openjdk&logoColor=white" alt="Java 17+">
  <img src="https://img.shields.io/badge/OOP-Object--Oriented-blue?style=for-the-badge" alt="Object-oriented design">
  <img src="https://img.shields.io/badge/Streams-Lambdas-green?style=for-the-badge" alt="Streams and lambdas">
  <img src="https://img.shields.io/badge/License-GPL--3.0-red?style=for-the-badge&logo=gnu" alt="GNU GPL v3">
</p>

A console-based Java application for managing a small product catalog. It supports food and drink products, customer reviews, calculated ratings, discount rules, product reports, filtering, sorting, and localized output.

**Author / Project Maintainer:** Divyam Choudhary  
**Language:** Java 17+  
**Application Type:** Console application  
**License:** GNU General Public License v3.0 (GPL-3.0)

---

## 1. Project Overview

The Product Catalog & Management System demonstrates how core object-oriented programming and modern Java features can be combined to build a small domain application.

The application stores products in memory and allows the user to:

- Create food and drink products with different product-specific rules.
- Add customer reviews with ratings from one to five stars.
- Calculate an aggregate product rating from its reviews.
- Calculate discounts using `BigDecimal` for monetary values.
- Print product and review reports.
- Filter and sort products with predicates, comparators, and the Stream API.
- Display prices, dates, labels, and review text using locale-specific resource bundles.

> **Scope:** This is a Java console demonstration. It does not currently use a database, web server, graphical interface, authentication system, or persistent storage. Product data is held in memory and is reset when the application exits.

## 2. Features

| Feature | Implementation |
|---|---|
| Product types | `Food` and `Drink` extend the sealed `Product` class. |
| Product validation | Positive IDs, non-empty names, non-negative prices, and non-null values are checked. |
| Reviews | Immutable `Review` records store a rating and comment. |
| Aggregate ratings | The Stream API calculates the average review rating and converts it to a `Rating`. |
| Food discount | The standard discount is available on the product's best-before date. |
| Drink discount | The standard discount is available during the configured evening happy-hour window. |
| Product reports | Product details and sorted customer reviews are printed to the console. |
| Filtering and sorting | `Predicate`, `Comparator`, lambdas, and streams are used to query products. |
| Localization | Resource bundles provide English, French, Malayalam, Russian, and Chinese text. |
| Error handling | `ProductManagerException` represents product lookup failures; invalid catalog operations are rejected. |

## 3. Java Concepts Demonstrated

### Object-Oriented Programming

- **Encapsulation:** Product fields are private and exposed through methods.
- **Inheritance:** `Food` and `Drink` inherit common product behaviour.
- **Abstraction:** `Product` defines shared product data and abstract rating behaviour.
- **Polymorphism:** The catalog manages different product subtypes through the `Product` abstraction.
- **Interfaces:** `Rateable<T>` defines the rating contract.

### Modern Java and APIs

- Sealed classes and pattern matching with `instanceof`.
- Records for immutable review data.
- Enums for product ratings.
- Generics and functional interfaces.
- Lambda expressions, method references, streams, predicates, and comparators.
- `BigDecimal` for monetary calculations.
- `LocalDate`, `LocalTime`, and `DateTimeFormatter` for date and time logic.
- `ResourceBundle`, `Locale`, `NumberFormat`, and `MessageFormat` for localization.
- Logging and custom checked exceptions.

## 4. Application Design

The code is separated into an application entry point and a data/domain layer:

```text
Java-Product-Catalog-System/
├── README.md
├── LICENSE
├── .gitignore
├── run.sh
├── run.bat
└── src/
    └── labs/
        └── pm/
            ├── app/
            │   └── Shop.java
            └── data/
                ├── Product.java
                ├── ProductManager.java
                ├── Food.java
                ├── Drink.java
                ├── ProductManagerException.java
                ├── Rateable.java
                ├── Rating.java
                ├── Review.java
                ├── resources.properties
                ├── resources_fr_FR.properties
                ├── resources_ml_IN.properties
                ├── resources_ru_RU.properties
                └── resources_zh_CN.properties
```

### Main classes

| Class | Responsibility |
|---|---|
| `Shop` | Entry point that creates sample products, adds reviews, prints reports, and demonstrates filtering and sorting. |
| `Product` | Sealed abstract base class containing product ID, name, price, rating, and standard discount behaviour. |
| `Food` | Stores a best-before date and applies its discount rule. |
| `Drink` | Applies a time-based happy-hour discount rule. |
| `ProductManager` | Creates products, stores reviews, calculates ratings, finds products, and generates reports. |
| `Review` | Immutable record containing a rating and review comment. |
| `Rating` | Enum representing unrated through five-star ratings. |
| `Rateable` | Generic interface defining rating operations and star conversion. |
| `ProductManagerException` | Checked exception used when a product lookup fails. |

## 5. Product and Rating Flow

```mermaid
flowchart TD
    A[Start Shop application] --> B[Create ProductManager]
    B --> C[Create Food or Drink]
    C --> D[Add product to in-memory catalog]
    D --> E[Add customer review]
    E --> F[Calculate average rating with Stream API]
    F --> G[Replace product with updated rating]
    G --> H[Print product report]
    H --> I[Filter and sort catalog]
    I --> J[Print discount totals]
    J --> K[End]
```

## 6. Discount Rules

The base `Product` class defines a standard discount rate of 10% and calculates the monetary amount with `BigDecimal`, rounded to two decimal places.

The subclasses apply eligibility rules:

- **Food:** the discount is returned when `bestBefore` equals the system's current date.
- **Drink:** the discount is returned after 17:30 and before 18:30 according to the system's local time.

The returned discount is an amount, not a modified selling price. The eligibility rules make the displayed discount totals dependent on the date and time when the application runs.

## 7. Localization

The `ProductManager` uses Java `ResourceBundle` files for report labels and review text, and locale-aware formatters for dates and currency.

Supported locale tags:

| Locale tag | Language / Region |
|---|---|
| `en-US` | English (United States) |
| `en-GB` | English (United Kingdom) |
| `en-IN` | English (India) |
| `fr-FR` | French (France) |
| `ml-IN` | Malayalam (India) |
| `ru-RU` | Russian (Russia) |
| `zh-CN` | Simplified Chinese (China) |

Unsupported locale tags fall back to `en-IN` formatting.

## 8. Requirements

- Java Development Kit (JDK) 17 or later.
- A terminal or Java IDE such as IntelliJ IDEA, Eclipse, or Visual Studio Code.

Check your installed Java version:

```bash
java -version
javac -version
```

## 9. Run the Application

### Windows

Open Command Prompt or PowerShell in the project directory and run:

```bat
run.bat
```

To choose another locale:

```bat
run.bat fr-FR
```

### macOS / Linux

Make the script executable once, then run it:

```bash
chmod +x run.sh
./run.sh
```

To choose another locale:

```bash
./run.sh ml-IN
```

The scripts compile the Java source files into `build/classes`, copy the localization resources to the classpath, and start `labs.pm.app.Shop`.

### Run from an IDE

Import or open the project folder, mark `src` as the source directory if your IDE does not detect it automatically, and run:

```text
labs.pm.app.Shop
```

The application uses English (United States) by default when launched without a locale argument.

## 10. Example Usage

The `Shop` entry point demonstrates a typical run:

1. Create food and drink products with unique IDs.
2. Add customer reviews to each product.
3. Calculate and assign each product's aggregate star rating.
4. Print product details and reviews.
5. Group and display discount totals by rating.
6. Filter products below a sample price threshold and sort them by rating.

Exact report text, currency symbols, dates, and discount totals vary by selected locale, system date, and local time.

## 11. Possible Future Enhancements

- Add automated unit tests for product creation, ratings, and discount boundaries.
- Persist products and reviews using a relational database.
- Add a menu-driven console interface for user input.
- Expose catalog operations through a REST API.
- Add inventory quantities, stock updates, and product search.
- Add order and customer management.

## 12. License

Distributed under the GNU General Public License v3.0. See [`LICENSE`](LICENSE) for the complete license text.
# Java-Product-Catalog-System
