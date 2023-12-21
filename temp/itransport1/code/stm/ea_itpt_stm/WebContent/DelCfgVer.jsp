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
	String ReportS_No= request.getParameter("ReportS_No");
	String UpDate= request.getParameter("UpDate");
%>
<html>
<head>
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<title>Delete Selected Configuration File</title>

<%@ include file="webaddress.jsp"%>
<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}

function popMsg(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>Template.jsp";
}

function popCfgDeleted(AlertMsg){
	alert(AlertMsg);
	document.location="<%=STATweb%>EditCfg.jsp?ReportName=<%=ReportName%>&ReportS_No=<%=ReportS_No%>";
}
</script>
</head>

<jsp:useBean id="MYdboBean" scope="page" class="itransport.stm.DboBean"></jsp:useBean>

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
	else if(Integer.parseInt(accLevel) > 2){*/	

	/*}
	else{	*/

		String sql="";
		
		// ********************* get Delete date ************************** //
		java.util.Calendar currcal = java.util.Calendar.getInstance();
		int currDay = currcal.get(currcal.DAY_OF_MONTH);
		int currMon = currcal.get(currcal.MONTH);
		int currYer = currcal.get(currcal.YEAR);
		currMon = currMon + 1;

		String tempday="";
		String tempmon="";
		String deldate="";
	
		if(currMon < 10)	tempmon="0";
		tempmon = tempmon.concat("" + currMon);

		if(currDay < 10)	tempday="0";
		tempday = tempday.concat("" + currDay);

		deldate = tempday;
		deldate = deldate.concat("/");
		deldate = deldate.concat("" + tempmon);
		deldate = deldate.concat("/");
		deldate = deldate.concat("" + currYer);
		/************************************************************************/
	
		// *********** delete seleected configuration file version in db ****** //
		try{
			sql = "delete dbo.TM_CONFIG_DATA where REPORTNAME='";
			sql = sql.concat(ReportName);
			sql = sql.concat("' AND VERSION=");
			sql = sql.concat(ReportVer);
			//out.println("sql:" + sql + "<br>");
			
			MYdboBean.setSQLQuery(sql);	
			MYdboBean.makeConnection();	
			if(MYdboBean.checkStatement()){											
		//		MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
		/**************************************************************************************/
		//out.println("Selected configuration file deleted! <br>");

		/************* Add deleted configuration file information into db *************/

		try{
			MYdboBean.makeConnection();
			sql = "insert into dbo.TM_CONFIG_DATA (REPORTNAME, VERSION, S_NO, UPDATE_DATE, DELETED_DATE) VALUES('";
			sql = sql.concat(ReportName);
			sql = sql.concat("',");
			sql = sql.concat(ReportVer);
			sql = sql.concat(","); 
			sql = sql.concat(ReportS_No);
			sql = sql.concat(",to_date('"); 
			sql = sql.concat(UpDate);
			sql = sql.concat("','DD/MM/YYYY'),to_date('"); 
			sql = sql.concat(deldate);
			sql = sql.concat("','DD/MM/YYYY'))");

			//out.println("sql:" + sql + "<br>");

			MYdboBean.setSQLQuery(sql);
			if(MYdboBean.checkStatement()){											
		//		MYdboBean.RunQuery();
				MYdboBean.RunUpdate();
			}
		}catch(Exception e){
			MYdboBean.takeDown();
			%>
				<script>popAlert('Access database error!!')</script>
			<%
		}
		MYdboBean.takeDown();
		/**************************************************************************************/
%>

<script>popCfgDeleted('Configuration File Deleted!!')</script>

</body>
</html>
