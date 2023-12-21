
<!--                                                                                                 begin jsp\app\wotrack\telco.jsp.                                                   -->

<%--                                                                                                
*********************************************************************************************************
Name: telco.jsp

Work Order Main Form.
This page is used to create a new work order, view an existing work order, and edit a work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
                                                --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                                                                  Result set, Workorder, query, bookmark, userprefs beans                                                 --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                Bean for children table on Plans and Actuals tab                                                 -->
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
      <%
      MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
      String jt_wonum = msBean.getMbo().getString("wonum");
      String jt_wo7 = msBean.getMbo().getString("wo7");
      %>
      
      
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

      <form	 action="telco.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="400"	 left="15"	 vspacing="-10" >

            <psdi:grid 	 id="grid"	 border="true"	 colwidths="214,137,200,429"	 form="mainForm"	 height="270"	 title="Information"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="12" />
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION" readonly="true"/>
               <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location" readonly="true"/>
               <psdi:textinput 	 label="Location Description:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"/>
               <psdi:textinput 	 label="Lease Line:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.LEASE_LINE_NUM"	 displaytype="PHONE"	 size="10" readonly="true"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="ITSC Officer:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_lta_officer"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Refer Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_refer_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Telco Officer:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_officer"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Expected Completion Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="TELCO_EXP_COMP_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Clearance Date/Time:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_clear_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Telco Status"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_status"	 readonly="true"/>
               <psdi:textinput 	 label="Docket:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_docket"	 displaytype="PHONE"	 size="10" readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="9"	 label="MT Remarks on Lease Line Fault:"	 mboattribute="rmk_fault_telco"	 mbosetid="rec"	 numcols="100"	 numrows="2" readonly="true"/>
            </psdi:grid>
            
			<psdi:grid 	 id="grid"	 border="true"	 colwidths="214,726,20,20"	 form="mainForm"	 height="100"	 left="0"	 title="Action"	 top="269" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_action_dt"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Action Taken by Telco:"	 mboattribute="rmk_act_telco"	 mbosetid="rec"	 numcols="100"	 numrows="2" readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="joint_test_table"	 mbosetid="joint_test"	 parentmbo="rec"	 
         relationship="wo_joint_test"	 tabletype="editablenodelete"	 title="Joint Test for Work Order {0}"	 
         titleattributes="wonum"	 vspacing="10" >
            <psdi:appdefault mboattribute="wonum" defaultvalue="<%=jt_wonum%>" />
            <psdi:appdefault mboattribute="jt_status" defaultvalue="PENDING" />
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No joint test found." >
               <psdi:columndefinition 	 dataattribute="jt_dt"	 description="Joint Test Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="jt_status"	 description="Joint Test Status"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="cntrt_nam"	 description="Contractor Name"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="cntrt_phone"	 description="Contractor Phone"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="telco_nam"	 description="Telco Officer Name"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="telco_phone"	 description="Telco Officer Phone"	 width="20%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="145,338,161,336"	 form="mainForm1"	 gridpadding="10"	 height="254"	 title="Joint Test Details" >
                  <psdi:textinput 	 label="Joint Test Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="jt_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="Joint Test Status"	 gridrow="2"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="jt_status"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor Name:"	 gridrow="3"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="cntrt_nam"	 displaytype="PHONE" readonly="true"/>
                  <psdi:textinput 	 label="Contractor Informed On:"	 gridrow="3"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="cntrt_info_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="cntrt_phone"	 displaytype="PHONE" readonly="true"/>
                  <psdi:textinput 	 label="Telco Officer Name:"	 gridrow="5"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="telco_nam"	 displaytype="PHONE" readonly="true"/>
                  <psdi:textinput 	 label="Telco Informed On:"	 gridrow="5"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="telco_info_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="Telco Officer Phone:"	 gridrow="6"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="telco_phone"	 displaytype="PHONE" readonly="true"/>
                  <psdi:textinput 	 label="Arranged By:"	 gridrow="7"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="arr_by"	 displaytype="PHONE" readonly="true"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Reason:"	 mboattribute="rmk_reason"	 mbosetid="joint_test"	 numcols="50"	 numrows="4" readonly="true"/>
                  <psdi:textarea 	 gridcol="4"	 gridrow="8"	 label="Action Taken:"	 mboattribute="rmk_act"	 mbosetid="joint_test"	 numcols="50"	 numrows="4" readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 text="Done" default="true"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
      
