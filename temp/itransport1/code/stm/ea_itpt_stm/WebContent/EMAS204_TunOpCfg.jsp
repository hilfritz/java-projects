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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-004", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Tunnel Operations Report</title>
<%@ include file="webaddress.jsp"%>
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

<p><b><font color="#000000" size="3" face="Arial">EXPRESSWAY -
Tunnel Operations Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select one
    Tunnel.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the month
    of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Set the threshold 
  values for response and clearance.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="TunOpRepCfgFrm" method="POST" action="<%=STATweb%>DispatchEML2.jsp?Sel=4" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td height="20" align="center" bgcolor="#527acc" width="50%"><b>
      <font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Tunnel</font></b></td>
      
      <td height="20" align="center" bgcolor="#527acc" width="50%"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Report
        Month</font></b></td>
    </tr>
	-->
    <tr>
     <td height="30" align="center" bgcolor="#F2F2F2" width="50%">
	 <font face="Bookman Old Style" size="2" color="#6600CC"><b>Tunnel</b></font>&nbsp;
        <select size="1" name="SelExpWay">
        
          <%	
			String vcode = "";
			String sql = "SELECT DISTINCT EWAY_LAB, DECODE(EWAY_LAB,'TUN','CTE TUNNEL',EWAY_LAB) EWAY_DESC FROM EWAY_CONFIG where EWAY_LAB IN ('TUN','FCT','WVT','KPE','MCE') order by 2";
			MYdboBean.setSQLQuery(sql);	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EWAY_LAB"); 
						%>
							<option value="<%=vcode%>"><%=MYdboBean.getStrColumn("EWAY_DESC")%></option>  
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

        </select></td>
	  
      <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Report month</b>&nbsp;
	  <select size="1" name="SelYear">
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
        </select>&nbsp;year&nbsp;<select size="1" name="SelMonth">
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
         </select>&nbsp;month&nbsp;</font></td>
      
  
    </tr>
	
	<tr>
    	<td width="100%" colspan="2" height="30" align="center" bgcolor="#F2F2F2">
    		<table border=0 width="90%">
    			<tr>
				   	<td width="50%" height="30" align="center" bgcolor="#F2F2F2">
    					<p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Response threshold:&nbsp; &nbsp; </b>
    					<input type="text" name="res1" id="res1" size="3" value=""/>&nbsp; 
    					mins</font></p>
    				</td>
    				<td width="50%" height="30" align="center" bgcolor="#F2F2F2">
    					<p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Clearance threshold:&nbsp; &nbsp; </b> 	
    					<input type="text" name="clr1" id="clr1" size="3" value=""/>&nbsp;    		
    					mins</font></p>
    				</td>
				</tr>
			</table>
		</td>
	</tr>	
	
    <tr>
      <td width="100%" colspan="2" height="30" bgcolor="#F2F2F2">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC">&nbsp;<b>Report
        Display Format:&nbsp;</b>
		&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
		<input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
		<input type="radio" value="CSV" name="DisplayType">CSV</font>
		</p>
        </td>
    </tr>
    <tr>
      <td width="100%" colspan="2" height="30" bgcolor="#e8e8e8">
        <p align="center">
		<input type="button" value="Submit" tabindex="3" style="font-family: Arial" onClick="return validateForm(document.TunOpRepCfgFrm);">
		</p></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#800080"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to EMAS Report List</a></font></u></b></p>

</body>
</html>
