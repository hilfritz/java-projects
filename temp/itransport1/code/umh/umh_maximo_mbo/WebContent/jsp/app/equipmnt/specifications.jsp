<!-- begin jsp\app\equipmnt\specifications.jsp.   -->
<%--
*********************************************************************************************************
Name: specifications.jsp

Equipment Specifications Form.


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<html>

<head>
<title>MAXIMO - Equipment - Specifications</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="specifications.jsp?delayedValidation=mainForm">

	<psdi:grid id="grid1" colwidths="170,100,710" form="mainForm" border="true" vspacing="-10">
			<psdi:textinput label="Equipment:"					gridrow="1" gridcol="2"		  	title="Equipment"					mboattribute="eqnum"						mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput 									gridrow="1" gridcol="3"	  		title="Equipment Description"		mboattribute="description"					mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"  />
	</psdi:grid>
	<psdi:grid id="grid2" colwidths="980" form="mainForm" border="true" vspacing="-10">
		<psdi:grid id="grid21" colwidths="170,100,300,360" form="mainForm" >
			<psdi:textinput label="Classification:"			gridrow="1" gridcol="2"	 	title="Classification"	mboattribute="classstructure.L1CLASSIFICATIONID"			mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput						gridrow="1" gridcol="3"  	title="Classification Description"		mboattribute="CLASSSTRUCTURE.L1CLASSIFICATION.DESCRIPTION"					mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>
			<psdi:textinput label="Subclassification:"		gridrow="2" gridcol="2"	 	title="Subclassification"				mboattribute="classstructure.L2CLASSIFICATIONID"			mbosetid="rec"	displaytype="DEFAULT"		 />
			<psdi:textinput						gridrow="2" gridcol="3" 	title="Subclassification Description"	mboattribute="CLASSSTRUCTURE.L2CLASSIFICATION.DESCRIPTION"					mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>
			<psdi:textinput label="Specification Template:"		gridrow="3" gridcol="2"		title="Specification Template"			mboattribute="classstructure.description"					mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc" />
		</psdi:grid>

		<psdi:grid id="buttongrid1" buttons="1"  buttonwidth="230" form="mainForm"	>
			<psdi:button 	text="Associate Specification Template" buttonlink="specifications.jsp?actions=spectemp" name="spectemp"/>
		</psdi:grid>

	</psdi:grid>

      <psdi:table id="specifications_table"
            mbosetid="specifications"
            parentmbo="rec"
            relationship="EQUIPMENTSPECCLASS"
            rowsperpage="6"
            title="Specifications"
            form="mainForm"
            orderby="displaysequence"
            tabletype="editable">

            <psdi:tablebody norowmsg="No specifications found."	enablefilter="true">
                <psdi:columndefinition  description="Attribute"			dataattribute="assetattrid"/>
                <psdi:columndefinition  description="Description"		dataattribute="assetattribute.description" 	sortable="false"		showfilterfield="true"/>
                <psdi:columndefinition  description="Type"			dataattribute="assetattribute.datatype" 		sortable="false"		showfilterfield="true"/>
                <psdi:columndefinition  description="Alphanumeric Value"	dataattribute="alnvalue" />
                <psdi:columndefinition  description="Numeric Value"		dataattribute="numvalue" />
                <psdi:columndefinition  description="Measure Unit"		dataattribute="measureunitid" />
            </psdi:tablebody>

            <psdi:tabledetails >
                <psdi:grid id="griddetails" 	colwidths="980" form="mainForm"  border="true" >
                      <psdi:grid id="griddetails1" 	colwidths="134,130,300,414" form="mainForm"   >
                            <psdi:textinput label="Attribute:"		gridrow="1" gridcol="2"   	displaytype="DATETIME"		mbosetid="specifications"		mboattribute="assetattrid"	  defaultfocus="true"/>
                            <psdi:textinput title="Attribute Description:"   	gridrow="1" gridcol="3" 	displaytype="DESCRIPTION"	mbosetid="specifications"  		mboattribute="assetattribute.description" 	readonly="true" />
                      </psdi:grid>
                      <psdi:grid id="griddetails2" 	colwidths="134,130,153,553" form="mainForm"   >
                            <psdi:textinput label="Type:"			gridrow="1" gridcol="2" 	displaytype="DATETIME"		mbosetid="specifications"		mboattribute="assetattribute.datatype"  							readonly="true" />
                            <psdi:textinput label="Alphanumeric Value:"	   	gridrow="1" gridcol="4" 	displaytype="DATETIME"		mbosetid="specifications"		mboattribute="alnvalue"  lookup="alndomain" />
                            <psdi:textinput label="Numeric Value:"	   	gridrow="2" gridcol="2" 	displaytype="DATETIME"		mbosetid="specifications"		mboattribute="numvalue" lookup="numdomain"  />
                            <psdi:textinput label="Measure Unit:"  	gridrow="2" gridcol="4" 	displaytype="DATETIME"		mbosetid="specifications"		mboattribute="measureunitid" lookup="measureunit"  />
                      </psdi:grid>
                      <psdi:grid id="buttongrid2" buttons="2">
                            <psdi:tablebutton text="Done" 		buttontype="close"/>
                            <psdi:tablebutton text="Delete"		buttontype="delete"/>
                      </psdi:grid>

                </psdi:grid>
            </psdi:tabledetails>

    </psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\equipmnt\specifications.jsp  -->

