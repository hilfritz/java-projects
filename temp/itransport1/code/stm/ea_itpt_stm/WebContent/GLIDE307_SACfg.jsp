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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "GLIDE-002", rptType, true))
     return;

%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>GLIDE - SA Fault Report</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">GLIDE - SA Fault Detector Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the interval.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select option of comparison of previous day.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm and start generating the report.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="SARepCfgFrm" method="POST" action="<%=STATweb%>DispatchGLL2.jsp?Sel=7" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0"  width="900" style="border-style:1px ridge GRAY">
    <tr>
      <td width="100%" height="20" bgcolor="#527acc" colspan="2">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Select</font></b></p></td>
    </tr>
    <tr>
	<td width="50%" height="30" bgcolor="#F2F2F2" align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">
Interval:
</font></b></td>
	<td width="50%" height="30" bgcolor="#F2F2F2">&nbsp;
	
	<select size="1" name="SelInterval">
	<option>1</option>
	<option>2</option> 
	<option>3</option>
	<option>4</option>
	<option>5</option>
	<option>6</option> 
	<option>7</option>
	<option selected>8</option>
	<option>9</option>
	<option>10</option> 
	<option>11</option>
	<option>12</option>
	<option>13</option>
	<option>14</option> 
	<option>15</option>
	<option>16</option>
	<option>17</option>
	<option>18</option>
	</td>	
</tr>
<tr>
      <td width="50%" height="30" bgcolor="#F2F2F2" align="center">
<b><font face="Bookman Old Style" size="2" color="#6600CC">
	Comparison of previous day: 
</font></b>
</td>
 <td width="50%" height="30" bgcolor="#F2F2F2">&nbsp;
         <input type="radio" value="Y" checked name="R1"><font face="Bookman Old Style" size="2" color="#6600CC">Yes</font>    
           <input type="radio" value="N" name="R1"><font face="Bookman Old Style" size="2" color="#6600CC">No</font>
      </td>
    </tr>
    <tr>
      <td width="100%" height="17" bgcolor="#e8e8e8" colspan="2">
        <p align="center"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></p></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to GLIDE Report List</a></font></u></b></p>

</body>

</html>

