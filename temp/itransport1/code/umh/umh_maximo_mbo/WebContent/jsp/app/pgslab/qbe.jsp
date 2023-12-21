
<!--     begin jsp\app\emlab\qbe.jsp.   -->

<%--    
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a Labor.  It is the main page of the Labor search.

author : adji
*********************************************************************************************************
  --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >

   <!--     Search Grid 1   -->
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 colwidths="160,101,314,186,188"	 form="mainForm" >
            <psdi:textinput 	 label="Labor:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="laborcode"	 defaultfocus="true"	 query="true"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="name"	 displaytype="DESCRIPTION"	 query="true"/>
            <psdi:textinput 	 label="Type:"	 gridrow="1"	 gridcol="5"	 mbosetid="set"	 mboattribute="type"	 query="true"/>
            <psdi:textinput 	 label="Address:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="address1"	 displaytype="ADDRESS"	 query="true"/>
            <psdi:textinput 	 label="Supervisor:"	 gridrow="2"	 gridcol="5"	 mbosetid="set"	 mboattribute="supervisor"	 displaytype="DEFAULT"	 lookup="laboronly"	 query="true"/>
            <psdi:textinput 	 label="Postal Code:"	 gridrow="3"	 gridcol="2"	 mbosetid="set"	 mboattribute="address4"	 displaytype="ZIP"	 query="true"/>
            <psdi:textinput 	 label="Workflow Delegate:"	 gridrow="3"	 gridcol="5"	 mbosetid="set"	 mboattribute="delegate"	 displaytype="PHONE"	 lookup="laboronly"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid5"	 colwidths="160,141,101,172,188,186"	 form="mainForm" >

            <!--     Row four   -->

            <!--     Row five   -->
            <psdi:textinput 	 label="Direct Phone:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="phonenum"	 displaytype="PHONE"	 query="true"/>
            <psdi:textinput 	 label="Primary Site:"	 gridrow="1"	 gridcol="6"	 mbosetid="set"	 mboattribute="primarysiteid"	 displaytype="PHONE"	 lookup="site"	 query="true"/>
            <psdi:textinput 	 label="Mobile Phone:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="mobilephone"	 displaytype="PHONE"	 query="true"/>
            <psdi:textinput 	 label="Email:"	 gridrow="2"	 gridcol="6"	 mbosetid="set"	 mboattribute="pagepin"	 displaytype="NAME"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 colwidths="160,241,158,203,187"	 form="mainForm" >

            <!--     Row Two   -->

            <!--     Row One   -->

            <!--     Row Three   -->
            <psdi:textinput 	 label="Workflow e-mail notification:"	 gridrow="1"	 gridcol="5"	 mbosetid="set"	 mboattribute="wfmailelection"	 displaytype="PHONE"	 lookup="valuelist"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid7"	 buttons="2"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--     end jsp\app\emlab\qbe.jsp.   -->
