
<!--                  begin jsp\app\rcscoy\main.jsp.                        -->

<%--                                          
*********************************************************************************************************
Name: main.jsp

Companies main page.

author : florence
*********************************************************************************************************
                     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                            set, rec, query, bookmarks, tempforkey beans                      --%>
<psdi:standardappsets mboname="COMPANIES" actionclass="psdi.jsp.app.company.Actions" apprestrictions="SITEID = 'RCS'">
<psdi:appdefault mboattribute="SMS_FLAG" defaultvalue="N"/>
<psdi:appdefault mboattribute="ACCESS_UMH" defaultvalue="N"/>
<psdi:appdefault mboattribute="siteid" defaultvalue="RCS"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Companies - Company</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>

      <!--                                           Include navbar here                      -->
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="135,100,95,139,71,56,139,114,84,47"	 form="mainForm"	 height="241"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Company:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="company"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="name"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Company Description"/>
            <psdi:checkbox 	 gridcol="8"	 gridrow="1"	 label="Receive SMS?"	 mboattribute="SMS_FLAG"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Home Page:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="homepage"	 displaytype="NAME"/>
            <psdi:checkbox 	 gridcol="8"	 gridrow="2"	 label="UMH Access?"	 mboattribute="ACCESS_UMH"	 mbosetid="rec"/>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="138,122,265,138,107,80,130"	 form="mainForm"	 height="172"	 left="0"	 title="General Information"	 top="69"	 vspacing="-10" >
               <psdi:grid 	 id="grid5"	 border="true"	 colwidths="161,155"	 form="mainForm"	 height="89"	 left="664"	 title="Data Modified:"	 top="83"	 vspacing="25" >
                  <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"	 readonly="true"/>
                  <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME" readonly="true"/>
               </psdi:grid>
               <psdi:textinput 	 label="Contact Person:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contact"	 displaytype="DESCRIPTION"	 lookup="compcontact"/>
               <psdi:textinput 	 label="Labor Group:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="wrk_staff_grp"	 displaytype="NAME"	 lookup="laborgroup"/>
               
               <psdi:grid 	 id="grid6"	 border="false"	 colwidths="300"	 form="mainForm" height="30"	 	 left="664"	 	 top="53"	 vspacing="25" >
                  <psdi:label 	 align="left"	 gridcol="1"	 gridrow="1"	 text="Please create and fill in the Labor Group"/>
               </psdi:grid>
               
               
               <psdi:textinput 	 label="Address:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address1"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address2"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address3"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Postal Code:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address4"/>
               <psdi:textinput 	 label="Company Phone:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Company Email:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address5"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Company Fax:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="fax"	 displaytype="PHONE"/>
            </psdi:grid>
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="contacts_table"	 mbosetid="CompContact"	 parentmbo="rec"	 relationship="CONTACT"	 rowsperpage="13"	 scope="sacontext"	 tabletype="editable"	 title="Contacts" >
            <psdi:appdefault mboattribute="cnt1" defaultvalue="Postype"/>
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No contacts found." >
               <psdi:columndefinition 	 dataattribute="contact"	 description="Contact"/>
               <psdi:columndefinition 	 dataattribute="position"	 description="Designation"/>
               <psdi:columndefinition 	 dataattribute="officephone"	 description="Direct Line"/>
               <psdi:columndefinition 	 dataattribute="MOBILEPHONE"	 description="Mobile Phone"/>
               <psdi:columndefinition 	 dataattribute="faxphone"	 description="Fax"/>
               <psdi:columndefinition 	 dataattribute="email"	 description="E-mail"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="grid3"	 border="true"	 colwidths="212,300,150,318"	 form="mainForm"	 gridpadding="10"	 left="15" >
                  <psdi:textinput 	 label="Contact:"	 gridrow="1"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="contact"	 displaytype="NAME"	 defaultfocus="true"/>
                  <psdi:textinput 	 label="Designation:"	 gridrow="1"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="position"	 displaytype="NAME"/>
                  <psdi:textinput 	 label="Direct Line:"	 gridrow="2"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="officephone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Fax:"	 gridrow="2"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="faxphone"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="Mobile Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="MOBILEPHONE"	 displaytype="PHONE"/>
                  <psdi:textinput 	 label="E-mail:"	 gridrow="3"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="email"	 displaytype="DESCRIPTION"/>
                  <psdi:textinput 	 label="Pager:"	 gridrow="4"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="pagerphone"	 displaytype="PHONE"/>
                  <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm"	 top="95" >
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

<!--            end jsp\app\rcscoy\main.jsp.                        -->
