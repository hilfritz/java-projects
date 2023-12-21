<!-- begin jsp\app\multisite\worktype.jsp.   -->
<%--
*********************************************************************************************************
Name: worktype.jsp

Multisite worktype page


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="workorder.jsp?tabletab=worktype">

 <psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description"  gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" 	/>
		</psdi:grid>


	  <!-- WorkType Table -->
		  <psdi:table id="worktype1"
		  mbosetid="worktype"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Work Type"
		  form="mainForm"
              vspacing="15">

		  <psdi:tablebody norowmsg="No work types found." enablefilter="true">
			  <psdi:columndefinition description="Work Type " dataattribute="worktype"/>
			  <psdi:columndefinition description="Description" dataattribute="wtypedesc"/>
			  <psdi:columndefinition description="Downtime Prompt?" dataattribute="promptdown"/>
			  <psdi:columndefinition description="Failure Prompt?" dataattribute="promptfail"/>
		  </psdi:tablebody>

		  <psdi:grid id="Tblbuttons1" buttons="1">
			  <psdi:tablebutton text="New Row" buttontype="new"/>
		  </psdi:grid>

		  <psdi:tabledetails >

			<psdi:grid id="grid3" colwidths="250,100,610"  form="mainForm" border="true" gridpadding="10">
				<psdi:textinput label="Work Type:"			gridrow="1" gridcol="2"	mbosetid="worktype"  mboattribute="worktype"	displaytype="DEFAULT" defaultfocus="true"	/>
				<psdi:textinput title="Description:"			gridrow="1" gridcol="3" 	mbosetid="worktype"  mboattribute="wtypedesc"	displaytype="DESCRIPTION" />
				<psdi:checkbox label="Downtime Prompt?:"		gridrow="2" gridcol="2"	mbosetid="worktype"	 mboattribute="promptdown"		/>
				<psdi:checkbox label="Failure Prompt?:"			gridrow="3" gridcol="2" 	mbosetid="worktype"	 mboattribute="promptfail"		/>

				<psdi:grid id="TblButtons4"  buttons="3" form="mainForm" top="75">
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
		  </psdi:tabledetails>

		</psdi:table>

		<psdi:grid id="grid4" buttons="2" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" clickmessage="Work Order Options have been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

	  </psdi:grid>

	</form>

<!--end jsp\app\multisite\worktype.jsp  -->

