<!-- begin jsp\app\inventor\additemtostoreroom.jsp. -->
<%-- 
*********************************************************************************************************
Name: adjustaveragecost.jsp
		

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>


<html>

<head>
	<title>Inventory -  Add Item To Storeroom</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
  
		   
<%-- Menu Bar --%>
<psdi:dialogtitle title="Add Item To Storeroom" /> 

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="additemtostoreroom.jsp">       
<psdi:grid id="grid1" left="14" border="true" height="130" colwidths="800">
	<psdi:grid id="grid2" colwidths="390,400" title="Add Item to Storeroom" titlealign="center" gridpadding="1" form="mainForm" left="14">
		<psdi:textinput label="Storeroom:"								gridrow="1" gridcol="2"	mboattribute="tostoreloc"		   title="Storeroom Location"				mbosetid="rec"	displaytype="DEFAULT"		lookup="valuelist"/>	

		<psdi:textinput label="Default Bin:"							gridrow="2" gridcol="2"	mboattribute="binnum"			   title="Default Bin"	 					mbosetid="rec"	displaytype="DEFAULT"		/>	
		<psdi:textinput label="Copy From Existing Storeroom:"			gridrow="3" gridcol="2"	mboattribute="fromstoreloc"		   title="Copy From Existing Storeroom"		mbosetid="rec"	displaytype="DEFAULT"		/>	
	</psdi:grid>
	
	<psdi:grid id="grid3" buttons="2" form="mainForm2" left="0" top="20" colwidths="975" > 
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
	
</psdi:grid>




</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>						

<!-- end jsp\app\inventor\additemtostoreroom.jsp. -->