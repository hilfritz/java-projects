<%@ page language="java" import="java.util.Date, 
                                 java.util.List,
                                 java.util.ArrayList,
                                 itransport.stm.constants.basecode.AccessLevelCode,
                                 itransport.stm.DboBean,
                                 itransport.stm.utils.SessionUtil" %>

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
<%
    //modified by suharman 10/6/2011
	String ReportName= (request.getParameter("ReportName") != null) ? request.getParameter("ReportName") : "";
	String ReportVer = (request.getParameter("ReportVer") != null) ? request.getParameter("ReportVer") : "-1";
	String ReportS_No= (request.getParameter("ReportS_No") != null) ? request.getParameter("ReportS_No") : "0";
%>

<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Edit Route Files Of Selected Config. File</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	//top.document.location="Template.html";
}

function deleteRouteVer(reportname, reportver, latestver, routefile, routever){
	//alert(routegroup);
	if(confirm('Confirm to delete routefile: ' + routefile + '- version: ' + routever) == true)
	{
		//document.SaveCfgRoutefrm.action="DelCfgRouteFile.jsp;
		//document.SaveCfgRoutefrm.submit();

		document.location="<%=STATweb%>DelCfgRouteFile.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&LatestVer=" + latestver + "&DelRouteFile=" + routefile + "&DelRouteVer=" + routever;
	}
}

function SaveCfg(reportname, reportver, latestver){
	if(confirm('Save the route files into Report: ' + reportname + ' version: ' + latestver + '(latest version)') == true)
	{
		document.SaveCfgRoutefrm.action="<%=STATweb%>SaveCfgRoute.jsp";
		//document.SaveCfgRoutefrm.action="SaveCfgRoute.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&LatestVer=" + latestver;
		document.SaveCfgRoutefrm.submit();
	}
}

