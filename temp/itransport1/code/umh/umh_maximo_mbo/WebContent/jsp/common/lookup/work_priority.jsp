
<!--           begin jsp\common\lookup\companies.jsp     -->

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
<psdi:lookupmboset mboname="WORKPRIORITY" />
<%
 if (Lookup.handleRequest(pageContext))
  return;
%>
<html>
   <head>
 <!-- import the style sheet -->
 <link rel=stylesheet type="text/css" href="../../css/power.css">
 <title>MAXIMO - Select Work Priority</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Work Priority" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         <psdi:table	 form="mainForm"	 id="Work_PrioritylookupTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	 scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No work priority found." >
               <psdi:columndefinition 	 dataattribute="priority"	 description="Priority"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="PRRTY_DESC"	 description="Description"	 width="20%"/>
	       <psdi:columndefinition 	 dataattribute="RESPONSETIME"	 description="Allowable Response Time"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="AFTO_RESP_TM"	 description="After Office Hour Allowable Response Time"	 width="15%"/>
	       <psdi:columndefinition 	 dataattribute="DWNTIME"	 description="Allowable Down Time"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="AFRO_DWNTIME"	 description="After Office Hour Allowable Down Time"	 width="15%"/> 	
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons"	 buttons="1" >
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--           end jsp\common\lookup\companies.jsp     -->
