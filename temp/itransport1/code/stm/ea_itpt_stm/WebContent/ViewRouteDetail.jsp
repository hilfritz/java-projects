<%@ page language="java" import="java.util.Calendar, 
                                 itpt.stm.constants.basecode.FunctionTypeCode,
                                 itpt.stm.DboBean,
                                 itpt.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>TRAFFIC MANAGEMENT - Travel Time (fixed route)</title>

<%@ include file="webspecifics.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="TrafManage.DboBean"></jsp:useBean>

<body background="images/back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/

%>

<form name="RouteDetailFrm" method="POST" action="DisplayRouteDetail.jsp">
  <table border="1" cellpadding="0" cellspacing="0" width="346">
    <tr>
      <td bgcolor="#800080" width="419" align="center">
        <p><font color="#FFFFFF">Version</font></td>
    </tr>
	<tr>
      

	<td bgcolor="#FFFFFF" width="419" align="center"><select size="1" name="SelVer">

<%
	int i=1;
	String ver="";
	String route_no="";
	String route_desc="";
	String category="";
	String sql="";

	sql = "SELECT DISTINCT VERSION FROM dbo.ROUTE_DETAILS order by VERSION";
	
	MYdboBean.setSQLQuery(sql);	// prepare sql
	try{
		MYdboBean.makeConnection();												// connect
		if(MYdboBean.checkStatement()){											// create stmt
			if(MYdboBean.RunQuery()){											// exe. query, get rs
				while(MYdboBean.getNextRec()){									// while get net rec
				ver = MYdboBean.getStrColumn("VERSION");
				%>
					<option><%=ver%></option>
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
	<tr>
		<td bgcolor="#800080" width="419" align="center">
        <input type="submit" value="OK"></td>
    </tr>
</table>
</form>
<p>&nbsp;</p>

<p>&nbsp;</p>

</body>

</html>
