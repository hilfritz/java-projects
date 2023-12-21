<!-- begin jsp\app\storeroom\itemsstor.jsp.   -->
<%--
*********************************************************************************************************
Name: itemsstor.jsp

Add Items  Form.
This page is used to add items to storerooms in the storeroom app.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Storerooms - Items </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>



	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="itemsstor.jsp?delayedValidation=mainForm">

		<psdi:grid id="grid2" colwidths="150,120,709" form="mainForm"  border="true" left="15" vspacing="-10" >
			<psdi:textinput label="Storeroom:" 		gridrow="1" gridcol="2" mboattribute="LOCATION"			mbosetid="rec"	 />
			<psdi:textinput							gridrow="1" gridcol="3" mboattribute="DESCRIPTION"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" />
		</psdi:grid>


		<psdi:table id="itemtable"
				mbosetid="inventory"
				rowsperpage="20"
				form="mainForm"
				mboname="INVENTORY"
				parentmbo="rec"
				relationship="JSP_INVENTORY"
				orderby="itemnum asc">

				  <psdi:tablebody norowmsg="No items found"		enablefilter="true">
				  <psdi:columndefinition description="Item"					dataattribute="itemnum"/>
				  <psdi:columndefinition description="Description"			dataattribute="item.description" sortable="false" showfilterfield="true"/>
				  <psdi:columndefinition description="Stock Category"		dataattribute="category" />
				  <psdi:columndefinition description="Standard Cost"		dataattribute="stdcost" />
				  <psdi:columndefinition description="Average Cost"			dataattribute="avgcost" />
				  <psdi:columndefinition description="Last Receipt Cost"	dataattribute="lastcost" />
				  <psdi:columndefinition description="Current Balance"		dataattribute="curbaltotal" sortable="false"/>
		</psdi:tablebody>


				<psdi:tabledetails>
						<psdi:grid id="grid3" colwidths="152,200,132,300" form="mainForm" gridpadding="10">
								<psdi:textinput label="Item:"					gridrow="2" gridcol="2" mbosetid="inventory"		mboattribute="itemnum"	  lookup="item" menutype="itemhier" applink="inventor"	defaultfocus="true"/>
								<psdi:textinput label="Description:"			gridrow="2" gridcol="4" mbosetid="inventory"  		mboattribute="item.description"	displaytype="DESCRIPTION" 	lookup="longdesc" readonly="true" longdescreadonly="true"/>
								<psdi:textinput label="Default Bin:"			gridrow="3" gridcol="2" mbosetid="inventory"		mboattribute="binnum"  />
								<psdi:textinput label="Stock Category:"			gridrow="3" gridcol="4" mbosetid="inventory"		mboattribute="category"  lookup="valuelist" />
								<psdi:textinput label="Standard Cost:"			gridrow="4" gridcol="2" mbosetid="inventory"		mboattribute="stdcost"  />
								<psdi:textinput label="Last Receipt Cost:"		gridrow="4" gridcol="4" mbosetid="inventory"		mboattribute="lastcost"  />
								<psdi:textinput label="Current Bin Balance:"	gridrow="5" gridcol="2" mbosetid="inventory"		mboattribute="curbal"  />
								<psdi:textinput label="Average Cost:"			gridrow="5" gridcol="4" mbosetid="inventory"		mboattribute="avgcost"  />

						</psdi:grid>
						<psdi:grid id="buttongrid2" buttons="3" colwidths="980" form="mainForm" >
								<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>
								<psdi:tablebutton text="Done"  		buttontype="close"/>
								<psdi:tablebutton text="Delete"		buttontype="delete"/>
						</psdi:grid>
				</psdi:tabledetails>
		</psdi:table>




	  </form>

	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\storeroom\itemsstor.jsp  -->

