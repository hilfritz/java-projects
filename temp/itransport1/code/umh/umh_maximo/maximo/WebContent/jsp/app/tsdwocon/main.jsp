
<!--                                                                                                                         begin jsp\app\wotrack\main.jsp.                                                               -->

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

<%--                                                                                                                          Result set, Workorder, query, bookmark, userprefs beans                                                             --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                        Bean for children table on Plans and Actuals tab                                                             -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="443"	 left="17"	 vspacing="-10" >
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="117,162,120,101"	 form="mainForm"	 height="204"	 left="0"	 title="Location Details"	 top="0" >
               <psdi:textinput 	 label="Traffic Signal:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 readonly="true"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="intersec_num"	 readonly="true"/>
               <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.description"	 readonly="true"	 size="40"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="VIP"	 mboattribute="location.is_vip"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Region:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region"	 readonly="true"/>
               <psdi:textinput 	 label="Division"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="loc_division"	 readonly="true"/>
               <psdi:textinput 	 label="Monitoring Level:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.junc_mon_lvl"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Priority"	 mboattribute="location.is_priority"	 mbosetid="rec"	 readonly="true"/>
               <psdi:grid 	 id="grid13"	 colwidths="298"	 form="mainForm"	 left="119"	 top="121" >
                  <psdi:label 	 align="left"	 gridcol="1"	 gridrow="1"	 text="(N- Normal, 1-Whole Junction, 2-Specific Loops)"/>
               </psdi:grid>
            </psdi:grid>
            <psdi:grid 	 id="grid14"	 border="true"	 colwidths="127,130,93,131"	 form="mainForm"	 left="499"	 title="Reported Details"	 top="0" >
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true"/>
               <psdi:textinput 	 label="Created On:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid15"	 border="true"	 colwidths="152,129,81,119"	 form="mainForm"	 height="147"	 left="499"	 title="Contract Details"	 top="109" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="contract.vendor"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"/>
              
      <%if(rec.getString("origin_wo")==""){
      
      %>
                  <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
            
      <% } %>
            
            </psdi:grid>
            <psdi:grid 	 id="grid16"	 border="true"	 colwidths="117,113,107,163"	 form="mainForm"	 height="132"	 left="0"	 title="Work Order Details"	 top="151" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 readonly="true"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 readonly="true"/>
                   
      <%if(rec.getString("origin_wo")==""){
      
      %>
               <psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	 readonly="true"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 readonly="true"/>
        
      <% } else{%>
      		  <psdi:textinput 	 label="Parent WO:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 readonly="true"/>
        
      <% } %>
            
               <psdi:checkbox 	 gridcol="4"	 gridrow="3"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid17"	 border="true"	 colwidths="117,113,157,113"	 form="mainForm"	 height="66"	 left="0"	 title="Follow-up Work"	 top="277" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid18"	 border="true"	 colwidths="165,118,79,119"	 form="mainForm"	 left="499"	 title="Problem Details"	 top="255" >
               <psdi:textinput 	 label="Failure Class (LOOP):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURE.FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="rept_failurecode"	 readonly="true"	 required="true"/>
               <psdi:textinput 	 label="Problem Code (Faulty):"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_problemcode"	 readonly="true"	 required="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid19"	 border="true"	 colwidths="207,773"	 form="mainForm"	 height="90"	 left="0"	 top="342" >
               <psdi:textinput 	 label="Faulty Detector Loops Status:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 readonly="true"	 size="140"/>
               <psdi:label 	 gridcol="1"	 gridrow="2"	 text="(Appear in Inbox)"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editablenodelete"	 title="Faulty Detector Loops Details for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="loops_faulty"	 description="Is Loop Faulty"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loops No"	 width="110"/>
               <psdi:columndefinition 	 dataattribute="equipment.mon_lvl"	 description="Monitoring Level"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="equipment.func"	 description="Function"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="135,259,188,378,20"	 form="mainForm"	 gridpadding="10"	 title="Fault Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Is Loop Faulty"	 mboattribute="loops_faulty"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location.description"	 longdescreadonly="true"	 readonly="true"	 size="60"/>
                  <psdi:textinput 	 label="Loops No:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="eqnum"	 readonly="true"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="3"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 readonly="true"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                        end jsp\app\wotrack\main.jsp                                                              -->
