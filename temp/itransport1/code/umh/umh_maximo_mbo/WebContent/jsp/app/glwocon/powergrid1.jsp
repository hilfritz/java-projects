
<!--             begin jsp\app\wotrack\main.jsp.         -->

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

<%--              Result set, Workorder, query, bookmark, userprefs beans       --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--            Bean for children table on Plans and Actuals tab       -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="300"	 left="15"	 vspacing="-10" >

            <!--            Follow-up Work Section      -->

            <!--            Problem Section      -->

            <!--            Scheduling Information Section      -->

            <!--            Modified Section      -->

            <!--            Main Work Order Section      -->

            <!--            Responsibility Section      -->

            <!--            job Details Section      -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="125,125,125,125,113,119,122,126"	 form="mainForm"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Description"/>
               <psdi:textinput 	 label="PG Fault Report #:"	 gridrow="1"	 gridcol="8"	 mbosetid="rec"	 mboattribute="wonum"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="ITSC Staff:"	 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Clearance Date:"	 gridrow="2"	 gridcol="8"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Detected Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Start Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Officer:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="125,126,33,216"	 form="mainForm"	 height="90"	 left="0"	 title="Action"	 top="88" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Action Taken:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="110,100,57,214"	 form="mainForm"	 height="90"	 left="499"	 title="Location"	 top="88" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="Equipment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 size="40"	 title="Location Description"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="125,124,57,194"	 form="mainForm"	 height="90"	 left="0"	 title="Extension"	 top="177" >
               <psdi:textinput 	 label="Extension Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Remarks"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--            end jsp\app\wotrack\main.jsp        -->
