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
<title>TRAFFIC PLANNING - Adhoc Survey Manual Count</title>
</head>

<%@ include file="../webaddress.jsp"%>
<%@ page language="java" import="java.sql.*,itransport.stm.*" %>
<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	//top.document.location = "Template.html";
}
</script>

<body background="../images/back.jpg" link="#800080" alink="#800080">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null)
	{
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(deptId.equals("TP")||deptId.equals("STAT"))
	{*/

		String searchby = request.getParameter("SearchBy");	// Date, AssNo, Loc
		String assNo="", svdate="", svloc="";
		String fname="";
		String upperLoc="";
		String sql="";
		String strsel="";

		if(searchby.equals("Date"))
		{
			svdate = request.getParameter("datebox1");
			strsel = "Select Assignment No. ** Survey Location";
		}
		else if(searchby.equals("AssNo"))
		{
			assNo = request.getParameter("SelAssNo");
			strsel = "Select Survey Date ** Survey Location";
		}
		else if(searchby.equals("Loc"))
		{
			svloc = request.getParameter("SelLoc");
			upperLoc = svloc.toUpperCase();
			strsel = "Select Survey Location ** Assignment No. ** Survey Date";
		}
%>

<p><b><font color="#6600CC" size="3" face="Arial">TRAFFIC PLANNING - Adhoc Survey Manual Count</font></b></p>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select the Survey Date / Assignment Number / Survey Location</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font></li>
</ul>

<HR>
<b><font color="#6600CC" face="Arial">View Adhoc Survey Manual Count Report</font></b>
<br>
<p><b><font face="Arial" color="#FF0000">By
<%
	if(searchby.equals("Date"))		out.println("Date : " + svdate);
	else if(searchby.equals("AssNo"))	out.println("Assign. No. : " + assNo);
	else if(searchby.equals("Loc"))		out.println("Location : " + svloc);
%>

</font></b>
<br>
<div align="center">
  <center>
  <form name="ManCountCfgFrm" method="POST" action="DispatchTPL2.jsp?Sel=7" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="100%">
    <tr>
      <td width="100%" bgcolor="#FFCCFF" align="center"><b><font color="#6600CC"><%=strsel%></font></b></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#FFCCCC"><select size="1" name="Filename">
	  <%
		sql = "SELECT FILE_NAME, ASSIGN_NO, SURVEY_LOC,  to_char(SURVEY_DATE, 'DD/MM/YYYY') SURVEY_DATE1 FROM dbo.TM_MANUAL_COUNT where ";
		if(searchby.equals("Date"))
		
		{			
			
			sql = sql.concat("to_char(SURVEY_DATE, 'DD/MM/YYYY') = '");
			
			//sql = sql.concat("SURVEY_DATE1 = '");
			sql = sql.concat(svdate);
			sql = sql.concat("'");
		}
		else if(searchby.equals("AssNo"))
		{
			
			sql = sql.concat("ASSIGN_NO = '");
			sql = sql.concat(assNo);
			sql = sql.concat("'");
		}
		else if(searchby.equals("Loc"))
		{
			sql = sql.concat("upper(SURVEY_LOC) like '%");	
			//where SURVEY_LOC like '%Eunos%'
			if(svloc != null)
			sql = sql.concat(upperLoc);
			sql = sql.concat("%'");
		}
		
		out.println("sql: " + sql + "<br>");
		MYdboBean.setSQLQuery(sql);
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement())
			{											
				if(MYdboBean.RunQuery())
				{											
					while(MYdboBean.getNextRec())
					{	
						fname	= MYdboBean.getStrColumn("FILE_NAME");
						if(searchby.equals("Date"))
						{
							assNo	= MYdboBean.getStrColumn("ASSIGN_NO");
							svloc	= MYdboBean.getStrColumn("SURVEY_LOC");
							%>
							<option value="<%=fname%>"><%=assNo%>**<%=svloc%></option>
							<%
						}
						else if(searchby.equals("AssNo"))
						{
							svdate	= MYdboBean.getStrColumn("SURVEY_DATE1");
							svloc	= MYdboBean.getStrColumn("SURVEY_LOC");
							%>
							<option value="<%=fname%>"><%=svdate%>**<%=svloc%></option>
							<%
						}
						else if(searchby.equals("Loc"))
						{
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
		}
		catch(Exception e)
		{
			MYdboBean.takeDown();
				%>
				<script>popMsg('Access database error!!')</script>
				<%
		}
		MYdboBean.takeDown();
	
		%>
        </select></td>
    </tr>
    <tr>
      <td width="100%" align="center" bgcolor="#C0C0C0"><input type="submit" value="Submit" name="B1" ></td>
    </tr>
  </table>
  </form>
  </center>
</div>

<%
	//out.println("sql: " + sql + "<br>");
%>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="TP407_ManualCountCfg.jsp">Back
to Manual Count Configuration Page</a></font></u></b></p>

</body>

</html>

