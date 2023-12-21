<%@ page language="java" import="java.util.Calendar, itransport.stm.*, java.sql.*,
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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "ADM-002", rptType, true))
     return;
%>
<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Audit Trail Report</title>

<script language="JavaScript" src="DateSelect.js"></script>
<script language="JavaScript" src="DateCfg.js"></script>
<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="images/back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">Audit Trail Report</font></b></p>
<table bgcolor="#ecf0fe"  width="100%" ><tr><td width="100%"><br>
<ul>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select report by group or by user
    type (Action Log / Frequency).</font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Select group name by group or user name by user.
  </font></li>
  <li><font face="Bookman Old Style" size="2" color="#000000">Click Submit
    button to confirm.</font>
    <p><br>
  </li>
</ul>
<br>
<div align="center">
  <center>
  <form name="FuncAccessCfgFrm" method="POST" action="<%=STATweb%>DispatchADM2.jsp?Sel=2" target="main">
  <table border="1" cellpadding="0" cellspacing="0" width="900" style="border-style:1px ridge GRAY">
	<tr>
      <td width="50%" height="30" align="center" bgcolor="#F2F2F2">
		<input type="radio" name="rptno" value="1"> 
		<font face="Bookman Old Style" size="2" color="#6600CC"><b>By Group</b></font> &nbsp;&nbsp;
		<select size="1" name="selGroup">
		  <%	String  gid="",gname="", sql="";
				sql = "SELECT GROUP_ID, GROUP_NAME from STAT_GROUP ORDER BY UPPER(GROUP_NAME)";

				MYdboBean.setSQLQuery(sql);
				try{
					MYdboBean.makeConnection();												
					if(MYdboBean.checkStatement()){											
						if(MYdboBean.RunQuery()){											
							while(MYdboBean.getNextRec()){	
								gid = MYdboBean.getStrColumn("GROUP_ID");
								gname = MYdboBean.getStrColumn("GROUP_NAME");
							%>									
								<option value="<%=gid%>"><%=gname%></option>
							<%
							}
						}
					}
				}catch(Exception e){
					MYdboBean.takeDown();
					%>
					<script>popMsg("error in access database")</script>
					<%
				}
				MYdboBean.takeDown();		
			%>  
        &nbsp; </select>

      </td>
	  
      <td width="50%" height="30" bgcolor="#F2F2F2">
        <p align="center">
		<input type="radio" name="rptno" value="2" checked> 
		<font face="Bookman Old Style" size="2" color="#6600CC"><b>By User</b></font> 
		<select size="1" name="selUser">		  <%	
				sql = "SELECT USER_ID, USERNAME from STAT_USER ORDER BY UPPER(USERNAME)";

				MYdboBean.setSQLQuery(sql);
				try{
					MYdboBean.makeConnection();												
					if(MYdboBean.checkStatement()){											
						if(MYdboBean.RunQuery()){											
							while(MYdboBean.getNextRec()){	
								gid = MYdboBean.getStrColumn("USER_ID");
								gname = MYdboBean.getStrColumn("USERNAME");
							%>									
								<option value="<%=gid%>"><%=gname%></option>
							<%
							}
						}
					}
				}catch(Exception e){
					MYdboBean.takeDown();
					%>
					<script>popMsg("error in access database 2")</script>
					<%
				}
				MYdboBean.takeDown();		
			%>  
        &nbsp; </select>
        </p>
      </td>
    </tr>

  <tr>
      <td width="100%" colspan="3" height="30" bgcolor="#F2F2F2">
        <p align="center"><font color="#6600CC" face="Bookman Old Style" size="2">&nbsp;<b>Report
        Display Format:&nbsp;</b>&nbsp;
		<input type="radio" value="PDF" name="DisplayType" checked>PDF&nbsp;&nbsp; 
		<input type="radio" value="HTMLCSS" name="DisplayType">HTML&nbsp;&nbsp; 
		<input type="radio" value="CSV" name="DisplayType">CSV</font>
      </td>
    </tr>
    <tr>
      <td width="100%" height="30" colspan="2" bgcolor="#e8e8e8">
        <p align="center"><input type="submit" value="Submit" tabindex="3" style="font-family: Arial"></p></td>
    </tr>
  </table>
  </form>
  </center>
</div>
<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Admin Report List</a></font></u></b></p>
<br><br><br><br><br></td></tr></table>
</body>

</html>
