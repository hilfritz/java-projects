<!-- begin jsp\app\wotrack\pllabor.jsp. -->

<%--
*********************************************************************************************************
Name: pllabor.jsp

This is the include for the plans page , labor tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>


<psdi:grid id="grid4" left="17" border="true" vspacing="0">

<br>
<psdi:table id="labor_table"
  mbosetid="WPLabor"
  parentmbo="rec"
  relationship="SHOWPLANLABOR"
  rowsperpage="6"
  tabletype="editable"
  form="mainForm2">

	 <psdi:tablebody norowmsg="No labor codes found." enablefilter="true">
		 <psdi:columndefinition description="Task ID" dataattribute="taskid"  sortable="false"/>
		 <psdi:columndefinition description="Labor Code" dataattribute="laborcode" width="10%"/>
		 <psdi:columndefinition description="Name" dataattribute="labor.name" sortable="true"/>
		 <psdi:columndefinition description="Quantity" dataattribute="craftqty" width="8%"/>
		 <psdi:columndefinition description="Hours" dataattribute="laborhrs" width="6%"/>
		 <psdi:columndefinition description="Rate" dataattribute="rate" width="7%"/>
	  	 <psdi:columndefinition description="Line Cost" dataattribute="linecost" sortable="false" width="9%"/>
	 </psdi:tablebody>

	 <psdi:grid id="Tblbuttons1" buttons="2" buttonwidth="125,80" form="mainForm2">
	 	<psdi:button text="Select Labor" buttonlink="plans.jsp?tabletab=pllabor&actions=selectlaboronplans" name="selectlaboronplans"/>
	 	<psdi:tablebutton text="New Row" buttontype="new"/>
	 </psdi:grid>

	 <psdi:tabledetails>

			<psdi:grid id="grid6" colwidths="960" form="mainForm2" gridpadding="10" border="true">

				<psdi:grid id="grid7" colwidths="100,100,100,110,40,300,90,100" form="mainForm2" >
					<psdi:textinput label="Task ID:"	gridrow="1" gridcol="2" 		mboattribute="taskid"	  mbosetid="WPLabor" displaytype="DEFAULT"		lookup="wptask" 	defaultfocus="true"/>
					<psdi:textinput label="Labor Code:"	gridrow="1" gridcol="4" 		mboattribute="laborcode"  mbosetid="WPLabor" displaytype="DEFAULT"		lookup="labor"		menutype="normal" applink="labor"/>
					<psdi:textinput label="Name:"		gridrow="1" gridcol="6"			mboattribute="labor.name" mbosetid="WPLabor" displaytype="DESCRIPTION"	lookup="longdesc"	longdescreadonly="true" readonly="true"/>
				</psdi:grid>
				<psdi:grid id="grid8" colwidths="100,100,100,40,90,100,80,330" form="mainForm2" >
					<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2"		mboattribute="craftqty"			mbosetid="WPLabor"								displaytype="DEFAULT"/>
					<psdi:textinput label="Hours:"				gridrow="1" gridcol="4" 		mboattribute="laborhrs"			mbosetid="WPLabor"								displaytype="TIMEDURATION"/>
					<psdi:textinput label="Rate:"				gridrow="1" gridcol="6" 		mboattribute="rate"				mbosetid="WPLabor"								displaytype="DEFAULT"/>
					<psdi:textinput label="Line Cost:"			gridrow="1" gridcol="8" 		mboattribute="linecost"			mbosetid="WPLabor"								displaytype="DEFAULT"		readonly="true"/>
				</psdi:grid>

				<psdi:grid id="TblButtons4"  buttons="3" form="mainForm2" >
					<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
					<psdi:tablebutton text="Done" buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>

	</psdi:tabledetails>
</psdi:table>
<br>
</psdi:grid>
<!-- end jsp\app\wotrack\pllabor.jsp. -->

