# Calculator

A desktop calculator built with Java Swing. It shows the calculation above the result and works like the Windows standard calculator: operators are applied from left to right.

![Calculator](docs/screenshot.png)

![Java](https://img.shields.io/badge/Java-ED8B00?logo=openjdk&logoColor=white)
![Swing](https://img.shields.io/badge/Swing-5382A1)
![FlatLaf](https://img.shields.io/badge/FlatLaf-3E7CB1)
![JUnit](https://img.shields.io/badge/JUnit-25A162?logo=junit5&logoColor=white)
![NetBeans](https://img.shields.io/badge/Apache_NetBeans-1B6AC6?logo=apachenetbeanside&logoColor=white)
![License](https://img.shields.io/badge/License-MIT-yellow)

## What it does

- Add, subtract, multiply and divide
- Percent, square, square root, 1/x and plus or minus
- CE clears the number you are typing, C clears everything, backspace removes one digit
- Results are exact decimals, so 0.1 + 0.2 shows 0.3
- Dividing by zero or taking the square root of a negative number shows a message

## Run it

Download `Calculator-with-libs.zip` from [Releases](https://github.com/Dushmantha-Amarasinghe/jcalculator/releases), unzip it and run:

```
java -jar Calculator.jar
```

It needs Java 17 or newer.

## Build it

Clone the repository, open it in NetBeans and run. The maths is in `src/Calculator.java`, the window is in `src/Main.java` and the tests are in `test/CalculatorTest.java`.

## License

MIT, see [LICENSE](LICENSE).
