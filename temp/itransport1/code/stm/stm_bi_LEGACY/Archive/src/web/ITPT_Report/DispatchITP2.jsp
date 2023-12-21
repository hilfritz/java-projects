<%@ page language="java" import="java.util.Calendar,
                                 java.util.Date,java.lang.*,itransport.stm.*, java.io.*, java.util.*, java.text.*,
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
<title>Dispatch i-Transport Level 2 Page</title>
<base target="main">
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=ITPTReport%>Template.html";
}

function popErrMsg(msg, sel)
{
	alert(msg);
	window.close();
}

function popErrMsg1(msg)
{
	alert(msg);
	
	document.location="<%=ITPTReport%>TM503_ERPReviewCfg.jsp";
}

</script>
</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	/*String deptId = (String) session.getAttribute("deptId"); 
	String userName = (String) session.getAttribute("userId");
	
	if(deptId == null){
		response.sendRedirect(ITPTReport + "CheckNull.jsp");
	}
	else if(deptId.equals("TEWG")||(deptId.equals("ITSC"))||(deptId.equals("STAT"))){*/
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

	if(sel.equals("1")){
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 1)</script>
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 1)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 1)</script>
					<%
				}
			}

			if(dataErr==0){				
			
				String repspeeddata = request.getParameter("SelDataSpeed");
				String repoccdata = request.getParameter("SelDataOcc");
				String rephdwaydata = request.getParameter("SelDataHeadway");
				String repvoldata = request.getParameter("SelDataVol");
				String repclassdata = request.getParameter("SelDataClass");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
		
				if (repspeeddata==null){
					repspeeddata="-";
				}
				if (repoccdata==null){
					repoccdata="-";
				}
				if (rephdwaydata==null){
					rephdwaydata="-";
				}
				if (repvoldata==null){
					repvoldata="-";
				}
				if (repclassdata==null){
					repclassdata="-";
				}	
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("EMAS_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);
	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		
	        	redstr = redstr.concat("&typehdway="); 
	        	redstr = redstr.concat(rephdwaydata);    		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata); 
	        	redstr = redstr.concat("&typeclass=");  
	        	redstr = redstr.concat(repclassdata);  				
	        	redstr = redstr.concat("&destype=cache");  				
	        	response.sendRedirect(redstr);
			}						
		}
	else if(sel.equals("2")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 2)</script>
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 2)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 2)</script>
					<%
				}
			}

			if(dataErr==0){				
				String repspeeddata = request.getParameter("SelDataSpeed");
				String repoccdata = request.getParameter("SelDataOcc");
				String repvoldata = request.getParameter("SelDataVol");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
				if (repspeeddata==null){
					repspeeddata="-";
				}
				if (repoccdata==null){
					repoccdata="-";
				}
				if (repvoldata==null){
					repvoldata="-";
				}		
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("ERP_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);
	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		  		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata);    		
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
		else if(sel.equals("3")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 3)</script>
				<%
			}
			
			//String interval = request.getParameter("SelInterval");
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 3)</script>
					<%
				}
			}

			if(dataErr==0){				

				//String reptype = request.getParameter("SelRepType");
				String seleqt = request.getParameter("SelCamID");
				String[] splitEqt = seleqt.split("-");
                                
                                
				redstr = REPJSPweb;
	    		redstr = redstr.concat("GLIDE_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(splitEqt[0]);
                        redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(splitEqt[1]);
	        	//redstr = redstr.concat("&interval=");	        	
	        	//redstr = redstr.concat(interval);
	        	//redstr = redstr.concat("&type=");	        	
	        	//redstr = redstr.concat(reptype);    		
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
		else if(sel.equals("4")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 4)</script>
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 4)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 4)</script>
					<%
				}
			}

			if(dataErr==0){				

				//String reptype = request.getParameter("SelRepType");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
		
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("TFScan_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);		
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
		else if(sel.equals("5")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 5)</script>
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 5)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 5)</script>
					<%
				}
			}

			if(dataErr==0){				
                            String repspeeddata = request.getParameter("SelDataSpeed");
                            String repoccdata = request.getParameter("SelDataOcc");
                            String rephdwaydata = request.getParameter("SelDataHeadway");
                            String repvoldata = request.getParameter("SelDataVol");
                            String repclassdata = request.getParameter("SelDataClass");
                            String seleqt = request.getParameter("SelCamID");
                            String selmeasuretype= request.getParameter("SelIntervalType");
                            String sellanetype= request.getParameter("SelLaneType");
                            String eqtid=""; String eqtname="";

                            if (repspeeddata==null){
                                    repspeeddata="-";
                            }
                            if (repoccdata==null){
                                    repoccdata="-";
                            }
                            if (rephdwaydata==null){
                                    rephdwaydata="-";
                            }
                            if (repvoldata==null){
                                    repvoldata="-";
                            }
                            if (repclassdata==null){
                                    repclassdata="-";
                            }				
                            if (seleqt==null) {
                                    eqtid = "";
                                    eqtname="";
                            }
                            else {
                            int mIndex = seleqt.indexOf("-");
                            eqtid = seleqt.substring(0,mIndex).trim();
                            eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}

                        redstr = REPJSPweb;
	    		redstr = redstr.concat("EA_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);
	        	redstr = redstr.concat("&p_mtype=");	        	
	        	redstr = redstr.concat(selmeasuretype); 
	        	redstr = redstr.concat("&p_lane=");	        	
	        	redstr = redstr.concat(sellanetype);  
	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		
	        	redstr = redstr.concat("&typehdway="); 
	        	redstr = redstr.concat(rephdwaydata);    		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata);  	
	        	redstr = redstr.concat("&typeclass=");  
	        	redstr = redstr.concat(repclassdata);  				
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
		else if(sel.equals("6")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 6)</script>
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 6)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 6)</script>
					<%
				}
			}

			if(dataErr==0){				
				String repspeeddata = request.getParameter("SelDataSpeed");
				String repoccdata = request.getParameter("SelDataOcc");
				String rephdwaydata = request.getParameter("SelDataHeadway");
				String repvoldata = request.getParameter("SelDataVol");
				String repclassdata = request.getParameter("SelDataClass");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
				if (repspeeddata==null){
					repspeeddata="-";
				}
				if (repoccdata==null){
					repoccdata="-";
				}
				if (rephdwaydata==null){
					rephdwaydata="-";
				}
				if (repvoldata==null){
					repvoldata="-";
				}	
				if (repclassdata==null){
					repclassdata="-";
				}				
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("KPE_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);
 	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		
	        	redstr = redstr.concat("&typehdway="); 
	        	redstr = redstr.concat(rephdwaydata);    		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata);   
	        	redstr = redstr.concat("&typeclass=");  
	        	redstr = redstr.concat(repclassdata); 				
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
		else if(sel.equals("7")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 7)</script>
				<%
			}
			
			String interval = request.getParameter("SelInterval");
			String selstarthr = request.getParameter("CBDStartHr");
			String selstartmi = request.getParameter("CBDStartMi");
			String selendhr = request.getParameter("CBDEndHr");
			String selendmi = request.getParameter("CBDEndMi");
                        String selmeasuretype= request.getParameter("SelIntervalType");
	
			if(dataErr == 0){					
				int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
				int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
				if(totstartmi>totendmi){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Start Time later than End Time', 7)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 7)</script>
					<%
				}
			}

			if(dataErr==0){				
				String repspeeddata = request.getParameter("SelDataSpeed");
				String repoccdata = request.getParameter("SelDataOcc");
				String rephdwaydata = request.getParameter("SelDataHeadway");
				String repvoldata = request.getParameter("SelDataVol");
				String repclassdata = request.getParameter("SelDataClass");
				String sellanetype= request.getParameter("SelLaneType");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
				if (repspeeddata==null){
					repspeeddata="-";
				}
				if (repoccdata==null){
					repoccdata="-";
				}
				if (rephdwaydata==null){
					rephdwaydata="-";
				}
				if (repvoldata==null){
					repvoldata="-";
				}
				if (repclassdata==null){
					repclassdata="-";
				}				
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("WVT_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");
     	        	redstr = redstr.concat(interval);
                        redstr = redstr.concat("&p_mtype=");	        	
	        	redstr = redstr.concat(selmeasuretype);   
 	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		
	        	redstr = redstr.concat("&typehdway="); 
	        	redstr = redstr.concat(rephdwaydata);    		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata); 
	        	redstr = redstr.concat("&typeclass=");  
	        	redstr = redstr.concat(repclassdata); 
	        	redstr = redstr.concat("&p_lane=");	        	
	        	redstr = redstr.concat(sellanetype);  				
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		}  
		else if(sel.equals("8")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 8)</script>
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
					<script>popErrMsg('Time selection error: Start Time later than End Time', 8)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 8)</script>
					<%
				}
			}

			if(dataErr==0){				
				String repspeeddata = request.getParameter("SelDataSpeed");
				String repoccdata = request.getParameter("SelDataOcc");
				String rephdwaydata = request.getParameter("SelDataHeadway");
				String repvoldata = request.getParameter("SelDataVol");
				String repclassdata = request.getParameter("SelDataClass");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
				if (repspeeddata==null){
					repspeeddata="-";
				}
				if (repoccdata==null){
					repoccdata="-";
				}
				if (rephdwaydata==null){
					rephdwaydata="-";
				}
				if (repvoldata==null){
					repvoldata="-";
				}
				if (repclassdata==null){
					repclassdata="-";
				}
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("CTE_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);
	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		
	        	redstr = redstr.concat("&typehdway="); 
	        	redstr = redstr.concat(rephdwaydata);    		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata); 
	        	redstr = redstr.concat("&typeclass=");  
	        	redstr = redstr.concat(repclassdata); 				
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
		else if(sel.equals("9")){ 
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
				<script>popErrMsg('Date selection error: Start Date later than End Date', 9)</script>
				<%
			}
			
			String interval = request.getParameter("SelInterval");
			String selstarthr = request.getParameter("CBDStartHr");
			String selstartmi = request.getParameter("CBDStartMi");
			String selendhr = request.getParameter("CBDEndHr");
			String selendmi = request.getParameter("CBDEndMi");
                        String selmeasuretype= request.getParameter("SelIntervalType");
                        
			if(dataErr == 0){					
				int totstartmi=Integer.parseInt(selstarthr,10)*60+Integer.parseInt(selstartmi,10);
				int totendmi=Integer.parseInt(selendhr,10)*60+Integer.parseInt(selendmi,10);
				if(totstartmi>totendmi){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Start Time later than End Time', 9)</script>
					<%
				}
				if(((totendmi-totstartmi)%Integer.parseInt(interval,10))>0){
					dataErr = 1;
					%>
					<script>popErrMsg('Time selection error: Time range is not multiple of interval', 9)</script>
					<%
				}
			}

			if(dataErr==0){				
				String repspeeddata = request.getParameter("SelDataSpeed");
				String repoccdata = request.getParameter("SelDataOcc");
				String rephdwaydata = request.getParameter("SelDataHeadway");
				String repvoldata = request.getParameter("SelDataVol");
				String repclassdata = request.getParameter("SelDataClass");
				String sellanetype= request.getParameter("SelLaneType");
				String seleqt = request.getParameter("SelCamID");
				String eqtid=""; String eqtname="";
				if (repspeeddata==null){
					repspeeddata="-";
				}
				if (repoccdata==null){
					repoccdata="-";
				}
				if (rephdwaydata==null){
					rephdwaydata="-";
				}
				if (repvoldata==null){
					repvoldata="-";
				}
				if (repclassdata==null){
					repclassdata="-";
				}				
				if (seleqt==null) {
					eqtid = "";
					eqtname="";
				}
				else {
				int mIndex = seleqt.indexOf("-");
				eqtid = seleqt.substring(0,mIndex).trim();
				eqtname = seleqt.substring(mIndex+1, seleqt.length()).trim();}
				
				redstr = REPJSPweb;
	    		redstr = redstr.concat("FCT_RAW_DATA.jsp?");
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
	        	redstr = redstr.concat(eqtid);
	        	redstr = redstr.concat("&locdesc=");	        	
	        	redstr = redstr.concat(eqtname);
	        	redstr = redstr.concat("&interval=");	        	
	        	redstr = redstr.concat(interval);
                        redstr = redstr.concat("&p_mtype=");	        	
	        	redstr = redstr.concat(selmeasuretype);
 	        	redstr = redstr.concat("&typespeed=");	        	
	        	redstr = redstr.concat(repspeeddata); 
	        	redstr = redstr.concat("&typeocc=");				
	        	redstr = redstr.concat(repoccdata);    		
	        	redstr = redstr.concat("&typehdway="); 
	        	redstr = redstr.concat(rephdwaydata);    		
	        	redstr = redstr.concat("&typevol=");  
	        	redstr = redstr.concat(repvoldata); 
	        	redstr = redstr.concat("&typeclass=");  
	        	redstr = redstr.concat(repclassdata); 				
	        	redstr = redstr.concat("&p_lane=");	        	
	        	redstr = redstr.concat(sellanetype);  				
	        	redstr = redstr.concat("&destype=cache");       			
	        	response.sendRedirect(redstr);
			}			
		} 
%>


</BODY>
</HTML>




