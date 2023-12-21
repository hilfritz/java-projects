
<!--   begin jsp\app\tstfail\qbe.jsp.  -->

<%--  
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a failure code.  It is the main page of the failure codes search.

author : adji
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>

<form	 action="search.jsp"	 method="post"	 name="mainForm" >

   <!--   Search Grid 1  -->
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 colwidths="175,90,695"	 form="mainForm"	 vspacing="-3" >
         <psdi:textinput 	 label="Failure Class:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="failurecode"	 displaytype="DEFAULT"	 query="true"/>
         <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="failurecode.description"	 displaytype="DESCRIPTION"	 query="true"/>
        
         <psdi:grid 	 id="grid4"	 buttons="2"	 form="mainForm"	 top="60" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--   end jsp\app\tstfail\qbe.jsp.  -->
