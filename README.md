# Advent of Code 2026 – Java Solutions

A Java application for organizing and running Advent of Code solutions. It uses Java 21, Maven, and Picocli for its command-line interface.

## Setup

1. Install [JDK 21 or later](https://adoptium.net/) and [Maven](https://maven.apache.org/install.html).
2. Verify both tools are available:

   ```bash
   java -version
   mvn -version
   ```

3. From the project root, create an input file for each day you want to run. Inputs use the `resources/days/<day>/input.txt` layout:

   ```text
   resources/days/0/input.txt
   resources/days/1/input.txt
   resources/days/2/input.txt
   ```
   Day 0 can be used for a test program to test the setup

   Input files in `resources/` are excluded from Git, so your Advent of Code inputs will not be committed.

The default input directory is `resources/days`. To use a different directory, create `config.properties` in the project root:

```properties
input.directory=/path/to/days
```

The configured directory should contain one numbered subdirectory per day, each with an `input.txt` file (for example, `/path/to/days/0/input.txt`).

## Build and run

From the project root, build the executable JAR:

```bash
mvn clean package
```

Run a solution from the project root:

```bash
java -jar target/AdventOfCode2026-1.0-SNAPSHOT.jar --day 0 --level ONE_STAR
```

The JAR is created at `target/AdventOfCode2026-1.0-SNAPSHOT.jar` and includes its runtime dependencies.

Options:

| Option | Description | Default |
| --- | --- | --- |
| `-d`, `--day` | Day number to run | `0` |
| `-l`, `--level` | Problem level: `ONE_STAR` or `TWO_STAR` | `ONE_STAR` |
| `-h`, `--help` | Show command-line help | |

Use `--help` to display the available options:

```bash
java -jar target/AdventOfCode2026-1.0-SNAPSHOT.jar --help
```

Currently, only day 0 at `ONE_STAR` is implemented.

To run tests, use:

```bash
mvn test
```
