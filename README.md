# Currency Converter

A simple Java application for converting between different currencies, demonstrating object-oriented programming principles and utility class design.

## Features

- Convert USD to other currencies (Euro, Japanese Yen)
- Convert Euro to USD
- Automatic rounding to two decimal places
- Enum-based conversion rate management
- Well-documented codebase with Javadoc comments

## Project Structure

```
CurrencyConverter/
├── src/
│   └── main/
│       └── java/
│           ├── CurrencyConverter.java          # Main entry point
│           ├── conversionRates/
│           │   ├── ConversionRates.java        # Enum storing conversion rates
│           │   ├── USDConversion.java          # USD conversion utilities
│           │   └── EuroConversion.java         # Euro conversion utilities
│           └── helpers/
│               └── RoundNumber.java            # Number rounding utility
└── README.md
```

## Requirements

- Java Development Kit (JDK) 8 or higher
- Any Java IDE (IntelliJ IDEA, Eclipse, VS Code with Java extensions)

## How to Run

### Using Command Line

```bash
# Compile the project
javac -d bin src/main/java/**/*.java

# Run the application
java -cp bin main.java.CurrencyConverter
```

### Using an IDE

1. Open the project in your IDE
2. Navigate to `CurrencyConverter.java`
3. Run the main method

## Usage Example

```java
// Convert USD to Euro
double euros = USDConversion.convertToEuro(100.0);
System.out.println("$100 = €" + euros);

// Convert Euro to USD
double dollars = EuroConversion.convertToUsd(85.0);
System.out.println("€85 = $" + dollars);
```

## Current Conversion Rates

| Currency | USD Rate |
|----------|----------|
| Euro (€) | 0.85 |
| Japanese Yen (¥) | 156.93 |

> **Note:** These rates are hard-coded for demonstration purposes. For production use, integrate with a live currency exchange API.

## Code Highlights

- **Enum Pattern**: Uses `ConversionRates` enum to store and manage conversion rates in a type-safe manner
- **Utility Classes**: Non-instantiable utility classes with private constructors
- **Precision Handling**: Uses `BigDecimal` for accurate rounding to avoid floating-point errors
- **Comprehensive Documentation**: All classes and methods include Javadoc comments

## Future Enhancements

- [ ] Add more currencies (GBP, CAD, AUD, etc.)
- [ ] Integrate with a live exchange rate API
- [ ] Add user input interface (Scanner or GUI)
- [ ] Implement bidirectional conversion for all currency pairs
- [ ] Add unit tests
- [ ] Handle invalid inputs and edge cases

## License

This project is for educational purposes.

## Author

Created as a learning project to demonstrate Java programming concepts.
