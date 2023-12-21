
<!--                                                                                                                                                                                                   begin jsp\app\wotrack\feedback.jsp.                                                                                                  -->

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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="121,131,272,72,87,167,130"	 form="mainForm"	 vspacing="-10" >

            <!--                                                                                                                                                                                                   Row One                                                                                                  -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="Status:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Allowable Response Time:"	 gridrow="1"	 gridcol="7"	 mbosetid="rec"	 mboattribute="ALLOW_RESP_TM"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Target End Date:"	 gridrow="2"	 gridcol="7"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                    -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="149" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="92,109,154,110"	 form="mainForm"	 height="130"	 left="10"	 title="Contractor's Action"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Actual Response Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="response_dur"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Action Taken:"	 mboattribute="remarkdesc_longdescription"	 mbosetid="rec"	 numcols="60"	 numrows="2"/>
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
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="217,141,169,453"	 form="mainForm"	 height="120"	 title="Extension Period:"	 vspacing="10" >
            <psdi:textinput 	 label="Request Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Completion Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_prop_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Extension Period (days):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_DUR_DAY"	 displaytype="DEFAULT"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Reason:"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                    -->

         <!--                                                                                                                                                                   trying to be misunderstood but it doesn't do me any good !                                                                                 -->
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="40" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="156,229,105,90,100,101,89,110"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:checkbox 	 gridcol="7"	 gridrow="1"	 label="Rectify Status"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Reference WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="245,245,245,245"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"	 menutype="normal"/>
                  <psdi:textinput 	 label="Equipment:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 menutype="normal"/>
                  <psdi:textinput 	 label="Lamp Post No:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="equipment.lamp_post_num"	 readonly="true"/>
                  <psdi:textinput 	 label="KM Marking:"	 gridrow="3"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="equipment.km_marking"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="245,245,245,245"	 form="mainForm"	 gridpadding="10"	 title="Actual Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 label="Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="108,382,245,245"	 form="mainForm"	 gridpadding="10"	 height="125"	 title="Follow Up Details by LTA Staff" >
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="1"	 text="Results of Corrective Action:"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="rectify_status_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="2"/>
                  <psdi:label 	 align="right"	 gridcol="1"	 gridrow="3"	 text="Remarks:"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="2"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>

         <!--                                                                                                                                                                   trying to be misunderstood but it doesn't do me any good !                                                                                 -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                   end jsp\app\wotrack\feedback.jsp.                                                                                                  -->
