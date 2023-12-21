<!-- begin jsp\app\glloc\showlist.jsp. -->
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
					<psdi:columndefinition columntype="results" description="Location" 		dataattribute="location"	/>
					<psdi:columndefinition description="Description"  	dataattribute="description"	/>
					<psdi:columndefinition description="Lease Line No"       	dataattribute="LEASE_LINE_NUM"	/>
					<psdi:columndefinition description="Asset Code"       	dataattribute="ASSET_NUM"	/>
					<psdi:columndefinition description="Power Supply Account No"       	dataattribute="PUB_ACC_NUM"	/>
					<psdi:columndefinition description="Commisioning Date"       	dataattribute="COMM_DT"	/>
				</psdi:tablebody>

			</psdi:table>

		</psdi:grid>
		<br>
</psdi:grid>
</form>

<!-- end jsp\app\glloc\showlist.jsp. -->
