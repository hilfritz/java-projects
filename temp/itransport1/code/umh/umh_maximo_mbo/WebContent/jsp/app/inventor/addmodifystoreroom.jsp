<!-- begin jsp\app\inventor\addmodifystoreroom.jsp. -->
<%-- 
*********************************************************************************************************
Name: addmodifystoreroom.jsp
		

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<html>

<head>
	<title>Inventory -  Add Modify Storeroom</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
  
		   
<%-- Menu Bar --%>
<psdi:dialogtitle title="Add Modify Storeroom" /> 

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="addmodifystoreroom.jsp">       
<psdi:grid id="grid1" left="14" border="true" height="130" colwidths="800">

	<psdi:table id="locations_table" 
		mbosetid="locations"
		scope="sacontext" 
		startrow="0" 
		rowsperpage="6" 
		tabletype="editable"
		title="Storerooms"
		mboname="INVENTORY"
		relationship="LOCATIONS"		
		width="970">
		
		
		<psdi:tablebody norowmsg="No Hazardous Materials Found.">  
			<psdi:columndefinition description="Location"   						dataattribute="location" 		width="10%"/> 
		    <psdi:columndefinition description="Description"  						dataattribute="description"		width="25%"/>
		    <psdi:columndefinition description="Inventory Control Account"  		dataattribute="controlacc"		width="15%"/>
		    <psdi:columndefinition description="Receipts Price Variance Account"  	dataattribute="receiptvaracc"	width="15%"/>
		    <psdi:columndefinition description="Invoice Price Variance Account"  	dataattribute="invoicevaracc"	width="15%"/>
		    <psdi:columndefinition description="Shrinkage Cost Account"  			dataattribute="shrinkageaccount"width="15%"/>
			
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" colwidths="940" left="15" buttonwidth="100">
			<psdi:tablebutton text="New Row" buttontype="new"/> 
		</psdi:grid>


		<psdi:tabledetails>
					<psdi:grid id="grid3" colwidths="220,100,80,210,300,30" form="mainForm" gridpadding="10">
						<psdi:textinput label="Location:"									gridrow="2" gridcol="2" title="Location"							mbosetid="locations"   	mboattribute="location"							displaytype="DEFAULT"						defaultfocus="true" />
						<psdi:textinput label="Description:"		 						gridrow="2" gridcol="5" title="Description"							mbosetid="locations"   	mboattribute="description"	  			displaytype="DESCRIPTION"				lookup="longdesc"		/>

						<psdi:textinput label="Inventory Control Account:" 					gridrow="3" gridcol="2" title="Inventory Control Account"			mbosetid="locations"   	mboattribute="controlacc"	   		displaytype="GLACCOUNT"						lookup="glnavigator" />
						<psdi:textinput label="Receipts Price Variance Account:"		  	gridrow="3" gridcol="5" title="Receipts Price Variance Account"		mbosetid="locations"   	mboattribute="receiptvaracc"	 			displaytype="GLACCOUNT"						lookup="glnavigator"/>

						<psdi:textinput label="Invoice Price Variance Account:" 			gridrow="4" gridcol="2" title="Invoice Price Variance Account"		mbosetid="locations"   	mboattribute="invoicevaracc"	   displaytype="GLACCOUNT"						lookup="glnavigator" />
						<psdi:textinput label="Shrinkage Cost Account:"					  	gridrow="4" gridcol="5" title="Shrinkage Cost Account"				mbosetid="locations"   	mboattribute="shrinkageacc"	  		displaytype="GLACCOUNT"						lookup="glnavigator"/>

						<psdi:textinput label="Inventory Cost Adjustment Account:" 			gridrow="5" gridcol="2" title="Inventory Cost Adjustment Account"	mbosetid="locations"   	mboattribute="invcostadjacc"	   displaytype="GLACCOUNT"						lookup="glnavigator" />
						<psdi:textinput label="Currency Variance Account:"				  	gridrow="5" gridcol="5" title="Currency Variance Account"			mbosetid="locations"   	mboattribute="curvaracc"			  	displaytype="GLACCOUNT"						lookup="glnavigator"/>

						<psdi:textinput label="Purchase Variance Account:"				  	gridrow="6" gridcol="2" title="Purchase Variance Account"			mbosetid="locations"   	mboattribute="purchvaracc"			  	displaytype="GLACCOUNT"						lookup="glnavigator"/>

					</psdi:grid>

					<psdi:grid id="TblButtons2" left="14" colwidths="940" buttons="4" buttonwidth="100" form="mainForm"> 
						<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/> 
						<psdi:tablebutton text="Done"	 	buttontype="close"/>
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

<!-- end jsp\app\inventor\addmodifystoreroom.jsp. -->