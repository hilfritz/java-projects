<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - ERP Reduction Report </title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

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


<%@ include file="webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "Template.html";
}
function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "TEWG601_ExpNetPACfg.jsp";
}

</script>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
<%	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect("CheckNull.jsp");
	}
	else if(deptId.equals("TEWG")||deptId.equals("ITSC")||deptId.equals("STAT")){
%>
<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC ENGINEERING WORK GROUP
- Expressway Network Performance Analysis</font></b></p>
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

<p>&nbsp;&nbsp;&nbsp;<font face="Bookman Old Style" size="2" color="#000000">&nbsp;</font></p>
<div align="center">
  <center>
  <form name="ExpNetPARepCfgFrm" method="POST" action="DispatchTEL2.jsp?Sel=1" target="_blank">
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
    <tr>
      <td width="50%" align="center" height="20" bgcolor="#000000"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Expressway & Direction</font></b></td>
      <td width="50%" align="center" height="20" colspan="3" bgcolor="#000000"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">Data
      Source</font></b></td>
    </tr>
    <tr>
      <td width="50%" align="center" height="30" bgcolor="#FFFF00"><font color="#6600CC" size="2" face="Bookman Old Style"><select size="1" name="SelExpWay">
        
        <%	
			String vcode="";
			MYdboBean.setSQLQuery("SELECT * FROM dbo.IR_DIR order by EWAY_NAME");	// prepare sql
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
		 </select></font></td>
      <td width="50%" align="center" height="30" colspan="3" bgcolor="#FFFF00"><font color="#6600CC" size="2" face="Bookman Old Style"><select size="1" name="SelDataSource">
       <option value="EMAS">EMAS</option>
        <option value="ERP">ERP</option>
        
		 </select></font></td>
    </tr>
    <tr>
      <td width="34%" align="center" colspan="2" height="20" bgcolor="#000000">
	  <font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Date</b></font></td>
      <td width="33%" align="center" height="20" bgcolor="#000000">
	  <font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Start Time</b></font></td>
      <td width="33%" align="center" height="20" bgcolor="#000000">
	  <font face="Bookman Old Style" size="2" color="#FFFFFF"><b>End Time</b></font></td>
    </tr>
    <tr>
      <td width="34%" align="center" colspan="2" height="20" bgcolor="#FFFF00"><font face="Bookman Old Style" size="2" color="#6600CC"><input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('ExpNetPARepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
        </font></td>
      <td width="33%" align="center" height="20" bgcolor="#FFFF00"><font face="Bookman Old Style" size="2" color="#6600CC">
        Time: <select size="1" name="SelStartTime">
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
      </select>Hour</font></td>
      <td width="33%" align="center" height="20" bgcolor="#FFFF00"><font face="Bookman Old Style" size="2" color="#6600CC">Time:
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
      </select>Hour</font></td>
    </tr>
    <tr>
      <td width="34%" align="center" colspan="2" height="20" bgcolor="#000000"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Starting
        Point</b></font></td>
      <td width="33%" align="center" height="20" bgcolor="#000000"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Ending
        Point</b></font></td>
      <td width="33%" align="center" height="20" bgcolor="#000000"><font face="Bookman Old Style" size="2" color="#FFFFFF"><b>Curve
        Version</b></font></td>
    </tr>
    <tr>
      <td width="34%" align="center" colspan="2" height="20" bgcolor="#FFFF00"><font face="Bookman Old Style" size="2" color="#6600CC"><b> KM Mark <input type="text"
      name="SelStartKM" size="10" value="1">&nbsp;</b></font></td>
      <td width="33%" align="center" height="20" bgcolor="#FFFF00"><font face="Bookman Old Style" size="2" color="#6600CC"><b> KM Mark
        <input type="text"
      name="SelEndKM" size="10" value="2"></b></font></td>
      <td width="33%" align="center" height="30" bgcolor="#FFFF00"><font color="#6600CC"><select size="1" name="SelCurveVer">
	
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
	</select>
        </font></td>
    </tr>
    <tr>
      <td width="100%" align="center" colspan="4" height="30" bgcolor="#C0C0C0"><input type="submit" value="Submit" name="B1"></td>
    </tr>
  </table>
  </form>
  </center>
</div>

 <p><font color="#6600CC"><a href="CurveVer.jsp?Type=Eway" onclick="NewWindow(this.href,'name','1000','400','auto');return false">Configure Curve Points</a></font></p>
<p>&nbsp;</p>
<div align="center">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TEWGRepList.jsp">Back
to Traffic Engineering Work Group Report List</a></font></u></b></p>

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

