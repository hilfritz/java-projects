<!-- begin jsp\app\pm\createequip.jsp. -->
<%--
*********************************************************************************************************
Name: createequip.jsp

This page is the include for the create associated pm's dialog for equipment.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" vspacing="0" left="17" border="true">
<br>
<psdi:table id="assoceq_table"
      mbosetid="Equip"
      parentmbo="rec"
      relationship="ASSOCEQ"
      scope="sacontext"
      rowsperpage="15"
      tabletype="multiselect"
      form="mainForm">

	<psdi:tablebody norowmsg="No equipment found." enablefilter="open">
		<psdi:columndefinition description="Equipment" 		dataattribute="eqnum" width="200"/>
   		<psdi:columndefinition description="Description" 	dataattribute="description"	width="700"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\pm\createequip.jsp. -->