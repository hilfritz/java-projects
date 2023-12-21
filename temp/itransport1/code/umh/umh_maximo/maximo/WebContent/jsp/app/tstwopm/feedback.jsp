
<!--                                                                                                                                                                                 begin jsp\app\wotrack\feedback.jsp.                                                                                         -->

<%--                                                                                                                                                                              
*********************************************************************************************************
Name: feedback.jsp


Failure Reporting tab on Work Orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                                                                                        --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*  , psdi.app.workorder.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Work Order Tracking - Feedback</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="feedback.jsp?"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="192,128,137,156,20,20,193,134"	 form="mainForm"	 vspacing="-10" >

            <!--                                                                                                                                                                                 Row One                                                                                         -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="Target Completion Date/Time:"	 gridrow="1"	 gridcol="8"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Start Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Status:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Respond By Time:"	 gridrow="2"	 gridcol="8"	 mbosetid="rec"	 mboattribute="allow_resp_tm"	 displaytype="DEFAULT"/>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found?"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="224,133,180,363,20,20,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 menutype="hier"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 title="Description:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm1"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
                  <psdi:textinput 	 label="Actual Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="Target Start:"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm1"	 gridpadding="10"	 title="Location Details" >
                  <psdi:textinput 	 label="Traffic Signal ID (4 digits):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
                  <psdi:textinput 	 label="Junction Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="location.junc_typ"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
                  <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 lookup="intersec_num_wo"	 menutype="NORMAL"/>
                  <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="loc_region"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
                  <psdi:textinput 	 label="Latest Recabling Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.RECABLING_DT"	 displaytype="DATETIME"	 title="Target Start:"/>
                  <psdi:textinput 	 label="Division:"	 gridrow="3"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="loc_division"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="4"	 label="Is VIP Junction?"	 mboattribute="location.is_vip"	 mbosetid="rec"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Is Priority Junction?"	 mboattribute="location.is_priority"	 mbosetid="rec"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm1"	 gridpadding="10"	 title="Reported Problem" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 menutype="normal"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:checkbox	 gridcol="2"	 gridrow="2"	 label="Defect Found?"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>

         <!--                                                                                                                                                                         -->

         <!--                                                                                                                                                                         -->

         <!--                                                                                                                                               trying to be misunderstood but it doesn't do me any good !                                                                       -->

         <!--                                                                                                                                             trying to be misunderstood but it doesn't do me any good !                                                                      -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                 end jsp\app\wotrack\feedback.jsp.                                                                                         -->
