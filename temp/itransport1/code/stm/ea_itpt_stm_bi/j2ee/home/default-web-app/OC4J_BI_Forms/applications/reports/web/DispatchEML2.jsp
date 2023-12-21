<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Dispatch EMAS Level 2 Page</title>
<base target="main">
</HEAD>

<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="itransport.stm.*, java.io.*, java.util.*, java.text.*, java.lang.*, java.text.SimpleDateFormat"%>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popErrMsg(msg, sel)
{
	
	//window.opener="self";
	alert(msg); 
	window.close();
	/*
	if(sel == 2)		document.location="<%=STATweb%>EMAS202_TowServCfg.jsp";
	else if(sel == 8)	document.location="<%=STATweb%>EMAS208_SttCalCfg.jsp";
	else if(sel == 9)	document.location="<%=STATweb%>EMAS209_StatusChgCfg.jsp";
	else if(sel == 15)	document.location="<%=STATweb%>EMAS215_OpLogCfg.jsp";
	else if(sel == 16)	document.location="<%=STATweb%>EMAS216_TechAlarmCfg.jsp";
	else if(sel == 17)	document.location="<%=STATweb%>EMAS217_HisIRCfg.jsp";
	else if(sel == 18)	document.location="<%=STATweb%>EMAS218_PMCSCfg.jsp";
	else if(sel == 19)	document.location="<%=STATweb%>EMAS219_FELSCfg.jsp";
	else if(sel == 20)	document.location="<%=STATweb%>EMAS220_TrfAlertCfg.jsp";
	else if(sel == 21){
		//document.location="<%=STATweb%>EMAS221_ITEquipFault.jsp";
		window.close();
	}
	else if(sel==24) {
		document.location="<%=STATweb%>EMAS24_VolCfg.jsp";
	}
	*/
}

