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
				
					<psdi:columndefinition description="Disabled"       	dataattribute="disabled"		/>
	
					<psdi:columndefinition columntype="results" description="TS ID" 		dataattribute="location"	/>
					<psdi:columndefinition description="Intersection No"       	dataattribute="intersec_num"	/>
					<psdi:columndefinition description="Location Description"  	dataattribute="description"	/>
					<psdi:columndefinition description="YES Last Entered Start Date"       	dataattribute="Y_Start_last"	/>
					<psdi:columndefinition description="YES Last Entered End Date"       	dataattribute="Y_End_last"	/>
					<psdi:columndefinition description="NO Last Entered Date"       	dataattribute="N_Date_last"	/>
					<psdi:columndefinition description="Last Entered Loops Reinstatement Date"       	dataattribute="LST_REINST_DT"	/>
					
					<psdi:columndefinition sortable="false" showfilterfield="true" description="Earliest Parent WO"       	dataattribute="ROAR_WO_LOC.parent"		/>


				</psdi:tablebody>

			</psdi:table>

		</psdi:grid>
		<br>
</psdi:grid>
</form>

<!-- end jsp\app\location\showlist.jsp. -->
