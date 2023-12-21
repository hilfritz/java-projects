<!-- begin jsp\app\cond\generatewo.jsp.   -->
<%--
*********************************************************************************************************
Name: generatewo.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.cond.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* , psdi.jsp.util.Util"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean id="virtualset" 	parentmbo="rec" 	relationship="GENERATEWO" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.ActionPageHandler" />

<html>

<head>
<title>MAXIMO - Condition Monitoring - Generate Work Order</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>

<psdi:dialogtitle title="Generate Work Order" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To generate a work order using the measurement point's action limits as criteria,
				select the <b>Use Action Limits as Work Order Generation Criteria</b> check box.</li>
				<li>Click <b>OK</b> to generate a work order.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="generatewo.jsp">
<psdi:grid id="grid1"  height="90" 	border="true" left="15" vspacing="-10">
		<psdi:grid id="grid3" colwidths="450,200"  form="mainForm" >
			<psdi:textinput label="Effective Date:"											gridrow="1" gridcol="2"	   	title="Effective Date"	mboattribute="effectivedate" 			mbosetid="virtualset"	displaytype="DATETIME"   lookup="datelookup"/>
			<psdi:textinput label="Memo:"													gridrow="2" gridcol="2"	   	title="Memo"			mboattribute="memo" 					mbosetid="virtualset"	displaytype="DEFAULT"	/>
			<psdi:checkbox	label="Use Action Limits as Work Order Generation Criteria?"	gridrow="3" gridcol="2"	 	title="Up?"				mboattribute="useactionlimit"  			mbosetid="virtualset"  />
		</psdi:grid>
		<psdi:grid id="grid4" buttons="2" form="mainForm">
			<psdi:button text="OK" name="ok" default="true" />
		 	<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>
</psdi:grid>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\cond\generatewo.jsp.   -->