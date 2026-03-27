# Workspace Mandates & Engineering Standards

This document defines the foundational principles and coding standards for this project. All contributions must strictly adhere to these guidelines.

## 1. Core Principles
- **SOLID**: Follow all five principles (Single Responsibility, Open/Closed, Liskov Substitution, Interface Segregation, Dependency Inversion).
- **SRP (Single Responsibility Principle)**: Each class, module, or function must have one, and only one, reason to change.
- **DRY (Don't Repeat Yourself)**: Eliminate redundancy. Abstract common logic into reusable components without over-engineering.
- **Interface-First**: Design by contract. Define interfaces or abstract classes before implementation to ensure loose coupling and testability.

## 2. Code Quality & Design
- **Avoid STUPID Code**: 
  - **S**ingleton (avoid global state)
  - **T**ight Coupling
  - **U**ntestability
  - **P**remature Optimization
  - **I**ndescriptive Naming
  - **D**uplication
- **Surgical Updates**: Keep changes focused. Do not refactor unrelated code unless explicitly requested.
- **Idiomatic Kotlin**: Use Kotlin-specific features (extension functions, null safety, data classes) when appropriate for the IntelliJ Platform.

## 3. Documentation & Language
- **Language**: All code (variables, classes, methods), commits, and documentation must be in **English**.
- **No Comments**: Strictly avoid comments. Code must be self-documenting. 
- **Exception Rule**: Comments are only allowed to explain "Why" when the logic is intentionally unconventional or addresses a specific platform quirk that is not immediately obvious. Never describe "What" or "How".
- **Meaningful Naming**: Use intention-revealing names for all symbols to eliminate the need for explanations.

## 4. IntelliJ Platform Specifics
- **API Stability**: Prefer stable APIs over `@ApiStatus.Internal`.
- **Thread Safety**: Always ensure UI operations are on the EDT (Event Dispatch Thread) and background tasks are off-thread.
- **Resource Management**: Properly dispose of listeners, inlays, and other resources to prevent memory leaks.

## 5. Testing
- **Mandatory Validation**: Every feature or bug fix must include corresponding tests (Unit or Integration).
- **Red-Green-Refactor**: When fixing bugs, reproduce the failure with a test first.
