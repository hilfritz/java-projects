
<!--                 begin jsp\app\sgtcoy\contacts.jsp.           -->

<%--                
*********************************************************************************************************
Name: contacts.jsp

Companies contacts page.
This page is used to

author : adji
*********************************************************************************************************
        --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<!--                 Include handlers here         -->
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<head>
<title>MAXIMO - Companies - Contacts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
<body>

   <!--                 Include navbar here         -->
   <%@ include file="../../common/system/navbar.jsp" %>
   <%@ include file="tabbar.jsp" %>
   <form	 action="contacts.jsp"	 method="post"	 name="mainForm" >
      <psdi:grid 	 id="grid1"	 border="true"	 colwidths="125,165,136,140,140,275"	 form="mainForm"	 left="15"	 vspacing="-10" >
         <psdi:textinput 	 label="Company:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="company"	 displaytype="DEFAULT"/>
         <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="name"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Company Description"/>
         <psdi:textinput 	 label="Company Email:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ADDRESS5"	 displaytype="NAME"/>
         <psdi:textinput 	 label="Company Type:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="type"	 displaytype="DEFAULT"	 lookup="valuelist"/>
         <psdi:textinput 	 label="Company Phone:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phone"	 displaytype="PHONE"/>
         <psdi:textinput 	 label="Company Mobile:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="MOBILEPHONE"	 displaytype="PHONE"/>
      </psdi:grid>
      <psdi:table	 form="mainForm"	 id="contacts_table"	 mbosetid="CompContact"	 parentmbo="rec"	 relationship="CONTACT"	 rowsperpage="13"	 scope="sacontext"	 tabletype="editable"	 title="Contacts" >
         <psdi:tablebody	 enablefilter="true"	 norowmsg="No contacts found." >
            <psdi:columndefinition 	 dataattribute="contact"	 description="Contact"/>
            <psdi:columndefinition 	 dataattribute="position"	 description="Position"/>
            <psdi:columndefinition 	 dataattribute="voicephone"	 description="Phone"/>
            <psdi:columndefinition 	 dataattribute="faxphone"	 description="Fax"/>
            <psdi:columndefinition 	 dataattribute="email"	 description="E-mail"/>
         </psdi:tablebody>
         <psdi:grid 	 id="Tblbuttons1"	 buttons="1" >
            <psdi:tablebutton 	 buttontype="new"	 text="New Row"/>
         </psdi:grid>
         <psdi:tabledetails>
            <psdi:grid 	 id="grid3"	 border="true"	 colwidths="212,300,150,318"	 form="mainForm"	 gridpadding="10"	 left="15" >
               <psdi:textinput 	 label="Contact:"	 gridrow="1"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="contact"	 displaytype="NAME"	 defaultfocus="true"/>
               <psdi:textinput 	 label="Position:"	 gridrow="1"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="position"	 displaytype="NAME"	 lookup="positions"/>
               <psdi:textinput 	 label="Phone:"	 gridrow="2"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="voicephone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Fax:"	 gridrow="2"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="faxphone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="E-mail:"	 gridrow="3"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="email"	 displaytype="DESCRIPTION"/>
               <psdi:textinput 	 label="Pager Phone:"	 gridrow="3"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="pagerphone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Home Phone:"	 gridrow="4"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="homephone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Mobile Phone:"	 gridrow="4"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="MOBILEPHONE"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Office Phone:"	 gridrow="5"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="officephone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Procurement Card #:"	 gridrow="5"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="procurementcardnum"	 displaytype="NAME"/>
               <psdi:textinput 	 label="Procurement Card Expiration Date:"	 gridrow="6"	 gridcol="2"	 mbosetid="CompContact"	 mboattribute="proccardexpiredate"	 displaytype="GLACCOUNT"	 lookup="datelookup"/>
               <psdi:textinput 	 
               	 gridrow="6"	 gridcol="4"	 mbosetid="CompContact"	 mboattribute="cnt1"
               	 	 displaytype="PHONE"	 style="display=none;"/>
               <psdi:grid 	 id="TblButtons2"	 buttons="3"	 form="mainForm"	 top="137" >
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

<!--                 end jsp\app\sgtcoy\contacts.jsp.           -->
