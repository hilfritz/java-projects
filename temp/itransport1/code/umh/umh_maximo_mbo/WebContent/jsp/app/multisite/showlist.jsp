<!-- begin jsp\app\multisite\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">
    <psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="460">

          <psdi:grid id="grid2" left="0" vspacing="-3">

		<psdi:table id="showlist"
				mbosetid="set"
				rowsperpage="20"
				startrow="0"
				scope="sacontext"
				tabletype="results"
				form="mainForm"
				>
				<psdi:tablebody norowmsg="No organizations found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Organization" 		dataattribute="orgid" 	width="400" />
					<psdi:columndefinition description="Description" dataattribute="description"  	width="528"/>
				 </psdi:tablebody>

		</psdi:table>
        </psdi:grid>
<br>
</psdi:grid>
</form>

<!-- end jsp\app\multisite\showlist.jsp. -->
