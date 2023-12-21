<!-- begin jsp\common\drilldown\equipmentdrilldown.jsp -->

<%-- 
*********************************************************************************************************
Name: equipmentdrilldown.jsp
		
This page displays Equipment drilldown tab.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="equipment_search" mboname="equipment" classname="psdi.jsp.common.ResultSetBean" />
<psdi:drilldown id="eqdrilldown" mboname="equipment" keyattribute="eqnum" orderby="eqnum" />
<psdi:handlerequest classname="psdi.jsp.common.drilldown.DrilldownPageHandler" />


<html>
<head>
	<title>MAXIMO Drilldown</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Drilldown" />
<%@ include file="../../common/system/menubar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="equipmentdrilldown.jsp">
	<psdi:grid id="eqdrilldowngrid" colwidths="400,400,183" form="mainForm" border="true" height="540" vspacing="-5">
		<!-- Begin - (Do Not remove) fields are used for frame to frame communication -->
			<psdi:textinput type="hidden" name="DDlinenum" gridrow="1" gridcol="3" mbosetid="eqdrilldown" mboattribute="linenum" />
			<psdi:textinput type="hidden" name="DDopened"  gridrow="1" gridcol="3" mbosetid="eqdrilldown" mboattribute="opened"  />
			<psdi:textinput type="hidden" name="DDscroll"  gridrow="1" gridcol="3" mbosetid="eqdrilldown" mboattribute="scroll"  />
		<!-- End - (Do Not remove) fields are used for frame to frame communication -->
		<psdi:grid id="eqdrilldowngrid1" colwidths="5,100,100,300,50,30,100,100,60,80" form="mainForm" >
			<psdi:textinput label="Equipment:" 		gridrow="1" gridcol="3" 	title="Equipment"			  	mbosetid="eqdrilldown" mboattribute="equipment.eqnum"			readonly="true" />
			<psdi:textinput					  		gridrow="1" gridcol="4"  	title="Equipment Description" 	mbosetid="eqdrilldown" mboattribute="equipment.description" 	readonly="true" displaytype="DESCRIPTION"		lookup="longdesc" longdescreadonly="true" />
			<psdi:checkbox 	label="Up?" 			gridrow="1" gridcol="6" 	title="Equipment Up?"		  	mbosetid="eqdrilldown" mboattribute="equipment.isrunning"		readonly="true" />
			<psdi:textinput label="Failure Class:" 	gridrow="1" gridcol="8" 	title="Failure Class"			mbosetid="eqdrilldown" mboattribute="equipment.failurecode"		readonly="true" />
			<psdi:textinput label="Location:" 		gridrow="2" gridcol="3" 	title="Location"		 		mbosetid="eqdrilldown" mboattribute="equipment.location"		readonly="true" />
			<psdi:textinput					  		gridrow="2" gridcol="4"  	title="Location Description" 	mbosetid="eqdrilldown" mboattribute="equipment.location.description" 	readonly="true" displaytype="DESCRIPTION"		lookup="longdesc" longdescreadonly="true" />
			<psdi:textinput label="Item:" 			gridrow="3" gridcol="3" 	title="Item"		 			mbosetid="eqdrilldown" mboattribute="equipment.itemnum"			readonly="true" />
			<psdi:textinput label="Warranty Date:" 	gridrow="4" gridcol="3" 	title="Warranty Date"			mbosetid="eqdrilldown" mboattribute="equipment.warrantyexpdate"	readonly="true" displaytype="date" />

			<psdi:grid id="eqdrilldowngrid2" colwidths="5,10,185" form="mainForm" top="124" left="20">
				<psdi:button text="Show Path to Top" 		name="showhierarchy" 	gridcol="1" gridrow="1"   width="180" image="../../images/drill_showhier.gif"/>
				<psdi:button text="View Work Orders & PMs" 	name="viewwopms" 		gridcol="1" gridrow="2" width="180" />
			</psdi:grid>			
			<psdi:grid id="legendgrid1" colwidths="10,200" form="mainForm" left="14" top="200" border="true">
				<psdi:outputhtml  text="<span class='DrillLegend'>Highlight an equipment to view its details.</span><br>" gridcol="2" gridrow="1" />
				<psdi:outputhtml  text="<span class='DrillLegend'>Select <img src='../../images/drill_legend_plus.gif' style='vertical-align:middle'><span style='position:relative;left:4'>to show children.</span></span>" gridcol="2" gridrow="2" />
				<psdi:outputhtml  text="<span class='DrillLegend'>Select <img src='../../images/drill_legend_minus.gif' style='vertical-align:middle'><span style='position:relative;left:4'> to hide children.</span></span>" gridcol="2" gridrow="3" />
				<psdi:outputhtml  text="<span class='DrillLegend'>Select <img src='../../images/drill_legend_select.gif' style='vertical-align:middle'><span style='position:relative;left:4'> to return an equipment.</span></span>" gridcol="2" gridrow="4" />
			</psdi:grid>				
		</psdi:grid>

		<psdi:drilldowntreeframe drilldownid="eqdrilldown" htmlclass="drilldownTreeFrame" source="../../common/drilldown/eqdrilldowntree.jsp"/>
		<psdi:outputhtml  text="<div class='drillStatus'><b>Displayed Fields &nbsp;&nbsp;</b><span id='drillStatus'></span></div>" gridcol="3" gridrow="3" />
		<psdi:grid id="buttongrid" colwidths="855,100,24" form="mainForm" top="516" left="2" style="background-color:#C0C0C0;height:22" > 
			<psdi:button text="Cancel" name="cancel" gridcol="1" gridrow="1" width="100" top="-20" />
		</psdi:grid>

	</psdi:grid>
</form>

</body>

</html>


<%@ include file="../../common/system/footer.jsp" %>


  
<!-- end jsp\common\drilldown\equipmentdrilldown.jsp -->