<%@ page language="java" import="java.util.Date, 
                                 java.util.List,
                                 java.util.ArrayList,
								 java.sql.*,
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

<%
	String ReportName= (request.getParameter("ReportName") != null)?request.getParameter("ReportName"): "";
	String ReportVer = (request.getParameter("ReportVer") !=null)? request.getParameter("ReportVer") : "-1";
	String LatestVer = request.getParameter("LatestVer");
	String ReportS_No= request.getParameter("ReportS_No");
%>
<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Available Route Files For Config. File Editing</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}

function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popCfgSaved(AlertMsg){
	alert(AlertMsg);
	document.location="<%=STATweb%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>";
}
</script>
</head>


<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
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
%>

<p><b><font face="Times New Roman" size="5" color="#000000">Traffic Management
-</font><font face="Times New Roman" size="5" color="#0000FF"> Edit Configuration File : <%=ReportName%> - Version: <%=ReportVer%></font></p>

<%
	String sql="";
	int	i, j, found;
	int totalCfgRouteFile=0, totalAllRouteFile=0;
	int listBoxSize=0;
	
	String routeGrp;
	String routeFile;
	String CfgRouteFile[];
	String AllRouteFile[];
	String AllRouteDesc[];
	String temp="";
	PreparedStatement ps1=null;

	CfgRouteFile = new String[150];
	AllRouteFile = new String[150];
	AllRouteDesc = new String[150];
	
	for(i=0; i<50; i++){
		CfgRouteFile[i] = "";
		AllRouteFile[i] = "";
		AllRouteDesc[i] = "";
	}

	/************************************************************************/
	
		//out.println("Report: " + ReportName + " - Version: " + ReportVer + "<br>");
	
	/************** Get route group information from configure file ********************/
		sql = "SELECT DISTINCT filename FROM dbo.TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
		sql = sql.concat(ReportName);
		sql = sql.concat("' AND VERSION=");
		sql = sql.concat(ReportVer);
			
		i = 0;
		MYdboBean.setSQLQuery(sql);	
		try{
			MYdboBean.makeConnection();												
			if(MYdboBean.checkStatement()){											
				if(MYdboBean.RunQuery()){											
					while(MYdboBean.getNextRec()){									
						routeFile= MYdboBean.getStrColumn("filename");
						CfgRouteFile[i++] = routeFile;
						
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

		for(i=0; i<totalCfgRouteFile; i++){
			//out.println("file: " + CfgRouteFile[i] + "<br>");
		}
	/**************************************************************************************/

	/************** Get All route group information ********************/
		sql = "SELECT DISTINCT filename, Route_Desc from dbo.ROUTE_LINK_MAPPING order by filename";
			
		i = 0;
		MYdboBean2.setSQLQuery(sql);	
		try{
			MYdboBean2.makeConnection();												
			if(MYdboBean2.checkStatement()){											
				if(MYdboBean2.RunQuery()){											
					while(MYdboBean2.getNextRec()){									
						routeFile= MYdboBean2.getStrColumn("filename");
						AllRouteFile[i] = routeFile;
						AllRouteDesc[i++] = MYdboBean2.getStrColumn("Route_Desc");
						
					}
					totalAllRouteFile = i;
				}
			}
		}catch(Exception e){
			MYdboBean2.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean2.takeDown();

		//out.println("All <br>");
		for(i=0; i<totalAllRouteFile; i++){
			//out.println("file: " + AllRouteFile[i] + "<br>");
		}
	/**************************************************************************************/

		listBoxSize = totalAllRouteFile - totalCfgRouteFile;
	
		%>
		<form method="GET" action="<%=STATweb%>SelNewCfgRouteVer.jsp">
		<p><b><font color="#6600CC">Select Route File (s)</font></b><br> <select size="<%=listBoxSize%>" name="SelRouteFile" multiple>
		<%
		for(i=0; i<totalAllRouteFile; i++){
			found = 0;
			for(j=0; j<totalCfgRouteFile; j++){
				if(AllRouteFile[i].equals(CfgRouteFile[j]))	found = 1;
			}
			if(found == 0){
			%>
				<option value="<%=AllRouteFile[i]%>"><%=AllRouteFile[i]%> - <%=AllRouteDesc[i]%></option>
			<%
			}
		}
			%>
		</select>	<br>	
		<input type="hidden" value="<%=ReportName%>" name="ReportName">
		<input type="hidden" value="<%=ReportVer%>" name="ReportVer">
		<input type="hidden" value="<%=LatestVer%>" name="LatestVer">
		<input type="hidden" value="<%=ReportS_No%>" name="ReportS_No">
		<input type="submit" value="Submit" name="B1"></p>
		</form>
	<%

%>

<p><b><u><a href="<%=STATweb%>ShowCfgRoute.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>&ReportVer=<%=ReportVer%>"><font face="Times New Roman" size="3" color="#800080">Back to report: <%=ReportName%> Route Files Listing</font></a></u></b></p>

</body>
</html>