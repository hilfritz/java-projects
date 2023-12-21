
<!--           begin jsp\app\sgtcoy\addresses.jsp.        -->

<%--          
*********************************************************************************************************
Name: addresses.jsp

Companies addresses page.
This page is used to

author : adji
*********************************************************************************************************
     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<!--           Include handlers here      -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Companies - Addresses</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>

      <!--           Include navbar here      -->
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="addresses.jsp"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="125,100,745"	 form="mainForm"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Company:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="company"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="name"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Company Description"/>
         </psdi:grid>
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="200,300,165,305"	 form="mainForm"	 left="15"	 title="General Information"	 vspacing="-10" >
            <psdi:textinput 	 label="Customer Contact:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contact"	 displaytype="DESCRIPTION"	 lookup="compcontact"/>
            <psdi:textinput 	 label="Street:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address1"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="City:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address2"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="Company Type:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="type"	 displaytype="DEFAULT"	 lookup="valuelist"/>
            <psdi:textinput 	 label="State/Province:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address3"	 displaytype="PHONE"/>
            <psdi:textinput 	 label="Zip/Mail Code:"	 gridrow="5"	 gridcol="4"	 mbosetid="rec"	 mboattribute="address4"	 displaytype="PHONE"/>
            <psdi:textinput 	 label="Company Phone:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
            <psdi:textinput 	 label="Company Phone 2:"	 gridrow="6"	 gridcol="4"	 mbosetid="rec"	 mboattribute="phone2"	 displaytype="PHONE"/>
            <psdi:textinput 	 label="Company Email:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ADDRESS5"	 displaytype="NAME"/>
            <psdi:textinput 	 label="Company Fax:"	 gridrow="7"	 gridcol="4"	 mbosetid="rec"	 mboattribute="fax"	 displaytype="PHONE"/>
            <psdi:textinput 	 label="Company Mobile:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MOBILEPHONE"	 displaytype="PHONE"/>
         </psdi:grid>
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="200,300,165,305"	 form="mainForm"	 left="15"	 title="Remit To Information"	 vspacing="-10" >
            <psdi:textinput 	 label="Contact:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remitcontact"	 displaytype="DESCRIPTION"	 lookup="compcontact"/>
            <psdi:textinput 	 label="Street:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remitaddress1"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="City:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remitaddress2"	 displaytype="DESCRIPTION"/>
            <psdi:textinput 	 label="State/Province:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="remitaddress3"	 displaytype="PHONE"/>
            <psdi:textinput 	 label="Zip/Mail Code:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="remitaddress4"	 displaytype="PHONE"/>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--           end jsp\app\sgtcoy\addresses.jsp.        -->
