
<!--              begin jsp\app\ctesc\main.jsp.                                        -->

<%--                                                                           
*********************************************************************************************************
Name: main.jsp

Service Contracts main page.
This page is used to 

author : florence
*********************************************************************************************************
                                     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="SERVICECONTRACT" actionclass="psdi.jsp.app.serv.Actions"  apprestrictions="SITEID = 'CTE'" >
<psdi:appdefault mboattribute="Processed" defaultvalue="N"/>
<psdi:appdefault mboattribute="DISABLED" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Service Contracts - Contract</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>

      <!--                               Include navbar here                                      -->
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="980"	 form="mainForm"	 height="506"	 left="16" >

            <!--                                                            Main Contract Section                                                      -->
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="980"	 height="506"	 left="0"	 top="0" >

               <!--                                   Contract Date Section                                                      -->

               <!--                                  Contractor Section                                                      -->
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="132,126,133,148"	 form="mainForm"	 height="269"	 title="Contract Details"	 top="0"	 vspacing="21" >
                  <psdi:textinput 	 label="Contract ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="Contract Type:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="CONTRACTTYPE"	 displaytype="DEFAULT" lookup="contractypes"/>
                  <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="VENDORSCONTRACTNUM"/>
                  <psdi:textinput 	 label="Contract Sum:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="AMT"	 displaytype="DEFAULT"/>
                  <psdi:textinput 	 label="% Variance:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PCT_VAR"/>
                  <psdi:checkbox 	 gridcol="4"	 gridrow="4"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"/>
               </psdi:grid>
               <psdi:grid 	 id="grid7"	 border="true"	 colwidths="216,226"	 form="mainForm"	 left="538"	 title="Contract Dates"	 top="0" >
                  <psdi:textinput 	 label="Contract Start Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="STR_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract End Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract Expiry:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EXP_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  <psdi:textinput 	 label="Contract Extended Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="EXT_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               </psdi:grid>
               <psdi:grid 	 id="grid6"	 border="true"	 colwidths="122,136,143,88,50"	 form="mainForm"	 left="0"	 title="Contractor Details"	 top="131"	 vspacing="21" >
                  <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="vendor"	 displaytype="DEFAULT"	 applink="company"	 lookup="companies"/>
                  <psdi:textinput 	 label="Contractor Name:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.name"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Contractor Name"/>
                  <psdi:textinput 	 label="Address:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address1"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address2"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address3"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Postal Code:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.address4"	 longdescreadonly="true"	 readonly="true"	 title="Equipment Description"/>
                  <psdi:textinput 	 label="Contractor Phone:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.phone"	 displaytype="PHONE"	 readonly="true"/>
                  <psdi:textinput 	 label="Contractor Fax:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.fax"	 displaytype="PHONE"	 readonly="true"/>
                  <psdi:textinput 	 label="Contact Person:"	 gridrow="9"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT"	 displaytype="CARDNUM"	 readonly="true"/>
                  <psdi:textinput 	 label="Pager:"	 gridrow="10"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.pagerphone"	 readonly="true"/>
                  <psdi:textinput 	 label="Mobile Phone:"	 gridrow="10"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.mobilephone"	 readonly="true"/>
                  <psdi:textinput 	 label="Email:"	 gridrow="11"	 gridcol="2"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.email"	 readonly="true" size="20"/>
                  <psdi:textinput 	 label="Contact Fax:"	 gridrow="11"	 gridcol="4"	 mbosetid="rec"	 mboattribute="SERV_COMP.CONTACT.faxphone"	 readonly="true"/>
               </psdi:grid>
               <psdi:grid 	 id="contractdetails"	 border="true"	 colwidths="95,347"	 form="mainForm"	 height="374"	 left="538"	 top="131" >
                  <psdi:textarea 	 gridcol="2"	 gridid="contractdetails"	 gridrow="1"	 label="Description:"	 mboattribute="description"	 mbosetid="rec"	 numcols="55"	 numrows="21"/>
               </psdi:grid>
               <psdi:grid 	 id="grid8"	 border="true"	 colwidths="217,322"	 form="mainForm"	 left="0"	 title="Data Modified"	 top="417" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MODIFIED_BY"	 displaytype="default"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
               </psdi:grid>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                  end jsp\app\ctesc\main.jsp.                                        -->
