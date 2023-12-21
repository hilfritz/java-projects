
<!--         begin jsp\app\sgtcoy\qbe.jsp.     -->

<%--        
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a company.  It is the main page of the companies search.

author : adji
*********************************************************************************************************
    --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >

   <!--         Search Grid 1     -->
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 colwidths="960"	 left="8"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 colwidths="120,95,128,165,147,184,70"	 form="mainForm"	 gridpadding="10" >
            <psdi:textinput 	 label="Company:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="company"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="name"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Company Email:"	 gridrow="1"	 gridcol="6"	 mbosetid="set"	 mboattribute="ADDRESS5"	 displaytype="NAME"	 query="true"/>
            <psdi:textinput 	 label="Address:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="address1"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Home Page:"	 gridrow="2"	 gridcol="6"	 mbosetid="set"	 mboattribute="homepage"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="address2"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Contact Person:"	 gridrow="3"	 gridcol="6"	 mbosetid="set"	 mboattribute="contact"	 displaytype="NAME"	 lookup="compcontact"	 query="true"/>
            <psdi:textinput 	 gridrow="4"	 gridcol="2"	 mbosetid="set"	 mboattribute="address3"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Company Phone:"	 gridrow="4"	 gridcol="6"	 mbosetid="set"	 mboattribute="phone"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Postal Code:"	 gridrow="5"	 gridcol="2"	 mbosetid="set"	 mboattribute="address4"	 displaytype="DEFAULT"	 query="true"/>
            <psdi:textinput 	 label="Company Fax:"	 gridrow="5"	 gridcol="6"	 mbosetid="set"	 mboattribute="fax"	 displaytype="DEFAULT"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid5"	 buttons="2"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--         end jsp\app\sgtcoy\qbe.jsp.     -->
