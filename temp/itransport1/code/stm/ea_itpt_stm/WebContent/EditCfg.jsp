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
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Select Configuration File Version </title>
<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popMsg(msg){
	alert(msg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function editConfigFileVer(rpname, rps_no, rpver){
	var url= "<%=STATweb%>ShowCfgRoute.jsp?ReportName=" + rpname + "&ReportS_No=" + rps_no + "&ReportVer=" + rpver;
	
	document.location=url;
}

function DelCfgVer(reportname, s_no, reportver, update){
	if(confirm('Confirm to delete: ' + reportname + ' version: ' + reportver) == true)
	{
		//document.SaveCfgRoutefrm.action="SelNewCfgRouteFile.jsp";
		document.location="<%=STATweb%>DelCfgVer.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&ReportS_No=" + s_no + "&UpDate=" + update;
		//document.SaveCfgRoutefrm.submit();
	}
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
	else{	*/

		String ReportName= request.getParameter("ReportName");
		String ReportS_No= request.getParameter("ReportS_No");
%>

<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
-</font><font face="Times New Roman" size="5" color="#0000FF"> Edit Configuration File:
 <%=ReportName%></font></b></p>
  <table border="1" cellpadding="0" cellspacing="0" bordercolor="#d0d0f0" width="600">
    <tr>
	<!-- #FFCCCC -->
      <td bgcolor="#d0dafd" width="100" align="center"><font face="Times New Roman" size="2" color="#6600CC"><b>Version</b></font></td>
      <td bgcolor="#d0dafd" width="200" align="center"><font face="Times New Roman" size="2" color="#6600CC"><b>Date</b></font></td>
      <td bgcolor="#d0dafd" width="150" align="center">&nbsp;</td>
      <td bgcolor="#d0dafd" width="150" align="center">&nbsp;</td>
	  
    </tr>
	<%	
		String rpname="", update="", rpver="";
		String deldate="";
		int i=1;
		String sql = "";

		sql = "SELECT REPORTNAME, VERSION, to_char(UPDATE_DATE, 'DD/MM/YYYY') UPDATE_DATE1, to_char(DELETED_DATE, 'DD/MM/YYYY') DELETED_DATE1 FROM dbo.TM_CONFIG_DATA order by VERSION";
		MYdboBean.setSQLQuery(sql);	// prepare sql
		try{
			MYdboBean.makeConnection();												// connect
			if(MYdboBean.checkStatement()){											// create stmt
				if(MYdboBean.RunQuery()){											// exe. query, get rs
					while(MYdboBean.getNextRec()){									// while get net rec
						rpname = MYdboBean.getStrColumn("REPORTNAME");
						if(rpname.equals(ReportName)){
							update = MYdboBean.getStrColumn("UPDATE_DATE1");
							rpver = MYdboBean.getStrColumn("VERSION");
							deldate = MYdboBean.getStrColumn("DELETED_DATE1");
						%>
							<tr>
							<td bgcolor="#FFFFFF" width="100" align="center"><font face="Arial" size="2" color="#800080"><%=rpver%></font></td>
							<td bgcolor="#FFFFFF" width="200" align="center"><font face="Arial" size="2" color="#800080"><%=update%></font></td>
							<td bgcolor="#FFFFFF" width="150" align="center">
							<%
								if(deldate == null){
							%>
								
								<input type="button" value="Edit" name="B3" onclick="javascript:editConfigFileVer('<%=ReportName%>', '<%=ReportS_No%>', '<%=rpver%>');">
							<%
								}
								else{
							%>
								Deleted
							<%
								}
							%>
							</td>
							<%
								if(deldate != null){
							%>
									<td bgcolor="#FFFFFF" width="150" align="center"><font face="Arial" size="2" color="#800080"><%=deldate%></font></td>
							<%
								}
								else{
							%>
									<td bgcolor="#FFFFFF" width="150" align="center">
									 <input type="button" value="Delete" name="B6" onclick="javascript:DelCfgVer('<%=ReportName%>', '<%=ReportS_No%>', '<%=rpver%>', '<%=update%>');">
									</td>
							<%
								}
							%>
							</tr>
						<%
						}// if
					}// while
				}// if
			}// if
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popMsg('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
	
	%>
   
    
  </table>

<p><b><u><a href="<%=STATweb%>ConfigList.jsp"><font face="Times New Roman" size="3" color="#800080">Back
to Configuration File List</font></a></u></b></p>
<%
	//}
%>

</body>
</html>
