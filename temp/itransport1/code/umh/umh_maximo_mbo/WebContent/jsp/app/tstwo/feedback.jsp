
<!--                                                                                                                                                                                                                               begin jsp\app\wotrack\feedback.jsp.                                                                                                                -->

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
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">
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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="153,119,116,183,408"	 form="mainForm"	 title="Location Details"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="intersec_num"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DEFAULT"	 readonly="true"	 size="70"/>
         </psdi:grid>
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="228,139,288,325"	 form="mainForm"	 title="Work Order Details"	 vspacing="0" >

            <!--                                                                                                                                                                                                                               Row One                                                                                                                -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Target Response Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targ_resp_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Allowable Response Time (h:min):"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Allowable Down Time (h:min):"	 gridrow="8"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_down_tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Actual Down Time (h:min):"	 gridrow="9"	 gridcol="4"	 mbosetid="rec"	 mboattribute="down_dur"	 displaytype="DEFAULT" readonly="true"/>
            <psdi:textinput 	 label="Initial Response Time (h:min):"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INITIAL_RESP_TM"	 displaytype="DEFAULT" readonly="true"/>
			 <psdi:textinput 	 label="Final Response Time (h:min):"	 gridrow="9"	 gridcol="2"	 mbosetid="rec"	 mboattribute="FINAL_RESP_TM"	 displaytype="DEFAULT" readonly="true"/>

			<psdi:grid 	 id="grid1"	 colwidths="80,56" form="mainForm"	 height="150"	 left="700"	 title="Weather Conditions:" top="1"	 vspacing="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Sunny"	 mboattribute="WEATHER_COND_SUNNY"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Drizzling"	 mboattribute="WEATHER_COND_DRIZZ"	 mbosetid="rec"/>
			   <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Raining"	 mboattribute="WEATHER_COND_RAIN"	 mbosetid="rec"/>
			   <psdi:checkbox 	 gridcol="2"	 gridrow="4"	 label="Heavy Rain"	 mboattribute="WEATHER_COND_HRAIN"	 mbosetid="rec"/>
			   <!--psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Lighting"	 mboattribute="WEATHER_COND_LIGHT"	 mbosetid="rec"/-->
			   <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Cloudy"	 mboattribute="WEATHER_COND_CLOUD"	 mbosetid="rec"/>
			   <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Thunder & Lighting"	 mboattribute="WEATHER_COND_THUND"	 mbosetid="rec"/>
            </psdi:grid>

         </psdi:grid>

         <!--                                                                                                                                                                                                                                              -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="170"	 vspacing="10" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="120,120"	 form="mainForm"	 height="150"	 left="185"	 title="Engineer's Action"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm" height="150"	 left="433"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="140,150"	 form="mainForm" height="150"	 left="682"	 title="Manual Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="1st Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
			   <psdi:textinput 	 label="2nd Arrived on Site:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_final_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="1st Job Comp:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
			   <psdi:textinput 	 label="2nd Job Comp:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jbdone_fnl_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="120,50"	 form="mainForm"	 height="150"	 left="10"	 title="External Parties"	 top="8"	 vspacing="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Telco Fault"	 mboattribute="is_telco_fault"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Power Grid Fault"	 mboattribute="is_pwgrd_fault"	 mbosetid="rec"/>
            </psdi:grid>
         </psdi:grid>


		  <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="127"	 vspacing="10" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,110,130,110,130,110"	 form="mainForm"	 height="110"	 left="10"	 title="PDA Response"	 top="8"	 vspacing="0" >
                <psdi:textinput  label="Acknowledged:"	        gridrow="1"	gridcol="2"	 mbosetid="rec"	 mboattribute="PDA_ACK_TM"	displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="1st Arrived on Site:"	gridrow="2"	gridcol="2"	 mbosetid="rec"	 mboattribute="PDA_INPRG_TM" displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Sim No:"	        gridrow="2"	gridcol="4"	 mbosetid="rec"	 mboattribute="PDA_INPRG_SIMNUM" displaytype="DEFAULT"	 readonly="true" size="16" />

			   <psdi:textinput 	 label="2nd Arrived on Site:" gridrow="3" gridcol="2" mbosetid="rec" mboattribute="PDA_INPRGSCD_TM" displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Sim No:"	        gridrow="3"	gridcol="4"	 mbosetid="rec"	 mboattribute="PDA_INPSCD_SIMNUM" displaytype="DEFAULT"	 readonly="true" size="16" />

			   <psdi:textinput 	 label="1st Job Completed:"	gridrow="2"	gridcol="6"	 mbosetid="rec"	 mboattribute="PDA_JOBDONE_TM" displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Sim No:"	    gridrow="2"	gridcol="8"	 mbosetid="rec"	 mboattribute="PDA_JOBDONE_SIMNUM" displaytype="DEFAULT"	 readonly="true" size="16" />

			   <psdi:textinput 	 label="2nd Job Completed:"	gridrow="3"	gridcol="6"	 mbosetid="rec"	mboattribute="PDA_JOBDONESCD_TM" displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Sim No:"	    gridrow="3"	gridcol="8"	 mbosetid="rec"	 mboattribute="PDA_JOBDONESCD_SIM" displaytype="DEFAULT"	 readonly="true" size="16" />
            </psdi:grid>
          </psdi:grid>
           
           <psdi:grid 	 id="grid2"	 border="true"	 colwidths="455,505"	 form="mainForm"	 height="127"	 vspacing="10" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,110,130,110,130,110"	 form="mainForm"	 height="110"	 left="10"	 title="MOTION Response"	 top="8"	 vspacing="0" >
                <psdi:textinput  label="Acknowledged:"	        gridrow="1"	gridcol="2"	 mbosetid="rec"	 mboattribute="MOTION_ACK_TM"	displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="1st Arrived on Site:"	gridrow="2"	gridcol="2"	 mbosetid="rec"	 mboattribute="MOTION_INPRG_TM" displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="2nd Arrived on Site:" gridrow="3" gridcol="2" mbosetid="rec" mboattribute="MOTION_INPRGSCD_TM" displaytype="DATETIME"	 readonly="true"/>

		<psdi:textinput 	 label="1st Job Completed:"	gridrow="2"	gridcol="4"	 mbosetid="rec"	 mboattribute="MOTION_JOBDONE_TM" displaytype="DATETIME"	 readonly="true"/>
		<psdi:textinput 	 label="2nd Job Completed:"	gridrow="3"	gridcol="4"	 mbosetid="rec"	mboattribute="MOTION_JBDONSCD_TM" displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
          </psdi:grid>
          
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,501"	 form="mainForm"	 height="87"	 vspacing="10" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="228,139,262,351"	 form="mainForm"	 height="87"	 left="0" title="Rectified Fault Verification"	 top="0"	 vspacing="0" >
			<psdi:textinput 	 label="Date/Time:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="VER_DT"	 displaytype="DATETIME"	lookup="datelookup"/>
             <psdi:textinput 	 label="Name:"	    gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="MT_VERIFY_NAME"	displaytype="DEFAULT" /> 
            </psdi:grid>
          </psdi:grid>
         
             
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"
         	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="20" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Actual Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Reported Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Actual Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rept_cmp_type"	 description="Specific Component Type"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,157,81,338,24,33,100,110"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,212,166,106,251"	 form="mainForm1"	 gridpadding="10"	 height="163"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="REPT_CMP_POLENO" readonly="true"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 applink="failure"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="MT Remarks:"	 mboattribute="rmk_mt"	 mbosetid="WOTask"	 numcols="100"	 numrows="5" readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,204,174,106,251"	 form="mainForm1"	 gridpadding="10"	 title="Actual Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Rectified"	 mboattribute="rectify_status"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"		 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"		 readonly="true"	 size="40"/>
                  <psdi:checkbox 	 gridcol="5"	 gridrow="3"	 label="Equipment Fault"	 mboattribute="wo_cause.eqpt_fault"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Remedy Description:"	 mboattribute="RMK_REMEDY"	 mbosetid="WOTask"	 numcols="100"	 numrows="2" readonly="true"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Chargeable"	 mboattribute="is_chargeable"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="7"	 label="Payment Remarks:"	 mboattribute="rmk_chargeable"	 mbosetid="rec"	 numcols="100"	 numrows="2" readonly="true"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="9"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_pole_no" readonly="true"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="9"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_type"	 readonly="true"/>
                  <psdi:textinput 	 label="Model:"	 gridrow="11"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_model" readonly="true"/>
                  <psdi:textinput 	 label="Quantity Replaced:"	 gridrow="11"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_qty_repl" readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
