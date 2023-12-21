
<!--                             begin jsp\app\emcoy\main.jsp.                 -->

<%--                            
*********************************************************************************************************
Name: main.jsp

Companies main page.

author : adji
*********************************************************************************************************
              --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                              set, rec, query, bookmarks, tempforkey beans               --%>
<psdi:standardappsets mboname="COMPANIES" actionclass="psdi.jsp.app.company.Actions" apprestrictions="SITEID = 'EMAS'">
<psdi:appdefault mboattribute="SMS_FLAG" defaultvalue="N"/>
<psdi:appdefault mboattribute="ACCESS_UMH" defaultvalue="N"/>
<psdi:appdefault mboattribute="siteid" defaultvalue="EMAS"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Companies - Company</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>

      <!--                             Include navbar here               -->
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="135,100,95,139,71,28,125,156,84,47"	 form="mainForm"	 height="477"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Company:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="company"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="name"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Company Description"/>
            <psdi:checkbox 	 gridcol="8"	 gridrow="1"	 label="Receive SMS?"	 mboattribute="SMS_FLAG"	 mbosetid="rec"/>
            <psdi:checkbox 	 gridcol="9"	 gridrow="1"	 label="UMH Access?"	 mboattribute="ACCESS_UMH"	 mbosetid="rec"/>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="138,122,265,138,107,80,130"	 form="mainForm"	 left="0"	 title="General Information"	 top="41"	 vspacing="-10" >
               <psdi:textinput 	 label="Address:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address1"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Home Page:"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="homepage"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address2"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address3"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Postal Code:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address4"/>
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="106,156"	 form="mainForm"	 left="718"	 title="Data Modified"	 top="102"	 vspacing="25" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
               </psdi:grid>
               <psdi:textinput 	 label="Company Email:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address5"	 displaytype="NAME"/>
               <psdi:textinput 	 label="Company Phone:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Company Fax:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fax"	 displaytype="PHONE"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="138,122,265,138,107,80,130"	 form="mainForm"	 left="0"	 title="Supervisor (for SMS Escalation)"	 top="234"	 vspacing="-10" >
               <psdi:textinput 	 label="Labor Group:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Contact Person"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contact"	 displaytype="NAME"	 lookup="compcontact"/>
               <psdi:textinput 	 label="Email:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Direct Line:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Mobile Phone:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Pager:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Fax:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="138,122,265,138,107,80,130"	 form="mainForm"	 left="0"	 title="Workstaff (for Work Order Routing)"	 top="355"	 vspacing="-10" >
               <psdi:textinput 	 label="Labor Group:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Contact Person"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contact"	 displaytype="NAME"	 lookup="compcontact"/>
               <psdi:textinput 	 label="Email:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Direct Line:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Mobile Phone:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Pager:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Fax:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
            </psdi:grid>
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="contacts_table"	 mbosetid="CompContact"	 parentmbo="rec"	 relationship="CONTACT"	 rowsperpage="13"	 scope="sacontext"	 tabletype="editable"	 title="Contacts" >
            <psdi:appdefault mboattribute="cnt1" defaultvalue="Postype"/>
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No contacts found." >
               <psdi:columndefinition 	 dataattribute="contact"	 description="Contact"/>
               <psdi:columndefinition 	 dataattribute="position"	 description="Staff Type"/>
               <psdi:columndefinition 	 dataattribute="officephone"	 description="Office Phone:"/>
               <psdi:columndefinition 	 dataattribute="faxphone"	 description="Fax"/>
               <psdi:columndefinition 	 dataattribute="email"	 description="E-mail"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="212,300,150,318"	 form="mainForm"	 gridpadding="10"	 left="15" >
                  <psdi:textinput 	 label="Contact:"	 gridrow="1"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="contact"	 displaytype="NAME"	 defaultfocus="true"/>
                  <psdi:textinput 	 label="Staff Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="position"	 displaytype="NAME"	 lookup="positions"/>
                  <psdi:textinput 	 label="E-mail:"	 gridrow="2"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="email"	 displaytype="DESCRIPTION"/>
                  <psdi:textinput 	 label="Office Phone:"	 gridrow="2"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="officephone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Mobile Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="MOBILEPHONE"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Fax:"	 gridrow="3"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="faxphone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Pager:"	 gridrow="4"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="pagerphone"	 displaytype="PHONE"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm"	 top="101" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Row"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                             end jsp\app\emcoy\main.jsp.                 -->
