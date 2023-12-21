<!-- begin jsp\app\item\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Item  Main Form.
This page is used to create a new item , view an existing item, and edit one.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="ITEM" actionclass="psdi.jsp.app.item.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Item Master - Item</title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

		<!--Main IAS Section-->
		<!-- Search Grid 1 -->

			<psdi:grid id="grid1"  border="true" height="110" left="15" vspacing="-10">
				<psdi:grid id="grid2"  colwidths="150,140,660"  form="mainForm"   >
					<psdi:textinput label="Item:" 		gridrow="1" gridcol="2" 	mboattribute="ITEMNUM"	displaytype="DATETIME"		mbosetid="rec"   menutype="item"/>
					<psdi:textinput						gridrow="1" gridcol="3"  	mboattribute="DESCRIPTION"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc"/>
				</psdi:grid>


				<psdi:grid id="grid3"  colwidths="150,160,150,190,150,170"  form="mainForm"  >
					<psdi:textinput label="Stock Type:" 		gridrow="1" gridcol="2" mboattribute="STOCKTYPE"		displaytype="DATETIME"	mbosetid="rec"	lookup="valuelist"   />
					<psdi:textinput label="Hazard:" 			gridrow="1" gridcol="4" mboattribute="HAZARDID"			displaytype="DATETIME"	mbosetid="rec"	lookup="hazards"  menutype="normal" applink="hazards" />
					<psdi:checkbox  label="Add as Spare Part?" 	gridrow="1" gridcol="6" mboattribute="SPAREPARTAUTOADD"		mbosetid="rec"	/>
					<psdi:textinput label="Lot Type:" 			gridrow="2" gridcol="2" mboattribute="LOTTYPE"			displaytype="DATETIME"				mbosetid="rec"	lookup="valuelist"   />
					<psdi:textinput label="MSDS:" 				gridrow="2" gridcol="4" mboattribute="MSDSNUM"			displaytype="DATETIME"			mbosetid="rec"	  />
					<psdi:checkbox  label="Inspect On Receipt?" gridrow="2" gridcol="6" mboattribute="INSPECTIONREQUIRED"	mbosetid="rec"	/>
					<psdi:checkbox  label="Rotating?" 			gridrow="3" gridcol="2" mboattribute="ROTATING"				mbosetid="rec"	/>
					<psdi:checkbox  label="Capitalized?" 		gridrow="3" gridcol="4" mboattribute="CAPITALIZED"			mbosetid="rec"	/>
					<psdi:checkbox  label="Outside?" 			gridrow="3" gridcol="6" mboattribute="OUTSIDE"				mbosetid="rec"	/>
				</psdi:grid>
                  </psdi:grid>

                  <psdi:table id="altitem_table"
                      mbosetid="altitem"
                      rowsperpage="12"
                      tabletype="dataonly"
                      title="Alternate Items"
                      tabletype="editable"
                      form="mainForm"
                      mboname="ALTITEM"
                      parentmbo="rec"
                      relationship="ALTITEM">

                      <psdi:tablebody norowmsg="No alternate items found."	enablefilter="true">
                            <psdi:columndefinition description="Item" 		dataattribute="altitemnum" 	/>
                            <psdi:columndefinition description="Description" 	dataattribute="altitem.description"  sortable="false"	/>
                            <psdi:columndefinition description="Stock Type"		dataattribute="altitem.stocktype" 	sortable="false"	/>
                            <psdi:columndefinition description="Rotating" 		dataattribute="altitem.rotating" 	sortable="false"	/>
                      </psdi:tablebody>

                      <psdi:grid id="buttongrid1" buttons="1">
                            <psdi:tablebutton text="New Row" buttontype="new"/>
                      </psdi:grid>

                      <psdi:tabledetails >

                            <psdi:grid id="grid3"  colwidths="150,200,150,480" border="true" form="mainForm" gridpadding="10">
                                  <psdi:textinput label="Item:"			gridrow="2" gridcol="2" mbosetid="altitem"		mboattribute="altitemnum"	  lookup="item" menutype="item"  defaultfocus="true"/>
                                  <psdi:textinput label="Description:"	gridrow="2" gridcol="4" mbosetid="altitem"  	mboattribute="altitem.description"	displaytype="DESCRIPTION" readonly="true" longdescreadonly="true"	lookup="longdesc"/>
                                  <psdi:textinput label="Stock Type:"	gridrow="3" gridcol="2" mbosetid="altitem"		mboattribute="altitem.stocktype" readonly="true"	/>
                                  <psdi:checkbox  label="Rotating?"		gridrow="3" gridcol="4" mbosetid="altitem"		mboattribute="altitem.rotating"	 readonly="true" 	/>

                                  <psdi:grid id="buttongrid2" buttons="3" form="mainForm" top="70">
                                        <psdi:tablebutton text="New Row"   		buttontype="new"	default="true"/>
                                        <psdi:tablebutton text="Done" 			buttontype="close"/>
                                        <psdi:tablebutton text="Delete"		buttontype="delete"/>
                                  </psdi:grid>

                            </psdi:grid>

                      </psdi:tabledetails>

                  </psdi:table>

	  </form>

	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\ias\main.jsp  -->

