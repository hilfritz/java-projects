<!-- begin jsp\app\tool\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">
	
	<psdi:grid id="grid2" vspacing="-3" >
		<psdi:table id="showlist"
				mbosetid="set"
				rowsperpage="20"
				startrow="0"
				scope="sacontext"
				tabletype="results"
				form="mainForm"
				>
				<psdi:tablebody norowmsg="No tools found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Tool" 		dataattribute="toolnum"  width="200"/>
					<psdi:columndefinition description="Description" dataattribute="description" width="528" />
					<psdi:columndefinition description="Vendor" dataattribute="vendor" width="200" />
				 </psdi:tablebody>

		</psdi:table>

	</psdi:grid>
	<br>
</psdi:grid>
</form>

<!-- end jsp\app\tool\showlist.jsp. -->
