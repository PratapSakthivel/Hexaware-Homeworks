# Set 1: Payment File Ingestion – Exception Hierarchy & Anti-Pattern Fixes

## 1. Exception Hierarchy
`PaymentException` -> `ValidationException` -> `InvalidAmountException`, plus `ReconciliationException`.
Catch blocks are ordered from most specific (`InvalidAmountException`) to most general (`PaymentException`).

## 2. Anti-Patterns Removed
1. **Swallowed Exception:** Never leave `catch (Exception e) {}` empty; always log or wrap with context.
2. **Catching Broad `Exception`:** Catching `Exception` masks `NullPointerException` or `IOException`; catch specific domain exceptions.
