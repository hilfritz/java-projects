<!-- begin jsp\app\storeroom\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Storeroom Main Form.
This page is used to create a new storeroom, view an existing storeroom, and edit one.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.storeroom.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.storeroom.Actions" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 

<html>

  <head>
  <title>MAXIMO - Storerooms - Storeroom </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>

	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  

			<psdi:grid id="grid1"  border="true" height="460" left="15" vspacing="-10">
				<psdi:grid id="grid2" colwidths="220,120,422" form="mainForm"   >
					<psdi:textinput label="Storeroom:" 	gridrow="1" gridcol="2" mboattribute="LOCATION"			mbosetid="rec"  />
					<psdi:textinput						gridrow="1" gridcol="3" mboattribute="DESCRIPTION"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc" />
				</psdi:grid>

				<psdi:grid id="grid3" colwidths="220,120,200,290" form="mainForm"   >
				
					<psdi:textinput label="Inventory Control A/C:" 			gridrow="1" gridcol="2" 	mbosetid="rec"		mboattribute="controlacc"		displaytype="GLACCOUNT" lookup="glnavigator" />
					<psdi:textinput label="Shrinkage Cost A/C:" 			gridrow="1" gridcol="4" 	mbosetid="rec"		mboattribute="shrinkageacc"		displaytype="GLACCOUNT" lookup="glnavigator" />
					
					<psdi:textinput label="Cost Adjustment GL A/C:" 		gridrow="2" gridcol="2" 	mbosetid="rec"		mboattribute="invcostadjacc"		displaytype="GLACCOUNT" lookup="glnavigator" />		
					<psdi:textinput label="Invoice Price Variance A/C:" 		gridrow="2" gridcol="4" 	mbosetid="rec"		mboattribute="invoicevaracc"		displaytype="GLACCOUNT" lookup="glnavigator" />
					
					<psdi:textinput label="Receipt Price Variance A/C:" 		gridrow="3" gridcol="2" 	mbosetid="rec"		mboattribute="receiptvaracc"		displaytype="GLACCOUNT" lookup="glnavigator" />
					<psdi:textinput label="Currency Variance A/C:" 			gridrow="3" gridcol="4"  	mbosetid="rec"		mboattribute="curvaracc"		displaytype="GLACCOUNT" lookup="glnavigator" />
					
					<psdi:textinput label="Purchase Variance A/C:" 			gridrow="4" gridcol="2"  	mbosetid="rec"		mboattribute="purchvaracc"		displaytype="GLACCOUNT" lookup="glnavigator" />
					<psdi:checkbox	label="Default Storeroom?" 			gridrow="4" gridcol="4" 	mbosetid="rec"		mboattribute="isdefault" />
					
					<psdi:textinput label="Recent Lead Time Weight in %:" 		gridrow="5" gridcol="2" 	mbosetid="rec"		mboattribute="newpercent"		displaytype="DEFAULT" />
					
					<psdi:textinput label="Ship To Contact:" 			gridrow="6" gridcol="2"  	mbosetid="rec"  	mboattribute="shiptolaborcode"		displaytype="DEFAULT" lookup="labor" />
					<psdi:textinput title="Ship To Contact Description" 		gridrow="6" gridcol="3" 	mbosetid="rec"  	mboattribute="laborshipto.name"		displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" /> 

					<psdi:textinput label="Ship To Address Code:"			gridrow="7" gridcol="2" 	mbosetid="rec"  	mboattribute="shiptoaddresscode"	displaytype="DEFAULT" lookup="address" /> 
					<psdi:textinput title="Ship To Address Code Description" 	gridrow="7" gridcol="3" 	mbosetid="rec"  	mboattribute="addressshipto.description"	displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" /> 

					<psdi:textinput label="Bill To Contact:" 			gridrow="8" gridcol="2"  	mbosetid="rec"  	mboattribute="billtolaborcode"		displaytype="DEFAULT" lookup="labor" />
					<psdi:textinput title="Bill To Contact Description"		gridrow="8" gridcol="3"		mbosetid="rec"  	mboattribute="laborbillto.name"		displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" /> 

					<psdi:textinput label="Bill To Address Code:"			gridrow="9" gridcol="2"  	mbosetid="rec"  	mboattribute="billtoaddresscode"	displaytype="DEFAULT" lookup="address" />
					<psdi:textinput title="Bill To Address Code Description" 	gridrow="9" gridcol="3"  	mbosetid="rec" 		mboattribute="addressbillto.description"	displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" />

				</psdi:grid>
			
			</psdi:grid>

	  </form>

	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>		

<!--end jsp\app\storeroom\main.jsp  -->
				
