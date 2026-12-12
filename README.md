# Calculator Unit Tests

Unit tests for the supplied Calculator JAR using Java 21, JUnit 5, and Maven. The suite covers all 16 public calculator method signatures, including overloaded methods.

## Project setup

1. Open the project in IntelliJ IDEA as a Maven project using `pom.xml`.
2. Select JDK 21 or later. The project compiles with `release 21`.
3. Check that the supplied JAR is at `lib/calculator-1.0.jar`, the path configured in `pom.xml`.
4. Reload the Maven project. Maven resolves JUnit Jupiter 5.14.5 and runs the tests with Surefire 3.6.1.

To run the tests from a terminal, run the commands below from the directory containing `pom.xml`. In IntelliJ IDEA, you can also run the Maven `test` goal from the Maven tool window.

## Running the tests

| Command | Test selection |
|---|---|
| `mvn test` | Runs the full suite by default. |
| `mvn clean test -Pall` | Runs all 94 cases after cleaning previous build output. |
| `mvn test -Psmoke` | Runs the 7 cases tagged `smoke` in `SumLongTest`. |
| `mvn test -Pregression` | Runs the 88 cases tagged `arithmetic`, `trigonometry`, or `negative`. |

The Maven profiles use Surefire to filter tests by their JUnit tags.

## Test structure

- Each calculator method signature has a dedicated test class in `src/test/java/calculator/tests`.
- `BaseTest` creates a fresh calculator in `@BeforeEach`. The setup and teardown hooks log `START` and `END` with the current thread name.
- Parameterized test data lives in `src/test/resources/cases`. `@CsvFileSource` loads the CSV rows, and `@ParameterizedTest(name = "...")` gives each invocation a readable name, such as `[1] 2 + 3 = 5`.
- Edge cases cover division by zero for `long` and `double`, square roots of negative inputs, and results at `Long.MIN_VALUE` and `Long.MAX_VALUE`.
- Floating-point and trigonometric assertions include messages with the operation and input values.

## Parallel execution

`src/test/resources/junit-platform.properties` enables concurrent execution and limits the JUnit worker pool to four threads. The logs show `worker-1` through `worker-4`. In the sequential and parallel comparison runs, the same 20 assertions failed with matching expected and actual values.

![Parallel execution showing four JUnit worker threads](screenshots/parallel-results.jpg)

## Test results

| Profile | Cases | Passed | Failed |
|---|---:|---:|---:|
| `smoke` | 7 | 7 | 0 |
| `regression` | 88 | 68 | 20 |
| `all` | 94 | 74 | 20 |

The `all` and `regression` runs report `BUILD FAILURE` because assertions expose known discrepancies in the supplied calculator. For example, `sqrt(-9.0)` returns `3.0` while the test expects `NaN`. Both runs reported zero test execution errors.

### Full suite

`mvn clean test -Pall`

![Full test suite results](screenshots/all-results.jpg)

### Smoke tests

`mvn test -Psmoke`

![Smoke profile results](screenshots/smoke-results.jpg)

### Regression tests

`mvn test -Pregression`

![Regression profile results](screenshots/regression-results.jpg)