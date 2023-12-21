<!-- begin jsp\app\item\specification.jsp.   -->
<%--
*********************************************************************************************************
Name: specification.jsp

Item Specification Form.
This page is used to create a specification for an item.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Item Master - Specifications</title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

  <body>
  <%@ include file="../../common/system/navbar.jsp" %>
  <%@ include file="tabbar.jsp" %>

  <form name="mainForm" method="post" action="specification.jsp?delayedValidation=mainForm">
		<psdi:grid id="grid2"  colwidths="150,150,300,380" form="mainForm"  border="true"  left="15" vspacing="-10">
			<psdi:textinput 	label="Item:" 					gridrow="1" gridcol="2" displaytype="DATETIME"		mboattribute="ITEMNUM"		mbosetid="rec"	 menutype="item" />
			<psdi:textinput	title="Item Description"	 		gridrow="1" gridcol="3" mboattribute="DESCRIPTION"				mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" />
		</psdi:grid>

		<psdi:grid id="grid3" colwidths="150,150,300,380" form="mainForm"  border="true" left="15" vspacing="-10">
			<psdi:textinput 	label="Classification:" 	gridrow="1" gridcol="2"  	mboattribute="CLASSSTRUCTURE.L1CLASSIFICATIONID"							displaytype="DATETIME"	mbosetid="rec"	readonly="true" />
			<psdi:textinput	title="AssetClass Description"	gridrow="1" gridcol="3" 	mboattribute="CLASSSTRUCTURE.L1CLASSIFICATION.DESCRIPTION"	mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>
			<psdi:textinput	label="Subclassification:"		gridrow="2" gridcol="2" 	mboattribute="CLASSSTRUCTURE.L2CLASSIFICATIONID"   			mbosetid="rec" displaytype="DATETIME"		readonly="true" />
			<psdi:textinput	title="AssetClass Description"	gridrow="2" gridcol="3"  	mboattribute="CLASSSTRUCTURE.L2CLASSIFICATION.DESCRIPTION"	mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>
			<psdi:textinput	label="Specification Template:"	gridrow="3" gridcol="2" 	mboattribute="CLASSSTRUCTURE.DESCRIPTION"					mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true"/>

			<psdi:grid id="buttongrid1" buttons="1" top="70" buttonwidth="230" form="mainForm">
				<psdi:button 		text="Associate Specification Template" buttonlink="specification.jsp?actions=spectemp" name="spectemp"/>
			</psdi:grid>
		</psdi:grid>

		<psdi:table id="itemspectable"
				mbosetid="itemspec"
				rowsperpage="16"
				title="Specifications"
				tabletype="editablenodelete"
				form="mainForm"
				mboname="ITEMSPEC"
				parentmbo="rec"
				relationship="ITEMSPECCLASS"
				orderby="displaysequence">

			  <psdi:tablebody norowmsg="No specifications found."		enablefilter="true">
				  <psdi:columntextinput  description="Attribute"			mboattribute="assetattrid"					displaytype="default"/>
				  <psdi:columntextinput  description="Description"			mboattribute="assetattribute.description" 	displaytype="default"	sortable="false"	showfilterfield="true"/>
				  <psdi:columntextinput  description="Type"					mboattribute="assetattribute.datatype" 		displaytype="default"	sortable="false" 	showfilterfield="true"/>/>
				  <psdi:columntextinput  description="Alphanumeric Value"	mboattribute="alnvalue" 					displaytype="default"	/>
				  <psdi:columntextinput  description="Numeric Value"		mboattribute="numvalue" 					displaytype="default"/>
				  <psdi:columntextinput  description="Measure Unit"			mboattribute="measureunitid" 				displaytype="default"/>
			  </psdi:tablebody>

			 <psdi:tabledetails >
				<psdi:grid id="griddetails"  colwidths="110,130,153,587" form="mainForm" border="true" >
					<psdi:textinput label="Attribute:"		gridrow="1" gridcol="2" displaytype="DATETIME"		mbosetid="itemspec"		mboattribute="assetattrid"	  defaultfocus="true"/>
					<psdi:textinput title="Description:"		gridrow="1" gridcol="3" 				mbosetid="itemspec"  		mboattribute="assetattribute.description"	displaytype="DESCRIPTION" 	 readonly="true" />
					<psdi:textinput label="Type:"			gridrow="2" gridcol="2" displaytype="DATETIME"		mbosetid="itemspec"		mboattribute="assetattribute.datatype"  readonly="true" />
					<psdi:textinput label="Alphanumeric Value:"	gridrow="2" gridcol="4" displaytype="DATETIME"		mbosetid="itemspec"		mboattribute="alnvalue"  lookup="alndomain" />
					<psdi:textinput label="Numeric Value:"		gridrow="3" gridcol="2" displaytype="DATETIME"		mbosetid="itemspec"		mboattribute="numvalue" lookup="numdomain"  />
					<psdi:textinput label="Measure Unit:"		gridrow="3" gridcol="4" displaytype="DATETIME"		mbosetid="itemspec"		mboattribute="measureunitid" lookup="measureunit"  />

					<psdi:grid id="buttongrid2" buttons="1" top="70" >
						<psdi:tablebutton text="Done" 	buttontype="close"/>
					</psdi:grid>
				</psdi:grid>
			 </psdi:tabledetails>
		</psdi:table>
	  </form>
	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\item\specification.jsp  -->

