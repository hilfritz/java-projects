<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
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
<title>Traffic Management - Edit / New Route</title>
<%@ include file="webaddress.jsp"%>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popMsg(msg){
	alert(msg);
	document.location="<%=STATweb%>Template.jsp";
}

function createRoute(){
	document.location="<%=STATweb%>CreateNewRoute.jsp";
}

</script>

<!--<body bgcolor="#FFFFCC">-->
<body bgcolor="#ecf0fe">
<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
-</font><font face="Times New Roman" size="5" color="#0000FF"> Edit / New Route</font></b></p>
<p><font face="Times New Roman" size="5" color="#CC6600">Route Group Listing</font></p>
<div align="left">
<form name="ConfigRouteFrm" method="POST" target="main" action="<%=STATweb%>ShowRouteFile.jsp">
  <table border="1" cellpadding="0" cellspacing="0" width="300" bordercolor="#d0d0f0">
  <tr><td bgcolor="#d0dafd" width="150" height="20">
      <p align="center"><b><font color="#6600CC" face="Bookman Old Style" size="2">Route Group</font></b></p>
    </td>
      <td bgcolor="#d0dafd" width="150" height="20">&nbsp;</td>
   </tr>
	<tr><td bgcolor="#FFFFFF" width="150" align="center">
	<select size="1" name="SelRouteGroup">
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
						<option><%=ph%></option>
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
    </select></td>
	<td bgcolor="#FFFFFF" width="150" height="30" align="center"><font color="#0000FF">&nbsp;<input type="submit" value="Edit" name="B1"></font></td>
	 </tr>
   
  </table>
 </form>
</div>

<p><input type="button" value="Create New Route" name="B3" onclick="javascript:createRoute();"></p>

<p><b><u><a href="<%=STATweb%>RouteEditing.jsp" target="main"><font face="Times New Roman" size="3" color="#800080">Back
to Route Editing Menu</font></a></u></b></p>

</body>

</html>
