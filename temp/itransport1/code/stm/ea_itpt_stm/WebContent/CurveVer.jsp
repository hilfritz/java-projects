<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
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
<title>Select curve point version</title>
</head>

<%@ include file="webaddress.jsp"%>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#CCCCFF">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TEWG")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb +"NotAuthorise.html");
	}
	
	else{*/
%>
<p><b><font face="Bookman Old Style" size="3" color="#008080">Select curve point version </font><br>

<form name="EditRphListfrm" method="GET" action="<%=STATweb%>EditCurveInfo.jsp">
  <table border="1" cellpadding="0" cellspacing="0" width="346" bordercolor="#990000">
    <tr>
      <td bgcolor="#000000" width="419" align="center">
        <p><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Version</font></b></td>
    </tr>
	<tr>
      

	<td bgcolor="#FFFFCC" width="419" align="center"><select size="1" name="SelVer">
	<option>0</option>
	<% 
	String curveType = request.getParameter("Type");
	String curvever = request.getParameter("SelVer");
	String showstr="";
	String sql="";
	String filever="";
	int latestver=0;
	
	if(curveType.equals("Eway")){
		sql = "SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='EWAY'";
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						filever = MYdboBean.getStrColumn("VERSION");
						%>
						<option><%=filever%></option>
						<%
					}
					if(filever != null)		latestver = Integer.parseInt(filever)+1;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();	
	}%>
	</select></td></tr>
	<tr>
		<td bgcolor="#C0C0C0" width="419" align="center">
        <p><input type="hidden" name="Type" value="EWAY">
           <input type="hidden" name="LatestVer" value="<%=latestver%>">
           <input type="hidden" name="SelectedVer" value="EditRphListfrm.SelVer.value">
		   <input type="submit" value="OK">
		</td>
    </tr>
	</table>
</form>


</body>

</html>
