<!-- begin jsp\app\fincntrl\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Show's the results for hte search criteria.

Copyright 2000-2002 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

    <psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="460">

          <psdi:grid id="grid2" left="0" vspacing="-3">


			<psdi:table id="showlist"
				mbosetid="set"
				scope="sacontext"
				startrow="0"
				rowsperpage="20"
				tabletype="results"
				form="mainForm"
				headertitle="Projects">


				<psdi:tablebody norowmsg="No projects found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Project"  dataattribute="projectid" width="100"/>
					<psdi:columndefinition description="Description"  dataattribute="description"  width="728"/>
					<psdi:columndefinition description="Status"	dataattribute="fcstatus" width="100"/>

				</psdi:tablebody>

			</psdi:table>
        </psdi:grid>
<br>
</psdi:grid>
</form>


<!-- end jsp\app\fincntrl\showlist.jsp. -->
