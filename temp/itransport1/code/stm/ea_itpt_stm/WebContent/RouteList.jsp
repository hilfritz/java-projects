<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Edit / New Route</title>
</head>
<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.html";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>Template.html";
}

</script>

<body bgcolor="#FFFFCC">
<%
	String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	
	%>
		<script>popAlert('You are not authorised to perform this operation!!')</script>			
	<%
		
	}
	else{	
%>
<p><b><font face="Times New Roman" size="5" color="#FF3300">Traffic Management
-</font><font face="Times New Roman" size="5" color="#CC6600"> Edit / New Route</font></b></p>
<p><font face="Times New Roman" size="5" color="#CC6600">Route Group Listing</font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;<a href="CreateNewRoute.htm" target="main"> Create New Route</a></p>
<div align="left">
<form>
  <table border="1" cellpadding="0" cellspacing="0" width="300" bordercolor="#990000">
  <tr><td bgcolor="#FFCCCC" width="150" height="20">
      <p align="center"><b><font color="#FF0000" face="Bookman Old Style" size="2">Route Group</font></b></p>
    </td>
      <td bgcolor="#FFCCCC" width="150" height="20">&nbsp;</td>
   </tr>
	<%	
		String ph="";
			
		MYdboBean.setSQLQuery("SELECT DISTINCT ROUTE_GROUP FROM dbo.ROUTE_LINK_MAPPING");	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						ph = MYdboBean.getStrColumn("ROUTE_GROUP");
					%>
						<tr><td bgcolor="#FFFFFF" width="150" align="center"><%=ph%></td>
					    <td bgcolor="#FFFFFF" width="150" height="30" align="center"><font color="#0000FF">&nbsp;<a href="<%=STATweb%>ShowRphVer.jsp?RouteGroup=<%=ph%>">Edit</a></font></td>
					    </tr>
					<%
					}
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
	%>
    
  </table>
 </form>
</div>

<p><b><u><a href="<%=STATweb%>TrfManageRepList.jsp" target="main"><font face="Times New Roman" size="3" color="#800080">Back
to Traffic Management Report List</font></a></u></b></p>

<%
	}
%>

</body>

</html>
