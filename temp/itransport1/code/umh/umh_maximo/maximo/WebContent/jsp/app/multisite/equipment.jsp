<!-- begin jsp\app\multisite\equipment.jsp. -->
<%--
*********************************************************************************************************
Name: equipment.jsp

Page to display equipmentoptions  for the multisite setup.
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
<title>MAXIMO - Multisite Setup - Equipment Options</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Equipment Options" />

<%@ include file="../../common/system/menubar.jsp" %>

	<form name="mainForm" method="post" action="equipment.jsp">
		<psdi:grid id="grid1"  border="true"  vspacing="-10">

			<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		border="true" >
				<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
				<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
  			</psdi:grid>

			<psdi:grid id="grid4"  vspacing="10"  border="true" form="mainForm" height="120">

				<psdi:radiobuttongroup colwidths="400" left="15" id="recordequipmenthistory" title="Record Equipment History" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="EQHIST_ON_WOSTATUS" >
					<psdi:radiobutton 	gridrow="1" gridcol="1" value="COMPLETE"	text="On Change of Status to Complete"/>
					<psdi:radiobutton 	gridrow="2" gridcol="1" value="CLOSE" 		text="On Change of Status to Close"/>
				</psdi:radiobuttongroup>

				<psdi:grid id="grid5" form="mainForm"   colwidths="310,184" left="450"   border = "true" top="13" height="89">
					<psdi:textinput label="Default Meter Reading Weight Factor%:" 		gridrow="2" gridcol="2"  	mboattribute="EQMETERWEIGHTPRCNT" 	 mbosetid="virtualset"/>
				</psdi:grid>

			</psdi:grid>
                  <br>
			<psdi:grid id="okbuttongrid"  buttons="2" form="mainForm">
				<psdi:button text="OK" name="ok"  default="true" clickmessage="Equipment Options have been saved."/>
				<psdi:button text="Cancel" name="cancel"   />
			</psdi:grid>
		</psdi:grid>
	</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\equipment.jsp. -->
