
<!--   begin jsp\app\emjp\qbe.jsp.  -->

<%--  
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a work order.  It is the main page of the job plan search.
author : adji
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >

   <!--   Search Grid 1  -->
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 colwidths="960"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 colwidths="160,105,637"	 form="mainForm" >
            <psdi:textinput 	 label="Job Plan:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="jpnum"	 query="true"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 query="true"	 title="Job Plan description"/>
         </psdi:grid>
         <psdi:grid 	 id="grid4"	 colwidths="160,100,150,122,188,200"	 form="mainForm" >

            <!--   Row Two  -->

            <!--   Row One  -->
            <psdi:textinput 	 label="Supervisor:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="supervisor"	 applink="labor"	 lookup="labor"	 menutype="normal"	 query="true"/>
            <psdi:textinput 	 label="Duration:"	 gridrow="1"	 gridcol="4"	 mbosetid="set"	 mboattribute="jpduration"	 query="true"/>
            <psdi:textinput 	 label="WO Priority:"	 gridrow="1"	 gridcol="6"	 mbosetid="set"	 mboattribute="priority"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>

      <!--   Save Query Table  -->
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--   end jsp\app\emjp\qbe.jsp.  -->
