<!-- begin jsp\common\drilldown\locationsdrilldown.jsp -->

<%-- 
*********************************************************************************************************
Name: locationsdrilldown.jsp
		
This page displays Location drilldown tab.

Copyright 2001 MRO Software, inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
														 
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="locations_search" mboname="locations" classname="psdi.jsp.common.ResultSetBean" />
<psdi:drilldown id="locdrilldown" mboname="locations" keyattribute="location" />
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

<form name="mainForm" method="post" action="locationsdrilldown.jsp">
	<psdi:grid id="locdrilldowngrid" colwidths="400,400,183" form="mainForm" border="true" height="540" vspacing="-5">
	<%-- Begin - (Do Not remove) fields are used for frame to frame communication --%>
		<psdi:textinput type="hidden"  gridrow="1" name="DDlinenum"	  gridcol="3" mbosetid="locdrilldown"  mboattribute="linenum" />
		<psdi:textinput type="hidden"  gridrow="1" name="DDopened"	  gridcol="3" mbosetid="locdrilldown" mboattribute="opened" />
		<psdi:textinput type="hidden"  gridrow="1" name="DDscroll"	  gridcol="3" mbosetid="locdrilldown" mboattribute="scroll" />
		<psdi:textinput type="hidden"  gridrow="1" name="DDisnetwork" gridcol="3" mbosetid="locdrilldown" mboattribute="isnetwork"  onpropertychange="toggleImage('ISNETWORK', this.value); toggleButton('mainFormshowhierarchy_button', this.value);" />
		<psdi:textinput type="hidden"  gridrow="1" name="DDsysids"	  gridcol="3" mbosetid="locdrilldown" mboattribute="sysids"		onpropertychange="changeSystemValues(this.value)" />
		<psdi:textinput type="hidden"  gridrow="1" name="DDsystext"	  gridcol="3" mbosetid="locdrilldown" mboattribute="systext"    onpropertychange="changeSystemText(this.value)" />
	<%-- End - (Do Not remove) fields are used for frame to frame communication and back-end data transfer --%>
		<psdi:grid id="locdrilldowngrid1" colwidths="5,85,100,300,40,40,100,130,100" form="mainForm" rowheight="23" >
			<psdi:textinput label="Location:" 	gridrow="1" gridcol="3" title="Location"			  mbosetid="locdrilldown" 	mboattribute="locations.location"			readonly="true" />
			<psdi:textinput					  	gridrow="1" gridcol="4" title="Location Description"  mbosetid="locdrilldown" 	mboattribute="locations.description"		readonly="true" displaytype="DESCRIPTION"		lookup="longdesc" longdescreadonly="true" />
			<psdi:textinput label="Status:" 	gridrow="1" gridcol="7" title="Status"			      mbosetid="locdrilldown" 	mboattribute="locations.status"				readonly="true" size="13" />
<%--		<psdi:textinput label="Equipment:" 	gridrow="1" gridcol="9" title="Equipment"	  		  mbosetid="locdrilldown" 	mboattribute="ddeqcount"					readonly="true" size="12" />  --%>
			<psdi:textinput label="Equipment:" 	gridrow="2" gridcol="3" title="Equipment"		 	  mbosetid="locdrilldown" 	mboattribute="eqinloc"						readonly="true" />
			<psdi:textinput					  	gridrow="2" gridcol="4" title="Equipment Description" mbosetid="locdrilldown" 	mboattribute="EQUIPMENT_INLOC.description" 	readonly="true" displaytype="DESCRIPTION"		lookup="longdesc" longdescreadonly="true" />
			<psdi:textinput					  	gridrow="2" gridcol="6" 							  mbosetid="locdrilldown" 	mboattribute="eqmessage" 					readonly="true" displaytype="DESCRIPTION"		style="background-color:transparent; border:0px; font-weight:bold; color:#CC6600 " />
			<psdi:listbox 			gridrow="3"	gridcol="3"	label="System:" title="Change System" 	  mbosetid="locdrilldown"	mboattribute="systemid" textattribute="description" name="systemlist" width="130" variableprepend="systemlist" />
			<psdi:grid id="locdrilldowninfogrid1" colwidths="5,10,185" form="mainForm" top="124" left="20">
				<psdi:button text="Show Path to Top" 		name="showhierarchy" 	gridcol="1" gridrow="1" width="180" image="../../images/drill_showhier.gif" />
				<psdi:outputhtml 		gridrow="1" gridcol="3" text="<img src='../../images/ISNETWORK0.gif' id='ISNETWORK' style='position:relative;top:28;left:20;z-index:25' >" />
				<psdi:button text="View Work Orders & PMs" 	name="viewwopms" 		gridcol="1" gridrow="2" width="180"  />
			</psdi:grid>				
			<psdi:grid id="legendgrid1" colwidths="10,195" form="mainForm" left="16" top="200" border="true">
				<psdi:outputhtml  text="<span class='DrillLegend'>Highlight a location to view its details.</span><br>" gridcol="2" gridrow="1" />
				<psdi:outputhtml  text="<span class='DrillLegend'>Select <img src='../../images/drill_legend_plus.gif' style='vertical-align:middle'><span style='position:relative;left:4'>to show children.</span></span>" gridcol="2" gridrow="2" />
				<psdi:outputhtml  text="<span class='DrillLegend'>Select <img src='../../images/drill_legend_minus.gif' style='vertical-align:middle'><span style='position:relative;left:4'> to hide children.</span></span>" gridcol="2" gridrow="3" />
				<psdi:outputhtml  text="<span class='DrillLegend'>Select <img src='../../images/drill_legend_select.gif' style='vertical-align:middle'><span style='position:relative;left:4'> to return a location.</span></span>" gridcol="2" gridrow="4" />
			</psdi:grid>
		</psdi:grid>
		<psdi:drilldowntreeframe drilldownid="locdrilldown" htmlclass="drilldownTreeFrame" source="../../common/drilldown/locdrilldowntree.jsp"/>
		<psdi:outputhtml  text="<div class='drillStatus'><b>Displayed Fields &nbsp;&nbsp;</b><span id='drillStatus'></span></div>" gridcol="3" gridrow="3" />
		<psdi:grid id="buttongrid" colwidths="855,100,24" form="mainForm" top="516" left="2" style="background-color:#BCBCC0;height:22" > 
			<psdi:button text="Cancel" name="cancel" gridcol="1" gridrow="1" width="100" top="-20" />
		</psdi:grid>	

	</psdi:grid>
</form>

</body>
</html>


<%@ include file="../../common/system/footer.jsp" %>


  
<!-- end jsp\common\drilldown\locationsdrilldown.jsp -->