<%@ page language="java" import="java.util.Calendar, 
                                 java.text.DateFormat,
								 java.text.SimpleDateFormat,
								 java.util.Date,
								 java.text.ParseException,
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
<meta name="GENERATOR" content="Microsoft FrontPage 5.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Road Safety Eng - Arterial Road Counting Station Report</title>
<%@ include file="../webaddress.jsp"%>
<script language="JavaScript" src="../DateSelect.js"></script>
<script language="JavaScript" src="../DateCfg.js"></script>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.html";
}

function popErrMsg(msg)
{
	alert(msg);	
	document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp<%= paramStr %>";	

}
	
function checkDateOptions()
 {
	var selRecord = document.getElementById('SelRecord');
	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp<%= paramStr %>";
	popErrMsg('Select another date, no surveys conducted on selected date');
	}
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
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String svdate="", svloc="", svSite="", siteid="";
		String upperLoc="", upperSite="", startRec="";
		String sql="", strsel="";
		String temp="";
		int dataErr = 0;
		DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
		Date date1;
		
		temp = request.getParameter("datebox1");		
		
		try {
			date1 = (Date)formatter.parse(temp );
			} catch (ParseException e) {
				dataErr = 1;
			%>
				<script>popErrMsg('Date error: Please select a date')</script>
			<%
			}
			
		svdate = temp.substring(0, 6);
		svdate = svdate.concat(temp.substring(8,10));
		strsel = "Select Start Record Time, Site_ID and Survey Location";
%>

<p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date - Time / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br><b><font size = "2" face="Arial" color="#FF0000">By
<%
	out.println("Date : " + svdate);
%>
 </font></b>
<br><br>
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_blank">
  
  <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
  
    <tr>
      <td width="100%" bgcolor="#527acc" align="center"  height="20"><b>
	  <font color="#FFFFFF" face="Bookman Old Style" size="2"><%=strsel%></font></b>&nbsp;</td>
    </tr>
    
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2"  height="30"><select size="1" name="SelRecord">
	  <%
		sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";
		sql = sql.concat("STARTREC like '%");
		sql = sql.concat(svdate);
		sql = sql.concat("%'");
		
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						startRec	= MYdboBean.getStrColumn("STARTREC");
						svloc		= MYdboBean.getStrColumn("LOCATION");
						siteid		= MYdboBean.getStrColumn("SITE_ID");
						%>
						<option value="<%=startRec%>-<%=siteid%>"><%=startRec%>&nbsp;|&nbsp;<%=siteid%>&nbsp;|&nbsp;<%=svloc%></option>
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
		<script> checkDateOptions()</script>	
        </select></td>   
    </tr>
    
    <tr>
      <td width="100%" align="center" bgcolor="#e8e8e8"  height="30" colspan="2"><input type="submit" value="Submit" name="B1" ></td>
    </tr>
  </table>
  <input type="hidden" name="SelRoadType" value="2">
  <input type="hidden" name="RSelDate" value="0">
  </form>
  </center>
</div>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp<%= paramStr %>">
Back to Arterial Road Counting Station Configuration</a></font></u></b></p>

</body>

</html>
