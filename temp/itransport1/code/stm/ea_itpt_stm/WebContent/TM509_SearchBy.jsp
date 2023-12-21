<%@ page language="java" import="java.util.Calendar, java.sql.*,itransport.stm.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TM-003", rptType, true))
      return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<%@ include file="webaddress.jsp"%>
<title>TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</title>
<script language="javascript">
function popMsg(Msg){
	document.location="<%=STATweb%>TM509_ManualCountCfg.jsp<%= paramStr %>";
	alert(Msg);
	//top.document.location = "Template.html";
}

function checkLocOptions()
{
	var selRecord = document.getElementById('Filename');

	if( selRecord.options[0] == null)
	{
	document.location="<%=STATweb%>TM509_ManualCountCfg.jsp<%= paramStr %>";
	alert('Select another location, no surveys conducted at selected location');
	}
}

function checkAssnoOptions()
{
	var selRecord = document.getElementById('Filename');
	if( selRecord.options[0] == null)
	{
	document.location="<%=STATweb%>TM509_ManualCountCfg.jsp<%= paramStr %>";
	alert('Select another assignment, no surveys conducted for selected assignment');
	}
}

function checkDateOptions()
{
	var selRecord = document.getElementById('Filename');

	if( selRecord.options[0] == null)
	{
	document.location="<%=STATweb%>TM509_ManualCountCfg.jsp<%= paramStr %>";
	alert('Select another date, no surveys conducted on selected date');
	}
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">
<%
		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String assNo="", svdate="", svloc="";
		String fname="";
		String upperLoc="";
		String sql="";
		String strsel="";
		Date date1=null;

		if(searchby.equals("Date")){
			svdate = request.getParameter("datebox1");
			if(svdate == null || svdate.equals("dd/mm/yyyy")){
			%>
				<script>popMsg('Date error: Please select a date')</script>
			<%		
			}
			strsel = "Select Assignment No. ** Survey Location";
		}
		else if(searchby.equals("AssNo")){
			assNo = request.getParameter("SelAssNo");
			strsel = "Select Survey Date ** Survey Location";
		}
		else if(searchby.equals("Loc")){
			svloc = request.getParameter("SelLoc");
			upperLoc = svloc.toUpperCase();
			strsel = "Select Survey Location ** Assignment No. ** Survey Date";
		}
%>

<p><b><font color="#000000" size="3" face="Arial">TRAFFIC MANAGEMENT - Adhoc Survey Manual Count</font></b></p>
<br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date / Assignment Number / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>

<br>
<p><b><font size="2" face="Arial" color="#FF0000">By
<%
	if(searchby.equals("Date"))			out.println("Date : " + svdate);
	else if(searchby.equals("AssNo"))	out.println("Assign. No. : " + assNo);
	else if(searchby.equals("Loc"))		out.println("Location : " + svloc);
%>
 </font></b>
<br>
<div align="center">
  <center>
  <form name="ManCountCfgFrm" method="POST" action="<%=STATweb%>DispatchTML2.jsp?Sel=9" target="main">
  <table border="1" style="border-style:1px ridge GRAY" cellpadding="0" cellspacing="0" width="80%">
    <tr>
      <td width="100%" bgcolor="#527acc" align="center" height="20"><b>
	  <font size="2" face="Bookman Old Style" color="#FFFFFF"><%=strsel%></font></b></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#F2F2F2" height="30"><select size="1" name="Filename">
	  <%
		sql = "SELECT FILE_NAME, ASSIGN_NO, SURVEY_LOC,  to_char(SURVEY_DATE, 'DD/MM/YYYY') SURVEY_DATE1 FROM dbo.TM_MANUAL_COUNT where ";
		if(searchby.equals("Date")){
			
			sql = sql.concat("to_char(SURVEY_DATE, 'DD/MM/YYYY') = '");
			sql = sql.concat(svdate);
			sql = sql.concat("'");
		}
		else if(searchby.equals("AssNo")){
			
			sql = sql.concat("ASSIGN_NO = '");
			sql = sql.concat(assNo);
			sql = sql.concat("'");
		}
		else if(searchby.equals("Loc")){
			
			sql = sql.concat("upper(SURVEY_LOC) like '%");	//where SURVEY_LOC like '%Eunos%'
			if(svloc != null)
				sql = sql.concat(upperLoc);
			sql = sql.concat("%'");
		}
		
		out.println("sql: " + sql + "<br>");
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){	
						fname	= MYdboBean.getStrColumn("FILE_NAME");
						if(searchby.equals("Date")){
							assNo	= MYdboBean.getStrColumn("ASSIGN_NO");
							svloc	= MYdboBean.getStrColumn("SURVEY_LOC");
							%>
							<option value="<%=fname%>"><%=assNo%>**<%=svloc%></option>
							<%
						}
						else if(searchby.equals("AssNo")){
							svdate	= MYdboBean.getStrColumn("SURVEY_DATE1");
							svloc	= MYdboBean.getStrColumn("SURVEY_LOC");
							%>
							<option value="<%=fname%>"><%=svdate%>**<%=svloc%></option>
							<%
						}
						else if(searchby.equals("Loc")){
							assNo	= MYdboBean.getStrColumn("ASSIGN_NO");
							svdate	= MYdboBean.getStrColumn("SURVEY_DATE1");
							svloc	= MYdboBean.getStrColumn("SURVEY_LOC");	
							%>
							<option value="<%=fname%>"><%=svloc%>**<%=assNo%>**<%=svdate%></option>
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
		if(searchby != null && searchby.equals("Date")){ %>
		<script> checkDateOptions()</script>
<%} else if(searchby != null && searchby.equals("Loc")){ %>
		<script> checkLocOptions()</script>
<%} else if(searchby != null && searchby.equals("AssNo")){ %>
		<script> checkAssnoOptions()</script>
<%}%>	
        </select></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#e8e8e8" height="30"><input type="submit" value="Submit" name="B1" ></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<%
	//out.println("sql: " + sql + "<br>");
%>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>
<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>TM509_ManualCountCfg.jsp<%= paramStr %>">Back
to Manual Count Configuration Page</a></font></u></b></p>

</body>

</html>

