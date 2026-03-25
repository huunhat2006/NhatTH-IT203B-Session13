package B4;

import DataBase.DatabaseManager;
import java.sql.*;
import java.util.*;

public class NurseDashboard {
    /* phan tich
    Input: Lay toan bo danh sach benh nhan va dich vu
    Output: Danh sach benh nhan kem List dich vu tuong ung
    Giai phap: Thay vi chay 500 query lay tung nguoi
    ta dung 1 query duy nhat dung LEFT JOIN
    So sanh: Dung 1 Query giam tai cho Network va Database
    */
    public void hienThiDashboard() {
        Connection conn = null;
        Map<Integer, List<String>> dsDichVuMap = new LinkedHashMap<>();
        Map<Integer, String> dsTenBN = new HashMap<>();

        try {
            conn = DatabaseManager.getConnection();

            String sql = "SELECT p.patient_id, p.patient_name, s.service_name " + "FROM Patient_Wallet p LEFT JOIN Patient_Services s ON p.patient_id = s.patient_id";

            Statement st = conn.createStatement();
            ResultSet rs = st.executeQuery(sql);

            while (rs.next()) {
                int id = rs.getInt("patient_id");
                String ten = rs.getString("patient_name");
                String tenDV = rs.getString("service_name");

                dsTenBN.putIfAbsent(id, ten);
                dsDichVuMap.putIfAbsent(id, new ArrayList<>());
                if (tenDV != null) {
                    dsDichVuMap.get(id).add(tenDV);
                }
            }

            for (Integer id : dsTenBN.keySet()) {
                System.out.println("Benh nhan:" + dsTenBN.get(id));
                System.out.println("Dich vu da dung:" + dsDichVuMap.get(id));
            }
        } catch (SQLException e) {
            System.out.println("Loi:" + e.getMessage());
        } finally {
            try { if (conn != null) conn.close(); } catch (SQLException e) { e.printStackTrace(); }
        }
    }
}