</script>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 

	String deptId = (String) session.getAttribute("deptId");
	String userName = (String) session.getAttribute("userId");
	 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){

%>

<%@ include file="SetActiveTime.jsp"%>

<%
	String sel;
	String selewy;
	String selyr;
	String selmon;
	String seldate;
	String selinc;
	String selstartdate;
	String selstarthour;
	String selstarthr;
	String selstartmi;
	String selenddate;
	String selendhour;
	String selendhr;
	String selendmi;
	String selreptype;
	String selEqtType;
	String EqtType;
	
	String selDisplay;
	String selMTS1, selMTS2, selMTS3, selMTS4, selMTS5;
	String selMTS6, selMTS7, selMTS8, selMTS9, selMTS10, selMTS11;
	String selInterval;
	String selSource;
	String p_mcode;
	int    dataErr=0;
	int chkvalue=0;
	SimpleDateFormat simpleDate = new SimpleDateFormat("yyyyMMdd");

	Calendar cal1 = Calendar.getInstance();
	Calendar cal2 = Calendar.getInstance();
	Calendar cal3 = Calendar.getInstance();

	DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1, date2;

	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		Calendar startCal = null;
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		String selDateType = request.getParameter("DateType");
		String selWeek = request.getParameter("SelWeek");
		//select year and month
		if (selDateType.equals("YearMon"))
		{
			startCal = Calendar.getInstance();
			startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
			selstartdate = simpleDate.format(startCal.getTime());
			startCal.add(Calendar.MONTH,1);
			selenddate = simpleDate.format(startCal.getTime());
		}
		else
		{
			startCal = Calendar.getInstance();
			int mIndex = selWeek.indexOf("-");
			int mDate = Integer.parseInt(selWeek.substring(0,mIndex));
			startCal.set(Calendar.DAY_OF_MONTH,mDate);
			startCal.set(Calendar.HOUR,0);
			startCal.set(Calendar.MINUTE,0);
			selstartdate = simpleDate.format(startCal.getTime());
			mDate = Integer.parseInt(selWeek.substring(mIndex+1));
			if (mDate==31)
			{
				startCal.set(Calendar.DAY_OF_MONTH,1);
				startCal.add(Calendar.MONTH,1);
			}
			else
			{
				startCal.set(Calendar.DAY_OF_MONTH,mDate+1);
			}
			selenddate = simpleDate.format(startCal.getTime());
		}
		//selDisplay = request.getParameter("DisplayType");
		//response.sendRedirect("IRReport.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&Display=" + selDisplay);
		//response.sendRedirect("IRReport.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&Display=" + selDisplay);
		response.sendRedirect(STATweb + "IRReport.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&SelStartDate=" + selstartdate + "&SelEndDate=" + selenddate);
	}
	else if(sel.equals("2")){
		seldate = request.getParameter("datebox1");
		selDisplay = request.getParameter("DisplayType");
		
		try {
			date1 = (Date)formatter.parse(seldate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Date error: Please select a date', 2)</script>
		<%
		}

		if(dataErr == 0)
			response.sendRedirect(STATweb + "TowServiceRep.jsp?SelDate=" + seldate + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("3")){
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		//selreptype = request.getParameter("SelRepType");
		selDisplay = request.getParameter("DisplayType");
		//response.sendRedirect(STATweb + "OpReport.jsp?SelRepType=" + selreptype + "&SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
		response.sendRedirect(STATweb + "OpReport.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("4")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		//selreptype = request.getParameter("SelRepType");
		selDisplay = request.getParameter("DisplayType");
		//response.sendRedirect(STATweb + "TunOpRep.jsp?SelRepType=" + selreptype + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selDisplay);
		response.sendRedirect(STATweb + "TunOpRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("5")){
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		response.sendRedirect(STATweb + "LateCaseRep.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon);
	}
	else if(sel.equals("6")){
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		response.sendRedirect(STATweb + "TunLateCaseRep.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon);
	}
	else if(sel.equals("7")){
		Calendar startCal = null;
                selyr = request.getParameter("SelYear");
                selmon = request.getParameter("SelMonth");
                String selDateType = request.getParameter("DateType");
                String selWeek = request.getParameter("SelWeek");
                selDisplay = request.getParameter("DisplayType");
                
                //select year and month
                if (selDateType.equals("YearMon"))
                {
                        startCal = Calendar.getInstance();
                        startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
                        selstartdate = simpleDate.format(startCal.getTime());
                        startCal.add(Calendar.MONTH,1);
                        selenddate = simpleDate.format(startCal.getTime());
				response.sendRedirect(STATweb + "SumEwyRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&SelStartDate=" + selstartdate + "&SelEndDate=" + selenddate + "&DisplayType=" + selDisplay + "&DateType=" + selDateType );

                }
                else
                {
                       /* startCal = Calendar.getInstance();
                        int mIndex = selWeek.indexOf("-");
                        int mDate = Integer.parseInt(selWeek.substring(0,mIndex));
                        startCal.set(Calendar.DAY_OF_MONTH,mDate);
                        startCal.set(Calendar.HOUR,0);
                        startCal.set(Calendar.MINUTE,0);
                        selstartdate = simpleDate.format(startCal.getTime());
                        mDate = Integer.parseInt(selWeek.substring(mIndex+1));
                        if (mDate==31)
                        {
                                startCal.set(Calendar.DAY_OF_MONTH,1);
                                startCal.add(Calendar.MONTH,1);
                        }
                        else
                        {
                                startCal.set(Calendar.DAY_OF_MONTH,mDate+1);
                        }
                        selenddate = simpleDate.format(startCal.getTime());*/
			response.sendRedirect(STATweb + "SumEwyRep.jsp?SelWeek=" + selWeek + "&DisplayType=" + selDisplay + "&DateType=" + selDateType );

                }

		
		//response.sendRedirect(STATweb + "SumEwyRep.jsp?SelRepType=" + selreptype + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selDisplay);
		/*response.sendRedirect(STATweb + "SumEwyRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&SelStartDate=" + selstartdate + "&SelEndDate=" + selenddate + "&DateType=" + selDateType);*/
	}
	else if(sel.equals("8")){
		selewy = request.getParameter("SelExpWay");
		selreptype = request.getParameter("SelType");
		selDisplay = request.getParameter("DisplayType");
		selstartdate = request.getParameter("datebox1");
		selstarthour = request.getParameter("StartHour");
		selenddate = request.getParameter("datebox2");
		selendhour = request.getParameter("EndHour");
		selinc = request.getParameter("InciType");

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 8)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 8)</script>
		<%
		}

		if(dataErr == 0){
			cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
			cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));

			cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
			cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));

			//if(cal1.get(Calendar.DAY_OF_YEAR) - cal2.get(Calendar.DAY_OF_YEAR) > 0){
			if(cal1.after(cal2)){
				dataErr = 1;
				%>
				<script>popErrMsg('Date selection error: Start Date later than End Date', 8)</script>
				<%
			}
		}
		if(dataErr == 0){
			response.sendRedirect(STATweb + "SttCalRep.jsp?SelExpWay=" + selewy + "&SelType=" + selreptype + "&SelStartDate=" + selstartdate
			+ "&SelStartHour=" + selstarthour + "&SelEndDate=" + selenddate + "&SelEndHour=" + selendhour + "&InciType=" + selinc + "&DisplayType=" + selDisplay);
		}
	}
	else if(sel.equals("9")){
		selstartdate = request.getParameter("datebox1");
		selstarthour = request.getParameter("StartHour");
		selenddate = request.getParameter("datebox2");
		selendhour = request.getParameter("EndHour");
		selDisplay = request.getParameter("DisplayType");

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 9)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 9)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 9)</script>
				<%
			}
		}
		if(dataErr == 0){
			response.sendRedirect(STATweb + "StatusChgRep.jsp?SelStartDate=" + selstartdate
			+ "&SelStartHour=" + selstarthour + "&SelEndDate=" + selenddate + "&SelEndHour=" + selendhour + "&DisplayType=" + selDisplay);
		}
	}
	else if(sel.equals("10")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selDisplay = request.getParameter("DisplayType");
		response.sendRedirect(STATweb + "EwyCrewRep.jsp?SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("11")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selDisplay = request.getParameter("DisplayType");
		response.sendRedirect(STATweb + "TunCrewRep.jsp?SelYear=" + selyr +"&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("12")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selDisplay = request.getParameter("DisplayType");
		response.sendRedirect(STATweb + "BDownRep.jsp?SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("13")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selDisplay = request.getParameter("DisplayType");
		response.sendRedirect(STATweb + "AccEwyRep.jsp?SelYear=" + selyr +"&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("14")){
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selDisplay = request.getParameter("DisplayType");
		
		try {
                        date1 = (Date)formatter.parse(selstartdate);
                } catch (ParseException e) {
                        dataErr = 1;
                %>
                        <script>popErrMsg('Starting Date error: Please select a date', 9)</script>
                <%
                }

                try {
                        date1 = (Date)formatter.parse(selenddate);
                } catch (ParseException e) {
                        dataErr = 1;
                %>
                        <script>popErrMsg('Ending Date error: Please select a date', 9)</script>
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
                                <script>popErrMsg('Date selection error: Start Date later than End Date', 9)</script>
                                <%
                        }
                }
                if(dataErr == 0){
                        response.sendRedirect(STATweb + "AllAccRep.jsp?SelExpWay=" + selewy + "&SelStartDate=" + selstartdate
                        + "&SelEndDate=" + selenddate);
                }
	}
	else if(sel.equals("15")){
		selreptype = request.getParameter("SelType");
		selDisplay = request.getParameter("DisplayType");
		selstartdate = request.getParameter("datebox1");
		selstarthr = request.getParameter("StartHr");
		selstartmi = request.getParameter("StartMi");
		selenddate = request.getParameter("datebox2");
		selendhr = request.getParameter("EndHr");
		selendmi = request.getParameter("EndMi");

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 15)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 15)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 15)</script>
				<%
			}
		}
		if(dataErr == 0){
			response.sendRedirect(STATweb + "OpLogRep.jsp?SelType=" + selreptype + "&SelStartDate=" + selstartdate
			+ "&SelStartHour=" + selstarthr + selstartmi + "&SelEndDate=" + selenddate + "&SelEndHour=" + selendhr + selendmi + "&DisplayType=" + selDisplay);
		}
	}
	else if(sel.equals("16")){
		selEqtType = request.getParameter("EqtType");
		selDisplay = request.getParameter("DisplayType");
		selstartdate = request.getParameter("datebox1");
		selstarthour = request.getParameter("StartHr");
		selstartmi = request.getParameter("StartMi");
		selenddate = request.getParameter("datebox2");
		selendhour = request.getParameter("EndHr");
		selendmi = request.getParameter("EndMi");

		selstartdate = selstartdate.concat(" ");
		selstartdate = selstartdate.concat(selstarthour);
		selstartdate = selstartdate.concat(":");
		selstartdate = selstartdate.concat(selstartmi);
		
		selenddate = selenddate.concat(" ");
		selenddate = selenddate.concat(selendhour);
		selenddate = selenddate.concat(":");
		selenddate = selenddate.concat(selendmi);

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 16)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 16)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 16)</script>
				<%
			}
		}
		if(dataErr == 0){
			if(selEqtType.equals("Eway")){
				EqtType = request.getParameter("EwayType");	
			}
			else if(selEqtType.equals("Tun")){
				EqtType = request.getParameter("TunType");	
			}
			else{
				EqtType = "All";
			}
		
			response.sendRedirect(STATweb + "TechAlarmRep.jsp?SelType=" + EqtType + 
			"&P_SDate=" + selstartdate + "&P_EDate=" + selenddate + "&DisplayType=" + selDisplay);
		//response.sendRedirect("TechAlarmRep.jsp");
		}
	}
	else if(sel.equals("17")){
		selEqtType = request.getParameter("SelType");
		selDisplay = request.getParameter("DisplayType");
		selstartdate = request.getParameter("datebox1");
		selstarthour = request.getParameter("StartHr");
		selstartmi = request.getParameter("StartMi");
		selenddate = request.getParameter("datebox2");
		selendhour = request.getParameter("EndHr");
		selendmi = request.getParameter("EndMi");

		selstartdate = selstartdate.concat(" ");
		selstartdate = selstartdate.concat(selstarthour);
		selstartdate = selstartdate.concat(":");
		selstartdate = selstartdate.concat(selstartmi);
		
		selenddate = selenddate.concat(" ");
		selenddate = selenddate.concat(selendhour);
		selenddate = selenddate.concat(":");
		selenddate = selenddate.concat(selendmi);

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 17)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 17)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 17)</script>
				<%
			}
		}
		if(dataErr == 0){
			response.sendRedirect(STATweb + "HisIRRep.jsp?SelType=" + selEqtType + 
			"&P_SDate=" + selstartdate + "&P_EDate=" + selenddate + "&DisplayType=" + selDisplay);
		}
	}
	else if(sel.equals("18")){
		String selvalue="", eqtid="", eqtname="";

		selvalue = request.getParameter("SelType");
		selstartdate = request.getParameter("datebox1");
		
		int mIndex = selvalue.indexOf("-");
		eqtid = selvalue.substring(0,mIndex).trim();
		eqtname = selvalue.substring(mIndex+2, selvalue.length()).trim();

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
		
			<script>popErrMsg('Measure Date error: Please select a date', 18)</script>
		<%
		}

		if(dataErr == 0)
		//response.sendRedirect("PMCScurveRep.jsp?SelType=" + selreptype + "&MTS1=" + selMTS1
		//	+ "&MTS2=" + selMTS2 + "&MTS3=" + selMTS3 + "&MTS4=" + selMTS2 + "&MTS5=" + selMTS5 + "&SelDate=" + selstartdate );

		response.sendRedirect(STATweb + "PMCScurveRep.jsp?EqtID=" + eqtid + "&EqtName=" + eqtname + "&date1=" + selstartdate);
		
	}
	else if(sel.equals("19")){
		selreptype = request.getParameter("SelType");
		selDisplay = request.getParameter("DisplayType");
		selMTS1 = request.getParameter("PMCODE1");
		selMTS2 = request.getParameter("PMCODE2");
		selMTS3 = request.getParameter("PMCODE3");
		selMTS4 = request.getParameter("PMCODE4");
		selMTS5 = request.getParameter("PMCODE5");
		selMTS6 = request.getParameter("PMCODE6");
		selMTS7 = request.getParameter("PMCODE7");
		selMTS8 = request.getParameter("PMCODE8");
		selMTS9 = request.getParameter("PMCODE9");
		selMTS10 = request.getParameter("PMCODE10");
		selMTS11 = request.getParameter("PMCODE11");
		
		selstartdate = request.getParameter("datebox1");
		selInterval = request.getParameter("SelInterval");

		if(selMTS1 == null)	selMTS1 = "0";
		if(selMTS2 == null)	selMTS2 = "0";
		if(selMTS3 == null)	selMTS3 = "0";
		if(selMTS4 == null)	selMTS4 = "0";
		if(selMTS5 == null)	selMTS5 = "0";
		if(selMTS6 == null)	selMTS6 = "0";
		if(selMTS7 == null)	selMTS7 = "0";
		if(selMTS8 == null)	selMTS8 = "0";
		if(selMTS9 == null)	selMTS9 = "0";
		if(selMTS10 == null)	selMTS10 = "0";
		if(selMTS11 == null)	selMTS11 = "0";
		
		p_mcode = selMTS1.concat(selMTS2);
		p_mcode = p_mcode.concat(selMTS3);
		p_mcode = p_mcode.concat(selMTS4);
		p_mcode = p_mcode.concat(selMTS5);
		p_mcode = p_mcode.concat(selMTS6);
		p_mcode = p_mcode.concat(selMTS7);
		p_mcode = p_mcode.concat(selMTS8);
		p_mcode = p_mcode.concat(selMTS9);
		p_mcode = p_mcode.concat(selMTS10);
		p_mcode = p_mcode.concat(selMTS11);

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Measure Date error: Please select a date', 19)</script>
		<%
		}

		if(dataErr == 0)
		response.sendRedirect(STATweb + "FELScurveRep.jsp?SelType=" + selreptype + "&P_MCode=" + p_mcode
			+ "&SelDate=" + selstartdate + "&Interval=" + selInterval);
	}
	else if(sel.equals("20")){
		selSource = request.getParameter("SelSource");
		selDisplay = request.getParameter("DisplayType");
		selstartdate = request.getParameter("datebox1");
		selstarthour = request.getParameter("StartHr");
		selstartmi = request.getParameter("StartMi");
		selenddate = request.getParameter("datebox2");
		selendhour = request.getParameter("EndHr");
		selendmi = request.getParameter("EndMi");
		
		selstartdate = selstartdate.concat(" ");
		selstartdate = selstartdate.concat(selstarthour);
		selstartdate = selstartdate.concat(":");
		selstartdate = selstartdate.concat(selstartmi);
		
		selenddate = selenddate.concat(" ");
		selenddate = selenddate.concat(selendhour);
		selenddate = selenddate.concat(":");
		selenddate = selenddate.concat(selendmi);
				
		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 20)</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 20)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 20)</script>
				<%
			}
		}
		if(dataErr == 0){
			response.sendRedirect(STATweb + "TrfAlertRep.jsp?Source=" + selSource + 
			"&P_SDate=" + selstartdate + "&P_EDate=" + selenddate + "&DisplayType=" + selDisplay);
		
			
		}
		
	}
	else if(sel.equals("21")){
		seldate = request.getParameter("datebox1");
		selreptype = request.getParameter("selType");
		//selDisplay = request.getParameter("DisplayType");
		try {
			date1 = (Date)formatter.parse(seldate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Report Date error: Please select a date', 21)</script>
		<%
		}

		if(dataErr == 0)
		response.sendRedirect(STATweb + "ITEquipFaultRep.jsp?SelType=" + selreptype + "&SelDate=" + seldate);
	}
	
	
	else if(sel.equals("24")){
		
		
		
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		
	
		try {
			date1 = (Date)formatter.parse(selstartdate);
			date1 =(Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Report Date error: Please select start date and end date', 24)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 24)</script>
				<%
			}
			cal3=cal1;
                        cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_MONTH));
                        if(cal3.before(cal2)) {
                        	dataErr = 1;
                                %>
                                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 24)</script>
                                <%
                                }

		}
		
		
		if(dataErr == 0){
		
		
			String dbid = Key1;
        		String redstr = "";
        		redstr = REPJSPweb;
		
			selreptype = request.getParameter("RepType");
		
			String selExway=request.getParameter("SelEwayName");
			
			String selDir1=request.getParameter("dir1");
			String selDir2=request.getParameter("dir2");
			
			String selCamId1=request.getParameter("SelCamId1");
			String selCamId2=request.getParameter("SelCamId2");
			
			
			if (selreptype.equals("P"))
        			redstr = redstr.concat("emas24_PeakHrsVol.jsp?");
        		else
        			redstr = redstr.concat("emas24_DailyVol.jsp?");
        		
        		redstr = redstr.concat(dbid);
        		redstr = redstr.concat("&p_sdate=");
        		redstr = redstr.concat(selstartdate);
        		redstr = redstr.concat("&p_edate=");
        		redstr = redstr.concat(selenddate);
        		redstr = redstr.concat("&p_exway=");
        		redstr = redstr.concat(selExway);
        		redstr = redstr.concat("&p_dir1=");
        		redstr = redstr.concat(selDir1);
        		redstr = redstr.concat("&p_dir2=");
        		redstr = redstr.concat(selDir2);
        		
			redstr = redstr.concat("&p_camera1=");
        		redstr = redstr.concat(selCamId1);
        		redstr = redstr.concat("&p_camera2=");
        		redstr = redstr.concat(selCamId2);
        		
        		        		

        		redstr = redstr.concat("&destype=cache");
        		response.sendRedirect(redstr);


		}
	
	}
		
	else if(sel.equals("25")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		response.sendRedirect(REPJSPweb +"FCTOperation.jsp?"+Key1+"&p_mon3="+selyr+selmon+"&destype=cache");

	}

	}


	else{
%>
		<script>popMsg('Request denied!!')</script>
<%
	}

%>


</BODY>
</HTML>




