
<!--                 begin jsp\app\emloc\qbe.jsp.         -->

<%--                
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a location.  It is the main page of the locations search.

author : adji
*********************************************************************************************************
        --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="450"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 border="true"	 vspacing="-3" >
         <psdi:grid 	 id="grid3"	 colwidths="232,115,209,233,161"	 form="mainForm" >
            <psdi:textinput 	 label="Region ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="location"	 displaytype="DEFAULT"	 query="true"	 title="Location"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="set"	 mboattribute="description"	 displaytype="DESCRIPTION"	 longdescreadonly="true"	 query="true"	 title="Location Description"/>
         </psdi:grid>
         <psdi:grid 	 id="grid4"	 colwidths="233,115,155,125,137,185"	 form="mainForm" >
            <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="parent"	 displaytype="DEFAULT"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 colwidths="960"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--                 end jsp\app\emloc\qbe.jsp.         -->
