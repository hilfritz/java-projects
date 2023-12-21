<!-- begin jsp\app\multisite\taskid.jsp. -->
<%--
*********************************************************************************************************
Name: taskid.jsp

Page to display taskid  setup  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="workorder.jsp?tabletab=taskid">

   <psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   	 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

	<!-- Site Table -->

		<psdi:table id="workorderoptionsforsite"
			  mbosetid="taskid"
			  tabletype="editable"
			  rowsperpage="6"
			  title = "Sites"
			  form="mainForm"
			  vspacing="15">
	     <psdi:tablebody norowmsg="No sites found."  alwaysselected="true" noactioncolumn="true">
			<psdi:columndefinition description="Site" dataattribute="siteid" />
			<psdi:columndefinition description="Site Description" dataattribute="site.description" />
	     </psdi:tablebody>

		</psdi:table>

		<psdi:grid id="taskid" form="mainForm"   colwidths="150,150,150,150,100,260"   title="Task ID Numbering" border = "true" left="9">
			<psdi:textinput label="Site :"				gridrow="1" gridcol="2" 		mboattribute="siteid" 		mbosetid="taskid"    readonly="true" />
			<psdi:textinput label="Starting Number" 		gridrow="1" gridcol="4"  	mboattribute="TASKSEED" 	 	mbosetid="taskid" defaultfocus="true"/>
			<psdi:textinput label="Increment By" 			gridrow="1" gridcol="6"  	mboattribute="TASKINTERVAL" 	mbosetid="taskid"/>
		</psdi:grid>

		<psdi:grid id="grid5" buttons="2" form="mainForm"   >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Work Order Options have saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

   </psdi:grid>

</form>
