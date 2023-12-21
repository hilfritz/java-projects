
<!--             begin jsp\common\lookup\componenttypes.jsp      -->

<%--            
*************************************************************************************
Name: componenttypes.jsp

Display a list of all component types

author : adji
*************************************************************************************
      --%>
<%@ page buffer="100kb" autoFlush="false" errorPage="../../common/system/error.jsp"
 import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>
<%@ include file="../../common/system/header.jsp" %>


<psdi:lookupmboset mboname="dyna_list" />




<%
 if (Lookup.handleRequest(pageContext))
  return;
%>
<html>
   <head>
 <!-- import the style sheet -->
 <link rel=stylesheet type="text/css" href="../../css/power.css">
 <title>MAXIMO - Select Position</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Component Type" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         
         
         <psdi:table	 form="mainForm"	 id="Loc_TypelookupTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	
          scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No component type found." >
            
            
               <psdi:columndefinition 	 dataattribute="NAME"	 description="Component Type"	 width="30%"/>
               <psdi:columndefinition 	 dataattribute="DESCRIPTION"	 description="Description"	 width="70%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons"	 buttons="1" >
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:table>
         
         
         
      </form>
   </body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!--             end jsp\common\lookup\componenttypes.jsp      -->
