<!-- begin jsp\app\wotrack\pltools.jsp. -->

<%--
*********************************************************************************************************
Name: pltools.jsp

This is the include for the plans page , tools tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid4" border="true" left="17" border="true" vspacing="0">
<br>
<psdi:table id="tool_table"
  mbosetid="WPTool"
  parentmbo="rec"
  relationship="SHOWPLANTOOL"
  rowsperpage="6"
  tabletype="editable"
  form="mainForm2">

	<psdi:tablebody norowmsg="No tools found." enablefilter="true">
		<psdi:columndefinition description="Task ID" dataattribute="taskid"  sortable="false"/>
		<psdi:columndefinition description="Tool" dataattribute="toolnum" width="8%"/>
		<psdi:columndefinition description="Description" dataattribute="tool.description"/>
		<psdi:columndefinition description="Quantity" dataattribute="toolqty" width="7%"/>
		<psdi:columndefinition description="Hours" dataattribute="toolhrs" width="6%"/>
		<psdi:columndefinition description="Rate" dataattribute="rate" sortable="n" width="7%"/>
		<psdi:columndefinition description="Line Cost" dataattribute="linecost" sortable="n" width="9%"/>
   </psdi:tablebody>

	<psdi:grid id="Tblbuttons3" buttons="2" buttonwidth="125,80"  form="mainForm2">
		<psdi:button text="Select Tools" buttonlink="plans.jsp?tabletab=pltool&actions=selecttoolsonplans" name="selecttoolsonplans"/>
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

  	<psdi:tabledetails>
   		<psdi:grid id="grid6" colwidths="960" border="true" form="mainForm2" gridpadding="10">

			<psdi:grid id="grid7" colwidths="100,100,100,110,300,90,140" form="mainForm2" >
				<psdi:textinput label="Task ID:"		gridrow="1" gridcol="2" mboattribute="taskid"		mbosetid="WPTool"  	displaytype="DEFAULT" 		lookup="wptask" 	defaultfocus="true"/>
				<psdi:textinput label="Tool:"			gridrow="1" gridcol="4" mboattribute="toolnum"		mbosetid="WPTool"	displaytype="DEFAULT"    	lookup="tool"	menutype="normal" applink="tool"/>
			 	<psdi:textinput title="Description:"	gridrow="1" gridcol="5" mboattribute="desc"			mbosetid="WPTool"	displaytype="DESCRIPTION" 	lookup="longdesc" mboattribute="tool.description"	longdescreadonly="true" readonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="100,100,100,40,90,100,80,330" form="mainForm2" >
				<psdi:textinput label="Quantity:"		gridrow="1" gridcol="2" mboattribute="toolqty"		mbosetid="WPTool"	displaytype="DEFAULT"/>
				<psdi:textinput label="Hours:"		gridrow="1" gridcol="4" mboattribute="toolhrs"		mbosetid="WPTool"	displaytype="TIMEDURATION"/>
				<psdi:textinput label="Rate:"			gridrow="1" gridcol="6" mboattribute="rate"			mbosetid="WPTool"	displaytype="TIMEDURATION"/>
				<psdi:textinput label="Line Cost:"		gridrow="1" gridcol="8" mboattribute="linecost"		mbosetid="WPTool"	displaytype="DEFAULT"			readonly="true" />
			</psdi:grid>

			<psdi:grid id="TblButtons4" buttons="3" form="mainForm2">
				<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>

<br>
</psdi:grid>

<!-- end jsp\app\wotrack\pltools.jsp. -->

