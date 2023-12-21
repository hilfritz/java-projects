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
<title>Dispatch Admin Level 2 Page</title>
<base target="main">

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popErrMsg(msg, sel)
{
	alert(msg);
	if(sel == "3")
	{
		document.location="<%=STATweb%>ADM100_AuditTrailCfg.jsp";
	}	
	else
	{
		window.close();
	}
}

function popErrMsg1(msg)
{
	alert(msg);	
}
</script>
</HEAD>


<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
    String userName = (sessionUtil.getUser() != null && sessionUtil.getUser().getUsername() != null) ? sessionUtil.getUser().getUsername() : "";
%>

<%
	String sel;
	
	String temp="";
	String temp1="";
	String chkchar="";
	String selewy;
	String selyr;
	String selmon;
	String selinc;
	String selstartdate;
	String selstarthour;
	String selenddate;
	String selendhour;
	String selreptype;
	String selDisplay;

	String selEffDate="";
	String selstime1="", seletime1="", selstime2="", seletime2="";
	String selstime1hr="",selstime1mi="",seletime1hr="",seletime1mi="";
	int	dataErr=0;
	int chkvalue=0;
	int starti=0;
	int i;

	Calendar cal1 = Calendar.getInstance();
	Calendar cal2 = Calendar.getInstance();
	Calendar cal3 = Calendar.getInstance();
	Calendar cal4 = Calendar.getInstance();

	DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1=null;
	Date date2=null;
	
	// ********** redirect string formattion ************* //
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	
	sel = request.getParameter("Sel");

	if(sel.equals("1")){

		String selmonth = request.getParameter("monthtime");
		String selday	= request.getParameter("daytime");
		selDisplay = request.getParameter("DisplayType");
		
		redstr = REPORTweb;			
		redstr = redstr.concat("?");
		redstr = redstr.concat(Key1);
		redstr = redstr.concat("&report=ADM_InactiveUserSum.rdf");
		redstr = redstr.concat("&p_totalmonth=");
		redstr = redstr.concat(selmonth);
		redstr = redstr.concat("&p_totalday=");
		redstr = redstr.concat(selday);
		redstr = redstr.concat("&destype=cache");
		
		if(selDisplay.equals("CSV")){
			redstr = redstr.concat("&desformat=delimiteddata");}
		else{
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}						
		response.sendRedirect(redstr);
	}
	else if(sel.equals("2")){
		String selgrp	= request.getParameter("selGroup");
		String selusr	= request.getParameter("selUser");
		String selreport = request.getParameter("rptno");
		selDisplay = request.getParameter("DisplayType");
		
		redstr = REPORTweb;			
		redstr = redstr.concat("?");
		redstr = redstr.concat(Key1);
		if(selreport.equals("1")){
			redstr = redstr.concat("&report=ADM_GroupFuncAccessSum.rdf");
			redstr = redstr.concat("&p_group_id=");
			redstr = redstr.concat(selgrp);
		}
		else  
		{
			redstr = redstr.concat("&report=ADM_UserFuncAccessSum.rdf");
			redstr = redstr.concat("&p_user_id=");
			redstr = redstr.concat(selusr);
		}
		redstr = redstr.concat("&destype=cache");
		
		if(selDisplay.equals("CSV")){
			redstr = redstr.concat("&desformat=delimiteddata");}
		else{
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}						
		response.sendRedirect(redstr);	
	}
	else if(sel.equals("3")){
		
		selstartdate	= request.getParameter("datebox1");
		selenddate		= request.getParameter("datebox2");

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Start Date error: Please select a date', 3)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('End Date error: Please select a date', 3)</script>
		<%
		}

		if(dataErr == 0){
			cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
			cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

			cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
			cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
			if(cal1.after(cal2)){
				dataErr = 1;
				%>
				<script>popErrMsg('Date selection error: Start Date later than End Date', 3)</script>
				<%
			}
		}
		
		selstime1hr		= request.getParameter("StartHr");
		selstime1mi		= request.getParameter("StartMi");
		seletime1hr		= request.getParameter("EndHr");
		seletime1mi		= request.getParameter("EndMi");
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstime1hr)*60+Integer.parseInt(selstime1mi);
			int totendmi=Integer.parseInt(seletime1hr)*60+Integer.parseInt(seletime1mi);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 3)</script>
				<%
			}
		}	
	
		if(dataErr == 0){
			selstime1		= selstime1hr;
			selstime1		= selstime1.concat(":");
			selstime1		= selstime1.concat(selstime1mi);
			seletime1		= seletime1hr;
			seletime1		= seletime1.concat(":");
			seletime1		= seletime1.concat(seletime1mi);
			selDisplay = request.getParameter("DisplayType");
			
			String selreport = request.getParameter("rptno");
			redstr = REPORTweb;			
			redstr = redstr.concat("?");
			redstr = redstr.concat(Key1);
			
			if(selreport.equals("1")){
				redstr = redstr.concat("&report=ADM_AuditTrail_Action.rdf");
			}
			else  
			{
				redstr = redstr.concat("&report=ADM_AuditTrail_Frequency.rdf");
			}
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&p_stime=");
			redstr = redstr.concat(selstime1);
			redstr = redstr.concat("&p_etime=");
			redstr = redstr.concat(seletime1);
			redstr = redstr.concat("&destype=cache");
			
			if(selDisplay.equals("CSV")){
				redstr = redstr.concat("&desformat=delimiteddata");}
			else{
				redstr = redstr.concat("&desformat=");
				redstr = redstr.concat(selDisplay);
			}						
			response.sendRedirect(redstr);	
		}
	}

%>

</BODY>
</HTML>




