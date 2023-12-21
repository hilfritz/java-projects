
<!--                 begin jsp\app\wotrack\main.jsp.           -->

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

<%--                  Result set, Workorder, query, bookmark, userprefs beans         --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                Bean for children table on Plans and Actuals tab         -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="500"	 left="15"	 vspacing="-10" >

            <!--                Follow-up Work Section        -->

            <!--                Problem Section        -->

            <!--                Scheduling Information Section        -->

            <!--                Modified Section        -->

            <!--                Responsibility Section        -->

            <!--                job Details Section        -->

            <!--                Main Work Order Section        -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,122,104,166"	 form="mainForm"	 height="170"	 left="0"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="40"	 title="Description"/>
               <psdi:textinput 	 label="Detected Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 lookup="worktype"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="In Workflow?"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="workorderistask"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="Is Task?"	 mboattribute="istask"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Change Status on Child Work Orders?"	 mboattribute="changechildstatus"	 mbosetid="rec"/>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="139,134,71,137"	 form="mainForm"	 height="121"	 left="499"	 title="Contractor Information"	 top="0" >
               <psdi:textinput 	 label="Route to Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Notify Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Target End Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="139,109,96,137"	 form="mainForm"	 height="90"	 left="499"	 title="Reported Problem Details"	 top="120" >
               <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURE.FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"/>
               <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="problemcode"	 lookup="problemcode"/>
               <psdi:textinput 	 label="Created Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="108,122,104,166"	 form="mainForm"	 height="110"	 left="0"	 title="Location/Equipment Details"	 top="169" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="Equipment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 applink="equipmnt"	 lookup="equipment"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Equipment Description"/>
               <psdi:textinput 	 label="L/E Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqlocpriority"	 displaytype="PRIORITYOP"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="3"	 label="Equipment Up?"	 mboattribute="equipment.isrunning"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="139,109,155,78"	 form="mainForm"	 height="70"	 left="499"	 title="Follow-up Work"	 top="209" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="followupfromwonum"	 lookup="workorder"	 menutype="hier"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="93,887"	 form="mainForm"	 height="90"	 left="0"	 top="278" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Additional Comments:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="description_longdescription"	 mbosetid="rec"	 numcols="170"	 numrows="4"/>
            </psdi:grid>
            <psdi:grid 	 id="grid15"	 border="true"	 colwidths="93,99,307,139,342"	 form="mainForm"	 height="42"	 left="0"	 top="367" >
               <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Modified"/>
               <psdi:textinput 	 label="By:"	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="changeby"	 size="20"/>
               <psdi:textinput 	 label="Date:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="changedate"	 lookup="datelookup"	 size="20"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                end jsp\app\wotrack\main.jsp          -->
