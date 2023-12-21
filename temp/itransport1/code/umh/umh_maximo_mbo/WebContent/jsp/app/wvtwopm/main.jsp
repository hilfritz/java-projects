
<!--                                                                                                                                                     begin jsp\app\wotrack\main.jsp.                                                                             -->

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

<%--                                                                                                                                                      Result set, Workorder, query, bookmark, userprefs beans                                                                           --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.wvt.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.wvt.jsp.app.wotrack.STEActions" >
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="250"	 left="17"	 vspacing="-10" >

              <psdi:grid 	 id="grid11"	 border="true"	 colwidths="137,111,104,148"	 form="mainForm"	 height="180"	 left="0"	 title="PM Work Order Details"	 top="0" >
             <psdi:textinput 	 label="PM No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="PM Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pm.pm_typ"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="MT Code:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="mt_code"	 readonly="true"	 size="1"/>
               
               
               
               <psdi:textinput 	 label="Work Order:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="Status:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"  readonly="true"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
              
            
                     
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

				<psdi:textinput 	 label="WO Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	readonly="true" />
				                 
				<psdi:textarea 	 gridcol="2"	 gridrow="6"	 label="Action Taken by CT:"	 mboattribute="rmk_act_ct"	 mbosetid="rec"	 numcols="60"	 numrows="2" readonly="true"/>
				            



<% } else {%>

				<psdi:textinput 	 label="WO Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"	 />
				                 
				<psdi:textarea 	 gridcol="2"	 gridrow="6"	 label="Action Taken by CT:"	 mboattribute="rmk_act_ct"	 mbosetid="rec"	 numcols="60"	 numrows="2"/>
				            
      
<%} %>
            </psdi:grid>

            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="125,134,89,133"	 form="mainForm"	 height="68"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	  readonly="true"/>
               <psdi:textinput 	 label="Created Date/Time:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	  readonly="true"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	  readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	  readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="94,131,123,133"	 form="mainForm"	 height="113"	 left="499"	 title="Contract Details"	 top="67" >
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"  readonly="true"/>
               <psdi:textinput 	 label="Contractor's Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="Contract.SERV_COMP.Phone"	 displaytype="PHONE" readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="10"	 />
               
           
           
                                
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

				<psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 readonly="true"	 />
                                
				<psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"	 />
                           



<% } else {%>

				<psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 	 />
                                
				<psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                       
      
<%} %>
           
           
            </psdi:grid>
	    	<psdi:grid 	 id="grid16" height="71"	 border="true"	 colwidths="130,120,152,98"	 form="mainForm"	 left="0"	 title="Follow-up Work"	 top="179" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         
         
           
         
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

 
         <psdi:table	 form="mainForm"	 id="task_table"	 mbosetid="WOTask"	 orderby="eqnum"	 parentmbo="rec"
         	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="to_gen_pm_followup"	 description="Generate Follow Up WO"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="lst_svc_dt"	 description="Last Service Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="sch_pm_dt"	 description="Scheduled Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_strt_pm_dt"	 description="Actual Service Start Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_comp_pm_dt"	 description="Actual Service Completion Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Task WO Remarks" width="130"/>
               <psdi:columndefinition 	 dataattribute="IS_PM_WITHIN_RANGE"	 description="Is PM Within Range?"	/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid14"	 border="true"	 colwidths="174,142,85,259,106,137,57,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="40"	 readonly="true"/>
                  <psdi:checkbox 	 label="Is PM Within Range?"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="IS_PM_WITHIN_RANGE"	readonly="true" />
               </psdi:grid>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 readonly="true" />
                  <psdi:textinput 	 label="Actual Service Start Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	readonly="true"	 />
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 readonly="true"	 />
                  <psdi:textinput 	 label="Actual Service Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 readonly="true"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid16"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm"	 gridpadding="10"	 title="Location/Equipment Details" >
		  <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="loc_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="location"	readonly="true"	 />
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 readonly="true"	 />
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	readonly="true"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="118,106,230,148,113,265"	 form="mainForm"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:checkbox 	 gridcol="5"	 gridrow="1"	 label="Generate Follow Up WO"	 mboattribute="to_gen_pm_followup"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 	 readonly="true"	/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_FAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 readonly="true"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
               <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode" readonly="true" />
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode" readonly="true" 	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  
               </psdi:grid>
               <psdi:grid 	 id="grid18"	 border="true"	 colwidths="169,63,143,116,155,86,248"	 form="mainForm"	 gridpadding="10"	 title="Verification Details" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Verified"	 mboattribute="is_verified_pm"	 mbosetid="WOTask" readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ver_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
                  <psdi:textinput 	 label="CT Verification Remarks:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true" readonly="true"	 />
				   <psdi:textinput 	 label="Contractor Name:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="engineer"	 	 readonly="true"	size="15" />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	default="true" text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         

