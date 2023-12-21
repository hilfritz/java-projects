<!-- begin jsp\app\wotrack\showallplanlabor.jsp. -->

<%--
*********************************************************************************************************
Name: showallplanlabor.jsp

This is the include for the showplan page , labor tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="showplan.jsp?tabletab=showallplanlabor">

<psdi:grid id="grid1"  vspacing="-19" border="true" left="17">
<br>
<psdi:table id="showallplanlabor_table"
  mbosetid="showallplanlabor"
  rowsperpage="15"
  tabletype="editable"
  form="mainForm2">

	 <psdi:tablebody norowmsg="No labor codes found." noactioncolumn="true" enablefilter="open">
	 	 <psdi:columndefinition description="Work Order" dataattribute="displaywonum"  />
		 <psdi:columndefinition description="Task ID" dataattribute="displaytaskid"  />
		 <psdi:columndefinition description="Labor Code" dataattribute="laborcode" />
		 <psdi:columndefinition description="Name" dataattribute="labor.name" />
		 <psdi:columndefinition description="Quantity" dataattribute="craftqty"  />
		 <psdi:columndefinition description="Hours" dataattribute="laborhrs"  />
		 <psdi:columndefinition description="Rate" dataattribute="rate"  />
	  	 <psdi:columndefinition description="Line Cost" dataattribute="linecost"  />
	 </psdi:tablebody>

	 <psdi:tabledetails>

		<psdi:grid id="grid6" colwidths="960" form="mainForm2" gridpadding="10" border="true">

			<psdi:grid id="grid7" colwidths="100,100,100,100,100,110,40,300" form="mainForm2" >
				<psdi:textinput label="Work Order:"	gridrow="1" gridcol="2" 		mboattribute="displaywonum"	  mbosetid="showallplanlabor" displaytype="DEFAULT"		lookup="wptask" 	readonly="true"/>
				<psdi:textinput label="Task ID:"	gridrow="1" gridcol="4" 			mboattribute="displaytaskid"	  mbosetid="showallplanlabor" displaytype="DEFAULT"		lookup="wptask" 	readonly="true" sizeintable="3"/>
				<psdi:textinput label="Labor Code:"	gridrow="1" gridcol="6" 		mboattribute="laborcode"  	mbosetid="showallplanlabor" displaytype="DEFAULT"		lookup="labor"		menutype="normal" applink="labor" readonly="true"/>
				<psdi:textinput label="Name:"		gridrow="1" gridcol="8"			mboattribute="labor.name" 	mbosetid="showallplanlabor" displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="100,100,100,40,90,100,80,330" form="mainForm2" >
				<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2"		mboattribute="craftqty"			mbosetid="showallplanlabor"								displaytype="DEFAULT" readonly="true"/>
				<psdi:textinput label="Hours:"				gridrow="1" gridcol="4" 		mboattribute="laborhrs"			mbosetid="showallplanlabor"								displaytype="TIMEDURATION" readonly="true"/>
				<psdi:textinput label="Rate:"				gridrow="1" gridcol="6" 		mboattribute="rate"				mbosetid="showallplanlabor"								displaytype="DEFAULT" readonly="true"/>
				<psdi:textinput label="Line Cost:"			gridrow="1" gridcol="8" 		mboattribute="linecost"			mbosetid="showallplanlabor"								displaytype="DEFAULT"		readonly="true"/>
			</psdi:grid>

			<psdi:grid id="TblButtons4"  buttons="1" form="mainForm2" >
				<psdi:tablebutton text="Done" buttontype="close" default="true"/>
			</psdi:grid>

		</psdi:grid>

	</psdi:tabledetails>
</psdi:table>
<psdi:grid id="grid4" buttons="1" form="mainForm">
	<psdi:button text="OK" name="ok" default="true" />
</psdi:grid>

</psdi:grid>
</form>
<!-- end jsp\app\wotrack\showallplanlabor.jsp. -->

