
<!--                                                                                                                                                                                                                                   begin jsp\app\wotrack\feedback.jsp.                                                                                                                  -->

<%--                                                                                                                                                                                                                                
*********************************************************************************************************
Name: feedback.jsp  


Failure Reporting tab on Work Orders.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                                                                                                                 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.sql.*,psdi.server.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*  , psdi.app.workorder.*"%>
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

<psdi:handlerequest classname="ste.tls.jsp.common.STENavbarHandler" />
<%
   MXServer mxServer =  MXServer.getMXServer();
   MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
   String usrName = msBean.getMXSession().getUserInfo().getUserName();
   String SID = mxServer.getConfig().getProperty("mxe.db.url");
   String maximoPassword = mxServer.getConfig().getProperty("mxe.db.password");
   String maximoUserName = mxServer.getConfig().getProperty("mxe.db.user");
   String isContractor = "N";
   
   try {
      DriverManager.registerDriver(new oracle.jdbc.driver.OracleDriver());
      java.sql.Connection con = null;
      ResultSet rs = null;
      Statement stmt = null; 
   
      con = DriverManager.getConnection(SID, maximoUserName, maximoPassword);
      stmt = con.createStatement();
   
      //  Labor Check
      rs = stmt.executeQuery("select is_contractor from labor where laborcode in (select distinct laborcode from maxusergroups where usrname = '"+usrName+"')");
       
      if(rs.next()){
          isContractor = rs.getString("is_contractor");    
      }
  
      rs.close();
      rs = null;
   
      if(con != null)
        con.close();
   
      con=null;
    }    
    catch(Exception e){
        System.out.println(e.toString());
    }
%>
<html>
   <head>
<title>MAXIMO - Work Order Tracking - Feedback</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="feedback.jsp?"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="153,119,116,183,408"	 form="mainForm"	 title="Location Details"	 vspacing="-10" >
            <psdi:textinput 	 label="Region:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="intersec_num"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DEFAULT"	 readonly="true"	 size="70"/>
         </psdi:grid>
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="269,180,20,292,167,51"	 form="mainForm"	 title="Work Order Details" >

            <!--                                                                                                                                                                                                                                   Row One                                                                                                                  -->
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"	 readonly="true"	 size="15"/>
            <psdi:textinput 	 label="Status:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"	 readonly="true"/>
            <psdi:textinput 	 label="Faulty Detector Loops Status:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DEFAULT"	 readonly="true"	 size="70"/>
            <psdi:textinput 	 label="Notify Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 readonly="true"/>
            
            
      <%if(rec.getString("origin_wo")==""){
      
      %>
            <psdi:textinput 	 label="Target End Date/Time:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targcompdate"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:textinput 	 label="Contractor's Report Submission Deadline:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="targ_rept_fdbck_dt"	 displaytype="DATETIME"	 readonly="true"/>
 
      <% } else{ %>
      		<psdi:textinput 	 label="Loops Reinstatement Date:"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="REINST_DT"	 displaytype="DATE"	 lookup="datelookup"/>
           
           
           <psdi:textinput 	 label="Job Completed:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 readonly="true"/>
         
           
           <%}%>
            
         </psdi:grid>



