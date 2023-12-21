<!-- begin jsp\app\inventor\addmodifyorderunit.jsp. -->
<%--
*********************************************************************************************************
Name: addmodifyorderunit.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>


<html>

<head>
	<title>MAXIMO - Inventory - Add Modify Order Unit Values</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Add Modify Order Unit Values" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="addmodifyorderunit.jsp">
<psdi:grid id="grid1" border="true" height="130" >

	<psdi:table id="orderunit_table"
		mbosetid="addorderunit"
		scope="sacontext"
		startrow="0"
		rowsperpage="6"
		tabletype="editable"
		title="Order Units"
		mboname="ORDERUNIT"
		width="970">


		<psdi:tablebody norowmsg="No order units found.">
			<psdi:columndefinition description="Order Unit:"   						dataattribute="orderunit" 		width="40%"/>
		    <psdi:columndefinition description="Conversion:"  						dataattribute="conversion"		width="40%"/>
		    <psdi:columndefinition description="UOM Code:"  						dataattribute="uomcode"			width="20%"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>


		<psdi:tabledetails>
					<psdi:grid id="grid3" colwidths="220,100,80,210,300,30" form="mainForm" gridpadding="10">
						<psdi:textinput label="Order Unit:"			gridrow="2" gridcol="2" title="Order Unit"	   	mbosetid="addorderunit"   	mboattribute="orderunit"				displaytype="DEFAULT"						 />
						<psdi:textinput label="Conversion:"		 	gridrow="2" gridcol="5" title="Conversion"		mbosetid="addorderunit"   	mboattribute="conversion"	  			displaytype="DEFAULT"						/>

						<psdi:textinput label="UOM Code:"		 	gridrow="3" gridcol="2" title="UOM Code"		mbosetid="addorderunit"   	mboattribute="uomcode"	  				displaytype="DEFAULT"				/>

					</psdi:grid>

					<psdi:grid id="TblButtons2"  buttons="3">
						<psdi:tablebutton text="New Row" buttontype="new"/>
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>


		</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid3" buttons="2" form="mainForm2" left="0" top="20" colwidths="975" >
		<psdi:button text="OK" name="ok" default="true" />
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:grid>




</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\addmodifyorderunit.jsp. -->