
<!--             begin jsp\common\lookup\assetWorkDescription.jsp      -->

<%--            
*************************************************************************************
Name: assetWorkDescription.jsp

Display a list of all asset Work Descriptions lists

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
 <title>MAXIMO - Select Asset Work Description</title>
</head>
   <body>
      <psdi:dialogtitle title="Select Asset Work Description" />
      <%@ include file="../../common/system/menubar.jsp" %>
      <form	 method="post"	 name="mainForm" >
         <%@ include file="searchbar.jsp" %>
         
         
         <psdi:table	 form="mainForm"	 id="Loc_TypelookupTbl"	 mbosetid="lookup_mboSet"	 rowsperpage="20"	
          scope="session"	 tabletype="lookup" >
            <psdi:tablebody	 enablefilter="open"	 norowmsg="No Asset Work Description found." >           
               <psdi:columndefinition 	 dataattribute="NAME"	 description="Asset Work"	 width="100%"/><%--   
               <psdi:columndefinition 	 dataattribute="DESCRIPTION"	 description="Description"	 width="80%"/>--%>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons"	 buttons="1" >
               <psdi:button 	 name="cancel"	 text="Cancel"/>
            </psdi:grid>
         </psdi:table>
         
         
         
      </form>
   </body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!--             end jsp\common\lookup\assetWorkDescription.jsp      -->
