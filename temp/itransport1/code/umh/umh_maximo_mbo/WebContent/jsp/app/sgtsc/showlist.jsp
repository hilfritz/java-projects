<!-- begin jsp\app\sgtsc\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the service contracts search.

author : adji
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
				
				<psdi:columndefinition columntype="results" description="System ID" dataattribute="contract" width="10%"/>
				<psdi:columndefinition description="Contract No" dataattribute="VENDORSCONTRACTNUM" width="10%"/>
				<psdi:columndefinition description="Contract Type" dataattribute="CONTRACTTYPE" width="5%"/>
				<psdi:columndefinition description="Description" dataattribute="Description" width="45%"/>
				<psdi:columndefinition description="Contractor" dataattribute="vendor" width="20%"/>
				<psdi:columndefinition description="Contract Sum" dataattribute="amt" width="10%"/>
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>

</form>


<!-- end jsp\app\sgtsc\showlist.jsp. -->