function AddCfgRoute(reportname, reportver, latestver){
	if(confirm('Add new route file will generate Report: ' + reportname + ' version: ' + latestver + '(latest version)') == true)
	{
		document.SaveCfgRoutefrm.action="<%=STATweb%>SelNewCfgRouteFile.jsp";
		//document.SaveCfgRoutefrm.action="SelNewCfgRouteFile.jsp?ReportName=" + reportname + "&ReportVer=" + reportver + "&LatestVer=" + latestver;
		document.SaveCfgRoutefrm.submit();
	}
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean1" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

<!--<body leftmargin="20" bgcolor="#FFFFCC">-->
<body leftmargin="20" bgcolor="#ecf0fe">
<%
	/*String deptId = (String) session.getAttribute("deptId"); 
	String accLevel = (String) session.getAttribute("accLevel"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else if(!deptId.equals("TM")&&(!deptId.equals("STAT"))){
		response.sendRedirect(STATweb + "NotAuthorise.html");
	}
	else if(Integer.parseInt(accLevel) > 2){	*/
		
	/*}
	else{	*/
		int i, row=1, totalCfgRouteFile=0;
		String routeFile[];
		String routeVer[];
		String bgcolor="";
		String sql="", sql1="", sql2="", filename="", filever="";
		String strVer="", strDes="";

		String myver="";
		String latestver="";

		routeFile = new String[100];
		routeVer = new String[100];
	
		for(i=0; i<100; i++){
			routeFile[i] = "";
			routeVer[i] = "";
		}

		sql = "SELECT DISTINCT p.file_ver, p.filename FROM TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
		sql = sql.concat(ReportName);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(ReportVer);
		sql = sql.concat(" order by filename");
				
		i = 0;
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						filename= MYdboBean.getStrColumn("filename");
						filever= MYdboBean.getStrColumn("file_ver");
						routeFile[i] = filename;
						routeVer[i++] = filever;
					}
					totalCfgRouteFile = i;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

		// ********************* get latest version of configure file ************************** //
		
			// ********************* get latest version of configure file ************************** //
			sql = "SELECT VERSION FROM TM_CONFIG_DATA where reportname='";
			sql = sql.concat(ReportName);
			sql = sql.concat("' order by VERSION");
			
		try{	
			MYdboBean1.setSQLQuery(sql);
			MYdboBean1.makeConnection();
			if(MYdboBean1.checkStatement()){											
				if(MYdboBean1.RunQuery()){											
					while(MYdboBean1.getNextRec()){
						myver = MYdboBean1.getStrColumn("VERSION");
					}					
				}
			}
		}catch(Exception e){
			MYdboBean1.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean1.takeDown();

		latestver = "" + ((myver != null && myver.trim().length()>0) ? (Integer.parseInt(myver) + 1) : 1);
		//out.println("LatestVer: " + latestver + "<br>");
		/************************************************************************/
%>

<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
- </font><font face="Times New Roman" size="5" color="#0000FF"> Edit Config File: <%=ReportName%> - Version: <%=ReportVer%> </font></b></p>
 <form name="SaveCfgRoutefrm" method="GET" action="<%=STATweb%>SaveCfgRoute.jsp?ReportName=<%=ReportName%>&ReportVer=<%=ReportVer%>" target="main">

  <input type="button" value="Add New Route File" name="B6" onclick="javascript:AddCfgRoute('<%=ReportName%>', '<%=ReportVer%>', '<%=latestver%>');">

  <br>

  <table border="1" cellpadding="0" cellspacing="0" width="100%" bordercolor="#d0d0f0">
    <tr>
      <td bgcolor="#d0dafd" width="20%" align="center" height="20"><font face="Times New Roman" size="5"><b><font face="Times New Roman" size="3" color="#FF0000">Route File</font></b></font></td>
      <td bgcolor="#d0dafd" width="70%" align="center" height="20">
        <p><b><font face="Times New Roman" size="3" color="#FF0000">Version - Description</font></b></td>
    <font face="Times New Roman" size="5">
      <td bgcolor="#d0dafd" width="10%" align="center" height="20"><b><font face="Times New Roman" size="3" color="#FF0000">Delete</font></b></td>
    </tr>
	<%	
		for(i=0; i<totalCfgRouteFile; i++){
			if(row == 1){
				bgcolor="#FFFFFF";
				row = 2;
			}
			else{			
				bgcolor = "#f2f2f2";	//bgcolor = "#FFE8E8";
				row = 1;
			}

		%>
			<tr><td bgcolor=<%=bgcolor%> width="20%" align="center" height="30"><%=routeFile[i]%></font></td>
		    <td bgcolor=<%=bgcolor%> width="70%" height="30">
			&nbsp;<select size="1" name="<%=routeFile[i]%>">
			<%
				sql2 = "SELECT VERSION,ROUTE_DESC FROM ROUTE_LINK_MAPPING where FILENAME='";
				sql2 = sql2.concat(routeFile[i]);
				sql2 = sql2.concat("' order by FILENAME");

				MYdboBean2.setSQLQuery(sql2);	
				try{
					MYdboBean2.makeConnection();												
					if(MYdboBean2.checkStatement()){											
						if(MYdboBean2.RunQuery()){											
							while(MYdboBean2.getNextRec()){									
								strVer= MYdboBean2.getStrColumn("VERSION");
								strDes= MYdboBean2.getStrColumn("ROUTE_DESC");
								if(strVer.equals(routeVer[i])){
									%>
									<option selected value="<%=strVer%>"><%=strVer%>
                                    - <%=strDes%></option>
									<%
								}
								else{
									%>
									<option value="<%=strVer%>"><%=strVer%> - <%=strDes%></option>
									<%
								}
							}
							%>
                 </select></td>
			
		    
			<td bgcolor=<%=bgcolor%> width="10%" align="center" height="30">
            <input type="checkbox" name="Del<%=routeFile[i]%>" value="ON">
            </td></tr>
		<%
						}// if(MYdboBean2.RunQuery()){
					}// if(MYdboBean2.checkStatement()){
				}catch(Exception e){
					MYdboBean2.takeDown();
					%>
						<script>popAlert('Access database error!!')</script>
					<%
				}
				MYdboBean2.takeDown();
			}// for(i=0; i<totalCfgRouteFile; i++){
	
	%>
    
  </table>



<p>
 <input type="button" value="Save Config File" name="B5" onclick="javascript:SaveCfg('<%=ReportName%>', '<%=ReportVer%>', '<%=latestver%>');">
 <input type="hidden" value="<%=ReportName%>" name="ReportName">
 <input type="hidden" value="<%=ReportVer%>" name="ReportVer">
 <input type="hidden" value="<%=latestver%>" name="LatestVer">
 <input type="hidden" value="<%=ReportS_No%>" name="ReportS_No">
</p>

</form>
<p><b><u><a href="<%=STATweb%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>"><font face="Times New Roman" size="3" color="#800080">Back to report: <%=ReportName%></font></a></u></b></p>

</body>
</html>

