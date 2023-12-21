<!-- begin jsp\app\receipts\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

Correct comment needed here.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>



<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" height="450" border="true" form="mainForm">

	<psdi:grid id="grid2" vspacing="-3" form="mainForm">

		<psdi:table id="showlist"
				mbosetid="set"
				rowsperpage="20"
				tabletype="results"
				form="mainForm">

				<psdi:tablebody norowmsg="No POs found." enablefilter="true">
					<psdi:columndefinition columntype="results" description="PO" 	 dataattribute="ponum" width="100" />
					<psdi:columndefinition description="Description" dataattribute="description" width="630" />
					<psdi:columndefinition description="PO Status" dataattribute="status"  width="100"/>
					<psdi:columndefinition description="Receipt Status" dataattribute="receipts" width="120"/>
					<psdi:columndefinition description="Vendor" dataattribute="vendor" width="80"/>
				</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
<br>	
</psdi:grid>
</form>


<!-- end jsp\app\receipts\showlist.jsp. -->
