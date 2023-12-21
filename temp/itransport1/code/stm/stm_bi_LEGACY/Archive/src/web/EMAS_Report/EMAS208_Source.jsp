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
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>EXPRESSWAY - Towing</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>

<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=EMASReport%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=EMASReport%>EMAS208_Source.jsp";
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="images/back.jpg" link="#800080" alink="#800080">
<%
	Str/*ing deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(EMASReport + "CheckNull.jsp");
	}
	else if(deptId.equals("EMAS")||deptId.equals("ITSC")||deptId.equals("STAT")){*/
%>
<p><b><font color="#6600CC" size="3" face="Arial">EXPRESSWAY -
Statistical Calculation</font></b><br>
</font><font SIZE="1" color="#9900FF" face="Arial">Event Statistic according to
event source</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select one
    expressway name.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select a incident
    type.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select date, and
    time for the starting and ending of the calculation.</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font>
   &nbsp;</li>
</ul>
<p>&nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;
<font face="Bookman Old Style" size="2" color="#000000"> </font></p>
<div align="center">
  <center>
  <form name="SttCalRepCfgFrm" method="POST" action="<%=EMASReport%>DispatchEML2.jsp?Sel=8" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#990000">
    <tr>
      <td width="15%" height="20" align="center" bgcolor="#000000">
        <b>
        <font face="Bookman Old Style" size="2" color="#FFFFFF">Expressway</font></b>
      </td>      
      <td width="25%" height="20" align="center" bgcolor="#000000">
        <b><font face="Bookman Old Style" size="2" color="#FFFFFF">Incident Type</font>
        </b>
      </td>      
      <td width="30%" height="20" align="center" bgcolor="#000000">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;Start
        Date - Time</font> </b>
      </td>      
      <td width="30%" height="20" align="center" bgcolor="#000000">
        <p align="center"><b><font face="Bookman Old Style" size="2" color="#FFFFFF">&nbsp;End&nbsp;
        Date&nbsp;- Time</font></b>
      </td>
    </tr>
    <tr>
      <td width="15%" height="30" align="center" bgcolor="#FFFF00">
        <select size="1" name="SelExpWay">
        
		<%	
			MYdboBean.setSQLQuery("SELECT * FROM EWAY_CONFIG order by EWAY_LAB");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
						%>									
							<option><%=MYdboBean.getStrColumn("EWAY_LAB")%></option>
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
      </td>      
      <td width="25%" height="30" align="center" bgcolor="#FFFF00">
        <select size="1" name="InciType">
        
        <%	
			String desc="";
	
			MYdboBean.setSQLQuery("SELECT * FROM IR_TYPE");	// prepare sql
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
							desc = MYdboBean.getStrColumn("TYPE_DESC");
							if(desc.length() > 8){
								if(!desc.substring(0,7).equals("removed")){
								%>
									<option value="<%=MYdboBean.getStrColumn("TYPE_ID")%>"><%=MYdboBean.getStrColumn("TYPE_DESC")%></option>
								<%
								}
							}
							else{
								%>
								<option value="<%=MYdboBean.getStrColumn("TYPE_ID")%>"><%=MYdboBean.getStrColumn("TYPE_DESC")%></option>
							<%	

							}
						}// while
					}// if
				}// if
			}catch(Exception e){
				MYdboBean.takeDown();
				%>
					<script>popMsg('Access database error!!')</script>
				<%
			}
			MYdboBean.takeDown();		
		%>
        &nbsp; </select>
      </td>      
      <td width="30%" height="30" align="center" bgcolor="#FFFF00">
        <p align="center">
        <input type="text"
      name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('SttCalRepCfgFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp;Hour </b></font><select size="1" name="StartHour">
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
        &nbsp; </select>
        </p>
      </td>      
      <td width="30%" height="30" align="center" bgcolor="#FFFF00">
        <p align="center">
        <input type="text"
      name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";><a href="javascript:show_calendar('SttCalRepCfgFrm.datebox2');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="images/show-calendar.gif" width="24" height="22" border="0"></a>&nbsp;&nbsp;&nbsp;
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>Hour </b></font><select size="1" name="EndHour">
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
        &nbsp; </select>
        </p>
      </td>
    </tr>
  </center>
  <center>
  <tr>
      <td width="100%" colspan="4" height="30" bgcolor="#FFFFCC">
        <p align="center"><font color="#6600CC"><b><font face="Bookman Old Style" size="2">&nbsp;Report
        Display Format:&nbsp;</font></b><font face="Bookman Old Style" size="2"><b>&nbsp;<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; <input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; <input type="radio" value="CSV" name="DisplayType">CSV</b></font>

        </font>
        </td>
    </tr>
    <tr>
      <td width="100%" height="30" colspan="4" align="center" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black">
		<input type="hidden" value="Source" name="SelType">
		<input type="submit" value="Submit" tabindex="3" style="font-family: Arial">
        </font></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;&nbsp; </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=EMASReport%>EMAS208_SttCalCfg.jsp<%=paramStr%>">Back
to EMAS Report - Statistical Calculation</a></font></u></b></p>

</body>

</html>
