<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>ERP Trigger Report Route Mapping Page</title>
</head>

<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="Template.html";
}
</script>

<body bgcolor="#CCCCFF">

<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect("NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{
%>
<form name="Frm1" method="POST" target="main" action="SaveTriggerRRM.jsp">
<table border="1" width="100%">
  <tr>
    <td width="6%" align="center" bgcolor="#CC0000"><font face="Bookman Old Style" color="#FFFF00"><b>S_No</b></font></td>
    <td width="13%" align="center" bgcolor="#CC0000"><font face="Bookman Old Style" color="#FFFF00"><b>Report
      Name</b></font></td>
    <td width="36%" align="center" bgcolor="#CC0000"><font face="Bookman Old Style" color="#FFFF00"><b>Sub
      Table</b></font></td>
    <td width="15%" align="center" bgcolor="#CC0000"><font face="Bookman Old Style" color="#FFFF00"><b>Route
      1</b></font></td>
    <td width="15%" align="center" bgcolor="#CC0000"><font face="Bookman Old Style" color="#FFFF00"><b>Route
      2</b></font></td>
    <td width="15%" align="center" bgcolor="#CC0000"><font face="Bookman Old Style" color="#FFFF00"><b>Route
      3</b></font></td>
  </tr>

<%
	String str="";
	String filename="";
	String[] myroute1;
	String CteRoute2="";
	String CteRoute3="";
	String EcpRoute2="";
	String EcpRoute3="";
	String temp="";
	String routetbl="";
	String chkchar="";
	int toggle=0;
	int MAXROUTEFILE=100;
	int	i=0, totfiles=0;

	myroute1 = new String[MAXROUTEFILE];

	str = "Select * from dbo.REPORT_ROUTE_MAPPING where REPORT='ERP TRIGGER'";
	
	i = 0;
	smDboBean.setmyPhaseSQLQuery(str);
	smDboBean.makeConnection();
	if(smDboBean.getPhase()){
		while(smDboBean.getNextPhase()){
			if(i < MAXROUTEFILE){
				temp= smDboBean.getColumn("ROUTE1");
				routetbl = smDboBean.getColumn("Sub_Table");
				myroute1[i] = temp;
				if(routetbl.equals("CTE")){
					CteRoute2= smDboBean.getColumn("ROUTE2");
					CteRoute3= smDboBean.getColumn("ROUTE3");
				}
				else if(routetbl.equals("ECP")){
					EcpRoute2= smDboBean.getColumn("ROUTE2");
					EcpRoute3= smDboBean.getColumn("ROUTE3");
				}
				i++;
				if(toggle == 1){
				
					toggle = 2;
				}
				else if(toggle == 2){

					
					toggle = 1;
				}
				
			}
		}
		totfiles = i;
	}
	smDboBean.takeDown();
	
%>
  <tr>
    <td width="6%" bgcolor="#FFFF00" align="center">1</td>
    <td width="13%" bgcolor="#FFFF00" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFF00">Table 01 - AYE</td>
	<td width="15%" bgcolor="#FFFF00"><select size="1" name="AyeTbl">
	<option><%=myroute1[0]%></option>
	</select></td>	
	<td width="15%" bgcolor="#FFFF00"></td>
	<td width="15%" bgcolor="#FFFF00"></td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFFFF" align="center">2</td>
    <td width="13%" bgcolor="#FFFFFF" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFFFF">Table 02 - CTE</td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="CteTbl_1">	
	<option selected><%=myroute1[1]%></option>
	<option><%=CteRoute2%></option>
	<option><%=CteRoute3%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="CteTbl_2">	
	<option><%=myroute1[1]%></option>
	<option selected><%=CteRoute2%></option>
	<option><%=CteRoute3%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="CteTbl_3">	
	<option><%=myroute1[1]%></option>
	<option><%=CteRoute2%></option>
	<option selected><%=CteRoute3%></option>
	</select></td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFF00" align="center">3</td>
    <td width="13%" bgcolor="#FFFF00" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFF00">Table 03 - PIE (Kallang)</td>
    <td width="15%" bgcolor="#FFFF00"><select size="1" name="PIETb1">	
	<option><%=myroute1[2]%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFF00">&nbsp;</td>
    <td width="15%" bgcolor="#FFFF00">&nbsp;</td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFFFF" align="center">4</td>
    <td width="13%" bgcolor="#FFFFFF" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFFF">Table 04 - PIE (Adam Road)</td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="AdamTbl">	
	<option><%=myroute1[3]%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFF00" align="center">5</td>
    <td width="13%" bgcolor="#FFFF00" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFF00">Table 05 - ECP</td>
    <td width="15%" bgcolor="#FFFF00"><select size="1" name="EcpTbl_1">
	<option selected><%=myroute1[4]%></option>
	<option><%=EcpRoute2%></option>
	<option><%=EcpRoute3%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="EcpTbl_2">	
	<option><%=myroute1[4]%></option>
	<option selected><%=EcpRoute2%></option>
	<option><%=EcpRoute3%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="EcpTbl_3">	
	<option><%=myroute1[4]%></option>
	<option><%=EcpRoute2%></option>
	<option selected><%=EcpRoute3%></option>
	</select></td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFFFF" align="center">6</td>
    <td width="13%" bgcolor="#FFFFFF" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFFFF">Table 06 - Kallang Road</td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="KallangTbl">
	<option><%=myroute1[5]%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFF00" align="center">7</td>
    <td width="13%" bgcolor="#FFFF00" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFF00">Table 07 - Thomson Road</td>
    <td width="15%" bgcolor="#FFFF00"><select size="1" name="ThomsonTbl">
	<option><%=myroute1[6]%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFF00">&nbsp;</td>
    <td width="15%" bgcolor="#FFFF00">&nbsp;</td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFFFF" align="center">8</td>
    <td width="13%" bgcolor="#FFFFFF" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFFFF">Table 08 - Bendemeer Road</td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="BendemeerTbl">
	<option><%=myroute1[7]%></option>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFF00" align="center">9</td>
    <td width="13%" bgcolor="#FFFF00" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFF00">Table 09 - CBD on Weekdays</td>
	<td width="15%" bgcolor="#FFFF00"><select size="1" name="CBDwday">
    <%
		for(i=1; i<13; i++){
			str = "phase6-";
			temp = "" + i;
			str = str.concat(temp);
			if(myroute1[8].equals(str)){
			%>
				<option selected><%=str%></option>
			<%
			}
			else{
			%>
				<option><%=str%></option>
			<%
			}
		}
	%>
	</select></td>
    <td width="15%" bgcolor="#FFFF00">&nbsp;</td>
    <td width="15%" bgcolor="#FFFF00">&nbsp;</td>
  </tr>
  <tr>
    <td width="6%" bgcolor="#FFFFFF" align="center">10</td>
    <td width="13%" bgcolor="#FFFFFF" align="center">ERP Trigger</td>
    <td width="36%" bgcolor="#FFFFFF">Table 10 - CBD on Saturdays</td>
    <td width="15%" bgcolor="#FFFFFF"><select size="1" name="CBDsday">
	<%
		for(i=1; i<13; i++){
			str = "phase6-";
			temp = "" + i;
			str = str.concat(temp);
			if(myroute1[9].equals(str)){
			%>
				<option selected><%=str%></option>
			<%
			}
			else{
			%>
				<option><%=str%></option>
			<%
			}
		}
	%>
	</select></td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
    <td width="15%" bgcolor="#FFFFFF">&nbsp;</td>
  </tr>
</table>
	<input type="Submit" name="CancelBtn" value="Cancel">
	<input type="Submit" name="Submit" value="Save">
	
</form>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="RepRouteMapList.jsp" target="main">Back
to Route Report List</a></font></u></b></p>
<%
	}
%>

</body>

</html>
