package B3;

import DataBase.DatabaseManager;
import java.sql.*;

public class DischargeService {
    /* phan tich
    Input: maBenhNhan (int), tienVienPhi (double)
    Output: Thong bao thanh cong hoan tat 3 buoc hoac thong bao loi
    Giai phap: Su dung Transaction de dam bao tinh nguyen tu
    Bat cac "Bay du lieu" bang cach kiem tra so du va
    */
    public void xuatVienVaThanhToan(int maBenhNhan, double tienVienPhi) {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();
            conn.setAutoCommit(false);
            String sqlCheck = "SELECT balance FROM Patient_Wallet WHERE patient_id = ?";
            PreparedStatement psCheck = conn.prepareStatement(sqlCheck);
            psCheck.setInt(1, maBenhNhan);
            ResultSet rs = psCheck.executeQuery();

            if (rs.next()) {
                double soDu = rs.getDouble("balance");
                if (soDu < tienVienPhi) {
                    throw new Exception("So du tai khoan khong du de thanh toan");
                }
            } else {
                throw new Exception("Ma benh nhan khong ton tai");
            }
            String sql1 = "UPDATE Patient_Wallet SET balance = balance - ? WHERE patient_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sql1);
            ps1.setDouble(1, tienVienPhi);
            ps1.setInt(2, maBenhNhan);
            ps1.executeUpdate();

            String sql2 = "UPDATE Hospital_Beds SET status = 'TRONG' WHERE bed_id = 101";
            Statement st2 = conn.createStatement();
            st2.executeUpdate(sql2);

            String sql3 = "UPDATE Patient_Wallet SET status = 'DA_XUAT_VIEN' WHERE patient_id = ?";
            PreparedStatement ps3 = conn.prepareStatement(sql3);
            ps3.setInt(1, maBenhNhan);
            int rowAffected = ps3.executeUpdate();
            if (rowAffected == 0) {
                throw new Exception("Khong tim thay benh nhan de cap nhat trang thai");
            }
            conn.commit();
            System.out.println("Xuat vien va thanh toan thanh cong");
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Giao dich that bai da khoi phuc trang thai ban dau.");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            System.out.println("Loi chi tiet:" + e.getMessage());
        } finally {
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}