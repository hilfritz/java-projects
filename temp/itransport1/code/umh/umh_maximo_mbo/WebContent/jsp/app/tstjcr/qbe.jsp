
<!--   begin qbe.jsp.  -->

<%--   
*********************************************************************************************************
Name: qbe.jsp
  
This page is used to search by example.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="300"	 vspacing="-19" >
      <br>
      <psdi:grid 	 id="grid2"	 border="true" >
         <psdi:grid 	 id="grid3"	 colwidths="165,500"	 form="mainForm" >
            <psdi:textinput 	 label="Job No:"	 gridrow="1"	 gridcol="2"	 mbosetid="set"	 mboattribute="JOB_NO"	 query="true"/>
            <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="2"	 mbosetid="set"	 mboattribute="job_desc"	 displaytype="DESCRIPTION"	 query="true"/>
         </psdi:grid>
         <psdi:grid 	 id="grid6"	 buttons="2"	 form="mainForm" >
            <psdi:button 	 default="true"	 name="commonqueryfind"	 text="Find"/>
            <psdi:button 	 name="commonqueryclear"	 text="Clear"/>
         </psdi:grid>
      </psdi:grid>
      <%@ include file="../../common/system/querysave.jsp" %>
   </psdi:grid>
</form>

<!--   end qbe.jsp.  -->
