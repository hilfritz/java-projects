<!-- begin jsp\app\location\viewstatushist.jsp.   -->
<%--
*********************************************************************************************************
Name: viewstatushist.jsp

View Status History action.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.location.ViewStatusHist" />

<html>

<head>
<title>MAXIMO - Traffic Signal ID - View Status History</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<%-- Menu Bar --%>
<psdi:dialogtitle title="View Status History" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click the &nbsp<IMG border="0" SRC="../../images/qf_find.gif"> icon.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>



<form name="mainForm" method="post" action="viewstatushist.jsp">
		<psdi:table id="statushisttable"
			mbosetid="statushist"
			parentmbo="rec"
			relationship="locstatus"
			classname="psdi.jsp.beans.MboSetBean"
			orderby="changedate desc"
			scope="sacontext"
			rowsperpage="20"
			form="mainForm"
			width="980"
			>

			<psdi:tablebody norowmsg="No location status history found."	enablefilter="open"	>
				<psdi:columndefinition description="Status"  	dataattribute="status" width="125"/>
				<psdi:columndefinition description="Change Date"   dataattribute="changedate" showfilterfield="true"	width="125"/>
				<psdi:columndefinition description="Memo" 	dataattribute="memo" />
			</psdi:tablebody>

			<psdi:grid id="grid1" buttons="1" form="mainForm"   colwidths="980" >
				<psdi:button text="OK" name="ok" 	default="true"/>
			</psdi:grid>

		</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\location\viewstatushist.jsp.   -->