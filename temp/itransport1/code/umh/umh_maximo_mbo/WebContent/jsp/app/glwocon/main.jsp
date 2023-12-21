
<!--                                                                                                           begin jsp\app\wotrack\main.jsp.                                                        -->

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

<%--                                                                                                            Result set, Workorder, query, bookmark, userprefs beans                                                      --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.glide.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.glide.jsp.app.wotrack.STEActions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                          Bean for children table on Plans and Actuals tab                                                      -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="400"	 left="17"	 vspacing="-10" >
          <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,105,118,138"	 form="mainForm"	 height="170"	 left="0"	 title="Work Order Details"	 top="0"	 vspacing="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	  readonly="true"/>
               <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"  readonly="true"/>
               <psdi:textinput 	 label="Status Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	  readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Is Task"	 mboattribute="istask"	 mbosetid="rec"  readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	  readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"  readonly="true"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	  readonly="true"/>
            </psdi:grid>
            
             <psdi:grid 	 id="grid13"	 border="true"	 colwidths="150,142,99,121"	 form="mainForm"	 left="468"	 title="Contract Details"	 top="0" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"  readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="PHONE"	 	 readonly="true"	  readonly="true"	 />
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	  readonly="true"	 />
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"  readonly="true"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	  readonly="true"	 />
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="143,117,132,120"	 form="mainForm"	 left="468"	 title="Reported Problem Details"	 top="153" >
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	  readonly="true"	 />
               <psdi:textinput 	 label="Alarm Closed On:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="alarm_close_time"	 displaytype="DATETIME"	  readonly="true"	 />
               <psdi:textinput 	 label="Reporting Party:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_type"	  readonly="true"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 	  readonly="true"/>
               <psdi:textinput 	 label="Created Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="125,125,155,64"	 form="mainForm"	 height="65"	 left="0"	 title="Follow-up Work"	 top="169" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	  readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,361"	 form="mainForm"	 height="66"	 left="0"	 top="233" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 label="Remarks from Interface:"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="50"	 numrows="3"  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,872"	 form="mainForm"	 height="90"	 left="0"	 top="298" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Additional Comments:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="description_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="4"  readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="116,126,146,244,20,129,133,66"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	readonly="true"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="7"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="116,107,267,105,110,275"	 form="mainForm"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 readonly="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location"	 applink="location"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_reptfailure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_reptproblem.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 size="50"	readonly="true" />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm"	 top="1" >
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                    end jsp\app\wotrack\main.jsp                                                                            -->
