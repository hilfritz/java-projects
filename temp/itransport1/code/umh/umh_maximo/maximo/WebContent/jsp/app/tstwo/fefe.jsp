
<!--                                                                                                                                                                                                 begin jsp\app\wotrack\feedback.jsp.                                                                                                 -->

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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="153,119,116,183,408"	 form="mainForm"	 title="Location Details"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="intersec_num"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DEFAULT"	 readonly="true"	 size="70"/>
         </psdi:grid>
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="192,141,167,246,20,20,20,135,39"	 form="mainForm"	 height="103"	 vspacing="0" >

            <!--                                                                                                                                                                                                 Row One                                                                                                 -->
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,50"	 form="mainForm"	 left="812"	 title="External Parties"	 top="7"	 vspacing="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Is Singtel?"	 mboattribute="is_telco_fault"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Is Power Grid?"	 mboattribute="is_pwgrd_fault"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Target Completion Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Allowable Response Time:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                 -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="140"	 vspacing="10" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="92,109,154,110"	 form="mainForm"	 height="122"	 left="10"	 title="Engineer's Action"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Actual Response Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="response_dur"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Action Taken by CT:"	 mboattribute="rmk_act_ct"	 mbosetid="rec"	 numcols="64"	 numrows="2"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm"	 left="479"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm"	 left="728"	 title="Manual Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="20" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Reported Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Actual Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="cmp_type"	 description="Component Type"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,157,81,338,24,33,100,110"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
                  <psdi:checkbox 	 gridcol="8"	 gridrow="1"	 label="Rectified?"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,133,106,251"	 form="mainForm1"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Spesific Component Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 applink="failure"	 lookup="component_type_wo"	 menutype="normal"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="REPT_CMP_POLENO"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,133,106,251"	 form="mainForm1"	 gridpadding="10"	 title="Actual Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Remedy Description:"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="150"	 numrows="2"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Is Chargeable?"	 mboattribute="is_chargeable"	 mbosetid="WOTask"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="6"	 label="Payment Remarks:"	 mboattribute="is_chargeable_longdescription"	 mbosetid="rec"	 numcols="150"	 numrows="2"/>
                  <psdi:textinput 	 label="Spesific Component Type:"	 gridrow="8"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_type"	 applink="failure"	 lookup="component_type_wo"	 menutype="normal"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="8"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_pole_no"/>
                  <psdi:textinput 	 label="Model:"	 gridrow="9"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_model"/>
                  <psdi:textinput 	 label="Quantity Replaced:"	 gridrow="9"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_qty_repl"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="106,126,206,543"	 form="mainForm"	 height="120"	 title="Request for Extension"	 vspacing="30" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Actual Completion Date"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_ACT_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EOT_PROP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="2"/>
         </psdi:grid>

         <!--                                                                                                                                                                 trying to be misunderstood but it doesn't do me any good !                                                                                -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                 end jsp\app\wotrack\feedback.jsp.                                                                                                 -->
