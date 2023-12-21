<!-- begin jsp\app\serv\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the service contracts search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ include file="../../common/system/header.jsp" %>


<form name="mainForm" method="post" action="search.jsp?tabletab=results">

<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true">
	<psdi:grid id="grid2" vspacing="-3" >

		<psdi:table id="showlist"
			mbosetid="set"
			scope="sacontext"
			rowsperpage="20"
			tabletype="results"
			form="mainForm"
			>

			<psdi:tablebody norowmsg="No service contracts found." enablefilter="true">
				<psdi:columndefinition columntype="results" description="Contract"  dataattribute="contract" width="400"/>
				<psdi:columndefinition description="Description"  dataattribute="description" width="528"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>


<!-- end jsp\app\serv\showlist.jsp. -->
