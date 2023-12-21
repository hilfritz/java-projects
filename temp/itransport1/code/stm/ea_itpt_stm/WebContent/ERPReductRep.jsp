<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<%@ page language="java" import="java.util.Calendar" %>
<title>Traffic Management - ERP Reduction Report </title>

</head>

<body background="../../images/back.jpg" link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC MANAGEMENT - ERP
Reduction Report</font></b></p>

<%
	String selM1StartDate="";
	String selM1EndDate="";
	String selM2StartDate="";
	String selM2EndDate="";
	String selM3StartDate="";
	String selM3EndDate="";

	String selewy;
	String selyr;
	String selmon;
	String selInterval="";
	String selSource1="";
	String selSource2="";
	String selCfgFile="";
	String selweekday="";
	String selsatday="";
	String selsunday="";
	String selallday="";
	String mysql="";
	int	sat1flag=1, sat2flag=1, sat3flag=1;
	int day1;

	selM1StartDate	= request.getParameter("date1");
	selM1EndDate	= request.getParameter("date2");
	selM2StartDate	= request.getParameter("date3");
	selM2EndDate	= request.getParameter("date4");
	selM3StartDate	= request.getParameter("date5");
	selM3EndDate	= request.getParameter("date6");
	selSource1		= request.getParameter("DS1");
	selSource2		= request.getParameter("DS2");
	selCfgFile		= request.getParameter("ConfigFile");
	selweekday		= request.getParameter("SelWeekDay");
	selsatday		= request.getParameter("SelSatDay");
	selsunday		= request.getParameter("SelSunDay");
	selallday		= request.getParameter("SelAllDay");
	selyr			= request.getParameter("SelYear");
	selmon			= request.getParameter("SelMonth");
	selInterval		= request.getParameter("SelInterval");

	out.println("M1S1: " + selM1StartDate + "   M1E1: " + selM1EndDate + "<br>");
	out.println("M2S1: " + selM2StartDate + "   M2E1: " + selM2EndDate + "<br>");
	out.println("M3S1: " + selM3StartDate + "   M3E1: " + selM3EndDate + "<br>");
	out.println("Interval: " + selInterval + "   selSource1: " + selSource1 + "<br>");
	out.println("selSource2: " + selSource2 + "<br>");
	out.println("selCfgFile: " + selCfgFile + "   selweekday: " + selweekday + "<br>");
	out.println("selsatday: " + selsatday + "   selsunday: " + selsunday + "<br>");
	out.println("selallday: " + selallday + "<br>");
	
	Calendar cal1 = Calendar.getInstance();
	cal1.set(Calendar.YEAR,Integer.parseInt(selM1StartDate.substring(6,10)));
	cal1.set(Calendar.MONTH,Integer.parseInt(selM1StartDate.substring(3,5))-1);
	cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1StartDate.substring(0,2)));
	//out.println(cal.get(Calendar.DAY_OF_WEEK));

	Calendar cal2 = Calendar.getInstance();
	cal2.set(Calendar.YEAR,Integer.parseInt(selM1EndDate.substring(6,10)));
	cal2.set(Calendar.MONTH,Integer.parseInt(selM1EndDate.substring(3,5))-1);
	cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM1EndDate.substring(0,2)));
	//out.println(cal2.get(Calendar.DAY_OF_WEEK));

	day1 = 7 - cal1.get(Calendar.DAY_OF_WEEK);
	cal1.add(Calendar.DATE, day1);
	if (cal1.after(cal2)) sat1flag=0;

	Calendar cal3 = Calendar.getInstance();
	cal3.set(Calendar.YEAR,Integer.parseInt(selM2StartDate.substring(6,10)));
	cal3.set(Calendar.MONTH,Integer.parseInt(selM2StartDate.substring(3,5))-1);
	cal3.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM2StartDate.substring(0,2)));
	//out.println(cal.get(Calendar.DAY_OF_WEEK));

	Calendar cal4 = Calendar.getInstance();
	cal4.set(Calendar.YEAR,Integer.parseInt(selM2EndDate.substring(6,10)));
	cal4.set(Calendar.MONTH,Integer.parseInt(selM2EndDate.substring(3,5))-1);
	cal4.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM2EndDate.substring(0,2)));
	//out.println(cal2.get(Calendar.DAY_OF_WEEK));

	day1 = 7 - cal3.get(Calendar.DAY_OF_WEEK);
	cal3.add(Calendar.DATE, day1);
	if (cal3.after(cal4)) sat2flag=0;

	Calendar cal5 = Calendar.getInstance();
	cal5.set(Calendar.YEAR,Integer.parseInt(selM3StartDate.substring(6,10)));
	cal5.set(Calendar.MONTH,Integer.parseInt(selM3StartDate.substring(3,5))-1);
	cal5.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM3StartDate.substring(0,2)));
	//out.println(cal.get(Calendar.DAY_OF_WEEK));

	Calendar cal6 = Calendar.getInstance();
	cal6.set(Calendar.YEAR,Integer.parseInt(selM3EndDate.substring(6,10)));
	cal6.set(Calendar.MONTH,Integer.parseInt(selM3EndDate.substring(3,5))-1);
	cal6.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selM3EndDate.substring(0,2)));
	//out.println(cal2.get(Calendar.DAY_OF_WEEK));

	day1 = 7 - cal5.get(Calendar.DAY_OF_WEEK);
	cal5.add(Calendar.DATE, day1);
	if (cal5.after(cal6)) sat3flag=0;
      
	if(sat1flag == 0)	out.println("Month 1 date setting error : no Saturday" + "<br>");
	if(sat2flag == 0)	out.println("Month 2 date setting error : no Saturday" + "<br>");
	if(sat3flag == 0)	out.println("Month 3 date setting error : no Saturday" + "<br>");

%>




<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TrfManageRepList.jsp">Back
to Traffic Management Report List</a></font></u></b></p>


</body>

</html>

