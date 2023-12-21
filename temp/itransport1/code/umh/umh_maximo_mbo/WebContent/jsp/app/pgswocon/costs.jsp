<!-- begin jsp\app\wotrack\costs.jsp. -->
<%--
*********************************************************************************************************
Name: costs.jsp

Calculate the costs with the current WO and its hierarchy.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>


<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="wototal" parentmbo="rec" relationship="WOTotal" actionset="true"/>
<psdi:usembosetbean id="wogrtot" parentmbo="rec" relationship="WOGrandTotal" actionset="true"/>


<psdi:handlerequest classname="psdi.jsp.app.wotrack.CostsHandler" />

<html>
<head>
<title>MAXIMO - Work Order Tracking - View Costs</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="View Costs" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help" >
			<li>The first table displays Labor and Cost information for the current Work Order and all of its tasks.</li>
			<li>The second table displays Labor and Cost information for the entire Work Order hierarchy starting from the current Work Order.</li>
			</td>
		</tr>
	</table>
</psdi:helpgrid>

<form name="mainForm" method="post" action="costs.jsp?">


<psdi:grid id="grid3"	left="15" colwidths="980"	form="mainForm"	 border="true">
<table class="nogridA" border="0" cellspacing="0" cellpadding="5" width="100%" align="center">
	<tr>
		<td valign="top">
			<table border="0" cellspacing="0" cellpadding="0" width="100%" align="center">
				<tr>
					<td class="title">Totals
					</td>
				</tr>
			</table>
			<table class="nogridB" border="1" cellspacing="0" cellpadding="0" width="100%" align="center" bgcolor="#FFFFFF">
				<tr>
					<td>
						<table border="1" cellspacing="0" cellpadding="3" width="100%" align="center">
							<tr>
								<td class="heading">&nbsp;
								</td>
								<td align="center" class="heading"><b>Current Estimate</b>
								</td>
								<td align="center" class="heading"><b>Estimate at Approval</b>
								</td>
								<td align="center" class="heading"><b>Actual</b>
								</td>
							</tr>
							<tr>
								<td width="240"><b>Labor Hours</b>
								</td>

								<td align="center"><psdi:value  mbosetid="wototal"	mboattribute="EstLabHrs"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstAtApprLabHrs" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="ActLabHrs" />
								</td>
							</tr>
							<tr>
								<td><b>Labor Cost</b>
								</td>
								<td align="center"><psdi:value mbosetid="wototal" mboattribute="EstLabCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstAtApprLabCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="ActLabCost" />
								</td>
							</tr>
							<tr>
								<td><b>Material Cost</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstMatCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstAtApprMatCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="ActMatCost" />
								</td>
							</tr>
							<tr>
								<td><b>Tool Cost</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstToolCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstAtApprToolCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="ActToolCost" />
								</td>
							</tr>
							<tr>
								<td><b>Service Cost</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstServCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal"   mboattribute="EstAtApprServCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="ActServCost" />
								</td>
							</tr>
							<tr>
								<td><b>Total Cost</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstTotalCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="EstAtApprTotalCost" />
								</td>
								<td align="center"><psdi:value  mbosetid="wototal" mboattribute="ActTotalCost" />
								</td>
							</tr>
						</table>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

<table class="nogridA" border="0" cellspacing="0" cellpadding="5" width="100%" align="center">
	<tr>
		<td valign="top">
			<table border="0" cellspacing="0" cellpadding="0" width="100%" align="center">
				<tr>
					<td class="title">View Hierarchy Grand Totals
					</td>
				</tr>
			</table>
			<table class="nogridB" border="1" cellspacing="0" cellpadding="0" width="100%" align="center" bgcolor="#FFFFFF">
				<tr>
					<td>
						<table border="1" cellspacing="0" cellpadding="3" width="100%" align="center">
							<tr>
								<td class="heading">&nbsp;</td>
								<td align="center" class="heading"><b>Current Estimate</b>
								</td>
								<td align="center" class="heading"><b>Estimate at Approval</b>
								</td>
								<td align="center" class="heading"><b>Actual</b>
								</td>
							</tr>

							<tr>
								<td width="240"><b>Labor Hours</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estLabHrs"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estAtApprLabHrs"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="actLabHrs"/>
								</td>
							</tr>

							<tr>
								<td><b>Labor Costs</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estLabCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estAtApprLabCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="actLabCost"/>
								</td>
							</tr>
							<tr>
								<td><b>Material Costs</b></td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estMatCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estAtApprMatCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="actMatCost"/>
								</td>
							</tr>
							<tr>
								<td><b>Tool Costs</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estToolCost"/>
								</td>
								<td align="center"> <psdi:value  mbosetid="wogrtot"	mboattribute="estAtApprToolCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="actToolCost"/>
								</td>
							</tr>
							<tr>
								<td><b>Service Costs</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estServCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estAtApprServCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="actServCost"/>
								</td>
							</tr>


							<tr>
								<td><b>Total Costs</b>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estTotalCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="estAtApprTotalCost"/>
								</td>
								<td align="center"><psdi:value  mbosetid="wogrtot"	mboattribute="actTotalCost"/>
								</td>
							</tr>
						</table>

					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>

	<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm">
		<psdi:button name="csconfirmok" text="OK" default="true"/>
	</psdi:grid>

</psdi:grid>


</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\wotrack\costs.jsp. -->