<!-- begin jsp\common\purchasing\standardservices.jsp.   -->
<%--
*********************************************************************************************************
Name: standardservices.jsp

Add/Modify Standard Services Dialog for the purchasing apps.

Copyright 2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.purchasing.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- Setup beans here -->
<psdi:usembosetbean scope="sacontext" 	id="standservs" 	mboname="SCHARGES" 	   classname="psdi.jsp.beans.MboSetBean"	  actionset="true"/>


<!-- Handler for page -->
<psdi:handlerequest classname="psdi.jsp.common.purchasing.StandardServicesHandler" />


<html>

<head>
<title>MAXIMO - Add/Modify Standard Services</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>


<%-- Menu Bar --%>
<psdi:dialogtitle title="Add/Modify Standard Services" />
<%@ include file="../system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				 Enter filter criteria for the column(s) and press <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif"> to refine the
				 list of Standard Services.
			</td>
		</tr>
	</table>			
</psdi:helpgrid>


<form name="mainForm" method="post" action="standardservices.jsp">
<psdi:grid id="grid1"  border="true" form="mainForm">
	<psdi:table id="StandardServicesTable"
		mbosetid="standservs"
		scope="sacontext"
		rowsperpage="20"
		title="Add/Modify Standard Services"
		tabletype="editable"
		form="mainForm"
		vspacing="10">

		<psdi:tablebody norowmsg="No standard services found." enablefilter="open">
				<psdi:columndefinition description="Code"				dataattribute="schargecode"  		sortable="true" />
				<psdi:columndefinition description="Description"		dataattribute="description" 		sortable="true" />
				<psdi:columndefinition description="Prorate?"			dataattribute="prorateservdflt" 	sortable="true" />
				<psdi:columndefinition description="GL Debit Account"	dataattribute="gldebitacct" 		sortable="true" />
				<psdi:columndefinition description="Tax Code" 			dataattribute="tax1code"  			sortable="true" />
		</psdi:tablebody>

		<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new" />
		</psdi:grid>


		<psdi:tabledetails>

			<psdi:grid id="3" border="true" colwidths="110,110,200,200,200,140" gridpadding="10"  form="mainForm">
				<psdi:textinput label="Code:"	  			gridrow="1" gridcol="2" mbosetid="standservs"		mboattribute="schargecode" defaultfocus="true"/>
				<psdi:textinput title="Description"			gridrow="1" gridcol="3" mbosetid="standservs"  		mboattribute="description"		displaytype="DESCRIPTION"   />


			<psdi:grid id="3a" border="false" colwidths="110,110,130,130,100,118" gridpadding="10"  form="mainForm">
				<psdi:textinput label="Tax Code:"			gridrow="2" gridcol="2" mbosetid="standservs"		mboattribute="tax1code"	lookup="taxcode"/>
				<psdi:textinput label="GL Debit Account:"	gridrow="2" gridcol="4" mbosetid="standservs"		mboattribute="gldebitacct"		displaytype="GLACCOUNT"  lookup="glnavigator"  />
				<psdi:checkbox  label="Prorate?:" 			gridrow="2" gridcol="6" mbosetid="standservs"		mboattribute="prorateservdflt"/>
			</psdi:grid>


				<psdi:grid id="TblButtons2"   buttons="3" form="mainForm" >
					<psdi:tablebutton text="New Row" 		buttontype="new"	default="true"/>
					<psdi:tablebutton text="Done" 			buttontype="close"/>
					<psdi:tablebutton text="Delete"		buttontype="delete"/>
				</psdi:grid>
</psdi:grid>
		</psdi:tabledetails>

	</psdi:table>

	<psdi:grid id="grid5" buttons="2" form="mainForm" >
		<psdi:button text="OK" 		name="ok" default="true" />
		<psdi:button text="Cancel" 	name="cancel"  />
	</psdi:grid>

</psdi:grid>
</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\purchasing\standardservices.jsp.   -->