
<!--                                                                                                                                                                                   begin jsp\app\wotrack\main.jsp.                                                                                            -->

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

<%--                                                                                                                                                                                    Result set, Workorder, query, bookmark, userprefs beans                                                                                          --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="ste.tls.jsp.app.wotrack.STEWorkOrderBean" actionclass="ste.tls.jsp.app.wotrack.STEActions">
</psdi:standardappsets>
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                                                                                                                                                  Bean for children table on Plans and Actuals tab                                                                                          -->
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
         <psdi:grid 	 id="grid1"	 border="true"	 height="600"	 left="17"	 vspacing="-10" >

            <!--                                                                                                                                                                                  Problem Section                                                                                         -->

            <!--                                                                                                                                                                                  Main Work Order Section                                                                                         -->
            <psdi:grid 	 id="grid10"	 border="true"	 colwidths="167,109,187,37"	 form="mainForm"	 height="290"	 left="0"	 title="Location Details"	 top="0" >
               <psdi:textinput 	 label="Traffic Signal ID (4 digits):"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="default"	 lookup="intersec_num_wo"/>
               <psdi:textarea 	 gridcol="3"	 gridrow="1"	 mboattribute="location.description"	 mbosetid="rec"	 numcols="35"	 numrows="4"	 readonly="true"/>
               <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="intersec_num"	 displaytype="DESCRIPTION"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Junction Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.junc_typ"	 displaytype="DESCRIPTION"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Region:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_region"	 displaytype="DESCRIPTION"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Division:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_division"	 displaytype="DESCRIPTION"	 readonly="true"	 size="10"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="7"	 label="VIP"	 mboattribute="location.is_vip"	 mbosetid="rec"	 readonly="true"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="8"	 label="Priority"	 mboattribute="location.is_priority"	 mbosetid="rec"	 readonly="true"/>
               <psdi:textinput 	 label="Last Recabling Date:"	 gridrow="9"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.RECABLING_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="10"	 label="DLP Info:"	 mboattribute="dlp_info"	 mbosetid="rec"	 numcols="55"	 numrows="2"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="150,120,99,112"	 form="mainForm"	 height="219"	 left="499"	 title="Reported Details"	 top="0" >
               <psdi:textinput 	 label="Created By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="reportedby"	 readonly="true"/>
               <psdi:textinput 	 label="Created Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="reportdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Fault Detected On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="ITSC Officer who Call Contractor:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="CTRT_LTA_OFFICER" lookup="ltaofficer_wo"/>
               <psdi:textinput 	 label="Alarm Closed On:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="alarm_close_time"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Junction Shut Down On:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMPJNC_SHT_DWN_TM"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Junction Boot Up On:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMPJNC_BOOT_UP_TM"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid12"	 border="true"	 colwidths="118,118,113,132"	 form="mainForm"	 left="499"	 title="Work Order Details"	 top="218" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
               <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"/>
               <psdi:textinput 	 label="Status:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="status"	 readonly="true"/>
               <psdi:textinput 	 label="Status Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="statusdate"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Highest Priority:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wopriority"	 displaytype="PRIORITYOP"	 lookup="work_priority_tls" readonly="true" />
               <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="In Workflow"	 mboattribute="wfactive"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Parent WO:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="parent"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Work Type:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="worktype"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid13"	 border="true"	 colwidths="167,136,45,152"	 form="mainForm"	 height="220"	 left="0"	 title="Feedback Details"	 top="289" >
               <psdi:textinput 	 label="Reported Party:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_type"	 lookup="reportingparty_wo"/>
               <psdi:textinput 	 label="CSO Name:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="cso_name"/>
               <psdi:textinput 	 label="Caller Name:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_nam"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_cntct_num"	 displaytype="PHONE" />
               <psdi:textinput 	 label="IFMS:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ifms"/>
               <psdi:textinput 	 label="Received On:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="rept_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="7"	 label="Additional Info on Caller:"	 mboattribute="rept_rmk"	 mbosetid="rec"	 numcols="50"	 numrows="3"/>
            </psdi:grid>
            <psdi:grid 	 id="grid14"	 border="true"	 colwidths="118,132,163,68"	 form="mainForm"	 height="64"	 left="499"	 title="Follow-up Work"	 top="371" >
               <psdi:textinput 	 label="Originating WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 movetoresultset="rec"	 movetoattribute="wonum"	 mboattribute="origin_wo"	 readonly="true"	 size="15"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Has Follow-up Work"	 mboattribute="has_fw_wo"	 mbosetid="rec"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid15"	 border="true"	 colwidths="139,141,69,132"	 form="mainForm"	 left="499"	 title="Contract Details"	 top="434" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="PHONE"	 lookup="servicecontracts_wo"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="contract.VENDORSCONTRACTNUM"	 displaytype="PHONE"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ass_contractor"	 displaytype="DESCRIPTION"	 readonly="true"	 size="10"/>
               <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Allowable Downtime:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="Allow_Down_Tm"	 readonly="true"/>
               <psdi:textinput 	 label="Person:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ASS_CTRT_NAM"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
            </psdi:grid>
            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="188,62,163,87"	 form="mainForm"	 height="80"	 left="0"	 top="508" >
               <psdi:textarea 	 gridcol="2"	 gridrow="1"	 label="Remarks from Interface(i-tpt):"	 mboattribute="taskid_longdescription"	 mbosetid="rec"	 numcols="50"	 numrows="3"	 readonly="true"/ >

			   <!--psdi:textinput label="Duplicate Msg:"		gridrow="1" gridcol="2" mboattribute="duplicatemsg"		mbosetid="rec"  readonly="true"  size="50" style="font-weight:bold;color:red;text-decoration:blink;border-style:none;background-color:transparent" /-->

            </psdi:grid>
         </psdi:grid>
         
