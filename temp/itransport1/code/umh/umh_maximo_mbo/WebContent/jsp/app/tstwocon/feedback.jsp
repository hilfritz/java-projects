
<!--                                                                                                                                                                                                                                       begin jsp\app\wotrack\feedback.jsp.                                                                                                                    -->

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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="228,139,288,325"	 form="mainForm"	 title="Work Order Details"	 vspacing="0" >

            <!--                                                                                                                                                                                                                                                 Row One                                                                                                                         -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="80"/>
            <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Target Response Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targ_resp_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Allowable Response Time (h:min):"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Allowable Down Time (h:min):"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="allow_down_tm"	 displaytype="DEFAULT"	 readonly="true"/>


			<psdi:grid 	 id="grid1"	 colwidths="80,56" form="mainForm"	 height="150"	 left="750"	 title="Weather Conditions:" top="1" 	vspacing="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Sunny"	 mboattribute="WEATHER_COND_SUNNY"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Drizzling"	 mboattribute="WEATHER_COND_DRIZZ"	 mbosetid="rec"/>
			   <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Raining"	 mboattribute="WEATHER_COND_RAIN"	 mbosetid="rec"/>
			   <psdi:checkbox 	 gridcol="2"	 gridrow="4"	 label="Heavy Rain"	 mboattribute="WEATHER_COND_HRAIN"	 mbosetid="rec"/>
			    <!--psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Lighting"	 mboattribute="WEATHER_COND_LIGHT"	 mbosetid="rec"/-->
				<psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Cloudy"	 mboattribute="WEATHER_COND_CLOUD"	 mbosetid="rec"/>
			    <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Thunder & Lighting"	 mboattribute="WEATHER_COND_THUND"	 mbosetid="rec"/>
            </psdi:grid>

         </psdi:grid>

         <!--                                                                                                                                                                                                                                                          -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="170"	 vspacing="10" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="120,120"	 form="mainForm"	 height="150"	 left="185"	 title="Engineer's Actions"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,135"	 form="mainForm" height="150"	 left="433"	 title="SMS Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="sms_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="110,180"	 form="mainForm" height="150"	 left="682"	 title="Manual Response"	 top="8"	 vspacing="0" >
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

         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="20" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="is_chargeable"	 description="Chargeable"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Reported Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Actual Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="cmp_type"	 description="Specific Component Type"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,115,146,315,24,33,100,109"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="50"/>
                  <psdi:checkbox 	 gridcol="8"	 gridrow="1"	 label="Rectified"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,97,252,163,94,236"	 form="mainForm1"	 gridpadding="10"	 height="154"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="MT Remarks:"	 mboattribute="rmk_mt"	 mbosetid="WOTask"	 numcols="60"	 numrows="5"	 readonly="true"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 readonly="true"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_poleno"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid32"	 border="true"	 colwidths="137,108,199,179,106,251"	 form="mainForm1"	 gridpadding="10"	 title="Actual Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:checkbox 	 gridcol="5"	 gridrow="2"	 label="Equipment Fault"	 mboattribute="wo_cause.eqpt_fault"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Remedy Description:"	 mboattribute="rmk_remedy"	 mbosetid="WOTask"	 numcols="150"	 numrows="4"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Chargeable"	 mboattribute="IS_CHARGEABLE"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="7"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_pole_no"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="7"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_type"	 lookup="component_type_wo"/>
                  <psdi:textinput 	 label="Model:"	 gridrow="8"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_model"/>
                  <psdi:textinput 	 label="Quantity Replaced:"	 gridrow="8"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_qty_repl"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="2"	 form="mainForm1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="106,126,206,543"	 form="mainForm"	 height="140"	 title="Request for Extension"	 vspacing="30" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Actual Completion Date"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_ACT_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EOT_PROP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="3"/>
         </psdi:grid>

         <!--                                                                                                                                                                                                       trying to be misunderstood but it doesn't do me any good !                                                                                                   -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                                       end jsp\app\wotrack\feedback.jsp.                                                                                                                    -->
