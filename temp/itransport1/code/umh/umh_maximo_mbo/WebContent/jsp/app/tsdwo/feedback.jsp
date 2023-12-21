
<!--                                                                                                                                                                                                                                                 begin jsp\app\wotrack\feedback.jsp.                                                                                                                         -->

<%--                                                                                                                                                                                                                                              
*********************************************************************************************************
Name: feedback.jsp


Failure Reporting tab on Work Orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                                                                                                                        --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*  , psdi.app.workorder.*"%>
<%@ include file="../../common/system/header.jsp" %>


<%--                                                                                                                                                                        Result set, Workorder, query, bookmark, userprefs beans                                                                                    --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">

<psdi:appdefault mboattribute="wo9" defaultvalue="TSDWO"/>

</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                                                                      Bean for children table on Plans and Actuals tab                                                                                    -->
<psdi:usembosetbean id="children" parentmbo="rec" relationship="SHOWCHILDREN" />
<psdi:actionpopupslist actionslist="STATUS,CHILDSTATUS,TASKSTATUS"/>


<psdi:handlerequest classname="ste.tls.jsp.common.STENavbarHandler" />

<html>
   <head>
<title>MAXIMO - Work Order Tracking - Feedback</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="feedback.jsp?"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="160,121,141,133,72,229,118"  form="mainForm"	 title="Location Details"	 vspacing="-10" >
            <psdi:textinput 	 label="Region:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="intersec_num"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DEFAULT"	 readonly="true"	 size="70"/>
			
			<%if(rec.getString("origin_wo")!=""){
      
      %>
			<psdi:textinput  label="Feeder Cable Laid:"	 gridrow="1" gridcol="4"  mbosetid="rec"  mboattribute="WO_LOCATION.FEEDER_CABLE" displaytype="DEFAULT"	 readonly="true"/>
			<psdi:textinput  label="Pavement Type:"	 gridrow="2"	 gridcol="4"  mbosetid="rec"  mboattribute="WO_LOCATION.PAVE_TYP"	 displaytype="DEFAULT"	 readonly="true"/>
			<psdi:textinput  label="Recabling Date:"  gridrow="3" gridcol="4" mbosetid="rec" mboattribute="WO_LOCATION.RECABLING_DT" displaytype="DEFAULT"	 readonly="true"/>


			 <psdi:grid id="grid8"  colwidths="209,187,86" top="12" form="mainForm"  >
                <psdi:checkbox label="ORR:"	gridrow="1" gridcol="6"  value="O"	mbosetid="rec"	 mboattribute="location.orr" readonly="true"/>
                 <psdi:checkbox  label="IRR:" gridrow="1" gridcol="7"  value="I"	mbosetid="rec"	 mboattribute="location.irr" readonly="true"/>
				  <psdi:textinput 	 label="GRC:"			 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="location.grc"	 displaytype="DEFAULT" readonly="true" size="36" />
			 <psdi:textinput 	 label="CDC:"			 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="location.cdc"	 displaytype="DEFAULT" readonly="true" size="36" />
			 <psdi:textinput 	 label="Constituency:"	 gridrow="4"	 gridcol="6"	 mbosetid="rec"	 mboattribute="location.constituency" displaytype="DEFAULT" readonly="true"  size="36" />
                 </psdi:grid>        
            
			
			
			 

		 <% } else {%>
		  <% } %>

         </psdi:grid>
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="269,147,306,124,132"	 form="mainForm"	 title="Work Order Details" >

            <!--                                                                                                                                                                                                                                                 Row One                                                                                                                         -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 label="Status:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Faulty Detector Loops Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DEFAULT"	 size="70"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            
            
            
      <%if(rec.getString("origin_wo")!=""){
      
      %>
            <psdi:textinput 	 label="Dept/Agency:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="department"	 displaytype="DATETIME"	 lookup="departmentlist"/>
            <psdi:textinput 	 label="Latest Loops Reinstatement Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LTST_REINST_DT"	 displaytype="DATETIME" readonly="true"/>
            <psdi:textinput 	 label="Date of Loops Reinstatement:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="REINST_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
         	<psdi:textinput 	 label="Job Completed:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	  readonly="true"/>
   
      
      <% } else {%>
      
      		<psdi:textinput 	 label="Allowable Response Time (h:min):"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Response Duration (h:min):"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="response_dur"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:label 	 align="left"	 gridcol="5"	 gridrow="4"	 text="[M. Arrived on Site - Notify Date/Time]"/>
            
      		<psdi:textinput 	 label="Contractor's Report Submission Deadline:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targ_rept_fdbck_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Contractor's Report Response Duration (h:min):"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="FDBCK_RESP_DUR"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Contractor's Report Submission Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="REPT_FDBCK_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            
      
         	
      <% } %>
         </psdi:grid>

				<%if(rec.getString("origin_wo")!=""){
      
      %>
			<psdi:grid 	 id="grid3"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="220" >
		     <psdi:grid 	 id="grid1"	 border="true"	 colwidths="92,109,154,110"	 height ="125" left="14" form="mainForm" title="External Agencies Details"	 vspacing="0" >
			 <psdi:textinput 	 label="Officer Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="OFFICER_NAME"	 displaytype="DEFAULT"	/>
			 <psdi:textinput 	 label="Department:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOOPDEPARTMENT"	 displaytype="DEFAULT"	readonly="true" />
			 <psdi:textinput 	 label="Company:"	 gridrow="3"  gridcol="2"	 mbosetid="rec"	 mboattribute="LOOPCOMPANY"	 displaytype="DEFAULT" size="22"	/>
			 <psdi:textinput 	 label="Contact Number(office):"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="OFFCONTACTNO"	 displaytype="DEFAULT"	size="15"/>
			 <psdi:textinput 	 label="Contact Number(HP):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="HPCONTACTNO"	 displaytype="DEFAULT"	size="15" />
			 <psdi:textinput 	 label="Advanced A/C No:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ADVANCEDACCNO"	 displaytype="DEFAULT"	size="15" />
			 <psdi:textinput 	 label="Email:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOOPEMAIL"	 displaytype="DEFAULT"	size="30" />    
			 <psdi:textinput 	 label="SAP No:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="sapno"	 displaytype="DEFAULT"	size="15" />
         </psdi:grid>

         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="92,109,154,110"	 form="mainForm"	height ="125" title="Engineer's Action"	top="12" left="485" vspacing="0" >
			 <psdi:textinput 	 label="Engineer:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ENGINEER"	 displaytype="DEFAULT"	/>
			 <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ENG_PHONE"	 displaytype="DEFAULT"	/>
			 <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ENG_APPT"	 displaytype="DEFAULT"	/>
            <psdi:textarea 	 label="Action Taken:"   gridcol="2"	 gridrow="3"	 mboattribute="RMK_ACT_CT"	 mbosetid="rec"	 numcols="67"	 numrows="2" />
			<!--psdi:textarea 	 label="Action Taken:"   gridcol="2"	 gridrow="3"	 mboattribute="remarkdesc_longdescription"	 mbosetid="rec"	 numcols="67"	 numrows="2" /-->
         </psdi:grid>
		
		   <psdi:grid 	 id="grid1"	 border="true"	 colwidths="92,129,154,560"	 form="mainForm"	height ="75" title="DLP Status"	top="140" left="14" vspacing="0" >
            <psdi:textarea 	 gridcol="1"	 gridrow="1"	 mboattribute="dlp_info"	 mbosetid="rec"	 numcols="175"	 numrows="2"	 readonly="true"/>
         </psdi:grid>
		 
		 </psdi:grid>
<% } %>

      <%if(rec.getString("origin_wo")==""){
      
      %>
         <!--                                                                                                                                                                                                                                                                         -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="134"	  >
               <psdi:grid 	 id="grid1"	 border="true"	colwidths="112,109,154,110"	 form="mainForm"	 left="14"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="112,109,154,110"	 form="mainForm"	 left="482"	 title="Manual Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
         </psdi:grid>
         
         
      <% } %>
         
		
		<%if(rec.getString("origin_wo")!=""){
      
      %>
          <psdi:grid 	 id="grid1"	 top='630' left='13' vspacing="0" >
		    <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Faulty Detector Loops Details for Work Order {0}"	 titleattributes="wonum"	  >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectified / Repaired" />
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loops No"  />
               <!--psdi:columndefinition 	 dataattribute="equipment.func"	 description="Function"  /-->
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"  />
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"  />
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code" />
               
               
      <%if(rec.getString("origin_wo")!=""){
      
      %>
               
			    <psdi:columndefinition 	 dataattribute="LASTREPAIRDT"	 description="Last Repair Date"  />
				<psdi:columndefinition 	 dataattribute="REINST_DT"	 description="Reinstatement Date"  />
               <psdi:columndefinition 	 dataattribute="department"	 description="Dept/Agency"   />
      
      <% } %>
               
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"  />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="2"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
               <psdi:button 	 name="copytoalltask"	 text="Copy to All"	 tooltip="from 1st Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	  colwidths="124,108,109,106,190,99,105,139"  form="mainForm"	 gridpadding="10"	 title="Fault Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Is Loop Faulty?"	 mboattribute="loops_faulty"	 mbosetid="WOTask"/>
				  <psdi:textinput 	 label="Last Repair Date:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="LASTREPAIRDT"	 readonly="true" />
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 longdescreadonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Loops No:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 required="true"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="124,108,109,106,190,99,105,139"	 form="mainForm"	 gridpadding="10"	 title="Actual Feedback Details" >
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"/>
                  <psdi:checkbox 	 gridcol="6"	 gridrow="1"	 label="Rectified/Repaired"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="1"	 gridcol="8"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="remedycode_wo"/>
                  
                  
      <%if(rec.getString("origin_wo")!=""){
      
      %>
                  <psdi:textinput 	 label="Date of Loops Reinstatement:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="REINST_DT"	 displaytype="DATE"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Dept/Agency:"	 gridrow="2"	 gridcol="8"	 mbosetid="WOTask"	 mboattribute="department"	 lookup="departmentlist"/>
               
      <% } %>
                  <psdi:textinput 	 label="CT Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true" size="40"/>
                  
               
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="4"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  <psdi:button 	 name="copytoalltask"	 text="Copy to All"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
                
      <%if(rec.getString("origin_wo")==""){
      
      %>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="106,126,206,543"	 form="mainForm"	 height="130"	 title="Request for Extension"	 vspacing="50" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Actual Completion Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_ACT_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EOT_PROP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="3"/>
         </psdi:grid>	
   
      <% } %>
	   </psdi:grid>

  <% } else {%>

			 
		    <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Faulty Detector Loops Details for Work Order {0}"	 titleattributes="wonum"	  >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectified / Repaired"  />
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loops No"  />
               <!--psdi:columndefinition 	 dataattribute="equipment.func"	 description="Function"  /-->
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code" />
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"  />
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"  />
               
               
      <%if(rec.getString("origin_wo")!=""){
      
      %>
              
			   <psdi:columndefinition 	 dataattribute="LASTREPAIRDT"	 description="Last Repair Date"  />
			    <psdi:columndefinition 	 dataattribute="REINST_DT"	 description="Reinstatement Date"  />
               <psdi:columndefinition 	 dataattribute="department"	 description="Dept/Agency"   />

      
      <% } %>
               
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"  />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="2"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
               <psdi:button 	 name="copytoalltask"	 text="Copy to All"	 tooltip="from 1st Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	  colwidths="124,108,109,106,190,99,105,139"  form="mainForm"	 gridpadding="10"	 title="Fault Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Is Loop Faulty?"	 mboattribute="loops_faulty"	 mbosetid="WOTask"/>
				  <psdi:textinput 	 label="Last Repair Date:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="LASTREPAIRDT"	 readonly="true" />
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 longdescreadonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Loops No:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 required="true"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="124,108,109,106,190,99,105,139"	 form="mainForm"	 gridpadding="10"	 title="Actual Feedback Details" >
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"/>
                  <psdi:checkbox 	 gridcol="6"	 gridrow="1"	 label="Rectified/Repaired"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="1"	 gridcol="8"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="remedycode_wo"/>
                  
                  
      <%if(rec.getString("origin_wo")!=""){
      
      %>
                  <psdi:textinput 	 label="Date of Loops Reinstatement:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="REINST_DT"	 displaytype="DATE"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Dept/Agency:"	 gridrow="2"	 gridcol="8"	 mbosetid="WOTask"	 mboattribute="department"	 lookup="departmentlist"/>
               
      <% } %>
                  <psdi:textinput 	 label="CT Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true" size="40"/>
                  
               
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="4"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  <psdi:button 	 name="copytoalltask"	 text="Copy to All"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
                
      <%if(rec.getString("origin_wo")==""){
      
      %>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="106,126,206,543"	 form="mainForm"	 height="130"	 title="Request for Extension"	 vspacing="50" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Actual Completion Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_ACT_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EOT_PROP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="3"/>
         </psdi:grid>	
   
      <% } %>
	  
  <% } %>
	    
         <!--                                                                                                                                                                                                                 trying to be misunderstood but it doesn't do me any good !                                                                                                        -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                                                 end jsp\app\wotrack\feedback.jsp.                                                                                                                         -->
