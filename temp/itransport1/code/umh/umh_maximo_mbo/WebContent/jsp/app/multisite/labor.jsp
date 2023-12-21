<!-- begin jsp\app\multisite\labor.jsp. -->
<%--
*********************************************************************************************************
Name: labor.jsp

Page to display laboroptions  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--   maxvars bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="MAXVARINPUT"   actionset="true" />
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />


<html>
<head>
<title>MAXIMO - Multisite Setup - Labor Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Labor Options" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="labor.jsp">

	<psdi:grid id="grid1"  border="true"  vspacing="-10">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3" 		mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>
  		<BR>
		<psdi:grid id="grid3" colwidths="310,150,310,190" border="true" form="mainForm">
			<psdi:checkbox label="Auto Approve Inside Labor Actuals?" 	gridrow="1" gridcol="2"  mboattribute="LR_APPR_IN_LABOR" 	mbosetid="virtualset"/>
			<psdi:checkbox label="Auto Approve Outside Labor Actuals?" 	gridrow="1" gridcol="4"  mboattribute="LR_APPR_OUT_LABOR" 	mbosetid="virtualset"/>
			<psdi:checkbox label="Require PO to Approve Outside Labor?" 		gridrow="2" gridcol="2"  mboattribute="LR_PO_OUTLAB_RQRD" 	mbosetid="virtualset"/>
		</psdi:grid>
		<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Labor Options have been saved." />
			<psdi:button text="Cancel" name="cancel"   />
		</psdi:grid>

	</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\labor.jsp. -->
