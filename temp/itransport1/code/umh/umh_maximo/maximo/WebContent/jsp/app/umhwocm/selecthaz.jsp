<!-- begin jsp\app\wotrack\selecthaz.jsp.   -->
<%--
*********************************************************************************************************
Name: selecthaz.jsp

Work Orders Select Hazards page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="Related" parentmbo="rec" relationship="SPRELATEDASSET" classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="Hazards" parentmbo="Related" relationship="SELECTHAZARD" classname="psdi.jsp.beans.MboSetBean" />

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.wotrack.SelectHazHandler" />

<html>

<head>
<title>MAXIMO - Work Order Tracking - Select Safety Hazards</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Select Safety Hazards" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>The following equipment and locations are safety-related assets for the current
			work order.&nbsp;&nbsp;Each asset might have safety hazards that affect the
			work environment of the current work order.</li>
			<li>Pick one or more Hazards to&nbsp; <b>Apply to Work Order</b>.</li>
			<li>To finish, click&nbsp; <b>Done</b>.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="selecthaz.jsp">
<psdi:grid id="grid2" form="mainForm" border="true" left="15">

	<psdi:table id="relassets_table"
		mbosetid="Related"
		scope="sacontext"
		rowsperpage="10"
		title="Safety Related Assets"
		form="mainForm2"
		vspacing="5">

		<psdi:tablebody norowmsg="No related assets found." enablefilter="open">
			<psdi:columndefinition width="300" description="Equipment" 		dataattribute="relatedequipment" />
	   		<psdi:columndefinition width="300" description="Location" 		dataattribute="relatedlocation"/>
			<psdi:columndefinition description="Description"	dataattribute="relassetdescription" sortable="false" />
		</psdi:tablebody>

	</psdi:table>

	<psdi:grid id="grid3" colwidths="150,100,150" form="mainForm" left="15" vspacing="15">
	     <psdi:label style="startcenterwelcome" text='Hazards for Equipment:' gridrow="1" gridcol="1"/>
	     <psdi:textinput 						gridrow="1" gridcol="2"   		mbosetid="Related"		mboattribute="relatedequipment"	displaytype="DEFAULT" readonly="true" />
	     <psdi:label style="startcenterwelcome" text='Hazards for Location:' gridrow="1" gridcol="3"/>
	     <psdi:textinput 						gridrow="1" gridcol="4"   		mbosetid="Related"		mboattribute="relatedlocation"	displaytype="DEFAULT" readonly="true"/>
	 </psdi:grid>
<br>
     <psdi:table id="hazards_table"
            mbosetid="Hazards"
            scope="sacontext"
            rowsperpage="10"
            tabletype="multiselect"
            form="mainForm3">

            <psdi:tablebody norowmsg="No hazards found." enablefilter="open" >
                  <psdi:columndefinition description="Hazard" 		 				dataattribute="hazardid"/>
                  <psdi:columndefinition description="Description" 		 			dataattribute="description"/>
                  <psdi:columndefinition description="Can Have Precautions?" 		 	dataattribute="precautionenabled"/>
                  <psdi:columndefinition description="Can Have Hazardous Materials?" 	dataattribute="hazmatenabled"/>
                  <psdi:columndefinition description="Can Have Tag Outs?" 		 	dataattribute="tagoutenabled"/>
            </psdi:tablebody>

			<psdi:grid id="grid4" buttons="1" form="mainForm3" buttonwidth="140">
           		<psdi:button text="Apply to Work Order" name="apply" default="true"/>
     		</psdi:grid>
	</psdi:table>

     <psdi:grid id="grid5" buttons="1" form="mainForm2" >
           <psdi:button text="Done" name="cancel"	default="true"/>
     </psdi:grid>

</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\wotrack\selecthaz.jsp.   -->