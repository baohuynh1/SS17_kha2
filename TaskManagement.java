import java.sql.*;
public class TaskManagement {

    private Connection getConnection() throws SQLException {
        return DBConnection.getConnection();
    }

    // 1. Thêm công việc

    public void addTask(String taskName, String status) {
        String sql = "CALL add_task(?::text, ?::text)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, taskName);
            ps.setString(2, status);
            ps.execute();
            System.out.println("✅ Thêm công việc thành công!");

        } catch (SQLException e) {
            System.out.println("❌ Lỗi thêm task: " + e.getMessage());
        }
    }

    // 2. Liệt kê

    public void listTasks() {
        String sql = "SELECT * FROM list_tasks()";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            printHeader();
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                printRow(rs.getInt("id"),
                        rs.getString("task_name"),
                        rs.getString("status"));
            }
            if (!hasData) System.out.println("  (Chưa có công việc nào)");
            printLine();

        } catch (SQLException e) {
            System.out.println("❌ Lỗi liệt kê: " + e.getMessage());
        }
    }

    // 3. Cập nhật trạng thái

    public void updateTaskStatus(int taskId, String status) {
        String sql = "CALL update_task_status(?, ?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, taskId);
            ps.setString(2, status);
            ps.execute();
            System.out.println("✅ Cập nhật trạng thái thành công!");

        } catch (SQLException e) {
            System.out.println("❌ Lỗi cập nhật: " + e.getMessage());
        }
    }

    // 4. Xóa công việc

    public void deleteTask(int taskId) {
        String sql = "CALL delete_task(?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, taskId);
            ps.execute();
            System.out.println("✅ Xóa công việc thành công!");

        } catch (SQLException e) {
            System.out.println("❌ Lỗi xóa: " + e.getMessage());
        }
    }


    // 5. Tìm kiếm

    public void searchTaskByName(String taskName) {
        String sql = "SELECT * FROM search_task_by_name(?)";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, taskName);
            ResultSet rs = ps.executeQuery();

            printHeader();
            boolean hasData = false;
            while (rs.next()) {
                hasData = true;
                printRow(rs.getInt("id"),
                        rs.getString("task_name"),
                        rs.getString("status"));
            }
            if (!hasData) System.out.println("  (Không tìm thấy công việc nào)");
            printLine();

        } catch (SQLException e) {
            System.out.println("❌ Lỗi tìm kiếm: " + e.getMessage());
        }
    }

    // 6. Thống kê

    public void taskStatistics() {
        String sql = "SELECT * FROM task_statistics()";
        try (Connection conn = getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            if (rs.next()) {
                System.out.println("\n📊 THỐNG KÊ CÔNG VIỆC");
                System.out.println("=".repeat(35));
                System.out.printf("  Tổng số       : %d%n", rs.getLong("tong_so"));
                System.out.printf("  Đã hoàn thành : %d%n", rs.getLong("da_hoan_thanh"));
                System.out.printf("  Chưa hoàn thành: %d%n", rs.getLong("chua_hoan_thanh"));
                System.out.println("=".repeat(35));
            }

        } catch (SQLException e) {
            System.out.println("❌ Lỗi thống kê: " + e.getMessage());
        }
    }

    //  in bảng

    private void printHeader() {
        System.out.println("\n" + "=".repeat(65));
        System.out.printf("%-5s %-35s %-20s%n", "ID", "Tên công việc", "Trạng thái");
        System.out.println("=".repeat(65));
    }

    private void printRow(int id, String name, String status) {
        System.out.printf("%-5d %-35s %-20s%n", id, name, status);
    }

    private void printLine() {
        System.out.println("=".repeat(65));
    }
}