<!-- begin jsp\app\tstloc\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

author : adji
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
	<psdi:standardappsets mboname="LOCATIONS"  orderby="location" actionclass="psdi.jsp.app.location.Actions"/>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19"  height="450"	border="true">
		<psdi:grid id="grid2" vspacing="-3">
			<psdi:table id="showlist"
				mbosetid="set"
				scope="sacontext"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">

				<psdi:tablebody norowmsg="No locations found."		enablefilter="true">
					<psdi:columndefinition columntype="results" description="Traffic Signal ID" 		dataattribute="location"	/>
					<psdi:columndefinition description="Intersection No"       	dataattribute="INTERSEC_NUM"	/>
					<psdi:columndefinition description="Description"  	dataattribute="description"	/>
					<psdi:columndefinition description="Lease Line No"       	dataattribute="LEASE_LINE_NUM"	/>
					<psdi:columndefinition description="Junction Type"       	dataattribute="JUNC_TYP"	/>
					<psdi:columndefinition description="Controller Type"       	dataattribute="CTLR_TYP"	/>
					<psdi:columndefinition description="Last Re-cabling Date"       	dataattribute="RECABLING_DT"	/>
				</psdi:tablebody>

			</psdi:table>

		</psdi:grid>
		<br>
</psdi:grid>
</form>

<!-- end jsp\app\tstloc\showlist.jsp. -->
