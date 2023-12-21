<%@ page language="java" import="java.util.Calendar,
                                 java.util.Date,
                                 java.text.DateFormat,
								 java.text.ParseException,
								 java.text.SimpleDateFormat,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>

<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;
%>
<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Dispatch GLIDE Level 2 Page</title>
<base target="main">
<%@ include file="webaddress.jsp" %>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popErrMsg(msg, sel)
{
	alert(msg);
	
	if ("1".indexOf(new Number(sel).toString()) != -1)
	{
		history.go(-1);
	}
	else
	{
		window.close();
	}

	//if(sel == 1)		document.location="<%=STATweb%>GLIDE301_DailyCfg.jsp";
	//else if(sel == 2){
	//	//document.location="<%=STATweb%>GLIDE302_BOFYCfg.jsp";
	//	window.close();
	//}
}
</script>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	/*String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("GLIDE")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>

<%
	String sel;
	String selewy;
	String selyr;
	String selmon;
	String seldate;
	String selinc;
	String selstartdate;
	String selstarthour;
	String selenddate;
	String selendhour;
	String selreptype;
	String selinterval;
	int	dataErr=0;
	int chkvalue=0;

	DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1;

	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		seldate = request.getParameter("datebox1");
		selreptype = request.getParameter("DisplayType");
		try {
			date1 = (Date)formatter.parse(seldate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Report Date error: Please select a date', 1)</script>
		<%
		}

		if(dataErr == 0)
		response.sendRedirect(STATweb + "DailyRep.jsp?SelDate=" + seldate + "&DisplayType=" + selreptype);
	}
	else if(sel.equals("2")){
		seldate = request.getParameter("datebox1");
		try {
			date1 = (Date)formatter.parse(seldate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Report Date error: Please select a date', 2)</script>
		<%
		}

		if(dataErr == 0)
		response.sendRedirect(STATweb + "BOFYRep.jsp?SelDate=" + seldate);
	}
	else if(sel.equals("3")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		response.sendRedirect(STATweb + "TrfLightRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon);
	}
	else if(sel.equals("4")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selreptype = request.getParameter("DisplayType");
		response.sendRedirect(STATweb + "TelcomRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selreptype);
	}
	else if(sel.equals("5")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selreptype = request.getParameter("DisplayType");
		response.sendRedirect(STATweb + "MaintainRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selreptype);
	}
	else if(sel.equals("6")){
		String sq = request.getParameter("R1");
		String quarter="";			
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		
		if(sq != null && sq.equals("Quarter")){
			quarter=request.getParameter("SelQuarter");
		//	response.sendRedirect(STATweb + "DetectorRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon);
		}
		response.sendRedirect(STATweb + "DetectorRep.jsp?Quarter=" + quarter);
		
	}

	else if(sel.equals("7")){
		String sq = request.getParameter("R1");
		selinterval = request.getParameter("SelInterval");
		
		response.sendRedirect(STATweb + "SAFaultDetRep.jsp?Interval=" + selinterval + "&Comp=" + sq); 
	}
%>

</BODY>
</HTML>




