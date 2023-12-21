<!-- begin jsp\app\inventor\whereused.jsp.   -->
<%--
*********************************************************************************************************
Name: whereused.jsp

inventor where used Form.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>

<head>
<title>MAXIMO - Inventory - Where Used</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="whereused.jsp?delayedValidation=mainForm">

<psdi:grid id="grid3" colwidths="90,105,300,485" form="mainForm"  border="true" left="15" vspacing="-10">
      <psdi:textinput label="Item:"			gridrow="1" gridcol="2"	title="Item"				mboattribute="itemnum"				mbosetid="rec"		displaytype="DEFAULT"		menutype="item"/>
      <psdi:textinput 						gridrow="1" gridcol="3"	title="Item Description"	mboattribute="item.description"	 		mbosetid="rec"		displaytype="DESCRIPTION"	lookup="longdesc"  readonly="true"/>
</psdi:grid>

<psdi:table id="item_table"
    mbosetid="WHEREUSED"
    scope="sacontext"
    startrow="0"
    rowsperpage="14"
    tabletype="editable"
    form="mainForm"
    title="Used On"
    parentmbo="rec"
    relationship="WHEREUSED">

    <psdi:tablebody norowmsg="No uses found."	>
          <psdi:columndefinition description="Equipment"  		dataattribute="eqnum" 		sortable="false"/>
          <psdi:columndefinition description="Description"  	dataattribute="WHEREUSEDEQUIPMENT.description" sortable="false"/>
          <psdi:columndefinition description="Quantity"  		dataattribute="quantity" sortable="false"/>
          <psdi:columndefinition description="Remark"  			dataattribute="remarks" sortable="false"/>
    </psdi:tablebody>

    <psdi:grid id="Tblbuttons1" buttons="1">
          <psdi:tablebutton text="New Row" buttontype="new"/>
    </psdi:grid>

    <psdi:tabledetails>
          <psdi:grid id="grid3" colwidths="150,100,300,430" form="mainForm"  border="true">
          <!-- Row One -->
                <psdi:textinput label="Equipment:"	gridrow="1" gridcol="2" 	title="Table Window Equipment Number"		mbosetid="WHEREUSED"		mboattribute="eqnum"		  																		displaytype="DEFAULT"	  				menutype="eqloc" lookup="equipment" applink="equipmnt" defaultfocus="true" required="true"	/>
                <psdi:textinput label="Description:"gridrow="1" gridcol="4" 	title="Table Window Equipment Description"	mbosetid="WHEREUSED"		mboattribute="WHEREUSEDEQUIPMENT.description"	displaytype="DESCRIPTION"	  lookup="longdesc"	 longdescreadonly="true" readonly="true"/>
                <psdi:textinput label="Quantity:"	gridrow="2" gridcol="2" 	title="Table Window Quantity"				mbosetid="WHEREUSED"		mboattribute="quantity"																			displaytype="DEFAULT"	  				/>
				<psdi:textinput label="Remark:"		gridrow="2" gridcol="4" 	title="Table Window Equipment Remark"		mbosetid="WHEREUSED"		mboattribute="remarks"							displaytype="DESCRIPTION"	/>
                <psdi:grid id="TblButtons2"  buttons="3" form="mainForm" top="50">
                      <psdi:tablebutton text="New Row" buttontype="new"		default="true"/>
                      <psdi:tablebutton text="Done" buttontype="close"/>
                      <psdi:tablebutton text="Delete"		buttontype="delete"/>
                </psdi:grid>

          </psdi:grid>
    </psdi:tabledetails>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\inventor\whereused.jsp  -->

