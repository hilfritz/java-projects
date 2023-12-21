<!-- begin jsp\app\item\selectstoreroom.jsp. -->
<%--
*********************************************************************************************************
Name: selectstoreroom.jsp


This page is used to  Select a  storeroom. This is an action item in the Item app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="additems" mboname="LOCATIONS"   classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:usembosetbean id="newinventory" mboname="INVENTORY"   classname="psdi.jsp.beans.MboSetBean" actionset="true"/>
<psdi:handlerequest classname="psdi.jsp.app.item.SelectStoreroomHandler" />

<psdi:dialogtitle title="Add Item to Storeroom" />

<%@ include file="../../common/system/menubar.jsp" %>


<html>

<head>
<title>MAXIMO - Item Master - Add Item to Storeroom </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<form name="mainForm" method="post" action="selectstoreroom.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid3"  border="true" colwidths="100,200,100,580" form="mainForm" gridpadding="20" left="15" vspacing="-10">
    <psdi:textinput label="Storeroom:"		gridrow="1" gridcol="2" 		mbosetid="additems" mboattribute="addToStoreLoc"	   menutype="normal"	applink="storeroom"	lookup="locations"   defaultfocus="true"/>
    <psdi:textinput label="Description:"		gridrow="1" gridcol="4" 	mbosetid="additems" mboattribute="LOCATIONS_ADDTOSTORE.DESCRIPTION"	displaytype="DESCRIPTION" 	lookup="longdesc" readonly="true" longdescreadonly="true"/>
    <psdi:grid id="grid5" buttons="2" top="40" left="0" form="mainForm" >
          <psdi:button text="OK" 	name="ok" default="true" />
          <psdi:button text="Cancel" 	name="cancel" />
    </psdi:grid>
</psdi:grid>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\item\selectstoreroom.jsp. -->