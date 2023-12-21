
<!--   begin jsp\app\emloc\showlist.jsp.  -->

<%--  
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

author : adji
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>

<%--    set, rec, query, bookmarks, tempforkey, & prefs beans  --%>
<psdi:standardappsets mboname="LOCATIONS"  orderby="location" actionclass="psdi.jsp.app.location.Actions"/>
<form	 action="search.jsp?tabletab=results"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="516"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 vspacing="-3" >
         <psdi:table	 form="mainForm"	 id="showlist"	 mbosetid="set"	 rowsperpage="20"	 scope="sacontext"	 tabletype="results" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No locations found." >
               <psdi:columndefinition 	 columntype="results"	 dataattribute="location"	 description="Location"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"/>
               <psdi:columndefinition 	 dataattribute="loc_typ"	 description="Type"/>
               <psdi:columndefinition 	 dataattribute="COMM_DT"	 description="Commisioning Date"	 sortable="false"/>
               <psdi:columndefinition 	 dataattribute="COMM_RMK"	 description="Remarks"	 sortable="false"/>
            </psdi:tablebody>
         </psdi:table>
      </psdi:grid>
      <br>
   </psdi:grid>
</form>

<!--   end jsp\app\emloc\showlist.jsp.  -->
