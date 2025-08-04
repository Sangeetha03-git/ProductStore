package test;

import java.sql.*;

public class CustomerLoginDAO {
    public CustomerBean login(CustomerBean cb) {
        CustomerBean result = null;
        try {
            Connection con = DBConnection.getCon();
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM CUSTOMER70 WHERE MAILID = ? AND PWD = ?"
            );
            ps.setString(1, cb.getMailid());
            ps.setString(2, cb.getPwd());
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                result = new CustomerBean();
                result.setId(rs.getInt("ID"));
                result.setName(rs.getString("NAME"));
                result.setCity(rs.getString("CITY"));
                result.setMailid(rs.getString("MAILID"));
                result.setPhno(rs.getLong("PHNO"));
                result.setPwd(rs.getString("PWD"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return result;
    }
}
