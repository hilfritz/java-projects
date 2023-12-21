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




<form name="mainForm" method="post" action="autonumber.jsp?tabletab=sitelevel">

  <psdi:grid id="grid1"  vspacing="-14" border="true" left="17">

		<psdi:grid id="grid2" colwidths="100,100,760" form="mainForm"   	 border="true" >
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"   	mboattribute="orgid"			mbosetid="rec"	 />
			<psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"	/>
		</psdi:grid>

	<!-- Site Table -->

		<psdi:table id="siteautonumber"
			  mbosetid="site"
			  tabletype="editable"
			  rowsperpage="6"
			  title = "Sites"
			  form="mainForm"
			  orderby="siteid"
			  vspacing="15">
	     <psdi:tablebody norowmsg="No sites found."  alwaysselected="true" noactioncolumn="true">
			<psdi:columndefinition description="Site" dataattribute="siteid" />
			<psdi:columndefinition description="Site Description" dataattribute="description" />
	     </psdi:tablebody>

		</psdi:table>

</form>
	  <!-- Autokey Table -->
<form name="mainForm2" method="post" action="autonumber.jsp?tabletab=sitelevel">
		  <psdi:table id="autonumber1"
		  mbosetid="autokeyforsite"
		  tabletype="editable"
		  rowsperpage="5"
		  titleattributes="siteid"
		  title="Autokey for site: {0}"
              parentemptytitle="Autokey for site"
		  form="mainForm2"
              vspacing="5">

		  <psdi:tablebody norowmsg="No autokey information found." enablefilter="true">
			  <psdi:columndefinition description="Table Name " dataattribute="tbname"/>
			  <psdi:columndefinition description="Column Name" dataattribute="name"/>
			  <psdi:columndefinition description="Seed" dataattribute="seed"/>
			  <psdi:columndefinition description="Prefix" dataattribute="prefix"/>
		  </psdi:tablebody>

		  <psdi:grid id="Tblbuttons1" buttons="1">
			  <psdi:tablebutton text="New Row" buttontype="new"/>
		  </psdi:grid>

		  <psdi:tabledetails >

			  <psdi:grid id="grid4" colwidths="150,200,150,460"  form="mainForm2" gridpadding="0" border="true" >
				  <psdi:textinput label="Table Name:"	gridrow="2" gridcol="2"  mbosetid="autokeyforsite"  	mboattribute="tbname"	displaytype="NAME" defaultfocus="true" lookup="table"	/>
				  <psdi:textinput label="Column Name:"	gridrow="2" gridcol="4" 	mbosetid="autokeyforsite"	mboattribute="name" displaytype="NAME"		/>
				  <psdi:textinput label="Seed:"		gridrow="3" gridcol="2" 	mbosetid="autokeyforsite"  	mboattribute="seed"		/>
				  <psdi:textinput label="Prefix:"		gridrow="3" gridcol="4" 	mbosetid="autokeyforsite"	mboattribute="prefix"		/>

				  <psdi:grid id="TblButtons4"  buttons="3" form="mainForm2" top="65">
					  <psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					  <psdi:tablebutton text="Done" buttontype="close"/>
					  <psdi:tablebutton text="Delete"		buttontype="delete"/>
				  </psdi:grid>
			  </psdi:grid>
		  </psdi:tabledetails>

		</psdi:table>


		<psdi:grid id="grid5" buttons="2" form="page"   >
			<psdi:button text="OK" name="ok" default="true" clickmessage="Autonumber Setup has been saved." />
			<psdi:button text="Cancel" name="cancel"  />
		</psdi:grid>

  </psdi:grid>

</form>
<!-- end jsp\app\multisite\organizationlevel.jsp. -->
