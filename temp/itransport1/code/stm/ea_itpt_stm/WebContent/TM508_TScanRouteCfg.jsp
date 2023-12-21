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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-005", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Traffic Scan Route Report </title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file = "webaddress.jsp" %>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>TM508_TScanRouteCfg.jsp";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="images/back.jpg">
<%	
    /*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/
%>

<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC MANAGEMENT - Traffic Scan Routes - Evening Speeds (fixed route) Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select configuration
    file and data source.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the start and end date of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select time
    interval</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Start Time
    and End Time</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>

<div align="center">
  <center>
   <form name="TSRouteFixCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=8" target="_blank">
  <table border="1" width="100%" bordercolor="#800000" cellspacing="0" cellpadding="0" height="30">
    <tr>
      <td width="100%" align="center" bgcolor="#FFCCFF" height="20"><font color="#6600CC"><b><font size="2">Configure File
        </font><select size="1" name="SelConfigFile">
        
		<%	
			MYdboBean.setSQLQuery("SELECT REPORTNAME, VERSION, to_char(UPDATE_DATE, 'DD/MM/YYYY HH24:MI:SS') UPDATE_DATE1 FROM dbo.TM_CONFIG_DATA order by VERSION");
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							if (MYdboBean.getStrColumn("REPORTNAME").equals("TRAFFIC SCAN ROUTES - EVENING SPEEDS"))%>
								<option value="<%=MYdboBean.getStrColumn("UPDATE_DATE1")%>">Ver <%=MYdboBean.getStrColumn("VERSION")%> - <%=MYdboBean.getStrColumn("UPDATE_DATE1")%></option>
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
        </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        &nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font size="2">Data Source </font><select size="1" name="SelDataSource1">
      
        <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
		<option value="TS">Traffic Scan</option>
		 </select>&nbsp;</b></font></td>
    </tr>
    <tr>
      <td width="100%" bgcolor="#FFCCCC" height="30">
        <p align="center"><font color="#6600CC"><b><font size="2">Start Date: </font><input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('TSRouteFixCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <font color="#6600CC" size="2">End Date: </font><input type="text"
      name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('TSRouteFixCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a></b></font></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#FFCC00" height="30"><b><font color="#6600CC">
        <font size="2">
        Start Time <select size="1" name="CBDStartHr">
        <option value="00">00</option>
        <option value="01">01</option>
        <option value="02">02</option>
        <option value="03">03</option>
        <option value="04">04</option>
		<option value="05">05</option>
        <option value="06">06</option>
        <option value="07">07</option>
        <option value="08">08</option>
        <option value="09">09</option>
		<option value="10">10</option>
        <option value="11">11</option>
        <option value="12">12</option>
        <option value="13">13</option>
        <option value="14">14</option>
		<option value="15">15</option>
        <option value="16">16</option>
        <option value="17">17</option>
        <option value="18">18</option>
        <option value="19">19</option>
		<option value="20">20</option>
        <option value="21">21</option>
        <option value="22">22</option>
        <option value="23">23</option>
      </select>Hr <select size="1" name="CBDStartMi">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        End Time <select size="1" name="CBDEndHr">
        <option value="00">00</option>
        <option value="01">01</option>
        <option value="02">02</option>
        <option value="03">03</option>
        <option value="04">04</option>
		<option value="05">05</option>
        <option value="06">06</option>
        <option value="07">07</option>
        <option value="08">08</option>
        <option value="09">09</option>
		<option value="10">10</option>
        <option value="11">11</option>
        <option value="12">12</option>
        <option value="13">13</option>
        <option value="14">14</option>
		<option value="15">15</option>
        <option value="16">16</option>
        <option value="17">17</option>
        <option value="18">18</option>
        <option value="19">19</option>
		<option value="20">20</option>
        <option value="21">21</option>
        <option value="22">22</option>
        <option value="23">23</option>      
        </select>Hr<select size="1" name="CBDEndMi">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute</font>&nbsp;</font></b>

      </td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#C0C0C0" height="30"><font color="#6600CC"><b><input type="submit" value="Submit" name="B1"></b></font></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>


</body>

</html>
