<!-- begin jsp/app/buyer/sparepartsissue.jsp. -->
<%--
*********************************************************************************************************
Name: sparepart.jsp

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

 <%@ include file="../../common/system/header.jsp" %>

<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext" 	id="spareparts" 	mboname="SPAREPART" 	  relationship="SPAREPART_AVAILTOADD" 	classname="psdi.jsp.beans.MboSetBean"	actionset="true" />

<psdi:handlerequest classname="psdi.jsp.common.spareparts.SparePartsHandler" />
<psdi:handlerequest classname="psdi.jsp.app.buyer.SelectSparePartsHandler" />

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


<!-- end jsp/app/buyer/sparepartsissue.jsp. -->
