<!-- begin jsp\app\multisite\autonumber.jsp. -->
<%--
*********************************************************************************************************
Name: autonumber.jsp

Page to display autonumber  option  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<%--  Autokey bean --%>
<psdi:usembosetbean scope="sacontext" id="autokeyfororg" mboname="AUTOKEY" parentmbo="rec" relationship="AUTOKEY" actionset="true" />

<psdi:usembosetbean scope="sacontext" id="autokeyforsite" mboname="AUTOKEY" parentmbo="site" relationship="AUTOKEY"  />

<%-- Handler --%>
<psdi:handlerequest classname="psdi.jsp.app.multisite.AutoNumberHandler" />

<html>
<head>
<title>MAXIMO - Multisite Setup - Autonumber Setup</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Autonumber Setup" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>	
<psdi:tabgroup id="autonumber" tabcount="2" type="table" param="tabletab" left="15">
	   <psdi:tab
		default="true"
		tabid="organizationlevel"
		text="Organization Level"
		href="autonumber.jsp?tabletab=organizationlevel" />

	<psdi:tab
		tabid="sitelevel"
		text="Site Level"
		href="autonumber.jsp?tabletab=sitelevel" />

</psdi:tabgroup>

<psdi:tabbody tabgroup="autonumber" tabid="organizationlevel" include="organizationlevel.jsp"/>
<psdi:tabbody tabgroup="autonumber" tabid="sitelevel" include="sitelevel.jsp" />
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\multisite\autonumber.jsp. -->
