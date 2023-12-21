<!-- begin jsp\app\emjp\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the job plans search.

author : adji
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>



<form name="mainForm" method="post" action="search.jsp?tabletab=results">
	<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true">

		<psdi:grid id="grid2" left="0" vspacing="-3">

			<psdi:table id="showlist"
				mbosetid="set"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">

				<psdi:tablebody norowmsg="No job plans found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="Job Plan"  		dataattribute="jpnum" width="100"/>
					<psdi:columndefinition description="Description"	dataattribute="description" width="*"/>
					<psdi:columndefinition description="Duration"	dataattribute="jpduration" width="100"/>
					<psdi:columndefinition description="WO Priority"	dataattribute="priority" width="100"/>
				</psdi:tablebody>

			</psdi:table>
		</psdi:grid>
		<br>
		</psdi:grid>
</form>


<!-- end jsp\app\emjp\showlist.jsp. -->