<% } else {%>
 
         <psdi:table	 form="mainForm"	 id="task_table"	 mbosetid="WOTask"	 orderby="eqnum"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="to_gen_pm_followup"	 description="Generate Follow Up WO"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="lst_svc_dt"	 description="Last Service Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="sch_pm_dt"	 description="Scheduled Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_strt_pm_dt"	 description="Actual Service Start Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_comp_pm_dt"	 description="Actual Service Completion Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Task WO Remarks" width="130"/>
               <psdi:columndefinition 	 dataattribute="IS_PM_WITHIN_RANGE"	 description="Is PM Within Range?"	/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
            
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid14"	 border="true"	 colwidths="174,142,85,259,106,137,57,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 size="40"	 />
                  <psdi:checkbox 	 label="Is PM Within Range?"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="IS_PM_WITHIN_RANGE"	readonly="true" />
               </psdi:grid>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 readonly="true" />
                  <psdi:textinput 	 label="Actual Service Start Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
                  <psdi:textinput 	 label="Actual Service Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid16"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm"	 gridpadding="10"	 title="Location/Equipment Details" >
		  <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="loc_typ"	 lookup="location_type"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="location"	 lookup="locations"	 />
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 lookup="equipment_type_wo"	 />
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 lookup="equipment"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"	 />
               </psdi:grid>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="118,106,230,148,113,265"	 form="mainForm"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
                  <psdi:checkbox 	 gridcol="5"	 gridrow="1"	 label="Generate Follow Up WO"	 mboattribute="to_gen_pm_followup"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 	 lookup="failureclass"	/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_FAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"	 />
               <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode" lookup="causecode_wo"	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode" lookup="remedycode_wo"	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  
               </psdi:grid>
               <psdi:grid 	 id="grid18"	 border="true"	 colwidths="169,63,143,116,155,86,248"	 form="mainForm"	 gridpadding="10"	 title="Verification Details" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Verified"	 mboattribute="is_verified_pm"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="MT Verification Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ver_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
                  <psdi:textinput 	 label="CT Verification Remarks:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 />
				   <psdi:textinput 	 label="Contractor Name:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="engineer"	 	 	size="15" />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm"	 top="1" >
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
         <psdi:grid 	 id="grid1"	 border="true"	  height="250"	 left="17"	 vspacing="-10" >
            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="137,111,104,148"	 form="mainForm"	 height="180"	 left="0"	 title="PM Work Order Details"	 top="0" >
               <psdi:textinput 	 label="PM No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="PM Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="pm.pm_typ"	 readonly="true"	 size="15"/>
               
               <psdi:textinput 	 label="MT Code:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="mt_code"	 readonly="true"	 size="1"/>
               
               <psdi:textinput 	 label="Work Order:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
               <psdi:textinput 	 label="Status:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 readonly="true"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="5"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="6"	 label="Action Taken by CT:"	 mboattribute="rmk_act_ct"	 mbosetid="rec"	 numcols="60"	 numrows="2"/>
            </psdi:grid>
            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="125,134,89,133"	 form="mainForm"	 height="68"	 left="499"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true"/>
               <psdi:textinput 	 label="Created Date/Time:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="94,131,123,133"	 form="mainForm"	 height="113"	 left="499"	 title="Contract Details"	 top="67" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor's Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="Contract.SERV_COMP.Phone"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="task_table"	 mbosetid="WOTask"	 orderby="eqnum"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="defect_found"	 description="Defect Found"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="lst_svc_dt"	 description="Last Service Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="sch_pm_dt"	 description="Scheduled Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_strt_pm_dt"	 description="Actual Service Start Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="act_comp_pm_dt"	 description="Actual Service Completion Date"	 width="125"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Task WO Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm" >
               
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid14"	 border="true"	 colwidths="174,142,85,259,106,137,57,20"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
               </psdi:grid>
               <psdi:grid 	 id="grid15"	 border="true"	 colwidths="224,261,230,265"	 form="mainForm"	 gridpadding="10"	 title="PM Details" >
                  <psdi:textinput 	 label="Last Service Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="lst_svc_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  
<%--
                  <psdi:textinput 	 label="Actual Service Start Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Actual Service Completion Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
              
                       
--%>  
                 
                  <%	if (rec.getString("STATUS").equalsIgnoreCase("WAPPR"))
	{
%>           
					<psdi:textinput readonly="true"	 label="Actual Service Start Date/Time:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 />
                 
					<psdi:textinput readonly="true"	 label="Actual Service Completion Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 />

                  <psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	lookup="datelookup"/>
                            
<%
	}
	else
	{
%>

                  	<psdi:textinput 	 label="Scheduled Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="SCH_PM_DT"	 displaytype="DATETIME"	lookup="datelookup" />
                   	<psdi:textinput 	 label="Actual Service Start Date/Time:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_STRT_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                 
					<psdi:textinput 	 label="Actual Service Completion Date/Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ACT_COMP_PM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>

<%
	}
%>				
              
               </psdi:grid>
               <psdi:grid 	 id="grid16"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm"	 gridpadding="10"	 title="Location/Equipment Details" >
                  <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="loc_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="location"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqpt_typ"	 readonly="true"/>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
               </psdi:grid>
               
               
                  <%	if (rec.getString("STATUS").equalsIgnoreCase("WAPPR"))
	{
%>           
              
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	readonly="true" gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
                  <psdi:textinput 	readonly="true"  label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"		 />
                  <psdi:textinput 	readonly="true"  gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	readonly="true"  label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 />
                  <psdi:textinput 	readonly="true"  gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
               </psdi:grid>            
<%
	}
	else
	{
%>
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="failurecode"	 	 lookup="failureclass"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_FAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_problem.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
               	  <psdi:textinput 	 label="Cause Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"  lookup="causecode_wo"	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="wo_cause.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode" lookup="remedycode_wo"	 />
                  <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="wo_remedy.description"	 displaytype="DESCRIPTION"	 readonly="true"	 size="40"/>
               </psdi:grid>

<%
	}
%>				

<%--                           
               <psdi:grid 	 id="grid17"	 border="true"	 colwidths="118,106,261,117,113,265"	 form="mainForm"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Defect Found"	 mboattribute="defect_found"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"		 lookup="failureclass"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"	 />
                  <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
               </psdi:grid>
               
               
--%>                          
               <psdi:grid 	 id="grid18"	 border="true"	 colwidths="169,63,143,116,155,86,248"	 form="mainForm"	 gridpadding="10"	 title="Verification Details" >
                  <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Verified"	 mboattribute="is_verified_pm"	 mbosetid="WOTask"	 readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="ver_dt"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="MT Verification Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 readonly="true"/>
                  <psdi:textinput 	 label="CT Verification Remarks:"	 gridrow="2"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"/>
				   <psdi:textinput 	 label="Contractor Name:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="engineer"	 	 readonly="true"	size="15" />
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm"	 top="1" >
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

<!--                                                                                                                                                    end jsp\app\wotrack\main.jsp                                                                            -->
