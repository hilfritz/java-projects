<!-- begin jsp\common\workflow\detailedwfhistory.jsp -->

<%--
*************************************************************************************
Name: detailedwfhistory.jsp

This page allows the user to view the detailed Workflow history.

Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.workflow.Workflow" />
<html>
<head>
	<title>MAXIMO - Workflow - Detailed History</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Detailed Workflow History" />

<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
                                This page contains all history information related to the active workflow process for this record.
				<li>To refine Workflow History View, enter filter criteria for the column(s) and click <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>

			</td>
		</tr>
	</table>
</psdi:helpgrid>

<br>
<form name="mainForm" method="post" action="../../common/workflow/detailedwfhistory.jsp">

    <psdi:table
                id="detailedhistory"
                mbosetid="wfhistory"
                parentmbo="rec"
                relationship="NONE"
                classname="psdi.jsp.beans.HistoryWFMboSetBean"
                rowsperpage="20"
                left="14"
                width="980"
                form="mainForm"
                actionset="true">
                <psdi:tablebody norowmsg="Workflow has not started for this record." enablefilter="open">
                        <psdi:columndefinition description="Node" dataattribute="NODETYPE" width="80"/>
                        <psdi:columndefinition description="Transaction" dataattribute="TRANSTYPE" width="90"/>
                        <psdi:columndefinition description="Reassigned?" dataattribute="REASSIGNED" width="80" sortable="false"/>
                        <psdi:columndefinition description="Description" dataattribute="DESCRIPTION" width="180" sortable="false"/>
                        <psdi:columndefinition description="Action Processed" dataattribute="ACTIONTAKEN" width="140" sortable="false"/>
                        <psdi:columndefinition description="Memo" dataattribute="memo" width="*"/>
                        <psdi:columndefinition description="Date" dataattribute="TRANSDATE" width="90"/>
                        <psdi:columndefinition description="Labor" dataattribute="LABORCODE" width="90"/>
                </psdi:tablebody>

                <psdi:grid id="grid2" buttons="1" form="mainForm" >
		    <psdi:button text="OK" name="okdetails" />
	        </psdi:grid>
    </psdi:table>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!-- End jsp\common\workflow\detailedwfhistory.jsp -->