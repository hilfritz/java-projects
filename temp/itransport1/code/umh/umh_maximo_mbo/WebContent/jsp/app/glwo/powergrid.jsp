
<!--                             begin jsp\app\wotrack\powergrid.jsp.                 -->

<%--                            
*********************************************************************************************************
Name: powergrid.jsp

Work Order Main Form.
This page is used to create a new work order, view an existing work order, and edit a work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
              --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>

<%--                              Result set, Workorder, query, bookmark, userprefs beans               --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                            Bean for children table on Plans and Actuals tab               -->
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
            
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

      <form	 action="powergrid.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="370"	 left="15"	 vspacing="-10" >

            <psdi:grid 	 id="grid"	 border="true"	 colwidths="224,137,148,198,136,137"	 form="mainForm"	 height="230"	 title="Information"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="12"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION" readonly="true"/>
               <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location" readonly="true"/>
               <psdi:textinput 	 label="Power Grid No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pwgrd_fault_num" readonly="true"/>
               <psdi:textinput 	 label="Power Grid Status:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pwgrd_status"	 readonly="true"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="ITSC Officer:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PWGRD_LTA_OFFICER"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Refer Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_REFER_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Power Grid Officer:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PWGRD_OFFICER"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Expected Completion Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_EXP_COMP_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Clearance Date/Time:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_CLEAR_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Location Description:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Remarks on Power Grid Fault:"	 mboattribute="RMK_FAULT_PWGRD"	 mbosetid="rec"	 numcols="100"	 numrows="2" readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="224,716,20,20"	 form="mainForm"	 height="128"	 left="0"	 title="Action"	 top="229" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_ACTION_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Action Taken by Power Grid:"	 mboattribute="rmk_act_pwgrd"	 mbosetid="rec"	 numcols="100"	 numrows="2" readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
      
      
<% } else {%>
 
      <form	 action="powergrid.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="370"	 left="15"	 vspacing="-10" >

            <!--                            Responsibility Section              -->

            <!--                            Main Work Order Section              -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="224,137,148,198,136,137"	 form="mainForm"	 height="230"	 title="Information"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="12"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"/>
               <psdi:textinput 	 label="Power Grid No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pwgrd_fault_num"/>
               <psdi:textinput 	 label="Power Grid Status:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pwgrd_status"	 lookup="powergrid_status_wo"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="ITSC Officer:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PWGRD_LTA_OFFICER"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Refer Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_REFER_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Power Grid Officer:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PWGRD_OFFICER"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Expected Completion Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_EXP_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Clearance Date/Time:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_CLEAR_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Location Description:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Remarks on Power Grid Fault:"	 mboattribute="RMK_FAULT_PWGRD"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
            </psdi:grid>

            <!--                            job Details Section              -->

            <!--                            Problem Section              -->

            <!--                            Follow-up Work Section              -->

            <!--                            Modified Section              -->

            <!--                            Scheduling Information Section              -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="224,716,20,20"	 form="mainForm"	 height="128"	 left="0"	 title="Action"	 top="229" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_ACTION_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Action Taken by Power Grid:"	 mboattribute="rmk_act_pwgrd"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
            </psdi:grid>
         </psdi:grid>
      </form>
      
      
             
<%} %>

   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                            end jsp\app\wotrack\powergrid.jsp                -->
