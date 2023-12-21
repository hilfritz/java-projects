<html>

<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Store Configured Performance Analysis Information Page</title>

<%@ page language="java" import="java.io.*, java.math.*"  %>
<%@ page language="java" import="java.sql.*,java.awt.*" %>
<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<%
	String selVer = request.getParameter("SelVer");
	String selType= request.getParameter("Type");
	String latestVer = request.getParameter("LatestVer");
%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);

}

function curvesave(){
	alert('LOS Level Points saved!!!');
	window.close();
	document.location = "<%=STATweb%>ArtNetPACfg.jsp";
}

function popErrMsg(Msg){
	alert(Msg);
	document.location="<%=STATweb%>EditLOSInfo.jsp?SelVer=<%=selVer%>&Type=<%=selType%>&LatestVer=<%=latestVer%>";
}

</script>
</head>


<body bgcolor="#CCFFFF">


<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TEWG")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	
	else{

	int i, j, starti=0;
	String px="";
	String py="";
		
	String ay1, ay2, ay3, ay4, ay5;
	String pay1, pay2, pay3, pay4, pay5;
	String temp;
	
	String strRedirect="";
	String AY;
	String ay;
	
	int dataErr=0, intvalue=0;

	for(i=1; i<6; i++){
				
		AY = "AY";	AY = AY.concat("" + i);
		ay = "ay";	ay = ay.concat("" + i);
		ay = request.getParameter(AY);

		if((ay.length() == 0) || ay.equals("") || ay == null){
			dataErr = 1;
			%>
				<script>popErrMsg('Data Error: Please fill in all the fields')</script>
			<%
		}
		/*try {
			intvalue = Integer.parseInt(ay);
		} catch (NumberFormatException e) {
			dataErr=1;
			
				<script>popErrMsg('Wrong Data Format: Must be Integer number(s)')</script>
			
		}*/
	}// for(i=1; i<6; i++){

	ay1 = request.getParameter("AY1");
	ay2 = request.getParameter("AY2");
	ay3 = request.getParameter("AY3");
	ay4 = request.getParameter("AY4");
	ay5 = request.getParameter("AY5");
	
	if(!(ay1.substring(1,2).equals("."))){
		dataErr=1;
	}
	if(!(ay2.substring(1,2).equals("."))){
		dataErr=1;
	}
	if(!(ay3.substring(1,2).equals("."))){
		dataErr=1;
	}
	if(!(ay4.substring(1,2).equals("."))){
		dataErr=1;
	}
	if(!(ay5.substring(1,2).equals("."))){
		dataErr=1;
	}
	
	
	if(dataErr == 1){
	%>
		<script>popErrMsg('Wrong Data Format')</script>
	<%
	}
	
	if(ay1.substring(0,1).equals("0")){
		pay1 = ay1.substring(2, ay1.length());
	}
	else{
		pay1 = ay1.substring(0,1);
		pay1 = pay1.concat(ay1.substring(2, ay1.length()));
	}
	
	if(ay2.substring(0,1).equals("0")){
		pay2 = ay2.substring(2, ay2.length());
	}
	else{
		pay2 = ay2.substring(0,1);
		pay2 = pay2.concat(ay2.substring(2, ay2.length()));
	}
	
	if(ay3.substring(0,1).equals("0")){
		pay3 = ay3.substring(2, ay3.length());
	}
	else{
		pay3 = ay3.substring(0,1);
		pay3 = pay3.concat(ay3.substring(2, ay3.length()));
	}
	
	if(ay4.substring(0,1).equals("0")){
		pay4 = ay4.substring(2, ay4.length());
	}
	else{
		pay4 = ay4.substring(0,1);
		pay4 = pay4.concat(ay4.substring(2, ay4.length()));
	}
	
	if(ay5.substring(0,1).equals("0")){
		pay5 = ay5.substring(2, ay5.length());
	}
	else{
		pay5 = ay5.substring(0,1);
		pay5 = pay5.concat(ay5.substring(2, ay5.length()));
	}
	
	
	
	
	
	if(dataErr == 0){

	String showstr="";
	String sql="";
	String filever="";
	String S_No="";
	String FLAG="";
	String ptX="";
	String ptY="";
	String ptStr="";

	int	start=0;

	if(selVer.equals("0")) selVer= latestVer;

	try{
		MYdboBean.makeConnection();	
		PreparedStatement ps=null;

		sql = "delete From dbo.TEWG_CURVE where SYSTEM='";
		sql = sql.concat(selType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(selVer);

		try{
			ps = MYdboBean.getps(sql);
			ps.executeUpdate();
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		
		// write level points & vc values (point 1 to 4 only) into database
		for(i=1; i<6; i++){
			sql = "insert into dbo.TEWG_CURVE (SYSTEM, VERSION, X, Y, FLAG) VALUES (?, ?, ?, ?, ?)"; 
			try{		
				ps = MYdboBean.getps(sql);
				ps.setString(1, selType);
				ps.setString(2, selVer);
				if(i==1){	px = "" + i;	py = pay1;	FLAG="A";}
				else if(i==2){	px = "" + i;	py = pay2;	FLAG="B";}
				else if(i==3){	px = "" + i;	py = pay3;	FLAG="C";}
				else if(i==4){	px = "" + i;	py = pay4;	FLAG="D";}
				else if(i==5){	px = "" + i;	py = pay5;	FLAG="E";}
				ps.setString(3, "" + i);
				ps.setString(4, py);
				ps.setString(5, FLAG);
				
				ps.executeUpdate();
			}catch(Exception e){
				MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
			}
		}// for(i=1; i<6; i++){
	}catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
%>
	<script>curvesave()</script>

	
<%
	}// if(dataErr == 0){
	}// else for if(deptId == null){
%>

</font>
</body>

</html>

