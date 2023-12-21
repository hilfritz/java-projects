
<!--                 begin jsp\app\sgteqpt\main.jsp.                                                                                                    -->

<%--                                                                                                                                                                                                  
*********************************************************************************************************
Name: main.jsp

Equipment Main Form.
This page is used to create a new piece of equipment, view an existing equipment, and edit also to edit an equipment.

Copyright 2000 MRO.com, Inc.
*********************************************************************************************************
                                                                                                 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.equipmnt.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                                                                                                                                                                   Main App Beans                                                                                                  --%>

<%--                                                                                                                                                                                                    set, rec, query, bookmarks, tempforkey, & prefs beans                                                                                                  --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" orderby="eqnum" apprestrictions="SITEID = 'SGT'">
<psdi:appdefault mboattribute="EML_NTFY_USER" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_SYSADM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - SGT Equipment - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 height="800"	 left="15"	 vspacing="-10" >

            <!--                                                    Main Equipment Section                      -->
            <psdi:grid 	 id="grid2"	 border="false"	 colwidths="185,795"	 form="mainForm"	 height="750"	 left="0"	 vspacing="10" >

               <!--                           Downtime Section                                              -->
               <%-- Adjust Grid - After remove Telco Number,PUB Number,NPark Number,Power Grid Number - Start --%>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="139,142,122,182"	 form="mainForm"	 height="215"	 left="1"	 title="Equipment Details"	 top="0"	 vspacing="10" >
               <%-- Adjust Grid - After remove Telco Number,PUB Number,NPark Number,Power Grid Number - End --%>
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="CARDNUM"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQPT_TYP"	 lookup="equipmentypes"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"/>
                  <psdi:textinput 	 label="Equipment Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqcode"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="MT Code:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="MT_CODE"	 displaytype="DEFAULT"	 lookup="mtcodetype"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="NAME"	 applink="failure"	 lookup="failureclass"	 menutype="NORMAL"/>
                  <psdi:textinput 	 label="Subsystem:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SUBSYSTEM"	 displaytype="DEFAULT"	 lookup="subsystem"/>
                  <psdi:textinput 	 label="Serial No:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="serialnum"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Priority:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PRIORITY"	 displaytype="CARDNUM"	 lookup="work_priority_sgt"/>
                  <psdi:textinput 	 label="Asset Cost:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="NAME"/>
               	  <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="In PM Schedule?"	 mboattribute="IS_PM_SCHED"	 mbosetid="rec"/>
		          <psdi:textinput 	 label="Subcontractor:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SUBCONTRACTOR"	 displaytype="NAME"/>
		          <%--To remove Telco Number,PUB Number,NPark Number and Power Grid Number - Start --%>
		          <%-- <psdi:textinput 	 label="Telco Number:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="TELCO_NO"	 displaytype="NAME"/>
		          <psdi:textinput 	 label="PUB Number:"	 gridrow="8"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PUBNUM"	 displaytype="NAME"/>
		          <psdi:textinput 	 label="NPark Number:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="NPARKNUMBER"	 displaytype="NAME"/>
		          <psdi:textinput 	 label="Power Grid Number:"	 gridrow="9"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PUB_ACC_NUM"	 displaytype="NAME"/> --%>
		          <%--To remove Telco Number,PUB Number,NPark Number and Power Grid Number - End --%>
               </psdi:grid>
               <psdi:grid 	 id="grid10"	 border="true"	 colwidths="187,159,54"	 form="mainForm"	 left="583"	 title="Installation Details"	 top="0"	 vspacing="10" >
                  <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.END_DT"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="Installation Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTALLDATE"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="DLP End Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="DLP End Date"/>
                  <psdi:textinput 	 label="Commissioning Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <%-- Adjust Grid - After remove Telco Number,PUB Number,NPark Number,Power Grid Number - Start --%>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="140,138,125,180"	 form="mainForm"	 height="142"	 left="1"	 title="Location Information"	 top="215"	 vspacing="10" >
               <%-- Adjust Grid - After remove Telco Number,PUB Number,NPark Number,Power Grid Number - End --%>
                  <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 applink="location"	 lookup="locations" required="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Location Description"/>
                  <psdi:textinput 	 label="Location Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.loc_typ"	 displaytype="CARDNUM"	 readonly="true"/>
                  <%--To Add Word Tunnel before Meter Marking - Start --%>
                  <psdi:textinput 	 label="Tunnel Meter Marking:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="KM_MARKING"	 displaytype="NAME"/>
                  <%--To Add Word Tunnel before Meter Marking - End --%>
               </psdi:grid>
               <psdi:grid 	 id="grid9"	 border="true"	 colwidths="189,114,97"	 form="mainForm"	 left="583"	 title="Maintenance Details"	 top="214"	 vspacing="10" >
                  <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.END_DT"	 displaytype="datetime"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="140,157,106,182"	 form="mainForm"	 left="1"	 title="Warranty Dates"	 top="340"	 vspacing="10" >
                  <psdi:textinput 	 label="Start Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_START_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid11"	 border="true"	 colwidths="189,211"	 form="mainForm"	 height="120"	 left="583"	 title="Data Modified"	 top="340" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="default"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               </psdi:grid>
               <psdi:textarea 	 gridcol="2"	 gridrow="22"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="rec"	 numcols="125"	 numrows="8"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="28"	 label="Details (from Short Tunnel System):"	 mboattribute="loc_desc"	 mbosetid="rec"	 numcols="125"	 numrows="8"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                   end jsp\app\sgteqpt\main.jsp                                                                                                   -->
