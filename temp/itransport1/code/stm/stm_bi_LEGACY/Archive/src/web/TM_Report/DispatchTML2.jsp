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
<title>Dispatch Traffic Management Level 2 Page</title>
<base target="main">

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popErrMsg(msg, sel)
{
	alert(msg);
	
	window.close();
	
	/*if(sel == 2)		document.location="<%=STATweb%>TM502_ERPCfg.jsp";
	else if(sel == 3)	document.location="<%=STATweb%>TM503_ERPReviewCfg.jsp";
	else if(sel == 4)	document.location="<%=STATweb%>TM504_TrfResZoneCfg.jsp";
	else if(sel == 5)	document.location="<%=STATweb%>TM505_LOSMajorExpCfg.jsp";
	else if(sel == 6)	document.location="<%=STATweb%>TM506_ERPReductCfg.jsp";
	else if(sel == 7)	document.location="<%=STATweb%>TM507_P2BMonitorCfg.jsp";
	else if(sel == 8)	document.location="<%=STATweb%>TM508_TScanRouteCfg.jsp";
	*/
}

function popErrMsg1(msg)
{
	alert(msg);	
	document.location="<%=STATweb%>TM503_ERPReviewCfg.jsp";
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
	String selM1StartDate="";
	String selM1EndDate="";
	String selM2StartDate="";
	String selM2EndDate="";
	String selM3StartDate="";
	String selM3EndDate="";
	String selEffDate="";
	String selstime1hr="", selstime1mi="",seletime1hr="", seletime1mi="";
	String selstime2hr="", selstime2mi="",seletime2hr="", seletime2mi="";
	String selstime1="", seletime1="", selstime2="", seletime2="";
	String selSite="";
	String selUnWDate="";
	String selInterval="";
	String selSource="";
	String selSource1="";
	String selSource2="";
	String selCfgFile="";
	String selweekday="";
	String selsatday="";
	String selsunday="";
	String selallday="";
	String fusion="";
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
	//String dbid = DBuserid;
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	
	
	sel = request.getParameter("Sel");


	if(sel.equals("4")){
		selM1StartDate	= request.getParameter("datebox1");
		selM1EndDate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selM1StartDate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selM1StartDate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1StartDate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selM1EndDate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selM1EndDate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1EndDate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Month 1 error: M1 Start Date later than End Date', 4)</script>
			<%
		}

		selM2StartDate	= request.getParameter("datebox3");
		selM2EndDate	= request.getParameter("datebox4");

		if(dataErr == 0){
			cal1.set(Calendar.YEAR,Integer.parseInt(selM2StartDate.substring(6,10),10));
			cal1.set(Calendar.MONTH,Integer.parseInt(selM2StartDate.substring(3,5),10)-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM2StartDate.substring(0,2),10));

			cal2.set(Calendar.YEAR,Integer.parseInt(selM2EndDate.substring(6,10),10));
			cal2.set(Calendar.MONTH,Integer.parseInt(selM2EndDate.substring(3,5),10)-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM2EndDate.substring(0,2),10));
			if(cal1.after(cal2)){
				dataErr = 1;
				%>
				<script>popErrMsg('Month 2 error: M2 Start Date later than End Date', 4)</script>
				<%
			}
		}
		
		if(dataErr == 0)
		{
			String md1=selM1StartDate.substring(6,10);
			md1=md1.concat(selM1StartDate.substring(3,5));
			String md2=selM1EndDate.substring(6,10);
			md2=md2.concat(selM1EndDate.substring(3,5));
			String md3=selM2StartDate.substring(6,10);
			md3=md3.concat(selM2StartDate.substring(3,5));
			String md4=selM2EndDate.substring(6,10);
			md4=md4.concat(selM2EndDate.substring(3,5));
			if(!md1.equals(md2))
			{
				dataErr = 1;
				%>
				<script>popErrMsg('Month 1 error: Start Date and End Date must be in the same month', 4)</script>
				<%		
			}
			if(!md3.equals(md4))
			{
				dataErr = 1;
				%>
				<script>popErrMsg('Month 2 error: Start Date and End Date must be in the same month', 4)</script>
				<%		
			}
			if(md1.equals(md3))
			{
				dataErr = 1;
				%>
				<script>popErrMsg('Month 1 and Month 2 must not be same', 4)</script>
				<%		
			}			
		}
		
		selstime1hr		= request.getParameter("CBDStartHr");
		selstime1mi		= request.getParameter("CBDStartMi");	
		seletime1hr		= request.getParameter("CBDEndHr");
		seletime1mi		= request.getParameter("CBDEndMi");
		selInterval		= request.getParameter("SelInterval");
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstime1hr,10)*60+Integer.parseInt(selstime1mi,10);
			int totendmi=Integer.parseInt(seletime1hr,10)*60+Integer.parseInt(seletime1mi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 4)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(selInterval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 4)</script>
				<%
			}
		}
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";
			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
			
			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 4)</script>
				<%
			}
		}	
		
		if(dataErr == 0){
			String selzoneid = request.getParameter("SelZone");
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			selSource1		= request.getParameter("SelDataSource1");
			selCfgFile		= request.getParameter("SelConfigFile");
			selstime1		= selstime1hr;
			selstime1		= selstime1.concat(":");
			selstime1		= selstime1.concat(selstime1mi);
			seletime1		= seletime1hr;
			seletime1		= seletime1.concat(":");
			seletime1		= seletime1.concat(seletime1mi);
			
			String selmpshr = request.getParameter("mpshr");
			String selmpsmi = request.getParameter("mpsmi");
			String selmpehr = request.getParameter("mpehr");
			String selmpemi = request.getParameter("mpemi");
			String selopshr = request.getParameter("opshr");
			String selopsmi = request.getParameter("opsmi");
			String selopehr = request.getParameter("opehr");
			String selopemi = request.getParameter("opemi");
			String selepshr = request.getParameter("epshr");
			String selepsmi = request.getParameter("epsmi");
			String selepehr = request.getParameter("epehr");
			String selepemi = request.getParameter("epemi");
			
			String selmptime1 = selmpshr;
			selmptime1 = selmptime1.concat(":");
			selmptime1 = selmptime1.concat(selmpsmi);			
			String selmptime2 = selmpehr;
			selmptime2 = selmptime2.concat(":");
			selmptime2 = selmptime2.concat(selmpemi);		
			String seloptime1 = selopshr;
			seloptime1 = seloptime1.concat(":");
			seloptime1 = seloptime1.concat(selopsmi);			
			String seloptime2 = selopehr;
			seloptime2 = seloptime2.concat(":");
			seloptime2 = seloptime2.concat(selopemi);		
			String seleptime1 = selepshr;
			seleptime1 = seleptime1.concat(":");
			seleptime1 = seleptime1.concat(selepsmi);			
			String seleptime2 = selepehr;
			seleptime2 = seleptime2.concat(":");
			seleptime2 = seleptime2.concat(selepemi);				
			
			redstr = REPJSPweb;
			redstr = redstr.concat("TM_TrfConditionInCityAra.jsp?");
			redstr = redstr.concat(dbid);
			redstr = redstr.concat("&p_sdate1=");
			redstr = redstr.concat(selM1StartDate);
			redstr = redstr.concat("&p_edate1=");
			redstr = redstr.concat(selM1EndDate);
			
			redstr = redstr.concat("&p_sdate2=");
			redstr = redstr.concat(selM2StartDate);
			redstr = redstr.concat("&p_edate2=");
			redstr = redstr.concat(selM2EndDate);
			
			redstr = redstr.concat("&p_ds=");
			redstr = redstr.concat(selSource1);
						
			redstr = redstr.concat("&p_inv=");
			redstr = redstr.concat(selInterval);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			
			redstr = redstr.concat("&p_mptime1=");	        	
			redstr = redstr.concat(selmptime1);
			redstr = redstr.concat("&p_mptime2=");	        	
			redstr = redstr.concat(selmptime2);				
			redstr = redstr.concat("&p_optime1=");	        	
			redstr = redstr.concat(seloptime1);
			redstr = redstr.concat("&p_optime2=");	        	
			redstr = redstr.concat(seloptime2);	
			redstr = redstr.concat("&p_eptime1=");	        	
			redstr = redstr.concat(seleptime1);
			redstr = redstr.concat("&p_eptime2=");	        	
			redstr = redstr.concat(seleptime2);	
			
			redstr = redstr.concat("&p_stime=");
			redstr = redstr.concat(selstime1);
			redstr = redstr.concat("&p_etime=");
			redstr = redstr.concat(seletime1);
			
			redstr = redstr.concat("&p_zone=");
			redstr = redstr.concat(selzoneid);
			redstr = redstr.concat("&username=");
			redstr = redstr.concat(userName);
			
			redstr = redstr.concat("&destype=cache");
		 	response.sendRedirect(redstr);
		}
	}
	else if(sel.equals("5")){
		
		String selpeak="";
		
		selstartdate	= request.getParameter("datebox1");
		selenddate		= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 5)</script>
			<%
		}
		
		selstime1hr		= request.getParameter("CBDStartHr");
		selstime1mi		= request.getParameter("CBDStartMi");
		seletime1hr		= request.getParameter("CBDEndHr");
		seletime1mi		= request.getParameter("CBDEndMi");
		selInterval		= request.getParameter("SelInterval");
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstime1hr,10)*60+Integer.parseInt(selstime1mi,10);
			int totendmi=Integer.parseInt(seletime1hr,10)*60+Integer.parseInt(seletime1mi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 5)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(selInterval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 5)</script>
				<%
			}
		}
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";
			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
			
			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 4)</script>
				<%
			}
		}
		if(dataErr == 0){
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			selewy			= request.getParameter("SelExpWay");
			selSource		= request.getParameter("SelDataSource1");
			selstime1		= selstime1hr;
			//selstime1		= selstime1.concat(":");
			selstime1		= selstime1.concat(selstime1mi);
			seletime1		= seletime1hr;
			//seletime1		= seletime1.concat(":");
			seletime1		= seletime1.concat(seletime1mi);
			selCfgFile		= request.getParameter("SelConfigFile");
			if(selCfgFile == null || selCfgFile.equals(""))
			{
				selCfgFile = "01/01/1900 00:00:00";
			}

			redstr = REPJSPweb;
			redstr = redstr.concat("TM_LOS_Of_Major_Expressways.jsp?");
			redstr = redstr.concat(dbid);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selenddate);
			
			redstr = redstr.concat("&p_eway=");
			redstr = redstr.concat(selewy);		
			redstr = redstr.concat("&p_ds=");
			redstr = redstr.concat(selSource);
			//redstr = redstr.concat("&p_configdate=");
			//redstr = redstr.concat(selCfgFile);
			
			redstr = redstr.concat("&p_inv=");
			redstr = redstr.concat(selInterval);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			
			redstr = redstr.concat("&p_stime=");
			redstr = redstr.concat(selstime1);
			redstr = redstr.concat("&p_etime=");
			redstr = redstr.concat(seletime1);
			redstr = redstr.concat("&username=");
			redstr = redstr.concat(userName);			
			redstr = redstr.concat("&destype=cache");
		 	response.sendRedirect(redstr);
		}
	}
	else if(sel.equals("9")){
			
		String fname = request.getParameter("Filename");
		String nameonly="";
				
		nameonly = fname.substring(0,fname.length()-4);
		out.println("nameonly: " + nameonly + "<br>");
		response.sendRedirect(STATweb + "DisplayXls.jsp?XlsFile=" + nameonly);
	
	}
	else if(sel.equals("10")){
	
		String SiteId="", StartRec="", selRec="";
		
		selRec = request.getParameter("SelRecord");
		
		i=0;
		while(i< selRec.length()){
			if(selRec.substring(i, i+1).equals("-")){
				StartRec = selRec.substring(0,i);
				SiteId = selRec.substring(i+1, selRec.length());
			}
			i++;
		}
		
		selreptype = request.getParameter("RepType");
				
		if(selreptype.equals("Class")){
			redstr = REPJSPweb;
			redstr = redstr.concat("Traffic_Data_Col_CLASS.jsp?");
			redstr = redstr.concat(dbid);
			redstr = redstr.concat("&p_selectedsite=");
			redstr = redstr.concat(SiteId);
			redstr = redstr.concat("&p_selectedstartrec=");
			redstr = redstr.concat(StartRec);
			redstr = redstr.concat("&destype=cache");
			response.sendRedirect(redstr);
		
			//response.sendRedirect(STATweb + "TM510_CLASS_zcha.jsp?userid=dbo/jurong@ithisdb&p_selectedsite=" + selSite + "&p_selectedstartrec=" + selM1StartDate + "&destype=cache");
			
		}
		else if(selreptype.equals("Speed")){
			redstr = REPJSPweb;			
			redstr = redstr.concat("Traffic_Data_Col_SPEED.jsp?");
			redstr = redstr.concat(dbid);
			redstr = redstr.concat("&p_selectedsite=");
			redstr = redstr.concat(SiteId);
			redstr = redstr.concat("&p_selectedstartrec=");
			redstr = redstr.concat(StartRec);
			redstr = redstr.concat("&destype=cache");
			
			response.sendRedirect(redstr);
		
			//response.sendRedirect(STATweb + "TM510_SPEED_zcha.jsp?userid=dbo/jurong@ithisdb&p_selectedsite=" + selSite + "&p_selectedstartrec=" + selM1StartDate + "&destype=cache");
		}
	}
	else if(sel.equals("12")){
	
	String selJuncId="";
	selJuncId = request.getParameter("SelJuncID");
		
	redstr = REPJSPweb;
		
	redstr = redstr.concat("TM_NetInfoJunc.jsp?");
	redstr = redstr.concat(dbid);
	redstr = redstr.concat("&p_site_id=");
	redstr = redstr.concat(selJuncId);
	redstr = redstr.concat("&destype=cache");
	response.sendRedirect(redstr);
	}
	else if(sel.equals("13")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 13)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 13)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 13)</script>
				<%
			}
		}

		if(dataErr == 0){
			cal3.setTime(cal1.getTime());
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 13);
				</script>
            <%
            }
		}		

		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";
				
			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
			
			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 13)</script>
				<%
			}
		}
		if(dataErr==0){				
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String seleqt = request.getParameter("SelCamID");
			String measuretype = request.getParameter("SelIntervalType");
			fusion = "";
			String fusionAVG = request.getParameter("SelFusionAVG");
			String fusion15 = request.getParameter("SelFusion15");
			String fusion85 = request.getParameter("SelFusion85");
			if(fusionAVG==null) 
			{
				fusionAVG="0";
			}
			else{ fusionAVG="1";}
			if(fusion15==null) 
			{
				fusion15="0";
			}
			else{ fusion15="1";}	
			if(fusion85==null) 
			{
				fusion85="0";
			}
			else{ fusion85="1";}
			fusion = fusion.concat(fusionAVG);
			fusion = fusion.concat(fusion15);
			fusion = fusion.concat(fusion85);
			
			redstr = REPJSPweb;
			redstr = redstr.concat("EA_SPEED.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&fussion=");	        	
			redstr = redstr.concat(fusion);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);    
			redstr = redstr.concat("&p_mtype=");	        	
			redstr = redstr.concat(measuretype); 		
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("14")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 14)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 14)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 14)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 14);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days = "";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);

			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 14)</script>
				<%
			}
		}
		if(dataErr==0){	
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String vehtype = request.getParameter("SelVehType");
			String seleqt = request.getParameter("SelCamID");
			String measuretype = request.getParameter("SelIntervalType");
			
			redstr = REPJSPweb;
			redstr = redstr.concat("EA_VEH_COUNT.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&fussion=");	        	
			redstr = redstr.concat(vehtype);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);  
			redstr = redstr.concat("&p_mtype=");	        	
			redstr = redstr.concat(measuretype);     		
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("15")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 15)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 15)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 15)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 15);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 15)</script>
				<%
			}
		}
		if(dataErr==0){				
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String seleqt = request.getParameter("SelCamID");
			String measuretype = request.getParameter("SelIntervalType");
			
			redstr = REPJSPweb;
			redstr = redstr.concat("EA_AVG_OCC.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);
			redstr = redstr.concat("&p_mtype=");	        	
			redstr = redstr.concat(measuretype);       		
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("16")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 16)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 16)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 16)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 16);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
		}
		if(dataErr==0){				
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String seleqt = request.getParameter("SelCamID");
			String measuretype = request.getParameter("SelIntervalType");
			
			redstr = REPJSPweb;
			redstr = redstr.concat("EA_AVG_HEADWAY.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);  
			redstr = redstr.concat("&p_mtype=");	        	
			redstr = redstr.concat(measuretype);     		
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("17")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 17)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String intervalType = request.getParameter("SelIntervalType");
                String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");	
                
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 17)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 17)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 17);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
			
			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 17)</script>
				<%
			}
		}
		if(dataErr==0){				
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			
			String seleqt = request.getParameter("SelCamID");
	
                        String getAreaType = request.getParameter("AreaType");
                        
                        String getReportType = request.getParameter("ReportType");
                        
                        String getVehType = request.getParameter("SelVehType");
                        
                        if(!getReportType.toString().equals("Count")){
                            fusion = "";
                            String fusionAVG = request.getParameter("SelFusionAVG");
                            String fusion15 = request.getParameter("SelFusion15");
                            String fusion85 = request.getParameter("SelFusion85");

                            if(fusionAVG==null) 
                            {
                                    fusionAVG="0";
                            }
                            else{ fusionAVG="1";}
                            if(fusion15==null) 
                            {
                                    fusion15="0";
                            }
                            else{ fusion15="1";}	
                            if(fusion85==null) 
                            {
                                    fusion85="0";
                            }
                            else{ fusion85="1";}
                            fusion = fusion.concat(fusionAVG);
                            fusion = fusion.concat(fusion15);
                            fusion = fusion.concat(fusion85);
                        }else{
                            fusion = "100";
                        }
                        
                        if(getVehType == null || getVehType == ""){
                            getVehType = "R";
                        }
                        
			redstr = REPJSPweb;
			redstr = redstr.concat("Traffic_Management_Report.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
                        redstr = redstr.concat("&p_mtype=");	        	
			redstr = redstr.concat(intervalType);
			redstr = redstr.concat("&fussion=");	        	
			redstr = redstr.concat(fusion);
			redstr = redstr.concat("&p_type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);  
                        redstr = redstr.concat("&p_report_type=");	        	
			redstr = redstr.concat(getReportType);   
                        redstr = redstr.concat("&p_area_type=");	        	
			redstr = redstr.concat(getAreaType);
                        redstr = redstr.concat("&p_veh_type=");	        	
			redstr = redstr.concat(getVehType);
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("18")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 18)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 18)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 18)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 18);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days = "";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);

			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 18)</script>
				<%
			}
		}
		if(dataErr==0){	
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String vehtype = request.getParameter("SelVehType");
			String seleqt = request.getParameter("SelCamID");
			
			redstr = REPJSPweb;
			redstr = redstr.concat("WVT_VEH_COUNT.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&fussion=");	        	
			redstr = redstr.concat(vehtype);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);      		
			redstr = redstr.concat("&destype=cache");		        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("19")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 19)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 19)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 19)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 19);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
			if(days.equals("0000000")){
				dataErr=1;
				%>
				<script>popErrMsg('Please select at least 1 day!', 19)</script>
				<%
			}
		}
		if(dataErr==0){				
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String seleqt = request.getParameter("SelCamID");
			
			redstr = REPJSPweb;
			redstr = redstr.concat("WVT_AVG_OCC.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);      		
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
	else if(sel.equals("20")){
		selstartdate = request.getParameter("datebox1");
		selenddate	= request.getParameter("datebox2");

		cal1.set(Calendar.YEAR,Integer.parseInt(selstartdate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selstartdate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selstartdate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selenddate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selenddate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selenddate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 20)</script>
			<%
		}
		
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");		
		if(dataErr == 0){					
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 20)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 20)</script>
				<%
			}
		}
		
		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.MONTH,1);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>popErrMsg('Error: End Date is more than one month later than Start Date', 20);
				</script>
            <%
            }
		}

		if(dataErr == 0){
			cal3=cal1;
            cal3.add(Calendar.DAY_OF_MONTH,14);

            if(cal3.before(cal2)) {
            	dataErr = 1;
            %>
                <script>var answer = confirm('Report generation will take more than 10 minutes. Do you want to proceed?');
			    if (!answer){
					window.open('','_self','');
					window.close();
				}
				</script>
            <%
            }
		}	
		
		String days="";
		if(dataErr == 0){
			String selmonday = request.getParameter("SelMonday");
			if(selmonday == null)
				selmonday = "0";
			String seltue = request.getParameter("SelTuesday");
			if(seltue == null)
				seltue = "0";
			String selwed = request.getParameter("SelWednesday");
			if(selwed == null)
				selwed = "0";
			String selthu = request.getParameter("SelThursday");
			if(selthu == null)
				selthu = "0";
			String selfri = request.getParameter("SelFriday");
			if(selfri == null)
				selfri = "0";
			String selsat = request.getParameter("SelSaturday");
			if(selsat == null)
				selsat = "0";
			String selsun = request.getParameter("SelSunday");
			if(selsun == null)
				selsun = "0";

			days = selsun.concat(selmonday);
			days = days.concat(seltue);
			days = days.concat(selwed);
			days = days.concat(selthu);
			days = days.concat(selfri);
			days = days.concat(selsat);
		}
		if(dataErr==0){				
			String pholiday = request.getParameter("SelPubDay");
			if(pholiday==null)
				pholiday="0";
			String showir = request.getParameter("SelIncident");
			if(showir==null)
				showir="0";
			String reptype = request.getParameter("SelRepType");
			String seleqt = request.getParameter("SelCamID");
			
			redstr = REPJSPweb;
			redstr = redstr.concat("WVT_AVG_HEADWAY.jsp?");
			redstr = redstr.concat(Key1);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selstartdate);
			redstr = redstr.concat("&starttime=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selenddate);
			redstr = redstr.concat("&endtime=");	        	
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&equipid=");	        	
			redstr = redstr.concat(seleqt);
			redstr = redstr.concat("&day=");	        	
			redstr = redstr.concat(days);
			redstr = redstr.concat("&holiday=");	        	
			redstr = redstr.concat(pholiday);
			redstr = redstr.concat("&interval=");	        	
			redstr = redstr.concat(interval);
			redstr = redstr.concat("&type=");	        	
			redstr = redstr.concat(reptype);
			redstr = redstr.concat("&showir=");	        	
			redstr = redstr.concat(showir);      		
			redstr = redstr.concat("&destype=cache");	        			
			response.sendRedirect(redstr);
		}						
	}
%>
</BODY>
</HTML>




