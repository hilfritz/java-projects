<!-- begin jsp\app\location\history.jsp.   -->
<%--
*********************************************************************************************************
Name: history.jsp

Location History Form.


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>

<head>
<title>MAXIMO - Locations - History</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="history.jsp?delayedValidation=mainForm">
	<!--Main Location Section-->

	<psdi:grid id="grid1" colwidths="102,100,778" form="mainForm" border="true" left="15" vspacing="-10">
			<psdi:textinput label="Location:"		gridrow="1" gridcol="2"		title="Location"					mboattribute="location"		mbosetid="rec"	displaytype="DEFAULT"/>
			<psdi:textinput 						gridrow="1" gridcol="3"		title="Location Description"		mboattribute="description"	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
	</psdi:grid>

      <psdi:table id="history_table"
            mbosetid="history"
            mboname="EQTRANS"
            parentmbo="rec"
            relationship="EQTRANS"
            orderby="eqnum"
            rowsperpage="20"
            form="mainForm"
            title="Equipment">

          <psdi:tablebody norowmsg="No history records found."	enablefilter="true">
                    <psdi:columndefinition description="Equipment" 					dataattribute="eqnum" width="100"/>
                    <psdi:columndefinition description="Description" 				dataattribute="equipment.description" sortable="false"	showfilterfield="true"	width="320"/>
                    <psdi:columndefinition description="Date Moved" 			 	dataattribute="DATEMOVED" width="100"/>
                    <psdi:columndefinition description="Moved From Location" 		dataattribute="FROMLOC" width="175"/>
                    <psdi:columndefinition description="Moved To Location"			dataattribute="TOLOC" width="150"/>
                    <psdi:columndefinition description="From Parent" 				dataattribute="FROMPARENT" width="100"/>
                    <psdi:columndefinition description="To Parent" 					dataattribute="TOPARENT" width="100"/>
          </psdi:tablebody>

      </psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\location\history.jsp  -->

