<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - ERP Trigger Average Speed Report </title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>TM5_1_1RepList.jsp";
}

</script>

</head>


<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
<%	
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){
%>
<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC MANAGEMENT - ERP Trigger</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select configuration file, data source 1, and data source 2</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the start and end date of the report to be generated.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select Start and
    End Time for CBD/Nicoll Highway, and Other Roads</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the time interval</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
 <form name="AveSpdRepCfgFrm" method="POST" action="<%=STATweb%>AveSpdRep.jsp" target="_blank">
  <table border="1" width="100%" bordercolor="#990000" cellspacing="0" cellpadding="0" height="30">
    <tr>
      <td width="100%" align="center" bgcolor="#FFCCFF" height="20"><b><font color="#6600CC"><font size="2">Configure File
        </font><select size="1" name="SelConfigFile">
        
		<%	
			MYdboBean.setSQLQuery("SELECT REPORTNAME, VERSION, to_char(UPDATE_DATE, 'DD/MM/YYYY HH24:MI:SS') UPDATE_DATE1 FROM dbo.TM_CONFIG_DATA order by VERSION");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							if (MYdboBean.getStrColumn("REPORTNAME").equals("ERP TRIGGER"))%>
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
        </select> <font size="2">Data Source 1 (Expressway)</font><select size="1" name="SelDataSource1">
        <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
		<option value="TS">Traffic Scan</option>
		 </select>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp; <font size="2">Data Source 2
        (Major Road)</font><select size="1" name="SelDataSource2">
        <option value="ERP">ERP</option>
        <option value="IT">i-transport</option>
		<option value="TS">Traffic Scan</option>
		 </select></font></b></td>
    </tr>
    <tr>
      <td width="100%" bgcolor="#FFCCCC" height="30">
        <p align="center"><b><font color="#6600CC"><font size="2">Start Date: </font><input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('AveSpdRepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <font color="#6600CC" size="2">End Date: </font><input type="text"
      name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('AveSpdRepCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a></font></b></td>
    </tr>
    <tr>
      <td width="100%" bgcolor="#FFCC99" height="30">
        <p align="center"><b><font color="#6600CC"><font size="2">--- CBD / Nicoll Highway ---&nbsp;</font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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
      </select> Minute</font>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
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
      </select> Minute&nbsp;&nbsp;&nbsp;
      End <select size="1" name="OTHEndHr">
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
        <option value="00">00</option>
        <option value="15">15</option>
        <option value="30">30</option>
        <option value="45">45</option>
      </select> Minute</font></font></b>

      </td>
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
<div align="center">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>TM501_ERPTriggerCfg.jsp">Back
to Traffic Management Report List - ERP Trigger</a></font></u></b></p>

</form>
<%
	}

	else{
%>
	<script>popMsg('Request denied!!')</script>
<%
	}
%>
</body>

</html>


