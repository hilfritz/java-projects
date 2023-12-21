<!-- Begin jsp/common/workflow/currentassignees.jsp -->
<%--
*************************************************************************************

Name:	currentassignees.jsp

This page displays the current Assignees of the record

*************************************************************************************
Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*************************************************************************************
--%>

<psdi:table
	id="assignees"
 	mbosetid="wfassignees"
 	parentmbo="rec"
 	relationship="NONE"
 	classname="psdi.jsp.beans.AssigneesWFMboSetBean"
	rowsperpage="10"
	title="Current Assignees"
	width="960"
	left="8"
	form="mainForm"
	vspacing="10">


	<psdi:tablebody norowmsg="There are no current assignees." enablefilter="open">
		<psdi:columndefinition description="Assign Code" dataattribute="ASSIGNCODE" width="100"/>
		<psdi:columndefinition description="Name" dataattribute="labor.name" width="400" sortable="false" showfilterfield="true"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="460"/>
	</psdi:tablebody>

</psdi:table>


<!-- End jsp/common/workflow/currentassignees.jsp -->


