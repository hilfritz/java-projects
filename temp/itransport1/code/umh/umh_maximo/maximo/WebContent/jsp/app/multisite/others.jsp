<!-- begin jsp\app\multisite\others.jsp.   -->
<%--
*********************************************************************************************************
Name: others.jsp

Multisite others.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="workorder.jsp?tabletab=others">

	  <psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 		    gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

		<psdi:grid id="grid3"  vspacing="0" height="320" border="true"  form="mainForm">
			<psdi:radiobuttongroup height="130" colwidths="470" left="8" top="15"  id="reportDate" title="Default Downtime Start" border="true"  mbosetid="virtualset" form="mainForm"  mboattribute="DOWNTIMEDFLTS" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="REPORTED" text="On Reported Date"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="START" text="On Actual Start Date"/>
				<psdi:radiobutton 	gridrow="3" gridcol="1" value="NONE" text="None"/>
			</psdi:radiobuttongroup>

			<psdi:grid id="duplicate"  form="mainForm" height="130"   colwidths="300,160"  left="490" top="15" title="Display Duplicate Problem Warning " border = "true" >
				 <psdi:checkbox label="On Equipment?" 		gridrow="1" gridcol="2" mboattribute="SHOWDUPWITHEQ" mbosetid="virtualset" />
				 <psdi:checkbox label="On Location?"   		gridrow="2" gridcol="2" mboattribute="SHOWDUPATLOC" mbosetid="virtualset" />
			</psdi:grid>

			<psdi:radiobuttongroup height="130" colwidths="470" left="8" top="160"  id="startdate" title="Set Actual Start Date" border="true" mbosetid="virtualset" form="mainForm"  mboattribute="SETACTSTARTONINIT" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="Y" text="On Change Status Initiate"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="N" text="On Change Status Complete"/>
			</psdi:radiobuttongroup>

			<psdi:grid id="workorder" form="mainForm"   height="130" colwidths="300,160" left="490" top="160"  title="Work Order Options" border = "true" >
				<psdi:checkbox label="Display Warranty Status?" 		gridrow="1" gridcol="2"  	mboattribute="WARREXPDATE" 	mbosetid="virtualset"/>
				<psdi:checkbox label="Display downtime report prompt upon work order completion for equipment in a 'Down' status?" 			gridrow="2" gridcol="2"  	mboattribute="DOWNPROMPT" 	mbosetid="virtualset"/>
			</psdi:grid>
		</psdi:grid>

		<psdi:grid id="okbuttongrid" left="0" buttons="2" form="mainForm"  >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Work Order Options have been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

	</psdi:grid>

</form>

<!--end jsp\app\multisite\others.jsp  -->

