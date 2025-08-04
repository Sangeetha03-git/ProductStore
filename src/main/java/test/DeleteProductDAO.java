package test;

import java.sql.*;

public class DeleteProductDAO {
    public int delete(String pCode) {
        int k = 0;
        try {
            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement("DELETE FROM Product70 WHERE CODE = ?");
            ps.setString(1, pCode);
            k = ps.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return k;
    }
}
