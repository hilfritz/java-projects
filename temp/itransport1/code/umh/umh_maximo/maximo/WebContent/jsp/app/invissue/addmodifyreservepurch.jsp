<!-- begin jsp\app\invissue\addmodifyreservepurch.jsp. -->
<%--
*********************************************************************************************************
Name: addmodifyreservations.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invissue.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="addmodres"  		mboname="LOCATIONS"			parentmbo="rec" 					relationship="INVRESERVE" 				classname="psdi.jsp.beans.MboSetBean" 	actionset="true" />

<psdi:handlerequest classname="psdi.jsp.app.invissue.AddModReservations" />


<html>

<head>
	<title>MAXIMO - Issues And Transfers - Add/Modify Reservations</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Add/Modify Reservations" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click the &nbsp<IMG border="0" SRC="../../images/qf_find.gif"> icon.</li>
				<li>To view or modify the details of an existing reservation, select the 			 
					<img border="0" SRC="../../images/img_row_unselect.gif"> icon next to the row. 
				</li>
				<li>To create a new  reservation, click on <b> New Row</b>. </li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="addmodifyreservepurch.jsp">

<psdi:grid id="grid4" left="15" border="true"   >
<br>
 			<psdi:table id="invreserve_Table"
				mbosetid="addmodres"
				scope="sacontext"
				rowsperpage="18"
				tabletype="editable"
				form="mainForm"
				width="962">

				<psdi:tablebody norowmsg="No inventory reservations found."	enablefilter="open"	>
						<psdi:columndefinition description="Item" 					 	dataattribute="itemnum" 			sortable="true" width="10%"/>
						<psdi:columndefinition description="Description"  		  	 	dataattribute="item.description"	sortable="false" width="22%"	showfilterfield="true"/>
						<psdi:columndefinition description="Quantity to be Issued" 	  	dataattribute="reservedqty"  		sortable="true" width="20%"/>
						<psdi:columndefinition description="PO"  	   		 			dataattribute="ponum" 				sortable="true"	width="8%"/>
						<psdi:columndefinition description="Requested By"  	   		 	dataattribute="requestedby" 	  	sortable="true" width="12%"/>
						<psdi:columndefinition description="Requisition" 	  	 	 	dataattribute="mrnum" 	  			sortable="true" width="12%"/>
						<psdi:columndefinition description="Required Date" 	   		 	dataattribute="requireddate"	  	sortable="true" width="10%"/>
				</psdi:tablebody>

				<psdi:grid id="Tblbuttons1" buttons="1">
					<psdi:tablebutton text="New Row" buttontype="new"/>
				</psdi:grid>


				<psdi:tabledetails>
					<psdi:grid id="grid5" colwidths="174,150,110,328,100,100" form="mainForm" 	left="9"	border="true">
						<psdi:textinput label="Item:"					gridrow="1" gridcol="2" title="Item"						mbosetid="addmodres"		mboattribute="itemnum"														displaytype="DEFAULT"		 				lookup="item" 				menutype="item" 	applink="item" 	secondapplink="inventor"	defaultfocus="true"	/>
						<psdi:textinput label="Description:"			gridrow="1" gridcol="4" title="Item Description"			mbosetid="addmodres"		mboattribute="item.description"					displaytype="DESCRIPTION"			lookup="longdesc" longdescreadonly="true" 			readonly="true"	sizeintable="30"/>

						<psdi:textinput label="Storeroom:"				gridrow="2" gridcol="2" title="Location"					mbosetid="addmodres"		mboattribute="location"													displaytype="DEFAULT"		 				lookup="locations" 		 menutype="normal"	applink="storeroom"		/>
						<psdi:textinput label="Remarks:"				gridrow="2" gridcol="4" mbosetid="addmodres"				mboattribute="description"	displaytype="DESCRIPTION"			lookup="longdesc" />

						<psdi:textinput label="PO:"						gridrow="3" gridcol="2" title="Purchase Order"				mbosetid="addmodres"		mboattribute="ponum"																displaytype="DEFAULT"		 				menutype="normal" 				applink="po"	lookup="po"	/>
						<psdi:textinput label="Description:"			gridrow="3" gridcol="4" title="Purchase Order Description" 	mbosetid="addmodres"		mboattribute="po.DESCRIPTION"			displaytype="DESCRIPTION"			lookup="longdesc" longdescreadonly="true" 			readonly="true"/>

						<psdi:textinput label="Quantity To Be Issued:" 	gridrow="4" gridcol="2" title="Quantity To Be Issued"		mbosetid="addmodres"		mboattribute="reservedqty" 					/>
						<psdi:textinput label="Required Date:"   		gridrow="4" gridcol="4" title="Required Date"		  		mbosetid="addmodres"		mboattribute="requireddate"										displaytype="DATETIME"		 				lookup="datelookup" />

						<psdi:textinput label="Issued Quantity:"   		gridrow="5" gridcol="2" title="Issued Quantity"		  		mbosetid="addmodres"		mboattribute="actualqty"											displaytype="DEFAULT"		 				/>
						<psdi:textinput label="PO Line:"		 		gridrow="5" gridcol="4" title="Purchase Order Line Number"	mbosetid="addmodres"		mboattribute="polinenum"		   		displaytype="DEFAULT"		 />

						<psdi:textinput label="Requisition:" 		 	gridrow="6" gridcol="2" title="Requisition Number"  		mbosetid="addmodres"		mboattribute="mrnum"																displaytype="DEFAULT"		 					lookup="mr" />
						<psdi:textinput label="Requisition Line:"  		gridrow="6" gridcol="4" title="Requisition Line"  			mbosetid="addmodres"		mboattribute="mrlinenum"												displaytype="DEFAULT"		 					/>

						<psdi:textinput label="Requested By:"   		gridrow="7" gridcol="2" title="Requested By"		  		mbosetid="addmodres"		mboattribute="requestedby"										displaytype="DEFAULT"		 		/>
						<psdi:textinput label="Requested Date:"   		gridrow="7" gridcol="4" title="Requested Date"		  		mbosetid="addmodres"		mboattribute="requesteddate"									displaytype="DATETIME"		 		lookup="datelookup" sizeintable="10"	sizeintable="10"/>

						<psdi:grid id="TblButtons2"  colwidths="962" buttons="3" form="mainForm" top="160" >
							<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/>
							<psdi:tablebutton text="Done" 		buttontype="close"/>
							<psdi:tablebutton text="Delete"		buttontype="delete"/>
						</psdi:grid>
					</psdi:grid>
				</psdi:tabledetails>

			</psdi:table>

		<psdi:grid id="grid6" buttons="2" form="mainForm" colwidths="980" left="0">
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>

</psdi:grid>

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\invissue\addmodifyreservations.jsp. -->
