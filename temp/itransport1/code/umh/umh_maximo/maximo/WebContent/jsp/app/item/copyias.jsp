<!-- begin jsp\app\item\copyias.jsp. -->
<%--
*********************************************************************************************************
Name: copyias.jsp


This page is used to  Duplicate Item Assembly Structures of an item. This is an action item in the Item app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<%-- copyias  bean --%>
<psdi:usembosetbean scope="sacontext" id="virtualset" parentmbo="rec" relationship="COPYIASDLG" actionset="true" />
<psdi:handlerequest classname="psdi.jsp.app.item.CopyIasHandler" />

<html>

<head>
<title>MAXIMO - Item Master -  Copy Item Assembly Structure</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Copy Item Assembly Structure" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="copyias.jsp">

<!-- Search Grid 1 -->
 	<psdi:grid id="grid1"  border="true" left="15" vspacing="-10">

		 <psdi:table id="virtualset1"
			  mbosetid="virtualset"
			  rowsperpage="16"
			  title = "Items"
			  form="mainForm">

			  <psdi:tablebody norowmsg="No data found." 	enablefilter="open">
				<psdi:columndefinition columntype="returnrow"  parameters="actions,row" returnvalues="{selectedrow}" image="../../images/lookup_select.gif" imagealttextkey="selectrecord" />
				<psdi:columndefinition description="Item" 		dataattribute="itemnum"/>
				<psdi:columndefinition description="Description" dataattribute="item.description"	sortable="false"	showfilterfield="true"/>
			  </psdi:tablebody>

		</psdi:table>
		<psdi:grid id="grid5" buttons="1" form="mainForm"  >
			<psdi:button text="Cancel" 	name="cancel" />
		</psdi:grid>

	</psdi:grid>


</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\item\copyias.jsp. -->