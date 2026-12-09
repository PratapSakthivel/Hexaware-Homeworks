package com.hexaware.order;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class OrderDao {
    public record OrderSummary(int orderId, String orderNumber, String status, double totalValue) {}

    private final String url;
    private final String user;
    private final String password;

    public OrderDao(String url, String user, String password) {
        this.url = url;
        this.user = user;
        this.password = password;
    }

    public Connection getConnection() throws SQLException {
        return DriverManager.getConnection(url, user, password);
    }

    public int createOrder(String orderNumber, int customerId, String status) throws SQLException {
        String sql = "INSERT INTO orders (order_number, customer_id, order_status) VALUES (?, ?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, orderNumber);
            ps.setInt(2, customerId);
            ps.setString(3, status);
            ps.executeUpdate();
            try (ResultSet keys = ps.getGeneratedKeys()) {
                return keys.next() ? keys.getInt(1) : -1;
            }
        }
    }

    public Optional<OrderSummary> findById(int orderId) throws SQLException {
        String sql = "SELECT order_id, order_number, order_status, total_order_value FROM vw_order_summary WHERE order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(new OrderSummary(
                        rs.getInt("order_id"),
                        rs.getString("order_number"),
                        rs.getString("order_status"),
                        rs.getDouble("total_order_value")
                    ));
                }
                return Optional.empty();
            }
        }
    }

    public boolean updateStatus(int orderId, String newStatus) throws SQLException {
        String sql = "UPDATE orders SET order_status = ? WHERE order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, newStatus);
            ps.setInt(2, orderId);
            return ps.executeUpdate() > 0;
        }
    }

    public boolean deleteOrder(int orderId) throws SQLException {
        String sql = "DELETE FROM orders WHERE order_id = ?";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, orderId);
            return ps.executeUpdate() > 0;
        }
    }

    public List<OrderSummary> listAllFromView() throws SQLException {
        List<OrderSummary> list = new ArrayList<>();
        String sql = "SELECT order_id, order_number, order_status, total_order_value FROM vw_order_summary";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(new OrderSummary(
                    rs.getInt("order_id"),
                    rs.getString("order_number"),
                    rs.getString("order_status"),
                    rs.getDouble("total_order_value")
                ));
            }
        }
        return list;
    }

    public String placeOrderViaProcedure(int customerId, int productId, int qty) throws SQLException {
        String call = "{CALL sp_place_order(?, ?, ?, ?)}";
        try (Connection conn = getConnection();
             CallableStatement cs = conn.prepareCall(call)) {
            cs.setInt(1, customerId);
            cs.setInt(2, productId);
            cs.setInt(3, qty);
            cs.registerOutParameter(4, Types.VARCHAR);
            cs.execute();
            return cs.getString(4);
        }
    }
}
