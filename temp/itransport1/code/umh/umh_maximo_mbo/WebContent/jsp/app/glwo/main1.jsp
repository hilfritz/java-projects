
<!--                                               begin jsp\app\wotrack\main.jsp.                          -->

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

<%--                                                Result set, Workorder, query, bookmark, userprefs beans                        --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.glide.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.glide.jsp.app.wotrack.STEActions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                              Bean for children table on Plans and Actuals tab                        -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-10" >

            <!--                                                                                        Modified Section                                            -->

            <!--                                                                                        Follow-up Work Section                                            -->

            <!--                                                                                        Responsibility Section                                            -->

            <!--                                                                                        Scheduling Information Section                                            -->

            <!--                                                                                        Main Work Order Section                                            -->

            <!--                                                                                        Problem Section                                            -->

            <!--                                                                                        job Details Section                                            -->
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,105,126,161"	 form="mainForm"	 height="170"	 left="0"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 title="Description"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	 lookup="work_priority"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="workorderistask"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Is Task?"	 mboattribute="istask"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 lookup="worktype"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow?"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Change Status on Child Work Orders?"	 mboattribute="changechildstatus"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="136,143,69,133"	 form="mainForm"	 left="499"	 title="Contract Details"	 top="0" >
               <psdi:textinput 	 label="Contract #:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 lookup="servicecontracts_wo"	 menutype="NORMAL"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.vendor"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="106,125,117,133"	 form="mainForm"	 height="194"	 left="499"	 title="Reported Problem Details"	 top="131" >
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Alarm Closed On:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="alarm_close_on"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Reporting Party:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_type"	 lookup="reportingparty_wo"/>
               <psdi:textinput 	 label="Caller Name:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_nam"/>
               <psdi:textinput 	 label="Received On:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rept_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_cntct_num"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="CSO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cso_name"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
               <psdi:textinput 	 label="Created On:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 applink="labor"	 menutype="normal"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,128,101,163"	 form="mainForm"	 left="0"	 title="Location/Equipment Details"	 top="169" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="Eq Type"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"/>
               <psdi:textinput 	 label="Equipment:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 applink="location"	 lookup="equipment"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="rec"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Equipment Description"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="125,125,155,95"	 form="mainForm"	 height="61"	 left="0"	 title="Follow-up Work"	 top="278" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="followupfromwonum"	 lookup="workorder"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,872"	 form="mainForm"	 height="90"	 left="0"	 top="338" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Additional Comments:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="description_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="4"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="149,163,305,25,24,104,108,102"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Reference WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
                  <psdi:checkbox 	 gridcol="8"	 gridrow="1"	 label="Rectify Status"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="245,245,245,245"	 form="mainForm"	 gridpadding="10"	 title="Problem Details" >
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"	 menutype="normal"/>
                  <psdi:textinput 	 label="Equipment:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 menutype="normal"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"	 menutype="normal"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="0" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                        end jsp\app\wotrack\main.jsp                                              -->
