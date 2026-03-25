package B2;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import DataBase.DatabaseManager;

public class PaymentService {
    public void thanhToanVienPhi(int patientId, double amount, int invoiceId) {
        Connection conn = null;
        try {
            conn = DatabaseManager.getConnection();
             /* giai thich:
             dung System.out.println() trong catch la sai:
             du lieu treo khi setAutoCommit(false), cac thay doi chi nam ở buoc 1, neu loi o buoc 2 va khong goi rollback() thi các thay doi van bi treo gây lãng phí tai nguyen
             theo transaction thì nguyen tac la 1 la tat ca 2 là khong có gi va neu khong co roolback() thi trang thai se khnog nhat quan
             */
            conn.setAutoCommit(false);
            String sqlUpdateWallet = "UPDATE Patient_Wallet SET balance = balance - ? WHERE patient_id = ?";
            PreparedStatement ps1 = conn.prepareStatement(sqlUpdateWallet);
            ps1.setDouble(1, amount);
            ps1.setInt(2, patientId);
            ps1.executeUpdate();
            String sqlUpdateInvoice = "UPDATE Invoices SET status = 'DA_THANH_TOAN' WHERE invoice_id = ?";
            PreparedStatement ps2 = conn.prepareStatement(sqlUpdateInvoice);
            ps2.setInt(1, invoiceId);
            ps2.executeUpdate();
            conn.commit();
            System.out.println("Thanh toán viện phí thành công");
        } catch (SQLException e) {
            if (conn != null) {
                try {
                    conn.rollback();
                    System.err.println("Giao dịch thất bại đã khôi phục lại số dư trong ví");
                } catch (SQLException ex) {
                    System.err.println("Lỗi:" + ex.getMessage());
                }
            }
            System.out.println("lỗi:" + e.getMessage());
        } finally {
            try {
                if (conn != null) conn.close();
            } catch (SQLException e) {
                e.printStackTrace();
            }
        }
    }
}

