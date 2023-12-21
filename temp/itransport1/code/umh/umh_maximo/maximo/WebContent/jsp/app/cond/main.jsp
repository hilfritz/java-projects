<!-- begin jsp\app\cond\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Conditioning Monitoring Main Form.


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.cond.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="MEASUREPOINT" actionclass="psdi.jsp.app.cond.Actions" />


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Condition Monitoring - Condition Monitoring</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

	<!--Main Condition Monitoring Section-->
    <psdi:grid id="grid3" colwidths="90,100,325,100,365" border="true"	form="mainForm"  left="15" vspacing="-10">
          <psdi:textinput label="Point:"			gridrow="1" gridcol="2"		title="Point Number"			mboattribute="pointnum"					mbosetid="rec"	displaytype="DEFAULT"		 />
          <psdi:textinput 						gridrow="1" gridcol="3"		title="Point Description"		mboattribute="description"	 			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
          <psdi:textinput label="Point Name:"		gridrow="1" gridcol="5"	   	title="Point Name"				mboattribute="pointname"			  	mbosetid="rec"	displaytype="DEFAULT"		 />
          <psdi:textinput label="Equipment:"		gridrow="2" gridcol="2"		title="Equipment"				mboattribute="eqnum"					mbosetid="rec"	displaytype="DEFAULT"		lookup="equipment" 		menutype="eqloc" 	applink="equipmnt"/>
          <psdi:textinput 						gridrow="2" gridcol="3"		title="Equipment Description"	mboattribute="equipment.description"	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"  longdescreadonly="true"/>
          <psdi:textinput label="Location:"		gridrow="3" gridcol="2"		title="Location"				mboattribute="location"					mbosetid="rec"	displaytype="DEFAULT"		lookup="locations" 		menutype="eqloc" 					applink="location" />
          <psdi:textinput 						gridrow="3" gridcol="3"		title="Location Description"	mboattribute="location.description"		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"  longdescreadonly="true"/>
    </psdi:grid>

    <psdi:grid id="grid5"  title="Details" border="true" colwidths="160,130,120,100,100,370" form="mainForm" left="15" vspacing="-10">
          <psdi:label text="Warning"				gridrow="1" gridcol="2" adjleft="-40"/>
          <psdi:label text="Action"					gridrow="1" gridcol="3" adjleft="-40"/>

          <psdi:textinput label="Upper Limits:" 		gridrow="2" gridcol="2"	title="Upper Limits"							mboattribute="upperwarning"				mbosetid="rec"	displaytype="PHONE"	/>
          <psdi:textinput 						gridrow="2" gridcol="3"	title="Upper Description"						mboattribute="upperaction"				mbosetid="rec"	displaytype="PHONE"	/>

          <psdi:textinput label="Lower Limits:" 		gridrow="3" gridcol="2"	title="Lower Limits"							mboattribute="lowerwarning"				mbosetid="rec"	displaytype="PHONE"	/>
          <psdi:textinput 						gridrow="3" gridcol="3"	title="Lower Limits Description"				mboattribute="loweraction"				mbosetid="rec"	displaytype="PHONE"	/>

          <psdi:textinput label="Unit of Measure:" 	gridrow="4" gridcol="2"	title="Unit of Measure" 						mboattribute="unitofmeasure"			mbosetid="rec"	displaytype="PHONE"	/>

          <psdi:textinput label="PM:" 				gridrow="2" gridcol="5"	title="Preventive Maintenance"				mboattribute="pmnum"					mbosetid="rec"	displaytype="DEFAULT"		lookup="pm" menutype="NORMAL" applink="pm"		 />
          <psdi:textinput 						gridrow="2" gridcol="6"	title="Preventative Maintenance Description"	mboattribute="pm.description"  			mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"	readonly="true" longdescreadonly="true"  />

          <psdi:textinput label="WO Priority:" 		gridrow="3" gridcol="5"	title="Work Order Priority"		   				mboattribute="priority"					mbosetid="rec"	displaytype="DEFAULT"/>
    </psdi:grid>

</form>
<form name="mainForm1" method="post" action="main.jsp?delayedValidation=mainForm1">
	<psdi:table id="meas_table"
		mbosetid="meas"
		parentmbo="rec"
		relationship="MEASUREMENT"
		rowsperpage="6"
		form="mainForm1"
		tabletype="editable"
		title="Measurements"
            vspacing="-20">

		<psdi:tablebody norowmsg="No measurements found."	enablefilter="true">
			<psdi:columndefinition description="Date/Time" 				dataattribute="measuredate"		/>
			<psdi:columndefinition description="Measurement" 			dataattribute="measurementvalue"	/>
		</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails >
	  	<psdi:grid id="grid2" colwidths="202,300,150,328," form="mainForm1" gridpadding="15"	border="true">
			  <psdi:textinput label="Date/Time:"		   			gridrow="1" gridcol="2" 		title="Table Window Date Time"		mbosetid="meas"			mboattribute="measuredate"						displaytype="DATETIME"		lookup="datelookup" defaultfocus="true"/>
			  <psdi:textinput label="Measurement:"		   			gridrow="1" gridcol="4" 		title="Table Window Measurement"	mbosetid="meas"  		mboattribute="measurementvalue"					displaytype="DEFAULT"/>

			<psdi:grid id="TblButtons2"  buttons="3" form="mainForm1"	top="30">
				<psdi:tablebutton text="New Row" 	buttontype="new"		default="true"/>
				<psdi:tablebutton text="Done" 		buttontype="close"/>
				<psdi:tablebutton text="Delete" buttontype="delete"/>
			</psdi:grid>

		</psdi:grid>
	 </psdi:tabledetails>

	</psdi:table>
</form>
<form name="mainForm2" method="post" action="main.jsp?delayedValidation=mainForm2">
	<psdi:table id="hist_table"
		mbosetid="history"
		parentmbo="rec"
		relationship="POINTWO"
		rowsperpage="6"
		form="mainForm2"
		title="History"
            vspacing="-30">
		<psdi:tablebody norowmsg="No work order history found."	enablefilter="true">
			<psdi:columndefinition description="Work Order" 		 		dataattribute="wonum"					width="30%"/>
			<psdi:columndefinition description="Date" 					dataattribute="effectivedate"			width="30%"/>
			<psdi:columndefinition description="Memo" 					dataattribute="description"				width="30%"/>
		</psdi:tablebody>
	</psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\cond\main.jsp  -->

