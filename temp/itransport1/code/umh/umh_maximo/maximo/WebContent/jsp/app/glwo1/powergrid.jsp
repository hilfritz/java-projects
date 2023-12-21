
<!--                   begin jsp\app\wotrack\main.jsp.            -->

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

<%--                    Result set, Workorder, query, bookmark, userprefs beans          --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                  Bean for children table on Plans and Actuals tab          -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="381"	 left="15"	 vspacing="-10" >

            <!--                  Responsibility Section         -->

            <!--                  Main Work Order Section         -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="125,125,125,125,125,124,93,138"	 form="mainForm"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Description"/>
               <psdi:textinput 	 label="Power Grid Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_status"/>
               <psdi:textinput 	 label="Detected Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="faildate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Refer Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PWGRD_REFER_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Exp. Comp. Date/Time:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="PWGRD_EXP_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Clearance Date/Time:"	 gridrow="3"	 gridcol="8"	 mbosetid="rec"	 mboattribute="PWGRD_CLEAR_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Location:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="5"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="ITSC Officer:"	 gridrow="5"	 gridcol="6"	 mbosetid="rec"	 mboattribute="PWGRD_LTA_OFFICER"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Equipment:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 applink="location"	 lookup="equipment"	 menutype="eqloc"/>
               <psdi:textinput 	 label="Power Grid Officer:"	 gridrow="6"	 gridcol="6"	 mbosetid="rec"	 mboattribute="PWGRD_OFFICER"	 displaytype="PHONE"/>
               <psdi:textinput 	 gridrow="6"	 gridcol="3"	 mbosetid="rec"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
            </psdi:grid>

            <!--                  job Details Section         -->

            <!--                  Problem Section         -->

            <!--                  Follow-up Work Section         -->

            <!--                  Modified Section         -->

            <!--                  Scheduling Information Section         -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="125,126,33,216"	 form="mainForm"	 height="128"	 left="0"	 title="Action"	 top="154" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PWGRD_ACTION_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="2"	 text="Action Taken:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 mboattribute="pwgrd_officer_longdescription"	 mbosetid="rec"	 numcols="55"	 numrows="4"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="125,128,53,194"	 form="mainForm"	 height="90"	 left="0"	 title="Extension"	 top="281" >
               <psdi:textinput 	 label="Extension Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Remarks"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                  end jsp\app\wotrack\main.jsp           -->
