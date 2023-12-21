
<!--               begin jsp\common\lookup\telco_status_wo.jsp       -->

<%--              
*************************************************************************************
Name: companies.jsp

Display a list of all vendors(companies)

Copyright 2000 MRO Software, Inc.
*************************************************************************************
       --%>
<%@ page buffer="100kb" autoFlush="false" errorPage="../../common/system/error.jsp"
 import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:lookupmboset mboname="DYNA_LIST" />
<%
 if (Lookup.handleRequest(pageContext))
  return;
%>
<html>
   <head>
 <!-- import the style sheet -->
 <link rel=stylesheet type="text/css" href="../../css/power.css">
 <title>MAXIMO - Select Telco Join Test Status</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Telco Join Test Status" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         <psdi:table	 form="mainForm"	 id="Eq_TypelookupTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	 scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No telco join test status found." >
               <psdi:columndefinition 	 dataattribute="name"	 description="Telco Join Test Status"	 width="30%"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"	 width="70%"/>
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
