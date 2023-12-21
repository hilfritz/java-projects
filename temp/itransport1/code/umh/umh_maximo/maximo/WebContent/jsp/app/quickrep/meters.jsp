<!-- begin jsp\app\quickrep\meters.jsp. -->

<%--
*********************************************************************************************************
Name: meters.jsp

This is the include for the main page , meter tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm2" method="post" action="main.jsp?delayedValidation=mainForm">

<psdi:grid id="grid4"  left="17" vspacing="0" border="true">

			<psdi:grid id="grid8"  left="10" border="true" colwidths="120,100,120,140" form="mainForm2"  title="Meter 1"     >
				<psdi:textinput label="Label :" 		gridrow="1" gridcol="2"	title="METER LABEL 1"			mbosetid="rec"	mboattribute="EQUIPMENT.METERLABEL1"		displaytype="DEFAULT"	readonly="true"/>
				<psdi:textinput label="Units:"  			gridrow="2" gridcol="2" title="METER UNIT 1"			mbosetid="rec"	mboattribute="EQUIPMENT.METERUNIT1" 		displaytype="DEFAULT"	readonly="true"/>
				<psdi:textinput label="Reading Delta:" 		gridrow="3" gridcol="2" title="Reading Delta"			mbosetid="rec"	mboattribute="EQUIPMENT.READINGDELTA"  />

			 	<psdi:textinput label="New Reading:" 		gridrow="1" gridcol="4" title="New Reading"				mbosetid="rec"	mboattribute="EQUIPMENT.NEWMETERREADING"	displaytype="DEFAULT"	/>
			 	<psdi:textinput label="New Reading Date:"  	gridrow="2" gridcol="4" title="New Reading Date"		mbosetid="rec"	mboattribute="EQUIPMENT.NEWREADINGDATE"		displaytype="DATETIME"	 	lookup="datelookup"	/>
			 	<psdi:checkbox  label="Rollover?"			gridrow="3" gridcol="4" title="Do Rollover for Meter 1"	mbosetid="rec"	mboattribute="equipment.DOROLLOVER1"		/>
			 	<psdi:textinput label="Meter Rollover:" 	gridrow="4" gridcol="4" title="Meter 1 Rollover Value "	mbosetid="rec"	displaytype="DEFAULT"						mboattribute="EQUIPMENT.ROLLOVER1" 	/>
			</psdi:grid>

			<psdi:grid id="grid9"  left="490" border="true" colwidths="120,100,120,140"  form="mainForm2"  title="Meter 2" top="13" >
				<psdi:textinput label="Label :" 	  	gridrow="1" gridcol="2"	title="METER LABEL 2"			mbosetid="rec"	mboattribute="EQUIPMENT.METERLABEL2"		displaytype="DEFAULT"	readonly="true"/>
				<psdi:textinput label="Units:"  		gridrow="2" gridcol="2" title="METER UNIT 2"			mbosetid="rec"	mboattribute="EQUIPMENT.METERUNIT2"			displaytype="DEFAULT"	readonly="true"/>
				<psdi:textinput label="Reading Delta:" 	gridrow="3" gridcol="2" title="Reading Delta"			mbosetid="rec"	mboattribute="EQUIPMENT.READINGDELTA2"  />

			 	<psdi:textinput label="New Reading:" 		gridrow="1" gridcol="4" title="New Reading 2"			mbosetid="rec"	displaytype="DEFAULT" 						mboattribute="EQUIPMENT.NEWMETERREADING2"						/>
			 	<psdi:textinput label="New Reading Date:"  	gridrow="2" gridcol="4" title="New Reading Date 2"		mbosetid="rec"	displaytype="DATETIME"	  					mboattribute="EQUIPMENT.NEWREADINGDATE2" 	lookup="datelookup"	/>
			 	<psdi:checkbox  label="Rollover?"			gridrow="3" gridcol="4" title="Do Rollover for Meter 2"	mbosetid="rec"	mboattribute="EQUIPMENT.DOROLLOVER2"		/>
			 	<psdi:textinput label="Meter Rollover:" 	gridrow="4" gridcol="4" title="Meter 2 Rollover Value"	mbosetid="rec"	displaytype="DEFAULT"						mboattribute="EQUIPMENT.ROLLOVER2" 	/>

			</psdi:grid>


<br><br>
</psdi:grid>
</form>
<!-- end jsp\app\quickrep\meters.jsp. -->

