<%@ page language="java" import="java.io.*,java.sql.*,TrafManage.*"%>

<HTML>

<BODY BGCOLOR="#CCCCFF">

<H1>Log Off</H1>
<HR>

<%
	String userId = request.getParameter("User");
	String status="";
	String strsql="";

	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
	} catch (ClassNotFoundException e) {
		System.out.println("ERROR: exception loading driver class");
	} 
	String url = "jdbc:oracle:thin:@10.66.66.12:1521:tt0103";
	Connection myConn = DriverManager.getConnection(url, "dbo", "dbo");
	Statement stmt= myConn.createStatement();
	PreparedStatement ps=null;

	strsql = "update dbo.stat_user set STATUS=0, ATTEMPT=0 where USERNAME='";
	strsql = strsql.concat(userId);
	strsql = strsql.concat("'");
	
	out.println("userId: " + userId + "<br>");
	out.println("sql: " + strsql);

	ps=myConn.prepareStatement(strsql);
	ps.executeUpdate();
	myConn.commit();
		
	strsql = "Select STATUS from dbo.stat_user where USERNAME='";
	strsql = strsql.concat(userId);
	strsql = strsql.concat("'");
	
	ps=myConn.prepareStatement(strsql);
	ResultSet myResultSet = ps.executeQuery();
	if(myResultSet.next()) {
		status = myResultSet.getString("STATUS");	
		out.println("<br><br>Status: " + status + "<br>");
	}
	myConn.commit();
	stmt.close();
	myConn.close();
	
	//HttpSession currSession = getSession();
	//currSession.invalidate();

	response.sendRedirect("TMLogOn.jsp");

	//<meta http-equiv=refresh content=3;url="TMLogOn.html">	
%>
<meta http-equiv=refresh content=1;url="TMLogOn.jsp">
</BODY>
</HTML>
