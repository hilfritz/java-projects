<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Store Configured Performance Analysis Information Page</title>

<%@ page language="java" import="java.io.*, java.math.*"  %>
<%@ page language="java" import="java.sql.*,java.awt.*" %>
</head>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);

}

function curvesave(){
	alert('Curve points saved!!!');
	window.close();
}

</script>

<body bgcolor="#CCCCFF">


<%
	int i, j, starti=0;
	int xFlag=0;
	int yFlag=0;
	int mFlag=0;
	String px="";
	String py="";
	String chkchar="";
	String Marker="";
	String selCurve = request.getParameter("Curve");
	String selVer = request.getParameter("SelVer");
	String selType= request.getParameter("Type");
	String latestVer = request.getParameter("LatestVer");
	String strRedirect="";
	int[] apx;
	int[] apy;
	int	icount=0, errFlag=0;
	int totalpt=1;
	int imark=0;
	String[] apm;
	
	strRedirect = "EditCurvePoint.jsp?Type=";
	strRedirect = strRedirect.concat(selType);
	strRedirect = strRedirect.concat("&SelVer=");
	strRedirect = strRedirect.concat(selVer);

	if((selCurve == null)||(selCurve.length() < 10)){
	%>
		<script>popAlert('Invalid curve point!!')</script>
		<meta http-equiv=refresh content=1;url="<%=strRedirect%>">
	<%
	}
	else{
	strRedirect = "";

	apx = new int[100];
	apy = new int[100];
	apm = new String[100];


	for(i=0; i<100; i++){
		apm[i] = "0";
	}

	for(i=0; i<selCurve.length(); i++){
		chkchar = selCurve.substring(i, i+1);
		if(chkchar.equals("(")){
			xFlag=1;
			starti = i+1;
			if(mFlag == 0){
				apm[imark++] = "0";
			}
		}
		else if(chkchar.equals(",")){
			if(xFlag == 1){
				px = selCurve.substring(starti, i);
				out.println("x: " + px + "<br>");
				try {
					apx[icount] = Integer.parseInt(px);
				}catch (NumberFormatException e) {
					out.println("Error format: " + px + "<br>"); 
					errFlag = 1;
				}
				
				xFlag = 0;
				yFlag = 1;
				starti = i+1;
			}
		}
		else if(chkchar.equals(")")){
			if(yFlag == 1){
				py = selCurve.substring(starti, i);
				out.println("y: " + py);
				try {
					yFlag = 0;
					apy[icount++] = Integer.parseInt(py);
				} catch (NumberFormatException e) {
					out.println("Error format: " + py + "<br>"); 
					errFlag = 1;
				}
			}
			if(mFlag == 1){
				out.println("Mark: " + Marker + "<br>"); 
				mFlag = 0;
			}
			else{
				out.println("<br>");
			}
		}
		else if((chkchar.equals("A"))||(chkchar.equals("B"))||(chkchar.equals("C"))||(chkchar.equals("D"))||(chkchar.equals("E"))){
			Marker = selCurve.substring(i, i+1);	// equivalent to chkchar
			apm[imark++] = Marker;
			mFlag = 1;
		}
		else if((Integer.parseInt(chkchar)<0) ||(Integer.parseInt(chkchar)> 9)){
		%>
			<script>popAlert('Invalid plotting point!!')</script>
			<font face="Bookman Old Style" size="3" color="#008080">
		<%
			out.println("No curve point updated!!");
		}
	}

	String showstr="";
	String sql="";
	String filever="";
	String S_No="";
	String FLAG="";
	String ptX="";
	String ptY="";
	String ptStr="";
	int	start=0;

	//if(selVer.equals("0")) selVer= "" + latestVer;
	if(selVer.equals("0")) selVer= latestVer;

	sql = "delete From dbo.TEWG_CURVE where SYSTEM='";
	sql = sql.concat(selType);
	sql = sql.concat("' AND VERSION=");
	sql = sql.concat(selVer);
	
	out.println(sql);

	try {
		Class.forName("oracle.jdbc.driver.OracleDriver");
	} catch (ClassNotFoundException e) {
		System.out.println("ERROR: exception loading driver class");
	} 
	
	String url = "jdbc:oracle:thin:@10.66.66.12:1521:tt0103";
	Connection myConn = DriverManager.getConnection(url, "dbo", "dbo");
	Statement stmt= myConn.createStatement();
	PreparedStatement ps=null;

	ps=myConn.prepareStatement(sql);
	ps.executeUpdate();

	out.println("<br>" + icount);

	i=0; imark=0;
	while(i<icount){
		sql = "insert into dbo.TEWG_CURVE (SYSTEM, VERSION, X, Y, FLAG) VALUES (?, ?, ?, ?, ?)"; 
		ps=myConn.prepareStatement(sql);
		ps.setString(1, selType);
		ps.setString(2, selVer);
		px = "" + apx[i];
		ps.setString(3, px);
		py = "" + apy[i];
		ps.setString(4, py);
		ps.setString(5, apm[i]);
		ps.executeUpdate();
		out.println(sql + "<br>");
		i++;
	}
	myConn.commit();
	stmt.close();
	myConn.close();
	
	
%>
<script>curvesave()</script>
<%
	//<meta http-equiv=refresh content=1;url="ExpNetPARepList.jsp">
	}
%>

</font>
</body>

</html>

