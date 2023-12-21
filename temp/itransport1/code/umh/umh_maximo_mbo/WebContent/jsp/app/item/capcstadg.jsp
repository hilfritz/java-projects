<!-- begin jsp\app\item\capitalized.jsp. -->
<%--
*********************************************************************************************************
Name: capcstadg.jsp


This page is used to change the capitalized staus of an item. This is an action item in the Item app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%-- changecapstatus  bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="CHANGECAPSTATUS" actionset="true" />
<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Item Master - Change Capitalized Status </title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Change Capitalized Status" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="capcstadg.jsp">


        <psdi:grid id="90"  vspacing="0" height="100" colwidths="400,580" border="true" form="mainForm" left="15" vspacing="-10">
              <psdi:checkbox   label="Current Capitalized Status:" 	gridrow="1" gridcol="2" 	mboattribute="currentstatus"		mbosetid="virtualset" />
              <psdi:textinput  label="Capital GL Account:" 		gridrow="2" gridcol="2" 		mboattribute="capitalacc"	mbosetid="virtualset"	displaytype="GLACCOUNT" lookup="glnavigator" />
              <psdi:textinput  label="Memo:" 					gridrow="3" gridcol="2" 			mboattribute="memo"	mbosetid="virtualset"	displaytype="DESCRIPTION"  />
              <psdi:grid id="grid5" buttons="2" buttonwidth="80,80" form="mainForm"  top="70">
                  <psdi:button text="OK" 		name="ok" default="true"  clickmessage="Capitalized Status has been changed"/>
                  <psdi:button text="Cancel" 	name="cancel"/>
              </psdi:grid>
        </psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\item\capcstadg.jsp. -->