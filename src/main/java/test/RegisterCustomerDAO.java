package test;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class RegisterCustomerDAO {
    public int register(CustomerBean cb) {
        int result = 0;
        PreparedStatement ps = null;

        try {
            Connection con = DBConnection.getCon();  // Reusing global connection

            String query = "INSERT INTO CUSTOMER70 (ID, NAME, CITY, MAILID, PHNO, PWD) " +
                           "VALUES (CUSTOMER_SEQ.NEXTVAL, ?, ?, ?, ?, ?)";
            ps = con.prepareStatement(query);
            ps.setString(1, cb.getName());
            ps.setString(2, cb.getCity());
            ps.setString(3, cb.getMailid());
            ps.setLong(4, cb.getPhno());
            ps.setString(5, cb.getPwd());

            result = ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();  // You can replace with logging
        } finally {
            try { if (ps != null) ps.close(); } catch (Exception e) { e.printStackTrace(); }
            // Do not close the connection from the shared pool (DBConnection)
        }

        return result;
    }
}
