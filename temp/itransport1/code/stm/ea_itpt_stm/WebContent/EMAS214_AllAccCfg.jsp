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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-011", rptType, true))
     return;
%>
<%
	String p_selroad="";
	String p_datebox1="";	
	String p_datebox2="";
		
	p_selroad=request.getParameter("SelExpWay");
	p_datebox1=request.getParameter("datebox1");
	p_datebox2=request.getParameter("datebox2");

	if (p_selroad==null)
		p_selroad="";	
	if (p_datebox1==null)
		p_datebox1="dd/mm/yyyy";
	if (p_datebox2==null)
		p_datebox2="dd/mm/yyyy";

%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - All Accident and Breakdown Details</title>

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

function popDisable(SelExpWay,datebox1,datebox2)
{
	alert('Please use the date icon to select a date');
	//document.location = "<%=STATweb%>EMAS214_AllAccCfg.jsp?SelExpWay="+SelRoad+"&datebox1="+datebox1+"&datebox2="+datebox2;
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY - All
Accident and Breakdown Details</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select one
    expressway name.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the start & end date
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="AllAccRepCfgFrm" method="POST" action="<%=STATweb%>DispatchEML2.jsp?Sel=14" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td width="30%" height="20" bgcolor="#527acc" align="center">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Expressway</font></b></p></td>
      <td width="35%" height="20" bgcolor="#527acc" align="center">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Report
        Start Date</font></b></p>
      </td>
        <td width="35%" height="20" bgcolor="#527acc" align="center">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Report
        End Date</font></b></p>
      </td>
    </tr>
	-->
    <tr>
      <td width="30%" height="30" bgcolor="#F2F2F2" align="center">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#6600CC">Expressway</font></b>&nbsp;
		<select size="1" name="SelExpWay">
       
          <%
			String vcode="";
			String vname="";		  
			MYdboBean.setSQLQuery("SELECT DISTINCT EWAY_LAB, decode(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAYNAME FROM EWAY_CONFIG order by 2");
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vname = MYdboBean.getStrColumn("EWAYNAME");
							vcode = MYdboBean.getStrColumn("EWAY_LAB");
						%>									
							<option value="<%=vcode%>"> &nbsp <%=vname%></option>
						<%
						}
					}
				}
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!')</script>
				<%
			}
			MYdboBean.takeDown();			
		%>
        </select></p></td>

      <td width="70%" height="30" align="center" bgcolor="#F2F2F2">
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">Start Date</font></b>&nbsp;
      <input type="text" name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><a href="javascript:show_calendar('AllAccRepCfgFrm.datebox1');" onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
      <img src="images/show-calendar.gif" width="24" height="22" border="0"></a>
	  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">End Date</font></b>&nbsp;
      <input type="text" name="datebox2" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><a href="javascript:show_calendar ('AllAccRepCfgFrm.datebox2');" onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
     <img src="images/show-calendar.gif" width="24" height="22" border="0"></a></td>

    </tr>
    
    <tr>
      <td width="100%" colspan="3" height="30" bgcolor="#e8e8e8">
        <p align="center"><font face="Arial Black"><input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="javascript: return validateForm(AllAccRepCfgFrm);"></font></p></td>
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
