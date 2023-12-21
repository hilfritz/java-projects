
<!--   begin showlist.jsp.  -->

<%--   
*********************************************************************************************************
Name: showlist.jsp
  
Display current result set in a table format

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>
<br>
<form	 action="search.jsp?tabletab=results"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 vspacing="-20" >
      <br>
      <br>
      <psdi:table	 form="mainForm"	 headertitle="Records"	 id="showlist"	 mbosetid="set"	 rowsperpage="20"	 scope="sacontext"	 startrow="0"	 tabletype="results" >
         <psdi:tablebody	 norowmsg="No Work Orders Found." >
            <psdi:columndefinition 	 columntype="results"	 dataattribute="list_name"	 description="List Name"	 width="300"/>
            <psdi:columndefinition 	 dataattribute="LIST_DESC"	 description="Description"	 width="628"/>
         </psdi:tablebody>
         <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="100"	 form="mainForm" >
            <psdi:tablebutton 	 buttontype="refine"	 default="true"	 text="Refine Results"/>
         </psdi:grid>
      </psdi:table>
      <br>
      <br>
      <br>
   </psdi:grid>
</form>

<!--   end showlist.jsp.  -->
