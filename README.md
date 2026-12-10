# Java Programs 🇮🇳

A collection of **60+ small Java programs** for learning, organised topic-wise from absolute basics to advanced concepts. Every program is self-contained, heavily commented, and ready to compile and run.

![Build](https://github.com/nirbhaygiri/Java-programs/actions/workflows/build.yml/badge.svg)

## 📂 Repository Structure

| # | Folder | Topic |
|---|--------|-------|
| 01 | `01.Basics` | Variables, I/O, if-else, switch, simple calculations |
| 02 | `02.Loops` | for / while loops, series, tables |
| 03 | `03.Methods` | Functions — parameter passing, return values |
| 04 | `04.Arrays` | Searching, sorting, array operations |
| 05 | `05.Strings` | String manipulation and classic string problems |
| 06 | `06.OOP` | Classes, constructors, inheritance, polymorphism, interfaces |
| 07 | `07.Exceptions` | try/catch/finally, multiple catches, custom exceptions |
| 08 | `08.Collections` | ArrayList, HashSet, HashMap, Collections utility |
| 09 | `09.Recursion` | Recursive factorial, fibonacci, Tower of Hanoi |
| 10 | `10.Patterns` | Star and number pattern printing |
| 11 | `11.FileIO` | Reading and writing files |
| 12 | `12.LambdaStreams` | Lambda expressions and the Stream API |
| 13 | `13.Generics` | Generic classes and generic methods |
| 14 | `14.Threading` | Threads — start, run, join |

> **Note:** All classes live in the *default package*, so compile **one folder at a time** (see below).

## 🛠 Requirements

- JDK 8 or newer (tested up to JDK 25)

## 🚀 How to Compile and Run

**Option 1 — inside the folder (simplest):**

```bash
cd 01.Basics
javac EvenOddCheck.java
java EvenOddCheck
```

**Option 2 — from the repository root:**

```bash
javac 01.Basics/EvenOddCheck.java
java -cp 01.Basics EvenOddCheck
```

**Compile a whole folder at once:**

```bash
mkdir -p out
javac -d out/01.Basics 01.Basics/*.java
java -cp out/01.Basics Factorial
```

`.class` files are ignored by git — compile freely.

## 📖 Program Index

### 01.Basics
| Program | Description |
|---------|-------------|
| `EvenOddCheck` | Check whether a number is even or odd |
| `Factorial` | Factorial with negative-input validation |
| `PalindromeNumberCheck` | Check if a number reads the same backwards |
| `SimpleInterestCalculator` | Simple interest (P×R×T/100) with formatted output |
| `Sum` | Add two numbers |
| `Switch` | Day of the week using `switch` (with `default`) |

### 02.Loops
| Program | Description |
|---------|-------------|
| `Factorial` | Factorial using a `for` loop |
| `Fibonacci` | Fibonacci series |
| `PrintNumbers` | Print 1 to N |
| `ReverseNumber` | Reverse the digits of a number |
| `SumNatural` | Sum of first N natural numbers |
| `Table` | Multiplication table |

### 03.Methods
| Program | Description |
|---------|-------------|
| `CalculatorMethods` | add / subtract / multiply / divide (with exception handling) |
| `EvenOddCheck` | Even/odd check as a method |
| `FibonacciSeries` | Fibonacci via a method |
| `FactorialUsingMethod` | Factorial via a method |
| `MaximumOfThreeNumbers` | Largest of three numbers |
| `PalindromeNumber` | Palindrome check returning `boolean` |
| `PrimeNumberCheck` | Prime number check |
| `ReverseNumberMethod` | Reverse a number via a method |
| `StudentResult` | Total, percentage and grade calculation |

### 04.Arrays
| Program | Description |
|---------|-------------|
| `BubbleSort` | Bubble sort |
| `SelectionSort` | Selection sort |
| `InsertionSort` | Insertion sort |
| `BinarySearch` | Binary search on a sorted array |
| `LinearSearch` | Linear search |
| `CheckSorted` | Check if an array is sorted |
| `EvenOddCount` | Count even and odd elements |
| `MergeArrays` | Merge two arrays |
| `ReverseArray` | Reverse an array in place |
| `SecondLargest` | Second largest element (with edge-case handling) |

### 05.Strings
| Program | Description |
|---------|-------------|
| `AnagramCheck` | Check whether two strings are anagrams |
| `CharFrequency` | Count frequency of each character |
| `PalindromeString` | Phrase palindrome (ignores spaces/punctuation) |
| `RemoveDuplicates` | Remove duplicate characters |
| `ReverseString` | Reverse a string |
| `VowelConsonantCount` | Count vowels and consonants |
| `WordCount` | Count words in a sentence |

### 06.OOP
| Program | Description |
|---------|-------------|
| `ConstructorDemo` | Default vs parameterized constructors |
| `EncapsulationDemo` | Private fields, getters/setters, validation |
| `InheritanceDemo` | `extends`, `super`, method inheritance |
| `PolymorphismDemo` | Method overriding **and** overloading |
| `InterfaceDemo` | Interfaces — `Shape` implemented by `Circle` and `Rectangle` |

### 07.Exceptions
| Program | Description |
|---------|-------------|
| `TryCatchDemo` | try / catch / finally |
| `MultipleCatchDemo` | Catching different exception types |
| `CustomExceptionDemo` | Creating and throwing your own exception |

### 08.Collections
| Program | Description |
|---------|-------------|
| `ArrayListDemo` | Add, remove, get, iterate |
| `HashSetDemo` | Uniqueness of sets |
| `HashMapDemo` | Word-frequency counting |
| `CollectionsDemo` | `Collections.sort`, `reverse`, `max`, `min` |

### 09.Recursion
| Program | Description |
|---------|-------------|
| `FactorialRecursion` | Recursive factorial |
| `FibonacciRecursion` | Recursive fibonacci |
| `TowerOfHanoi` | Classic Tower of Hanoi puzzle |

### 10.Patterns
| Program | Description |
|---------|-------------|
| `StarPatterns` | Right triangle, pyramid, inverted triangle |
| `NumberPatterns` | Floyd's triangle, number pyramid |

### 11.FileIO
| Program | Description |
|---------|-------------|
| `FileReadWriteDemo` | Write and read a file with try-with-resources |

### 12.LambdaStreams
| Program | Description |
|---------|-------------|
| `LambdaDemo` | Lambda expressions and functional interfaces |
| `StreamDemo` | `filter`, `map`, `sorted`, `collect` |

### 13.Generics
| Program | Description |
|---------|-------------|
| `GenericsDemo` | Generic class `Box<T>` and a generic method |

### 14.Threading
| Program | Description |
|---------|-------------|
| `ThreadDemo` | Creating threads, `start`, `join`, `sleep` |

## ✅ Code Quality

- **CI on every push** — GitHub Actions compiles all folders and runs smoke tests, so a broken file can never reach `main`.
- Consistent naming: file name = class name, PascalCase everywhere.
- Input validation and exception handling in programs that take user input.
- Edge cases handled (negative numbers, divide-by-zero, empty/duplicate arrays).

## 🗺 Roadmap

- [ ] Matrix operations (addition, multiplication, transpose)
- [ ] More algorithms: quick sort, merge sort, stack & queue problems
- [ ] JDBC database connectivity
- [ ] Swing / JavaFX GUI programs
- [ ] Unit tests with JUnit
- [ ] Design patterns (Singleton, Factory, Observer)

## 🤝 Contributing

Pull requests are welcome! Please keep programs **small, commented, and single-topic**, and make sure CI stays green.

## 📄 License

Released under the [MIT License](LICENSE).
