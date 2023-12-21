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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-008", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Overall Performance Of Recovery Crew For Expressway</title>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

// check is number
function checkNumber(fData)
{
    var reg = new RegExp("^[-]?[0-9]+[\.]?[0-9]*$");
    return reg.test(fData)
}

function validateForm(form)
{
   var response= '';
   var clearance = '';
   var result = true;
   var msg1 = '';
	  
	  response = eval('form.res1.value');
	  if (!checkNumber(response) || response.length>2)
	  {
	     //alert("Please entered the number on response"+i+".");
		 msg1 = msg1+'Please enter Response in number (2 digits)\n';
		 result = false;
	  }
	  
	  clearance = eval('form.clr1.value');
	  if (!checkNumber(clearance) || clearance.length>2)
	  {
	     //alert("Please entered the number on clearance"+i+".");
		  msg1 = msg1+'Please enter Clearance in number (2 digits)\n';
		 result = false;
	  }

   if (result)
   { 
	  form.submit();
   }
   else 
   {
	  alert(msg1);
   }
   return result;
}
</script>
</head>


<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY -
Overall Performance Of Recovery Crew For Expressway</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Set the threshold 
  values for response and clearance.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select report display format.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="EwyCrewRepCfgFrm" method="POST" action="<%=STATweb%>DispatchEML2.jsp?Sel=10" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td width="100%" height="20" bgcolor="#527acc">
        <p align="center"><b><font color="#FFFFFF" face="Bookman Old Style" size="2">Report
        Year & Month</font>
        &nbsp;</font></b>
      </td>
    </tr>
	-->
    <tr>
      <td width="100%" height="30" bgcolor="#F2F2F2">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;<select size="1" name="SelYear">
<%
	Calendar cal = Calendar.getInstance();
	int currYear = cal.get(Calendar.YEAR); 
	int currMon = cal.get(Calendar.MONTH)+1;
	int year =0; 
	String mon = null;  
	for (int i=4;i>=0;i--)
	{
		year = currYear - i;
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
	</select>&nbsp;year&nbsp;<select size="1" name="SelMonth">
<%	
	for (int i=1;i<=12;i++)
	{
		if (i>=10)
			mon = ""+i;
		else
			mon = "0"+i;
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
         </select>&nbsp;month</font>
 </b>
        </p>
      </td>
    </tr>
	
	<tr>
    	<td width="100%"  height="30" align="center" bgcolor="#F2F2F2">
			<font face="Bookman Old Style" size="2" color="#6600CC"><b>Response threshold:</b>&nbsp;&nbsp;&nbsp;
			<input type="text" name="res1" id="res1" size="3" value=""/>
			&nbsp;mins</font>
			&nbsp;&nbsp;&nbsp;
			<font face="Bookman Old Style" size="2" color="#6600CC"><b>Clearance threshold:</b>&nbsp;&nbsp;&nbsp;
			<input type="text" name="clr1" id="clr1" size="3" value=""/>    		
			&nbsp;mins</font>
		</td>
	</tr>	
	
    <tr>
      <td width="100%" height="30" bgcolor="#F2F2F2">
        <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2"><b>&nbsp;Report
        Display Format:&nbsp;</b>&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</font>
        </td>
    </tr>
    <tr>
      <td width="100%" height="30" bgcolor="#e8e8e8" align="center">
        <p align="center"><font face="Arial Black"><input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="return validateForm(document.EwyCrewRepCfgFrm);"></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>

</html>
