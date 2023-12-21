<!-- begin jsp\app\gleqpt\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

author : adji.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" border="true" height="450"	>
	<psdi:grid id="grid2" vspacing="-3" left="0">
	
		<psdi:table id="showlist"
			mbosetid="set"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody norowmsg="No equipment records found."	enablefilter="true">
			  	<psdi:columndefinition columntype="results" description="Equipment"  dataattribute="eqnum" />
			 	<psdi:columndefinition description="Description"  dataattribute="description"	/>
				<psdi:columndefinition description="Type"  dataattribute="eqpt_typ"	/>
				<psdi:columndefinition description="Asset"  dataattribute="assetnum"	/>
				<psdi:columndefinition description="Serial No"  dataattribute="serialnum"	/>
				<psdi:columndefinition description="Brand Name"  dataattribute="BRND_NAM"	/>
				<psdi:columndefinition description="Location"  dataattribute="location"	/>

			</psdi:tablebody>

		</psdi:table>

	</psdi:grid>
	<br>
</psdi:grid>
</form>

<!-- end jsp\app\gleqpt\showlist.jsp. -->
