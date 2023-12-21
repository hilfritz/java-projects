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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), null, rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EMAS - Major Activity Comments Page</title>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function cancelEdit(){
	window.close();
}

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=EMASReport%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body bgcolor="#FFFFCC">

<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(EMASReport + "CheckNull.jsp");
	}
	else if(!deptId.equals("EMAS")&&(!deptId.equals("ITSC"))&&(!deptId.equals("STAT"))){
		response.sendRedirect(EMASReport + "NotAuthorise.html");
	}
	
	else{*/
		String selmon=request.getParameter("SelMonth");
		String selDisplay=request.getParameter("DisplayType");
		String strsql="";
		String yyyymm="";
		String major="";
		String event="";
		/*java.util.Calendar currcal = java.util.Calendar.getInstance();
		int currMon = currcal.get(currcal.MONTH);
		int currYer = currcal.get(currcal.YEAR);
		currMon = currMon + 1;

		yyyymm = "" + currYer;
		yyyymm = yyyymm.concat("" + currMon);
		*/
		out.println("Month: " + selmon + "<br>");

		strsql = "SELECT * FROM dbo.EMAS24_COMMENTS WHERE YYYYMM='";
		strsql = strsql.concat(selmon);
		strsql = strsql.concat("'");

		MYdboBean.setSQLQuery(strsql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					if(MYdboBean.getNextRec()){									// while get net rec
						major = MYdboBean.getStrColumn("MAJOR_ACTIVITY");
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

<p><b><font face="Bookman Old Style" size="3" color="#FF0000">Comments for
Major Maintenance Activity : </font><br>

<font face="Times New Roman" size="2" color="#000000">
<%
	out.println("<textarea rows=25 name=EventComment cols=98>" + major + "</textarea><br>");
%>
</font>

</form>
</b>
	
</body>

</html>



