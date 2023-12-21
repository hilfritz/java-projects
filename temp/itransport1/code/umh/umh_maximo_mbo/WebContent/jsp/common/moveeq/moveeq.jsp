<!-- begin jsp\common\moveeq.jsp.   -->
<%-- 
*********************************************************************************************************
Name: moveeq.jsp

Move Equipment.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.moveeq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.main.*"%>

<%@ include file="../../common/system/header.jsp" %>


	<!-- Setup beans here --> 
	<psdi:usembosetbean id="virtualset" mboname="MOVEMODIFY"    actionset="true"/>


	<!-- Handler for page -->
	<psdi:handlerequest classname="psdi.jsp.common.moveeq.MoveEQHandler" /> 
	

<html>

<head>
<title>MAXIMO - Move/Modify Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="Move Equipment" /> 

<%@ include file="../../common/system/menubar.jsp" %>
		

<form name="mainForm" method="post" action="moveeq.jsp">

<psdi:grid id="grid1" left="14" border="true"  colwidths="980">
	<psdi:grid id="grid2" colwidths="160,150,150,150,150,200" form="mainForm" title="Filter By" titlealign="left">
		<psdi:textinput label="Equipment:" 		gridrow="1" gridcol="2" name="Equipment" 			title="Equipment"		  	mbosetid="virtualset"		mboattribute="eqnum"			displaytype="DEFAULT"		query="true" lookup="equipment"/>
		<psdi:textinput label="Location:" 		gridrow="1" gridcol="4" name="Location" 			title="Location"		  	mbosetid="virtualset"		mboattribute="location"			displaytype="DEFAULT"		query="true" menutype="eqloc" 					applink="location"	lookup="locations"/>
		<psdi:textinput label="Parent:" 		gridrow="1" gridcol="6" name="Parent" 				title="Parent"		 	 	mbosetid="virtualset"		mboattribute="parent"			displaytype="DEFAULT"		query="true" lookup="equipment" menutype="eqlochier"/>
	</psdi:grid>

	<psdi:grid id="grid3" buttons="2" form="mainForm" colwidths="980"> 
		<psdi:button text="Find" name="queryfind" default="true" />
	 	<psdi:button text="Clear" name="queryclear" />
	</psdi:grid>
</psdi:grid>

</form>


<form name="mainForm2" method="post" action="moveeq.jsp">

<psdi:grid id="grid4" left="14" border="true"  colwidths="980">
		<br>
	<psdi:table id="Move_ModifyTable"   											
		mbosetid="virtualset"  
		scope="sacontext"  
		rowsperpage="14" 
		tabletype="editable"
		width="960"
		form="mainForm2">
		
		<psdi:tablebody norowmsg="No Equipment Found.">  
				<psdi:columndefinition description="Equipment" 		  	 		dataattribute="eqnum" 		sortable="true" /> 
				<psdi:columndefinition description="Description" 			 	dataattribute="description" sortable="true" /> 
				<psdi:columndefinition description="Location" 			  	 	dataattribute="location" 	sortable="true" /> 
				<psdi:columndefinition description="Bin" 					 	dataattribute="binnum" 		sortable="true" /> 
				<psdi:columndefinition description="Parent"  				 	dataattribute="parent" 		sortable="true" /> 
				<psdi:columndefinition description="Priority"  				 	dataattribute="priority" 	sortable="true" /> 
		</psdi:tablebody>

		<psdi:tabledetails>

			<psdi:grid id="grid6" colwidths="152,250,150,408" form="mainForm2" gridpadding="10"	border="true"	left="9">		 
				<psdi:textinput label="Equipment:"	  					gridrow="1" gridcol="2" name="editeqnum"				mbosetid="virtualset"		mboattribute="eqnum"				displaytype="DEFAULT"		 		defaultfocus="true"	lookup="equipment"/>
				<psdi:textinput label="Description:"					gridrow="1" gridcol="4" name="editdescription"			mbosetid="virtualset"  		mboattribute="description"			displaytype="DESCRIPTION" lookup="longdesc" longdescreadonly="true" 			readonly="true"	/>
				<psdi:textinput label="Location:" 						gridrow="2" gridcol="2" name="editlocation"				mbosetid="virtualset"		mboattribute="location"				displaytype="DEFAULT"/>
				<psdi:textinput label="Bin:"							gridrow="2" gridcol="4" name="editbinnum"				mbosetid="virtualset"		mboattribute="binnum"				displaytype="DEFAULT"					lookup="binnum"/>
				<psdi:textinput label="Parent:"							gridrow="3" gridcol="2" name="editparent"				mbosetid="virtualset"		mboattribute="parent"				displaytype="DEFAULT" />
				<psdi:textinput label="Priority:"						gridrow="3" gridcol="4" name="editpriority"				mbosetid="virtualset"		mboattribute="priority"   			displaytype="DEFAULT" 	/>
				<psdi:textinput label="Calendar:"						gridrow="4" gridcol="2" name="editcalendar"				mbosetid="virtualset"		mboattribute="calnum"   			displaytype="DEFAULT" 	/>
				<psdi:textinput label="Memo:"							gridrow="4" gridcol="4" name="editmemo"					mbosetid="virtualset"		mboattribute="memo"					displaytype="DESCRIPTION"/>
				<psdi:textinput label="Change By:"						gridrow="5" gridcol="2" name="editchangeby"				mbosetid="virtualset"		mboattribute="enterby"   			displaytype="DEFAULT" 	/>
				<psdi:textinput label="Change Date:"   					gridrow="5" gridcol="4" name="editchangedate"			mbosetid="virtualset"		mboattribute="changedate"			displaytype="DATETIME"/>
				<psdi:textinput label="Debit GL Account:" 				gridrow="6" gridcol="2" name="editgldebitaccount"		mbosetid="virtualset"		mboattribute="gldebitaccount"   	displaytype="GLACCOUNT" 		lookup="glnavigator"/>
				<psdi:textinput label="Credit GL Account:" 				gridrow="6" gridcol="4" name="editglcreditaccount"	  	mbosetid="virtualset"		mboattribute="glcreditaccount"   	displaytype="GLACCOUNT" 		lookup="glnavigator"/>
			</psdi:grid>

			<psdi:grid id="TblButtons2"  colwidths="962" buttons="3" buttonwidth="100" form="mainForm2"	left="8"> 
				<psdi:tablebutton text="New Row" buttontype="new"	default="true"/> 
				<psdi:tablebutton text="Done" buttontype="close"/>
				<psdi:tablebutton text="Delete"		buttontype="delete"/>
			</psdi:grid>

			
		</psdi:tabledetails>	

	</psdi:table>

	<psdi:grid id="grid7" buttons="2" form="mainForm2" colwidths="962" left="8"> 
		<psdi:button text="OK" 		name="ok" />
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>

</psdi:grid>

</form>

</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\moveeq.jsp.   -->