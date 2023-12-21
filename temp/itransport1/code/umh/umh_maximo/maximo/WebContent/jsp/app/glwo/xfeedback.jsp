
<!--                                                                                                                                                             begin jsp\app\wotrack\feedback.jsp.                                                                               -->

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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="118,157,328,126,100,104,47"	 form="mainForm"	 vspacing="-10" >

            <!--                                                                                                                                                             Row One                                                                               -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="12"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="1"	 label="Telco Fault"	 mboattribute="is_telco_fault"	 mbosetid="rec"/>
            <psdi:textinput 	 label="WO Remarks"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="Allowable Response Time"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="2"	 label="Power Grid Fault"	 mboattribute="is_pwgrd_fault"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Actual Response Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="response_dur"	 displaytype="DEFAULT"/>
         </psdi:grid>

         <!--                                                                                                                                           -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="130" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="107,94,128,136"	 form="mainForm"	 height="110"	 left="10"	 title="Engineer's Details"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm"	 height="110"	 left="479"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm"	 height="110"	 left="728"	 title="Manual Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="217,141,169,453"	 form="mainForm"	 height="116"	 left="11"	 title="Extension Period:"	 top="255"	 vspacing="10" >
            <psdi:textinput 	 label="Request Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_prop_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Extension Period (days):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_DUR_HR"	 displaytype="DEFAULT"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Reason:"	 mboattribute="rmk_ext_reason"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                                                                       -->

         <!--                                                                                                                                                                                                     trying to be misunderstood but it doesn't do me any good !                                                                                                  -->
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,108,95,307,33,101,89,110"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"	 size="12"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,116,102,272"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 lookup="equipment_type_wo"	 menutype="eqloc"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 lookup="longdec"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"	 menutype="normal"/>
                  <psdi:textinput 	 label="Equipment:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 menutype="normal"/>
                  <psdi:textinput 	 label="MT Remarks"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,116,102,272"	 form="mainForm"	 gridpadding="10"	 title="Actual Problem" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Rectify Status"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 title="Work Order Description:"/>
                  <psdi:textinput 	 label="CT Remarks"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>

         <!--                                                                                                                                                                                                     trying to be misunderstood but it doesn't do me any good !                                                                                                  -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                                     end jsp\app\wotrack\feedback.jsp.                                                                                                                   -->
