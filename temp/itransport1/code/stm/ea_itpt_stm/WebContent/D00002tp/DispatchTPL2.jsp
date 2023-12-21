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
<title>Dispatch TP 2 Page</title>
<base target="main">

<%@ include file="../webaddress.jsp"%>

<script language="JavaScript">
function popErrMsg(msg, sel)
{
	alert(msg);
	if(sel == 1)
	{
		window.close();
	}
	else if(sel == 2)
	{
		window.close();
	}
	else if(sel == 4){	document.location="TP404_TravelTimeCfg.jsp";}
	else if(sel == 5){	document.location="TP405_NetInfoLinkCfg.jsp";}
	else if(sel == 8)
	{
		window.close();
	}
}

function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>

</HEAD>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">
<% 
 String userName = (sessionUtil.getUser() != null && sessionUtil.getUser().getUsername() != null) ? sessionUtil.getUser().getUsername() : "";
%>


<%	
	String sel="";
	String temp="";
	int dataErr = 0;
	String chkchar="";
	String temp1="";
	String tempstr="";
	String selLink="";
	String selLinkID="";
	int i, starti=0;
	int isLink=0;
	int mylength=0;
	String selM1StartDate ="";
	String selM1EndDate ="";
	String selstime1hr="", selstime1mi="",seletime1hr="", seletime1mi="";
	String selstime2hr="", selstime2mi="",seletime2hr="", seletime2mi="";
	String selstime1="", seletime1="", selstime2="", seletime2="";
	String selweekday="";
	String selsatday="";
	String selsunday="";
	String selEqtId="", selOstnId="", selSiteId="";
	String selDisplay="";
	String selDirection="";
	String selcategory="";
	String selewayname="";
	
	// ********** redirect string formattion ************* //
	//String dbid = DBuserid;
	
	String dbid = Key1;
	String desformat = REPORTdesformat;
	String mimetype = REPORTmimetype;
	String redstr = "";
	sel = request.getParameter("Sel");
	Calendar cal1 = Calendar.getInstance();
	Calendar cal2 = Calendar.getInstance();
	DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1, date2;

	if(sel.equals("2"))
	{
		selM1StartDate = request.getParameter("SDATE");
		selM1EndDate = request.getParameter("EDATE");
		
		cal1.set(Calendar.YEAR,Integer.parseInt(selM1StartDate.substring(6,10),10));
		cal1.set(Calendar.MONTH,Integer.parseInt(selM1StartDate.substring(3,5),10)-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1StartDate.substring(0,2),10));
		cal2.set(Calendar.YEAR,Integer.parseInt(selM1EndDate.substring(6,10),10));
		cal2.set(Calendar.MONTH,Integer.parseInt(selM1EndDate.substring(3,5),10)-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1EndDate.substring(0,2),10));
		if(cal1.after(cal2))
		{
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date', 2)</script>
			<%
		}
		
		if(dataErr == 0)
		{
			selweekday 	= request.getParameter("SelWeekDay");
			selsatday 	= request.getParameter("SelSatDay");
			selsunday 	= request.getParameter("SelSunDay");		
			if(selweekday == null)	selweekday	= "0";
			if(selsatday == null)	selsatday	= "0";
			if(selsunday == null)	selsunday	= "0";
			if(selweekday.equals("0") && selsatday.equals("0") && selsunday.equals("0")){
				dataErr = 1;
				%>
				<script>popErrMsg('Please have at least one selection for Day Includes', 2)</script>
				<%	
			}
		}
		if(dataErr == 0)
		{
			selEqtId 	= request.getParameter("EQTID");
			selOstnId 	= request.getParameter("OSTNID");
			selSiteId 	= request.getParameter("SITEID");
			selDirection	= request.getParameter("Direction");
			selcategory = request.getParameter("selR1");
			selewayname = request.getParameter("selewaylab");
			redstr = REPJSPweb;		
			redstr = redstr.concat("TP_TrafficCountLink.jsp?");
			redstr = redstr.concat(dbid);
			redstr = redstr.concat("&p_sdate=");
			redstr = redstr.concat(selM1StartDate);
			redstr = redstr.concat("&p_edate=");
			redstr = redstr.concat(selM1EndDate);
			redstr = redstr.concat("&p_d_selected=");
			redstr = redstr.concat(selweekday);
			redstr = redstr.concat(selsatday);
			redstr = redstr.concat(selsunday);
			redstr = redstr.concat("&p_equip_id=");
			redstr = redstr.concat(selEqtId);
			redstr = redstr.concat("&p_gantry_id=");
			redstr = redstr.concat(selOstnId);
			redstr = redstr.concat("&p_site_id=");
			redstr = redstr.concat(selSiteId);
			redstr = redstr.concat("&p_dir=");
			redstr = redstr.concat(selDirection);
			redstr = redstr.concat("&p_cate=");
			redstr = redstr.concat(selcategory);	
			redstr = redstr.concat("&P_ewaylab=");
			redstr = redstr.concat(selewayname);				
			redstr = redstr.concat("&destype=cache");
			response.sendRedirect(redstr);		
		}
	}
	else if(sel.equals("3"))
	{
		//response.sendRedirect("http://10.66.8.168:8888/reports/examples/Tools/ERPRATE.jsp?userid=SCOTT/tiger@tt0103");
		//response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=emas2722_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=HTMLcss&P_selectedmonth=200301&destype=cache");
	}
	else if(sel.equals("4"))
	{
		String selDate="";
		selDate = request.getParameter("datebox1");
		out.println("date: " + selDate + "<br>");

		// bypass first

		selLink="";
		selLink = request.getParameter("RouteLinkID");
		if((selLink == null) || (selLink.length() == 0))
		{
			dataErr = 1;
			%>
			<script>popErrMsg('Link ID error: No link ID', 4)</script>
			<%
		}
		else
		{
			starti=0;
			mylength = selLink.length();
			out.println("Link: " + selLink + " -- mylength: " + mylength  + "<br>");
			for(i=0; i<mylength; i++)
			{
				chkchar = selLink.substring(i, i+1);
				//out.println("chk: " + chkchar + "<br>");
				if(chkchar.equals(","))
				{
					temp = selLink.substring(starti, i);
					out.println("temp: " + temp + "<br>");
					if(temp.length() != 9)
					{
						dataErr = 1;
						%>
						<script>popErrMsg('Link ID error: length error', 4)</script>
						<%
					}
					
					try 
					{
						isLink = Integer.parseInt(temp);
						starti = i+1;
					} 
					catch (NumberFormatException e) 
					{
						dataErr = 1;
						out.println("temp: " + temp + "<br>");
						%>
						<script>popErrMsg('Link ID error: Not numbers', 4)</script>
						<%
					}
				}
				else if(i+1 == mylength)
				{
					temp = selLink.substring(starti, i+1);
					out.println("last temp: " + temp + "<br>");
					if(temp.length() != 9)
					{
						dataErr = 1;
						%>
						<script>popErrMsg('Link ID error: length error', 4)</script>
						<%
					}
					
					try 
					{
						isLink = Integer.parseInt(temp);
					} 
					catch (NumberFormatException e) 
					{
						dataErr = 1;
						out.println("temp: " + temp + "<br>");
						%>
						<script>popErrMsg('Link ID error: Not numbers', 4)</script>
						<%
					}
				}
			}
		}
		
		if(dataErr == 0)
		{
			String selHour = request.getParameter("SelHour");
			String selMinute = request.getParameter("SelMinute");
			
			String selTime="";
			selTime = selDate.concat(" ");
			selTime = selTime.concat(selHour);
			selTime = selTime.concat(selMinute);
			
			selDisplay = request.getParameter("DisplayType");
			
			response.sendRedirect(STATweb + "TravelTimeRep.jsp?SelTime=" + selTime + "&SelLink=" + selLink + "&DisplayType=" + selDisplay);
		}
	}	

	else if(sel.equals("6"))
	{
		String selJuncId="";
		selJuncId = request.getParameter("SelJuncID");
	        
		redstr = REPJSPweb;
			
		redstr = redstr.concat("TP_NetInfoJunc.jsp?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&p_site_id=");
		redstr = redstr.concat(selJuncId);
		redstr = redstr.concat("&destype=cache");
		response.sendRedirect(redstr);
	}
	else if(sel.equals("7"))
	{
			
		String fname = request.getParameter("Filename");
		String nameonly="";
				
		nameonly = fname.substring(0,fname.length()-4);
		out.println("nameonly: " + nameonly + "<br>");
		response.sendRedirect(STATweb + "DisplayXls.jsp?XlsFile=" + nameonly);
	
	}
	else if(sel.equals("8")){
	
		String selJuncId="";
		String selInterval="30";
		selJuncId = request.getParameter("SelJuncID");
		selM1StartDate = request.getParameter("datebox1");

		redstr = REPJSPweb;
			
		redstr = redstr.concat("TP_JuncCountData.jsp?");
		redstr = redstr.concat(dbid);
		redstr = redstr.concat("&p_site_id=");
		redstr = redstr.concat(selJuncId);
		redstr = redstr.concat("&p_date=");
		redstr = redstr.concat(selM1StartDate);
		redstr = redstr.concat("&interval=");
		redstr = redstr.concat(selInterval);
		redstr = redstr.concat("&destype=cache");
		response.sendRedirect(redstr);
		
	}
%>
</BODY>
</HTML>




