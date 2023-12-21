<!-- begin jsp\app\inventor\transfercuritem.jsp. -->
<%--
*********************************************************************************************************
Name: transfercuritem.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inventor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="TRANSFERCURITEM" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
	<title>MAXIMO - Inventory - Transfer Current Item</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Transfer Current Item" />

<%@ include file="../../common/system/menubar.jsp" %>


<form name="mainForm" method="post" action="transfercuritem.jsp">


	<psdi:grid id="grid4" colwidths="180,150,150,150,150,200"titlealign="center"	title="Storeroom" titlealign="center"  form="mainForm"		 border="true"	 >
		<psdi:textinput label="Item:"						gridrow="1" gridcol="2"	mboattribute="itemnum"		   title="Item"					mbosetid="virtualset"	displaytype="DEFAULT"		readonly="true"/>
		<psdi:textinput label="Description:" 				gridrow="1" gridcol="4"	mboattribute="item.description" title="Item Description"		mbosetid="rec"	displaytype="DESCRIPTION"	readonly="true"/>
	</psdi:grid>

		<psdi:grid id="grid3" colwidths="180,150,150,150,150,200" form="mainForm" border="true"	title="Details"	titlealign="center">

			<psdi:textinput label="Quantity:"			gridrow="1" gridcol="2"	title="quantity"					mboattribute="quantity"				  		mbosetid="virtualset"		displaytype="DEFAULT"		 defaultfocus="true"/>
			<psdi:textinput label="Unit Cost:"			gridrow="1" gridcol="4"	title="UNITCOST"					mboattribute="UNITCOST"				  		mbosetid="virtualset"		displaytype="DEFAULT"		 />
			<psdi:textinput label="Line Cost:"			gridrow="1" gridcol="6"	title="LINECOST"					mboattribute="LINECOST"				  		mbosetid="virtualset"		displaytype="DEFAULT"		 />

			<psdi:textinput label="From Storeroom:"		gridrow="2" gridcol="2"	title="From Storeroom"				mboattribute="FROMSTORELOC"		       		mbosetid="virtualset"		displaytype="DEFAULT"		readonly="true"	/>
			<psdi:textinput label="From Bin:"  			gridrow="2" gridcol="4"	title="From Bin"					mboattribute="FROMBIN"		       			mbosetid="virtualset"		displaytype="DEFAULT"		 lookup="binnum"/>
			<psdi:textinput label="From Lot:"  			gridrow="2" gridcol="6"	title="From Lot"					mboattribute="FROMLOT"				   		mbosetid="virtualset"		displaytype="DEFAULT"		 lookup="invballot"/>


			<psdi:textinput label="To Storeroom:"	 	gridrow="3" gridcol="2"	title="To Storeroom"  				mboattribute="TOSTORELOC"				  	mbosetid="virtualset"		displaytype="DEFAULT"		lookup="storeroom"		menutype="normal" applink="storeroom"/>
			<psdi:textinput label="To Bin:"				gridrow="3" gridcol="4"	title="From Bin"					mboattribute="TOBIN"		       			mbosetid="virtualset"		displaytype="DEFAULT"		 lookup="binnum"/>
			<psdi:textinput label="To Lot:"				gridrow="3" gridcol="6"	title="To Lot"						mboattribute="TOLOT"				  	 	mbosetid="virtualset"		displaytype="DEFAULT"		 lookup="invballot"/>

			<psdi:textinput label="To Site:"	 		gridrow="4" gridcol="2"	title="To Site"  					mboattribute="TOSITEID"					  	mbosetid="virtualset"		displaytype="DEFAULT"		lookup="site"			menutype="normal"/>

			<psdi:textinput label="GL Debit Account:" 	gridrow="6" gridcol="2"	title="GL DEBIT ACCOUNT"		 	mboattribute="GLDEBITACCT"				  	mbosetid="virtualset"		displaytype="GLACCOUNT"	lookup="glnavigator"	 />
			<psdi:textinput label="GL Credit Account:" 	gridrow="6" gridcol="4"	title="GL CREDIT ACCOUNT" 			mboattribute="GLCREDITACCT"			  		mbosetid="virtualset"		displaytype="GLACCOUNT"	lookup="glnavigator"	 />
			<psdi:textinput label="Memo:" 				gridrow="7" gridcol="2"	title="MEMO"					 	mboattribute="MEMO"						  	mbosetid="virtualset"		displaytype="DESCRIPTION"		 />

				<psdi:grid id="grid10" buttons="2" form="mainForm"  top="170"  >
					<psdi:button text="OK" name="ok" default="true" clickmessage="Item has been Transferred"/>
					<psdi:button text="Cancel" name="cancel" />
				</psdi:grid>
		</psdi:grid>









</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\inventor\transfercuritem.jsp. -->