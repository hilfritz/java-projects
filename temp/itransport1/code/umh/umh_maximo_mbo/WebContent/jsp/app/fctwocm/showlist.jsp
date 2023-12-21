
<!--     begin jsp\app\wotrack\showlist.jsp.   -->

<%--    
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
  --%>
<%@ include file="../../common/system/header.jsp" %>
<form	 action="search.jsp?tabletab=results"	 method="post"	 name="mainForm" >
   <psdi:grid 	 id="grid1"	 border="true"	 height="516"	 left="17"	 vspacing="-19" >
      <psdi:grid 	 id="grid2"	 left="0"	 vspacing="-3" >
         <psdi:table	 form="mainForm"	 headertitle="Work Orders"	 id="showlist"	 mbosetid="set"	 rowsperpage="20"	 scope="sacontext"	 startrow="0"	 tabletype="results" >
            <psdi:tablebody	 enablefilter="true"	 norowmsg="No work orders found." >
					<psdi:columndefinition columntype="results" description="Work Order"  dataattribute="wonum" />
					<psdi:columndefinition description="WO Remarks"  dataattribute="description"  />
	               	<psdi:columndefinition description="Location ID"	 dataattribute="location"	 />
	               	<psdi:columndefinition description="Equipment Type"	 dataattribute="eqpt_typ"	 />
	               	<psdi:columndefinition description="Equipment ID"	 dataattribute="eqnum"	 />
	               	<psdi:columndefinition description="MT Code"	 dataattribute="mt_code"	 />
					<psdi:columndefinition description="Status"     dataattribute="status"  />
					<psdi:columndefinition description="Fault Detected Date"     dataattribute="fault_detect_dt"  />
					<psdi:columndefinition description="Priority"     dataattribute="WO_WOPRIORITY.prrty_desc" sortable="false" showfilterfield="true" />
					<psdi:columndefinition description="Is Task"     dataattribute="istask"  />
					<psdi:columndefinition description="Parent WO"     dataattribute="parent"  />
					<psdi:columndefinition description="Originating WO"     dataattribute="origin_wo"  />
            </psdi:tablebody>
         </psdi:table>
      </psdi:grid>
      <br>
   </psdi:grid>
</form>

<!--     end jsp\app\wotrack\showlist.jsp.   -->