<% } else {%>

      <form	 action="telco.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="400"	 left="15"	 vspacing="-10" >

            <!--                                                                                                Responsibility Section                                                -->

            <!--                                                                                                Main Work Order Section                                                -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="214,137,200,429"	 form="mainForm"	 height="270"	 title="Information"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="12"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"/>
               <psdi:textinput 	 label="Location Description:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"/>
               <psdi:textinput 	 label="Lease Line:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.LEASE_LINE_NUM"	 displaytype="PHONE"	 size="10"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="ITSC Officer:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_lta_officer"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Refer Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_refer_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Telco Officer:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_officer"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Expected Completion Date/Time:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="TELCO_EXP_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Clearance Date/Time:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_clear_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Telco Status"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_status"	 lookup="telco_status_wo"/>
               <psdi:textinput 	 label="Docket:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_docket"	 displaytype="PHONE"	 size="10"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="9"	 label="MT Remarks on Lease Line Fault:"	 mboattribute="rmk_fault_telco"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
            </psdi:grid>

            <!--                                                                                                job Details Section                                                -->

            <!--                                                                                                Problem Section                                                -->

            <!--                                                                                                Follow-up Work Section                                                -->

            <!--                                                                                                Modified Section                                                -->

            <!--                                                                                                Scheduling Information Section                                                -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="214,726,20,20"	 form="mainForm"	 height="100"	 left="0"	 title="Action"	 top="269" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_action_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Action Taken by Telco:"	 mboattribute="rmk_act_telco"	 mbosetid="rec"	 numcols="100"	 numrows="2"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="joint_test_table"	 mbosetid="joint_test"	 parentmbo="rec"	 relationship="wo_joint_test"	 tabletype="editable"	 title="Joint Test for Work Order {0}"	 titleattributes="wonum"	 vspacing="10" >
            <psdi:appdefault mboattribute="wonum" defaultvalue="<%=jt_wonum%>" />
            <psdi:appdefault mboattribute="jt_status" defaultvalue="PENDING" />
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No joint test found." >
               <psdi:columndefinition 	 dataattribute="jt_dt"	 description="Joint Test Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="jt_status"	 description="Joint Test Status"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="cntrt_nam"	 description="Contractor Name"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="cntrt_phone"	 description="Contractor Phone"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="telco_nam"	 description="Telco Officer Name"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="telco_phone"	 description="Telco Officer Phone"	 width="20%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="145,338,161,336"	 form="mainForm1"	 gridpadding="10"	 height="254"	 title="Joint Test Details" >
                  <psdi:textinput 	 label="Joint Test Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="jt_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Joint Test Status"	 gridrow="2"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="jt_status"	 lookup="telco_jt_status_wo"/>
                  <psdi:textinput 	 label="Contractor Name:"	 gridrow="3"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="cntrt_nam"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Contractor Informed On:"	 gridrow="3"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="cntrt_info_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contractor Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="cntrt_phone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Telco Officer Name:"	 gridrow="5"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="telco_nam"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Telco Informed On:"	 gridrow="5"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="telco_info_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Telco Officer Phone:"	 gridrow="6"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="telco_phone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Arranged By:"	 gridrow="7"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="arr_by"	 displaytype="PHONE"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Reason:"	 mboattribute="rmk_reason"	 mbosetid="joint_test"	 numcols="50"	 numrows="4"/>
                  <psdi:textarea 	 gridcol="4"	 gridrow="8"	 label="Action Taken:"	 mboattribute="rmk_act"	 mbosetid="joint_test"	 numcols="50"	 numrows="4"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
      
      
               
<%} %>


   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                end jsp\app\wotrack\telco.jsp                                                  -->
