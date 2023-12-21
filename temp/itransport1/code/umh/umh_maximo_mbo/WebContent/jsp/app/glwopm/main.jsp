
<!--                                                                                                                                                       begin jsp\app\wotrack\main.jsp.                                                                              -->

<%--                                                                                                                                                      
*********************************************************************************************************
Name: main.jsp

Work Order Main Form.
This page is used to create a new work order, view an existing work order, and edit a work order.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
                                                                           --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.sql.*,psdi.server.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                                                                                                                        Result set, Workorder, query, bookmark, userprefs beans                                                                            --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.glide.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.glide.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                                                      Bean for children table on Plans and Actuals tab                                                                            -->
<psdi:usembosetbean id="children" parentmbo="rec" relationship="SHOWCHILDREN" />
<psdi:actionpopupslist actionslist="STATUS,CHILDSTATUS,TASKSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<%
	
	MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
	String usrName = msBean.getMXSession().getUserInfo().getUserName();
	String isContractor = "Y";
	
	try{
	
	ResultSet rs;
	Statement stmt; 
	java.sql.Connection	connection = MXServer.getMXServer().getDBManager().getConnection(MXServer.getMXServer().getSystemUserInfo().getConnectionKey());
        
   
	stmt = connection.createStatement();
	
	//  Labor Check
	rs = stmt.executeQuery("select is_contractor   from labor where laborcode in (select distinct laborcode from maxusergroups where usrname = '"+usrName+"')");
	   
	if(rs.next()){
		isContractor = rs.getString("is_contractor");    
	}
	
	rs.close();
	rs = null;
   
   if(connection!=null)connection.close();
   connection=null;
 
	}    
	catch(Exception e){
		System.out.println(e.toString());
	}
  
  
%>

<html>
   <head>
<title>MAXIMO - Work Order Tracking - Work Order</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      
<% if(isContractor.equalsIgnoreCase("N"))
{
%>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         
         
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

         <psdi:grid 	 id="grid1"	 border="true"	 height="250"	 left="17"	 vspacing="-10" >

            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="108,128,99,165"	 form="mainForm"	 height="177"	 left="0"	 title="PM Work Order Details"	 top="0" >
               <psdi:textinput 	 label="PM No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="PM Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pm.pm_typ"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="Work Order:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 />
               <psdi:textinput 	 label="Status:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status" readonly="true"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Target Start Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 readonly="true"	 />
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec" readonly="true"/>
            </psdi:grid>

            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="125,134,89,133"	 form="mainForm"	 height="68"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true" />
               <psdi:textinput 	 label="Created On:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	  readonly="true"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="94,131,123,133"	 form="mainForm"	 height="110"	 left="499"	 title="Contract Details"	 top="67" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 readonly="true"	 />
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"  readonly="true"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="Contract.SERV_COMP.Phone"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="10"	 />
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"	 />
            </psdi:grid>
            <psdi:grid 	 id="grid14"	 border="true"	 colwidths="130,120,154,96"	 form="mainForm"	 left="0"	 title="Follow-up Work"	 top="176" height="74" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 	 readonly="true"	 size="15" readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true" readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         
         
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="lst_svc_dt"	 description="Last Service Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="sch_pm_dt"	 description="Scheduled Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_strt_pm_dt"	 description="Actual Service Start Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_comp_pm_dt"	 description="Actual Service Completion Date"	 width="125"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="224,133,128,415,20,20,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="80"	readonly="true" />
               </psdi:grid>
               <psdi:grid 	 id="grid16"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm1"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 readonly="true" />
                  <psdi:textinput 	 label="Actual Service Start Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 readonly="true"	 />
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 readonly="true"	 />
                  <psdi:textinput 	 label="Actual Service Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="224,115,376,265"	 form="mainForm1"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location"	 readonly="true"	 />
                  <psdi:textinput 	 gridrow="1"	 gridcol="3" readonly="true"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 readonly="true" />
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqnum"	 readonly="true"	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true" readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid18"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm1"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	readonly="true"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 readonly="true"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="CT Defect Found Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_rptflt_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
                  <psdi:textinput 	 label="MT Defect Found Remarks:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rmk_rptflt_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid19"	 border="true"	 colwidths="169,63,143,116,155,86,248"	 form="mainForm1"	 gridpadding="10"	 title="Verification Details" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Verified"	 mboattribute="is_verified_pm"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ver_dt"	 displaytype="DATETIME"	 readonly="true" />
                  <psdi:textinput 	 label="MT Name:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="mt_verify_name" readonly="true" />
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
                  <psdi:textinput 	 label="CT Verification Remarks:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 text="Done" default="true"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
         
         
<% } else {%>
 
          <psdi:grid 	 id="grid1"	 border="true"	 height="250"	 left="17"	 vspacing="-10" >

            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="108,128,99,165"	 form="mainForm"	 height="177"	 left="0"	 title="PM Work Order Details"	 top="0" >
               <psdi:textinput 	 label="PM No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="PM Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pm.pm_typ"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="Work Order:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 />
               <psdi:textinput 	 label="Status:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Target Start Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
            </psdi:grid>

            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="125,134,89,133"	 form="mainForm"	 height="68"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true" />
               <psdi:textinput 	 label="Created On:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	  readonly="true"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="94,131,123,133"	 form="mainForm"	 height="110"	 left="499"	 title="Contract Details"	 top="67" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 lookup="servicecontracts_wo"	 />
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"  readonly="true"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="Contract.SERV_COMP.Phone"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="10"	 />
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 />
            </psdi:grid>
            <psdi:grid 	 id="grid14"	 border="true"	 colwidths="130,120,154,96"	 form="mainForm"	 left="0"	 title="Follow-up Work"	 top="176"  height="74">
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         
         
          <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="lst_svc_dt"	 description="Last Service Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="sch_pm_dt"	 description="Scheduled Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_strt_pm_dt"	 description="Actual Service Start Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_comp_pm_dt"	 description="Actual Service Completion Date"	 width="125"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="224,133,128,415,20,20,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="80"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid16"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm1"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 readonly="true" />
                  <psdi:textinput 	 label="Actual Service Start Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Actual Service Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="224,115,376,265"	 form="mainForm1"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location"	 lookup="locations"	 />
                  <psdi:textinput 	 gridrow="1"	 gridcol="3" readonly="true"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"	 />
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid18"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm1"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 	 lookup="failureclass"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="CT Defect Found Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_rptflt_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="MT Defect Found Remarks:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rmk_rptflt_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid19"	 border="true"	 colwidths="169,63,143,116,155,86,248"	 form="mainForm1"	 gridpadding="10"	 title="Verification Details" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Verified"	 mboattribute="is_verified_pm"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="MT Verification Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ver_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="MT Name:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="mt_verify_name"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="CT Verification Remarks:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
 
       
<%} %>

 
 
 
<% 
}
%>

