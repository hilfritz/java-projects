<!-- begin jsp\app\sgtwocm\acmaterials.jsp. -->

<%--
*********************************************************************************************************
Name: pllabor.jsp

This is the include for the plans page , labor tab.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:usembosetbean scope="sacontext" id="InvReserve"  parentmbo="rec"  relationship="SHOWINVRESERVE" classname="psdi.jsp.beans.MboSetBean" />

<psdi:grid id="grid4" left="17" border="true" vspacing="0">
<br>
<psdi:table id="acmaterials_table"
		mbosetid="Matusetrans"
		parentmbo="rec"
		relationship="SHOWACTUALMATERIAL"
		rowsperpage="6"
		tabletype="editable"
		form="mainForm2">

		<psdi:tablebody norowmsg="No materials found." enablefilter="true">

		 <psdi:columndefinition description="Task ID" 		dataattribute="actualstaskid" 		 sortable="false"/>
		 <psdi:columndefinition description="Item"			dataattribute="itemnum" 			/>
		 <psdi:columndefinition description="Description"		dataattribute="description"/>
		 <psdi:columndefinition description="Issue Type"		dataattribute="issuetype" 			/>
		 <psdi:columndefinition description="Storeroom"		dataattribute="storeloc" 			/>
		 <psdi:columndefinition description="Quantity"		dataattribute="positivequantity" 	/>
		 <psdi:columndefinition description="Bin"			dataattribute="binnum" 				/>
		 <psdi:columndefinition description="Lot"			dataattribute="lotnum" 				/>
		 <psdi:columndefinition description="Lot Type"		dataattribute="item.lottype" sortable="false" />

		 </psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="4"  left="8"  buttonwidth="125,125,150,80"  form="mainForm2" >
			<psdi:button text="Select Materials" 			buttonlink="actuals.jsp?tabletab=acmaterials&actions=selectmaterialsonactuals" name="selectmaterialsonactuals"/>
			<psdi:button text="Reserved Items" buttonlink="actuals.jsp?tabletab=acmaterials&actions=selresitems"	name="invreserve"/>
			<psdi:button text="Select Spare Parts" buttonlink="actuals.jsp?tabletab=acmaterials&actions=equipparts"	name="equipparts"/>
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>


		<psdi:tabledetails >

			<psdi:grid id="outergrid" colwidths="960"  form="mainForm2" gridpadding="10" border="true">
				<psdi:grid id="grid7" colwidths="100,100,110,110,300,130,100"  form="mainForm2" >
					<psdi:textinput label="Task ID:"				gridrow="1" 		gridcol="2" 	mboattribute="actualstaskid"				mbosetid="Matusetrans"  lookup="wptask" 	defaultfocus="true" sizeintable="4"/>
					<psdi:textinput label="Item:" 				gridrow="1"		gridcol="4"		mboattribute="itemnum"				mbosetid="Matusetrans"	lookup="item" menutype="ITEM" applink="item" 	dynamic="true"  secondapplink="inventor"/>
					<psdi:textinput title="Description:" 			gridrow="1"		gridcol="5"  	mboattribute="description"				mbosetid="Matusetrans"	displaytype="DESCRIPTION"	lookup="longdesc"    dynamic="true"   sizeintable="30"/>
					<psdi:textinput label="Rotating Equipment:" 		gridrow="1"		gridcol="7"		mboattribute="roteqnum"				mbosetid="Matusetrans"	menutype="eqloc" applink="equipmnt"  lookup="equipment"  dynamic="true"    />
				</psdi:grid>

				<psdi:grid id="grid8" colwidths="100,100,110,110,100,100,120,210"  form="mainForm2" >
					<psdi:textinput label="Storeroom:"				gridrow="1"		gridcol="2" 	mboattribute="storeloc"				mbosetid="Matusetrans"	lookup="storeroom"  menutype="normal" applink="storeroom" dynamic="true"   />
					<psdi:textinput label="Bin:" 					gridrow="1"		gridcol="4" 	mboattribute="binnum"				mbosetid="Matusetrans"	dynamic="true"   lookup="binnum"/>
					<psdi:textinput label="Lot:" 					gridrow="1"		gridcol="6" 	mboattribute="lotnum"				mbosetid="Matusetrans"	dynamic="true"   lookup="invballot"/>
					<psdi:textinput label="Lot Type:" 				gridrow="1"		gridcol="8" 	mboattribute="item.lottype"			mbosetid="Matusetrans"	lookup="valuelist"     dynamic="true"   sizeintable="8"/>

					<psdi:textinput label="Quantity:" 				gridrow="2"		gridcol="2"		mboattribute="positivequantity"	mbosetid="Matusetrans"	dynamic="true"    sizeintable="9"/>
					<psdi:textinput label="Unit Cost:"  			gridrow="2"		gridcol="4"		mboattribute="unitcost"			mbosetid="Matusetrans"	dynamic="true"   />
					<psdi:textinput label="Line Cost:" 			gridrow="2"		gridcol="6"  	mboattribute="linecost"				mbosetid="Matusetrans"	dynamic="true"  />
					<psdi:checkbox  label="Outside?" 				gridrow="2"		gridcol="8" 	mboattribute="outside"				mbosetid="Matusetrans"	    	dynamic="true"   />

					<psdi:textinput label="Category:"  			gridrow="3"		gridcol="2" 	mboattribute="inventory.category"		mbosetid="Matusetrans"	lookup="valuelist"     dynamic="true"  />
					<psdi:textinput label="Issue Type:" 			gridrow="3"		gridcol="4" 	mboattribute="issuetype"				mbosetid="Matusetrans"	lookup="valuelist" dynamic="true"   />
				</psdi:grid>

				<psdi:grid id="grid9" colwidths="100,110,300,240,190"  form="mainForm2" >
					<psdi:textinput label="Location:" 				gridrow="1"		gridcol="2" 	mboattribute="location"				mbosetid="Matusetrans"	lookup="locations" menutype="EQLOC" applink="location"    dynamic="true"   />
					<psdi:textinput title="Location Description:" 	gridrow="1" 		gridcol="3"	mboattribute="location.description" 		mbosetid="Matusetrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Equipment:" 			gridrow="2"		gridcol="2" 	mboattribute="eqnum"				mbosetid="Matusetrans"	dynamic="true" lookup="equipment" menutype="EQLOC" applink="equipmnt"/>
					<psdi:textinput title="Equipment Description:" 	gridrow="2" 		gridcol="3"	mboattribute="equipment.description" 		mbosetid="Matusetrans"   	displaytype="DESCRIPTION"  lookup="longdesc"  readonly="true" longdescreadonly="true"/>
					<psdi:textinput label="Issue To:" 				gridrow="2"		gridcol="5" 	mboattribute="issueto"				mbosetid="Matusetrans"	lookup="labor" menutype="normal" applink="labor"    dynamic="true"   />
				</psdi:grid>

				<psdi:grid id="grid10" colwidths="100,100,110,100,120,100,120,160"  form="mainForm2" >
					<psdi:textinput label="Requisition:" 			gridrow="1"		gridcol="2" 	mboattribute="mrnum"				mbosetid="Matusetrans"	dynamic="true"   />
					<psdi:textinput label="Requisition Line:" 		gridrow="1"		gridcol="4" 	mboattribute="mrlinenum"				mbosetid="Matusetrans"	dynamic="true"   />
					<psdi:textinput label="GL Debit Account:" 		gridrow="1"		gridcol="6" 	mboattribute="gldebitacct"			mbosetid="Matusetrans"	displaytype="GLACCOUNT" lookup="glnavigator" dynamic="true"   />
					<psdi:textinput label="GL Credit Account:"		gridrow="1" 		gridcol="8" 	mboattribute="glcreditacct"			mbosetid="Matusetrans"	displaytype="GLACCOUNT" lookup="glnavigator" dynamic="true"   />

					<psdi:textinput label="Entered By:" 			gridrow="2"		gridcol="2"	mboattribute="enterby"				mbosetid="Matusetrans"	dynamic="true"   />
					<psdi:textinput label="Entered Date:" 			gridrow="2"		gridcol="4"  	mboattribute="actualdate"			mbosetid="Matusetrans"	displaytype="DATETIME"  dynamic="true"  />
					<psdi:textinput label="Transaction Date:" 		gridrow="2"		gridcol="6"   	mboattribute="transdate"			mbosetid="Matusetrans"	displaytype="DATETIME"  dynamic="true"   />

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
<!-- end jsp\app\sgtwocm\acmaterials.jsp. -->

