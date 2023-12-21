
<!--                 begin jsp\app\wotrack\qbe.jsp.         -->

<%--                
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a work order.  It is the main page of the work order tracking search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
        --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="552"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="165,183,231,182,169"	 form="mainForm" >
            <psdi:textinput 	 label="Work Order:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="wonum"	 query="true"	 size="12"/>
            <psdi:textinput 	 label="Status:"	 gridrow="1"	 gridcol="5"	 mbosetid="set"	 mboattribute="status"	 lookup="valuelist"	 query="true"/>
            <psdi:textinput 	 label="WO Remarks:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 query="true"	 title="Work Order Description:"/>
            <psdi:textinput 	 label="History:"	 gridrow="2"	 gridcol="5"	 mbosetid="set"	 mboattribute="historyflag"	 displaytype="YORN"	 query="true"/>
            <psdi:textinput 	 label="WO Priority:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="wopriority"	 query="true"/>
            <psdi:textinput 	 label="Is Task:"	 gridrow="3"	 gridcol="5"	 mbosetid="set"	 mboattribute="istask"	 displaytype="YORN"	 query="true"/>
            <psdi:textinput 	 label="Parent Work Order:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="parent"	 lookup="workorder"	 query="true"/>
            <psdi:textinput 	 label="Has Follow-up Work:"	 gridrow="4"	 gridcol="5"	 mbosetid="set"	 mboattribute="has_fw_wo"	 displaytype="YORN"	 query="true"/>
            <psdi:textinput 	 label="Originating Work Order:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 mboattribute="origin_wo"	 lookup="workorder"	 query="true"/>
            <psdi:textinput 	 label="Created By:"	 gridrow="5"	 gridcol="5"	 mbosetid="set"	 mboattribute="reportedby"	 applink="labor"	 lookup="laboronly"	 menutype="normal"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid4"	 border="true"	 colwidths="165,110,200,105,180,170"	 form="mainForm" >
            <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="loc_division"	 query="true"/>
            <psdi:textinput 	 label="Reported Failure Class:"	 gridrow="1"	 gridcol="6"	 mbosetid="set"	 applinkreturn="failurecode"	 mboattribute="rept_failurecode"	 query="true"/>
            <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="loc_region"	 query="true"/>
            <psdi:textinput 	 label="Reported Problem Code:"	 gridrow="2"	 gridcol="6"	 mbosetid="set"	 mboattribute="rept_problemcode"	 query="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="intersec_num"	 query="true"/>
            <psdi:textinput 	 label="Actual Failure Class:"	 gridrow="3"	 gridcol="6"	 mbosetid="set"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 query="true"/>
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="location"	 query="true"/>
            <psdi:textinput 	 gridrow="4"	 gridcol="3"	 mbosetid="set"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 query="true"	 title="Location Description:"/>
            <psdi:textinput 	 label="Actual Problem Code:"	 gridrow="4"	 gridcol="6"	 mbosetid="set"	 mboattribute="problemcode"	 query="true"/>
            <psdi:textinput 	 label="Equipment:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 mboattribute="eqnum"	 query="true"/>
            <psdi:textinput 	 gridrow="5"	 gridcol="3"	 mbosetid="set"	 mboattribute="equipment.description"	 displaytype="DESCRIPTION"	 query="true"	 title="Equipment Description:"/>
            <psdi:textinput 	 label="Cause Code:"	 gridrow="5"	 gridcol="6"	 mbosetid="set"	 mboattribute="tsk_causecode"	 query="true"/>
            <psdi:textinput 	 label="Location Type:"	 gridrow="6"	 gridcol="2"	 mbosetid="set"	 mboattribute="loc_typ"	 query="true"/>
            <psdi:textinput 	 label="Remedy Code:"	 gridrow="6"	 gridcol="6"	 mbosetid="set"	 mboattribute="tsk_remedycode"	 query="true"/>
            <psdi:textinput 	 label="Contract No:"	 gridrow="7"	 gridcol="2"	 mbosetid="set"	 mboattribute="contract"	 query="true"/>
            <psdi:textinput 	 label="Contractor:"	 gridrow="7"	 gridcol="6"	 mbosetid="set"	 mboattribute="ass_contractor"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid5"	 border="true"	 colwidths="165,120,20,120,165,100,40,200"	 form="mainForm" >
            <psdi:label 	 adjleft="-10"	 align="center"	 gridcol="2"	 gridrow="1"	 style="bold"	 text="From"/>
            <psdi:label 	 adjleft="-10"	 align="center"	 gridcol="4"	 gridrow="1"	 style="bold"	 text="To"/>
            <psdi:label 	 align="center"	 gridcol="6"	 gridrow="1"	 style="bold"	 text="From"/>
            <psdi:label 	 adjleft="-10"	 align="center"	 gridcol="8"	 gridrow="1"	 style="bold"	 text="To"/>
            <psdi:textinput 	 label="Created On:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Reported Date:"/>
            <psdi:textinput 	 gridrow="2"	 gridcol="4"	 mbosetid="set"	 mboattribute="reportdate"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Reported Date:"/>
            <psdi:textinput 	 label="Acknowledged On:"	 gridrow="2"	 gridcol="6"	 mbosetid="set"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Target Completion:"/>
            <psdi:textinput 	 label=" "	 gridrow="2"	 gridcol="8"	 mbosetid="set"	 mboattribute="man_ack_tm"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Target Completion:"/>
            <psdi:textinput 	 label="Fault Detected On:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Target Start:"/>
            <psdi:textinput 	 label=" "	 gridrow="3"	 gridcol="4"	 mbosetid="set"	 mboattribute="fault_detect_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Target Start:"/>
            <psdi:textinput 	 label="Arrived On Site On:"	 gridrow="3"	 gridcol="6"	 mbosetid="set"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Target Completion:"/>
            <psdi:textinput 	 label=" "	 gridrow="3"	 gridcol="8"	 mbosetid="set"	 mboattribute="man_inprg_tm"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Target Completion:"/>
            <psdi:textinput 	 label="Notify Date/Time"	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Scheduled Start:"/>
            <psdi:textinput 	 label=" "	 gridrow="4"	 gridcol="4"	 mbosetid="set"	 mboattribute="notify_dt"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Scheduled Start:"/>
            <psdi:textinput 	 label="Job Completed On:"	 gridrow="4"	 gridcol="6"	 mbosetid="set"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend=">="	 query="true"	 title="From Target Completion:"/>
            <psdi:textinput 	 label=" "	 gridrow="4"	 gridcol="8"	 mbosetid="set"	 mboattribute="man_jobdone_tm"	 displaytype="DATETIME"	 lookup="datelookup"	 prepend="<="	 query="true"	 title="To Target Completion:"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>

   <!--                 end jsp\app\wotrack\qbe.jsp.         -->
