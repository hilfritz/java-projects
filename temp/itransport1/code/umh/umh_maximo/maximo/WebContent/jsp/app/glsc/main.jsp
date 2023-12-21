
<!--                                                         begin jsp\app\glsc\main.jsp.                               -->

<%--                                                         
*********************************************************************************************************
Name: main.jsp

Service Contracts main page.
This page is used to 

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                            --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="SERVICECONTRACT" actionclass="psdi.jsp.app.serv.Actions" apprestrictions="SITEID = 'GLIDE'">
<psdi:appdefault mboattribute="Processed" defaultvalue="N"/>
<psdi:appdefault mboattribute="DISABLED" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - GLIDE Service Contracts - Contract</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>

      <!--                                                         Include navbar here                             -->
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="980"	 form="mainForm"	 height="531"	 left="16"	 vspacing="10" >

            <!--                                                                                          Main Contract Section                                             -->
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="980"	 height="531"	 left="0"	 top="0" >

               <!--                                                                                          Contract Date Section                                             -->

               <!--                                                                                          Contractor Section                                             -->
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="125,107,130,177"	 form="mainForm"	 title="Contract Details"	 top="0" >

                  <%--                
                  
                  
                  <psdi:textinput   label="Equipment Type:"  gridrow="3"  gridcol="2"  mbosetid="rec"  mboattribute="EQPT_TYP"  lookup="equipmentypes"/>
                  <psdi:textinput   label="Equipment:"  gridrow="4"  gridcol="2"  mbosetid="rec"  mboattribute="eqnum"  displaytype="DEFAULT"  applink="equipmnt"  lookup="equipment"  menutype="eqloc"/>
                  <psdi:textinput   gridrow="4"  gridcol="3"  mbosetid="rec"  mboattribute="equipment.description"  displaytype="DESCRIPTION"  longdescreadonly="true"  lookup="longdesc"  readonly="true"  title="Equipment Description"/>
                  <psdi:textinput   label="Location:"  gridrow="5"  gridcol="2"  mbosetid="rec"  mboattribute="location"  lookup="locations"/>
                  <psdi:textinput   gridrow="5"  gridcol="3"  mbosetid="rec"  mboattribute="SERV_LOC.description"  displaytype="DESCRIPTION"  longdescreadonly="true"  lookup="longdesc"  readonly="true"  title="Location Description"/>
              
                                                      
                            --%>
                  <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="VENDORSCONTRACTNUM"/>
                  <psdi:textinput 	 label="Contract Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CONTRACTTYPE"	 lookup="contractypes"/>
                  <psdi:textinput 	 label="Contract Sum:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="AMT"/>
                  <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"/>
               </psdi:grid>
               <psdi:grid 	 id="grid7"	 border="true"	 colwidths="219,158,65"	 form="mainForm"	 height="202"	 left="538"	 title="Contract Dates"	 top="0" >
                  <psdi:textinput 	 label="Contract Start Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract DLP Start Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract DLP End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EXT_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract Extended Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EXT_EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid6"	 border="true"	 colwidths="124,134,143,90,48"	 form="mainForm"	 height="308"	 left="0"	 title="Contractor Details"	 top="108"	 vspacing="21" >
                  <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="vendor"	 displaytype="DEFAULT"	 applink="company"	 lookup="companies"/>
                  <psdi:textinput 	 label="Contractor Name:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.name"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Contractor Name"/>
                  <psdi:textinput 	 label="Address:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address1"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address2"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address3"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Postal Code:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address4"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Contractor Phone:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.phone"	 displaytype="PHONE"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor Fax:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.fax"	 displaytype="PHONE"	 readonly="true"/>
                  <psdi:textinput 	 label="Contact Person:"	 gridrow="9"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Contact Person ID:"	 gridrow="9"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.LABORCODE"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Pager:"	 gridrow="10"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.pagerphone"	 readonly="true"/>
                  <psdi:textinput 	 label="Mobile Phone:"	 gridrow="10"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.mobilephone"	 readonly="true"/>
                  <psdi:textinput 	 label="Email:"	 gridrow="11"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.email"	 readonly="true"/>
                  <psdi:textinput 	 label="Contact Fax:"	 gridrow="11"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.faxphone"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="contractdetails"	 border="true"	 colwidths="100,342"	 form="mainForm"	 height="374"	 left="538"	 top="157" >
                  <psdi:textarea 	 gridcol="2"	 gridid="contractdetails"	 gridrow="1"	 label="Description:"	 mboattribute="description"	 mbosetid="rec"	 numcols="55"	 numrows="13"/>
                  <psdi:textarea 	 gridcol="2"	 gridid="contractdetails"	 gridrow="10"	 label="Remarks:"	 mboattribute="rmk"	 mbosetid="rec"	 numcols="55"	 numrows="11"/>
               </psdi:grid>
               <psdi:grid 	 id="grid7"	 border="true"	 colwidths="149,141,80,80,89"	 form="mainForm"	 height="116"	 left="0"	 title="Modified"	 top="415" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MODIFIED_BY"	 displaytype="default"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
               </psdi:grid>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                         end jsp\app\glsc\main.jsp.                               -->
