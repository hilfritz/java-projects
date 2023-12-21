
<!--                                                                                                                                                                                                     begin jsp\app\wotrack\feedback.jsp.                                                                                                   -->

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
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.glide.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.glide.jsp.app.wotrack.STEActions" />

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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="118,157,310,126,163,86,20"	 form="mainForm"	 vspacing="-10" >

            <!--                                                                                                                                                                                                     Row One                                                                                                   -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="12"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="WO Remarks"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="Allowable Response Time"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Allowable Repair Time"	 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Actual Response Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="response_dur"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Actual Repair Time:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="total_down_tm"	 displaytype="DEFAULT"	 readonly="true"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                       -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="130" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="115,115"	 form="mainForm"	 height="110"	 left="10"	 title="Engineer's Details"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm"	 height="110"	 left="479"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm"	 height="110"	 left="728"	 title="Manual Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="149,81"	 form="mainForm"	 height="110"	 left="245"	 title="External Party Referral"	 top="8"	 vspacing="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Telco Fault"	 mboattribute="is_telco_fault"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Power Grid Fault"	 mboattribute="is_pwgrd_fault"	 mbosetid="rec"/>
            </psdi:grid>
         </psdi:grid>
         
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 
         parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,108,125,298,93,20,179,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="12"/>
                  <psdi:textinput 	 label="Task WO Remarks"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"  readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,116,102,272"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	  readonly="true"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	  readonly="true"/>
                  <psdi:textinput 	 label="MT Remarks"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"  readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid32"	 border="true"	 colwidths="137,108,245,116,102,272"	 form="mainForm"	 gridpadding="10"	 title="Actual Problem" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Rectify Status"	 mboattribute="rectify_status"	 mbosetid="WOTask"  readonly="true"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="CT Remarks"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"  readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="5"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ver_mt"	 displaytype="DESCRIPTION"  readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Date/Time:"	 gridrow="5"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="VER_DT"	 displaytype="DATETIME"	  readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="217,141,169,453"	 form="mainForm"	 height="116"	 title="Request for Extension"	 vspacing="30" >
            <psdi:textinput 	 label="Request Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_prop_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Extension Period (hours):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_DUR_HR"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Reason:"	 mboattribute="rmk_ext_reason"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
         </psdi:grid>

<% } else {%>

               
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	
          parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="100"/>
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
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,108,125,298,93,20,179,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="12"/>
                  <psdi:textinput 	 label="Task WO Remarks"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,116,102,272"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location"	 lookup="equipment_type_wo"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"/>
                  <psdi:textinput 	 label="MT Remarks"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"/>
               </psdi:grid>
               <psdi:grid 	 id="grid32"	 border="true"	 colwidths="137,108,245,116,102,272"	 form="mainForm"	 gridpadding="10"	 title="Actual Problem" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Rectify Status"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="remedycode_wo"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="CT Remarks"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="5"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ver_mt"	 displaytype="DESCRIPTION"/>
                  <psdi:textinput 	 label="MT Verification Date/Time:"	 gridrow="5"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="VER_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="217,141,169,453"	 form="mainForm"	 height="116"	 title="Request for Extension"	 vspacing="30" >
            <psdi:textinput 	 label="Request Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_prop_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Extension Period (hours):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_DUR_HR"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Reason:"	 mboattribute="rmk_ext_reason"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
         </psdi:grid>
         
         
         
<%} %>


         <!--                                                                                                                                                                                                                                             trying to be misunderstood but it doesn't do me any good !                                                                                                                      -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                                                                             end jsp\app\wotrack\feedback.jsp.                                                                                                                                       -->