<%if(rec.getString("origin_wo")==""){

%>
         <!--                                                                                                                                                                                                                                                    -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="475,505"	 form="mainForm"	 height="144"	 vspacing="20" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="104,136,115,110"	 form="mainForm"	 height="125"	 left="10"	 title="Engineer's Action"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Engineer:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="engineer"	 displaytype="DEFAULT"	 required="false"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eng_phone"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eng_appt"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Action Taken:"	 mboattribute="RMK_ACT_CT"	 mbosetid="rec"	 numcols="60"	 numrows="2"/>
			   <!--psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Action Taken:"	 mboattribute="remarkdesc_longdescription"	 mbosetid="rec"	 numcols="60"	 numrows="2"/-->
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="240,250"	 form="mainForm"	 left="481"	 title="Manual Response"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
         </psdi:grid>
         
         
<%}%>
         <psdi:table	 form="mainForm1"	 id="task_table"	 mbosetid="WOTask"	 orderby="wosequence"	 parentmbo="rec"	 relationship="SHOWTASKS"	 rowsperpage="6"	 tabletype="editablenodelete"	 title="Faulty Detector Loops Details for Work Order {0}"	 titleattributes="wonum"	 vspacing="40" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No tasks found." >
               <psdi:columndefinition 	 dataattribute="rectify_status"	 description="Rectified/Repaired"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Loops No"	 />
               <psdi:columndefinition 	 dataattribute="equipment.func"	 description="Function"	 />
               <psdi:columndefinition 	 dataattribute="problemcode"	 description="Problem Code"	 />
               <psdi:columndefinition 	 dataattribute="tsk_causecode"	 description="Cause Code"	/>
               <psdi:columndefinition 	 dataattribute="tsk_remedycode"	 description="Remedy Code"	/>
               
      <%if(rec.getString("origin_wo")!=""){
      
      %>
               <psdi:columndefinition 	 dataattribute="REINST_DT"	 description="Reinstatement Date"/>
      <% } %>
      
               <psdi:columndefinition 	 dataattribute="rmk_ct"	 description="CT Remarks"	 />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="2"	 form="mainForm" >
               <% if("N".equalsIgnoreCase(isContractor)) { %>
               <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
               <% } %>
               <psdi:button 	 name="copytoalltask"	 text="Copy to All"	 tooltip="from 1st Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid30"	 border="true"	 colwidths="124,102,150,316,288"	 form="mainForm"	 gridpadding="10"	 title="Task Information" >
                  <psdi:textinput 	 label="Task Ref. WO:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 movetoattribute="wonum"	 mboattribute="wonum"	 readonly="true"	 size="15"/>
                  <psdi:textinput 	 label="Task WO Remarks:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                  <psdi:textinput 	 label="Loops No:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="eqnum"	 required="true"/>
                  <psdi:textinput 	 label="MT Remarks:"	 gridrow="2"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="rmk_mt"	 displaytype="DESCRIPTION"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid31"	 border="true"	 colwidths="124,134,118,105,143,25,175,156"	 form="mainForm"	 gridpadding="10"	 title="Actual Feedback Details" >
                  <psdi:textinput 	 label="Problem Code:"	 gridrow="1"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="problemcode"	 lookup="problemcode"/>
                  <psdi:textinput 	 label="Cause Code:"	 gridrow="1"	 gridcol="4"	 mbosetid="WOTask"	 mboattribute="tsk_causecode"	 lookup="causecode_wo"/>
                  <psdi:checkbox 	 gridcol="6"	 gridrow="1"	 label="Rectified/Repaired"	 mboattribute="rectify_status"	 mbosetid="WOTask"/>
                  <psdi:textinput 	 label="Remedy Code:"	 gridrow="1"	 gridcol="8"	 mbosetid="WOTask"	 mboattribute="tsk_remedycode"	 lookup="remedycode_wo"/>
                  <psdi:textinput 	 label="CT Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="WOTask"	 mboattribute="rmk_ct"	 displaytype="DESCRIPTION"	 defaultfocus="true"/>
                 
              
      <%if(rec.getString("origin_wo")!=""){
      
      %> <psdi:textinput 	 label="Loops Reinstatement Date:"	 gridrow="2"	 gridcol="8"	 mbosetid="WOTask"	 mboattribute="REINST_DT"	 displaytype="DATE"	 lookup="datelookup"/>
              
      <% } %>
               </psdi:grid>
               <psdi:grid 	 id="TblButtons4"	 buttons="3"	 form="mainForm"	 top="1" >
                  <% if("N".equalsIgnoreCase(isContractor)) { %>
                  <psdi:tablebutton 	 buttontype="new"	 text="New Fault"/>
                  <% } %>
                  <psdi:tablebutton 	 buttontype="close"	 default="true"	 text="Done"/>
                  <psdi:button 	 name="copytoalltask"	 text="Copy to All"/>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
         
<%if(rec.getString("origin_wo")==""){

%>
         <psdi:grid 	 id="grid28"	 border="true"	 colwidths="106,126,206,543"	 form="mainForm"	 height="140"	 title="Request for Extension"	 vspacing="50" >
            <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eot_req_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Actual Completion Date:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EOT_ACT_COMP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Proposed Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EOT_PROP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:label 	 gridcol="1"	 gridrow="3"	 text="Reason"/>
            <psdi:textarea 	 gridcol="2"	 gridrow="3"	 mboattribute="eot_req_dt_longdescription"	 mbosetid="rec"	 numcols="165"	 numrows="3"/>
         </psdi:grid>

<% } %>
         <!--                                                                                                                                                                                                   trying to be misunderstood but it doesn't do me any good !                                                                                                 -->
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                                                                                                                                                                                   end jsp\app\wotrack\feedback.jsp.                                                                                                                  -->
