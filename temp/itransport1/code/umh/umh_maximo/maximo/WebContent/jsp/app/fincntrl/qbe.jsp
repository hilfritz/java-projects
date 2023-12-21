<!-- begin jsp\app\fincntrl\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: find.jsp

This page is used to search by example for a projects.  It is the main page of the Cost Management search.
Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">
<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" border="true"  form="mainForm">

		<psdi:grid id="grid3" colwidths="110,100,300,100,110,110,128"  form="mainForm"  vspacing="10" height="181">
			<psdi:textinput label="Project:"		gridrow="1" gridcol="2"	mbosetid="set"	mboattribute="projectid" query="true" />
			<psdi:textinput title="Project description"	gridrow="1" gridcol="3"	mbosetid="set"	mboattribute="description" displaytype="DESCRIPTION" query="true" />
			<psdi:textinput label="Status:"			gridrow="1" gridcol="5" mbosetid="set" 	mboattribute="fcstatus"   lookup="valuelist" query="true" />
		</psdi:grid>

		<psdi:grid id="grid4" colwidths="110,110,139,119"   form="mainForm" vspacing="10" title="Project Details"  top="52" height="150" border="true">
			<psdi:textinput label="Type:"			gridrow="1" gridcol="2" mbosetid="set" 	mboattribute="projecttype"    query="true" />
			<psdi:textinput label="Budget:"			gridrow="1" gridcol="4" mbosetid="set" 	mboattribute="budgetid"    query="true" />
			<psdi:textinput label="Budget Line:"	gridrow="2" gridcol="4" mbosetid="set" 	mboattribute="budgetlineid"    query="true"/>
			<psdi:textinput label="Value:"			gridrow="2" gridcol="2" mbosetid="set" 	mboattribute="actualcost"    query="true" />
		</psdi:grid>

		<psdi:grid id="grid5" colwidths="100,100,285"    form="mainForm" left="475" title="Task Details"  top="52" border="true" height="150" vspacing="10">
			<psdi:textinput label="Task:"			gridrow="1" gridcol="2" mbosetid="set"		mboattribute="FINCONTROLTASKS.taskid"	query="true" />
			<psdi:textinput title="Task Description:"	gridrow="1" gridcol="3" mbosetid="set"	mboattribute="FINCONTROLTASKS.description" 	displaytype="DESCRIPTION"  query="true" />
		</psdi:grid>

		<psdi:grid id="grid6" colwidths="100,150,100,105"    form="mainForm"	 left="476"	  top="108" border="false">
				<psdi:textinput label="Type:"			gridrow="2" gridcol="2" mbosetid="set"  	mboattribute="FINCONTROLTASKS.tasktype"	 query="true" />
				<psdi:textinput label="Value:"			gridrow="2" gridcol="4" mbosetid="set"		mboattribute="FINCONTROLTASKS.actualcost"	 	query="true" />
				<psdi:textinput label="Budget:"			gridrow="3" gridcol="2" mbosetid="set"  	mboattribute="FINCONTROLTASKS.budgetid"	   query="true" />
				<psdi:textinput label="Status:"			gridrow="3" gridcol="4" mbosetid="set"		mboattribute="FINCONTROLTASKS.fcstatus"	 	query="true" lookup="valuelist"/>
				<psdi:textinput label="Budget Line:"	gridrow="4" gridcol="2" mbosetid="set"  	mboattribute="FINCONTROLTASKS.budgetlineid" query="true" />
		</psdi:grid>

			<psdi:grid id="grid7" buttons="2"  form="mainForm"  >
				<psdi:button text="Find" name="commonqueryfind" default="true" />
				<psdi:button text="Clear" name="commonqueryclear" />
			</psdi:grid>
	</psdi:grid>
	<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>
<!-- end jsp\app\fincntrl\qbe.jsp. -->