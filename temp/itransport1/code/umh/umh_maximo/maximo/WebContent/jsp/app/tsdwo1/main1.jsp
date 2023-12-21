
<!--                                 begin jsp\app\wotrack\main.jsp.                   -->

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

<%--                                  Result set, Workorder, query, bookmark, userprefs beans                 --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                Bean for children table on Plans and Actuals tab                 -->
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

            <!--                                Modified Section                -->

            <!--                                Follow-up Work Section                -->

            <!--                                Responsibility Section                -->

            <!--                                Scheduling Information Section                -->

            <!--                                Main Work Order Section                -->

            <!--                                Problem Section                -->

            <!--                                job Details Section                -->
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,128,101,163"	 form="mainForm"	 height="170"	 left="0"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="40"	 title="Description"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"/>
               <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="40"	 title="Description"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="workorderistask"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Is Task?"	 mboattribute="istask"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 lookup="worktype"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow?"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Change Status on Child Work Orders?"	 mboattribute="changechildstatus"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="160,119,69,133"	 form="mainForm"	 height="95"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Route to Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Notify Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"/>
               <psdi:textinput 	 label="Target End Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="160,119,56,146"	 form="mainForm"	 height="152"	 left="499"	 title="Problem Details"	 top="94" >
               <psdi:textinput 	 label="Reported Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURE.FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
               <psdi:textinput 	 label="Reported Problem Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="problemcode"	 lookup="problemcode"/>
               <psdi:textinput 	 label="Occurance Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               <psdi:textinput 	 label="Recorded By:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Recorded Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="108,128,101,163"	 form="mainForm"	 height="173"	 left="0"	 title="Location/Equipment Details"	 top="169" >
               <psdi:textinput 	 label="Intersection No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_typ"	 lookup="location_type"/>
               <psdi:textinput 	 label="Traffic Signal:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="DL #:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="equipment.label"	 applink="location"	 lookup="equipment"	 menutype="eqloc"/>
               <psdi:textinput 	 label="DL System Id:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eqnum"	 applink="location"	 lookup="equipment"	 menutype="eqloc"/>
               <psdi:textinput 	 label="Mon. Level:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="crewid"	 lookup="valuelist"/>
               <psdi:textinput 	 gridrow="4"	 gridcol="3"	 mbosetid="rec"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Equipment Description"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Priority Junc?"	 mboattribute="equipment.isrunning"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Loc/Eq Priority:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eqlocpriority"	 displaytype="PRIORITYOP"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Equipment Up?"	 mboattribute="equipment.isrunning"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="176,301"	 form="mainForm"	 height="120"	 left="499"	 style="display:none"	 title="Responsibility"	 top="630" >
               <psdi:textinput 	 label="Supervisor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="supervisor"	 applink="labor"	 lookup="labor"	 menutype="normal"	 size="20"/>
               <psdi:textinput 	 label="Labor Group:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="woassignmntqueueid"	 applink="assignqu"	 lookup="laborgroup"	 menutype="normal"	 size="20"/>
               <psdi:textinput 	 label="Lead Craft/Person:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 applinkkey="laborcode"	 mboattribute="leadcraft"	 applink="labor"	 lookup="labor"	 menutype="normal"	 size="20"/>
            </psdi:grid>
            <psdi:grid 	 id="grid10"	 border="true"	 colwidths="504"	 height="219"	 style="display:none"	 title="Scheduling Information"	 top="695" >
               <psdi:grid 	 id="grid11"	 colwidths="220,200"	 left="2"	 top="35" >
                  <psdi:label 	 adjleft="-15"	 gridcol="1"	 gridid="grid11"	 gridrow="1"	 style="bold"	 text="Start"/>
                  <psdi:label 	 adjleft="-35"	 gridcol="2"	 gridid="grid11"	 gridrow="1"	 style="bold"	 text="Finish"/>
               </psdi:grid>
               <psdi:grid 	 id="grid12"	 colwidths="130,110,85,154"	 form="mainForm"	 left="2"	 top="60" >
                  <psdi:textinput 	 label="Target:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 adjleft="-20"	 lookup="datelookup"	 title="Target Finish:"/>
                  <psdi:textinput 	 label="Scheduled:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="schedstart"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Scheduled Start:"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="schedfinish"	 displaytype="DATETIME"	 adjleft="-20"	 form="mainForm"	 lookup="datelookup"	 title="Scheduled Finish:"/>
                  <psdi:textinput 	 label="Actual:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="actstart"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Actual Start:"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="actfinish"	 displaytype="DATETIME"	 adjleft="-20"	 lookup="datelookup"	 title="Actual Finish:"/>
                  <psdi:textinput 	 label="Estimated Duration:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="estdur"/>
                  <psdi:textinput 	 label="Crew:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="crewid"	 lookup="valuelist"/>
                  <psdi:textinput 	 label="Remaining Duration:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remdur"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="6"	 label="Interruptible?"	 mboattribute="interruptable"	 mbosetid="rec"/>
               </psdi:grid>
            </psdi:grid>
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="102,102,122,104"	 form="mainForm"	 height="100"	 style="display:none"	 title="Job Details"	 top="888" >
               <psdi:textinput 	 label="Job Plan:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="jpnum"	 applink="jobplan"	 lookup="jobplan"	 menutype="normal"/>
               <psdi:textinput 	 label="PM:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pmnum"	 applink="pm"	 lookup="pm"	 menutype="normal"/>
               <psdi:textinput 	 label="Safety Plan:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="safetyplanid"	 applink="safeplan"	 lookup="actions=selectsp"	 menutype="normal"/>
               <psdi:textinput 	 label="Service Contract:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="contract"	 applink="serv"	 lookup="servicecontract"	 menutype="normal"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="160,321"	 form="mainForm"	 height="97"	 left="499"	 title="Follow-up Work"	 top="245" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="followupfromwonum"	 lookup="workorder"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Has Follow-up Work?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 border="true"	 height="153"	 left="0"	 style="display:none"	 top="1000" >
               <psdi:grid 	 id="grid3"	 colwidths="100,110,330,130,70,110,118"	 form="mainForm" >
                  <psdi:textinput 	 label="GL Account:"	 gridrow="2"	 gridcol="7"	 mbosetid="rec"	 mboattribute="glaccount"	 displaytype="GLACCOUNT"	 lookup="glnavigator"/>
                  <psdi:textinput 	 label="Warranty:"	 gridrow="3"	 gridcol="7"	 mbosetid="rec"	 mboattribute="equipment.warrantyexpdate"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid4"	 colwidths="100,100,130,100,241,179,118"	 form="mainForm" >
                  <psdi:textinput 	 label="Work Phone:"	 gridrow="1"	 gridcol="7"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
                  <psdi:checkbox 	 gridcol="6"	 gridrow="2"	 label="Charge To Store?"	 mboattribute="chargestore"	 mbosetid="rec"/>
               </psdi:grid>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,872"	 form="mainForm"	 height="90"	 left="0"	 top="341" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Additional Comments:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="description_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="4"/>
            </psdi:grid>
            <psdi:grid 	 id="grid15"	 border="true"	 colwidths="108,84,307,139,342"	 form="mainForm"	 height="42"	 left="0"	 top="430" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Modified"/>
               <psdi:textinput 	 label="By:"	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="changeby"	 size="20"/>
               <psdi:textinput 	 label="Date:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="changedate"	 lookup="datelookup"	 size="20"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                end jsp\app\wotrack\main.jsp                  -->
