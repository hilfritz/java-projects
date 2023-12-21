<!-- begin jsp\app\pm\createloc.jsp. -->
<%--
*********************************************************************************************************
Name: createloc.jsp

This page is the include for the create associated PMs dialog for location.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" vspacing="0" left="17" border="true">
<br>
<psdi:table id="assocloc_table"
      mbosetid="Location"
      parentmbo="rec"
      relationship="ASSOCLOC"
      scope="sacontext"
      rowsperpage="15"
      tabletype="multiselect"
      form="mainForm">

	<psdi:tablebody norowmsg="No location found." enablefilter="open">
		<psdi:columndefinition description="Location" 		dataattribute="location" width="200"/>
   		<psdi:columndefinition description="Description" 	dataattribute="locations.description"	width="700"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="2" form="mainForm">
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>
<br>
</psdi:grid>

<!-- end jsp\app\pm\createloc.jsp. -->