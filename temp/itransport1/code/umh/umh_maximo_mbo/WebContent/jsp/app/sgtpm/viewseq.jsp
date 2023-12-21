<!-- begin jsp\app\sgtpm\viewseq.jsp.   -->
<%--
*********************************************************************************************************
Name: viewseq.jsp

Preventitive Maintenance View Sequence page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean	scope="sacontext" id="pmsequence" mboname="PMSEQUENCE"	classname="psdi.jsp.beans.MboSetBean" actionset="true" />


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.pm.ViewSeqHandler" />


<html>

<head>
<title>MAXIMO - Preventive Maintenance - View Sequence</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="View Sequence" />

<%@ include file="../../common/system/menubar.jsp" %>

<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>
			Shows the projected order of job plan use on work orders generated from the current PM.
			</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewseq.jsp">

	<psdi:table id="seq_table"
		mbosetid="pmsequence"
		parentmbo="rec"
		relationship="PMSEQUENCE"
		scope="sacontext"
		rowsperpage="20"
		tabletype="dataonly"
		form="mainForm">

		<psdi:tablebody norowmsg="No sequences found." >
	   		<psdi:columndefinition description="Job Plan" 			dataattribute="jpnum" sortable="false" />
			<psdi:columndefinition description="Seq" 	 			dataattribute="interval" sortable="false" />
			<psdi:columndefinition description="Description" 	 	dataattribute="jobplan.description" sortable="false" />
		</psdi:tablebody>

		<psdi:grid id="grid3" buttons="1" form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" />
		</psdi:grid>

	</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\sgtpm\viewseq.jsp.   -->