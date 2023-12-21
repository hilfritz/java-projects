<html>
<head>
<title>Log On page</title>
</head>

<%@ page import="java.sql.*,javax.sql.*,javax.naming.*" %>

<body>
<p align="center">

<br>
<br><br>

<%	
	boolean validLogon=false;
	String validLogonPage="http://10.66.19.12:8800/Template.htm";
	String invalidLogonPage="http://10.66.19.12:8800/logonerror.jsp";

	String Username = request.getParameter("userId");	
	String Password = request.getParameter("password");
	out.println(Username);
	out.println(Password);

	try {
      Class.forName("oracle.jdbc.driver.OracleDriver");
    } catch (ClassNotFoundException e) {
      System.out.println("ERROR: exception loading driver class");
    } 
	String url = "jdbc:oracle:thin:@10.66.19.12:1521:LEEKH";
	Connection myConn = DriverManager.getConnection(url, "dev", "dev");
	Statement stmt= myConn.createStatement();
	
	PreparedStatement ps=null;
	String sql = "SELECT USERNAME,USERPASSWORD FROM USER_M where username=?";
	ps=myConn.prepareStatement(sql);
	ps.setString(1, Username);

	ResultSet myResultSet = ps.executeQuery();
	if (myResultSet.next()) {
		if (Password.equals(myResultSet.getString("USERPASSWORD"))) {
			validLogon=true;
		}
	}
	stmt.close();
	myConn.close();

	if (validLogon) {
		//HttpSession session = request.getSession();
		//session.setAttribute("userId", userId);
		//session.setAttribute("password", password);
		//sessino.setAttribute("IW_IPAddr", IW_IPAddr);
		response.sendRedirect(validLogonPage);
	} 
	else {
		response.sendRedirect(invalidLogonPage);
	}
				
%>	


</body>
</html>
