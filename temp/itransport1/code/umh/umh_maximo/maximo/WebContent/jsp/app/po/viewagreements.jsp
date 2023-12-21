<!-- begin jsp\app\po\polines.jsp.  --->
<%--
*********************************************************************************************************
Name: viewagreements.jsp


Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean scope="sacontext" id="agreements"  parentmbo="polines" relationship="AGREEMENTINPUT" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.po.ViewAgreementsHandler" />

<html>
<head>
<title>MAXIMO - Purchase Order - View Agreements</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="View Agreements" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To select a value and return, click the 
			<IMG border="0" SRC="../../images/lookup_select.gif" align="absbottom"> icon on 
			the row containing the value.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewagreements.jsp">
<psdi:table id="agreements_table"
    mbosetid="agreements"
    scope="sacontext"
    rowsperpage="20"
    form="mainForm"	>

    <psdi:tablebody norowmsg="No agreements found.">
          <psdi:columndefinition columntype="returnrow"  image="../../images/lookup_select.gif" imagealttextkey="selectrecord" width="17" sortable="false"/>
          <psdi:columndefinition description="Agreement PO" 			dataattribute="agreementponum" sortable="false"/>
          <psdi:columndefinition description="Vendor" 			 	dataattribute="vendor" sortable="false"/>
          <psdi:columndefinition description="Manufacturer" 			dataattribute="manufacturer" sortable="false"/>
          <psdi:columndefinition description="Model" 		dataattribute="modelnum" sortable="false"/>
          <psdi:columndefinition description="Catalog #" 			dataattribute="catalogcode" sortable="false"/>
          <psdi:columndefinition description="Quantity" 			 	dataattribute="orderqty" sortable="false"/>
          <psdi:columndefinition description="Order Unit" 			dataattribute="orderunit" sortable="false"/>
          <psdi:columndefinition description="Unit Price" 		dataattribute="unitcost" sortable="false"/>
          <psdi:columndefinition description="Private ?" 		dataattribute="private" sortable="false"/>
    </psdi:tablebody>

    <psdi:grid id="buttongrid1" buttons="1" form="mainForm">
         <psdi:button text="Cancel" name="cancel" />
    </psdi:grid>
</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\po\viewagreements.jsp  -->