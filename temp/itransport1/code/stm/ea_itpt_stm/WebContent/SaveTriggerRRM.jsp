<html>

<head>
<meta http-equiv="Content-Language" content="en-us">
<meta http-equiv="Content-Type" content="text/html; charset=windows-1252">
<meta name="GENERATOR" content="Microsoft FrontPage 4.0">
<meta name="ProgId" content="FrontPage.Editor.Document">
<title>Traffic Management - Save ERP Trigger Repoprt Route Mapping Configuration Page</title>
</head>
<%@ page language="java" import="java.sql.*,TrafManage.*" %>
<jsp:useBean id="smDboBean" scope="page" class="TrafManage.smDboBean"></jsp:useBean>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);

}
</script>

<body bgcolor="#CCCCFF">

<%
	String sql = "";
	String strtbl="";
	String subtbl="";
	String sel = request.getParameter("Sel");
	String AyeTbl= request.getParameter("AyeTbl");
	String CteTbl_1= request.getParameter("CteTbl_1");
	String CteTbl_2= request.getParameter("CteTbl_2");
	String CteTbl_3= request.getParameter("CteTbl_3");
	String PIETb1= request.getParameter("PIETb1");
	String AdamTbl= request.getParameter("AdamTbl");
	String EcpTbl_1= request.getParameter("EcpTbl_1");
	String EcpTbl_2= request.getParameter("EcpTbl_2");
	String EcpTbl_3= request.getParameter("EcpTbl_3");
	String KallangTbl= request.getParameter("KallangTbl");
	String ThomsonTbl= request.getParameter("ThomsonTbl");
	String BendemeerTbl= request.getParameter("BendemeerTbl");
	String CBDwday= request.getParameter("CBDwday");
	String CBDsday= request.getParameter("CBDsday");
	int	i;

	if((CteTbl_1.equals(CteTbl_2))||(CteTbl_2.equals(CteTbl_3))||(CteTbl_1.equals(CteTbl_3))||
		(EcpTbl_1.equals(EcpTbl_2))||(EcpTbl_2.equals(EcpTbl_3))||(EcpTbl_1.equals(EcpTbl_3))){
	%>
		<script>popAlert('Invalid route mapping')</script>
		<meta http-equiv=refresh content=1;url="RepRouteMapList.jsp">
	<%
	}
	else{
		for(i=1; i<11; i++){
			if(i==1){
				strtbl = AyeTbl;		
				subtbl="AYE";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==2){
				strtbl = CteTbl_1;		
				subtbl="CTE";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
				sql = sql.concat("', ROUTE2='");
				sql = sql.concat(CteTbl_2);
				sql = sql.concat("', ROUTE3='");
				sql = sql.concat(CteTbl_3);
			}
			else if(i==3){
				strtbl = PIETb1;		
				subtbl="PIE(KALLANG)";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==4){
				strtbl = AdamTbl;		
				subtbl="PIE(ADAM ROAD)";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==5){
				strtbl = EcpTbl_1;		
				subtbl="ECP";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
				sql = sql.concat("', ROUTE2='");
				sql = sql.concat(EcpTbl_2);
				sql = sql.concat("', ROUTE3='");
				sql = sql.concat(EcpTbl_3);
			}
			else if(i==6){
				strtbl = KallangTbl;	
				subtbl="KALLANG ROAD";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==7){
				strtbl = ThomsonTbl;	
				subtbl="THOMSON ROAD";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==8){
				strtbl = BendemeerTbl;	
				subtbl="BENDEMEER ROAD";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==9){
				strtbl = CBDwday;		
				subtbl="CBD ON WEEKDAYS";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			else if(i==10){
				strtbl = CBDsday;		
				subtbl="CBD ON SATURDAYS";
				sql = "update dbo.REPORT_ROUTE_MAPPING set ROUTE1='";
				sql = sql.concat(strtbl);
			}
			
			sql = sql.concat("' where REPORT='ERP TRIGGER' AND SUB_TABLE='");
			sql = sql.concat(subtbl);
			sql = sql.concat("'");
			smDboBean.setmyPhaseSQLQuery(sql);
			smDboBean.makeConnection();
			smDboBean.getPhase();
			smDboBean.takeDown();
		}//for
		%><script>popAlert('Report Route Mapping Completed')</script>
		<%
			response.sendRedirect("RepRouteMapList.jsp");
		
	}//else

	
%>

</body>

</html>
