<!-- begin jsp\app\serv\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a service contract.  It is the main page of the service contract search.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>



<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<psdi:grid id="grid1" left="17" vspacing="-19" height="450" border="true">

		<psdi:grid id="grid2"  vspacing="-3" colwidths="180,100,10,670" form="mainForm" gridpadding="10" border="true">
			<psdi:textinput label="Contract:"					gridrow="1" gridcol="2"		mbosetid="set"		mboattribute="contract"				query="true" 	displaytype="DEFAULT"/>
			<psdi:textinput 								gridrow="1" gridcol="4"		mbosetid="set"		mboattribute="description"			query="true" 	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Vendor:"					gridrow="2" gridcol="2"		mbosetid="set"		mboattribute="vendor"				query="true"	displaytype="DEFAULT"	 lookup="companies" menutype="normal" applink="company" />
			<psdi:textinput 								gridrow="2" gridcol="4"		mbosetid="set"		mboattribute="companies.name"			query="true" 	displaytype="DESCRIPTION"/>
			<psdi:textinput label="Equipment:"					gridrow="3" gridcol="2"		mbosetid="set"		mboattribute="eqnum"				query="true"   displaytype="DEFAULT"	lookup="equipment" menutype="eqloc" applink="equipmnt"/>
			<psdi:textinput 								gridrow="3" gridcol="4"		mbosetid="set"		mboattribute="equipment.description"	query="true" 	displaytype="DESCRIPTION"	/>
			<psdi:textinput label="Vendor's Reference Number:"	gridrow="4" gridcol="2"		mbosetid="set"		mboattribute="vendorscontractnum"		query="true" 	displaytype="DEFAULT"/>

			<psdi:grid id="grid3" buttons="2" form="mainForm"  top="95">
				<psdi:button text="Find" 	name="commonqueryfind" default="true"/>
				<psdi:button text="Clear" 	name="commonqueryclear"/>
			</psdi:grid>

		</psdi:grid>

		<%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>


<!-- end jsp\app\serv\qbe.jsp. -->