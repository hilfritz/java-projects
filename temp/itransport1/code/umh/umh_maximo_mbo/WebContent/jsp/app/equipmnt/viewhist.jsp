<!-- begin jsp\app\equipmnt\viewhist.jsp. -->
<%--
*********************************************************************************************************
Name: viewhist.jsp


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.app.equipmnt.ViewStatusHist" />

<html>

<head>
	<title>MAXIMO - Equipment - View Status History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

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
				To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				or click <IMG border="0" SRC="../../images/qf_find.gif">.
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

<form name="mainForm" method="post" action="viewhist.jsp">

	<psdi:table id="view_eqstatus"
		mbosetid="eqstatus"
		parentmbo="rec"
		relationship="EQSTATUS"
		rowsperpage="20"
            	form="mainForm"
		actionset="true"
		>

		<psdi:tablebody norowmsg="No equipment status history to display."	enablefilter="open">
			<psdi:columndefinition description="Status Change Date" 			dataattribute="changedate" 	width="11%"/>
			<psdi:columndefinition description="Up?"						dataattribute="isrunning" 	width="11%"/>
			<psdi:columndefinition description="Downtime" 					dataattribute="downtime" 	width="11%"/>
			<psdi:columndefinition description="Work Order" 				dataattribute="wonum" 		width="11%" />
			<psdi:columndefinition description="Change By" 					dataattribute="changeby" 	width="11%"/>
	    </psdi:tablebody>
	    <psdi:grid id="grid8" buttons="1"  form="mainForm" >
	    	 	<psdi:button text="OK" name="ok"/>
	</psdi:grid>

	</psdi:table>

	


</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\equipmnt\viewhist.jsp. -->