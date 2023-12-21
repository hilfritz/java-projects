<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), null, rptType, true))
     return;
%>
<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<%@ page language="java" import="java.util.Calendar" %>
<title>EXPRESSWAY - Tunnel Operations Report</title>
<%@ include file="../webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=EMASReport%>Template.jsp";
}
</script>
</head>

<script language="javascript">

/*
Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
Permission granted to Dynamic Drive to feature script in archive
For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
*/

var win = null;
function NewWindow(mypage,myname,w,h,scroll){
LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
settings =
'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
win = window.open(mypage,myname,settings)
}
</script>



<body background="images/back.jpg" link="#800080" alink="#800080" vlink="#800080">

<%
	/*String accLevel = (String) session.getAttribute("accLevel"); 
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>

<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY - FCT Operations Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="FCTOpRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=25" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="400" bordercolor="#800000">
    <tr>
      
      <td width="400" height="20" align="center" bgcolor="#000000"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report
        Month</font></b></td>
    </tr>
    <tr>
      
      <td width="400" height="30" align="center" bgcolor="#FFFF00"><font color="#6600CC"><b><select size="1" name="SelYear">
<%
	Calendar cal = Calendar.getInstance();
	int currYear = cal.get(Calendar.YEAR);
	int currMon = cal.get(Calendar.MONTH)+1;
	int year = 0;
	String mon = null;
	for (int i=4;i>=0;i--)
	{
		year = currYear -i;
		if (year==currYear)
		{
%>        
        <option selected><%=year%></option>
<%
		}
		else
		{
%>     
        <option><%=year%></option>
<%
		}
	}
%>     
        </select>year<select size="1" name="SelMonth">
<%
	for (int i=1;i<=12;i++)
	{
		if (i>=10)
			mon=""+i;
		else
			mon="0"+i;
		if (i==currMon)
		{
%>
        <option selected><%=mon%></option>
<%
		}
		else
		{
%>
        <option><%=mon%></option>
<%
		}
	}
%>
         </select>month</b></font></td>
      
  
    </tr>

    <tr>
      <td width="400" height="30" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>

&nbsp;
<p>
<p><b><u><font face="Bookman Old Style" size="3" color="#800080"><a href="<%=EMASReport%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
