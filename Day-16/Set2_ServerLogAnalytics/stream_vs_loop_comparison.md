# Set 2: Server Log Analytics – Stream vs Loop & Parallel Stream Note

- **Readability:** Streams express declarative pipelines (`filter -> map -> collect`) without mutable accumulator boilerplate.
- **Debugging:** Loops are easier to step through with breakpoints; streams require `.peek()` or intermediate variables.
- **Parallel Streams (100,000 lines):** `parallelStream()` splits work across `ForkJoinPool.commonPool()`, which speeds up CPU-bound filtering/aggregation on large datasets, though thread-pool overhead makes it slower for small (<10k) lists.
