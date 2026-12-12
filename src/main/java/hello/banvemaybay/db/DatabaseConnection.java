package hello.banvemaybay.db;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

/**
 * Lớp quản lý kết nối cơ sở dữ liệu MySQL dùng chung cho toàn dự án.
 * Các thành viên chỉnh sửa USER / PASSWORD theo cấu hình MySQL trên máy cá nhân.
 */
public final class DatabaseConnection {

    private static final String URL = "jdbc:mysql://localhost:3306/ban_ve_may_bay"
            + "?useUnicode=true&characterEncoding=UTF-8&serverTimezone=Asia/Ho_Chi_Minh";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    private DatabaseConnection() {
    }

    /**
     * Mở kết nối mới tới MySQL.
     * Nên dùng try-with-resources khi gọi để tự động đóng kết nối.
     *
     * @return đối tượng Connection tới database ban_ve_may_bay
     * @throws SQLException nếu không kết nối được tới MySQL server
     */
    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }

    /**
     * Kiểm tra nhanh xem ứng dụng có kết nối được MySQL hay không.
     *
     * @return true nếu kết nối thành công, false nếu thất bại
     */
    public static boolean testConnection() {
        try (Connection conn = getConnection()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException ex) {
            return false;
        }
    }
}
