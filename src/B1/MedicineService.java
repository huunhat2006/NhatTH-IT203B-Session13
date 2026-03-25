package B1;

import DataBase.DatabaseManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class MedicineService {
    public void capPhatThuoc(int medicineId, int patientId) {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();

            /* giai thich:
             Mac dinh JDBC de auto-commit = true luon luon an cau lenh
             setAutoCommit(false) de gom cac thao tac vao mot phien lam viec chung
             Neu ko loi, ta goi commit()
             Neu co loi ta goi rollback() de huy bo thay doi truoc do
             */
            conn.setAutoCommit(false);
            String sqlUpdateInventory = "UPDATE Medicine_Inventory SET quantity = quantity - 1 WHERE medicine_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlUpdateInventory);
            ps1.setInt(1, medicineId);
            ps1.executeUpdate();

            //loi logic
            // int x = 10 / 0;

            String sqlInsertHistory = "INSERT INTO Prescription_History (patient_id, medicine_id, date) VALUES (?, ?, NOW())";
            PreparedStatement ps2 = conn.prepareStatement(sqlInsertHistory);
            ps2.setInt(1, patientId);
            ps2.setInt(2, medicineId);
            ps2.executeUpdate();
            conn.commit();
            System.out.println("Cap phat thuoc thanh cong");
        } catch (Exception e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.out.println("Da xay ra loi");
                } catch (SQLException ex) {
                    ex.printStackTrace();
                }
            }
            System.out.println("Loi chi tiet:" + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}