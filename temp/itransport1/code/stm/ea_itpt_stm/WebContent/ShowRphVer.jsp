<html>

<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route Version</title>
</head>
<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>LogOff.jsp";
}

function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.html";
}
</script>

<body bgcolor="#FFFFCC">
<%
	String accLevel = (String) session.getAttribute("accLevel"); 
	
	if((accLevel == null) || (Integer.parseInt(accLevel) > 2)){	%>
		<script>popAlert('Unable to view this page!!')</script>			
				
<%
		
		//<meta http-equiv="refresh" content="1; target='_top' url=TMLogOn.html">
	}
	else{
		String routeGroup= request.getParameter("RouteGroup");	
%>

<p><b><font face="Times New Roman"><font size="5" color="#FF0000">Traffic Management
- </font><font size="5" color="#CC6600"> Edit Route File : Group 
 <%=routeGroup%></font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" width="346" bordercolor="#990000">
    <tr>
      <td bgcolor="#FFCCCC" width="323" align="center" height="20"><b><font color="#FF0000" face="Times New Roman" size="3">Version</font></b></td>
      <td bgcolor="#FFCCCC" width="419" align="center" height="20">
        <p align="center"><b><font color="#FF0000" face="Times New Roman" size="3">Date</font></b></td>
      <td bgcolor="#FFCCCC" width="419" align="center" height="20">&nbsp;</td>
    </tr>
	<%	
		String rgname="";
		String update="";
		String routever="";

		String strquery="";
		int i=1;

		//SELECT DISTINCT FILENAME, LAST_UPDATE, VERSION, ROUTE_GROUP FROM dbo.ROUTE_LINK_MAPPING where ROUTE_GROUP='phase2B' order by FILENAME ASC
		//strquery = "SELECT DISTINCT VERSION, ROUTE_GROUP, to_char(LAST_UPDATE,'DD/MM/YYYY') LAST_UPDATE FROM dbo.ROUTE_LINK_MAPPING where ROUTE_GROUP='" ;
		strquery = "SELECT DISTINCT VERSION, ROUTE_GROUP, trunc(LAST_UPDATE) LAST_UPDATE FROM dbo.ROUTE_LINK_MAPPING where ROUTE_GROUP='" ;

		strquery = strquery.concat(routeGroup);
		strquery = strquery.concat("'");

		MYdboBean.setSQLQuery(strquery);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						rgname = MYdboBean.getStrColumn("ROUTE_GROUP");
						if(rgname.equals(routeGroup)){
							update = MYdboBean.getStrColumn("LAST_UPDATE");
							routever= MYdboBean.getStrColumn("VERSION");
						%>
						 <tr>
							<td bgcolor="#FFFFFF" width="323" align="center"><%=routever%></td>
							<td bgcolor="#FFFFFF" width="419" align="center"><%=update%></td>
							<td bgcolor="#FFFFFF" width="419" align="center"><a href="<%=STATweb%>EditRph.jsp?RouteGroup=<%=routeGroup%>&Ver=<%=routever%>">Edit</a></td>
						</tr>
						<%
						}// if()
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
		%>
   
    
  </table>

<p><b><u><a href="<%=STATweb%>RouteList.jsp"><font face="Times New Roman" size="3" color="#800080">Back
to Route Type Listing</font></a></u></b></p>
<%
	}
%>
</body>
</html>
