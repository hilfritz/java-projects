<%--
*************************************************************************************

Name	:	inbox_table.jsp

*************************************************************************************
Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>


<psdi:table
	id="inboxTbl"
 	mbosetid="inboxBean"
	scope="sacontext"
	form="WorkFlow"
	rowsperpage="8"
	width="920" >

	<psdi:tablebody norowmsg='<%="<br>No Inbox Assignments found for " + inboxBean.getUserName() + ".<br><br>"%>'  href="startcenter.jsp" nohighlight="true">
		<psdi:columndefinition description="Record #" dataattribute="recordkey" columntype="link" parameters="actions,appname,wfid,newsite" returnvalues="{inbox},app,wfid,siteid" width="100"/>
		<psdi:columndefinition description="Process Type" dataattribute="processtype" width="100"/>
		<psdi:columndefinition description="Description" dataattribute="description" width="280"/>
		<psdi:columndefinition description="Priority" dataattribute="priority" width="90"/>
		<psdi:columndefinition description="Due Date" dataattribute="duedate" width="121"/>
        <psdi:columndefinition description="Site" dataattribute="siteid" width="100"/>
        <psdi:columndefinition description="Route" columntype="link" parameters="actions,appname,wfid,assignid,newsite" returnvalues="{inbox},app,wfid,assignid,siteid" image="../../images/nav_icon_route.gif" imagealttextkey="completeAssign" width="50" sortable="false"/>
	</psdi:tablebody>

	<psdi:grid id="buttons" buttons="1" colwidths="920" vspacing="-10" form="WorkFlow" >
		<psdi:button text="Refresh" name="refresh" default="true" />
	</psdi:grid>


</psdi:table>

