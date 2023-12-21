
<!--                                                                                                                                                         begin jsp\app\wotrack\main.jsp.                                                                               -->

<%--                                                                                                                                                        
*********************************************************************************************************
Name: main.jsp

Work Order Main Form.
This page is used to create a new work order, view an existing work order, and edit a work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
                                                                            --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                                                                                                                          Result set, Workorder, query, bookmark, userprefs beans                                                                             --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.emas.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.emas.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                                                        Bean for children table on Plans and Actuals tab                                                                             -->
<psdi:usembosetbean id="children" parentmbo="rec" relationship="SHOWCHILDREN" />
<psdi:actionpopupslist actionslist="STATUS,CHILDSTATUS,TASKSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Work Order Tracking - Work Order</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="470"	 left="17"	 vspacing="-10" >

            <!--                                                                                                                                                        Problem Section                                                                            -->

            <!--                                                                                                                                                        Main Work Order Section                                                                            -->
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="153,102,122,97"	 form="mainForm"	 height="195"	 left="0"	 title="Work Order Details"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 />
               <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	 lookup="work_priority"/>
               <psdi:textinput 	 label="Status Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Is Task"	 mboattribute="istask"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Total Down Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="total_down_tm"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Total Completion Time:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="total_comp_tm"/>
            </psdi:grid>
            
		  	<psdi:grid 	 id="grid14"	 border="true"	 colwidths="158,123,108,118"	 form="mainForm"	 left="473"	 title="Contract Details"	 top="0" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 lookup="servicecontracts_wo"	 />
               <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor's Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"  readonly="true"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="TARGCOMPDATE"	 displaytype="DATETIME"	  readonly="true"	 />
            </psdi:grid>
            <psdi:grid 	 id="grid15"	 border="true"	 colwidths="143,117,112,135"	 form="mainForm"	 left="473"	 title="Reported Problem Details"	 top="153" >
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               <psdi:textinput 	 label="Alarm Closed On:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="alarm_close_time"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               <psdi:textinput 	 label="Reporting Party:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_type"	 lookup="reportingparty_wo"/>
               <psdi:textinput 	 label="Environmental Condition:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="env_cond"	 lookup="env_cond_wo"/>
               <psdi:textinput 	 label="Received On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               <psdi:textinput 	 label="CSO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cso_name"/>
               <psdi:textinput 	 label="Caller Name:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_nam"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rept_cntct_num"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true"/>
               <psdi:textinput 	 label="Created On:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	  readonly="true"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="8"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid16"	 border="true"	 colwidths="130,120,152,72"	 form="mainForm"	 left="0"	 title="Follow-up Work"	 top="194" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid17"	 border="true"	 colwidths="130,344"	 form="mainForm"	 height="90"	 left="0"	 top="259" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 label="Remarks from Interface(i-tpt):"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="50"	 numrows="4"  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid18"	 border="true"	 colwidths="130,850"	 form="mainForm"	 height="90"	 left="0"	 top="368" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 label="MT Additional Remarks:"	 mboattribute="description_longdescription"	 mbosetid="rec"	 numcols="145"	 numrows="4"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid19"	 border="true"	 colwidths="116,145,161,158,100,144,136,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 />
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="7"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid20"	 border="true"	 colwidths="116,107,267,105,110,275"	 form="mainForm"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="loc_typ"	 lookup="location_type"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="location"	 	 lookup="locations"	 />
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"	/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Lamp Post No:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="equipment.lamp_post_num"	 readonly="true"/>
                  <psdi:textinput 	 label="KM Marking:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="equipment.km_marking"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid21"	 border="true"	 colwidths="116,107,267,105,110,275"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 	 lookup="failureclass"	 	 required="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 />
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 size="100"	 />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                        end jsp\app\wotrack\main.jsp                                                                              -->
