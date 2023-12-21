<!-- begin jsp\app\multisite\editrules.jsp.   -->
<%--
*********************************************************************************************************
Name: editrules.jsp

Multisite editrules page

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

  <form name="mainForm" method="post" action="workorder.jsp?tabletab=editrules">
 	 <psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   	 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

		 <!-- WPEditsetting Table -->
		  <psdi:table id="editrules"
		  mbosetid="wpeditsetting"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Work Order Edit Settings"
		  form="mainForm"
		  width="960"
		  vspacing="15">
		  <psdi:tablebody norowmsg="No data found." noactioncolumn="true" enablefilter="true">
			  <psdi:columndefinition description="Status" dataattribute="status"/>
			  <psdi:columndefinition description="GL Account" dataattribute="editglaccount"/>
			  <psdi:columndefinition description="Equipment" dataattribute="editeq"/>
			  <psdi:columndefinition description="Location" dataattribute="editloc"/>
			  <psdi:columndefinition description="WP Labor" dataattribute="editwplab"/>
			  <psdi:columndefinition description="WP Materials" dataattribute="editwpmat"/>
			  <psdi:columndefinition description="WP Tools" dataattribute="editwptool"/>
			  <psdi:columndefinition description="Safety Tab" dataattribute="editsafety"/>
		  </psdi:tablebody>


		  <psdi:tabledetails >

		  <psdi:grid id="grid3" colwidths="150,100,150,100,150,310"  form="mainForm" gridpadding="10" border="true" >
			  <psdi:textinput label="Status:"			gridrow="1" gridcol="2" 		mbosetid="wpeditsetting"    	mboattribute="status"	displaytype="DEFAULT" defaultfocus="true"	/>
			  <psdi:checkbox label="GL Account?"		gridrow="1" gridcol="4" 		mbosetid="wpeditsetting"    	mboattribute="editglaccount"	/>
			  <psdi:checkbox label="Equipment?"		gridrow="1" gridcol="6" 		mbosetid="wpeditsetting"		mboattribute="editeq"		/>
			  <psdi:checkbox label="Location?"		     gridrow="2" gridcol="2" 		mbosetid="wpeditsetting"		mboattribute="editloc"		/>
			  <psdi:checkbox label="WP Labor?"		     gridrow="2" gridcol="4" 		mbosetid="wpeditsetting"		mboattribute="editwplab"		/>
			  <psdi:checkbox label="WP Materials?"		gridrow="2" gridcol="6" 		mbosetid="wpeditsetting"    	mboattribute="editwpmat"		/>
			  <psdi:checkbox label="WP Tools?"		     gridrow="3" gridcol="2" 		mbosetid="wpeditsetting"		mboattribute="editwptool"		/>
			  <psdi:checkbox label="Safety Tab?"		gridrow="3" gridcol="4" 		mbosetid="wpeditsetting"		mboattribute="editsafety"		/>

		  	  <psdi:grid id="TblButtons4" buttons="2" form="mainForm" top="75">
			  	<psdi:tablebutton text="Done" buttontype="close" default="true"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
		  	  </psdi:grid>

		  </psdi:grid>


		  </psdi:tabledetails>
		</psdi:table>

		<psdi:grid id="grid4" buttons="2" form="mainForm"  >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Work Order Options have been saved."/>
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

 	</psdi:grid>
 </form>


<!--end jsp\app\multisite\editrules.jsp  -->

