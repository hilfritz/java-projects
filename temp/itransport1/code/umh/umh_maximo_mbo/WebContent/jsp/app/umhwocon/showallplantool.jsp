<!-- begin jsp\app\wotrack\showallplantool.jsp. -->

<%--
*********************************************************************************************************
Name: showallplantool.jsp

This is the include for the showplan page , tools tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="showplan.jsp?tabletab=showallplantool">

<psdi:grid id="grid1"  vspacing="-19" border="true" left="17">
<br>
<psdi:table id="showallplantool_table"
  mbosetid="showallplantool"
  rowsperpage="15"
  tabletype="editable"
  form="mainForm2">

  <psdi:tablebody norowmsg="No tools found." noactioncolumn="true" enablefilter="open">
	  <psdi:columndefinition description="Work Order" dataattribute="displaywonum" />
	  <psdi:columndefinition description="Task ID" dataattribute="displaytaskid"  />
	  <psdi:columndefinition description="Tool" dataattribute="toolnum" />
	  <psdi:columndefinition description="Description" dataattribute="tool.description" />
	  <psdi:columndefinition description="Quantity" dataattribute="toolqty"  />
	  <psdi:columndefinition description="Hours" dataattribute="toolhrs"  />
	  <psdi:columndefinition description="Rate" dataattribute="rate"   />
	  <psdi:columndefinition description="Line Cost" dataattribute="linecost"  />
  </psdi:tablebody>

  	<psdi:tabledetails>
   		<psdi:grid id="grid6" colwidths="960" border="true" form="mainForm2" gridpadding="10">

			<psdi:grid id="grid7" colwidths="100,100,100,100,100,110,330" form="mainForm2" >
				<psdi:textinput label="Task ID:"		gridrow="1" gridcol="2" mboattribute="displaywonum"		mbosetid="showallplantool"  	displaytype="DEFAULT" 		lookup="wptask" 	readonly="true"/>
				<psdi:textinput label="Task ID:"		gridrow="1" gridcol="4" mboattribute="displaytaskid"		mbosetid="showallplantool"  	displaytype="DEFAULT" 		lookup="wptask" 	readonly="true" sizeintable="3"/>
				<psdi:textinput label="Tool:"			gridrow="1" gridcol="6" mboattribute="toolnum"		mbosetid="showallplantool"	displaytype="DEFAULT"    	lookup="tool"	menutype="normal" applink="tool" readonly="true"/>
			 	<psdi:textinput title="Description:"	gridrow="1" gridcol="7" mboattribute="desc"			mbosetid="showallplantool"	displaytype="DESCRIPTION" 	lookup="longdesc" mboattribute="tool.description"	longdescreadonly="true" readonly="true"/>
			</psdi:grid>
			<psdi:grid id="grid8" colwidths="100,100,100,40,90,100,80,330" form="mainForm2" >
				<psdi:textinput label="Quantity:"		gridrow="1" gridcol="2" mboattribute="toolqty"		mbosetid="showallplantool"	displaytype="DEFAULT" readonly="true"/>
				<psdi:textinput label="Hours:"		gridrow="1" gridcol="4" mboattribute="toolhrs"		mbosetid="showallplantool"	displaytype="TIMEDURATION" readonly="true"/>
				<psdi:textinput label="Rate:"			gridrow="1" gridcol="6" mboattribute="rate"			mbosetid="showallplantool"	displaytype="TIMEDURATION" readonly="true"/>
				<psdi:textinput label="Line Cost:"		gridrow="1" gridcol="8" mboattribute="linecost"		mbosetid="showallplantool"	displaytype="DEFAULT"			readonly="true" />
			</psdi:grid>

			<psdi:grid id="TblButtons4" buttons="1" form="mainForm2">
				<psdi:tablebutton text="Done" buttontype="close" default="true"/>
			</psdi:grid>
		</psdi:grid>
	</psdi:tabledetails>

</psdi:table>

<psdi:grid id="grid4" buttons="1" form="mainForm" left="0"  >
	<psdi:button text="OK" name="ok" default="true" />
</psdi:grid>

</psdi:grid>
</form>
<!-- end jsp\app\wotrack\showallplantool.jsp. -->

