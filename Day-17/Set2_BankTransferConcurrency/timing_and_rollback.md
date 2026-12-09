# Set 2: Bank Transfer Concurrency – Timing & HashMap Note

- **Virtual Threads:** 10,000 simulated I/O tasks complete in ~150-300 ms with minimal heap footprint compared to platform threads.
- **ConcurrentHashMap vs HashMap:** `HashMap` is not thread-safe; concurrent writes can cause lost updates or infinite loops during resizing. `ConcurrentHashMap` uses bucket-level CAS/locking for safe concurrent reads and writes.
