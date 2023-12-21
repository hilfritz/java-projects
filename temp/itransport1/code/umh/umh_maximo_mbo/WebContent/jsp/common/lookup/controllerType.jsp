
<!--             begin jsp\common\lookup\controllerType.jsp      -->

<%--            
*************************************************************************************
Name: controllerType.jsp

Display a list of all Pole Descriptions lists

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
 <title>MAXIMO - Select Controller Type</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Controller Type" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         
         
         <psdi:table	 form="mainForm"	 id="Loc_TypelookupTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	
          scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No Controller Type found." > 
               <psdi:columndefinition 	 dataattribute="NAME"	 description="Controller Type"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="Description"	 description="Description"	 width="80%"/>      
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons"	 buttons="1" >
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:table>
         
         
         
      </form>
   </body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!--             end jsp\common\lookup\controllerType.jsp      -->
