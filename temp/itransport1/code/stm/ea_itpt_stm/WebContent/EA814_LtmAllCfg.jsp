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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EA-014", rptType, true))
      return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - EMAS Arterial LTM Response Performance</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file="webaddress.jsp"%> 
<script language="javascript">
function validateDate(input){
	var validformat=/^\d{2}\/\d{2}\/\d{4}$/ 
	var returnval=false;
	var dateval = input;

	if (!validformat.test(dateval))
	   returnval = false;
	else
	{ 
	  //Detailed check for valid date ranges
	  var dayfield=dateval.split("/")[0];
	  var monthfield=dateval.split("/")[1];
	  var yearfield=dateval.split("/")[2];
	  var dayobj = new Date(yearfield, monthfield-1, dayfield)
	  if ((dayobj.getMonth()+1!=monthfield)||(dayobj.getDate()!=dayfield)||(dayobj.getFullYear()!=yearfield))
	     returnval=false;
	   else
	   returnval=true;
	}

	return returnval;
}

function validateForm(form)
{
	if (!validateDate(form.datebox1.value))
	{
		alert("Start date error: Please select a date in dd/mm/yyyy format");
		form.datebox1.focus();
		return false;
	}

	if (!validateDate(form.datebox2.value))
	{
		alert("End date error: Please select a date in dd/mm/yyyy format");
		form.datebox2.focus();
		return false;
	}

	form.submit();

	return true;	
}

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%
	int	i=0;	

%>

<p><b><font color="#000000" size="3" face="Arial">EMAS Arterial Overall LTM Performance Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select an EMAS Arterial.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Start Date and End Date (Max 2 months).</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit button to confirm.</font> </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="EaLtmResFrm" method="POST" action="<%=STATweb%>DispatchEAL2.jsp?Sel=14" target="main">  <!--  target="_blank" -->
    <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">   
      <tr>       
        <td width="45%" height="30" valign="middle" bgcolor="#F2F2F2" align="center"> 
			<b><font face="Bookman Old Style" size="2" color="#6600CC">EMAS Arterial</font></b>		
        	<select size="1" width="40%" name="SelRoad">  
        		<option value="ALL"> &nbsp; All</option>      
         <%	
			String vcode="";
			String vname="";
			MYdboBean.setSQLQuery("SELECT distinct EAC_ID,EAC_DESC FROM EAC_CONFIG order by EAC_DESC");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EAC_ID");							
							vname = MYdboBean.getStrColumn("EAC_DESC");
							%>
							 	<option value="<%=vname%>"> &nbsp; <%=vname%></option>
							<% 	
							}
						}					
					}				
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!'+e.getMessage())</script>
				<%
			}
			MYdboBean.takeDown();					
		%>            
      </select> 
      </td>    
      <td width="60%" height="30" align="center" bgcolor="#F2F2F2" >
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">Start Date</font> &nbsp;</b>
        <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('EaLtmResFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="images/show-calendar.gif" width="24" height="22" border="0"></a> 
		 &nbsp;&nbsp;&nbsp;
        <b> <font face="Bookman Old Style" size="2" color="#6600CC">End Date </font> &nbsp;</b>
        <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''">
        <a href="javascript:show_calendar('EaLtmResFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="images/show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
    </tr>                  
    <tr>
    	<td width="100%" colspan="4" height="30" align="center" bgcolor="#F2F2F2">
    		<font face="Bookman Old Style" size="2" color="#6600CC"><b>Report Display Format:&nbsp;&nbsp;&nbsp;</b>
    		<input type="radio" name="format" id="format" value="PDF" checked />PDF&nbsp;&nbsp;&nbsp;
    		<input type="radio" name="format" id="format" value="HTML" />HTML&nbsp;&nbsp;&nbsp;
    		<input type="radio" name="format" id="format" value="EXC" />EXCEL&nbsp;&nbsp;&nbsp;</font>
    	</td>
    </tr>
    <tr>
      <td width="100%" height="30" align="center" colspan="4" bgcolor="#e8e8e8">
      <input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="javascript: return validateForm(EaLtmResFrm);">
      </td>
    </tr>
    </table>    
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000">
<a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back to EMAS Arterial Report List</a></font></u></b></p>

<script>assignValue()</script>

</body>

</html>
