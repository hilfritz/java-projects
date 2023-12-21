<!-- begin jsp\common\system\storeddetails.jsp. -->
<%--
*********************************************************************************************************
Name: storeddetails.jsp

Stored queries for all apps.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<form name="mainForm" method="post" action="search.jsp?tabletab=stored">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="450">
	<psdi:grid id="grid2" left="0" vspacing="-3" >
		<psdi:table id="query_table1"
			mbosetid="query"
			rowsperpage="20"
			tabletype="editable"
			form="mainForm">

			<psdi:tablebody norowmsg="No saved queries found."	enablefilter="true">
				<psdi:columndefinition description="Name"  dataattribute="clausename" width="33%"/>
				<psdi:columndefinition description="Description"  dataattribute="description"	width="50%"/>
				<psdi:columndefinition description="Default"	dataattribute="default"	width="10%"/>
			</psdi:tablebody>

			<psdi:grid id="buttongrid1" buttons="2">
				<psdi:tablebutton text="New Row" buttontype="new"/>
				<psdi:button text="Save" name="commonquerytablesave" clickmessage="Query has been saved."/>
			</psdi:grid>

			<psdi:tabledetails >
				<psdi:grid id="grid3" gridpadding="10" colwidths="120,320,200,320" form="mainForm" height="195" border="true">
					<psdi:textinput label="Save Query As:"			gridrow="1" gridcol="2" 	mbosetid="query"	mboattribute="clausename"		displaytype="NAME" defaultfocus="true"/>
					<psdi:textinput label="Description:"			gridrow="2" gridcol="2" 	mbosetid="query"  	mboattribute="description"		displaytype="DESCRIPTION"/>
					<psdi:checkbox	label="Available to Others?"	gridrow="1" gridcol="4" 	mbosetid="query"	mboattribute="ispublic"/>
					<psdi:checkbox	label="My Default?"				gridrow="2" gridcol="4" 	mbosetid="query"	mboattribute="default"/>
					<psdi:textarea	label="Query:"					gridrow="4" gridcol="2" 	mbosetid="query"	mboattribute="clause"	numrows="5"	numcols="100"/>
					<psdi:grid id="buttongrid2" buttons="3" top="175" form="mainForm">
							<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
							<psdi:tablebutton text="Done" buttontype="close"/>
							<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>
				</psdi:grid>
			</psdi:tabledetails>
		</psdi:table>
	</psdi:grid>
<br>
</psdi:grid>

</form>
<!-- end jsp\common\system\storeddetails.jsp. -->