<!-- begin jsp\app\location\saferel.jsp.   -->
<%--
*********************************************************************************************************
Name: hazmat.jsp

Location Safety Related Form.


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm2" method="post" action="safepl.jsp">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true" >
		<psdi:table id="hazardous_table"
			mbosetid="sprelate"
			parentmbo="rec"
			relationship="SPRELATEDASSETLOC"
			scope="sacontext"
			rowsperpage="6"
			tabletype="editable"
			form="mainForm2">
		&nbsp;
		<psdi:tablebody norowmsg="No safety-related assets found."	enablefilter="true">
			<psdi:columndefinition description="Location" 				 	dataattribute="relatedlocation" />
			<psdi:columndefinition description="Equipment" 				 	dataattribute="relatedequipment"/>
			<psdi:columndefinition description="Description" 				dataattribute="relassetdescription"		sortable="n"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm2">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>


		<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="110,110,300,440" form="mainForm2"  gridpadding="15"	border="true">
				<psdi:textinput label="Location:"				gridrow="1" gridcol="2" 	mbosetid="sprelate"  	mboattribute="relatedlocation"						displaytype="DEFAULT"			lookup="locations" 		menutype="EQLOC"/>
				<psdi:textinput title="Eq/Loc Description:"		gridrow="1" gridcol="3" 	mbosetid="sprelate"		mboattribute="relassetdescription"					displaytype="DESCRIPTION"		lookup="longdesc"/>
				<psdi:textinput label="Equipment:"				gridrow="2" gridcol="2" 	mbosetid="sprelate"  	mboattribute="relatedequipment"						displaytype="DEFAULT"			lookup="equipment" 		menutype="EQLOC" 	applink="equipmnt"/>

					<psdi:grid id="TblButtons2"  buttons="3" form="mainForm2"	top="60">
						<psdi:tablebutton text="New Row" buttontype="new"	default="true"/>
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

		</psdi:table>
<br>
</psdi:grid>
</form>


<!--end jsp\app\location\saferel.jsp  -->