<% if(isContractor.equalsIgnoreCase("Y"))
{
%>

      <%@ include file="tabbar_contractor.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="250"	 left="17"	 vspacing="-10" >

            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="108,128,99,165"	 form="mainForm"	 height="177"	 left="0"	 title="PM Work Order Details"	 top="0" >
               <psdi:textinput 	 label="PM No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="PM Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pm.pm_typ"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="Work Order:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION" readonly="true"	 size="40"	 />
               <psdi:textinput 	 label="Status:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:textinput 	 label="Target Start Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="targstartdate"	 displaytype="DATETIME"	 readonly="true"	 />
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
            </psdi:grid>

            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="125,134,89,133"	 form="mainForm"	 height="68"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true" />
               <psdi:textinput 	 label="Created On:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Modify By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	  readonly="true"/>
               <psdi:textinput 	 label="Modified On:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="94,131,123,133"	 form="mainForm"	 height="110"	 left="499"	 title="Contract Details"	 top="67" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"  readonly="true"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="Contract.SERV_COMP.Phone"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="10"	 />
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"	 />
            </psdi:grid>
            <psdi:grid 	 id="grid14"	 border="true"	 colwidths="130,120,154,96"	 form="mainForm"	 left="0"	 title="Follow-up Work"	 top="176" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="lst_svc_dt"	 description="Last Service Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="sch_pm_dt"	 description="Scheduled Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_strt_pm_dt"	 description="Actual Service Start Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_comp_pm_dt"	 description="Actual Service Completion Date"	 width="125"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="224,133,128,415,20,20,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="80"	readonly="true" />
               </psdi:grid>
               <psdi:grid 	 id="grid16"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm1"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 readonly="true"	 />
                  <psdi:textinput 	 label="Actual Service Start Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Actual Service Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="224,115,376,265"	 form="mainForm1"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="location"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 readonly="true"	 />
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqnum"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid18"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm1"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 	 lookup="failureclass"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="CT Defect Found Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_rptflt_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="MT Defect Found Remarks:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rmk_rptflt_mt"	readonly="true" displaytype="DESCRIPTION"	 defaultfocus="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid19"	 border="true"	 colwidths="169,63,143,116,155,86,248"	 form="mainForm1"	 gridpadding="10"	 title="Verification Details" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Verified"	 mboattribute="is_verified_pm"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ver_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="MT Name:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="mt_verify_name" readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 readonly="true" displaytype="DESCRIPTION"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="CT Verification Remarks:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
         
<% 
}
%>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                      end jsp\app\wotrack\main.jsp                                                                             -->
