
<!--               begin jsp\common\lookup\equipment_type_wo.jsp       -->

<%--              
*************************************************************************************
Name: component_type_wo.jsp

Display a list of all vendors(companies)

Copyright 2000 MRO Software, Inc.

author: Henry Ongkojoyo
*************************************************************************************
       --%>
<%@ page buffer="100kb" autoFlush="false" errorPage="../../common/system/error.jsp"
 import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="LOCPOLECOMPNT" />
<%
 if (Lookup.handleRequest(pageContext))
  return;
%>
<html>
   <head>
 <!-- import the style sheet -->
 <link rel=stylesheet type="text/css" href="../../css/power.css">
 <title>MAXIMO - Select Specific Component Type</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Specific Component Type" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         <psdi:table	 form="mainForm"	 id="Comp_TypelookupTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	 scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No specific component type found." >
               <psdi:columndefinition 	 dataattribute="compnt_code"	 description="Specific Component Type"	 width="30%"/>
               <psdi:columndefinition 	 dataattribute="compnt_typ"	 description="Type"	 width="30%"/>
	       <psdi:columndefinition 	 dataattribute="LOC_POLE_DYNA.description"	 description="Description"	 width="40%"/>	
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons"	 buttons="1" >
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--               end jsp\common\lookup\companies.jsp       -->
