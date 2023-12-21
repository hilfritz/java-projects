
<!--                                                                                                                                               begin jsp\app\wotrack\main.jsp.                                                                          -->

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

<%--                                                                                                                                                Result set, Workorder, query, bookmark, userprefs beans                                                                        --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                                              Bean for children table on Plans and Actuals tab                                                                        -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="392"	 left="17"	 vspacing="-10" >
            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="166,115,120,116,80,80"	 form="mainForm"	 height="175"	 left="0"	 top="0"	 vspacing="10" >
               <psdi:textinput 	 label="Traffic Signal ID (4 digits):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Location:"	 mboattribute="location.description"	 mbosetid="rec"	 numcols="75"	 numrows="2"	 readonly="true"/>
               <psdi:textinput 	 label="Junction Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.junc_typ"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="intersec_num"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"/>
               <psdi:checkbox 	 gridcol="6"	 gridrow="4"	 label="Priority"	 mboattribute="location.is_priority"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Region:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Division:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="loc_division"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"/>
               <psdi:checkbox 	 gridcol="6"	 gridrow="5"	 label="VIP"	 mboattribute="location.is_vip"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Last Recabling Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.RECABLING_DT"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="171,133"	 form="mainForm"	 left="676"	 title="Reported Details"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 readonly="true"/>
               <psdi:textinput 	 label="Created Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="166,115,112,140,78,66"	 form="mainForm"	 left="0"	 title="Work Order Details"	 top="153" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 readonly="true"	 size="80"/>
               <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 readonly="true"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Highest Priority:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="171,133"	 form="mainForm"	 left="676"	 title="Follow-up Work"	 top="219" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Originating WO:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 readonly="true"	 size="15"/>
            </psdi:grid>
            <psdi:grid 	 id="grid19"	 border="true"	 colwidths="188,62,163,264"	 form="mainForm"	 height="76"	 left="0"	 top="306" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 label="Remarks from Interface(i-tpt):"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="75"	 numrows="3"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="cmp_type"	 description="Specific Component Type"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="cmp_pole_no"	 description="Pole No."	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="118,124,126,251,178,143,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="50"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="118,125,242,166,91,238"	 form="mainForm1"	 gridpadding="10"	 height="161"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="MT Remarks:"	 mboattribute="rmk_mt"	 mbosetid="WOTask"	 numcols="65"	 numrows="5"	 readonly="true"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 readonly="true"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_poleno"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="2"	 form="mainForm1"	 top="193" >
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                              end jsp\app\wotrack\main.jsp                                                                         -->
