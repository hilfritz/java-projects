
<!--                         begin jsp\app\earteqpt\main.jsp.                                    -->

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

<%--                                                                                                                                                   Main App Beans                                                                          --%>

<%--                                                                                                                                                    set, rec, query, bookmarks, tempforkey, & prefs beans                                                                          --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions" orderby="eqnum" apprestrictions="SITEID = 'EA'">
<psdi:appdefault mboattribute="EML_NTFY_USER" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_SYSADM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - EMAS ART Equipment - Equipment</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="140,840"	 form="mainForm"	 height="680"	 left="15"	 vspacing="0" >

            <!--                                Downtime Section                       -->
            <psdi:grid 	 id="grid10"	 border="true"	 colwidths="191,156,50"	 form="mainForm"	 left="583"	 title="Installation Details"	 top="0"	 vspacing="10" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_INSTL.END_DT"	 displaytype="DATETIME"	 readonly="true"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTALLDATE"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 title="DLP End Date"/>
               <psdi:textinput 	 label="Commissioning Date:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Decommissioning Date:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid3"	 border="true"	 colwidths="139,141,125,179"	 form="mainForm"	 height="299"	 left="0"	 title="Equipment Details"	 top="0"	 vspacing="10" >
               <psdi:textinput 	 label="Equipment ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="CARDNUM"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Equipment Description"/>
               <psdi:textinput 	 label="Equipment Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQPT_TYP"	 lookup="equipmentypes"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="3"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Failure Class:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="NAME"	 applink="failure"	 lookup="failureclass"	 menutype="normal"/>
               <psdi:textinput 	 label="MT Code:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="MT_CODE"	 displaytype="DEFAULT"	 lookup="mtcodetype"/>
               <psdi:textinput 	 label="Weightage:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="weightage"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Serial No:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="serialnum"	 displaytype="NAME"/>
               <psdi:textinput 	 label="Priority:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PRIORITY"	 displaytype="CARDNUM"	 lookup="work_priority_eart"/>
               <psdi:textinput 	 label="Asset No:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ASSETNUM"	 displaytype="NAME"/>
               <!--psdi:textinput 	 label="Type of Pole:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="POLE_TYP"	 displaytype="NAME"	 applink="failure"	 lookup="poledescriptions"	 menutype="normal"/-->
			   <psdi:textinput 	 label="Type of Pole:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="POLE_TYP"	 displaytype="NAME"	 	 lookup="poledescriptions"	 menutype="normal"/>
               <psdi:textinput 	 label="Asset Cost:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="NAME"/>
               <psdi:textinput 	 label="Lamp Post No:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LAMP_POST_NUM"	 displaytype="DEFAULT"	 applink="location"/>
			   <psdi:textinput 	 label="VMS Position:"	 gridrow="9"	 gridcol="2"	 mbosetid="rec"	 mboattribute="VMS_POSITION"	 displaytype="DEFAULT"	/>
			    <psdi:checkbox 	 gridcol="4"	 gridrow="8"	 label="In PM Schedule?"	 mboattribute="IS_PM_SCHED"	 mbosetid="rec"/>
				<psdi:textinput 	 label="Telco No:"	 gridrow="10"	 gridcol="2"	 mbosetid="rec"	 mboattribute="TELCO_NO"	 displaytype="DEFAULT"	/>
				<psdi:textinput 	 label="Power Grid Acc No:"	 gridrow="10"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT" 	/>
			   <psdi:textinput 	 label="KM Marking:"	 gridrow="11"	 gridcol="2"	 mbosetid="rec"	 mboattribute="KM_MARKING"	 displaytype="DEFAULT"	/>
			   <psdi:textinput 	 label="Phase:"	 gridrow="11"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PHASE"	 displaytype="DEFAULT"	 />
            </psdi:grid>

            <psdi:grid 	 id="grid3"	 border="true"	 colwidths="162,113,130,180"	 form="mainForm"	 height="113"	 left="0"	 title="Location Information"	 top="298"	 vspacing="10" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 applink="location"	 lookup="locations" required="true"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Location Description"/>
               
               <!--psdi:textinput 	 label="Power Grid Account No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.PUB_ACC_NUM"	 displaytype="DEFAULT"	 readonly="true"/ -->
			   <psdi:textinput 	 label="Corridor ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location.CORRIDOR_ID"	 displaytype="DEFAULT"	readonly="true" />
			   
            </psdi:grid>


            <psdi:grid 	 id="grid9"	 border="true"	 colwidths="191,114,92"	 form="mainForm"	 left="583"	 title="Maintenance Details"	 top="215"	 vspacing="10" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQ_SERV_MAINT.END_DT"	 displaytype="datetime"	 readonly="true"/>

               <%--                                                                                  
                  <psdi:textinput   label="Maintenance Frequency:"  gridrow="6"  gridcol="2"  mbosetid="rec"  mboattribute="EQ_PM.FREQUENCY"  displaytype="DATETIME"  readonly="true"  title="Maintenance Frequency"/>
                  <psdi:textinput   gridrow="6"  gridcol="3"  mbosetid="rec"  mboattribute="EQ_PM.FREQUNIT"  displaytype="DEFAULT"  readonly="true"  title="Frequency Unit"/>
                  <psdi:textinput   label="Last Maintenance Date:"  gridrow="7"  gridcol="2"  mbosetid="rec"  mboattribute="EQ_PM.LASTCOMPDATE"  displaytype="datetime"  title="Last Maint Date"/>
                  <psdi:textinput   label="Next Maintenance Date:"  gridrow="8"  gridcol="2"  mbosetid="rec"  mboattribute="EQ_PM.NEXTDATE"  displaytype="datetime"  title="Next Maint Date"/>
                                                         --%>
            </psdi:grid>
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="136,131,139,178"	 form="mainForm"	 left="0"	 title="Warranty Dates"	 top="390"	 vspacing="10" >
               <psdi:textinput 	 label="Start Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_START_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="WARR_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid11"	 border="true"	 colwidths="192,205"	 form="mainForm"	 height="120"	 left="583"	 title="Data Modified"	 top="340" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="default"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:textarea 	 gridcol="2"	 gridrow="25"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="rec"	 numcols="125"	 numrows="8"/>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--             end jsp\app\earteqpt\main.jsp                             -->
