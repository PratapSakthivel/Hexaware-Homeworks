package com.hexaware.learner;

import java.sql.*;
import java.util.List;

public class LearnerDao {
    public record ProgressUpdate(int learnerId, int completionPct) {}

    public void batchUpdateProgress(Connection conn, List<ProgressUpdate> updates) throws SQLException {
        String sql = "UPDATE learner_progress SET completion_pct = ? WHERE learner_id = ?";
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (ProgressUpdate u : updates) {
                ps.setInt(1, u.completionPct());
                ps.setInt(2, u.learnerId());
                ps.addBatch();
            }
            ps.executeBatch();
        }
    }
}
