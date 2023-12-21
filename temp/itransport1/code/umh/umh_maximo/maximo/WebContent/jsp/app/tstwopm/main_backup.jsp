
<!--                                                                                               begin jsp\app\wotrack\main.jsp.                                                  -->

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

<%--                                                                                                Result set, Workorder, query, bookmark, userprefs beans                                                --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                              Bean for children table on Plans and Actuals tab                                                -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="437"	 left="17"	 vspacing="-10" >

            <!--                                                                                              Modified Section                                               -->

            <!--                                                                                              Follow-up Work Section                                               -->

            <!--                                                                                              Responsibility Section                                               -->

            <!--                                                                                              Scheduling Information Section                                               -->

            <!--                                                                                              Main Work Order Section                                               -->

            <!--                                                                                              Problem Section                                               -->

            <!--                                                                                              job Details Section                                               -->
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="135,108,119,138"	 form="mainForm"	 height="175"	 left="0"	 title="Location Details"	 top="0" >
               <psdi:textinput 	 label="Traffic Signal ID (4 digits):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textarea 	 gridcol="3"	 gridrow="1"	 mboattribute="location.description"	 mbosetid="rec"	 numcols="45"	 numrows="2"	 readonly="true"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 lookup="intersec_num_wo"	 menutype="NORMAL"/>
               <psdi:textinput 	 label="Latest Recabling Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="location.RECABLING_DT"	 displaytype="DATETIME"	 title="Target Start:"/>
               <psdi:textinput 	 label="Junction Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.junc_typ"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:textinput 	 label="Region:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.parent"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Is VIP Junction?"	 mboattribute="location.is_vip"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="6"	 label="Is Priority Junction?"	 mboattribute="location.is_priority"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="136,123,89,133"	 form="mainForm"	 height="88"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
               <psdi:textinput 	 label="Created On:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 applink="labor"	 menutype="normal"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Alarm Closed On:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="alarm_close_time"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="136,141,71,133"	 form="mainForm"	 left="499"	 title="Contract Details"	 top="87" >
               <psdi:textinput 	 label="Contract #:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 lookup="servicecontracts_wo"	 menutype="NORMAL"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,128,99,165"	 form="mainForm"	 height="190"	 left="0"	 title="Work Order Details"	 top="174" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 title="Description"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="workorderistask"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Is Task?"	 mboattribute="istask"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 lookup="worktype"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow?"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Change Status on Child Work Orders?"	 mboattribute="changechildstatus"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="113,133,102,133"	 form="mainForm"	 height="209"	 left="499"	 title="Feedback Details"	 top="218" >
               <psdi:textinput 	 label="Reporting Party:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_type"	 lookup="reportingparty_wo"/>
               <psdi:textinput 	 label="CSO Name:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cso_name"/>
               <psdi:textinput 	 label="IFMS"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ifms"/>
               <psdi:textinput 	 label="Caller Name:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_nam"/>
               <psdi:textinput 	 label="Received On:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rept_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_cntct_num"	 displaytype="PHONE"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="5"	 text="Remarks:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="5"	 mboattribute="rept_rmk"	 mbosetid="rec"	 numcols="50"	 numrows="4"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="118,132,163,87"	 form="mainForm"	 height="64"	 left="0"	 title="Follow-up Work"	 top="363" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="followupfromwonum"	 lookup="workorder"	 menutype="hier"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="cmp_type"	 description="Component Type"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="cmp_pole_no"	 description="Pole No."	 width="120"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="245,194,78,383,20,20,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm1"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Component Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 lookup="component_type_wo"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_poleno"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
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

<!--                                                                                              end jsp\app\wotrack\main.jsp                                                 -->
