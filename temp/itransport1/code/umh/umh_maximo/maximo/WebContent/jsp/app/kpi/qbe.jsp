<!-- begin qbe.jsp. -->
<%-- 
*********************************************************************************************************
Name: qbe.jsp
		
This page is used to search by example.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

	<psdi:grid id="grid1"  left="17" height="375" vspacing="-19" border="true">

		<br>
		<psdi:grid id="grid2"  border="true">                         
	
			<psdi:grid id="grid3" colwidths="165,90,100,195,150,180"	  form="mainForm" >
				<psdi:textinput label="KPI Name:" gridrow="1" gridcol="2" mboattribute="KPINAME"  mbosetid="set" query="true"/>
				<psdi:textinput gridrow="1" gridcol="3" mboattribute="DESCRIPTION" mbosetid="set" displaytype="DESCRIPTION" lookup="longdesc" query="true"/>		
				<psdi:textinput label="Created On:" gridrow="1" gridcol="6" lookup="datelookup" mboattribute="kpidate" mbosetid="set" query="true"/>
				<psdi:textinput label="Created By:" gridrow="2" gridcol="2" mboattribute="owner" mbosetid="set" query="true" lookup="laboronly" applink="labor" menutype="normal"/>				
			</psdi:grid>
	
			<psdi:grid id="grid6" buttons="2" form="mainForm" > 															 
				<psdi:button text="Find" name="commonqueryfind" default="true" />
		 		<psdi:button text="Clear" name="commonqueryclear" />		
			</psdi:grid>				
		</psdi:grid>
	
	<%@ include file="../../common/system/querysave.jsp" %>

	</psdi:grid>
</form>

<!-- end qbe.jsp. -->