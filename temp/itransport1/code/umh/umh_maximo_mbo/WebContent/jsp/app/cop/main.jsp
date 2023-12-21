
<!--                                                             begin jsp\app\tool\main.jsp.                                 -->

<%--                                                             
*********************************************************************************************************
Name: main.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                              --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="COP" />
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
 <title>MAXIMO - Cop Application - Cop </title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="180,121,185,158,336"	 form="mainForm"	 gridpadding="1"	 height="430"	 vspacing="-10" >
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="135,355,157,333"	 form="mainForm"	 left="0"	 title="Payment Details"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WONUM"	 applink="tstwo"	 lookup="workorder"	 menutype="normal"	 required="true"	 size="40"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="JMS Received?"	 mboattribute="JMS_RECVD"	 mbosetid="rec"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
               <psdi:textinput 	 label="JMS Received Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="JMS_RECVD_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="CCS Work Order No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CCS_WONUM" size="40"/>
               <psdi:textinput 	 label="JMS Revision No:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="JMS_REV_NUM"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="change_by"	 readonly="true"/>
               <psdi:textinput 	 label="JMS Status:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="JMS_APPR"	 lookup="jms_status_cop"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="change_date"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="JMS Remarks:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rmk_jms"	 displaytype="DESCRIPTION"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="148,140,68,125"	 form="mainForm"	 left="499"	 title="Contract Details"	 top="153" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.contract"	 readonly="true"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="cop_showwo.contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.ass_contractor"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="cop_showwo.phone"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.notify_dt"	 displaytype="DATETIME"	 readonly="true"	 title="Target Start:"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.Allow_Down_Tm"	 readonly="true"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.targcompdate"	 displaytype="DATETIME"	 readonly="true"	 title="Target Start:"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="135,108,137,120"	 form="mainForm"	 height="263"	 left="0"	 title="Location Details"	 top="153" >
               <psdi:textinput 	 label="Traffic Signal ID (4 digits):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.location"/>
               <psdi:textarea 	 gridcol="3"	 gridrow="1"	 mboattribute="cop_showwo.location.description"	 mbosetid="rec"	 numcols="45"	 numrows="2"	 readonly="true"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.INTERSEC_NUM"	 readonly="true"/>
               <psdi:textinput 	 label="Latest Recabling Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="cop_showwo.location.RECABLING_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Junction Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.location.junc_typ"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:textinput 	 label="Region:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.loc_region"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="10"	 title="Location Description"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Is VIP Junction?"	 mboattribute="cop_showwo.location.is_vip"	 mbosetid="rec"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="6"	 label="Is Priority Junction?"	 mboattribute="cop_showwo.location.is_priority"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="7"	 label="DLP Info:"	 mboattribute="cop_showwo.dlp_info"	 mbosetid="rec"	 numcols="55"	 numrows="2"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="148,333"	 form="mainForm"	 left="499"	 title="Manual Response Details"	 top="306"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.man_ack_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.man_inprg_tm"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cop_showwo.man_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="180,20,172,303,112,194"	 form="mainForm"	 title="Payment Details" >
            <psdi:label 	 gridcol="1"	 gridrow="1"	 text="Progressive Payment:"/>
            <psdi:textinput 	 label="Certificate of Payment No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="cop_num_progress"/>
            <psdi:textinput 	 label="Cost:"	 gridrow="1"	 gridcol="6"	 mbosetid="rec"	 mboattribute="cost_progress"/>
            <psdi:label 	 gridcol="1"	 gridrow="2"	 text="Final Payment:"/>
            <psdi:textinput 	 label="Certificate of Payment No:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="cop_num_final"/>
            <psdi:textinput 	 label="Cost:"	 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="cost_final"/>
            <psdi:textinput 	 label="Payment Remarks:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="DESCRIPTION"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="Total Cost:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="cost_total"/>
            <psdi:textinput 	 label="Verified By:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="verify_by"/>
            <psdi:textinput 	 label="Verified Date:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="verify_date"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Payment Status:"	 gridrow="7"	 gridcol="6"	 mbosetid="rec"	 mboattribute="CLAIM_STATUS"	 lookup="pay_status_cop"/>
            <psdi:textinput 	 label="Verification Remarks:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="rmk_verify"	 displaytype="DESCRIPTION"/>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="COP_SHOWTASKS"	 rowsperpage="6"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum"	 vspacing="20" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectify Status"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="is_chargeable"	 description="Chargeable"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Reported Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Actual Problem"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="cmp_type"	 description="Component Type"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Remarks"/>
            </psdi:tablebody>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="137,115,150,311,24,33,100,110"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="20"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 title="Description:"/>
                  <psdi:checkbox 	 gridcol="8"	 gridrow="1"	 label="Rectified?"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,245,133,106,251"	 form="mainForm1"	 gridpadding="10"	 height="163"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 menutype="normal"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 title="Description:"/>
                  <psdi:textinput 	 label="Spesific Component Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="MT Remarks:"	 mboattribute="rmk_mt"	 mbosetid="WOTask"	 numcols="100"	 numrows="5"	 readonly="true"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="REPT_CMP_POLENO"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="137,108,204,174,106,251"	 form="mainForm1"	 gridpadding="10"	 title="Actual Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Rectified"	 mboattribute="rectify_status"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_failure.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:checkbox 	 gridcol="5"	 gridrow="3"	 label="Equipment Fault"	 mboattribute="wo_cause.eqpt_fault"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Remedy Description:"	 mboattribute="RMK_REMEDY"	 mbosetid="WOTask"	 numcols="100"	 numrows="2"	 readonly="true"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Chargeable"	 mboattribute="is_chargeable"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="7"	 label="Payment Remarks:"	 mboattribute="rmk_chargeable"	 mbosetid="rec"	 numcols="100"	 numrows="2"	 readonly="true"/>
                  <psdi:textinput 	 label="Pole No:"	 gridrow="9"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_pole_no"	 readonly="true"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="9"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_type"	 readonly="true"/>
                  <psdi:textinput 	 label="Model:"	 gridrow="11"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="cmp_model"	 readonly="true"/>
                  <psdi:textinput 	 label="Quantity Replaced:"	 gridrow="11"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="cmp_qty_repl"	 readonly="true"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                            end main.jsp                                -->
