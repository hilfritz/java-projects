
<!--         begin jsp\app\tsceqpt\main.jsp.                                   -->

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

<%--                                                                                                                                                                                                                           Main App Beans                                                                                                              --%>

<%--                                                                                                                                                                                                                            set, rec, query, bookmarks, tempforkey, & prefs beans                                                                                                              --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" orderby="eqnum"  apprestrictions="SITEID = 'ITPT'">
<psdi:appdefault mboattribute="EML_NTFY_USER" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_SYSADM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - I-Transport Equipment - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 height="490"	 left="17"	 vspacing="-10" >

            <!--                            Main Equipment Section                   -->
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="185,795"	 form="mainForm"	 height="460"	 left="0"	 vspacing="10" >

               <!--                       Downtime Section                       -->
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="139,118,69,259"	 form="mainForm"	 height="250"	 left="-1"	 title="Equipment Details"	 top="0"	 vspacing="10" >
                  <psdi:textinput 	 label="Equipment ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQPT_TYP"	 lookup="equipmentypes"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"/>
                  <psdi:textinput 	 label="Equipment Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqcode"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="NAME"	 applink="failure"	 lookup="failureclass"	 menutype="NORMAL"/>
                  <psdi:textinput 	 label="Priority:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PRIORITY"	 displaytype="CARDNUM"	 lookup="tscanpriorities"/>
                  <psdi:textinput 	 label="Asset No:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASSETNUM"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Asset Cost:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="NAME"/>
                  <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="rec"	 numcols="70"	 numrows="2"/>
               </psdi:grid>
               <psdi:grid 	 id="grid10"	 border="true"	 colwidths="187,163,48"	 form="mainForm"	 left="583"	 title="Installation Details"	 top="0"	 vspacing="10" >
                  <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.END_DT"	 displaytype="DATETIME"	 readonly="true"/>
                  <psdi:textinput 	 label="Installation Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTALLDATE"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="DLP End Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="DLP End Date"/>
                  <psdi:textinput 	 label="Commissioning Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="140,118,145,182"	 form="mainForm"	 height="108"	 left="-1"	 title="Location Information"	 top="233"	 vspacing="10" >
                  <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 applink="location"	 lookup="locations"	 size="20" required="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Location Description"/>
               </psdi:grid>
               <psdi:grid 	 id="grid9"	 border="true"	 colwidths="189,114,95"	 form="mainForm"	 left="583"	 title="Maintenance Details"	 top="213"	 vspacing="10" >
                  <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.END_DT"	 displaytype="datetime"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="139,158,106,182"	 form="mainForm"	 left="-1"	 title="Warranty Dates"	 top="340"	 vspacing="10" >
                  <psdi:textinput 	 label="Start Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_START_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid11"	 border="true"	 colwidths="189,209"	 form="mainForm"	 height="120"	 left="583"	 title="Data Modified"	 top="340" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="default"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
               </psdi:grid>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--            end jsp\app\tsceqpt\main.jsp                          -->
