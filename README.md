# Agentic Debugging Demo Applications

Small applications for demonstrating agentic debugging: an AI agent uses the IDE's real Java debugger (breakpoints, stepping, variables, expressions) to investigate a problem.

Each application contains problems on purpose. **Don't fix them**: the demos depend on them.

## Applications

| Module | What it is |
|---|---|
| [`java-debugging-demo`](java-debugging-demo/README.md) | Plain Java programs with a `main` method. No dependencies |
| [`spring-boot-debugging-demo`](spring-boot-debugging-demo/README.md) | Spring Boot application with REST endpoints, JPA (H2 in memory) and a browser page, port 8085 |

The scenarios and their prompts are in [SCENARIOS.md](SCENARIOS.md).

## Requirements

- JDK 21 or newer
- Maven 3.9 or newer (or the Maven support of your IDE)

## Build

From this folder:

```
mvn clean install
```

The first build downloads the Spring Boot dependencies.

## Import into Eclipse

**File → Import → Maven → Existing Maven Projects**, choose this folder, and select all three projects (the parent and both modules).
