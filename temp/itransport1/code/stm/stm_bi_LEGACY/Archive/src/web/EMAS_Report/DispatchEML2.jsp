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
<title>Dispatch EMAS Level 2 Page</title>
<base target="main">

<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=EMASReport%>Template.jsp";
}

function popErrMsg(msg, sel)
{
	alert(msg); 
	if ("2,3,4,7,9,10,12,13,16,17,26,27".indexOf(new Number(sel).toString()) != -1)
	{
		history.go(-1);
	}
	else
	{
		window.close();
	}
}
</script>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">
<% 
	/*String deptId = (String) session.getAttribute("deptId");
	String userName = (String) session.getAttribute("userId");
	 
	if(deptId == null){
		response.sendRedirect(EMASReport + "CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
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
	String selstarthr;
	String selstartmi;
	String selenddate;
	String selendhour;
	String selendhr;
	String selendmi;
	String selreptype;
	String selEqtType;
	String EqtType;
	String selDirection;
	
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

    //TODO
	//Overwrite the Key1 variable based on the date selection criteria --> userid=user/password@oracleSID

	if(sel.equals("1"))
	{
		Calendar startCal = null;
		Calendar lastwk = null;
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		String selDateType = request.getParameter("DateType");
		String selWeek = request.getParameter("SelWeek");
		//select year and month 
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH),currentCal.get(Calendar.DAY_OF_MONTH)); 
		if (selDateType.equals("YearMon"))
		{
			startCal = Calendar.getInstance();
			startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
			if(startCal.after(currentCal)){
				dataErr=1;	
				%>
				<script>popErrMsg('Selected month is after current month', 1)</script>
				<%
			}
			selstartdate = simpleDate.format(startCal.getTime());
			startCal.add(Calendar.MONTH,1);
			selenddate = simpleDate.format(startCal.getTime());
		}
		else
		{
			lastwk = Calendar.getInstance();
			int maxdays = lastwk.getActualMaximum(Calendar.DAY_OF_MONTH);
		
			startCal = Calendar.getInstance();
			int mIndex = selWeek.indexOf("-");
			int mDate = Integer.parseInt(selWeek.substring(0,mIndex));
			startCal.set(Calendar.DAY_OF_MONTH,mDate);
			startCal.set(Calendar.HOUR,0);
			startCal.set(Calendar.MINUTE,0);
			if(startCal.after(currentCal)){
				dataErr=1;
				%>
				<script>popErrMsg('Selected week is after current week', 1)</script>
				<%
			}			
			
			selstartdate = simpleDate.format(startCal.getTime());
			mDate = Integer.parseInt(selWeek.substring(mIndex+1));
			if (mDate==maxdays)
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
		if(dataErr==0){
		String redstr = REPJSPweb;
		redstr = redstr.concat("EMAS_ELS_OtherInfo.jsp?");
		redstr = redstr.concat(Key1);
		redstr = redstr.concat("&p_selectedroad=");
		redstr = redstr.concat(selewy);
		redstr = redstr.concat("&p_selectedsdate=");
		redstr = redstr.concat(selstartdate);
		redstr = redstr.concat("&p_selectededate=");
		redstr = redstr.concat(selenddate);
		redstr = redstr.concat("&p_startpoint1=");
		redstr = redstr.concat(request.getParameter("start1"));
		redstr = redstr.concat("&p_startpoint2=");
		redstr = redstr.concat(request.getParameter("start2"));
		redstr = redstr.concat("&p_startpoint3=");
		redstr = redstr.concat(request.getParameter("start3"));
		redstr = redstr.concat("&p_startpoint4=");
		redstr = redstr.concat(request.getParameter("start4"));
		redstr = redstr.concat("&p_startpoint5=");
		redstr = redstr.concat(request.getParameter("start5"));
		redstr = redstr.concat("&p_endpoint1=");
		redstr = redstr.concat(request.getParameter("end1"));
		redstr = redstr.concat("&p_endpoint2=");
		redstr = redstr.concat(request.getParameter("end2"));
		redstr = redstr.concat("&p_endpoint3=");
		redstr = redstr.concat(request.getParameter("end3"));
		redstr = redstr.concat("&p_endpoint4=");
		redstr = redstr.concat(request.getParameter("end4"));
		redstr = redstr.concat("&p_endpoint5=");
		redstr = redstr.concat(request.getParameter("end5"));
		redstr = redstr.concat("&p_response1=");
		redstr = redstr.concat(request.getParameter("res1"));
		redstr = redstr.concat("&p_response2=");
		redstr = redstr.concat(request.getParameter("res2"));
		redstr = redstr.concat("&p_response3=");
		redstr = redstr.concat(request.getParameter("res3"));
		redstr = redstr.concat("&p_response4=");
		redstr = redstr.concat(request.getParameter("res4"));
		redstr = redstr.concat("&p_response5=");
		redstr = redstr.concat(request.getParameter("res5"));
		redstr = redstr.concat("&p_clearance1=");
		redstr = redstr.concat(request.getParameter("clr1"));
		redstr = redstr.concat("&p_clearance2=");
		redstr = redstr.concat(request.getParameter("clr2"));
		redstr = redstr.concat("&p_clearance3=");
		redstr = redstr.concat(request.getParameter("clr3"));
		redstr = redstr.concat("&p_clearance4=");
		redstr = redstr.concat(request.getParameter("clr4"));
		redstr = redstr.concat("&p_clearance5=");
		redstr = redstr.concat(request.getParameter("clr5"));
		redstr = redstr.concat("&destype=cache");
	
		response.sendRedirect(redstr);
		}
		//response.sendRedirect(EMASReport + "IRReport.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&SelStartDate=" + selstartdate + "&SelEndDate=" + selenddate);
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

		/*if(dataErr == 0)
			response.sendRedirect(EMASReport + "TowServiceRep.jsp?SelDate=" + seldate + "&DisplayType=" + selDisplay); */
			
		if(dataErr == 0){
                    
                    if(!selDisplay.equals("CSV")){
                        
			String redstr = REPORTweb;			
			redstr = redstr.concat("?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&report=EMAS_TowingServices.rdf");
			redstr = redstr.concat("&p_selecteddate=");
			redstr = redstr.concat(seldate);
			redstr = redstr.concat("&destype=cache");
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
								
			response.sendRedirect(redstr);
                        
                    }else{
                        
                        String redstr = REPJSPweb;
			redstr = redstr.concat("EMAS_TowingServices.jsp?");
			redstr = redstr.concat(Key1);
                        redstr = redstr.concat("&p_selecteddate=");
			redstr = redstr.concat(seldate);
			redstr = redstr.concat("&destype=cache");
                        response.sendRedirect(redstr);
                    }
		}
	}
	else if(sel.equals("3")){
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		//selreptype = request.getParameter("SelRepType");
		selDisplay = request.getParameter("DisplayType");
		
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
		Calendar startCal = Calendar.getInstance();
		startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
		if(startCal.after(currentCal)){
			dataErr=1;	
			%>
			<script>popErrMsg('Selected month is after current month', 1)</script>
			<%
		}
		if(dataErr==0){
                    if(!selDisplay.equals("CSV")){
                        String redstr = REPORTweb;		
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(Key1);
                        redstr = redstr.concat("&report=EMAS_OperationsReport.rdf");		
                        redstr = redstr.concat("&reportmonth=");
                        redstr = redstr.concat(selyr);
                        redstr = redstr.concat(selmon);
                        redstr = redstr.concat("&corridorname=");
                        redstr = redstr.concat(selewy);
                        redstr = redstr.concat("&startpoint1=");
                        redstr = redstr.concat(request.getParameter("start1"));
                        redstr = redstr.concat("&startpoint2=");
                        redstr = redstr.concat(request.getParameter("start2"));
                        redstr = redstr.concat("&startpoint3=");
                        redstr = redstr.concat(request.getParameter("start3"));
                        redstr = redstr.concat("&startpoint4=");
                        redstr = redstr.concat(request.getParameter("start4"));
                        redstr = redstr.concat("&startpoint5=");
                        redstr = redstr.concat(request.getParameter("start5"));
                        redstr = redstr.concat("&endpoint1=");
                        redstr = redstr.concat(request.getParameter("end1"));
                        redstr = redstr.concat("&endpoint2=");
                        redstr = redstr.concat(request.getParameter("end2"));
                        redstr = redstr.concat("&endpoint3=");
                        redstr = redstr.concat(request.getParameter("end3"));
                        redstr = redstr.concat("&endpoint4=");
                        redstr = redstr.concat(request.getParameter("end4"));
                        redstr = redstr.concat("&endpoint5=");
                        redstr = redstr.concat(request.getParameter("end5"));
                        redstr = redstr.concat("&response1=");
                        redstr = redstr.concat(request.getParameter("res1"));
                        redstr = redstr.concat("&response2=");
                        redstr = redstr.concat(request.getParameter("res2"));
                        redstr = redstr.concat("&response3=");
                        redstr = redstr.concat(request.getParameter("res3"));
                        redstr = redstr.concat("&response4=");
                        redstr = redstr.concat(request.getParameter("res4"));
                        redstr = redstr.concat("&response5=");
                        redstr = redstr.concat(request.getParameter("res5"));
                        redstr = redstr.concat("&clearance1=");
                        redstr = redstr.concat(request.getParameter("clr1"));
                        redstr = redstr.concat("&clearance2=");
                        redstr = redstr.concat(request.getParameter("clr2"));
                        redstr = redstr.concat("&clearance3=");
                        redstr = redstr.concat(request.getParameter("clr3"));
                        redstr = redstr.concat("&clearance4=");
                        redstr = redstr.concat(request.getParameter("clr4"));
                        redstr = redstr.concat("&clearance5=");
                        redstr = redstr.concat(request.getParameter("clr5"));
                        redstr = redstr.concat("&destype=cache");
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(selDisplay);
                        response.sendRedirect(redstr);
                    }else{
                        String redstr = REPJSPweb;
                        redstr = redstr.concat("EMAS_OperationsReport.jsp?");
                        redstr = redstr.concat(Key1);
                        redstr = redstr.concat("&reportmonth=");
                        redstr = redstr.concat(selyr);
                        redstr = redstr.concat(selmon);
                        redstr = redstr.concat("&corridorname=");
                        redstr = redstr.concat(selewy);
                        redstr = redstr.concat("&startpoint1=");
                        redstr = redstr.concat(request.getParameter("start1"));
                        redstr = redstr.concat("&startpoint2=");
                        redstr = redstr.concat(request.getParameter("start2"));
                        redstr = redstr.concat("&startpoint3=");
                        redstr = redstr.concat(request.getParameter("start3"));
                        redstr = redstr.concat("&startpoint4=");
                        redstr = redstr.concat(request.getParameter("start4"));
                        redstr = redstr.concat("&startpoint5=");
                        redstr = redstr.concat(request.getParameter("start5"));
                        redstr = redstr.concat("&endpoint1=");
                        redstr = redstr.concat(request.getParameter("end1"));
                        redstr = redstr.concat("&endpoint2=");
                        redstr = redstr.concat(request.getParameter("end2"));
                        redstr = redstr.concat("&endpoint3=");
                        redstr = redstr.concat(request.getParameter("end3"));
                        redstr = redstr.concat("&endpoint4=");
                        redstr = redstr.concat(request.getParameter("end4"));
                        redstr = redstr.concat("&endpoint5=");
                        redstr = redstr.concat(request.getParameter("end5"));
                        redstr = redstr.concat("&response1=");
                        redstr = redstr.concat(request.getParameter("res1"));
                        redstr = redstr.concat("&response2=");
                        redstr = redstr.concat(request.getParameter("res2"));
                        redstr = redstr.concat("&response3=");
                        redstr = redstr.concat(request.getParameter("res3"));
                        redstr = redstr.concat("&response4=");
                        redstr = redstr.concat(request.getParameter("res4"));
                        redstr = redstr.concat("&response5=");
                        redstr = redstr.concat(request.getParameter("res5"));
                        redstr = redstr.concat("&clearance1=");
                        redstr = redstr.concat(request.getParameter("clr1"));
                        redstr = redstr.concat("&clearance2=");
                        redstr = redstr.concat(request.getParameter("clr2"));
                        redstr = redstr.concat("&clearance3=");
                        redstr = redstr.concat(request.getParameter("clr3"));
                        redstr = redstr.concat("&clearance4=");
                        redstr = redstr.concat(request.getParameter("clr4"));
                        redstr = redstr.concat("&clearance5=");
                        redstr = redstr.concat(request.getParameter("clr5"));
                        redstr = redstr.concat("&destype=cache");
                        response.sendRedirect(redstr);
                    }
		}
		
                
                
		//response.sendRedirect(EMASReport + "OpReport.jsp?SelRepType=" + selreptype + "&SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
		//response.sendRedirect(EMASReport + "OpReport.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("4")){
		Calendar startCal = null;
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		//select year and month 
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH),currentCal.get(Calendar.DAY_OF_MONTH)); 

		startCal = Calendar.getInstance();
		startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
		if(startCal.after(currentCal)){
			dataErr=1;	
			%>
			<script>popErrMsg('Selected month is after current month', 1)</script>
			<%
		}
		selstartdate = simpleDate.format(startCal.getTime());
		startCal.add(Calendar.MONTH,1);
		selenddate = simpleDate.format(startCal.getTime());

		
		//selreptype = request.getParameter("SelRepType");
		selDisplay = request.getParameter("DisplayType");
		
		if(dataErr==0){
                    if(!selDisplay.equals("CSV")){
                        String redstr = REPORTweb;		
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(Key1);
                        redstr = redstr.concat("&report=EMAS_TunnelOperationsReport.rdf");		
                        redstr = redstr.concat("&p_selectedmonth=");
                        redstr = redstr.concat(selyr);
                        redstr = redstr.concat(selmon);
                        redstr = redstr.concat("&p_tunnel=");
                        redstr = redstr.concat(selewy);
                        redstr = redstr.concat("&p_response=");
                        redstr = redstr.concat(request.getParameter("res1"));
                        redstr = redstr.concat("&p_clearance=");
                        redstr = redstr.concat(request.getParameter("clr1"));
                        redstr = redstr.concat("&destype=cache");
                        redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(selDisplay);
                        response.sendRedirect(redstr);
                    }else{
                        String redstr = REPJSPweb;
                        redstr = redstr.concat("EMAS_TunnelOperationsReport.jsp?");
                        redstr = redstr.concat(Key1);
                        redstr = redstr.concat("&p_selectedmonth=");
                        redstr = redstr.concat(selyr);
                        redstr = redstr.concat(selmon);
                        redstr = redstr.concat("&p_tunnel=");
                        redstr = redstr.concat(selewy);
                        redstr = redstr.concat("&p_response=");
                        redstr = redstr.concat(request.getParameter("res1"));
                        redstr = redstr.concat("&p_clearance=");
                        redstr = redstr.concat(request.getParameter("clr1"));
                        redstr = redstr.concat("&destype=cache");
                        response.sendRedirect(redstr);
                    }
		
		}
		//response.sendRedirect(EMASReport + "TunOpRep.jsp?SelRepType=" + selreptype + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selDisplay);
		//response.sendRedirect(EMASReport + "TunOpRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("5")){
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
		Calendar startCal = Calendar.getInstance();
		startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
		if(startCal.after(currentCal)){
			dataErr=1;	
			%>
			<script>popErrMsg('Selected month is after current month', 1)</script>
			<%
		}
		if(dataErr==0){
		
		String redstr = REPJSPweb;
		redstr = redstr.concat("EMAS_LateResponseCases.jsp?");
		redstr = redstr.concat(Key1);	
		redstr = redstr.concat("&reportmonth=");
		redstr = redstr.concat(selyr);
		redstr = redstr.concat(selmon);
		redstr = redstr.concat("&corridorname=");
		redstr = redstr.concat(selewy);
		redstr = redstr.concat("&startpoint1=");
		redstr = redstr.concat(request.getParameter("start1"));
		redstr = redstr.concat("&startpoint2=");
		redstr = redstr.concat(request.getParameter("start2"));
		redstr = redstr.concat("&startpoint3=");
		redstr = redstr.concat(request.getParameter("start3"));
		redstr = redstr.concat("&startpoint4=");
		redstr = redstr.concat(request.getParameter("start4"));
		redstr = redstr.concat("&startpoint5=");
		redstr = redstr.concat(request.getParameter("start5"));
		redstr = redstr.concat("&endpoint1=");
		redstr = redstr.concat(request.getParameter("end1"));
		redstr = redstr.concat("&endpoint2=");
		redstr = redstr.concat(request.getParameter("end2"));
		redstr = redstr.concat("&endpoint3=");
		redstr = redstr.concat(request.getParameter("end3"));
		redstr = redstr.concat("&endpoint4=");
		redstr = redstr.concat(request.getParameter("end4"));
		redstr = redstr.concat("&endpoint5=");
		redstr = redstr.concat(request.getParameter("end5"));
		redstr = redstr.concat("&response1=");
		redstr = redstr.concat(request.getParameter("res1"));
		redstr = redstr.concat("&response2=");
		redstr = redstr.concat(request.getParameter("res2"));
		redstr = redstr.concat("&response3=");
		redstr = redstr.concat(request.getParameter("res3"));
		redstr = redstr.concat("&response4=");
		redstr = redstr.concat(request.getParameter("res4"));
		redstr = redstr.concat("&response5=");
		redstr = redstr.concat(request.getParameter("res5"));
		redstr = redstr.concat("&clearance1=");
		redstr = redstr.concat(request.getParameter("clr1"));
		redstr = redstr.concat("&clearance2=");
		redstr = redstr.concat(request.getParameter("clr2"));
		redstr = redstr.concat("&clearance3=");
		redstr = redstr.concat(request.getParameter("clr3"));
		redstr = redstr.concat("&clearance4=");
		redstr = redstr.concat(request.getParameter("clr4"));
		redstr = redstr.concat("&clearance5=");
		redstr = redstr.concat(request.getParameter("clr5"));
		redstr = redstr.concat("&destype=cache");
		
		response.sendRedirect(redstr);
		}
		
		//response.sendRedirect(EMASReport + "LateCaseRep.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon);
	}
	else if(sel.equals("6")){
		selewy = request.getParameter("SelExpWay");
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		response.sendRedirect(EMASReport + "TunLateCaseRep.jsp?SelExpWay=" + selewy + "&SelYear=" + selyr + "&SelMonth="+ selmon);
	}
	else if(sel.equals("7")){
		Calendar startCal = null;
		String[] ewaylist;
		selewy="";
		
		ewaylist = request.getParameterValues("eway");   
		if (ewaylist != null)    
		{      for (int i = 0; i < ewaylist.length; i++)       
		{         selewy = selewy.concat(ewaylist[i]); 
				  selewy = selewy.concat(",");}   
			
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		String selDateType = request.getParameter("DateType");
		String selWeek = request.getParameter("SelWeek");
		selDisplay = request.getParameter("DisplayType");
		
        	
		
        //select year and month
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH),currentCal.get(Calendar.DAY_OF_MONTH)); 
		if (selDateType.equals("YearMon"))
		{
			startCal = Calendar.getInstance();
			startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
			if(startCal.after(currentCal)){
				dataErr=1;	
				%>
				<script>popErrMsg('Selected month is after current month', 1)</script>
				<%
			}
			//selstartdate = simpleDate.format(startCal.getTime());
			//startCal.add(Calendar.MONTH,1);
			//selenddate = simpleDate.format(startCal.getTime());
			
			if(dataErr==0){
				
                        
                            if(!selDisplay.equals("CSV")){

                                String redstr = REPORTweb;		
                                redstr = redstr.concat("?");
                                redstr = redstr.concat(Key1);
                                redstr = redstr.concat("&report=EMAS_SummaryReport_Month.rdf");		
                                redstr = redstr.concat("&p_selectedmonth=");
                                redstr = redstr.concat(selyr);
                                redstr = redstr.concat(selmon);
                                redstr = redstr.concat("&p_eway_name=");
                                redstr = redstr.concat(selewy);
                                redstr = redstr.concat("&p_response=");
                                redstr = redstr.concat(request.getParameter("res1"));
                                redstr = redstr.concat("&p_clearance=");
                                redstr = redstr.concat(request.getParameter("clr1"));
                                redstr = redstr.concat("&destype=cache");
                                redstr = redstr.concat("&desformat=");
                                redstr = redstr.concat(selDisplay);
                                response.sendRedirect(redstr);

                            }else{

                                String redstr = REPJSPweb;
                                redstr = redstr.concat("EMAS_SummaryReport_Month.jsp?");
                                redstr = redstr.concat(Key1);
                                redstr = redstr.concat("&p_selectedmonth=");
                                redstr = redstr.concat(selyr);
                                redstr = redstr.concat(selmon);
                                redstr = redstr.concat("&p_eway_name=");
                                redstr = redstr.concat(selewy);
                                redstr = redstr.concat("&p_response=");
                                redstr = redstr.concat(request.getParameter("res1"));
                                redstr = redstr.concat("&p_clearance=");
                                redstr = redstr.concat(request.getParameter("clr1"));
                                redstr = redstr.concat("&destype=cache");
                                response.sendRedirect(redstr);

                            }
                        
                     }	
		}
		else
		{	
			int mDate = 1;
			startCal = Calendar.getInstance(); 
			if (selWeek.equals("1")) { mDate = 1;}  
			else if (selWeek.equals("2")) { mDate = 8;} 
			else if (selWeek.equals("3")) { mDate = 15;} 
			
			startCal.set(Calendar.DAY_OF_MONTH,mDate);
			startCal.set(Calendar.HOUR,0);
			startCal.set(Calendar.MINUTE,0);
			
			if(startCal.after(currentCal)){
				dataErr=1;
				%>
				<script>popErrMsg('Selected week is after current week', 1)</script>
				<%
			}
			
			if(dataErr==0){
                
                        
                            if(!selDisplay.equals("CSV")){

                                    String redstr = REPORTweb;
                                    redstr = redstr.concat("?");
                                    redstr = redstr.concat(Key1);
                                    redstr = redstr.concat("&report=EMAS_SummaryReport_Week.rdf");		
                                    redstr = redstr.concat("&p_selectedweek=");
                                    redstr = redstr.concat(selWeek);
                                    redstr = redstr.concat("&p_eway_name=");
                                    redstr = redstr.concat(selewy);
                                    redstr = redstr.concat("&p_response=");
                                    redstr = redstr.concat(request.getParameter("res1"));
                                    redstr = redstr.concat("&p_clearance=");
                                    redstr = redstr.concat(request.getParameter("clr1"));
                                    redstr = redstr.concat("&destype=cache");
                                    redstr = redstr.concat("&desformat=");
                                    redstr = redstr.concat(selDisplay);
                                    response.sendRedirect(redstr);

                                }else{

                                    String redstr = REPJSPweb;
                                    redstr = redstr.concat("EMAS_SummaryReport_Week.jsp?");
                                    redstr = redstr.concat(Key1);
                                    redstr = redstr.concat("&p_selectedmonth=");
                                    redstr = redstr.concat(selyr);
                                    redstr = redstr.concat(selmon);
                                    redstr = redstr.concat("&p_eway_name=");
                                    redstr = redstr.concat(selewy);
                                    redstr = redstr.concat("&p_response=");
                                    redstr = redstr.concat(request.getParameter("res1"));
                                    redstr = redstr.concat("&p_clearance=");
                                    redstr = redstr.concat(request.getParameter("clr1"));
                                    redstr = redstr.concat("&destype=cache");
                                    response.sendRedirect(redstr);

                                }
                        
			}
		
		}
		}   
		else 
		{
				dataErr=1;	
				%>
				<script>popErrMsg('No expressway or tunnel is selected', 1)</script>
				<%
		}
		
		//response.sendRedirect(EMASReport + "SumEwyRep.jsp?SelRepType=" + selreptype + "&SelYear=" + selyr + "&SelMonth="+ selmon + "&DisplayType=" + selDisplay);
		/*response.sendRedirect(EMASReport + "SumEwyRep.jsp?SelYear=" + selyr + "&SelMonth="+ selmon + "&SelStartDate=" + selstartdate + "&SelEndDate=" + selenddate + "&DateType=" + selDateType);*/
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
		
		if(dataErr == 0){
			response.sendRedirect(EMASReport + "SttCalRep.jsp?SelExpWay=" + selewy + "&SelType=" + selreptype + "&SelStartDate=" + selstartdate
			+ "&SelStartHour=" + selstarthour + "&SelEndDate=" + selenddate + "&SelEndHour=" + selendhour + "&InciType=" + selinc + "&DisplayType=" + selDisplay);
		}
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
			if(Integer.parseInt(selstarthour)>Integer.parseInt(selendhour)){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 9)</script>
				<%
			}
		}
		if(dataErr == 0){
		
                        if(!selDisplay.equals("CSV")){
                  
                            String redstr = REPORTweb;			
                            redstr = redstr.concat("?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&report=EMAS_StatusChangeLog.rdf");
                            redstr = redstr.concat("&time1=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selstarthour);
                            redstr = redstr.concat("00");
                            redstr = redstr.concat("&time2=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selendhour);
                            redstr = redstr.concat("00");			
                            redstr = redstr.concat("&destype=cache");
                            redstr = redstr.concat("&desformat=");
                            redstr = redstr.concat(selDisplay);
                            response.sendRedirect(redstr);

                        }else{

                            String redstr = REPJSPweb;
                            redstr = redstr.concat("EMAS_StatusChangeLog.jsp?");
                            redstr = redstr.concat(Key1);
                            redstr = redstr.concat("&time1=");
                            redstr = redstr.concat(selstartdate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selstarthour);
                            redstr = redstr.concat("00");
                            redstr = redstr.concat("&time2=");
                            redstr = redstr.concat(selenddate);
                            redstr = redstr.concat(" ");
                            redstr = redstr.concat(selendhour);
                            redstr = redstr.concat("00");	
                            redstr = redstr.concat("&destype=cache");
                            response.sendRedirect(redstr);

                        }
			
			//response.sendRedirect(EMASReport + "StatusChgRep.jsp?SelStartDate=" + selstartdate
			//+ "&SelStartHour=" + selstarthour + "&SelEndDate=" + selenddate + "&SelEndHour=" + selendhour + "&DisplayType=" + selDisplay);
		}
	}
	else if(sel.equals("10")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");	
		selDisplay = request.getParameter("DisplayType");
                String selReportType = request.getParameter("SelectReport");
		
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
		Calendar startCal = Calendar.getInstance();
		startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
		if(startCal.after(currentCal)){
			dataErr=1;	
			%>
			<script>popErrMsg('Selected month is after current month', 1)</script>
			<%
		}
                
		if(dataErr==0){
                    
                    if(!selDisplay.equals("CSV")){
                        String redstr = REPORTweb;		
                        redstr = redstr.concat("?");
                        redstr = redstr.concat(Key1);

                        if(selReportType.equals("Both")){
                            redstr = redstr.concat("&report=EMAS_Overall_Per_Reco_Crew.rdf");
                        }else if(selReportType.equals("Expressway")){
                            redstr = redstr.concat("&report=EMAS_Overall_Per_Reco_Crew_Expressway.rdf");
                        }else if(selReportType.equals("Tunnels")){
                            redstr = redstr.concat("&report=EMAS_Overall_Per_Reco_Crew_Tunnel.rdf");
                        }

                        redstr = redstr.concat("&p_selectedyear=");
                        redstr = redstr.concat(selyr);
                        redstr = redstr.concat(selmon);
                        redstr = redstr.concat("&p_response=");
                        redstr = redstr.concat(request.getParameter("res1"));
                        redstr = redstr.concat("&p_clearance=");
                        redstr = redstr.concat(request.getParameter("clr1"));	
                        redstr = redstr.concat("&p_response1=");
                        redstr = redstr.concat(request.getParameter("res2"));
                        redstr = redstr.concat("&p_clearance1=");
                        redstr = redstr.concat(request.getParameter("clr2"));		
                        redstr = redstr.concat("&destype=cache");
                        redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
                        response.sendRedirect(redstr);
                    }else{
                        
                        String redstr = REPJSPweb;

                        if(selReportType.equals("Both")){
                            redstr = redstr.concat("EMAS_Overall_Per_Reco_Crew.jsp?");
                        }else if(selReportType.equals("Expressway")){
                            redstr = redstr.concat("EMAS_Overall_Per_Reco_Crew_Expressway.jsp?");
                        }else if(selReportType.equals("Tunnels")){
                            redstr = redstr.concat("EMAS_Overall_Per_Reco_Crew_Tunnels.jsp?");
                        }
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&p_selectedyear=");
                        redstr = redstr.concat(selyr);
                        redstr = redstr.concat(selmon);
                        redstr = redstr.concat("&p_response=");
                        redstr = redstr.concat(request.getParameter("res1"));
                        redstr = redstr.concat("&p_clearance=");
                        redstr = redstr.concat(request.getParameter("clr1"));
                        redstr = redstr.concat("&p_response1=");
                        redstr = redstr.concat(request.getParameter("res2"));
                        redstr = redstr.concat("&p_clearance1=");
                        redstr = redstr.concat(request.getParameter("clr2"));
			redstr = redstr.concat("&destype=cache");
		
			response.sendRedirect(redstr);
                    }

                    
		}
			
		//response.sendRedirect(EMASReport + "EwyCrewRep.jsp?SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("11")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selDisplay = request.getParameter("DisplayType");
		response.sendRedirect(EMASReport + "TunCrewRep.jsp?SelYear=" + selyr +"&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("12")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selreptype = request.getParameter("SelType");
		selDisplay = request.getParameter("DisplayType");
		
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
		Calendar startCal = Calendar.getInstance();
		startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
		if(startCal.after(currentCal)){
			dataErr=1;	
			%>
			<script>popErrMsg('Selected month is after current month', 12)</script>
			<%
		}
		if(dataErr==0){
		String redstr = REPORTweb;		
		redstr = redstr.concat("?");
		redstr = redstr.concat(Key1);
		redstr = redstr.concat("&report=EMAS_NoOfBreakdownVeh.rdf");
		redstr = redstr.concat("&p_selectedyear=");
		redstr = redstr.concat(selyr);
		redstr = redstr.concat(selmon);
		redstr = redstr.concat("&p_type=");
		redstr = redstr.concat(selreptype);		
		redstr = redstr.concat("&destype=cache");
		
		if(selDisplay.equals("CSV")){
			redstr = redstr.concat("&desformat=delimiteddata");}
		else{
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}
					
		response.sendRedirect(redstr);
		}		
		
		//response.sendRedirect(EMASReport + "BDownRep.jsp?SelYear=" + selyr + "&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("13")){
		selyr = request.getParameter("SelYear");
		selmon = request.getParameter("SelMonth");
		selreptype = request.getParameter("SelType");
		selDisplay = request.getParameter("DisplayType");		
				
		Calendar currentCal = Calendar.getInstance();
		currentCal.set(currentCal.get(Calendar.YEAR),currentCal.get(Calendar.MONTH), currentCal.get(Calendar.DAY_OF_MONTH));
		Calendar startCal = Calendar.getInstance();
		startCal.set(Integer.parseInt(selyr),Integer.parseInt(selmon)-1,1,0,0);
		if(startCal.after(currentCal)){
			dataErr=1;	
			%>
			<script>popErrMsg('Selected month is after current month', 13)</script>
			<%
		}
		if(dataErr==0){
		String redstr = REPORTweb;		
		redstr = redstr.concat("?");
		redstr = redstr.concat(Key1);
		redstr = redstr.concat("&report=EMAS_AccidentAlongExpressways.rdf");
		redstr = redstr.concat("&p_selectedyear=");
		redstr = redstr.concat(selyr);
		redstr = redstr.concat(selmon);
		redstr = redstr.concat("&p_type=");
		redstr = redstr.concat(selreptype);		
		redstr = redstr.concat("&destype=cache");
		
		if(selDisplay.equals("CSV")){
			redstr = redstr.concat("&desformat=delimiteddata");}
		else{
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}
					
		response.sendRedirect(redstr);
		}		
			
		//response.sendRedirect(EMASReport + "AccEwyRep.jsp?SelYear=" + selyr +"&SelMonth=" + selmon + "&DisplayType=" + selDisplay);
	}
	else if(sel.equals("14")){
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		selewy = request.getParameter("SelExpWay");
		selDisplay = request.getParameter("DisplayType");
		
		//selyr = request.getParameter("SelYear");
		//selmon = request.getParameter("SelMonth");
				
		try {
                        date1 = (Date)formatter.parse(selstartdate);
                } catch (ParseException e) {
                        dataErr = 1;
                %>
                        <script>popErrMsg('Starting Date error: Please select a date', 14)</script>
                <%
                }

                try {
                        date1 = (Date)formatter.parse(selenddate);
                } catch (ParseException e) {
                        dataErr = 1;
                %>
                        <script>popErrMsg('Ending Date error: Please select a date', 14)</script>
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
                                <script>popErrMsg('Date selection error: Start Date later than End Date', 14)</script>
                                <%
                        }
                }
		if(dataErr == 0){
		
			String redstr = REPJSPweb;
			redstr = redstr.concat("EMAS_ACC_BKDW_MONTHLY.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&p_selectedroad=");
			redstr = redstr.concat(selewy);
			redstr = redstr.concat("&time1=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&time2=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&destype=cache");
		
			response.sendRedirect(redstr);
		
				//response.sendRedirect(EMASReport + "AllAccRep.jsp?SelExpWay=" + selewy + "&SelStartDate=" + selstartdate
				//+ "&SelEndDate=" + selenddate);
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
			response.sendRedirect(EMASReport + "OpLogRep.jsp?SelType=" + selreptype + "&SelStartDate=" + selstartdate
			+ "&SelStartHour=" + selstarthr + selstartmi + "&SelEndDate=" + selenddate + "&SelEndHour=" + selendhr + selendmi + "&DisplayType=" + selDisplay);
		}
	}
	else if(sel.equals("16")){
		selewy = request.getParameter("SelRoad");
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

		if(dataErr == 0){
			cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10)));
			cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5))-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2)));
			cal1.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selstarthour));
			cal1.set(Calendar.MINUTE, Integer.parseInt(selstartmi));

			cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
			cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
			cal2.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selendhour));
			cal2.set(Calendar.MINUTE, Integer.parseInt(selendmi));
			
			if(cal1.after(cal2)){
				dataErr = 1;
				%>
				<script>popErrMsg('Date selection error: Start Date Time later than End Date Time', 16)</script>
				<%
			}
		}
		if(dataErr == 0){
			if(selEqtType.equals("1")||selEqtType.equals("2")){
				EqtType = request.getParameter("AlarmType");	
			}
			else{
				EqtType = "ALL";
			}
			
			String redstr = "";
			
			redstr = REPORTweb;	
			redstr = redstr.concat("?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&report=EMAS_TechAlarmLogReadAlarmLog.rdf");	
			redstr = redstr.concat("&p_ewayname=");
			redstr = redstr.concat(selewy);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&p_equip_id=");
			redstr = redstr.concat(EqtType);
			redstr = redstr.concat("&p_category=");
			redstr = redstr.concat(selEqtType);
			redstr = redstr.concat("&destype=cache");
			if(selDisplay.equals("CSV")){
				redstr = redstr.concat("&desformat=delimiteddata");}
			else{
				redstr = redstr.concat("&desformat=");
				redstr = redstr.concat(selDisplay);
			}
						
			response.sendRedirect(redstr);
		
		//	response.sendRedirect(EMASReport + "TechAlarmRep.jsp?SelType=" + EqtType + 
		//	"&P_SDate=" + selstartdate + "&P_EDate=" + selenddate + "&DisplayType=" + selDisplay);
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
                    cal1.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selstarthour));
                    cal1.set(Calendar.MINUTE, Integer.parseInt(selstartmi));

                    cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10)));
                    cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5))-1);	
                    cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2)));
                    cal2.set(Calendar.HOUR_OF_DAY, Integer.parseInt(selendhour));
                    cal2.set(Calendar.MINUTE, Integer.parseInt(selendmi));

                    if(cal1.after(cal2)){
                            dataErr = 1;
                            %>
                            <script>popErrMsg('Date selection error: Start Date Time later than End Date Time', 17)</script>
                            <%
                    }
                    
                    if(!selDisplay.equals("CSV")){
	
			String redstr = REPORTweb;		
			redstr = redstr.concat("?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&report=EMAS_Histories_ELS_Log.rdf");
			
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&p_event_type=");
			redstr = redstr.concat(selEqtType);
			redstr = redstr.concat("&destype=cache");
			redstr = redstr.concat("&desformat=");
                        redstr = redstr.concat(selDisplay);
		
			response.sendRedirect(redstr);
                        
                    }else{
                        
                        String redstr = REPJSPweb;
                        redstr = redstr.concat("EMAS_Histories_ELS_Log.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&p_event_type=");
			redstr = redstr.concat(selEqtType);
			redstr = redstr.concat("&destype=cache");
                        response.sendRedirect(redstr);
                        
                    }
		}
    
	}
	else if(sel.equals("18")){
		String tunnel="",selvalue="", eqtid="", eqtname="";

		tunnel = request.getParameter("seltunnel");
		selvalue = request.getParameter("SelType");
		selstartdate = request.getParameter("datebox1");
		
		if (selvalue==null) {
			eqtid = "";
			eqtname="";
		}
		else {
		int mIndex = selvalue.indexOf("-");
		eqtid = selvalue.substring(0,mIndex).trim();
		eqtname = selvalue.substring(mIndex+2, selvalue.length()).trim();}

		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
		
			<script>popErrMsg('Date error: Please select a date', 18)</script>
		<%
		}

		if(dataErr == 0)
		{		
			String redstr = REPJSPweb;
			redstr = redstr.concat("EMAS_PMCSTunnel_Equip_Measures.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_equip_id=");
			redstr = redstr.concat(eqtid);
			redstr = redstr.concat("&p_equip_name=");
			redstr = redstr.concat(eqtname);
			redstr = redstr.concat("&p_road=");
			redstr = redstr.concat(tunnel);
			redstr = redstr.concat("&destype=cache");
			//redstr = redstr.concat("&desformat=");
			//redstr = redstr.concat(selDisplay);
						
			response.sendRedirect(redstr);
		}
		
		//response.sendRedirect("PMCScurveRep.jsp?SelType=" + selreptype + "&MTS1=" + selMTS1
		//	+ "&MTS2=" + selMTS2 + "&MTS3=" + selMTS3 + "&MTS4=" + selMTS2 + "&MTS5=" + selMTS5 + "&SelDate=" + selstartdate );

		//response.sendRedirect(EMASReport + "PMCScurveRep.jsp?EqtID=" + eqtid + "&EqtName=" + eqtname + "&date1=" + selstartdate);
		
	}
	else if(sel.equals("19")){
		selewy = request.getParameter("SelRoad");	
		String seldirid = request.getParameter("SelDir");
		if (selewy==null) {
			selewy="";
		}
		else {
		int mIndex = selewy.indexOf("-");
		selewy = selewy.substring(mIndex+1, selewy.length()).trim();}
		
		selreptype = request.getParameter("SelEqt");
		selDisplay = request.getParameter("DisplayType");
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		
		selInterval = request.getParameter("SelInterval");
		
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

		if (selreptype==null){
			dataErr=1;
			%>
			<script>popErrMsg('Please choose an equipment!',19)</script>
			<%
		}
		
		if(p_mcode.equals("00000000000")){
			dataErr = 1;
			%>
			<script>popErrMsg('Please choose at least 1 measure type!', 19)</script>
			<%
		}
		
		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 19)</script>
		<%
		}
		
		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 19)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 19)</script>
				<%
			}
			cal3=cal1;
            cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_WEEK));
			if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one week later than Start Date', 19)</script>
            <%
            }
		}

		if(dataErr == 0)
		{
			String redstr = REPJSPweb;
			redstr = redstr.concat("EMAS_Traffic_Measures_Curves.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&p_road=");
			redstr = redstr.concat(selewy);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&p_equip_id=");
			redstr = redstr.concat(selreptype);
			redstr = redstr.concat("&p_inv=");
			redstr = redstr.concat(selInterval);
			redstr = redstr.concat("&p_mcode=");
			redstr = redstr.concat(p_mcode);
			redstr = redstr.concat("&p_dir_id=");
			redstr = redstr.concat(seldirid);			
			redstr = redstr.concat("&destype=cache");
		
			response.sendRedirect(redstr);
		}
		//response.sendRedirect(EMASReport + "FELScurveRep.jsp?SelType=" + selreptype + "&P_MCode=" + p_mcode
		//	+ "&SelDate=" + selstartdate + "&Interval=" + selInterval);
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
			response.sendRedirect(EMASReport + "TrfAlertRep.jsp?Source=" + selSource + 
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

		if(dataErr == 0){
		response.sendRedirect(EMASReport + "ITEquipFaultRep.jsp?SelType=" + selreptype + "&SelDate=" + seldate);}
	}	
	else if(sel.equals("24")){
				
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		selewy = request.getParameter("SelEwayName");			

		if(selewy==null || selewy.equals("")){
			dataErr=1;
			%>
            <script>popErrMsg('Please choose Expressway', 24)</script>
        	<%
		}
		
		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 24)</script>
		<%
		}
		
		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 24)</script>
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
			
			//String selDir1=request.getParameter("dir1");
			//String selDir2=request.getParameter("dir2");
			String selDir1=request.getParameter("Selsetdir1");
			String selDir2=request.getParameter("Selsetdir2");
			
			String selCamId1="";String selCamId2="";
			if(selDir1==null){selCamId1="";}
			else{
			selCamId1=request.getParameter("SelCamId1");}
			if(selDir2==null){selCamId2="";}
			else{
			selCamId2=request.getParameter("SelCamId2");}
			
			if (selCamId1 == null) {selCamId1="";}
			if (selCamId2 == null) {selCamId2="";}			
			
			if (selreptype.equals("P")){
        			redstr = redstr.concat("EMAS_PeakHrsVol_byCameraID.jsp?");}
			else{
				redstr = redstr.concat("EMAS_DailyVol_byCameraID.jsp?");}
        		
			redstr = redstr.concat(dbid);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&p_exway=");
			redstr = redstr.concat(selewy);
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
	else if(sel.equals("26")){
		selewy = request.getParameter("SelEwayName");
		selDirection = request.getParameter("SelDir");
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		selDisplay = request.getParameter("DisplayType");

		if(selewy==null || selewy.equals("")){
			dataErr=1;
			%>
            <script>popErrMsg('Please choose Expressway', 26)</script>
        	<%
		}
		
		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 26)</script>
		<%
		}
		
		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 26)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 26)</script>
				<%
			}
			cal3=cal1;
            cal3.add(Calendar.MONTH,2);
            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than two months later than Start Date', 26)</script>
            <%
            }
		}			
	
		if(dataErr==0){
		String redstr ="";
		if(selDisplay.equals("EXC")){
			redstr = REPJSPweb;
			redstr = redstr.concat("EMAS_LTM_Resp_Performance.jsp?");
			redstr = redstr.concat(Key1);		
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&corridorname=");
			redstr = redstr.concat(selewy);
			redstr = redstr.concat("&direction=");
			redstr = redstr.concat(selDirection);
			redstr = redstr.concat("&startpoint1=");
			redstr = redstr.concat(request.getParameter("start1"));
			redstr = redstr.concat("&startpoint2=");
			redstr = redstr.concat(request.getParameter("start2"));
			redstr = redstr.concat("&startpoint3=");
			redstr = redstr.concat(request.getParameter("start3"));
			redstr = redstr.concat("&startpoint4=");
			redstr = redstr.concat(request.getParameter("start4"));
			redstr = redstr.concat("&startpoint5=");
			redstr = redstr.concat(request.getParameter("start5"));
			redstr = redstr.concat("&endpoint1=");
			redstr = redstr.concat(request.getParameter("end1"));
			redstr = redstr.concat("&endpoint2=");
			redstr = redstr.concat(request.getParameter("end2"));
			redstr = redstr.concat("&endpoint3=");
			redstr = redstr.concat(request.getParameter("end3"));
			redstr = redstr.concat("&endpoint4=");
			redstr = redstr.concat(request.getParameter("end4"));
			redstr = redstr.concat("&endpoint5=");
			redstr = redstr.concat(request.getParameter("end5"));
			redstr = redstr.concat("&response1=");
			redstr = redstr.concat(request.getParameter("res1"));
			redstr = redstr.concat("&response2=");
			redstr = redstr.concat(request.getParameter("res2"));
			redstr = redstr.concat("&response3=");
			redstr = redstr.concat(request.getParameter("res3"));
			redstr = redstr.concat("&response4=");
			redstr = redstr.concat(request.getParameter("res4"));
			redstr = redstr.concat("&response5=");
			redstr = redstr.concat(request.getParameter("res5"));
			redstr = redstr.concat("&clearance1=");
			redstr = redstr.concat(request.getParameter("clr1"));
			redstr = redstr.concat("&clearance2=");
			redstr = redstr.concat(request.getParameter("clr2"));
			redstr = redstr.concat("&clearance3=");
			redstr = redstr.concat(request.getParameter("clr3"));
			redstr = redstr.concat("&clearance4=");
			redstr = redstr.concat(request.getParameter("clr4"));
			redstr = redstr.concat("&clearance5=");
			redstr = redstr.concat(request.getParameter("clr5"));
			redstr = redstr.concat("&destype=cache");			
		}
		else{
			redstr = REPORTweb;		
			redstr = redstr.concat("?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&report=EMAS_LTM_Resp_Performance.rdf");		
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&corridorname=");
			redstr = redstr.concat(selewy);
			redstr = redstr.concat("&direction=");
			redstr = redstr.concat(selDirection);
			redstr = redstr.concat("&startpoint1=");
			redstr = redstr.concat(request.getParameter("start1"));
			redstr = redstr.concat("&startpoint2=");
			redstr = redstr.concat(request.getParameter("start2"));
			redstr = redstr.concat("&startpoint3=");
			redstr = redstr.concat(request.getParameter("start3"));
			redstr = redstr.concat("&startpoint4=");
			redstr = redstr.concat(request.getParameter("start4"));
			redstr = redstr.concat("&startpoint5=");
			redstr = redstr.concat(request.getParameter("start5"));
			redstr = redstr.concat("&endpoint1=");
			redstr = redstr.concat(request.getParameter("end1"));
			redstr = redstr.concat("&endpoint2=");
			redstr = redstr.concat(request.getParameter("end2"));
			redstr = redstr.concat("&endpoint3=");
			redstr = redstr.concat(request.getParameter("end3"));
			redstr = redstr.concat("&endpoint4=");
			redstr = redstr.concat(request.getParameter("end4"));
			redstr = redstr.concat("&endpoint5=");
			redstr = redstr.concat(request.getParameter("end5"));
			redstr = redstr.concat("&response1=");
			redstr = redstr.concat(request.getParameter("res1"));
			redstr = redstr.concat("&response2=");
			redstr = redstr.concat(request.getParameter("res2"));
			redstr = redstr.concat("&response3=");
			redstr = redstr.concat(request.getParameter("res3"));
			redstr = redstr.concat("&response4=");
			redstr = redstr.concat(request.getParameter("res4"));
			redstr = redstr.concat("&response5=");
			redstr = redstr.concat(request.getParameter("res5"));
			redstr = redstr.concat("&clearance1=");
			redstr = redstr.concat(request.getParameter("clr1"));
			redstr = redstr.concat("&clearance2=");
			redstr = redstr.concat(request.getParameter("clr2"));
			redstr = redstr.concat("&clearance3=");
			redstr = redstr.concat(request.getParameter("clr3"));
			redstr = redstr.concat("&clearance4=");
			redstr = redstr.concat(request.getParameter("clr4"));
			redstr = redstr.concat("&clearance5=");
			redstr = redstr.concat(request.getParameter("clr5"));
			redstr = redstr.concat("&destype=cache");
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}		
		response.sendRedirect(redstr);
		}	
	}	
	else if(sel.equals("27")){
		selewy = request.getParameter("SelRoad");
		selstartdate = request.getParameter("datebox1");
		selenddate = request.getParameter("datebox2");
		selDisplay = request.getParameter("DisplayType");

		if(selewy==null || selewy.equals("")){
			selewy = "ALL";	
		}
		
		try {
			date1 = (Date)formatter.parse(selstartdate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date', 27)</script>
		<%
		}
		
		try {
			date1 = (Date)formatter.parse(selenddate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date', 27)</script>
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 27)</script>
				<%
			}
			cal3=cal1;
            cal3.add(Calendar.MONTH,2);
            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than two months later than Start Date', 27)</script>
            <%
            }
		}			
	
		if(dataErr==0){
		String redstr ="";
		if(selDisplay.equals("EXC")){
			redstr = REPJSPweb;
			redstr = redstr.concat("EMAS_LTM_Overall_PFM.jsp?");
			redstr = redstr.concat(Key1);	
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&corridorname=");
			redstr = redstr.concat(selewy);				
			redstr = redstr.concat("&destype=cache");	
		}
		else 	
		{		
			redstr = REPORTweb;		
			redstr = redstr.concat("?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&report=EMAS_LTM_Overall_PFM.rdf");		
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&corridorname=");
			redstr = redstr.concat(selewy);
			redstr = redstr.concat("&destype=cache");		
			redstr = redstr.concat("&desformat=");
			redstr = redstr.concat(selDisplay);
		}		
		response.sendRedirect(redstr);
		}	
	} 
	//}
	//else{
%>
<%
	//}
%>

</BODY>
</HTML>




