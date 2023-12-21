<!-- begin jsp\app\location\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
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
					<psdi:columndefinition description="Intersection No"       	dataattribute="intersec_num"	/>
					<psdi:columndefinition description="Road Name"  	dataattribute="description"	/>
					<psdi:columndefinition description="Feeder Cable Laid"       	dataattribute="FEEDER_CABLE"	/>
					<psdi:columndefinition description="Monitoring Level"       	dataattribute="JUNC_MON_LVL"	/>
					<psdi:columndefinition description="Disabled?"       	dataattribute="disabled"		/>
					<psdi:columndefinition description="Remarks"       	dataattribute="rmk"	/>
				</psdi:tablebody>

			</psdi:table>

		</psdi:grid>
		<br>
</psdi:grid>
</form>

<!-- end jsp\app\location\showlist.jsp. -->
