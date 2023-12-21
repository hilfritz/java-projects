
<!--                                                                                                                                                                                                                                                                     begin jsp\app\wotrack\feedback.jsp.                                                                                                                                   -->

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



<psdi:standardappsets mboname="WORKORDER" recordclass="ste.emas.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.emas.jsp.app.wotrack.STEActions">
</psdi:standardappsets>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Work Order Tracking - Feedback</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="feedback.jsp?"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="116,136,142,193,111,177,105"	 form="mainForm"	 vspacing="-10" >

            <!--                                                                                                                                                                                                                                                                     Row One                                                                                                                                   -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 label="Allowable Response Time (hh:mm):"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="ALLOW_RESP_TM"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="Target Response Date/Time:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="targ_resp_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Actual Response Time (hh:mm):"	 gridrow="2"	 gridcol="7"	 mbosetid="rec"	 mboattribute="response_dur"	 readonly="true"/>
            <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Allowable Down Time (hh:mm):"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="allow_down_tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="4"	 gridcol="5"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Actual Down Time (hh:mm):"	 gridrow="4"	 gridcol="7"	 mbosetid="rec"	 mboattribute="down_dur"	 readonly="true"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                                                                                                                       -->
        <psdi:grid 	 id="grid2"	 border="true"	 colwidths="875,105"	 form="mainForm"	 height="249" >
            
			<psdi:grid 	 id="grid3"	 border="true"	 colwidths="110,135"	 form="mainForm"	 height="110"	 left="10"	 title="PDA Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PDA_ACK_TM"	     displaytype="DATETIME" readonly="true"/>
               <psdi:textinput 	 label="Arrive On Site:" gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PDA_INPRG_TM"	 displaytype="DATETIME" readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"     gridcol="2"	 mbosetid="rec"  mboattribute="PDA_JOBDONE_TM"	 displaytype="DATETIME" readonly="true"/>
            </psdi:grid>

            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="110,135"	 form="mainForm"	 left="320"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>

            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="110,135"	 form="mainForm"	 left="580"	 title="Contractor's Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
		  </psdi:grid>

			<psdi:grid 	 id="grid3"	 border="true"	 colwidths="875,107"	 form="mainForm"	top='350' height="145" left="14" >
			<psdi:grid 	 id="grid6"	 border="true"	 colwidths="92,109,154,110"	 form="mainForm"	 height="130"	 left="16"	 title="Site Personnel"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT" readonly="true"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT" readonly="true"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT" readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Action Taken by CT:"	 mboattribute="rmk_act_ct"	 mbosetid="rec"	 numcols="60"	 numrows="2" readonly="true"/>
            </psdi:grid>

			<psdi:grid 	 id="grid7"	 border="true"	 colwidths="92,109,154,110"	 form="mainForm"	 left="489"	 title="Rectified Fault Verification"	top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="VER_DT"	 displaytype="DATETIME"	lookup="datelookup"  />
               <psdi:textinput 	 label="Name:"	    gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MT_VERIFY_NAME"	displaytype="DEFAULT" />
            </psdi:grid>

			</psdi:grid>
         


         <psdi:grid  id="grid7"	 border="true"	 colwidths="217,141,170,452"	 form="mainForm"	 height="120"	top='500' left='13' title="First Request for EOT"	 vspacing="10" >
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INITIAL_EOT_PROP_D"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Extension Period (days):"	gridrow="1"	 gridcol="4"  mbosetid="rec"	 mboattribute="INITIAL_EOT_DUR_DA"	 displaytype="DEFAULT" />
            <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Reason:"	 mboattribute="INITIAL_RMK_EXT_RE"	 mbosetid="rec"	 numcols="100"	 numrows="2" />
         </psdi:grid>

		 <psdi:grid  id="grid8"	 border="true"	 colwidths="217,141,170,452"	 form="mainForm"	 height="120"  top='630' left='13' title="Second Request for EOT"	 vspacing="10" >
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SECOND_EOT_PROP_DT"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Extension Period (days):"	 gridrow="1"	gridcol="4"	 mbosetid="rec"	 mboattribute="SECOND_EOT_DUR_DAY"	 displaytype="DEFAULT" />
            <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Reason:"	 mboattribute="SECOND_RMK_EXT_REA"	 mbosetid="rec"	 numcols="100"	 numrows="2" />
         </psdi:grid>

		 <psdi:grid  id="grid9"	 border="true"	 colwidths="217,141,170,452"  form="mainForm"	 height="120"	 top='760' left='13' title="Final Request for EOT"	 vspacing="10" >
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="FINAL_EOT_PROP_DT"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Extension Period (days):"	 gridrow="1"	gridcol="4"	mbosetid="rec"	 mboattribute="FINAL_EOT_DUR_DAY"	 displaytype="DEFAULT" />
            <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Reason:"	 mboattribute="FINAL_RMK_EXT_REAS"	 mbosetid="rec"	 numcols="100"	 numrows="2" />
         </psdi:grid>

         <!--                                                                                                                                                                                                                                                                                                       -->

         <!--            
         
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>
                                                                                                                                                                                  trying to be misunderstood but it doesn't do me any good !                                                                                                                  -->
		 <psdi:grid 	 id="grid1"	 top='890' left='13' vspacing="-10" >
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"
         	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"
         	 	 titleattributes="wonum"	 vspacing="40" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="150" />
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="116,114,135,215,77,169,134,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="50" readonly="true"/>
                  <psdi:textinput 	 label="Fault Detected Date/Time:"	 gridrow="1"	 gridcol="7"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid20"	 border="true"	 colwidths="116,107,207,105,170,275"	 form="mainForm"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="loc_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="location"	 readonly="true" size="20"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 readonly="true" size="20"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Environmental Condiion:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="env_cond"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="116,103,271,109,105,276"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 size="50" readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid32"	 border="true"	 colwidths="116,103,271,109,105,276"	 form="mainForm"	 gridpadding="10"	 title="Actual Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40" />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="CT Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 size="50" readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 text="Done" default="true"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
          </psdi:grid>


<% } else {%>
                                                                                                                                                                                                                         trying to be misunderstood but it doesn't do me any good !                                                                                                                  -->
																																													 <psdi:grid 	 id="grid1"	 top='910' left='13' vspacing="-10" >
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="40" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="150"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="116,114,135,215,77,169,134,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="50"/>
                  <psdi:textinput 	 label="Fault Detected Date/Time:"	 gridrow="1"	 gridcol="7"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid20"	 border="true"	 colwidths="116,107,207,105,170,275"	 form="mainForm"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="loc_typ"	 lookup="location_type"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="location"	 lookup="locations" size="20"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment" size="20"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Environmental Condition:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="env_cond" lookup="env_cond_wo"  />
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="116,103,271,109,105,276"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode" />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 size="50"/>
               </psdi:grid>
               <psdi:grid 	 id="grid32"	 border="true"	 colwidths="116,103,271,109,105,276"	 form="mainForm"	 gridpadding="10"	 title="Actual Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"  />
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"  />
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="remedycode_wo"  />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="CT Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 size="50"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
          </psdi:grid>
               
<%} %>


         <!--                                                                                                                                                                                                                                     trying to be misunderstood but it doesn't do me any good !                                                                                                                  -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                                                                     end jsp\app\wotrack\feedback.jsp.                                                                                                                                   -->
