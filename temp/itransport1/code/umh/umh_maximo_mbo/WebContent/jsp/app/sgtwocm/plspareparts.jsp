<!-- begin jsp\app\sgtwocm\plspareparts.jsp. -->
<%--
*********************************************************************************************************
Name: plspareparts.jsp

Select Equipment Spare Parts -- called from the Plans tab

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

 <%@ include file="../../common/system/header.jsp" %>


<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext" 	id="spareparts" 	mboname="SPAREPART" 	   classname="psdi.jsp.beans.MboSetBean" actionset="true"/>


<psdi:handlerequest classname="psdi.jsp.common.spareparts.SparePartsHandler" />
<psdi:handlerequest classname="psdi.jsp.app.wotrack.SparePartsHandlerWOPlans" />


<html>

<head>
<title>MAXIMO - Select Equipment Spare Parts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>

<psdi:dialogtitle title="Select Equipment Spare Parts" />

<%@ include file="../../common/system/menubar.jsp" %>

<%@ include file="../../common/spareparts/spareparts.jsp" %>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\sgtwocm\plspareparts.jsp. -->