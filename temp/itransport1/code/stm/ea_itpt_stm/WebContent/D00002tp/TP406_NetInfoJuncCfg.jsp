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

   if (!sessionUtil.hasFunctionAccess(FunctionTypeCode.REPORT.getKey(), "TP-003", rptType, true))
      return;

   String junctionname = request.getParameter("txtjunction");
%>

<html>
<head> 
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Plan - Network Information Junction </title>
<%@ include file="../webaddress.jsp"%>
<script language="javascript">
function popMsg(Msg){
	alert(Msg);
	top.document.location = "<%=STATweb%>Template.jsp";
}

function underconstruct(){
	alert('Under Construction');
}

function checkLocOptions()
{
	var selRecord = document.getElementById('SelJuncID');

	if( selRecord.options[0] == null)
	{
	document.location="<%=D00002tp%>TP406_NetInfoJuncSearchBy.jsp<%= paramStr %>";
	alert('Select another junction, no junction name like selected junction');
	}
}

</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--
<body background="<%=IMAGEweb%>back.jpg" link="#800080" alink="#800080">
-->
<body bgcolor="#ecf0fe" link="#800080" alink="#800080">

<p><b><font color="#000000" size="3" face="Arial">Network Information Link</font></b></p>
<table bgcolor="#FFFFFF"  width="100%" ><tr><td width="100%"><br>
            <ul>
            <li><font face="Bookman Old Style" size="2" color="#000000">Select a junction ID from the list box</font>
            <li><font face="Bookman Old Style" size="2" color="#000000">Click
              Submit button to confirm.</font></li>
            </ul>

<p>&nbsp;</p>
            
            
<form name="NetInfoJuncRepCfgFrm" method="POST" action="DispatchTPL2.jsp?Sel=6" target="_blank">
<div align="center">
  <center>
<table border="1" width="850" style="border-style:1px ridge GRAY" cellspacing="0" cellpadding="0">
  <tr>
    <td bgcolor="#527acc" align="center"  height="20"><font face="Bookman Old Style" color="#FFFFFF" size="2"><b>Select a
      junction ID</b></font></td>
  </tr>
  <tr>
    <td valign="middle" bgcolor="#F2F2F2" align="center"  height="30">
      <select size="1" name="SelJuncID" >
          
		  <%	
			String loc="";
			String locdec="";
			String siteid="";
			String sql="";
			junctionname = junctionname.toUpperCase();

            sql=" SELECT a.SITE_ID, substr(b.LOC_DESC,1,70) LOC_DESC  FROM GIS_GLIDE_SITE a, GIS_INTERSECTION b ";
			sql=sql+" WHERE a.node_id = b.node_id and upper(b.LOC_DESC) like '%";
			sql=sql+junctionname+"%' order by LOC_DESC";

			MYdboBean.setSQLQuery(sql);
			try{
				MYdboBean.makeConnection();												
				if(MYdboBean.checkStatement()){											
					if(MYdboBean.RunQuery()){											
						while(MYdboBean.getNextRec()){	
							siteid = MYdboBean.getStrColumn("SITE_ID");
							loc = MYdboBean.getStrColumn("LOC_DESC");
								locdec = loc;
						%>									
							<option value="<%=siteid%>"><%=siteid%> - <%=locdec%></option>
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
		<script> checkLocOptions()</script>
        </select>
	</td>
  </tr>
  <tr>
    <td valign="middle" bgcolor="#e8e8e8" align="center" width="100%"  height="30">
      <p align="center"><input type="submit" value="Submit" name="B1"></p>
 
    </td>
  </tr>
</table>
  </center>
</div>
</form>

<p>&nbsp;</p>
<div align="center" style="width: 1145; height: 16">
</div>

<p><b><u><font face="Bookman Old Style" size="3" color="#990000"><a href="<%=D00002tp%>TP406_NetInfoJuncSearchBy.jsp<%= paramStr %>">Back
to Network Information Selection</a></font></u></b></p>
<br><br><br><br><br></td></tr></table>
</body>

</html>
