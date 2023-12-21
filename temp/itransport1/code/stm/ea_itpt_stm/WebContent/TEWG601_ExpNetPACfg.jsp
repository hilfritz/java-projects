<%@ page language="java" import="java.util.Calendar, 
                                 itransport.stm.constants.basecode.FunctionTypeCode,
                                 itransport.stm.DboBean,
								 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   String rptType = (request.getParameter("rptType") != null) ? request.getParameter("rptType") : "";
   String paramStr = "?rptType="+rptType;

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "EMAS-018", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - ERP Reduction Report </title>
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

	form.submit();

	return true;	
}

function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}
function popDisable(){
	alert('Please use the date icon to select a date');
	//document.location = "TEWG601_ExpNetPACfg.jsp";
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

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%	
    String accLevel = (sessionUtil.getUser() != null && sessionUtil.getUser().getAccessLevel() != null) ? sessionUtil.getUser().getAccessLevel().toString() : "";

	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel");
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>
<p><b><font color="#000000" size="3" face="Arial">TRAFFIC ENGINEERING WORK GROUP
- Expressway Network Performance Analysis</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select an
    expressway with direction</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select data source&nbsp;</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select start
    date/time and end date/time of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Specify starting
    KM mark and ending KM mark</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<div align="center">
  <center>
  <form name="ExpNetPARepCfgFrm" method="POST" action="DispatchTEL2.jsp?Sel=1" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="75%" style="border-style:1px ridge GRAY">
  <!--
    <tr>
      <td width="70%" align="center" height="20" bgcolor="#527acc"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Expressway & Direction</font></b></td>
      <td width="30%" align="center" height="20" bgcolor="#527acc"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Data
      Source</font></b></td>
    </tr>
	-->
    <tr>
      <td width="70%" align="center" height="60" bgcolor="#F2F2F2">
		<b><font face="Bookman Old Style" size="2" color="#6600CC">Expressway & Direction</font></b><br>	  
	  <select size="1" name="SelExpWay">
        
        <%	
			String vcode="";
			MYdboBean.setSQLQuery("SELECT * FROM IR_DIR order by EWAY_NAME");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							vcode = MYdboBean.getStrColumn("EWAY_CODE");
							vcode = vcode.concat(MYdboBean.getStrColumn("DIR_ID"));%>
							<option value="<%=vcode%>"><%=MYdboBean.getStrColumn("EWAY_NAME")%> - <%=MYdboBean.getStrColumn("DIR_DESC")%></option>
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
      <td width="30%" align="center" height="60" bgcolor="#F2F2F2">
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">Data Source</font></b><br>
	  <select size="1" name="SelDataSource">
       <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        
		 </select></td>
    </tr>
    <tr>
      <td width="100%" align="center" colspan="2" height="30" bgcolor="#F2F2F2">
      <b>
	  <font face="Bookman Old Style" size="2" color="#6600CC">Date</font></b> <input type="text"
      name="datebox1" size="10" maxlength="10" value="dd/mm/yyyy" onFocus="if(this.value == this.defaultValue) this.value = ''"><a href="javascript:show_calendar('ExpNetPARepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
      <font face="Bookman Old Style" size="2" color="#6600CC"><b>Start Time&nbsp;
      </b><select size="1" name="SelStartTime">
		<option>00</option>
        <option>01</option>
        <option>02</option>
        <option>03</option>
        <option>04</option>
        <option>05</option>
        <option>06</option>
        <option>07</option>
        <option>08</option>
        <option>09</option>
        <option>10</option>
        <option>11</option>
        <option>12</option>
        <option>13</option>
        <option>14</option>
        <option>15</option>
        <option>16</option>
        <option>17</option>
        <option>18</option>
        <option>19</option>
        <option>20</option>
        <option>21</option>
        <option>22</option>
        <option>23</option>
      </select>&nbsp;Hour&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
      <b>End Time&nbsp;</b>
      <select size="1" name="SelEndTime">
		<option>00</option>
        <option>01</option>
        <option>02</option>
        <option>03</option>
        <option>04</option>
        <option>05</option>
        <option>06</option>
        <option>07</option>
        <option>08</option>
        <option>09</option>
        <option>10</option>
        <option>11</option>
        <option>12</option>
        <option>13</option>
        <option>14</option>
        <option>15</option>
        <option>16</option>
        <option>17</option>
        <option>18</option>
        <option>19</option>
        <option>20</option>
        <option>21</option>
        <option>22</option>
        <option>23</option>
      </select>&nbsp;Hour</font></td>
    </tr>
    <tr>
      <td width="100%" align="center" colspan="2" height="30" bgcolor="#F2F2F2">
	  <font face="Bookman Old Style" size="2" color="#6600CC"><b>Starting Point</b>
	  <input type="text" name="SelStartKM" size="10" value="1">&nbsp;KM Mark
	  &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <b>Ending Point</b>
        <input type="text" name="SelEndKM" size="10" value="2">&nbsp;KM Mark&nbsp;&nbsp;</font></td>
    </tr>
    <tr>
      <td width="100%" align="center" colspan="2" height="30" bgcolor="#F2F2F2">
	  <b><font face="Bookman Old Style" size="2" color="#6600CC">Curve
        Version <select size="1" name="SelCurveVer">
	
	<%
		String filever="";
		MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.TEWG_CURVE where SYSTEM='EWAY'");	
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						filever = MYdboBean.getStrColumn("VERSION");
						if(!filever.equals("0"))%>
							<option value="<%=filever%>"><%=filever%></option>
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
	</select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
	
	<%
	if((accLevel.equals(AccessLevelCode.NORMAL_USER.getKey())) || (accLevel.equals(AccessLevelCode.ADMINISTRATOR.getKey()))){
	%>
	 <a href="<%=STATweb%>CurveVer.jsp?Type=Eway" onclick="NewWindow(this.href,'name','1000','400','auto');return false">Configure Curve Points</a></font></b>
	<%
		}
	%>
	
	</td>
    </tr>
    <tr>
      <td width="100%" align="center" colspan="2" height="30" bgcolor="#e8e8e8"><input type="button" value="Submit" name="B1" onClick="javascript: return validateForm(ExpNetPARepCfgFrm);"></td>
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

