<!-- begin jsp\app\sgtpm\setlastmr.jsp.   -->
<%--
*********************************************************************************************************
Name: setlastmr.jsp

Preventitive Maintenance Set Last Meter Reading page.
This page is used to

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


 <!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.pm.SetLastMRHandler" />

<html>

<head>
<title>MAXIMO - Preventitive Maintenance - Set Reading At Last WO</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Set Reading At Last WO"/>
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
      <table width="100%" align="center">
            <tr>
                  <td width="3%" valign="top">
                  <IMG border="0" SRC="../../images/icon_details.gif">
                  </td>
                  <td class="help" >
                  Enter a new value for Reading at last Work Order either to establish a starting point for a new PM on an existing piece of equipment or reset the schedule on a PM.
                  </td>
            </tr>
      </table>
</psdi:helpgrid>
<form name="mainForm" method="post" action="setlastmr.jsp">

<psdi:grid id="grid1" colwidths="980" form="mainForm" left="15"	border="true" vspacing="-10">

	<psdi:grid id="grid2" colwidths="300,73,10,100" left="2" >
		<psdi:label text="Meter 1"	gridid="grid2" gridrow="1" gridcol="1"  style="bold"/>
		<psdi:label text="Meter 2"	gridid="grid2" gridrow="1" gridcol="3"  style="bold" align="right" />
	</psdi:grid>

	<psdi:grid id="grid3" colwidths="200,120,10,100" form="mainForm" left="42" gridpadding="10">
		<psdi:textinput label="Current Value:" 		gridrow="1" gridcol="2" mbosetid="rec"	mboattribute="lastmeterreading"/>
		<psdi:textinput label="" 				gridrow="1" gridcol="4" mbosetid="rec"	mboattribute="lastmeterreading2"	readonly="true"/>
		<psdi:label text="New Value:" gridrow="2" gridcol="1"/>
            <psdi:outputhtml gridrow="2" gridcol="2" text="<input type='text' size='10' name='meter' style='position:absolute;top=6;left:0' onfocus='setFocusStyle();' onblur='clearFocusStyle();' >"/>
            <psdi:outputhtml gridrow="2" gridcol="4" text="<input type='text' size='10' name='meter2' style='position:absolute;top=6;left:0'  onfocus='setFocusStyle();' onblur='clearFocusStyle();' >"/>
	</psdi:grid>

	<psdi:grid id="grid5" buttons="2" form="mainForm"	>
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

 <!-- end jsp\app\sgtpm\setlastmr.jsp.   -->