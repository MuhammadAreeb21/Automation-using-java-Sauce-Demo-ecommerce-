// package com.qa.saucedemo.util;

// import java.sql.*;
// import java.util.ArrayList;
// import java.util.List;
// import com.qa.saucedemo.base.TestBase;

// public class DBConnect extends TestBase {

//     public static Object[][] getLoginData() {
//         List<Object[]> data = new ArrayList<>();
        
//         try {

//             Connection con = DriverManager.getConnection(prop.getProperty("dbUrl"));
//             Statement stmt = con.createStatement();
            
//             ResultSet rs = stmt.executeQuery("SELECT Username, Password FROM UserCredentials WHERE Status = 'Active'");

//             while (rs.next()) {
//                 data.add(new Object[] { rs.getString("Username"), rs.getString("Password") });
//             }
//             con.close();
//         } catch (Exception e) {
//             System.out.println("DB Connection Error: " + e.getMessage());
//         }
        
//         return data.toArray(new Object[0][0]);

//     }
    
// }
