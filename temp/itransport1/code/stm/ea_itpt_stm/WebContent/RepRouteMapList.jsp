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
<title>Traffic Management - Repoprt Route Mapping Configuration Page</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>RouteEditing.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


<!--<body bgcolor="#FFFFCC">-->
<body bgcolor="#ecf0fe">
<%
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
%>
<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
-</font><font face="Times New Roman" size="5" color="#0000FF"> Report Route Mapping Configuration</font></b></p>
<p><font face="Times New Roman" size="5" color="#CC6600">Report Route Mapping List</font></p>
  <table border="1" cellpadding="0" cellspacing="0" width="600" bordercolor="#d0dafd">
	<%	
		String rpname="";
		int i=1;

		MYdboBean.setSQLQuery("SELECT DISTINCT REPORTNAME, S_NO FROM dbo.TM_CONFIG_DATA order by S_NO");	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						rpname = MYdboBean.getStrColumn("REPORTNAME");
					%>
						<tr><td bgcolor="#FFFFFF" width="80%"><font face="Times New Roman"><%=i++%>    </font>    <%=rpname%></td>
						<td bgcolor="#FFFFFF" width="20%" align="center"><a href="<%=STATweb%>RouteMapping.jsp?ReportName=<%=rpname%>"><font face="Times New Roman" align="center">Edit</font></a></td></tr>	
					<%
					}
				}
			}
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

<p><b><u><a href="<%=STATweb%>RouteEditing.jsp" target="main"><font face="Times New Roman" size="3" color="#800080">Back
to Route Editing Menu</font></a></u></b></p>

</body>

</html>
