
<!--                                                                                                                                           begin jsp\app\wotrack\feedback.jsp.                                                                      -->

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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="192,141,124,166,20,102,61,135,39"	 form="mainForm"	 vspacing="-10" >

            <!--                                                                                                                                           Row One                                                                      -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="Start Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="2"	 label="Is Singtel?"	 mboattribute="is_telco_fault"	 mbosetid="rec"/>
            <psdi:checkbox 	 gridcol="9"	 gridrow="2"	 label="Is Chargeable?"	 mboattribute="is_chargeable"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Target Completion Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Respond By Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="3"	 label="Is Power Grid?"	 mboattribute="is_pwgrd_fault"	 mbosetid="rec"/>
         </psdi:grid>

         <!--                                                                                                                -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="165" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="92,109,154,110"	 form="mainForm"	 height="150"	 left="10"	 title="Engineer's Action"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURE.FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="45"	 title="Failure Class Description:"/>
               <psdi:textinput 	 label="Engineer:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Response Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:label 	 gridcol="1"	 gridrow="4"	 text="Action Taken:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="4"	 mboattribute="remarkdesc_longdescription"	 mbosetid="rec"	 numcols="60"	 numrows="2"/>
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

         <!--                                                                                                                -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475"	 form="mainForm"	 vspacing="12" >
            <psdi:table	 form="mainForm"	 id="failure_report"	 mbosetid="failurereport"	 parentmbo="rec"	 relationship="FAILUREREPORT"	 rowsperpage="10"	 tabletype="editablenodetails"	 width="465" >
               <psdi:tablebody	 enablefilter="false"	 norowmsg="No codes found." >
                  <psdi:columndefinition 	 dataattribute="type"	 description="Type"	 sortable="false"/>
                  <psdi:columndefinition 	 dataattribute="failurecode"	 description="Code"	 sortable="false"/>
                  <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 sortable="false"/>
               </psdi:tablebody>
               <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="150"	 colwidths="475"	 form="mainForm" >
                  <psdi:button 	 action="listfailurecodes"	 name="listfailurecodes"	 text="Select Failure Codes"/>
               </psdi:grid>
            </psdi:table>
         </psdi:grid>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="123,376"	 form="mainForm"	 height="120"	 left="497"	 title="Request for Extension"	 top="364" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Period (hrs):"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_dur_hr"	 displaytype="DEFAULT"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="50"	 numrows="2"/>
         </psdi:grid>

         <!--                                                                                                         trying to be misunderstood but it doesn't do me any good !                                                    -->
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="40" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="wosequence"	 description="Sequence"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="taskid"	 description="Task ID"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="cmp_type"	 description="Component Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="cmp_desc"	 description="Component Description"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="cmp_qty_repl"	 description="Component Quantity Replaced"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="cmp_pole_no"	 description="Pole No."	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="cmp_pole_type"	 description="Pole Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="faulty_status"	 description="Faulty Status"	 width="20%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="90,100,300,90,100,90,100,110"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="taskid"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 lookup="longdesc"	 title="Description:"/>
                  <psdi:textinput 	 label="Sequence:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="wosequence"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Faulty Status:"	 gridrow="1"	 gridcol="7"	 mbosetid="WOTask"	 mboattribute="faulty_status"	 displaytype="DEFAULT"	 lookup="faulty_status_wo"/>
                  <psdi:textinput 	 label="Reference WO:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="245,245,245,245"	 form="mainForm1"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 menutype="normal"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="245,245,245,245"	 form="mainForm1"	 gridpadding="10"	 title="Component Information" >
                  <psdi:textinput 	 label="Component Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_type"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 label="Component Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="cmp_desc"/>
                  <psdi:textinput 	 label="Quantity Replaced:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_qty_repl"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="cmp_pole_no"/>
                  <psdi:textinput 	 label="Pole Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_pole_type"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="245,245,245,245"	 form="mainForm1"	 gridpadding="10"	 title="Pole Information" >
                  <psdi:textinput 	 label="High Pole No. Affected:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="high_pole_no_afft"/>
                  <psdi:textinput 	 label="Ground Pole No. Affected"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="grnd_pole_no_afft"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="110" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>

         <!--                                                                                                           trying to be misunderstood but it doesn't do me any good !                                                     -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                           end jsp\app\wotrack\feedback.jsp.                                                                      -->
