<!-- begin showlist.jsp. -->

<%-- 
*********************************************************************************************************
Name: showlist.jsp
		
Display current result set in a table format

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
		 
<%@ include file="../../common/system/header.jsp" %>

<br>

<form name="mainForm" method="post" action="search.jsp?tabletab=results">

	<psdi:grid id="grid1" vspacing="-20" border="true">

		<BR><BR>

			<psdi:table id="showlist" 
				mbosetid="set" 
				scope="sacontext" 
				startrow="0"
				rowsperpage="20" 
				tabletype="results"
				form="mainForm"
				headertitle="Records">

				<psdi:tablebody norowmsg="No Contractor Schedule Found.">	
					<psdi:columndefinition columntype="results" description="Contractor"  dataattribute="LST_UID" width="300"/>
					<psdi:columndefinition description="Description"  dataattribute="description" width="628"/>
				</psdi:tablebody>

				<psdi:grid id="Tblbuttons1" buttons="1" buttonwidth="100"  form="mainForm" >
					<psdi:tablebutton text="Refine Results" buttontype="refine" default="true"/> 
				</psdi:grid>
			</psdi:table>
	<br><br><br>
	</psdi:grid>

</form>
				

<!-- end showlist.jsp. -->									
