<html>

<head>
<title></title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

</head>

<%@ include file="webspecifics.jsp"%>

<%
	String DataFile="";
	String RouteFile="";
%>


<script language="javascript">
function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>SetSurveyDate.jsp?DataFile=<%=DataFile%>&RouteFile=<%=RouteFile%>";
}
</script>

<body BGCOLOR="#CCCCFF">

<%
	DataFile=request.getParameter("DataFile");
	RouteFile=request.getParameter("RouteFile");
%>

<H1>Travel Time Data File Uploading : </H1>
<HR>


<form METHOD="POST" ACTION="<%=STATweb%>CheckTravelDate.jsp" NAME="PW"><b>
  
  <%
  	if(DataFile.length() > 3){
		out.println("Selected filename : " + DataFile);
	}
	
	out.println("<br>");
	
	if(RouteFile.length() > 3){
		out.println("Selected filename : " + RouteFile);
	}
  
  
  %>
  </b></font>
  <p><font color="#9900CC" face="Bookman Old Style"><b>Specify
  survey date : </b></font><input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('PW.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
  </p>
  <p><small><font face="Verdana">
  <input TYPE="hidden" name="DataFile" value="<%=DataFile%>">
  <input TYPE="hidden" name="RouteFile" value="<%=RouteFile%>">
  <inputTYPE="Submit" VALUE="Upload"> </font></small><br>

  </p>

</form>
</body>
</html>