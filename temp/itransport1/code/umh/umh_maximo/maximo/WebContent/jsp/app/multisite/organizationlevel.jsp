<!-- begin jsp\app\multisite\organizationlevel.jsp. -->
<%--
*********************************************************************************************************
Name: organizationlevel.jsp

Page to display autonumber setup  for the multisite setup.
Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="autonumber.jsp?tabletab=organizationlevel">

	<psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   		 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

	  <!-- WorkType Table -->
		  <psdi:table id="autonumber1"
		  mbosetid="autokeyfororg"
		  tabletype="editable"
		  rowsperpage="20"
		  title = "Autokey"
		  form="mainForm"
		  width="960"
		  vspacing="15">

		  <psdi:tablebody norowmsg="No autokey information found." noactioncolumn="true"  enablefilter="true">
			  <psdi:columndefinition description="Table Name " dataattribute="tbname"/>
			  <psdi:columndefinition description="Column Name" dataattribute="name"/>
			  <psdi:columndefinition description="Seed" dataattribute="seed"/>
			  <psdi:columndefinition description="Prefix" dataattribute="prefix"/>
		  </psdi:tablebody>

		  <psdi:tabledetails >

		  <psdi:grid id="grid3" colwidths="150,200,150,460"  form="mainForm" gridpadding="10" border="true" >
			  <psdi:textinput label="Table Name:"	gridrow="1" gridcol="2" 	mbosetid="autokeyfororg"  mboattribute="tbname"	displaytype="NAME"		/>
			  <psdi:textinput label="Column Name:"	gridrow="1" gridcol="4" 	mbosetid="autokeyfororg"	 mboattribute="name"	displaytype="NAME"		/>
			  <psdi:textinput label="Seed:"		gridrow="2" gridcol="2" 	mbosetid="autokeyfororg"  mboattribute="seed"	defaultfocus="true"	/>
			  <psdi:textinput label="Prefix:"		gridrow="2" gridcol="4" 	mbosetid="autokeyfororg"	 mboattribute="prefix"		/>

		  	  <psdi:grid id="TblButtons4" buttons="2" form="mainForm" top="50">
				  <psdi:tablebutton text="Done" buttontype="close" default="true"/>
				  <psdi:tablebutton text="Delete"		buttontype="delete"/>
		       </psdi:grid>

		  </psdi:grid>

		  </psdi:tabledetails>

		</psdi:table>

		<psdi:grid id="grid4" buttons="2" form="mainForm"  >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Autonumber Setup has been saved."/>
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>
	</psdi:grid>
</form>


<!-- end jsp\app\multisite\organizationlevel.jsp. -->
