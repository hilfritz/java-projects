<!-- begin jsp\app\pm\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

	<psdi:grid id="grid1" vspacing="-19"	left="17" height="450" border="true">
			<psdi:grid id="grid2"  left="0" vspacing="-3">	
				<psdi:table id="showlist"
					mbosetid="set"
					scope="sacontext"
					rowsperpage="20"
					tabletype="results"
					form="mainForm">

                       		<psdi:tablebody norowmsg="No PM records found." enablefilter="true">
                             	 <psdi:columndefinition columntype="results" description="PM"  dataattribute="pmnum"		/>
                             	 <psdi:columndefinition description="Description"  dataattribute="description" 			/>
                              	<psdi:columndefinition description="Location"  dataattribute="location" 			/>
                              	<psdi:columndefinition description="Equipment"  dataattribute="eqnum" 			/>
                              	<psdi:columndefinition description="Priority"  dataattribute="priority" 			/>
                              	<psdi:columndefinition description="Next Due Date"  dataattribute="nextdate" 			/>
                        	</psdi:tablebody>
				</psdi:table>
			</psdi:grid>
			<br>
	</psdi:grid>

</form>
<!-- end jsp\app\pm\showlist.jsp. -->
