<!-- begin jsp\app\multisite\inventorycosts.jsp.   -->
<%--
*********************************************************************************************************
Name: inventorycosts.jsp

Multisite inventorycosts.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<%--   maxvars bean --%>

  <form name="mainForm" method="post" action="inventory.jsp?tabletab=inventorycosts">

	 <psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   	 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

		<psdi:table id="virtualset2"
		  mbosetid="virtualset_site"
		  tabletype="editable"
		  rowsperpage="6"
		  title = "Sites"
		  form="mainForm"
		  vspacing="15">
		 <psdi:tablebody norowmsg="No sites found." alwaysselected="true"  noactioncolumn="true" nocountbutton="true">
			  <psdi:columndefinition description="Site " 			dataattribute="siteid" />
			  <psdi:columndefinition description="Site Description" 	dataattribute="site.description" />
	 	 </psdi:tablebody>

	 	</psdi:table>

		<psdi:grid id="grid5" vspacing="0" height="200" colwidths="100,100,760"  border="true" form="mainForm" left="9">
			<psdi:textinput label="Site :"	 gridrow="1" gridcol="2" 		mboattribute="siteid" 			mbosetid="virtualset_site"    readonly="true"		/>

			<psdi:radiobuttongroup height="125" colwidths="435" top="45" left="26" id="issuecost" title="Issue Cost" border="true"  mbosetid="virtualset_site" form="mainForm"  mboattribute="DEFISSUECOST" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="STDCOST"	text="Standard Cost"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="AVGCOST" text="Average Cost"/>
			</psdi:radiobuttongroup>

			<psdi:radiobuttongroup height="125" colwidths="455" top="45" left="482" id="noncapitalizedrotating" title="Non Capitalized Rotating" border="true"  mbosetid="virtualset_site" form="mainForm"  mboattribute="COSTFROMEQUIP" >
				<psdi:radiobutton 	gridrow="1" gridcol="1" value="N"	text="Issue Cost"/>
				<psdi:radiobutton 	gridrow="2" gridcol="1" value="Y" text="Equipment Cost"/>
			</psdi:radiobuttongroup>

		</psdi:grid>

		<psdi:grid id="okbuttongrid"  buttons="2" top="0" form="mainForm"  >
			<psdi:button text="OK" name="ok" default="true"  clickmessage="Inventory Options have been saved." />
			<psdi:button text="Cancel" name="cancel"   />
		</psdi:grid>

	</psdi:grid>
 </form>

<!--end jsp\app\multisite\inventorycosts.jsp  -->
