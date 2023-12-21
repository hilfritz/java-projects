<!-- begin showlist.jsp. -->

<%-- 
*********************************************************************************************************
Name: showlist.jsp
		
Display current result set in a table format

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
		 
<%@ include file="../../common/system/header.jsp" %>

<br>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">
<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" vspacing="-3" >
			<psdi:table id="showlist" 
				mbosetid="set" 
				scope="sacontext" 
				startrow="0"
				rowsperpage="20" 
				tabletype="results"
				form="mainForm"
				headertitle="Records">

				<psdi:tablebody norowmsg="No Work Orders Found." enablefilter="true">	
					<psdi:columndefinition columntype="results" description="KPI Name"  dataattribute="KPINAME" width="300"/>
					<psdi:columndefinition description="Description"  dataattribute="description" width="628"/>
				</psdi:tablebody>
				
			</psdi:table>
	</psdi:grid>
 </psdi:grid>
</form>
				

<!-- end showlist.jsp. -->									
