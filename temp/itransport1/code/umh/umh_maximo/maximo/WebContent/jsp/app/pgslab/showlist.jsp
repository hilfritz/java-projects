<!-- begin jsp\app\emlab\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

author : adji
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true">
	<psdi:grid id="grid2"  left="0" vspacing="-3">
		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">

			<psdi:tablebody norowmsg="No labor records found."	enablefilter="true">
				<psdi:columndefinition columntype="results" description="Labor" dataattribute="laborcode"	/>
				<psdi:columndefinition description="Name"  dataattribute="name"		/>
				<psdi:columndefinition description="Type"  dataattribute="type"		/>
				<psdi:columndefinition description="Address"  dataattribute="address1"		/>
				<psdi:columndefinition description="Postal Code"  dataattribute="address4"		/>
				<psdi:columndefinition description="Mobile Phone"  dataattribute="mobilephone"		/>
				<psdi:columndefinition description="Direct Phone"  dataattribute="phonenum"		/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>

<!-- end jsp\app\emlab\showlist.jsp. -->
