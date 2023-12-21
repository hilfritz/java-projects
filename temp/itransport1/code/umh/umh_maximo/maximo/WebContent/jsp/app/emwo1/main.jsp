
<!--                                                                   begin jsp\app\wotrack\main.jsp.                                    -->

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

<%--                                                                    Result set, Workorder, query, bookmark, userprefs beans                                  --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.emas.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.emas.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                  Bean for children table on Plans and Actuals tab                                  -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="500"	 left="17"	 vspacing="-10" >

            <!--                                                                  Modified Section                                 -->

            <!--                                                                  Follow-up Work Section                                 -->

            <!--                                                                  Responsibility Section                                 -->

            <!--                                                                  Scheduling Information Section                                 -->

            <!--                                                                  Main Work Order Section                                 -->

            <!--                                                                  Problem Section                                 -->

            <!--                                                                  job Details Section                                 -->
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,107,122,163"	 form="mainForm"	 height="170"	 left="0"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 title="Description"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"	 size="15"/>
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
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="106,114,128,133"	 form="mainForm"	 height="194"	 left="499"	 title="Reported Problem Details"	 top="131" >
               <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURE.FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="faildate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_problemcode"	 lookup="problemcode"/>
               <psdi:textinput 	 label="Reported By:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_nam"/>
               <psdi:textinput 	 label="Reported On:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rept_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_cntct_num"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="CSO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cso_name"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
               <psdi:textinput 	 label="Created On:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 applink="labor"	 menutype="normal"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,128,101,163"	 form="mainForm"	 height="198"	 left="0"	 title="Location/Equipment Details"	 top="169" >
               <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_typ"	 lookup="location_type"/>
               <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="Agency:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="agency"	 lookup="agency_wo"/>
               <psdi:textinput 	 label="Eq Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"/>
               <psdi:textinput 	 label="Equipment:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 applink="location"	 lookup="equipment"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="5"	 gridcol="3"	 mbosetid="rec"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Equipment Description"/>
               <psdi:textinput 	 label="Lamp Post #:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="equipment.lamp_post_num"/>
               <psdi:textinput 	 label="KM Marking:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="equipment.km_marking"/>
               <psdi:textinput 	 label="Env Cond:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="env_cond"	 lookup="env_cond_wo"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="160,321"	 form="mainForm"	 height="80"	 left="499"	 title="Follow-up Work"	 top="324" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="followupfromwonum"	 lookup="workorder"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Has Follow-up Work?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,872"	 form="mainForm"	 height="90"	 left="0"	 top="403" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Additional Comments:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="description_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="4"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                  end jsp\app\wotrack\main.jsp                                   -->
