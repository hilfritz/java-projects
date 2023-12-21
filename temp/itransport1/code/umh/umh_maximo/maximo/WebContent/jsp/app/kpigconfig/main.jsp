<!-- begin jsp\app\kpigconfig\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Main page for configuring the KPI Graph Portlet

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.kpigconfig.*,psdi.jsp.app.scconfig.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="KPIGCONFIG" actionclass="psdi.jsp.app.kpigconfig.Actions"/>
<psdi:usembosetbean scope="sacontext" id="scconfigid" mboname="SCCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutall" parentmbo="scconfigid" mboname="LAYOUT" relationship = "LAYOUTALL" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="kpigraph" parentmbo="layoutall" mboname="KPIGCONFIG"  relationship = "KPIGRAPHCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="kpi" mboname="KPIMAIN"  classname="psdi.jsp.beans.MboSetBean"/>

<html>

  <head>
  <title>MAXIMO - KPI Graph Setup </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>
 

 
  <%@ include file="../../common/system/scnavbar.jsp" %>  
 	  
<psdi:handlerequest classname="psdi.jsp.common.SCNavbarHandler"/>
<psdi:handlerequest classname="psdi.jsp.app.kpigconfig.KPIGraphConfigHandler"/>

	<body>

	   
	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  
		
		<!--Main FAConfig Section-->  			
 		 <psdi:grid id="grid1" colwidths="75,150,100,150,125,125,255" left="15" height="45" border="true" form="mainForm">
			 <psdi:textinput label="Portlet:" title="Portlet" gridrow="1" gridcol="2"	mboattribute="portlet.description"	readonly="true" mbosetid="layoutall" size="20"/>
 			 <psdi:textinput label="Display As:" title="Display As:" gridrow="1" gridcol="4"	mboattribute="description"	mbosetid="layoutall" size="20"/>
 		</psdi:grid>
		
 		<psdi:grid id="grid1" colwidths="980" vspacing="20" left="15" border="true" form="mainForm">		
 		<BR>
			<psdi:table id="allkpis"				
				mbosetid="kpi"				
				rowsperpage = "50"
				tabletype="multiselect"
				form="mainForm"
				width="950"
				left="13">

				<psdi:tablebody norowmsg="No KPIs defined." enablefilter="true">
			   		<psdi:columndefinition description="KPI" width="20%" 	dataattribute="kpiname"	 />
			   		<psdi:columndefinition description="Description" width="60%"	dataattribute="description"	/>
			   		<psdi:columndefinition description="Format" width="20%"	dataattribute="format" />
				</psdi:tablebody>
			
				<psdi:grid id="btns1" buttons="2" form="mainForm">
					<psdi:button text="OK" name="ok" default="true" />
				 	<psdi:button text="Cancel" name="cancel" />
				</psdi:grid>
			</psdi:table>
			<BR>				
 		</psdi:grid>			
		
	  </form>
	</body>	
</html>


<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\kpigconfig\main.jsp  -->	
