<!-- begin jsp\app\item\capitalized.jsp. -->
<%--
*********************************************************************************************************
Name: capitalized.jsp


This page is used to change the capitalized staus of an item. This is an action item in the Item app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<br>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

<head>
<title>MAXIMO - Item Master - Change Capitalized Status </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<br>
<br>

<form name="mainForm" method="post" action="capitalized.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1" left="16" vspacing="-19" height="170"  border="true">
 <br>

	<psdi:grid id="grid2" left="8"  border="true" height="100" colwidths="940" >


		<psdi:grid id="grid4" colwidths="150,150,122,80" vspacing="10" form="mainForm"   gridpadding="1">
			<psdi:textinput label="Item:" 		gridrow="1" gridcol="2" mboattribute="ITEMNUM"			mbosetid="rec"	menutype="item"/>
			<psdi:textinput				gridrow="1" gridcol="3"  		mboattribute="DESCRIPTION"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true" />
		</psdi:grid>

		<psdi:grid id="grid3" colwidths="150,120,125,110" form="mainForm"   gridpadding="1">

			<psdi:checkbox label="Capitalized?" 		gridrow="1" gridcol="2" 		mboattribute="CAPITALIZED"		mbosetid="rec"/>
			<psdi:textinput label="Control GL Account:" 	gridrow="2" gridcol="2" 	mboattribute="INVENTORY.CONTROLACC"	mbosetid="rec"	displaytype="GLACCOUNT" lookup="glnavigator" />
			<psdi:textinput  label="Capital GL Account:" 	gridrow="2" gridcol="4" 	mboattribute="SPAREPARTAUTOADD"		mbosetid="rec"	displaytype="GLACCOUNT" lookup="glnavigator" />
			<psdi:textinput label="Shrinkage GL Account:" 	gridrow="3" gridcol="2" 	mboattribute="INVENTORY.SHRINKAGEACC"	mbosetid="rec"	displaytype="GLACCOUNT" lookup="glnavigator" />
			<psdi:textinput label="Cost Adj GL Account:" 	gridrow="3" gridcol="4" 	mboattribute="MSDSNUM"			mbosetid="rec"	displaytype="GLACCOUNT" lookup="glnavigator" />


		</psdi:grid>

		<psdi:grid id="grid5" colwidths="150,80,175,110"  form="mainForm"  >
			<psdi:textinput  label="Memo:" 			gridrow="1" gridcol="2" 			mboattribute="INSPECTIONREQUIRED"	mbosetid="rec"	displaytype="DESCRIPTION"  />
		</psdi:grid>

		<psdi:grid id="grid6" buttons="2"  top="0" form="mainForm" colwidths="940">
			<psdi:button text="OK" 		name="ok" default="true" />
		 	<psdi:button text="Cancel" 	name="cancel" />
		</psdi:grid>
	</psdi:grid>



<br>
</psdi:grid>
</form>

</body>

</html>

<!-- end jsp\app\item\capitalized.jsp. -->