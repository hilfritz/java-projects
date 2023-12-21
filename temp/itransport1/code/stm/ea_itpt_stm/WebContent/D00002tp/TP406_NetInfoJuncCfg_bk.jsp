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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TP-004", rptType, true))
      return;

%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Planning - Network Information Junction </title>

</head>
<%@ include file="../webaddress.jsp"%>

<%@ page language="java" import="java.sql.*,itransport.stm.*" %>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<script language="javascript">
function popMsg(Msg)
{
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function underconstruct()
{
	alert('Under Construction');
}

</script>

<body background="../images/back.jpg" link="#800080" alink="#800080">

<p><b><font color="#6600CC" size="3" face="Arial">PLANNING - Network Information Link</font></b></p>
            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a junction ID from the list box</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Click
              Submit button to confirm.</font></li>
            </ul>
<p>&nbsp;</p>
            
            
<form name="NetInfoJuncRepCfgFrm" method="POST" action="DispatchTPL2.jsp?Sel=6" target="_blank">
<div align="center">
  <center>
<table border="1" width="300" bordercolor="#800000" cellspacing="0" cellpadding="0">
<center>
  <tr>
    <td bgcolor="#66FFFF" align="center"><font face="Bookman Old Style" color="#6600CC" size="2"><b>Select a
      junction ID</b></font></td>
  </tr>
  <tr>
    <td valign="middle" bgcolor="#99FFCC" align="center">
      <select size="1" name="SelJuncID">
          
		  <%	
			String loc="";
			String locdec="";
			String siteid="";
			String sql="";

			//sql = "SELECT a.SITE_ID, b.LOC_DESC FROM GIS_GLIDE_SITE a,GIS_INTERSECTION b where a.node_id=b.node_id";
                        sql=" SELECT a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b WHERE a.node_id = b.node_id order by LOC_DESC";

			MYdboBean.setSQLQuery(sql);
			try
			{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement())
				{											
					if(MYdboBean.RunQuery())
					{											
						while(MYdboBean.getNextRec())
						{	
							siteid = MYdboBean.getStrColumn("SITE_ID");
							loc = MYdboBean.getStrColumn("LOC_DESC");
							//if(loc.length() > 70)
						       // 	locdec = loc.substring(0,70);
						//	else
								locdec = loc;
						%>									
							<option value="<%=siteid%>"><%=siteid%> - <%=locdec%></option>
						<%
						}
					}
				}
			}
			catch(Exception e)
			{
				MYdboBean.takeDown();
				%>
				<script>popMsg("error in access database")</script>
				<%
			}
			MYdboBean.takeDown();		
		%>
          

        </select>
 
    </td>
  </tr>
  <tr>
    <td valign="middle" bgcolor="#C0C0C0" align="center">
      <p align="center"><input type="submit" value="Submit" name="B1"></p>
 
    </td>
  </tr>
  </center>
</table>
  </center>
</div>
</form>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=STATweb%>ReportListing.jsp<%= paramStr %>">Back
to Planning Report List</a></font></u></b></p>

</body>

</html>
