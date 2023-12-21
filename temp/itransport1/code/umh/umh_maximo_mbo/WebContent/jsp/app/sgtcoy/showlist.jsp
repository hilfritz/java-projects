<!-- begin jsp\app\sgtcoy\showlist.jsp. -->
<%--
*********************************************************************************************************
Name: showlist.jsp

This is the results page for the companies search.

author : adji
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
				<psdi:columndefinition description="Description"  dataattribute="name"  />
				<psdi:columndefinition description="Contact Person"  dataattribute="contact"  />
				<psdi:columndefinition description="Company Phone"  dataattribute="phone"  />
				<psdi:columndefinition description="Company Fax"  dataattribute="fax"  />
				<psdi:columndefinition description="Company Email"  dataattribute="address5"  />
			</psdi:tablebody>

		</psdi:table>
	</psdi:grid>
	<br>
</psdi:grid>
</form>
<!-- end jsp\app\sgtcoy\showlist.jsp. -->
