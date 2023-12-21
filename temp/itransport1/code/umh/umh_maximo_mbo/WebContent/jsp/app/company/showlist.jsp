<!-- begin jsp\app\company\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the companies search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1" vspacing="-19" left="17" border="true" height="460">

	<psdi:grid id="grid2" left="0" vspacing="-3">

		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm">


			<psdi:tablebody norowmsg="No companies found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Company"  dataattribute="company" />
				<psdi:columndefinition description="Description"  dataattribute="name"  width="464"/>
				<psdi:columndefinition description="Parent"  dataattribute="parentcompany" />
				<psdi:columndefinition description="Company Type"  dataattribute="type"  width="80"/>
				<psdi:columndefinition description="Currency"  dataattribute="currencycode" />
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>
</form>
<!-- end jsp\app\company\showlist.jsp. -->
