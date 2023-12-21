<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Edit curve point</title>

<script>
function cancelEdit(){
	window.close();
}
</script>
</head>

<%@ page language="java" import="java.sql.*, java.lang.String, itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>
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

	String selVer = request.getParameter("SelVer");
	String selType= request.getParameter("Type");
	String latestVer = request.getParameter("LatestVer");
	
	String showVer = "";

	if(selVer.equals("0"))	showVer = latestVer;
	else					showVer = selVer;
%>

<p><b><font face="Bookman Old Style" size="3" color="#CC0000">Type: <%=selType%> -
LOS Level version: <%=showVer%> </font><br>

<%
	String sql="";
	String filever="";
	String FLAG="";
	String ptX="";
	String ptY="";
	
	String ax1="";	String ay1="";	String showAy1="";
	String ax2="";	String ay2="";	String showAy2="";
	String ax3="";	String ay3="";	String showAy3="";
	String ax4="";	String ay4="";	String showAy4="";
	String ax5="";	String ay5="";	String showAy5="";
	
	int iAy1, iAy2, iAy3, iAy4, iAy5;
	int	start=0;

	if(!(selVer.equals("0"))){
		sql = "SELECT * FROM dbo.TEWG_CURVE where SYSTEM='";
		sql = sql.concat(selType);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(selVer);
		sql = sql.concat(" order by Y ASC");
	
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						if(MYdboBean.getStrColumn("SYSTEM").equals(selType)){
							FLAG = MYdboBean.getStrColumn("FLAG");
							ptX	 = MYdboBean.getStrColumn("X");
							ptY	 = MYdboBean.getStrColumn("Y");
												
							if(FLAG.equals("A")){
								ax1 = ptX;	ay1 = ptY;	iAy1=Integer.parseInt(ay1);
								if(iAy1 < 100){
									showAy1="0.";
									showAy1=showAy1.concat(ay1);
								}
								else{
									showAy1 = ay1.substring(0,1);
									showAy1 = showAy1.concat(".");
									showAy1 = showAy1.concat(ay1.substring(1,ay1.length()));
								}
							}
							
							if(FLAG.equals("B")){
								ax2 = ptX;	ay2 = ptY;	iAy2=Integer.parseInt(ay2);
								if(iAy2 < 100){
									showAy2="0.";
									showAy2=showAy2.concat(ay2);
								}
								else{
									showAy2 = ay2.substring(0,1);
									showAy2 = showAy2.concat(".");
									showAy2 = showAy2.concat(ay2.substring(1,ay2.length()));
								}
							}
							if(FLAG.equals("C")){
								ax3 = ptX;	ay3 = ptY;	iAy3=Integer.parseInt(ay3);
								if(iAy3 < 100){
									showAy3="0.";
									showAy3=showAy3.concat(ay3);
								}
								else{
									showAy3 = ay3.substring(0,1);
									showAy3 = showAy3.concat(".");
									showAy3 = showAy3.concat(ay3.substring(1,ay3.length()));
								}
							}
							if(FLAG.equals("D")){
								ax4 = ptX;	ay4 = ptY;	iAy4=Integer.parseInt(ay4);
								if(iAy4 < 100){
									showAy4="0.";
									showAy4=showAy4.concat(ay4);
								}
								else{
									showAy4 = ay4.substring(0,1);
									showAy4 = showAy4.concat(".");
									showAy4 = showAy4.concat(ay4.substring(1,ay4.length()));
								}
							}
							if(FLAG.equals("E")){
								ax5 = ptX;	ay5 = ptY;	iAy5=Integer.parseInt(ay5);
								if(iAy5 < 100){
									showAy5="0.";
									showAy5=showAy5.concat(ay5);
								}
								else{
									showAy5 = ay5.substring(0,1);
									showAy5 = showAy5.concat(".");
									showAy5 = showAy5.concat(ay5.substring(1,ay5.length()));
								}
								
							}
						}// if(MYdboBean.getStrColumn("SYSTEM").equals(selType)){
					}// while(MYdboBean.getNextRec()){
				}// if(MYdboBean.RunQuery()){
			}// if(MYdboBean.checkStatement()){
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
	}// if(!(selVer.equals("0"))){

%>

<br>
<font face="Bookman Old Style" size="3" color="#800080">Flow-Time Curve LOS
Level Configuration For Arterial Road Curve<br>
<br>
</font>
<form name="EditLOSfrm" method="POST" action="<%=STATweb%>SaveLOSInfo.jsp">
<font face="Bookman Old Style" size="2" color="#6600CC">Configure LOS Level Marking Points<br>
</font></b>
<table border="1" width="200">
  <tr>
    <td align="center" bgcolor="#336699" width="100"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Level
      No.</b></font></td>
    <td align="center" bgcolor="#336699" width="100"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>LOS
      Value</b></font></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFFFFF" width="100"><b>A</b></td>
    <td align="center" bgcolor="#FFFFFF" width="100"><input type="text" name="AY1" size="4" value="<%=showAy1%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#00CCFF" width="100"><b>B</b></td>
    <td align="center" bgcolor="#00CCFF" width="100"><input type="text" name="AY2" size="4" value="<%=showAy2%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFFFFF" width="100"><b>C</b></td>
    <td align="center" bgcolor="#FFFFFF" width="100"><input type="text" name="AY3" size="4" value="<%=showAy3%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#00CCFF" width="100"><b>D</b></td>
    <td align="center" bgcolor="#00CCFF" width="100"><input type="text" name="AY4" size="4" value="<%=showAy4%>"></td>
  </tr>
  <tr>
    <td align="center" bgcolor="#FFFFFF" width="100"><b>E</b></td>
    <td align="center" bgcolor="#FFFFFF" width="100"><input type="text" name="AY5" size="4" value="<%=showAy5%>"></td>
  </tr>
</table>
<input type="hidden" name="Type" value="<%=selType%>">
<input type="hidden" name="SelVer" value="<%=showVer%>">
	  <input type="hidden" name="LatestVer" value="<%=latestVer%>">
<p><input type="submit" value="Submit" name="B1"></p>

</form>
<%
	}
%>

</body>

</html>


