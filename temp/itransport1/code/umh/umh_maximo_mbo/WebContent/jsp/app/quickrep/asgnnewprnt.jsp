<!-- begin jsp\app\quickrep\asgnnewprnt.jsp. -->
<%--
*********************************************************************************************************
Name: asgnnewprnt.jsp

Assign new parent to a workorder.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Assign new Parent bean bean --%>
<psdi:usembosetbean scope="sacontext" id="asgparent" mboname="WORKORDER" classname="psdi.jsp.beans.MboSetBean" actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.quickrep.AsgnNewPrntHandler" />
<html>
<head>
      <title>MAXIMO - Quick Reporting - Assign To New Parent</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Assign To New Parent" />
<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="asgnnewprnt.jsp">

<%@ include file="../../common/lookup/searchbar.jsp" %>

			<psdi:table id="asgnnewprnt"
				mbosetid="asgparent"
				scope="sacontext"
				startrow="0"
				rowsperpage="20"
				tabletype="lookup"
				form="mainForm">

				<psdi:tablebody norowmsg="No work orders found." enablefilter="open">
					<psdi:columndefinition description="Work Order"  dataattribute="wonum" />
					<psdi:columndefinition description="Description"  dataattribute="description"  width="528"/>
					<psdi:columndefinition description="Location"  dataattribute="location"  />
					<psdi:columndefinition description="Equipment"  dataattribute="eqnum" />
					<psdi:columndefinition description="Status"  dataattribute="status" />
					<psdi:columndefinition description="Is Task?"  dataattribute="istask"  />
				</psdi:tablebody>
				<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm" >
				 	<psdi:button text="Cancel" name="cancelparent" />
				</psdi:grid>
			</psdi:table>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\quickrep\asgnnewprnt.jsp. -->
