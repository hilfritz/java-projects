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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-008", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>TRAFFIC MANAGEMENT - Travel Time (fixed route)</title>
<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
</head>

<%@ include file="webaddress.jsp"%>

<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function popDisable(){
	alert('Please use the date icon to select a date');
	document.location = "<%=STATweb%>TM511_TravelTimeCfg.jsp";
}

</script>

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
'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars=' + scroll + ',resizable=yes';
win = window.open(mypage,myname,settings)
}
</script>
<script language="javascript">
function selVer(){
	var selver;

	selver = document.TravelTimeFrm.SelRDVersion.value;
}
</script>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TM")||deptId.equals("STAT")){*/
		String sqlquery = "SELECT SURVEY_DATE FROM TM_MANUAL_COUNT";
%>

<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC MANAGEMENT - Travel Time (fixed route)</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select type or report</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p>&nbsp;&nbsp;&nbsp; &nbsp;&nbsp; <font face="Bookman Old Style" size="2" color="#000000"> </font>&nbsp;</p>
<div align="center">
  <center>
  <form name="TravelTimeFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=11" target="_blank">
  <table border="1" width="600" bordercolor="#990000" cellspacing="0" cellpadding="0">
    <tr>
      <td height="20" bgcolor="#FFCCFF">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>&nbsp;Survey Date: </b></font>
      </td>
      <td height="20" bgcolor="#FFCCFF">
        <p align="center"><font face="Bookman Old Style" size="2" color="#6600CC"><b>Route
        Detail Version :</b></font></td>
      <td height="20" bgcolor="#FFCCFF">
        <p align="center">
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>Report
        Type:
 </b></font>
      </td>
    </tr>
    <tr>
      <td height="30" bgcolor="#FFCCCC">
	<p align="center"><input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";>
		<a href="javascript:show_calendar('TravelTimeFrm.datebox1');"
      onmouseover="window.status='Date Picker';return true;"
      onmouseout="window.status='';return true;"><img
      src="<%=IMAGEweb%>show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
      
      <td height="30" bgcolor="#FFCCCC">
        <p align="center"><select size="1" name="SelRDVersion" onchange="selVer()">
        
        <%	
			MYdboBean.setSQLQuery("SELECT DISTINCT VERSION FROM dbo.ROUTE_DETAILS");
			try{
				MYdboBean.makeConnection();												// connect
				if(MYdboBean.checkStatement()){											// create stmt
					if(MYdboBean.RunQuery()){											// exe. query, get rs
						while(MYdboBean.getNextRec()){									// while get net rec
						%>
							<option><%=MYdboBean.getStrColumn("VERSION")%></option>
				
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
        </p>
      </td>
  </center>
      <td height="30" bgcolor="#FFCCCC">
        <p align="left">
        <font face="Bookman Old Style" size="2" color="#6600CC"><b>
        <input type="radio" value="AveSpd" name="RepType" checked>Average Speeds<br>
        <input type="radio" value="MaxMin" name="RepType">Max-Min Speed<br>
        <input type="radio" value="SelRoute" name="RepType">By route category<br>
 </b></font>
        </p>
      </td>
    </tr>
  <center>
    <tr>
      <td colspan="3" height="30" bgcolor="#C0C0C0">
        <p align="center"><font face="Arial Black"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></font>
      </td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p align="left"><b><font face="Bookman Old Style" size="2" color="#990000"><a href="ViewRouteDetail.jsp" onclick="NewWindow(this.href,'name','1000','400','yes');return true">
		View Route Detail</a></font></b> </p>
<p>&nbsp;</p>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Traffic Management Report List</a></font></u></b></p>

</body>

</html>
