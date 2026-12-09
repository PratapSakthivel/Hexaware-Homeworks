# Set 3: Sales Analytics & SQL Reconciliation Note

- **Java vs MySQL:** Java Streams match MySQL `GROUP BY` totals when `NULL` prices are filtered out consistently (`WHERE price IS NOT NULL`).
- **When a Loop is Better:** Loops are preferable when early exit (`break`), checked exception propagation, or complex mutable cross-row state is required.
