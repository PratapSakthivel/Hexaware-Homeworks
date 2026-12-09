# Set 3: Learner Progress Service – Connection Pool Design Note

- **Batch Updates:** `addBatch()` + `executeBatch()` reduces network round-trips from 500 to 1 (or a few packets), yielding >10x throughput.
- **Connection Pool (HikariCP):** Instead of opening/closing TCP/TLS handshakes per DAO call, a pool maintains warm reusable connections, dramatically lowering latency and preventing DB connection exhaustion.
