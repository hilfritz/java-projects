
<!--                                         begin jsp\app\tsteqpt\main.jsp.                       -->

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

<%--                                         Main App Beans                     --%>

<%--                                          set, rec, query, bookmarks, tempforkey, & prefs beans                     --%>
<psdi:standardappsets mboname="EQUIPMENT" actionclass="psdi.jsp.app.equipmnt.Actions"  orderby="eqnum" >
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_USER" defaultvalue="N"/>
<psdi:appdefault mboattribute="EML_NTFY_SYSADM" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Equipment - Equipment</title>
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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 height="357"	 left="15"	 vspacing="-10" >

            <!--                                          Main Equipment Section                     -->
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="180,800"	 form="mainForm"	 height="347"	 left="0"	 title="Equipment Details"	 top="0" >
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="130,111,278,84"	 form="mainForm"	 top="48" >
                  <psdi:textinput 	 label="Equipment:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="eqnum"	 displaytype="DEFAULT"	 title="Equipment"/>
                  <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 applink="location"	 lookup="tlslocations"	 required="true"/>
                  <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="location.description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 lookup="longdesc"	 readonly="true"	 title="Location Description"/>
                  <psdi:textinput 	 label="Function:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="func"	 displaytype="DEFAULT"	 lookup="funclists"/>
                  <psdi:textinput 	 label="Monitoring Level:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="mon_lvl"	 displaytype="DEFAULT"	 lookup="monlevels"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"	 title="Disabled?"/>
               </psdi:grid>
               <psdi:grid 	 id="grid4"	 border="true"	 colwidths="139,192,47"	 form="mainForm"	 left="602"	 top="48" >
                  <psdi:textinput 	 label="Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EQPT_TYP"	 displaytype="NAME"	 lookup="equipmentypes"/>
                  <psdi:textinput 	 label="Failure Class:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 applinkquery="FAILURELIST.failurelist"	 applinkkey="failurelist"	 applinkreturn="failurecode"	 mboattribute="failurecode"	 displaytype="NAME"	 applink="failure"	 lookup="failureclass"	 menutype="normal"	 title="Failure Class"/>
                  <psdi:textinput 	 label="Asset:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="assetnum"	 displaytype="NAME"	 title="Asset"/>
                  <psdi:textinput 	 label="Asset Cost:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="NAME"	 title="Asset Cost"/>
                  <psdi:textinput 	 label="Serial No:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="serialnum"	 displaytype="NAME"	 title="Serial #"/>
               </psdi:grid>

               <%--                                         Main App Beans                   
               <psdi:grid   id="grid9"  border="true"  colwidths="180,86,113"  form="mainForm"  left="601"  title="Maintenance Information"  top="196"  vspacing="10" >
                  <psdi:textinput   label="Maintenance Contract:"  gridrow="1"  gridcol="2"  mbosetid="rec"  mboattribute="MAINT_CTRT"  displaytype="NAME"  lookup="servicecontracts"  title="Maintenance Contractor"/>
                  <psdi:textinput   label="Maintenance Frequency:"  gridrow="3"  gridcol="2"  mbosetid="rec"  mboattribute="EQ_PM.FREQUENCY"  displaytype="DEFAULT"  readonly="true"  title="Maintenance Frequency"/>
                  <psdi:textinput   gridrow="3"  gridcol="3"  mbosetid="rec"  mboattribute="EQ_PM.FREQUNIT"  displaytype="DEFAULT"  readonly="true"  title="Frequency Unit"/>
                  <psdi:textinput   label="Last Maint Date:"  gridrow="4"  gridcol="2"  mbosetid="rec"  mboattribute="EQ_PM.LASTCOMPDATE"  displaytype="date"  lookup="datelookup"  size="10"  title="Last Maint Date"/>
                  <psdi:textinput   label="Next Maint Date:"  gridrow="5"  gridcol="2"  mbosetid="rec"  mboattribute="EQ_PM.NEXTDATE"  displaytype="date"  lookup="datelookup"  size="10"  title="Next Maint Date"/>
               

               
               
               </psdi:grid>
               <psdi:grid   id="grid10"  border="true"  colwidths="156,119,152,113,63"  form="mainForm"  height="147"  left="0"  title="Installation Information"  top="196"  vspacing="10" >
                  <psdi:textinput   label="Installation Contract:"  gridrow="1"  gridcol="2"  mbosetid="rec"  mboattribute="INSTL_CTRT"  displaytype="NAME"  lookup="servicecontracts"  title="Installation Contractor"/>
                  <psdi:textinput   label="Installation Date:"  gridrow="3"  gridcol="2"  mbosetid="rec"  mboattribute="INSTALLDATE"  displaytype="date"  lookup="datelookup"  size="10"  title="Installation Date"/>
                  <psdi:textinput   label="Decommissioning Date:"  gridrow="3"  gridcol="4"  mbosetid="rec"  mboattribute="DECOMM_DT"  displaytype="date"  lookup="datelookup"  size="10"  title="Decommissioning Date"/>
                  <psdi:textinput   label="Commissioning Date:"  gridrow="4"  gridcol="2"  mbosetid="rec"  mboattribute="COMM_DT"  displaytype="date"  lookup="datelookup"  size="10"  title="Commissioning Date"/>
               
               
               
               
               
               
               
               
               </psdi:grid>
  --%>

               <!--                                         Downtime Section                    -->
               <psdi:grid 	 id="grid11"	 border="true"	 colwidths="179,199"	 form="mainForm"	 height="120"	 left="602"	 title="Data Modified"	 top="180"	 vspacing="10" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="default"	 readonly="true"	 title="Modified By"/>
                  <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"	 title="Modified Date"/>
               </psdi:grid>
               <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="rec"	 numcols="67"	 numrows="8"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                        end jsp\app\tsteqpt\main.jsp                      -->
