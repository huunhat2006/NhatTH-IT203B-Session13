package B5;

import DataBase.DatabaseManager;
import java.sql.*;

public class AdmissionController {
    /*rui ro va bay loi:
    Nhap chu vao o so (Tuoi, Tien) Xu ly bang try-catch o phan View.
    Giuong da co nguoi Dung lenh UPDATE kem dieu kien status='TRONG'.
    Mang lag sau khi luu BN Transaction se rollback, khong de xay ra tinh trang nop tien ma ko co giuong.
    */
    public void showEmptyBeds() {
        try (Connection conn = DatabaseManager.getConnection()) {
            String sql = "SELECT * FROM Hospital_Beds WHERE status = 'TRONG'";
            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("Cac giuong dang trong:");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("bed_id") + " | Ten: " + rs.getString("bed_name"));
            }
        } catch (SQLException e) {
            System.out.println("Loi: " + e.getMessage());
        }
    }

    public void tiepNhanBenhNhan(String ten, int tuoi, int maGiuong, double tien) {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();
            conn.setAutoCommit(false);

            String sql1 = "INSERT INTO Patient_Wallet (patient_name, age, balance) VALUES (?, ?, ?)";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setString(1, ten);
            ps1.setInt(2, tuoi);
            ps1.setDouble(3, tien);
            ps1.executeUpdate();

            String sql2 = "UPDATE Hospital_Beds SET status = 'DA_CO_NGUOI' WHERE bed_id = ? AND status = 'TRONG'";
            PreparedStatement ps2 = conn.prepareStatement(sql2);
            ps2.setInt(1, maGiuong);
            int rows = ps2.executeUpdate();
            if (rows == 0) {
                throw new Exception("Loi:Giuong khong ton tai hoac da co nguoi thue");
            }
            conn.commit();
            System.out.println("Tiep nhan thanh cong benh nhan " + ten);
        } catch (Exception e) {
            if (conn != null) {
                try { conn.rollback(); } catch (SQLException ex) { ex.printStackTrace(); }
            }
            System.out.println("Tiep nhan that bai:" + e.getMessage());
        } finally {
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}