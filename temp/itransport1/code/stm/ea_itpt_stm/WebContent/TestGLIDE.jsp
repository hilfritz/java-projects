<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<title>Test GLIDE Phase Diagram</title>
</head>

<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>

<body bgcolor="#CCCCFF">

<p><b><font face="Bookman Old Style" color="#9900FF">Test draw GLIDE Traffic
Light Signal Diagrams</font></b></p>

<form name="SiteCfgFrm" method="POST" action="SitePHTemp.jsp" target="main">
<p><b><font face="Bookman Old Style">Select Site_ID:&nbsp; </font></b><select size="1" name="SelSite">
	<option value="101">Choose</option>
  <%	
			try {
				Class.forName("oracle.jdbc.driver.OracleDriver");
			} catch (ClassNotFoundException e) {
				System.out.println("ERROR: exception loading driver class");
			 } 

			String url = "jdbc:oracle:thin:@10.66.66.12:1521:TT0103";
			Connection myConn = DriverManager.getConnection(url, "dbo", "dbo");
			Statement stmt= myConn.createStatement();
	
			PreparedStatement ps=null;
			String sql = "SELECT DISTINCT SITE_ID FROM GISDBO.GIS_GLIDE_SITE";
			ps=myConn.prepareStatement(sql);
			
			ResultSet myResultSet = ps.executeQuery();
			while (myResultSet.next()) { %>
					<option><%=myResultSet.getString("SITE_ID")%></option>
				<%
			}
			stmt.close();
			myConn.close();
%>
        </select>
        &nbsp;&nbsp; &nbsp;&nbsp;&nbsp;</p>
<p><input type="submit" value="Submit" name="B1"></p>
</form>
<p>&nbsp;</p>

Test draw arrow
<form name="DrawArmFrm" method="POST" action="DrawArrow.jsp" target="main">
<input type="submit" value="Submit" name="B2">
</form>
</body>

</html>
