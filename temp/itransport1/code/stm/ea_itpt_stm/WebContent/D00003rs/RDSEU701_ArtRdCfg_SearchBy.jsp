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
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";

}

function popErrMsg(msg)
{
	alert(msg);	
	document.location="<%=D00003rs%>/RDSEU701_ArtRdCfg.jsp";	

}
	
function checkDateOptions()
 {
	var selRecord = document.getElementById('SelRecord');
	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>/RDSEU701_ArtRdCfg.jsp";
	popErrMsg('Select another date, no surveys conducted on selected date');

	}
}

function checkLocationOptions()
 {
	var selRecord = document.getElementById('SelRecord');
	if( selRecord.options[0] == null)
	{
	document.location="<%=D00003rs%>/RDSEU701_ArtRdCfg.jsp";
	popErrMsg('Road Not found, enter another road name');

	}
}

</script>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean">
</jsp:useBean>



<body background="../images/back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("RDSEU")||deptId.equals("STAT")){*/
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String svdate="", svloc="", siteid="";;
		String upperLoc="", startRec="";
		String sql="", strsel="";
		String temp="";
		int dataErr = 0;
		DateFormat formatter = new SimpleDateFormat("dd/mm/yyyy");
		Date date1;
		
		if(searchby.equals("Date")){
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
			
		}
		else if(searchby.equals("Loc")){
			svloc = request.getParameter("SelLoc");
			upperLoc = svloc.toUpperCase();
			strsel = "Select SiteID, Survey Location and Start Record Time";
			
		}
%>

<p><b><font color="#6600CC" size="3" face="Arial">ROAD SAFETY ENG - Arterial Road Counting Station Report</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date - Time / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>
<p><b><font size = "2" face="Arial" color="#FF0000">By
<%
	if(searchby.equals("Date"))			out.println("Date : " + svdate);
	else if(searchby.equals("Loc"))		out.println("Location : " + svloc);
%>
 </font></b>
<br>
<div align="center">
  <center>
  <form name="CtStnCfgFrm" method="POST" action="<%=D00003rs%>/DispatchRDSEU2.jsp?Sel=1" target="_blank">
  
  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#800000">
  
    <tr>
      <td width="100%" bgcolor="#000000" align="center"><b><font color="#FFFFFF" face="Bookman Old Style" size="2"><%=strsel%></font></b>&nbsp;</td>
     <!-- <td width="20%" bgcolor="#000000" align="center"><b><font color="#FFFFFF" face="Bookman Old Style" size="2">Report
        Type</font></b></td> -->
    </tr>
    
    <tr>
      <td width="100%" align="center" bgcolor="#FFFF00"><select size="1" name="SelRecord">
	  <%
		sql = "SELECT Distinct STARTREC, LOCATION, SITE_ID FROM dbo.TM_SURVEY_CLASS where ";
		if(searchby.equals("Date")){
				
			//sql = sql.concat("to_char(STARTREC, 'DD/MM/YYYY') = '");
			sql = sql.concat("STARTREC like '%");
			sql = sql.concat(svdate);
			sql = sql.concat("%'");
		}
		else if(searchby.equals("Loc")){
			sql = sql.concat("upper(LOCATION) like '%");	//where SURVEY_LOC like '%Eunos%'
			if(svloc != null)
			sql = sql.concat(upperLoc);
			sql = sql.concat("%'");
		}
		
		//out.println("sql:" + sql+"<br>");
		
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						startRec	= MYdboBean.getStrColumn("STARTREC");
						svloc		= MYdboBean.getStrColumn("LOCATION");
						siteid		= MYdboBean.getStrColumn("SITE_ID");
						if(searchby.equals("Date")){
							%>
							<option value="<%=startRec%>-<%=siteid%>"><%=startRec%>&nbsp;|&nbsp;<%=siteid%>&nbsp;|&nbsp;<%=svloc%></option>
							<%
						}
						else if(searchby.equals("Loc")){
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
					
		if(searchby.equals("Date")){%>
					<script> checkDateOptions()</script>	
<% } else if(searchby.equals("Loc")){ %>
<script> checkLocationOptions()</script>
<%}

%>	
        </select></td>
        
  <!--    <td width="20%" align="center" bgcolor="#FFFF00"><input type="radio" value="Class" name="RepType" checked><b>Class</b>&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;
        <input type="radio" value="Speed" name="RepType"><b>Speed</b>
        </td> -->
        
        
    </tr>
    
    <tr>
      <td width="100%" align="center" bgcolor="#C0C0C0" colspan="2"><input type="submit" value="Submit" name="B1" ></td>
    </tr>
  </table>
  <input type="hidden" name="SelRoadType" value="2">
  </form>
  </center>
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=D00003rs%>/RDSEU701_ArtRdCfg.jsp">
Back to Arterial Road Counting Station Configuration</a></font></u></b></p>

</body>

</html>
