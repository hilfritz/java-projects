<!-- begin jsp\app\wotrack\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">
    <psdi:grid id="grid1"  vspacing="-19" left="17" border="true" height="450" >
	<psdi:grid id="grid2" left="0" vspacing="-3" >
		
			<psdi:table id="showlist"
				mbosetid="set"
				scope="sacontext"
				startrow="0"
				rowsperpage="20"
				tabletype="results"
				form="mainForm"
				headertitle="Work Orders">
				<psdi:tablebody norowmsg="No work orders found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Work Order"  dataattribute="wonum" />
					<psdi:columndefinition description="WO Remarks"  dataattribute="description"  />
					<psdi:columndefinition description="TS ID"     dataattribute="location"  />
					<psdi:columndefinition description="Intersection No"     dataattribute="intersec_num"  />
					<psdi:columndefinition description="Status"     dataattribute="status"  />
					<psdi:columndefinition description="Fault Detected Date"     dataattribute="fault_detect_dt"  />
					<psdi:columndefinition description="Priority"     dataattribute="wopriority"  />
					<psdi:columndefinition description="Is Task"     dataattribute="istask"  />
					<psdi:columndefinition description="Parent WO"     dataattribute="parent"  />
					<psdi:columndefinition description="Originating WO"     dataattribute="origin_wo"  />
				</psdi:tablebody>
			</psdi:table>
    </psdi:grid>
	<br>
   </psdi:grid>
</form>
<!-- end jsp\app\wotrack\showlist.jsp. -->
