<%@ page language="java" import="java.sql.*,
                                 java.util.Date, 
								 oracle.sql.STRUCT, 
								 java.math.BigDecimal, 
								 oracle.sql.ARRAY,
								 oracle.jdbc.OracleResultSet,
								 java.util.Calendar, 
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
	String ReportName= request.getParameter("ReportName");
	String ReportVer = request.getParameter("ReportVer");
	String LatestVer = request.getParameter("LatestVer");
	String ReportS_No= request.getParameter("ReportS_No");
%>
<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Show Route List version</title>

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
<jsp:useBean id="MYdboBean1" scope="page" class="itransport.stm.DboBean"></jsp:useBean>
<jsp:useBean id="MYdboBean2" scope="page" class="itransport.stm.DboBean"></jsp:useBean>


<body leftmargin="20" bgcolor="#CCCCFF">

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

	String sql="";
	int	i, totalRouteFile=0;
	
	String routeFile[];
	String routeVer[];
	String routeDel[];
	String filename="";
	String temp="";
	PreparedStatement ps1=null;

	routeFile = new String[100];
	routeVer = new String[100];
	routeDel = new String[100];
	
	for(i=0; i<100; i++){
		routeFile[i] = "";
		routeVer[i] = "";
		routeDel[i] = "";
	}

	// ********************* get update date ************************** //
	java.util.Calendar currcal = java.util.Calendar.getInstance();
	int currDay = currcal.get(currcal.DAY_OF_MONTH);
	int currMon = currcal.get(currcal.MONTH);
	int currYer = currcal.get(currcal.YEAR);
	currMon = currMon + 1;

	String tempday="";
	String tempmon="";
	String updatedate="";
	
	if(currMon < 10)	tempmon="0";
	tempmon = tempmon.concat("" + currMon);

	if(currDay < 10)	tempday="0";
	tempday = tempday.concat("" + currDay);

	updatedate = tempday;
	updatedate = updatedate.concat("/");
	updatedate = updatedate.concat("" + tempmon);
	updatedate = updatedate.concat("/");
	updatedate = updatedate.concat("" + currYer);
	/************************************************************************/
	
		//out.println("Report: " + ReportName + " - Version: " + ReportVer + "<br>");
	
	/************** Get route file information from route configuration ********************/
		sql = "SELECT DISTINCT p.filename FROM dbo.TM_CONFIG_DATA t, table(t.ROUTE_FILE) p where REPORTNAME='";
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
						temp = "Del";
						temp = temp.concat(filename);
						//out.println("Del: " + temp);
						routeFile[i] = filename;
						routeVer[i] = request.getParameter(filename);
						routeDel[i] = request.getParameter(temp);
						//out.println("--- value: " + routeDel[i]  + "<br>");
						i++;
					}
					totalRouteFile = i;
				}
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();

		for(i=0; i<totalRouteFile; i++){
			
		}
	/**************************************************************************************/

		// ********************* insert new configuration file version into db ************************** //
		// copy all route information from previous version into new configuration file
		try{
			temp = "(select route_file from dbo.TM_CONFIG_DATA where reportname='";
			temp = temp.concat(ReportName);
			temp = temp.concat("' AND VERSION=");
			temp = temp.concat(ReportVer);
			temp = temp.concat(")");

			sql = "insert into dbo.TM_CONFIG_DATA (REPORTNAME,S_NO,VERSION,UPDATE_DATE,ROUTE_FILE) VALUES('";
			sql = sql.concat(ReportName);
			sql = sql.concat("',");
			sql = sql.concat(ReportS_No);
			sql = sql.concat(",");
			sql = sql.concat(LatestVer);
			sql = sql.concat(", to_date('");
			sql = sql.concat(updatedate);
			sql = sql.concat("','DD/MM/YYYY'), ");
			sql = sql.concat(temp);
			sql = sql.concat(")");
	
			MYdboBean.makeConnection();	
			MYdboBean.setSQLQuery(sql);	
			ps1 = MYdboBean.getps(sql);
			ps1.executeUpdate();
			//out.println("ps1: " + sql + "<br>");
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
		/**************************************************************************************/

		try{
			MYdboBean2.makeConnection();
		//	MYdboBean2.setSQLQuery("Select * from dbo.TM_CONFIG_DATA");
			for(i=0; i<totalRouteFile; i++){
				//if(routeDel[i].equals("ON")){
				if(routeDel[i] != null){
					sql = "delete from table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
					sql = sql.concat(ReportName);
					sql = sql.concat("' AND VERSION=");
					sql	= sql.concat(LatestVer);
					sql = sql.concat(") where filename='");
					sql = sql.concat(routeFile[i]);
					sql = sql.concat("'");
				}
				else{
					sql = "update table(select route_file from dbo.TM_CONFIG_DATA where reportname='";
					sql = sql.concat(ReportName);
					sql = sql.concat("' AND VERSION=");
					sql	= sql.concat(LatestVer);
					sql = sql.concat(") set file_ver=");
					sql	= sql.concat(routeVer[i]);
					sql = sql.concat(" where filename='");
					sql = sql.concat(routeFile[i]);
					sql = sql.concat("'");
				}
				//out.println("sql: " + sql + "<br>");
				MYdboBean2.setSQLQuery(sql);
				if(MYdboBean2.checkStatement()){											
				//	MYdboBean2.RunQuery();
					MYdboBean2.RunUpdate();
				}
			}
		}catch(Exception e){
			MYdboBean2.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean2.takeDown();		

%>

<script>popCfgSaved('Configuration File Saved!!')</script>

</body>
</html>
