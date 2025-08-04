package test;

import java.sql.*;

public class CustomerRegisterDAO {
    public int register(CustomerBean cb) {
        int k = 0;
        try {
            Class.forName(DBInfo.driver);
            Connection con = DriverManager.getConnection(DBInfo.dbURL, DBInfo.dbUName, DBInfo.dbPWord);

            PreparedStatement ps = con.prepareStatement(
                "INSERT INTO CUSTOMER70 VALUES (?, ?, ?, ?, ?, ?)"
            );
            ps.setInt(1, cb.getId());
            ps.setString(2, cb.getName());
            ps.setString(3, cb.getCity());
            ps.setString(4, cb.getMailid());
            ps.setLong(5, cb.getPhno());
            ps.setString(6, cb.getPwd());

            k = ps.executeUpdate();

            ps.close();
            con.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return k;
    }
}
