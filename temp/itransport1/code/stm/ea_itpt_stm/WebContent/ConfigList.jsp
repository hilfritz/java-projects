<%@ page language="java" import="java.util.Calendar, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil"%>
<%
   SessionUtil sessionUtil = SessionUtil.getInstance();
   sessionUtil.setHttpResponse(response);
   sessionUtil.setHttpRequest(request);
   if (!sessionUtil.checkValidSession())
     return;

   List accessLevelList = new ArrayList();
   accessLevelList.add(AccessLevelCode.ADMINISTRATOR.getKey());
   accessLevelList.add(AccessLevelCode.NORMAL_USER.getKey());
   if (!sessionUtil.checkAccessLevel(accessLevelList, true))
     return;
%>

<html>
<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Edit Configuration File</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function editConfigFile(rpname, rps_no){
	var url= "<%=STATweb%>EditCfg.jsp?ReportName=" + rpname + "&ReportS_No=" + rps_no;
	
	document.location=url;
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--<body bgcolor="#FFFFCC">-->
<body bgcolor="#ecf0fe">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){*/
		
	/*}
	else{*/
%>

<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
-</font><font face="Times New Roman" size="5" color="#0000FF"> Edit Configuration File : Report Name Listing</font></p>
<form>
  <table border="1" cellpadding="0" cellspacing="0" width="600" bordercolor="#d0d0f0">
  <tr><td bgcolor="#d0dafd" height="20">
      <p align="center"><b><font color="#6600CC" face="Times New Roman" size="2" align="center">Report Name</font></b></p>
    </td>
      <td bgcolor="#d0dafd" width="150" height="20">&nbsp;</td>
   </tr>
	<%	
		String rpname="";
		String rps_no="";
		int i=1;
		String sql="";

		sql = "SELECT DISTINCT REPORTNAME, S_NO FROM dbo.TM_CONFIG_DATA order by S_NO";
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						rpname = MYdboBean.getStrColumn("REPORTNAME");
						rps_no = MYdboBean.getStrColumn("S_NO");
						%>
						<tr>
						  <td bgcolor="#FFFFFF" width="80%" align="left">
						    <font color="#000000" align="center"><%=rps_no%>. <%=rpname%></font>
						  </td>
						
 <td bgcolor="#FFFFFF" width="20%" align="center">
							
						
   <input type="button" value="Edit" name="B3" onclick="javascript:editConfigFile('<%=rpname%>', '<%=rps_no%>');">
	  </td>
						</tr>
						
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
  </table>
</form>
<p><b><u><a href="<%=STATweb%>ReportConfiguration.jsp" target="main"><font face="Times New Roman" size="3" color="#800080">Back
to Report Configuration menu</font></a></u></b></p>

</body>

</html>

