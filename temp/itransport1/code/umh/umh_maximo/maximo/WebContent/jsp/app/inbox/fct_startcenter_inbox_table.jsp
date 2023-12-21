<%--
*************************************************************************************

Name	:	fct_startcenter_inbox_table.jsp
Author	:	adji

*************************************************************************************
--%>


<psdi:table 
	id="inboxTbl"
 	mbosetid="inboxBean" 
	scope="sacontext"
	form="WorkFlow"
	rowsperpage="10" 
	>

	<psdi:tablebody enablefilter="true"  norowmsg='<%="<br>No Inbox Assignments found for " + inboxBean.getUserName() + ".<br><br>"%>'  href="startcenter.jsp" >
		
      	<psdi:columndefinition 	 dataattribute="inbox_wo.worktype"	 description="Type"	 width="50" sortable="false" showfilterfield="true"/>
		<psdi:columndefinition description="Work Order" dataattribute="recordkey" columntype="link" parameters="actions,appname,wfid,newsite" returnvalues="{inbox},app,wfid,siteid"
		width="100"/>
      
      	<psdi:columndefinition 	 dataattribute="inbox_wo.location"	 description="Location"	sortable="false" showfilterfield="true" />
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.eqpt_typ"	 description="Equipment Type"	sortable="false" showfilterfield="true" />
      	
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.eqnum"	 description="Equipment ID"	sortable="false" showfilterfield="true" />
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.mt_code"	 description="MT Code"	 sortable="false" showfilterfield="true"/>
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.WO_WOPRIORITY.prrty_desc"	 description="WO Priority"	sortable="false" showfilterfield="true" />
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.status"	 description="WO Status"	 width="50" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="description"	 description="Instructions"	 width="150"/>
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.fault_detect_dt"	 description="Fault Detected Date"	sortable="false"  showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.TARGCOMPDATE"	 description="Target End Date"	sortable="false" showfilterfield="true" />
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.ass_contractor"	 description="Contractor"	 sortable="false" showfilterfield="true"/>
	
      	
	</psdi:tablebody>		

	<psdi:grid id="buttons" buttons="1" vspacing="-10" form="WorkFlow" > 
		<psdi:button text="Refresh" name="refresh" default="true" />
	</psdi:grid>

			
</psdi:table>

