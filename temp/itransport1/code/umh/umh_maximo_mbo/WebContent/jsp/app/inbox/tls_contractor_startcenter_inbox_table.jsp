<%--
*************************************************************************************

Name	:	tls_contractor_startcenter_inbox_table.jsp

Author 	:	adji
*************************************************************************************
--%>


<psdi:table 
	id="inboxTbl"
 	mbosetid="inboxBean" 
	scope="sacontext"
	form="WorkFlow"
	rowsperpage="10" 
	>

	<psdi:tablebody enablefilter="true" skipempty="true" norowmsg='<%="<br>No Inbox Assignments found for " + inboxBean.getUserName() + ".<br><br>"%>'  href="startcenter.jsp" >
		
      	<psdi:columndefinition 	 dataattribute="inbox_wo.worktype"	 description="WO Type"	 width="50" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.pm.pm_typ"	 description="PM Type"	sortable="false" showfilterfield="false"/>
		<psdi:columndefinition   description="Work Order" dataattribute="recordkey" columntype="link"  parameters="actions,appname,wfid,newsite" returnvalues="{inbox},app,wfid,siteid" width="100"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.loc_division"	 description="Division"	 width="80" sortable="false" showfilterfield="true"/> 
      	<psdi:columndefinition 	 dataattribute="inbox_wo.location"	 description="TS ID"	 width="50" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.intersec_num"	 description="INT No"	 width="50" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.location.description"	 description="Location"	 width="250" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.description"	 description="LTA Remarks"	 width="200" sortable="false" showfilterfield="true"/>
      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.rept_failurecode"	 description="Reported Failure Class"	 width="80" sortable="false" showfilterfield="true"/>       	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.status"	 description="WO Status"	 width="50" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="description"	 description="Instructions"	 width="150"/>
      	      	
      	<psdi:columndefinition 	 dataattribute="inbox_wo.notify_dt"	 description="Notify Date/Time"	 width="100" sortable="false" showfilterfield="true"/>
      	<psdi:columndefinition 	 dataattribute="inbox_wo.targcompdate"	 description="Target End Date/Time"	 width="100" sortable="false" showfilterfield="true"/>
		
		
	
	</psdi:tablebody>		

	<psdi:grid id="buttons" buttons="1" vspacing="-10" form="WorkFlow" > 
		<psdi:button text="Refresh" name="refresh" default="true" />
	</psdi:grid>

			
</psdi:table>

