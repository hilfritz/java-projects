
<!--   begin jsp\app\emeqpt\showlist.jsp.  -->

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
         <psdi:table	 form="mainForm"	 id="showlist"	 mbosetid="set"	 rowsperpage="20"	 tabletype="results" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No equipment records found." >
               <psdi:columndefinition 	 columntype="results"	 dataattribute="eqnum"	 description="Equipment ID"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"/>
			   <psdi:columndefinition 	 dataattribute="EQPT_TYP"	 description="Equipment Type"/>
               <psdi:columndefinition 	 dataattribute="PRIORITY"	 description="Priority"/>               
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"/>
			   <psdi:columndefinition 	 dataattribute="failurecode"	 description="Failure Class"/>
               <psdi:columndefinition 	 dataattribute="INSTL_CTRT"	 description="Installation ID"/>
               <psdi:columndefinition 	 dataattribute="MAINT_CTRT"	 description="Maintenance ID"/> 			     
			   <psdi:columndefinition 	 dataattribute="disabled"	 description="Disabled"/>
               
            </psdi:tablebody>
         </psdi:table>
      </psdi:grid>
      <br>
   </psdi:grid>
</form>

<!--   end jsp\app\emeqpt\showlist.jsp.  -->
