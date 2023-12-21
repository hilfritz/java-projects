<!-- begin jsp\app\multisite\drilldown.jsp. -->
<%--
*********************************************************************************************************
Name: equipment.jsp

Page to display drilldown options  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%--   maxvars bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUT" actionset="true" />
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />
<html>
<head>
<title>MAXIMO - Multisite Setup - Drilldown Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Drilldown Options" />

<%@ include file="../../common/system/menubar.jsp" %>

	<form name="mainForm" method="post" action="drilldown.jsp">
		<psdi:grid id="grid1"  border="true"  vspacing="-10">

			<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		border="true" >
				<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
				<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  			</psdi:grid>
  			<br>
			<psdi:radiobuttongroup colwidths="960"  id="equipmentdrilldown"   title="Top Level Equipment on Equipment tab" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="EQDRILLDOWNTOP" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="LOCATION"	     text="Top Level Starts at Top Level Location (Start at Top Location in Primary System)"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="EQUIPMENT" 		text="Top Level Starts at Top Level Equipment (Show All Equipment without Parent)"/>
			</psdi:radiobuttongroup>

			<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm"  >
				<psdi:button text="OK" name="ok"  default="true" clickmessage="Drilldown Options have been saved."/>
				<psdi:button text="Cancel" name="cancel"   />
			</psdi:grid>
		</psdi:grid>
	</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\drilldown.jsp. -->
