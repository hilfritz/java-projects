<!-- begin jsp\app\inventor\changecapitilizedstatus.jsp. -->
<%-- 
*********************************************************************************************************
Name: changecapitilizedstatus.jsp
		

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="virtualitems" 	relationship="ChangeCapStatus" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.ViewOrSelectPageHandler" />


<html>

<head>
	<title>Inventory -  Change Capitilized Status</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
  
		   
<%-- Menu Bar --%>
<psdi:dialogtitle title="Change Capitilized Status" /> 

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="changecapitilizedstatus.jsp">       
<psdi:grid id="grid1" left="14" border="true" height="130" colwidths="800">
	<psdi:grid id="grid2" colwidths="382,101,101,200" title="Change Capitilized Status" titlealign="center" gridpadding="1" form="mainForm" left="14">
		<psdi:checkbox	label="Capitilized?" 			gridrow="1" gridcol="2"	mboattribute="capitilized" 	   title="Capitilized"			mbosetid="virtualset"  />

		<psdi:textinput label="Control GL Account:"  	gridrow="2" gridcol="2"	mboattribute="controlacc"  	   title="Control GL Account"	mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />	

		<psdi:textinput label="Shrinkage Account:" 		gridrow="3" gridcol="2"	mboattribute="shrinkageacc"    title="Shrinkage Account"	mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator"  />	
	</psdi:grid>
	
	<psdi:grid id="grid3" buttons="2" form="mainForm" left="0" top="20" colwidths="975" > 
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>
	
</psdi:grid>




</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>						

<!-- end jsp\app\inventor\changecapitilizedstatus.jsp. -->