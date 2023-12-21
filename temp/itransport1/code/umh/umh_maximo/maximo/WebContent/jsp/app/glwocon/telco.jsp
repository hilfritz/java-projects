
<!--                                                             begin jsp\app\wotrack\main.jsp.                                 -->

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

<%--                                                              Result set, Workorder, query, bookmark, userprefs beans                               --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />
<psdi:usembosetbean scope="sacontext" id="WPLabor" parentmbo="rec"   relationship="SHOWPLANLABOR"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="WPTool" parentmbo="rec"   relationship="SHOWPLANTOOL"   classname="psdi.jsp.beans.MboSetBean" />
<psdi:usembosetbean scope="sacontext" id="assignment" parentmbo="rec"   relationship="SHOWASSIGNMENT"   classname="psdi.jsp.beans.MboSetBean"  orderby = "craft"/>

<!--                                                            Bean for children table on Plans and Actuals tab                               -->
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
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 height="318"	 left="15"	 vspacing="-10" >

            <!--                                                            Responsibility Section                              -->

            <!--                                                            Main Work Order Section                              -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="118,122,115,137,116,124,110,138"	 form="mainForm"	 top="0" >
               <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 readonly="true"	 size="12"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Description"/>
               <psdi:textinput 	 label="Telco Status"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_status"	 lookup="telco_status_wo"	 menutype="NORMAL"/>
               <psdi:textinput 	 label="Detected Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="faildate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Refer Date:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_refer_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Exp. Comp. Date:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="TELCO_EXP_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Clearance Date:"	 gridrow="3"	 gridcol="8"	 mbosetid="rec"	 mboattribute="telco_clear_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Computer Junction Shut Down On:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMPJNC_SHT_DWN_TM"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Computer Junction Boot Up On:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="COMPJNC_BOOT_UP_TM"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Location:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 applink="location"	 lookup="locations"	 menutype="eqloc"/>
               <psdi:textinput 	 gridrow="6"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 size="40"	 title="Location Description"/>
               <psdi:textinput 	 label="ITSC Officer:"	 gridrow="6"	 gridcol="6"	 mbosetid="rec"	 mboattribute="telco_lta_officer"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Lease Line:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.LEASE_LINE_NUM"	 displaytype="PHONE"	 size="10"/>
               <psdi:textinput 	 label="Docket:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="telco_docket"	 displaytype="PHONE"	 size="10"/>
               <psdi:textinput 	 label="Telco Officer:"	 gridrow="7"	 gridcol="6"	 mbosetid="rec"	 mboattribute="telco_officer"	 displaytype="PHONE"/>
            </psdi:grid>

            <!--                                                            job Details Section                              -->

            <!--                                                            Problem Section                              -->

            <!--                                                            Follow-up Work Section                              -->

            <!--                                                            Modified Section                              -->

            <!--                                                            Scheduling Information Section                              -->
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="118,127,135,600"	 form="mainForm"	 height="128"	 left="0"	 title="Action"	 top="176" >
               <psdi:textinput 	 label="Action Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="telco_action_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:label 	 align="right"	 gridcol="1"	 gridrow="2"	 text="Action Taken:"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 mboattribute="telco_officer_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="4"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:table	 form="mainForm1"	 id="joint_test_table"	 mbosetid="joint_test"	 parentmbo="rec"	 relationship="wo_joint_test"	 tabletype="editable"	 title="Joint Test for Work Order {0}"	 titleattributes="wonum" >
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
                  <psdi:textinput 	 label="Joint Test Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="jt_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Joint Test Status"	 gridrow="2"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="jt_status"	 lookup="telco_jt_status_wo"	 menutype="NORMAL"/>
                  <psdi:textinput 	 label="Contractor Name:"	 gridrow="3"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="cntrt_nam"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Contractor Informed On:"	 gridrow="3"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="cntrt_info_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contractor Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="cntrt_phone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Telco Officer Name:"	 gridrow="5"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="telco_nam"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Telco Informed On:"	 gridrow="5"	 gridcol="4"	 mbosetid="joint_test"	 mboattribute="telco_info_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Telco Officer Phone:"	 gridrow="6"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="telco_phone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Arranged By:"	 gridrow="7"	 gridcol="2"	 mbosetid="joint_test"	 mboattribute="arr_by"	 displaytype="PHONE"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Reason:"	 mboattribute="jt_id_longdescription"	 mbosetid="joint_test"	 numcols="55"	 numrows="4"/>
                  <psdi:textarea 	 gridcol="4"	 gridrow="8"	 label="Action Taken:"	 mboattribute="wonum_longdescription"	 mbosetid="joint_test"	 numcols="55"	 numrows="4"/>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm1"	 top="1" >
                  <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                  <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                            end jsp\app\wotrack\main.jsp                                -->
