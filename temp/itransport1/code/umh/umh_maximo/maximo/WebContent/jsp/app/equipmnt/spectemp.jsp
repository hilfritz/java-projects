<!-- begin jsp\app\item\spectemp.jsp. -->
<%--
*********************************************************************************************************
Name: spectemp.jsp


This page is used to  Associate Specification Template of an item. This is an action item in the Item app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%-- spectemp  bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="LINKCLASSSPEC" actionset="true" />
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Equipment -  Associate Specification Template </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Associate Specification Template" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="spectemp.jsp">

            <psdi:grid id="90" left="8"  colwidths="150,110,720"  form="mainForm"	border="true"  left="15" vspacing="-10">
                  <psdi:textinput label="Classification:" 	gridrow="1" gridcol="2" 	mboattribute="l1classificationid"		mbosetid="virtualset" lookup="assetclass"/>
                  <psdi:textinput title="Classification Description:" 		gridrow="1" gridcol="3" 	mboattribute="l1description"			mbosetid="virtualset"	displaytype="DESCRIPTION"  />
                  <psdi:textinput label="Subclassification:" 	gridrow="2" gridcol="2" 	mboattribute="l2classificationid"		mbosetid="virtualset" lookup="assetclass"/>
                  <psdi:textinput title="Subclassification Description:" 	gridrow="2" gridcol="3" 	mboattribute="l2description"			mbosetid="virtualset"	displaytype="DESCRIPTION"  />

                  <psdi:grid id="grid5" buttons="2"  top="50" form="mainForm" >
                        <psdi:button text="OK" 		name="ok" 	clickmessage="Specification Template Associated."	default="true" />
                        <psdi:button text="Cancel" 	name="cancel" />
                  </psdi:grid>
            </psdi:grid>

</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\item\spectemp.jsp. -->