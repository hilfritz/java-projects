<!-- begin jsp\app\po\moveeq.jsp.   -->
<%--
*********************************************************************************************************
Name: moveeq.jsp

Move Equipment.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.po.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="moveeq" 	mboname="EQUIPMENT"   	classname="psdi.jsp.beans.MboSetBean"	actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.po.MoveEQHandler" />

<html>

<head>
	<title>MAXIMO - Purchase Order - Move Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Move Equipment" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>Enter data for one or more pieces of Equipment being moved. </li>
				<li>To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>
				<li>To move equipment and return, click <b>OK</b>.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm2" method="post" action="moveeq.jsp">

<psdi:grid id="grid4"  border="true" >
	<psdi:table id="Move_ModifyTable"
		mbosetid="moveeq"
		scope="sacontext"
		rowsperpage="14"
		tabletype="editablenodelete"
		vspacing="10"
		width="960"
		form="mainForm2">

		<psdi:tablebody norowmsg="No equipment found." enablefilter="open">
				<psdi:columndefinition description="Equipment" 		  	 		dataattribute="eqnum" 			sortable="true" />
				<psdi:columndefinition description="Description" 			 	dataattribute="description" 	sortable="true" />
				<psdi:columndefinition description="Current Location" 			  	 	dataattribute="location" 		sortable="true" />
				<psdi:columndefinition description="To Location" 	 	  	 	dataattribute="newlocation" 	sortable="false" />
				<psdi:columndefinition description="Bin" 					 	dataattribute="movemodifybinnum" 		sortable="false"/>
				<psdi:columndefinition description="Current Parent"  				 	dataattribute="parent" 			sortable="true" />
				<psdi:columndefinition description="To Parent" 	 	  	 	dataattribute="newparent" 		sortable="false" />
				<psdi:columndefinition description="Priority"  				 	dataattribute="priority" 		sortable="true" />
		</psdi:tablebody>

		<psdi:tabledetails>

			<psdi:grid id="grid6" colwidths="152,250,150,135,100,173" form="mainForm2" gridpadding="10"	border="true"  >
				<psdi:textinput label="Equipment:"	  					gridrow="1" gridcol="2" 		mbosetid="moveeq"		mboattribute="eqnum"				displaytype="DEFAULT"		 		defaultfocus="true"/>
				<psdi:textinput label="Description:"					gridrow="1" gridcol="4" 		mbosetid="moveeq"  		mboattribute="description"			displaytype="DESCRIPTION" lookup="longdesc" longdescreadonly="true" 			readonly="true"	/>

				<psdi:textinput label="Current Location:" 						gridrow="2" gridcol="2" 		mbosetid="moveeq"		mboattribute="location"				displaytype="DEFAULT"/>
				<psdi:textinput label="To Location:" 					gridrow="2" gridcol="4" 		mbosetid="moveeq"		mboattribute="newlocation"		   	displaytype="DEFAULT"					menutype="eqloc" 			applink="location"		lookup="locations"/>
				<psdi:textinput label="Bin:"							gridrow="2" gridcol="6" 		mbosetid="moveeq"		mboattribute="movemodifybinnum"	 	displaytype="DEFAULT"					lookup="binnum"/>

				<psdi:textinput label="Current Parent:"							gridrow="3" gridcol="2" 		mbosetid="moveeq"		mboattribute="parent"				displaytype="DEFAULT" />
				<psdi:textinput label="To Parent:" 					gridrow="3" gridcol="4" 		mbosetid="moveeq"		mboattribute="newparent"		   	displaytype="DEFAULT"					menutype="eqloc"	lookup="equipment"/>

				<psdi:textinput label="Priority:"						gridrow="4" gridcol="2" 		mbosetid="moveeq"		mboattribute="priority"   			displaytype="DEFAULT" 	/>
				<psdi:textinput label="GL Debit Account:" 				gridrow="4" gridcol="4" 		mbosetid="moveeq"		mboattribute="gldebitacct"   		displaytype="GLACCOUNT" 		lookup="glnavigator"/>

				<psdi:textinput label="Calendar:"						gridrow="5" gridcol="2" 		mbosetid="moveeq"		mboattribute="calnum"   			displaytype="DEFAULT" 	lookup="calendar"/>
				<psdi:textinput label="GL Credit Account:" 				gridrow="5" gridcol="4" 	  	mbosetid="moveeq"		mboattribute="glcreditacct"   		displaytype="GLACCOUNT" 		lookup="glnavigator"/>

				<psdi:textinput label="Change By:"						gridrow="6" gridcol="2" 		mbosetid="moveeq"		mboattribute="MovedBy"   			displaytype="DEFAULT" 	/>
				<psdi:textinput label="Inventory Cost:"			 		gridrow="6" gridcol="4" 		mbosetid="moveeq"		mboattribute="invcost"	 			displaytype="DEFAULT"					/>

				<psdi:textinput label="Change Date:"   					gridrow="7" gridcol="2" 		mbosetid="moveeq"		mboattribute="MoveDate"				displaytype="DATETIME"	lookup="datelookup"/>
				<psdi:textinput label="Memo:"							gridrow="7" gridcol="4" 		mbosetid="moveeq"		mboattribute="movememo"					displaytype="DESCRIPTION"/>


					<psdi:grid id="TblButtons2"  buttons="1" form="mainForm2"	top="160">
						<psdi:tablebutton text="Done" buttontype="close"/>
					</psdi:grid>

			</psdi:grid>

		</psdi:tabledetails>

</psdi:table>

	<psdi:grid id="grid7" buttons="2" form="mainForm2" >
		<psdi:button text="OK" 		name="ok" 		default="true"/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\po\moveeq.jsp.   -->