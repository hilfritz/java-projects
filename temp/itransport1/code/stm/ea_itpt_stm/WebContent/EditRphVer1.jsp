<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Phase&nbsp; Version</title>
<script Language="JavaScript">
function changewinsize(){
	window.resizeTo(500,300);
}
</script>
</head>

<%@ page language="java" import="java.sql.*,java.math.BigDecimal,oracle.sql.ARRAY,oracle.jdbc.OracleResultSet,TrafManage.*" %>

<body leftmargin="20" bgcolor="#CCCCFF">
<%	
	String filename = "";
	String routegroup="";

	routegroup = (String)session.getAttribute("totalbox");
	filename = (String)session.getAttribute("totalph");
%>

<p><b><font face="Bookman Old Style" size="3" color="#008080">Traffic Management
- Edit Route Phase <br></font>
<font face="Bookman Old Style" size="1" color="#008080"><%=filename%></font></b></p>
 <font color="#000000">Route  Links</font>
     <form name="testfrm" method="POST" action="">
	
	<%	
		String strtext="";
		out.println("<textarea rows=10 name=RouteLinkID cols=10>");
				
		String ph="";
		String ver="";
		String sqlstr="";
		String funcID="";
		int j=0;
		BigDecimal[] id_arr=null;

		try {
			Class.forName("oracle.jdbc.driver.OracleDriver");
		} catch (ClassNotFoundException e) {
			System.out.println("ERROR: exception loading driver class");
		} 
		String url = "jdbc:oracle:thin:@10.66.66.12:1521:tt0103";
		Connection myConn = DriverManager.getConnection(url, "dbo", "dbo");
		Statement stmt= myConn.createStatement();
	
		PreparedStatement ps=null;
		String sql = "SELECT * FROM dbo.ROUTE_LINK_MAPPING where filename='" + filename + "'";
		ps=myConn.prepareStatement(sql);
		ResultSet myResultSet = ps.executeQuery();
		while (myResultSet.next()) { 
			if(myResultSet.getString("FILENAME").equals(filename)){
				ARRAY dataARRAY = ((OracleResultSet) myResultSet).getARRAY("LINK_ID");
				if(dataARRAY != null){
					id_arr = (BigDecimal[]) dataARRAY.getArray();		
					for(int i=0; i<id_arr.length; i++){
						funcID = "" + (((BigDecimal)id_arr[i]).intValue());
						if(j==0)	out.print(funcID);
						else		out.print("," + funcID);
						j++;
					}
				}
			}
		}
		stmt.close();
		myConn.close();		
		
		out.println("</textarea>");
	%>
    
 </form>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EditRph1.html" target="bottom">New</a></font></u></b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EditRph1.html" target="bottom">Save</a></font></u></b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
<b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="EditRph.jsp?RouteGroup=<%=routegroup%>" target="main">Back to Route Phase <%=routegroup%></a></font></u></b></p>
<p>&nbsp;</p>

</body>
</html>
