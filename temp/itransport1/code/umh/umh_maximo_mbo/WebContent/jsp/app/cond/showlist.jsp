<!-- begin jsp\app\cond\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1"  vspacing="-19" border="true"  height="450"	left="17"	>
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="showlist"
			mbosetid="set"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody norowmsg="No measure points found."	enablefilter="true">
			  	<psdi:columndefinition columntype="results" description="Point"  			dataattribute="pointnum"		/>
			  	<psdi:columndefinition description="Description"  					dataattribute="description"		/>
				<psdi:columndefinition description="Point Name"  					dataattribute="pointname"		/>
				<psdi:columndefinition description="Equipment"  					dataattribute="eqnum"			/>
				<psdi:columndefinition description="Location"  						dataattribute="location"	 sortable="false"/>
				<psdi:columndefinition description="PM"  							dataattribute="pmnum"			/>

			</psdi:tablebody>
		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>
</form>

<!-- end jsp\app\cond\showlist.jsp. -->
