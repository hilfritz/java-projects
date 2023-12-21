
<!--   begin jsp\common\lookup\locations.jsp -->

<%--  
*************************************************************************************
Name: locations.jsp

Display a list of all locations

Copyright 2000 MRO Software, Inc.
*************************************************************************************
 --%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
 import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="LOCATIONS" />
<% 
 if (Lookup.handleRequest(pageContext))
  return;
%>
<html>
   <head>
 <!-- import the style sheet -->
 <link rel=stylesheet type="text/css" href="../../css/power.css">
 <title> MAXIMO - Select Intersection Number</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Intersection Number" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         <psdi:table	 form="mainForm"	 id="LOClookupWOTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	 scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No intersection number found." >
               <psdi:columndefinition 	 dataattribute="disabled"	 description="Disabled"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="intersec_num"	 description="Intersection Number"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="location"	 description="Traffic Signal ID"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"	 width="60%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons"	 buttons="1" >
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--   end jsp\common\lookup\locations.jsp -->
