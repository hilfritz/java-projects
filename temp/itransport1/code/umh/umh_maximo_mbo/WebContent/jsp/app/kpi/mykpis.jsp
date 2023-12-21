<!-- begin jsp\app\kpi\mykpis.jsp.   -->
<%--
*********************************************************************************************************
Name: myKPIs.jsp

Allows user to select which KPIs will appear on their start center

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:dialogtitle title="Select KPIs" />

<%@ include file="../../common/system/menubar.jsp" %>

<psdi:usembosetbean id="mykpi" mboname="KPI"   classname="psdi.jsp.beans.MboSetBean"/>
<psdi:handlerequest classname="psdi.jsp.app.kpi.MyKPIsHandler" />

<html>

  <head>
  <title>MAXIMO - KPI - My KPIs</title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

  <body>

 
<form name="mainForm" method="post" action="mykpis.jsp">

		<psdi:table id="kpitable"
			mbosetid="mykpi"
			scope="sacontext"
			rowsperpage="200"
			vspacing="-10"
			tabletype="multiselect"
			form="mainForm">

			<psdi:tablebody norowmsg="No KPIs."	enablefilter="true"	pageselectall="true">
					<psdi:columndefinition description="KPI" dataattribute="kpiname" sortable="true" />
					<psdi:columndefinition description="Description" dataattribute="description" sortable="true" />
					<psdi:columndefinition description="Public" dataattribute="ispublic" sortable="true" />
			</psdi:tablebody>

			<psdi:grid id="grid5" buttons="2" form="mainForm"   >
				<psdi:button text="OK" 				name="ok"  />
				<psdi:button text="Cancel"			name="cancel" />
			</psdi:grid>
		</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\kpi\mykpis.jsp.   -->