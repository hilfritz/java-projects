<%@ page language="java" import="java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>ERP Trigger Report Route Mapping Page</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>RepRouteMapList.jsp";
}

function chgcontent(boxno,boxname){
	if(boxno == 1){
		if(document.Frm1.boxname2.options[document.Frm1.boxname2.selectedindex]==
			document.Frm1.boxname2.options[0].value)
			document.Frm1.boxname2.options[0].value = null;
		else if(document.Frm1.boxname2.options[document.Frm1.boxname2.selectedindex]==
			document.Frm1.boxname2.options[1].value)
			document.Frm1.boxname2.options[1].value = null;
		else if(document.Frm1.boxname2.options[document.Frm1.boxname2.selectedindex]==
			document.Frm1.boxname2.options[2].value)
			document.Frm1.boxname2.options[2].value = null;
	}
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--<body bgcolor="#FFFFCC">-->
<body bgcolor="#ecf0fe">

<%
	String RepName= request.getParameter("ReportName");
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){*/	

	/*}
	else{*/
		//out.println("Report Name: " + RepName);
%>
<b><font face="Times New Roman" size="5" color="#000000">Traffic Management </font>
<font face="Times New Roman" size="5" color="#0000FF">Report Name: <%=RepName%></font></b></p>
<form name="Frm1" method="GET" target="main" action="<%=STATweb%>SaveRRM.jsp">
<table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#d0d0f0">
  <tr>
    <td width="6%" align="center" bgcolor="#d0dafd"><b><font face="Times New Roman" color="#6600CC" size="2">S_No</font></b></td>
    <td width="15%" align="center" bgcolor="#d0dafd"><b><font face="Times New Roman" color="#6600CC" size="2">Report Name</font></b></td>
    <td width="34%" align="center" bgcolor="#d0dafd"><b><font face="Times New Roman" color="#6600CC" size="2">Sub Table</font></b></td>
    <td width="15%" align="center" bgcolor="#d0dafd"><b><font face="Times New Roman" color="#6600CC" size="2">Route 1</font></b></td>
    <td width="15%" align="center" bgcolor="#d0dafd"><b><font face="Times New Roman" color="#6600CC" size="2">Route 2</font></b></td>
    <td width="15%" align="center" bgcolor="#d0dafd"><b><font face="Times New Roman" color="#6600CC" 
	size="2">Route 3</font></b></td>
  </tr>
<%
	String str="";
	String filename="";
	String[] myroute1;
	String CteRoute2="";
	String CteRoute3="";
	String EcpRoute2="";
	String EcpRoute3="";
	String route1="", route2="", route3="";
	String subtblNo="";
	String chkchar="";
	//int MAXROUTEFILE=100;
	String sr_no="";
	int	i=0, totfiles=0;
	int toggle=1;
	String subtbl="";
	

	//myroute1 = new String[MAXROUTEFILE];

	str = "Select * from dbo.REPORT_ROUTE_MAPPING where REPORT='";
	str = str.concat(RepName);
	str = str.concat("' order by SUB_TABLE_NO");
	
	i = 1;
	MYdboBean.setSQLQuery(str);	// prepare sql
	try{
		MYdboBean.makeConnection();												// connect
		if(MYdboBean.checkStatement()){											// create stmt
			if(MYdboBean.RunQuery()){											// exe. query, get rs
				while(MYdboBean.getNextRec()){	
					sr_no = "";
					subtbl		= MYdboBean.getStrColumn("SUB_TABLE");
					subtblNo	= MYdboBean.getStrColumn("SUB_TABLE_NO");
					route1		= MYdboBean.getStrColumn("ROUTE1");
					route2		= MYdboBean.getStrColumn("ROUTE2");
					route3		= MYdboBean.getStrColumn("ROUTE3");
					if(i < 10) sr_no="0";
					sr_no = sr_no.concat("" + i);
			
					if(toggle == 1){
				%>
						<tr><td width="6%" bgcolor="#FFFFCC" align="center"><font face="Times New Roman" color="#000000" size="2"><%=subtblNo%></font></td>
						<td width="15%" bgcolor="#FFFFCC" align="center"><font face="Times New Roman" color="#000000" size="2"><%=RepName%></font></td>
					    <td width="34%" bgcolor="#FFFFCC"><font color="#000000" size="2" face="Times New Roman">Table <%=sr_no%> -
						<font face="Bookman Old Style" color="#000000" size="2"> <%=subtbl%></font></font></td>
						<td width="15%" bgcolor="#FFFFCC">
						<select size="1" name="<%=subtblNo%>1">
						<option selected><%=route1%></option>
				<%		if(route2 != null)		%>	
							<option><%=route2%></option>
				<%	
						if(route3 != null)		%>
							<option><%=route3%></option>
			
						</select></td>	
						<td width="15%" bgcolor="#FFFFCC">-
				<%		if(route2 != null){		%>
							<select size="1" name="<%=subtblNo%>2">
							<option><%=route1%></option>
							<option selected><%=route2%></option>
				<%	
							if(route3 != null)
				%>				<option><%=route3%></option>
							</select>	
				<%
						}	
				%>
						</td>
						<td width="15%" bgcolor="#FFFFCC">-
				<%
						if(route3 != null){		%>
							<select size="1" name="<%=subtblNo%>3">
							<option><%=route1%></option>
				<%
							if(route2 != null)	%>
								<option><%=route2%></option>
				<%		
							if(route3 != null)	%>
								<option selected><%=route3%></option>
			
							</select>	
				<%
						}
				%>
						</td></tr>
				<%		toggle = 2;
					}
					else if(toggle == 2){
				%>
						<tr><td width="6%" bgcolor="#FFFFFF" align="center"><font face="Times New Roman" color="#000000" size="2"><%=subtblNo%></font></td>
						<td width="15%" bgcolor="#FFFFFF" align="center"><font face="Times New Roman" color="#000000" size="2"><%=RepName%></font></td>
						<td width="34%" bgcolor="#FFFFFF"><font face="Times New Roman" color="#000000" size="2">Table <%=sr_no%> - <%=subtbl%></font></td>
						<td width="15%" bgcolor="#FFFFFF">
						<select size="1" name="<%=subtblNo%>l">
						<option selected><%=route1%></option>
				<%		if(route2 != null)		%>	
							<option><%=route2%></option>
				<%	
						if(route3 != null)
				%>			<option><%=route3%></option>
						</select></td>	
						<td width="15%" bgcolor="#FFFFFF">- 
				<%		if(route2 != null){		%>
							<select size="1" name="<%=subtblNo%>2">
							<option><%=route1%></option>
							<option selected><%=route2%></option>
				<%	
							if(route3 != null)
				%>				<option><%=route3%></option>
							</select>	
				<%
						}
				%>
						</td>
						<td width="15%" bgcolor="#FFFFFF">-
				<%
						if(route3 != null){
				%>
							<select size="1" name="<%=subtblNo%>3">
							<option><%=route1%></option>
				<%
							if(route2 != null)
				%>				<option><%=route2%></option>
				<%		
							if(route3 != null)
				%>				<option selected><%=route3%></option>
							</select>	
				<%
						}
				%>
						</td></tr>
				<%
						toggle = 1;
					}
					i++;
				}// while (MYdboBean.getNextRec()){	
				totfiles = i;
			}// (MYdboBean.RunQuery()){
		// if(MYdboBean.checkStatement()){	
		} // if(MYdboBean.checkStatement()){			
	}
	catch(Exception e){
		MYdboBean.takeDown();
		%>
			<script>popMsg('Access database error!!')</script>
		<%
	}
	MYdboBean.takeDown();
	
%>
</table>
	
	<input type="hidden" name="RepName" value="<%=RepName%>">
	<input type="Submit" name="Submit" value="Save">
	
</form>

<p><b><u><a href="<%=STATweb%>RepRouteMapList.jsp" target="main"><font face="Times New Roman" size="3" color="#800080">Back
to Route Report List</font></a></u></b></p>


</body>

</html>

