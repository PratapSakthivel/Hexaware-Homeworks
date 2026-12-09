# Set 1: Order Service Persistence – SQL Injection & Rollback Evidence

- **SQL Injection Demo:** String concatenation `"SELECT * FROM orders WHERE order_number = '" + input + "'"` allows `' OR '1'='1` to bypass filters.
- **Prevention:** `PreparedStatement` binds parameters safely as typed values, preventing query structure alteration.
- **Rollback:** `sp_place_order` throws `SQLSTATE '45000'` when stock is insufficient and rolls back the transaction cleanly.
