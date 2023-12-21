<!-- begin jsp\app\buyer\editfavreq.jsp. -->
<%-- 
*********************************************************************************************************
Name: editfavreq.jsp
		
This page is used to edit an existing template requisition in MAXIMO Buyer.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%> 
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.app.inbox.* "%>

<%@ include file="../../common/system/header.jsp" %>
<%@ include file="getbeans.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" /> 
<psdi:handlerequest classname="psdi.jsp.app.buyer.ValidateNewRowHandler" /> 
<psdi:handlerequest classname="psdi.jsp.app.buyer.RequisitionHandler" /> 
<psdi:handlerequest classname="psdi.jsp.common.ecatalog.ECatalogHandler" />


<head>
	<title>Desktop Requisitions - Edit Template Requisition</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<%@ include file="../../common/system/ssnavbar.jsp" %>         

	
	<br>

	<psdi:grid id="helpgrid" colwidths="980" left="14" height="100" border="true">

		<table width="97%" align="center">
			<tr>    
				<td class="help">
					<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					Use this wizard to edit an existing Template Requisition.
					<hr>
				</td>
			</tr>			
			<tr>    
				<td class="help">
					<b>Enter</b> required information in the fields provided and click Next to 
					continue to the next step.  Click Previous (or click a previous step's title) to revisit
					that step and modify the information.
					<b>Click Save</b> when you have completed entering your information.
				</td>
			</tr>			
		</table>

	</psdi:grid>


	<psdi:wizard width="980"
		id="editfavreq" 
		form="mainForm"
		width="978"
		left="14"
		vspacing="0">

		<psdi:wizardstep
			title="Requisition Description" 
			include="reqdesc.jsp" />
		<psdi:wizardstep 
			title="Shipping Info"
			include="shipinfo.jsp" />
		<psdi:wizardstep 
			title ="Charge Info"
			include="chargeinfo.jsp" />
		<psdi:wizardstep 
			title ="Requisition Lines"
			include="reqlines.jsp" />
		<psdi:wizardstep
			title ="Review and Save" 
			include="reviewsubmitfav.jsp" />

	</psdi:wizard>

<form id="cataloglist" name="cataloglist" method="post"	action="main.jsp?">
	<input id="cataloginput" type="hidden" name="catalog" value="">
	<input type="hidden" name="databean" value="reqLine">
	<input type="hidden" name="carturl" value="<%= request.getContextPath() %>/jsp/app/buyer/main.jsp">
</form>


<%@ include file="../../common/system/footer.jsp" %>						

<!-- end jsp\app\buyer\editfavreq.jsp. -->