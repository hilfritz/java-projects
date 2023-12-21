<!-- begin jsp\app\quickrep\qcmaterials.jsp. -->

<%--
*********************************************************************************************************
Name: qcmaterials.jsp

This is the include for the main page , materials tab.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="InvReserve"  parentmbo="rec"  relationship="SHOWINVRESERVE" classname="psdi.jsp.beans.MboSetBean" />

<psdi:grid id="grid4" left="17" vspacing="0" border="true" >
<br>
<psdi:table id="qcmaterials_table"
		mbosetid="QCMatusetrans"
		parentmbo="rec"
		relationship="SHOWACTUALMATERIAL"
		rowsperpage="6"
		form="mainForm2"
		tabletype="editable">

		<psdi:tablebody norowmsg="No materials found." enablefilter="true">

			 <psdi:columndefinition description="Task ID" 				dataattribute="actualstaskid" width="5%"/>
			 <psdi:columndefinition description="Item"					dataattribute="itemnum" width="5%"/>
			 <psdi:columndefinition description="Description"			dataattribute="description" sortable="false"	width="10%"/>
			 <psdi:columndefinition description="Rotating Equipment"	dataattribute="roteqnum" width="5%"/>
			 <psdi:columndefinition description="Storeroom"				dataattribute="storeloc" width="5%"/>
			 <psdi:columndefinition description="Quantity"				dataattribute="positivequantity" width="10%"/>
			 <psdi:columndefinition description="Bin"					dataattribute="binnum" width="10%"/>
			 <psdi:columndefinition description="Lot"					dataattribute="lotnum" width="10%"/>
			 <psdi:columndefinition description="Lot Type"				dataattribute="item.lottype" sortable="false" width="5%"/>

		 </psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="4" buttonwidth="150,150,150,80" form="mainForm2" >
			<psdi:button text="Select Materials" 			buttonlink="main.jsp?tabletab=qcmaterials&actions=selectmaterials" name="selectmaterials"/>
			<psdi:button text="Reserved Items" buttonlink="main.jsp?tabletab=qcmaterials&actions=qcmaterials"	name="plannedmaterials"/>
			<psdi:button text="Select Spare Parts" 	name="spareparts" action="equipparts" />
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>


		<psdi:tabledetails >

			<psdi:grid id="outergrid" colwidths="960"  form="mainForm2" gridpadding="10" border="true">
				<psdi:grid id="grid7" colwidths="100,100,110,110,300,130,100"  form="mainForm2" >
					<psdi:textinput label="Task ID:"			gridrow="1" 	gridcol="2" 	mboattribute="actualstaskid"		mbosetid="QCMatusetrans"  		displaytype="DEFAULT" 		lookup="wptask" 	defaultfocus="true" sizeintable="4"/>
					<psdi:textinput label="Item:" 			gridrow="1"	gridcol="4"	mboattribute="itemnum"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     	lookup="item" menutype="item" applink="item" 	dynamic="true"   secondapplink="inventor"/>
					<psdi:textinput title="Description:" 		gridrow="1"	gridcol="5"  	mboattribute="description"		mbosetid="QCMatusetrans"		displaytype="DESCRIPTION" 	lookup="longdesc"    dynamic="true"   sizeintable="45"/>
					<psdi:textinput label="Rotating Equipment:" 	gridrow="1"	gridcol="7"	mboattribute="roteqnum"			mbosetid="QCMatusetrans"		displaytype="DEFAULT" 		lookup="equipment"	menutype="eqloc" applink="equipmnt"     dynamic="true"    />
				</psdi:grid>

				<psdi:grid id="grid8" colwidths="100,100,110,110,100,100,120,210"  form="mainForm2" >
					<psdi:textinput label="Storeroom:"				gridrow="1"		gridcol="2" 	mboattribute="storeloc"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"  		lookup="storeroom" 	menutype="normal" applink="storeroom"  dynamic="true"   />
					<psdi:textinput label="Bin:" 					gridrow="1"		gridcol="4" 	mboattribute="binnum"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"   sizeintable="7"/>
					<psdi:textinput label="Lot:" 					gridrow="1"		gridcol="6" 	mboattribute="lotnum"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"    		dynamic="true"   							sizeintable="9"/>
					<psdi:textinput label="Lot Type:" 				gridrow="1"		gridcol="8" 	mboattribute="item.lottype"		mbosetid="QCMatusetrans"		displaytype="DEFAULT" 		lookup="valuelist"     	dynamic="true"   sizeintable="5"/>

					<psdi:textinput label="Quantity:" 				gridrow="2"		gridcol="2"		mboattribute="positivequantity"	mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"   sizeintable="7"/>
					<psdi:textinput label="Unit Cost:"  			gridrow="2"		gridcol="4"		mboattribute="unitcost"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"   />
					<psdi:textinput label="Line Cost:" 				gridrow="2"		gridcol="6"  	mboattribute="linecost"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"  />
					<psdi:checkbox  label="Outside?" 				gridrow="2"		gridcol="8" 	mboattribute="outside"			mbosetid="QCMatusetrans"		mboattribute="item.outside"		  dynamic="true"   />

					<psdi:textinput label="Category:"  				gridrow="3"		gridcol="2" 	mboattribute="inventory.category"			mbosetid="QCMatusetrans"		displaytype="DEFAULT" 		lookup="valuelist"     	dynamic="true"  />
					<psdi:textinput label="Issue Type:" 			gridrow="3"		gridcol="4" 	mboattribute="issuetype"		mbosetid="QCMatusetrans"		displaytype="DEFAULT"     	lookup="valuelist" 		dynamic="true"   />
				</psdi:grid>

				<psdi:grid id="grid9" colwidths="100,110,300,240,190"  form="mainForm2" >
					<psdi:textinput label="Location:" 				gridrow="1"		gridcol="2" 	mboattribute="location"			mbosetid="QCMatusetrans"		displaytype="DEFAULT" 		lookup="locations" menutype="EQLOC" applink="location"    dynamic="true"   />
					<psdi:textinput title="Location Description:" 	gridrow="1" 		gridcol="3"	mboattribute="location.description" 	mbosetid="QCMatusetrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Equipment:" 			gridrow="2"		gridcol="2" 		mboattribute="eqnum"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     	lookup="equipment"		dynamic="true" 	 menutype="EQLOC" applink="equipmnt"/>
					<psdi:textinput title="Equipment Description:" 	gridrow="2" 		gridcol="3"	mboattribute="equipment.description" 	mbosetid="QCMatusetrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Issue To:" 				gridrow="2"		gridcol="5" 	mboattribute="issueto"			mbosetid="QCMatusetrans"		displaytype="DEFAULT" 		lookup="labor" menutype="normal" applink="labor"    dynamic="true"   />
				</psdi:grid>

				<psdi:grid id="grid10" colwidths="100,100,110,100,140,120,120,120"  form="mainForm2" >
					<psdi:textinput label="Requisition:" 			gridrow="1"		gridcol="2" 	mboattribute="mrnum"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"   />
					<psdi:textinput label="Requisition Line:" 		gridrow="1"		gridcol="4" 	mboattribute="mrlinenum"		mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"   />
					<psdi:textinput label="GL Debit Account:" 		gridrow="1"		gridcol="6" 	mboattribute="gldebitacct"		mbosetid="QCMatusetrans"		displaytype="GLACCOUNT" lookup="glnavigator" dynamic="true"   />
					<psdi:textinput label="GL Credit Account:"		gridrow="1" 		gridcol="8" 	mboattribute="glcreditacct"		mbosetid="QCMatusetrans"		displaytype="GLACCOUNT"     lookup="glnavigator" 	dynamic="true"   />

					<psdi:textinput label="Entered By:" 			gridrow="2"		gridcol="2"		mboattribute="enterby"			mbosetid="QCMatusetrans"		displaytype="DEFAULT"     							dynamic="true"   />
					<psdi:textinput label="Entered Date:" 			gridrow="2"		gridcol="4"  	mboattribute="actualdate"		mbosetid="QCMatusetrans"		displaytype="DATETIME"    	lookup="datelookup" 	dynamic="true"  />
					<psdi:textinput label="Transaction Date:" 		gridrow="2"		gridcol="6"   	mboattribute="transdate"			mbosetid="QCMatusetrans"		displaytype="DATETIME"    	 	dynamic="true"   />
				</psdi:grid>
				<psdi:grid id="TblButtons2"  buttons="3" form="mainForm2" >
						<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
			</psdi:grid>
		</psdi:tabledetails>

</psdi:table>

<br>
</psdi:grid>
<!-- end jsp\app\quickrep\qcmaterials.jsp. -->

