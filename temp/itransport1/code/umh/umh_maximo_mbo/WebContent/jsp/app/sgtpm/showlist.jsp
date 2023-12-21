
<!--   begin jsp\app\sgtpm\showlist.jsp.  -->

<%--  
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

author : adji
*********************************************************************************************************
 --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp?tabletab=results"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="516"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 left="0"	 vspacing="-3" >
         <psdi:table	 form="mainForm"	 id="showlist"	 mbosetid="set"	 rowsperpage="20"	 scope="sacontext"	 tabletype="results" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No PM records found." >
               <psdi:columndefinition 	 columntype="results"	 dataattribute="pmnum"	 description="PM"/>
               <psdi:columndefinition 	 dataattribute="mt_code"	 description="MT_Code"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"/>
               <psdi:columndefinition 	 dataattribute="Contract"	 description="System ID"/>
               <psdi:columndefinition 	 dataattribute="PM_TYP"	 description="PM Type"/>
               <psdi:columndefinition 	 dataattribute="lastcompDate"	 description="Last Completion Date"/>
               <psdi:columndefinition 	 dataattribute="nextdate"	 description="Next Due Date"/>
            </psdi:tablebody>
         </psdi:table>
      </psdi:grid>
      <br>
   </psdi:grid>
</form>

<!--   end jsp\app\sgtpm\showlist.jsp.  -->
