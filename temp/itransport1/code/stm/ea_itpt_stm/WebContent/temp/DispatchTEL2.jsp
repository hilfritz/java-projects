<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Dispatch TEWG 2 Page</title>
<base target="_blank">

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "Template.html";
}

function popErrMsg(msg)
{
	alert(msg);
	//document.location="TEWG601_ExpNetPACfg.jsp";
	window.close();
}
</script>

</HEAD>

<%@ page language="java" import="java.lang.*, java.util.*, java.text.*" %>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF">

<script language="JavaScript">
<!--
var queryString="";

queryString = location.search;
//document.write ("Query: " + queryString + "<br>");
-->
</script>

<script language="JavaScript">
function gowhere(url)
{
	window.open(url);
}



</script>

<% 
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(deptId.equals("TEWG")||deptId.equals("ITSC")||deptId.equals("STAT")){

	String redirectStr="";
	String selStartDate="";
	String selStartTime = "";
	String selEndDate="";
	String selEndTime = "";
	String selEwayDir = ""; 
	String selDataSource = "";
	String selStartKM = "";
	String selEndKM = "";
	String seltime1="";
	String seltime2="";
	String selCurve="";
	String selCurveVer="";
	String chkchar="";
	String temp="";
	String myLink="";
	int starti=0;
	int	dataErr=0;
	int chkvalue=0;
	int isvalue=0;
	int isLink=0;
	int errFlag=0, i;

	DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
	Date date1, date2;

	Calendar cal1 = Calendar.getInstance();
	Calendar cal2 = Calendar.getInstance();

	String sel="";
	sel = request.getParameter("Sel");

	if(sel.equals("1")){
		selStartDate = request.getParameter("datebox1");
		//selEndDate = request.getParameter("datebox2");
		selEndDate = "01/01/1970";
		selEwayDir = request.getParameter("SelExpWay");
		selDataSource = request.getParameter("SelDataSource");
		selStartTime = request.getParameter("SelStartTime");
		selEndTime = request.getParameter("SelEndTime");
		selStartKM = request.getParameter("SelStartKM");
		selEndKM = request.getParameter("SelEndKM");
		selCurveVer = request.getParameter("SelCurveVer");
		
		try {
			date1 = (Date)formatter.parse(selStartDate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date')</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(selEndDate);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date')</script>
		<%
		}

		/*if(dataErr == 0){
			cal1.set(Calendar.YEAR,Integer.parseInt(selStartDate.substring(6,10)));
			cal1.set(Calendar.MONTH,Integer.parseInt(selStartDate.substring(3,5))-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selStartDate.substring(0,2)));

			cal2.set(Calendar.YEAR,Integer.parseInt(selEndDate.substring(6,10)));
			cal2.set(Calendar.MONTH,Integer.parseInt(selEndDate.substring(3,5))-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(selEndDate.substring(0,2)));

			if(cal1.after(cal2)){
				dataErr = 1;
				
				<script>popErrMsg('Date selection error: Start Date later than End Date')</script>
				
			}
		}*/

		try {
			chkvalue = Integer.parseInt(selStartKM);
		} catch (NumberFormatException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting KM Mark error: Wrong Data Type')</script>
		<%
		}

		try {
			chkvalue = Integer.parseInt(selEndKM);
		} catch (NumberFormatException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending KM Mark error: Wrong Data Type')</script>
		<%
		}

		if(dataErr == 0){
			out.println("Date1: " + selStartDate + "<br>");		
			//out.println("Date2: " + selEndDate + "<br>");		
			out.println("selEwayDir: " + selEwayDir + "<br>");	
			out.println("selDataSource: " + selDataSource + "<br>");		
			out.println("selStartTime: " + selStartTime + "<br>");		
			out.println("selEndTime: " + selEndTime + "<br>");
			out.println("selCurveVer: " + selCurveVer + "<br>");
		
			/*seltime1 = selStartDate.concat(" ");
			seltime1 = seltime1.concat(selStartTime);
			seltime1 = seltime1.concat("00");

			seltime2 = selEndDate.concat(" ");
			seltime2 = seltime2.concat(selEndTime);
			seltime2 = seltime2.concat("00");
			*/
		
			seltime1 = selStartTime;
			seltime1 = seltime1.concat("00");

			seltime2 = selEndTime;
			seltime2 = seltime2.concat("00");

			redirectStr= "CurvePlot.jsp?Date=" + selStartDate + "&time1=" + seltime1 + "&time2=" + seltime2 + "&StartKM=" + selStartKM + "&EndKM=" + selEndKM;
			redirectStr = redirectStr.concat("&DSN=");
			redirectStr = redirectStr.concat(selDataSource);

			String ewaycode="";
			String ewaydir="";

			ewaycode = selEwayDir.substring(0, 1);
			ewaydir = selEwayDir.substring(1, 2);
		
			redirectStr = redirectStr.concat("&EwayCode=" + ewaycode);
			redirectStr = redirectStr.concat("&EwayDir=" + ewaydir);
			redirectStr = redirectStr.concat("&CurveVer=" + selCurveVer);

			out.println(redirectStr + "<br>");
			response.sendRedirect(redirectStr);
		}
		else{
		%>
			<script>popErrMsg('Wrong Data Type')</script>
		<%
		}
	}
	else if(sel.equals("2")){
		String startD = request.getParameter("datebox1");
		String endD = request.getParameter("datebox2");
		String selCapacity = request.getParameter("SelCapacity");
		String selInterval = request.getParameter("Interval");
		String selLink	= request.getParameter("RouteLinkID");
		
		try {
			date1 = (Date)formatter.parse(startD);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Starting Date error: Please select a date')</script>
		<%
		}

		try {
			date1 = (Date)formatter.parse(endD);
		} catch (ParseException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Ending Date error: Please select a date')</script>
		<%
		}

		if(dataErr == 0){
			cal1.set(Calendar.YEAR,Integer.parseInt(startD.substring(6,10)));
			cal1.set(Calendar.MONTH,Integer.parseInt(startD.substring(3,5))-1);
			cal1.set(Calendar.DAY_OF_MONTH,Integer.parseInt(startD.substring(0,2)));

			cal2.set(Calendar.YEAR,Integer.parseInt(endD.substring(6,10)));
			cal2.set(Calendar.MONTH,Integer.parseInt(endD.substring(3,5))-1);	
			cal2.set(Calendar.DAY_OF_MONTH,Integer.parseInt(endD.substring(0,2)));

			if(cal1.after(cal2)){
				dataErr = 1;
				%>
				<script>popErrMsg('Date selection error: Start Date later than End Date')</script>
				<%
			}
		}

		try {
			chkvalue = Integer.parseInt(selCapacity);
		} catch (NumberFormatException e) {
			dataErr = 1;
		%>
			<script>popErrMsg('Capacity value error: Must be a number')</script>
		<%
		}

		if(dataErr == 0){
			int mylength=0;
			if((selLink == null) || (selLink.length() == 0)){
				dataErr = 1;
				%>
				<script>popErrMsg('Link ID error: No link ID')</script>
				<%
			}
			else{
				starti=0;
				mylength = selLink.length();
				out.println("Link: " + selLink + " -- mylength: " + mylength  + "<br>");
				for(i=0; i<mylength; i++){
					chkchar = selLink.substring(i, i+1);
					//out.println("chk: " + chkchar + "<br>");
					if(chkchar.equals(",")){
						temp = selLink.substring(starti, i);
						out.println("temp: " + temp + "<br>");

						if(temp.length() != 9){
							dataErr = 1;
							%>
							<script>popErrMsg('Link ID error: length error')</script>
							<%
						}
						try {
							isLink = Integer.parseInt(temp);
							starti = i+1;
						} catch (NumberFormatException e) {
							dataErr = 1;
							out.println("temp: " + temp + "<br>");
							%>
							<script>popErrMsg('Link ID error: Not numbers')</script>
							<%
						}
					}
					else if(i+1 == mylength){
						temp = selLink.substring(starti, i+1);
						out.println("last temp: " + temp + "<br>");
						if(temp.length() != 9){
							dataErr = 1;
							%>
							<script>popErrMsg('Link ID error: length error')</script>
							<%
						}
						try {
							isLink = Integer.parseInt(temp);
						} catch (NumberFormatException e) {
							dataErr = 1;
							out.println("temp: " + temp + "<br>");
							%>
							<script>popErrMsg('Link ID error: Not numbers')</script>
							<%
						}
					}
				}
			}
			
		}// if(dataErr == 0){
		

		if(errFlag == 1){
		%>
			<script>popErrMsg('Link ID error: Invalid link id(s)')</script>
		<%
		}

		if((dataErr == 0)&&(errFlag == 0)){
			redirectStr = "ArtCurvePlot.jsp?StartDate=";
			redirectStr = redirectStr.concat(startD);
			redirectStr = redirectStr.concat("&EndDate=");
			redirectStr = redirectStr.concat(endD);
			redirectStr = redirectStr.concat("&Capacity=");
			redirectStr = redirectStr.concat(selCapacity);
			redirectStr = redirectStr.concat("&Interval=");
			redirectStr = redirectStr.concat(selInterval);
			redirectStr = redirectStr.concat("&RouteLinkID=");
			redirectStr = redirectStr.concat(selLink);

			response.sendRedirect(redirectStr);
		}
		else{
		%>
			<script>popErrMsg('Wrong Data Type')</script>
		<%
		}
	}// else if(sel.equals("2")){
	}
	else{
%>
		<script>popMsg('Request denied!!')</script>
<%
	}

%>


</BODY>
</HTML>




