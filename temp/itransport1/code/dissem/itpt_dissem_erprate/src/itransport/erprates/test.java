package itransport.erprates;

/**
 * <p>Title: </p>
 * <p>Description: </p>
 * <p>Copyright: Copyright (c) 2003</p>
 * <p>Company: CET Technologies Pte Ltd</p>
 * @author Wang Dongyun
 * @version 1.0
 */

import java.util.Properties;
import java.sql.*;

public class test {
  public test() {
  }
  
  public static void main(String[]args)
  {
    try
    {
      //load JDBC-ODBC bridge driver
      Class.forName("sun.jdbc.odbc.JdbcOdbcDriver") ;
      // Establish ConnectionPoolDataSource instance
      // setup the properties 
      Properties prop = new java.util.Properties();
      prop.put("user", "tt0103");
      prop.put("password", "tt0103");

      // Connect to the database
      Connection con = DriverManager.getConnection("jdbc:odbc:tt0103", "tt0103","tt0103");
      PreparedStatement ps = con.prepareStatement("select SOURCE_DESC from IR_SOURCE");
      ResultSet rs = ps.executeQuery();
      while (rs.next())
      {
        System.out.println(rs.getString(1));
      }
      rs.close();
      ps.close();
      con.close();
    }
    catch(Exception e)
    {
      e.printStackTrace();
    }
  }
}