<!-- begin jsp\app\equipmnt\saferel.jsp.   -->
<%--
*********************************************************************************************************
Name: hazmat.jsp

Equipment Safety Related Form.


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm2" method="post" action="safepl.jsp">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true" >
		<psdi:table id="hazardous_table"
			mbosetid="sprelate"
			parentmbo="rec"
			relationship="SPRELATEDASSETEQ"
			rowsperpage="6"
			form="mainForm2"
			tabletype="editable">
		&nbsp;
		<psdi:tablebody norowmsg="No safety-related assets found."	enablefilter="true">
			<psdi:columndefinition description="Equipment" 				 	dataattribute="relatedequipment"/>
			<psdi:columndefinition description="Location" 				 	dataattribute="relatedlocation"/>
			<psdi:columndefinition description="Description" 		 		dataattribute="relassetdescription"		sortable="false"/>
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1">
			<psdi:tablebutton text="New Row" buttontype="new"/>
		</psdi:grid>


		<psdi:tabledetails>
			<psdi:grid id="grid3" colwidths="110,110,300,440" form="mainForm2"  gridpadding="15"	border="true">
					<psdi:textinput label="Equipment:"	 			gridrow="1" gridcol="2" 		mbosetid="sprelate"		mboattribute="relatedequipment"				displaytype="DEFAULT"	menutype="eqloc"	 lookup="equipment"	defaultfocus="true"/>
					<psdi:textinput title="Eq/Loc Description:"		gridrow="1" gridcol="3" 		mbosetid="sprelate"		mboattribute="relassetdescription"									displaytype="DESCRIPTION"		lookup="longdesc" readonly="true" longdescreadonly="true"	/>
					<psdi:textinput label="Location:"				gridrow="2" gridcol="2" 		mbosetid="sprelate"  	mboattribute="relatedlocation"					displaytype="DEFAULT"		lookup="locations" 		menutype="EQLOC" 					applink="location"/>


				<psdi:grid id="TblButtons2"   buttons="3" form="mainForm2"	top="60">
					<psdi:tablebutton text="New Row" 	buttontype="new"		default="true"/>
					<psdi:tablebutton text="Done" 		buttontype="close"/>
					<psdi:tablebutton text="Delete" buttontype="delete"/>
				</psdi:grid>

			</psdi:grid>
		</psdi:tabledetails>
		</psdi:table>
<br>
</psdi:grid>
</form>
<!--end jsp\app\equipmnt\saferel.jsp  -->