<% } else {%>
 
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"
         	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="20" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Actual Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Reported Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Actual Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rept_cmp_type"	 description="Specific Component Type"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,157,81,338,24,33,100,110"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,212,166,106,251"	 form="mainForm1"	 gridpadding="10"	 height="163"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="40"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="REPT_CMP_POLENO"/>
                  <psdi:textinput 	 label="Ped No:"	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="eqnum"   lookup="equipment"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 applink="failure"	 lookup="component_type_wo"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="MT Remarks:"	 mboattribute="rmk_mt"	 mbosetid="WOTask"	 numcols="100"	 numrows="5"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,204,174,106,251"	 form="mainForm1"	 gridpadding="10"	 title="Actual Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Rectified"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:checkbox 	 gridcol="5"	 gridrow="3"	 label="Equipment Fault"	 mboattribute="wo_cause.eqpt_fault"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Remedy Description:"	 mboattribute="RMK_REMEDY"	 mbosetid="WOTask"	 numcols="100"	 numrows="2"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Chargeable"	 mboattribute="is_chargeable"	 mbosetid="WOTask"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="7"	 label="Payment Remarks:"	 mboattribute="rmk_chargeable"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="9"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_pole_no"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="9"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_type"	 lookup="component_type_wo"/>
                  <psdi:textinput 	 label="Model:"	 gridrow="11"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_model"/>
                  <psdi:textinput 	 label="Quantity Replaced:"	 gridrow="11"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_qty_repl"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
          
               
<%} %>

         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="106,126,206,543"	 form="mainForm"	 height="130"	 title="Request for Extension"	 vspacing="30" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Actual Completion Date"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_ACT_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EOT_PROP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="3"/>
         </psdi:grid>

         <!--                                                                                                                                                                                               trying to be misunderstood but it doesn't do me any good !                                                                                               -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                               end jsp\app\wotrack\feedback.jsp.                                                                                                                -->
