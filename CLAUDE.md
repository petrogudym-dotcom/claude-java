# CLAUDE.md

This file provides guidance to Claude Code (claude.ai/code) when working with code in this repository.

## Project Purpose

This project (`claude-java`) is for testing and exploring Claude API features using Java. GitHub remote: `https://github.com/petrogudym-dotcom/claude-java.git`.

## Build & Test Commands

- **Build:** `mvn compile`
- **Test:** `mvn test`
- **Single test:** `mvn test -Dtest=ClassName#methodName`
- **Package:** `mvn package`

## Environment

- **Set java before running any programs in shell** run: init.sh

- **Java SDK:** OpenJDK 26 (configured in `.idea/misc.xml`); `pom.xml` targets release 17
- **Build system:** Maven (`pom.xml`)
- **Test framework:** JUnit Jupiter 5.11 (via `junit-bom`)

## Architecture

Minimal skeleton project. Entry point is `App.java` (`src/main/java/org/example/claude/`); the only test is `AppTest.java` (`src/test/java/org/example/claude/`).

To add Claude API support, include the Anthropic Java SDK in `pom.xml`:

```xml
<dependency>
    <groupId>com.anthropic</groupId>
    <artifactId>sdk</artifactId>
    <version><!-- latest --></version>
</dependency>
```