<%if(rec.getString("status").equalsIgnoreCase("CLOSE") || rec.getString("status").equalsIgnoreCase("CAN")){

%>

         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"
         	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editablenodelete"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_cmp_type"	 description="Specific Component Type"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_cmp_poleno"	 description="Pole No."	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="118,127,138,235,170,152,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40" readonly="true"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="118,125,236,126,127,248"	 form="mainForm1"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	  readonly="true"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 readonly="true"/>
					
					<!--psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="Check Duplicate Wo:"	 mboattribute="chkduplicate"	 mbosetid="rec"	 /-->

                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_poleno" readonly="true"/>
                  <psdi:textinput 	 label="Ped No:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum"  lookup="equipment"/>

					<!--psdi:textinput label="Duplicate Msg:"		gridrow="5" gridcol="2" mboattribute="duplicatemsg"		mbosetid="WOTask"  readonly="true"  size="1000" style="font-weight:bold;color:red;text-decoration:blink;border-style:none;background-color:transparent" /-->

                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="1"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
<% } else {%>

         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"
         	 relationship="SHOWTASKS"	 rowsperpage="10"	 tabletype="editable"	 title="Tasks for Work Order {0}"	 titleattributes="wonum" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="wonum"	 description="Task Ref. WO"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_failurecode"	 description="Failure Class"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_problemcode"	 description="Problem Code"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_cmp_type"	 description="Specific Component Type"	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rept_cmp_poleno"	 description="Pole No."	 width="120"/>
               <psdi:columndefinition 	 dataattribute="rmk_mt"	 description="MT Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 form="mainForm1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="118,127,138,235,170,152,20,20"	 form="mainForm1"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 size="40"/>
                  <psdi:textinput 	 label="Fault Detected On:"	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="118,125,236,126,127,248"	 form="mainForm1"	 gridpadding="10"	 title="Reported Fault" >
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_failurecode"	 lookup="failureclass"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="WOTask"	 mboattribute="WO_REPTFAILURE.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="WOTask"	 mboattribute="WO_REPTPROBLEM.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"	 readonly="true"	 size="40"/>
                  <psdi:textinput 	 label="Specific Component Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rept_cmp_type"	 lookup="component_type_wo"/>

				   

                  <psdi:textinput 	 label="Pole No:"	 gridrow="2"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="rept_cmp_poleno"/>
                  <psdi:textinput 	 label="Ped No:"	 gridrow="3"	 gridcol="5"	 mbosetid="WOTask"	 mboattribute="eqnum" lookup="equipment"/>

				  <!--psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Duplicate Wo:"	 mboattribute="chkduplicate"	 mbosetid="WOTask"	 /-->

				  <%if(rec.getString("status").equalsIgnoreCase("WAPPR")){

%>
				<psdi:textinput 		gridrow="5" gridcol="2" mboattribute="duplicatemsg"	 label="Duplicate Wo:"	mbosetid="WOTask"  readonly="true"  size="254" style="font-weight:bold;color:red;text-decoration:blink;border-style:none;background-color:transparent" />
<% } else {%>
		<%} %>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="4"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 defaultfocus="true"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
         
          
               
<%} %>

      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                  end jsp\app\wotrack\main.jsp                                                                                           -->
