<%@ page language="java" import="java.util.Calendar,
                                 java.text.DateFormat,
								 java.text.SimpleDateFormat,
								 java.util.Date,
								 java.text.ParseException,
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
<meta HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Dispatch RDSEU Level 2 Page</title>
<base target="main">

<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popErrMsg(msg, sel)
{
	popMsg(msg);
	if(sel == 1) 	document.location="<%=D00003rs%>RDSEU701_ExWayCfg.jsp<%= paramStr %>";
	else if(sel == 2)	document.location="<%=D00003rs%>RDSEU702_RdDetCfg.jsp<%= paramStr %>";
	else if(sel == 3)	document.location="<%=D00003rs%>RDSEU701_EACfg.jsp<%= paramStr %>";
	else if(sel == 4)	document.location="<%=D00003rs%>RDSEU703_AccRecord.jsp<%= paramStr %>";
	window.close();

}
</script>
</head>

<body bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth="10" marginheight="0" alink="#FFFFFF">

<%
	 String userName = (sessionUtil.getUser() != null && sessionUtil.getUser().getUsername() != null) ? sessionUtil.getUser().getUsername() : "";
	Calendar cal1 = Calendar.getInstance();
	Calendar cal2 = Calendar.getInstance();
    Calendar cal3 = Calendar.getInstance(); 	
        	
        DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1, date2;
	
	int dataErr = 0;	
	int i;
		
	String selStartDate ="";
	String selEndDate = "";
	String sel = "";
	String selRoadType = "";
	
	String selJuncId="";
	String selRoad = "";
	String siteId="";
	String startRec="";
	String selRec="";	
	String selDetId=""; 	
	String DetDesc="";
	String redstr="";
	String ewayname = "";
	String dir ="";
		
	String selDateRange="";  //flag of selecting start date and end date for Arterial Road
	
			
	sel = request.getParameter("Sel");

	if(sel.equals("1")){
	
	        selRoadType = request.getParameter("SelRoadType");
			
		//SelRoadType=2 for Arterial Road; =1 for Exway 
				
		if(selRoadType.equals("2")){	
			
			selRec = request.getParameter("SelRecord");		
			i=0;
			while(i < selRec.length()){
				if(selRec.substring(i, i+1).equals("-")){
					startRec = selRec.substring(0,i);
					siteId = selRec.substring(i+1, selRec.length());
				}
				i++;
			}
			selDateRange=request.getParameter("RSelDate");
		}

		else if(selRoadType.equals("1")){
        	selRoad = request.getParameter("SelRoad");	
			selDetId=request.getParameter("SelDetId");
			
			if(selRoad==null){selRoad="";}
			else
			{
				int rindex = selRoad.indexOf("-");
				ewayname = selRoad.substring(rindex+1,selRoad.length()-1).trim();
				dir = selRoad.substring(0,rindex).trim();
			}
			
			if(selDetId==null) 
			{DetDesc="";selDetId="";}
			else
			{
				int mIndex = selDetId.indexOf("-");
				DetDesc = selDetId.substring(mIndex+1,selDetId.length()).trim();
				selDetId = selDetId.substring(0,mIndex).trim();
			}    
        }
    
        if(selDateRange.equals("1")||selRoadType.equals("1")) { 
                    
			selStartDate = request.getParameter("datebox1");
			selEndDate = request.getParameter("datebox2");

			cal1.set(Calendar.YEAR,Integer.parseInt(selStartDate.substring(6,10),10));
			cal1.set(Calendar.MONTH,Integer.parseInt(selStartDate.substring(3,5),10)-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selStartDate.substring(0,2),10));

			cal2.set(Calendar.YEAR,Integer.parseInt(selEndDate.substring(6,10),10));
			cal2.set(Calendar.MONTH,Integer.parseInt(selEndDate.substring(3,5),10)-1);
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selEndDate.substring(0,2),10));

			if(cal1.after(cal2)){
			   dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 1)</script>
			<%
			}
			cal3=cal1;
						cal3.add(Calendar.DATE,cal1.getActualMaximum(Calendar.DAY_OF_MONTH));
						if(cal3.before(cal2)) {
				dataErr = 1;
				%>
				<script>popErrMsg('Date selection error: End Date is more than one month later than Start Date', 1)</script>
				<%
			}	
		}
			
		if(dataErr == 0){
			if (selRoadType.equals("1")){
				redstr = REPJSPweb;
	    		redstr = redstr.concat("EMAS_Counting_Station.jsp?");
	    		redstr = redstr.concat(Key1);
				redstr = redstr.concat("&p_sdate=");
				redstr = redstr.concat(selStartDate);
				redstr = redstr.concat("&p_edate=");
				redstr = redstr.concat(selEndDate);
				redstr = redstr.concat("&p_sroad_id=");
				redstr = redstr.concat(ewayname);
				redstr = redstr.concat("&p_det_id=");
				redstr = redstr.concat(selDetId);	
				redstr = redstr.concat("&p_dir_id=");
				redstr = redstr.concat(dir);
				//redstr = redstr.concat("&p_det_desc=");
				//redstr = redstr.concat(DetDesc);					
				redstr = redstr.concat("&destype=cache");
				response.sendRedirect(redstr);
			}
			else 
			{
				redstr = REPJSPweb;
				if (selDateRange.equals("0"))				
				   redstr = redstr.concat("ARTRD_Counting_Station_LocSite.jsp?");
				else
				   redstr = redstr.concat("ARTRD_Counting_Station_DATE.jsp?");
				
				redstr = redstr.concat(Key1);
				redstr = redstr.concat("&p_site=");
				redstr = redstr.concat(siteId);
				redstr = redstr.concat("&p_startrec=");
				redstr = redstr.concat(startRec);					
				redstr = redstr.concat("&p_startdate=");
				redstr = redstr.concat(selStartDate);					
				redstr = redstr.concat("&p_enddate=");
				redstr = redstr.concat(selEndDate);					

				redstr = redstr.concat("&destype=cache");						
				response.sendRedirect(redstr);
			}		
		}	
	}

	else if(sel.equals("2")){

		selJuncId = request.getParameter("SelJuncID");
		selStartDate = request.getParameter("datebox1");

		redstr = REPJSPweb;			
		redstr = redstr.concat("RoadDetectorReport.jsp?");			
		redstr = redstr.concat(Key1);
		redstr = redstr.concat("&p_sdate=");
		redstr = redstr.concat(selStartDate);
		redstr = redstr.concat("&p_site_id=");
		redstr = redstr.concat(selJuncId);
		redstr = redstr.concat("&destype=cache");
		response.sendRedirect(redstr);
					
		//response.sendRedirect(D00003rs + "RdDetReport.jsp?SelJuncID=" + selJuncId +
		//"&P_SDate=" + selStartDate + "&P_EDate=" + selEndDate);
	
	}
	else if(sel.equals("3")){
		selRoad = request.getParameter("SelRoadName");
        selDetId = request.getParameter("SelDetId");

		selStartDate = request.getParameter("datebox1");
		selEndDate = request.getParameter("datebox2");

        if(dataErr==0){
			cal1.set(Calendar.YEAR,Integer.parseInt(selStartDate.substring(6,10),10));
			cal1.set(Calendar.MONTH,Integer.parseInt(selStartDate.substring(3,5),10)-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selStartDate.substring(0,2),10));

			cal2.set(Calendar.YEAR,Integer.parseInt(selEndDate.substring(6,10),10));
			cal2.set(Calendar.MONTH,Integer.parseInt(selEndDate.substring(3,5),10)-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selEndDate.substring(0,2),10));
			if(cal1.after(cal2)){
				dataErr = 1;
				%>
				<script>popErrMsg('Date selection error: Start Date later than End Date', 3)</script>
				<%
			}
		}
		String interval = request.getParameter("SelInterval");
		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");	
        if(dataErr==0){		
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 3)</script>
				<%
			}
			if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Time range is not multiple of interval', 3)</script>
				<%
			}
		}        		
		if(dataErr == 0){	
			int fhr = (Integer.parseInt(selstarthr,10));
			int fmi = (Integer.parseInt(selstartmi,10));
			int thr = (Integer.parseInt(selendhr,10));
			int tmi= (Integer.parseInt(selendmi,10));
			selstarthr = new Integer(fhr).toString();
			selstartmi = new Integer(fmi).toString();
			selendhr=new Integer(thr).toString();
			selendmi=new Integer(tmi).toString();
			
    	redstr = REPJSPweb;
    	redstr = redstr.concat("EA_Counting_Station.jsp?");
		redstr = redstr.concat(Key1);	
		redstr = redstr.concat("&p_sroad_id=");
		redstr = redstr.concat(selRoad);
		redstr = redstr.concat("&p_sdate=");
		redstr = redstr.concat(selStartDate);
		redstr = redstr.concat("&p_edate=");
		redstr = redstr.concat(selEndDate);
		redstr = redstr.concat("&p_from_hr=");
		redstr = redstr.concat(selstarthr);
		redstr = redstr.concat("&p_from_mi=");
		redstr = redstr.concat(selstartmi);
		redstr = redstr.concat("&p_to_hr=");
		redstr = redstr.concat(selendhr);
		redstr = redstr.concat("&p_to_mi=");
		redstr = redstr.concat(selendmi);
		redstr = redstr.concat("&p_equip_id=");
		redstr = redstr.concat(selDetId);	
		redstr = redstr.concat("&p_interval=");
		redstr = redstr.concat(interval);
		redstr = redstr.concat("&destype=cache");	
		
		//session.setAttribute("redstr",redstr);
		//response.sendRedirect("../usernameErr.jsp");
		response.sendRedirect(redstr);	
        }
	}
	else if(sel.equals("4")){
		selStartDate = request.getParameter("datebox1");
		selEndDate = request.getParameter("datebox2");

		String selstarthr = request.getParameter("CBDStartHr");
		String selstartmi = request.getParameter("CBDStartMi");
		String selendhr = request.getParameter("CBDEndHr");
		String selendmi = request.getParameter("CBDEndMi");
		
		cal1.set(Calendar.YEAR,Integer.parseInt(selStartDate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selStartDate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selStartDate.substring(0,2),10));

		cal2.set(Calendar.YEAR,Integer.parseInt(selEndDate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selEndDate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selEndDate.substring(0,2),10));
		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 4)</script>
			<%
		}
		
		if(dataErr == 0){
			int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
			int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
			if(totstartmi>totendmi){
				dataErr = 1;
				%>
				<script>popErrMsg('Time selection error: Start Time later than End Time', 4)</script>
				<%
			}
		}
		if(dataErr == 0){
			selRoad = request.getParameter("SelRoad");			//==null?"" : request.getParameter("SelRoad");
			selRoadType = request.getParameter("SelRoadType"); 	//? "" : request.getParameter("SelRoadType");	

			redstr = REPJSPweb;
			redstr = redstr.concat("Accident_Record_on_Art_Exway.jsp?");
			redstr = redstr.concat(Key1);	
			redstr = redstr.concat("&roadname=");
			redstr = redstr.concat(selRoad);
			redstr = redstr.concat("&roadcate=");
			redstr = redstr.concat(selRoadType);
			redstr = redstr.concat("&startdate=");
			redstr = redstr.concat(selStartDate);
			redstr = redstr.concat("&enddate=");
			redstr = redstr.concat(selEndDate);
			redstr = redstr.concat("&from_hh=");
			redstr = redstr.concat(selstarthr);
			redstr = redstr.concat("&from_mm=");
			redstr = redstr.concat(selstartmi);
			redstr = redstr.concat("&to_hh=");
			redstr = redstr.concat(selendhr);
			redstr = redstr.concat("&to_mm=");
			redstr = redstr.concat(selendmi);
			redstr = redstr.concat("&destype=cache");	
			response.sendRedirect(redstr);	
		}
	}
%>

</body>
</html>
