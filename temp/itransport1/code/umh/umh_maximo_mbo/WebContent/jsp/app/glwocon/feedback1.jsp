
<!--                                           begin jsp\app\wotrack\failrep.jsp.                      -->

<%--                                        
*********************************************************************************************************
Name: failrep.jsp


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
<title>MAXIMO - Work Order Tracking - Failure Reporting</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="failrep.jsp?"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="102,110,300,100,118,100,150"	 form="mainForm"	 vspacing="-10" >
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="wonum"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="Status:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="status"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Notify Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:checkbox 	 gridcol="5"	 gridrow="2"	 label="Is Chargeable?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Downtime:"	 gridrow="1"	 gridcol="7"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
         </psdi:grid>
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="490,490"	 form="mainForm"	 height="105" >
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="160,98,111,111"	 form="mainForm"	 left="10"	 title="Refer to External Parties"	 top="8"	 vspacing="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Is Singtel?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Is Power Grid?"	 mboattribute="hasfollowupwork"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid1"	 border="true"	 colwidths="122,95,183,80"	 form="mainForm"	 left="490"	 title="Location/Equipment"	 top="8"	 vspacing="0" >
               <psdi:textinput 	 label="Location"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="40"	 title="Work Order Description:"/>
               <psdi:textinput 	 label="Equipment"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="40"	 title="Work Order Description:"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:grid 	 id="remarksGrid"	 border="true"	 colwidths="102,110,300,100,368"	 form="mainForm"	 vspacing="10" >
            <psdi:textinput 	 label="Remark:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkdesc"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 size="72"/>
            <psdi:textinput 	 label="Remark Date:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURE.FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="failure.description"	 displaytype="DESCRIPTION"	 readonly="true"	 title="Failure Class Description:"/>
         </psdi:grid>
         <psdi:table	 form="mainForm"	 id="failure_report"	 mbosetid="failurereport"	 parentmbo="rec"	 relationship="FAILUREREPORT"	 rowsperpage="10"	 tabletype="editablenodetails"	 vspacing="20" >
            <psdi:tablebody	 enablefilter="false"	 norowmsg="No codes found." >
               <psdi:columndefinition 	 dataattribute="type"	 description="Type"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Code"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="failurecode.description"	 description="Description"	 sortable="false"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="150"	 form="mainForm" >
               <psdi:button 	 action="listfailurecodes"	 name="listfailurecodes"	 text="Select Failure Codes"/>
            </psdi:grid>
         </psdi:table>
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="490,490"	 form="mainForm"	 height="126"	 vspacing="30" >
            <psdi:grid 	 id="gridx"	 border="true"	 colwidths="105,135"	 form="mainForm"	 left="10"	 top="8" >
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="1"	 text="SMS Entry"/>
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="gridx"	 border="true"	 colwidths="105,135"	 form="mainForm"	 left="250"	 top="8" >
               <psdi:label 	 align="left"	 gridcol="2"	 gridrow="1"	 text="Manual Entry"/>
               <psdi:textinput 	 label="Acknowledged:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Arrived on Site:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Job Completed:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="105,125,115,135"	 form="mainForm"	 left="490"	 title="Engineer Information"	 top="8" >
               <psdi:textinput 	 label="Engineer:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Appointment:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Response Time:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Action Taken:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkdesc"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            </psdi:grid>
         </psdi:grid>
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="490,490"	 form="mainForm"	 height="126"	 vspacing="40" >
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="155,325"	 form="mainForm"	 left="10"	 title="Extension"	 top="8" >
               <psdi:textinput 	 label="Request Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Period (hrs):"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Reason:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkdesc"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            </psdi:grid>
            <psdi:grid 	 id="grid"	 border="true"	 colwidths="155,325"	 form="mainForm"	 left="490"	 title="Verification"	 top="8" >
               <psdi:textinput 	 label="Verified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Verification Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkenterdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Verification Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remarkdesc"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            </psdi:grid>
         </psdi:grid>
         <br>
         <br>
         <br>
         <br>
         <br>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                           end jsp\app\wotrack\failrep.jsp.                      -->
