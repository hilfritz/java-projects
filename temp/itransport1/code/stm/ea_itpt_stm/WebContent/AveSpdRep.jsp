
<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Average Speed Report Page</title>
<base target="main">


<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	window.close();
}

function popErrMsg(msg)
{
	alert(msg);
	
	//document.location="<%=STATweb%>TM5_1_1RepList.jsp";
	window.close();
}

</script>
</HEAD>

<%@ page language="java" import="java.lang.*, java.util.*, java.text.*, java.util.Calendar" %>


<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<% 
	String selM1StartDate="";
	String selM1EndDate="";
	String selInterval="";
	String selSource1="";
	String selSource2="";
	String selCfgFile="";
	String selCBDStartHr="", selCBDStartMi="";
	String selCBDEndHr="", selCBDEndMi="";
	String selOTHStartHr="", selOTHStartMi="";
	String selOTHEndHr="", selOTHEndMi="";
	int	   day1, sat1flag=1;
	int	dataErr=0;
	int chkvalue=0;

	DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1=null;
	Date date2=null;

	selM1StartDate = request.getParameter("datebox1");
	selM1EndDate = request.getParameter("datebox2");

	try {
			date1 = (Date)formatter.parse(selM1StartDate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Start Date error: Please select a date')</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selM1EndDate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('End Date error: Please select a date')</script>
		<%
		}

	if(dataErr == 0){
		selInterval = request.getParameter("SelInterval");
		selSource1 = request.getParameter("SelDataSource1");
		selSource2 = request.getParameter("SelDataSource2");
		selCfgFile = request.getParameter("SelConfigFile");
		selCBDStartHr = request.getParameter("CBDStartHr");
		selCBDStartMi = request.getParameter("CBDStartMi");
		selCBDEndHr = request.getParameter("CBDEndHr");
		selCBDEndMi = request.getParameter("CBDEndMi");
		selOTHStartHr = request.getParameter("OTHStartHr");
		selOTHStartMi = request.getParameter("OTHStartMi");
		selOTHEndHr = request.getParameter("OTHEndHr");
		selOTHEndMi = request.getParameter("OTHEndMi");

		Calendar cal1 = Calendar.getInstance();
		cal1.set(Calendar.YEAR,Integer.parseInt(selM1StartDate.substring(6,10)));
		cal1.set(Calendar.MONTH,Integer.parseInt(selM1StartDate.substring(3,5))-1);
		cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1StartDate.substring(0,2)));
	
		Calendar cal2 = Calendar.getInstance();
		cal2.set(Calendar.YEAR,Integer.parseInt(selM1EndDate.substring(6,10)));
		cal2.set(Calendar.MONTH,Integer.parseInt(selM1EndDate.substring(3,5))-1);	
		cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1EndDate.substring(0,2)));

		if(cal1.after(cal2)){
			dataErr = 1;
			%>
			<script>popErrMsg('Date selection error: Start Date later than End Date')</script>
			<%
		}

		day1 = 7 - cal1.get(Calendar.DAY_OF_WEEK);	// get day_of_week for date 1
		cal1.add(Calendar.DATE, day1);				// date 1 + return of day_of_week
		if (cal1.after(cal2)) sat1flag=0;			// date 1 - date 2

		if(sat1flag == 0){
			out.println("Month date setting error : no Saturday" + "<br>");
			out.println("<script>popAlert('Invalie data selection')</script>");
			//out.println("<meta http-equiv=refresh content=1;url='TM5_1_1RepList.jsp'>");
		}
		else{

			//String dbid = DBuserid;

			String dbid = Key1;

			String strRep="";
			strRep = REPJSPweb;
			//strRep = strRep.concat("TM5.1.1_zcha.jsp?userid=");
			//strRep = strRep.concat(dbid);
			
			strRep = strRep.concat("TM5.1.1_zcha.jsp?");
			strRep = strRep.concat(dbid);
			strRep = strRep.concat("&p_ds1=");
			strRep = strRep.concat(selSource1);
	
			strRep = strRep.concat("&p_ds2=");
			strRep = strRep.concat(selSource2);
	
			strRep = strRep.concat("&p_sdate=");
			strRep = strRep.concat(selM1StartDate);
			strRep = strRep.concat("&p_edate=");
			strRep = strRep.concat(selM1EndDate);
			strRep = strRep.concat("&p_inv=");
			strRep = strRep.concat(selInterval);
			strRep = strRep.concat("&p_stime1=");
			strRep = strRep.concat(selCBDStartHr);
			strRep = strRep.concat(":");
			strRep = strRep.concat(selCBDStartMi);
			strRep = strRep.concat("&p_etime1=");
			strRep = strRep.concat(selCBDEndHr);
			strRep = strRep.concat(":");
			strRep = strRep.concat(selCBDEndMi);
			strRep = strRep.concat("&p_stime2=");
			strRep = strRep.concat(selOTHStartHr);
			strRep = strRep.concat(":");
			strRep = strRep.concat(selOTHStartMi);
			strRep = strRep.concat("&p_etime2=");
			strRep = strRep.concat(selOTHEndHr);
			strRep = strRep.concat(":");
			strRep = strRep.concat(selOTHEndMi);	
			strRep = strRep.concat("&p_configdate=");
			strRep = strRep.concat(selCfgFile);
			strRep = strRep.concat("&destype=cache");

	//out.println(strRep);
			response.sendRedirect(strRep);
		}
	}// if(dataErr == 0){
	/*	out.println("M1S1: " + selM1StartDate + "   M1E1: " + selM1EndDate + "<br>");
		out.println("M2S1: " + selM2StartDate + "   M2E1: " + selM2EndDate + "<br>");
		out.println("Interval: " + selInterval + "   selSource1: " + selSource1 + "<br>");
		out.println("selSource2: " + selSource2 + "<br>");
		out.println("selCfgFile: " + selCfgFile + "   selweekday: " + selweekday + "<br>");
		out.println("selsatday: " + selsatday + "   selsunday: " + selsunday + "<br>");
		out.println("selallday: " + selallday + "<br>");
	*/
	//response.sendRedirect("http://10.66.8.168:8888/reports/rwservlet?report=emas21_zcha.rdf&userid=SCOTT/tiger@tt0103&desformat=PDF&P_selectedyear="+ selYear + "&destype=cache");
%>


</BODY>
</HTML>




