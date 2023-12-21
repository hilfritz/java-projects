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
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - ERP Report </title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>TM502_ERPCfg.jsp";
}
</script>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="images/back.jpg">
<%	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/

		try{
			MYdboBean.makeConnection();	
%>

<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC MANAGEMENT - ERP
Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select configuration file, ERP effective date, data source 1, and data source 2</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select start and end date
    for the month 1 and 2 of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Start and
    End Time for CBD/Nicoll Highway, and Other Roads</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Specify unwanted dates</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select to include
    Weekday, Saturday, or Sunday</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the time interval</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>

<div align="center">
  <center>
   <form name="ERPRepCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=2" target="_blank">
  <table border="1" width="100%" bordercolor="#990000" cellspacing="0" cellpadding="0" height="30">
    <tr>
      <td width="100%" align="center" bgcolor="#FFCCFF" height="20"><b><font color="#6600CC"><font size="2">Configure File
        </font><select size="1" name="SelConfigFile">
        
		<%	

			MYdboBean.setSQLQuery("SELECT REPORTNAME, VERSION, to_char(UPDATE_DATE, 'DD/MM/YYYY HH24:MI:SS') UPDATE_DATE1 FROM TM_CONFIG_DATA order by VERSION");			
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
					if (MYdboBean.getStrColumn("REPORTNAME").equals("ERP REPORT"))%>
						<option value="<%=MYdboBean.getStrColumn("UPDATE_DATE1")%>">Ver <%=MYdboBean.getStrColumn("VERSION")%> - <%=MYdboBean.getStrColumn("UPDATE_DATE1")%></option>
					<%		
					}
				}
			}	
		%>
        </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        &nbsp;&nbsp; <font size="2">Effective Date </font><select size="1" name="SelEffDate">
       
		<%	
			MYdboBean.setSQLQuery("SELECT DISTINCT to_char(EFF_START_DATE, 'DD/MM/YYYY') EFF_START_DATE1 FROM ERP_RATE");			
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
					%>
						<option><%=MYdboBean.getStrColumn("EFF_START_DATE1")%></option>
					<%		
					}
				}
			}	

			MYdboBean.setSQLQuery("SELECT DISTINCT to_char(EFF_START_DATE, 'DD/MM/YYYY') EFF_START_DATE2 FROM OLD_ERP_RATE order by EFF_START_DATE2");
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
					%>
						<option><%=MYdboBean.getStrColumn("EFF_START_DATE2")%></option>
					<%		
					}
				}
			}				
		%>
        </select></font></b></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#FFCCFF" height="20"><b><font color="#6600CC"><font size="2">Data Source 1 (Expressway)</font><select size="1" name="SelDataSource1">
      
        <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
        <option value="TS">TrafficScan</option>
		 </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        &nbsp; <font size="2">Data Source 2
        (Major Road)</font><select size="1" name="SelDataSource2">       
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
	<option value="TS">TrafficScan</option>	
		 </select>&nbsp;&nbsp;&nbsp;</font></b></td>
    </tr>
    <tr>
      <td width="100%" bgcolor="#FFCCCC" height="30">
        <p align="center"><font color="#6600CC"><font size="2"><b>--- Month 1 ---&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        --- Month 2 ---</b><br>
        </font><b><font size="2">Start Date: </font><input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ERPRepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;
        <font color="#6600CC" size="2">End Date: </font><input type="text"
      name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ERPRepCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a></b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <b><font size="2">Start Date:</font>  <input type="text"
      name="datebox3" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ERPRepCfgFrm.datebox3');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a></b>
        <b><font size="2">End Date:</font>  <input type="text"
      name="datebox4" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ERPRepCfgFrm.datebox4');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a></b></font></td>
    </tr>
    <tr>
      <td width="100%" bgcolor="#FFCC99" height="30">
        <p align="center"><b><font color="#6600CC"><font size="2">--- CBD / Nicoll Highway ---&nbsp;</font>
        
        <font size="2">--- Other Roads ---<br>
        Start <select size="1" name="CBDStartHr">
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
      </select> Minute&nbsp;&nbsp; End <select size="1" name="CBDEndHr">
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
      </select> Minute</font>
      &nbsp;&nbsp;&nbsp;&nbsp;
        <font size="2">Start <select size="1" name="OTHStartHr">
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
        </select>Hr<select size="1" name="OTHStartMi">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute&nbsp;&nbsp;&nbsp;End <select size="1" name="OTHEndHr">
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
        </select>Hr<select size="1" name="OTHEndMi">
        <option value="00"> 00</option>
        <option value="15"> 15</option>
        <option value="30"> 30</option>
        <option value="45"> 45</option>
      </select> Minute</font></font></b>

      </td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#FFCC66" height="30"><b><font color="#6600CC">Unwanted date (dd/mm/yyyy),
      separated by comma<br>
 <font size="1">
<textarea rows="2" name="SelUnwantedDate" cols="60"></textarea></font>

        </font>

        </b></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#FFCC00" height="30"><b><font color="#6600CC">Select&nbsp;&nbsp;&nbsp;
        <input type="checkbox" name="SelWeekDay" value="1" checked>Weekday
      <input type="checkbox" name="SelSatDay" value="1">Saturday&nbsp; <input type="checkbox" name="SelSunDay" value="1">Sunday
      </font></b></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#FF9900" height="30"><b><font color="#6600CC">Interval
	  <input type="radio" value="15" name="SelInterval" checked>15mins
      <input type="radio" value="30" name="SelInterval">30mins&nbsp;</font></b></td>
    </tr>
    <tr>
      <td width="100%" align="center" height="30" bgcolor="#C0C0C0"><input type="submit" value="Submit" name="B1"></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>
<%
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

%>
</body>

</html>
