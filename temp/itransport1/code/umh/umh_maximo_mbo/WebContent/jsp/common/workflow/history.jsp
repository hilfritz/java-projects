<!-- Begin jsp/common/workflow/history.jsp -->

<%--
*************************************************************************************

Name:	history.jsp

This page displays the history of the workflow process

*************************************************************************************
Copyright 2001 MRO Software, Inc. and MRO.com, Inc.
*************************************************************************************
--%>
		<psdi:table
			id="history"
			mbosetid="wfhistory"
			parentmbo="rec"
			relationship="NONE"
			classname="psdi.jsp.beans.HistoryWFMboSetBean"
			rowsperpage="10"
			title="Workflow History"
			left="8"
			width="960"
			form="mainForm"
                        apprestrictions="(NODETYPE!='WFCONDITION') and (NODETYPE!='WFSUBPROCESS') and (TRANSTYPE!='WFASSIGNCOMP')">
			<psdi:tablebody norowmsg="Workflow has not started for this record." nohighlight="true" enablefilter="true">
				<psdi:columndefinition description="Node" dataattribute="NODETYPE" width="80"/>
                                <psdi:columndefinition description="Reassigned?" dataattribute="REASSIGNED" width="80" sortable="false"/>
                                <psdi:columndefinition description="Description" dataattribute="DESCRIPTION" width="180" sortable="false"/>
                                <psdi:columndefinition description="Action Processed" dataattribute="ACTIONTAKEN" width="140" sortable="false"/>
				<psdi:columndefinition description="Memo" dataattribute="memo" width="*"/>
                                <psdi:columndefinition description="Date" dataattribute="TRANSDATE" width="90"/>
                                <psdi:columndefinition description="Labor" dataattribute="LABORCODE" width="90"/>
			</psdi:tablebody>

                        <psdi:grid id="buttons1" buttons="1" buttonwidth="120" colwidths="960" form="mainForm">
                            <psdi:button text="Detailed History" name="detailedwfhistory" />
                        </psdi:grid>
		</psdi:table>

<!-- End jsp/common/workflow/history.jsp -->