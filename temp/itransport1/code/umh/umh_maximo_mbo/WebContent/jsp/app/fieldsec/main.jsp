<!-- begin jsp\app\invissue\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Invissue Main Form.  Issue.
This page is used to create a new piece of invissue, view an existing invissue, and edit also to edit an invissue.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="maxtables" actionclass="psdi.jsp.app.fieldsec.Actions">
</psdi:standardappsets>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" /> 	

<html>

<head>
<title>MAXIMO - Field Security</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
 
<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>


<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">       

<psdi:grid id="grid3" colwidths="150,50,520,150,100" vspacing="10" form="mainForm" left="16" border="true" gridpadding="1">
<br>
	<psdi:grid id="grid4" colwidths="150,100,300"  form="mainForm" >
		<psdi:textinput label="Table Name:" gridrow="1" gridcol="2" mboattribute="TBNAME" mbosetid="rec" size="20" />
		<psdi:textinput label="Description:" gridrow="1" gridcol="4" mboattribute="DESCRIPTION" mbosetid="rec" displaytype="DESCRIPTION" readonly="true"/>
				
	</psdi:grid>
<br>
</psdi:grid>
<br><br>
	<psdi:table id="fieldsectab_table" 
			mbosetid="group"
			scope="sacontext" 
			startrow="0" 
			form="mainForm"
			rowsperpage="9" 
			tabletype="editable"
			mboname="FIELDSEC"
			parentmbo="rec"
			title="By Group"
			relationship="BYGROUP"
			width="970">
			
	
			<psdi:tablebody norowmsg="No Records Found."> 
				<psdi:columndefinition description="Organization ID"  	dataattribute="orgid" />
				<psdi:columndefinition description="Site ID"  			dataattribute="siteid" />
				<psdi:columndefinition description="Group Name"  		dataattribute="grpname" /> 
				<psdi:columndefinition description="Field Name"			dataattribute="fieldname" />
				<psdi:columndefinition description="Field Attribute"  	dataattribute="fieldattrib"/> 
				<psdi:columndefinition description="Conditional Where" 	dataattribute="condstatement" /> 
				<psdi:columndefinition description="Enabled" 			dataattribute="enabled" 	/> 
			</psdi:tablebody>

			<psdi:grid id="Tblbuttons1" buttons="3"   buttonwidth="150" form="mainForm">
				<psdi:tablebutton text="New Row" buttontype="new"/> 
			</psdi:grid>

			<psdi:tabledetails>
						<psdi:grid id="grid3" colwidths="162,150,140,230,128,160" form="mainForm"  border="true">
						
							<psdi:textinput label="Organization ID:"	gridrow="1" gridcol="2" title="Organization ID"			mbosetid="group" 	mboattribute="orgid"		displaytype="DEFAULT" lookup="org" />
							<psdi:textinput label="Site ID:"			gridrow="1" gridcol="4" title="Site ID"					mbosetid="group"	mboattribute="siteid" 		displaytype="DEFAULT" lookup="site" />						
							<psdi:textinput label="Group Name:"			gridrow="2" gridcol="2" title="Group Name"				mbosetid="group"	mboattribute="grpname"		displaytype="DEFAULT" lookup="usergroups" defaultfocus="true"/>
							<psdi:textinput label="Field Name:"			gridrow="3" gridcol="2" title="Field Name"				mbosetid="group"	mboattribute="fieldname"	displaytype="DEFAULT" lookup="columns"/>							
							<psdi:textinput label="Field Attribute:"	gridrow="4" gridcol="2" title="Field Attribute"			mbosetid="group"	mboattribute="fieldattrib"	displaytype="DEFAULT" lookup="valuelist" />
							<psdi:textinput label="Modified By:"  		gridrow="3" gridcol="4" title="Modified By"				mbosetid="group"	mboattribute="changeby"		displaytype="DEFAULT" readonly="true" />
							<psdi:textinput label="Modified Date:"		gridrow="4" gridcol="4" title="Modified Date"   		mbosetid="group"	mboattribute="changedate"	displaytype="DEFAULT" readonly="true" />
							<psdi:checkbox label="Enabled:"				gridrow="5" gridcol="2" title="Enabled"   				mbosetid="group"	mboattribute="enabled" />
							<psdi:textarea label="Conditional Where:"	gridrow="6" gridcol="4" title="Conditional Statement"	mbosetid="group"	mboattribute="condstatement"	numrows="5" numcols="50" />
							<br>	
							<psdi:grid id="TblButtons2"  buttons="3" buttonwidth="100" form="mainForm" top="200"> 
								<psdi:tablebutton text="New Row" 	buttontype="new"	default="true"/> 
								<psdi:tablebutton text="Done" 		buttontype="close"/>
								<psdi:tablebutton text="Delete"		buttontype="delete"/>
							</psdi:grid>
					</psdi:grid>
			</psdi:tabledetails>
	</psdi:table>
</form>
<br><br>
<form name="mainForm2" method="post" action="main.jsp?delayedValidation=mainForm2">	
	<psdi:table id="fieldsecuserstab_table"
		mbosetid="users"
		scope="sacontext" 
		startrow="0" 
		form="mainForm2"
		rowsperpage="10" 
		tabletype="dataonly"
		mboname="FIELDSECUSERS"
		parentmbo="group"
		title="Excluded Users"
		relationship="FIELDSECUSER"
		width="970">


			<psdi:tablebody norowmsg="No Records Found."> 			 
				<psdi:columndefinition description="Organization ID"  	dataattribute="orgid" />
				<psdi:columndefinition description="Site ID"  			dataattribute="siteid" />
				<psdi:columndefinition description="User Name"  		dataattribute="labor.name" /> 
				<psdi:columndefinition description="Field Name"			dataattribute="fieldname" />
				<psdi:columndefinition description="Field Attribute"  	dataattribute="fieldattrib"/> 
				<psdi:columndefinition description="Conditional Where" 	dataattribute="condstatement" /> 
				<psdi:columndefinition description="Enabled" 			dataattribute="enabled" 	/> 
			</psdi:tablebody>
	</psdi:table>		
</form> 
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\invissue\main.jsp  -->
				
