<!-- begin jsp\app\equipmnt\resetmeterread.jsp.   -->
<%--
*********************************************************************************************************
Name: resetmeterread.jsp

View Equipment Move History.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.ResetMeterRead" />


<html>

<head>
<title>MAXIMO - Equipment - Reset Meter Readings</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Reset Meter Readings" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="resetmeterread.jsp">

<psdi:grid id="grid2" colwidths="980" form="mainForm" border="true" title="Reset Meter Readings?" titlealign="center" left="15" vspacing="-10">
	<psdi:grid id="grid3" buttons="2" form="mainForm" left="0"  colwidths="980" top="-20">
		<psdi:button text="OK" name="ok" clickmessage="Meter Readings have been Reset."	default="true" />
	 	<psdi:button text="Cancel" name="cancel"/>
      </psdi:grid>
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\equipmnt\resetmeterread.jsp.   -->