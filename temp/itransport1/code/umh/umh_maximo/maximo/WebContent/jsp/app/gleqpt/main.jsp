
<!--                                                                   begin jsp\app\gleqpt\main.jsp.                                    -->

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

<%--                                                                   Main App Beans                                  --%>

<%--                                                                    set, rec, query, bookmarks, tempforkey, & prefs beans                                  --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" orderby="eqnum" apprestrictions="SITEID = 'GLIDE'">
<psdi:appdefault mboattribute="EML_NTFY_USER" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_SYSADM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - GLIDE Equipment - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
     
String checkingString;  

MboSetRemote mbosetremote;
MboRemote mboremote;

       
       
%>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 height="690"	 left="15"	 vspacing="-10" >

            <!--                                                                    Main Equipment Section                                  -->
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="137,843"	 form="mainForm"	 height="690"	 left="0"	 title="Equipment Details"	 top="0"	 vspacing="10" >

               <!--                                                                   Downtime Section                                 -->
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="138,131,178,138"	 form="mainForm"	 height="177"	 top="48"	 vspacing="10" >
                  <psdi:textinput 	 label="Equipment:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 applink="location"	 lookup="locations" required="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Location Description"/>
                  <psdi:textinput 	 label="Quantity:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_QTY"	 displaytype="DEFAULT"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="3"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"/>
                  <psdi:textinput 	 label="Model No:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MODELNUM"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Warranty Start Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="WARR_START_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Equipment Type:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQPT_TYP"	 lookup="equipmentypes"/>
                  <psdi:textinput 	 label="Warranty End Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="WARR_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid4"	 border="true"	 colwidths="186,210"	 form="mainForm"	 left="584"	 top="48"	 vspacing="21" >
                  <psdi:textinput 	 label="Priority:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="priority"	 displaytype="CARDNUM"	 lookup="work_priority"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="NAME"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
                  <psdi:textinput 	 label="Asset No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="assetnum"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Asset Cost:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Serial No:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="serialnum"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Brand Name:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="BRND_NAM"	 displaytype="NAME"/>
               </psdi:grid>
               <psdi:grid 	 id="grid10"	 border="true"	 colwidths="135,162,149,139"	 form="mainForm"	 height="230"	 left="0"	 title="Installation Information"	 top="199"	 vspacing="10" >
                  <psdi:textinput 	 label="Installation Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTALLDATE"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract Start Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
                  <%-- <psdi:textinput 	 label="DLP Start Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
                  	--%>
                  <psdi:textinput 	 label="DLP End Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	/>
                  <psdi:textinput 	 label="Commissioning Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid9"	 border="true"	 colwidths="189,114,93"	 form="mainForm"	 left="584"	 title="Maintenance Information"	 top="199"	 vspacing="10" >
                  <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract Start Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.STR_DT"	 displaytype="datetime"	 readonly="true"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.END_DT"	 displaytype="datetime"	 readonly="true"/>
                  <%--  
                  <psdi:textinput 	 label="Maintenance Frequency:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_PM.FREQUENCY"	 displaytype="DATETIME"	 readonly="true"	 title="Maintenance Frequency"/>
                  <psdi:textinput 	 gridrow="6"	 gridcol="3"	 mbosetid="rec"	 mboattribute="EQ_PM.FREQUNIT"	 displaytype="DEFAULT"	 readonly="true"	 title="Frequency Unit"/>
                  <psdi:textinput 	 label="Last Maintenance Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_PM.LASTCOMPDATE"	 displaytype="datetime"	 title="Last Maint Date"/>
                  <psdi:textinput 	 label="Next Maintenance Date:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_PM.NEXTDATE"	 displaytype="datetime"	 title="Next Maint Date"/>
               		--%>
               </psdi:grid>
               <psdi:grid 	 id="grid11"	 border="true"	 colwidths="189,207"	 form="mainForm"	 height="120"	 left="584"	 title="Data Modified"	 top="428" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="default"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="136,210,100,139"	 form="mainForm"	 left="0"	 title="Replacement Details"	 top="428"	 vspacing="10" >
                  <psdi:textinput 	 label="Replacement Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="REPLACE_DT"	 displaytype="datetime"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Replacement Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="REPLACE_TYPE"	 displaytype="CARDNUM"/>
                  <psdi:textinput 	 label="Replacement Cost:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="REPLACECOST"	 displaytype="CARDNUM"/>
               </psdi:grid>
               <psdi:textarea 	 gridcol="2"	 gridrow="25"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="rec"	 numcols="125"	 numrows="8"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                  end jsp\app\gleqpt\main.jsp                                   -->
