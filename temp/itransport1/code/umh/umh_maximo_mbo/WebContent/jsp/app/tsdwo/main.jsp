
<!--                                                                                                                                                                       begin jsp\app\wotrack\main.jsp.                                                                                      -->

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

<%--                                                                                                                                                                        Result set, Workorder, query, bookmark, userprefs beans                                                                                    --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">

<psdi:appdefault mboattribute="wo9" defaultvalue="TSDWO"/>

</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                                                                      Bean for children table on Plans and Actuals tab                                                                                    -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="620"	 left="17"	 vspacing="-10" >
            <psdi:grid 	 id="grid10"	 border="true"	 colwidths="117,285,67,31"	 form="mainForm"	 height="234"	 left="0"	 title="Location Details"	 top="0" >
               <psdi:textinput 	 label="Region:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region"	 readonly="true"/>
               <psdi:textinput 	 label="Division"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_division"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="VIP"	 mboattribute="location.is_vip"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="intersec_num"	 readonly="true"/>
               <psdi:textinput 	 label="Traffic Signal:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 lookup="intersec_num_wo"	 required="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Priority"	 mboattribute="location.is_priority"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="5"	 label="Location:"	 mboattribute="location.description"	 mbosetid="rec"	 numcols="35"	 numrows="4"	 readonly="true"/>
               <psdi:textinput 	 label="Monitoring Level:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.junc_mon_lvl"	 readonly="true"/>
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="9"	 text="(N- Normal, 1-Whole Junction, 2-Specific Loops)"/>
            </psdi:grid>

            <!--                                                                                                                                                                      Scheduling Information Section                                                                                   -->
            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="141,119,86,135"	 form="mainForm"	 height="142"	 left="499"	 title="Reported Details"	 top="0" >
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Created By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true"/>
               <psdi:textinput 	 label="Created On:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 readonly="true"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="ITSC Officer who Call Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CTRT_LTA_OFFICER"/>
            </psdi:grid>
            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="144,131,87,119"	 form="mainForm"	 left="499"	 title="Contract Details"	 top="141" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 lookup="servicecontracts_wo"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.vendor"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                
<%if(rec.getString("origin_wo")==""){

%>
             <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
             <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"	 readonly="true"/>
              <psdi:textinput 	 label="Person:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ASS_CTRT_NAM"	 displaytype="PHONE"/>
               
      
<% } else {%>
            
            <psdi:textinput 	 label="Person:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASS_CTRT_NAM"	 displaytype="PHONE"/>
               
               
<%} %>

            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="117,113,107,163"	 form="mainForm"	 height="132"	 left="0"	 title="Work Order Details"	 top="233" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  
<%if(rec.getString("origin_wo")==""){

%>
      			<psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	 lookup="work_priority_tls"/>
          		<psdi:textinput 	 label="Parent WO:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 menutype="HIER"	 readonly="true"/>
         
       
<% } else {%>
            
            	<psdi:textinput 	 label="Parent WO:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 menutype="HIER"	 readonly="true"/>
         
               
<%} %>
            
            
              
      
               <psdi:checkbox 	 gridcol="4"	 gridrow="3"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid14"	 border="true"	 colwidths="22,198,128,133"	 form="mainForm"	 left="499"	 title="DLP Status"	 top="294" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 mboattribute="dlp_info"	 mbosetid="rec"	 numcols="75"	 numrows="1"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid15"	 border="true"	 colwidths="106,114,128,133"	 form="mainForm"	 height="75"	 left="499"	 title="Problem Details"	 top="355" >
               <psdi:textinput 	 label="Failure Class (LOOP):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_failurecode"	 readonly="true"/>
               <psdi:textinput 	 label="Problem Code (Faulty):"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rept_problemcode"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid16"	 border="true"	 colwidths="117,113,157,113"	 form="mainForm"	 height="66"	 left="0"	 title="Follow-up Work"	 top="364" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid17"	 border="true"	 colwidths="207,773"	 form="mainForm"	 height="90"	 left="0"	 top="429" >
               <psdi:textinput 	 label="Faulty Detector Loops Status:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 size="135"/>
               <psdi:label 	 gridcol="1"	 gridrow="2"	 text="(Appear in Inbox)"/>
            </psdi:grid>
            <psdi:grid 	 id="grid18"	 border="true"	 colwidths="207,773"	 form="mainForm"	 height="90"	 left="0"	 top="518" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 label="Remarks from Interface:"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="100"	 numrows="4"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Faulty Detector Loops Details for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="loops_faulty"	 description="Is Loop Faulty?"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loops No"	 width="110"/>
               <psdi:columndefinition 	 dataattribute="equipment.mon_lvl"	 description="Monitoring Level"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="equipment.func"	 description="Function"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="124,240,118,478,20"	 form="mainForm"	 gridpadding="10"	 title="Fault Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Is Loop Faulty?"	 mboattribute="loops_faulty"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 longdescreadonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Loops No:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 required="true"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="3"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                      end jsp\app\wotrack\main.jsp                                                                                     -->
