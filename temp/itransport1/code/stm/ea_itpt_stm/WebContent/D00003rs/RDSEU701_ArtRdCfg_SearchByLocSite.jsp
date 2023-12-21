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

function popDisable(){
        alert('Please use the date icon to select a date');
}

function popErrMsg(msg)
{
	alert(msg);	
}

function checkLocationOptions()
{
	var selRecord = document.getElementById('SelRecord');

	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp";
	popErrMsg('Select another location and date, no surveys conducted on selected location and date');
	}
}

function checkSiteOptions()
{
	var selRecord = document.getElementById('SelRecord');

	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>RDSEU701_ArtRdCfg.jsp";
	popErrMsg('Select another site and date, no surveys conducted on selected site and date');
	}
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>

<% 
SimpleDateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
Date date1=null;
Date date2=null;
%> 

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("RDSEU")||deptId.equals("STAT")){*/
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String svdate="", svdate2="", svloc="", svSite="", siteid="";
		String upperLoc="", upperSite="", startRec="";
		String sql="", strsel="";
		String temp="",temp2="";
		int dataErr = 0;
		
		if(searchby != null && searchby.equals("Loc")){
			temp = request.getParameter("datebox2");
			temp2 = request.getParameter("datebox3");
			try{
				date1 = (Date)formatter.parse(temp);
				date2 = (Date)formatter.parse(temp2);
			}
			catch(Exception e)
			{
			 out.println(e.getMessage());
			}
			
			formatter = new SimpleDateFormat("dd/mm/yyyy");
			svdate = formatter.format(date1);
			svdate2 = formatter.format(date2);
			
			svloc = request.getParameter("SelLoc");
			upperLoc = svloc.toUpperCase();
			strsel = "Select SiteID, Survey Location and Start Record Time";
			
		}

		else if(searchby != null && searchby.equals("Site")){
			temp = request.getParameter("datebox4");
			temp2 = request.getParameter("datebox5");
			try{
				date1 = (Date)formatter.parse(temp);
				date2 = (Date)formatter.parse(temp2);
			}
			catch(Exception e)
			{
			 out.println(e.getMessage());
			}
			
			formatter = new SimpleDateFormat("dd/mm/yyyy");
			svdate = formatter.format(date1);
			svdate2 = formatter.format(date2);
			
			svSite = request.getParameter("SelSite");
			upperSite = svSite.toUpperCase();
			strsel = "Select SiteID, Survey Location and Start Record Time";
			
		}

%>

<p><b><font color="#000000" size="3" face="Arial">ROAD SAFETY - Arterial Road Counting Station Report</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date - Time / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<br>
<b><font size = "2" face="Arial" color="#FF0000">By
<%
	if(searchby != null && searchby.equals("Loc"))			out.println("Location : " + svloc);
	else if(searchby != null && searchby.equals("Site"))		out.println("Site : " + svSite);
	
%>
 </font></b>
<br><br>
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>DispatchRDSEU2.jsp?Sel=1" target="_blank">
  
  <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
      <tr>
      <td width="100%" colspan="2" bgcolor="#527acc" align="center"  height="20"><b>
	  <font color="#FFFFFF" face="Bookman Old Style" size="2"><%=strsel%></font></b>&nbsp;</td>
    </tr>
    <tr>
    
      <td width="100%" bgcolor="#F2F2F2" align="center" colspan="2"  height="30">

       <select size="1" name="SelRecord">
	  <%
		sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";

		if(searchby != null && searchby.equals("Loc")){
			sql = sql.concat("to_date(STARTREC,'hh24:mi dd/mm/yy') >= to_date('");
			sql = sql.concat(svdate);	 
			sql = sql.concat("','dd/mm/yyyy') and to_date(STARTREC,'hh24:mi dd/mm/yy') < to_date('");
			sql = sql.concat(svdate2);
			sql = sql.concat("','dd/mm/yyyy') + 1 and upper(LOCATION) like '%");

			if(svloc != null)
				sql = sql.concat(upperLoc);
			sql = sql.concat("%'");
		}
		else if(searchby != null && searchby.equals("Site")){
			sql = sql.concat("to_date(STARTREC,'hh24:mi dd/mm/yy') >= to_date('");
			sql = sql.concat(svdate);	 
			sql = sql.concat("','dd/mm/yyyy') and to_date(STARTREC,'hh24:mi dd/mm/yy') < to_date('");
			sql = sql.concat(svdate2);
			sql = sql.concat("','dd/mm/yyyy') + 1 and upper(Site_id) like '%");
		
			if(svSite != null)
				sql = sql.concat(upperSite);
			sql = sql.concat("%'");
		}
		
	    sql=sql.concat(" order by site_id,to_date(startrec,'hh24:mi dd/mm/yy'),location ");

		
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						startRec	= MYdboBean.getStrColumn("STARTREC");
						svloc		= MYdboBean.getStrColumn("LOCATION");
						siteid		= MYdboBean.getStrColumn("SITE_ID");
						if(searchby != null && searchby.equals("Loc")){
							%>
							<option value="<%=startRec%>-<%=siteid%>"><%=siteid%>&nbsp;|&nbsp;<%=svloc%>&nbsp;|&nbsp;<%=startRec%></option>
							<%
						}
						else if(searchby != null && searchby.equals("Site")){
							%>
							<option value="<%=startRec%>-<%=siteid%>"><%=siteid%>&nbsp;|&nbsp;<%=svloc%>&nbsp;|&nbsp;<%=startRec%></option>
							<%
						}											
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
					
		if(searchby != null && searchby.equals("Loc")){ %>
<script> checkLocationOptions()</script>
<%} else if(searchby != null && searchby.equals("Site")){ %>
<script> checkSiteOptions()</script>
<%}%>	
        </select></td>
        
    </tr>
  
    <tr>
      <td width="30%" align="center"  height="30" bgcolor="#F2F2F2"><font face="Bookman Old Style" size="2" color="#6600CC"><b>
      <input type="radio" value="0" checked name="RSelDate">Single Date Selection</b></font> </td>
   
      <td width="70%"  height="30" align="center" bgcolor="#F2F2F2" colspan=5>
      <b><font face="Bookman Old Style" size="2" color="#6600CC">
      <input width="10" type="radio" value="1" name="RSelDate"></font> &nbsp;&nbsp;&nbsp; </b>       
      <b> <font face="Bookman Old Style" size="2" color="#6600CC">From </font> &nbsp;</b>
        <input type="text" name="datebox1" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()";>
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox1');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="../images/show-calendar.gif" width="24" height="22" border="0"></a>
                
      <b> <font face="Bookman Old Style" size="2" color="#6600CC"> &nbsp;&nbsp;To </font>&nbsp;</b>
        <input type="text" name="datebox2" size="10" value="dd/mm/yyyy" onFocus="javascript:popDisable()" ;>
        <a href="javascript:show_calendar('CtStnCfgFrm.datebox2');" 
         onmouseover="window.status='Date Picker';return true;" onmouseout="window.status='';return true;">
         <img src="../images/show-calendar.gif" width="24" height="22" border="0"></a>
      </td>
  
    </tr>
    
    <tr>
      <td width="100%" align="center" bgcolor="#e8e8e8"  height="30" colspan="2"><input type="submit" value="Submit" name="B1" ></td>
    </tr>
  </table>
  <input type="hidden" name="SelRoadType" value="2">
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
