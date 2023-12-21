<!-- begin jsp\app\tool\qbe.jsp. -->
<%-- 
*********************************************************************************************************
Name: qbe.jsp
		
This page is used to search by example for a Tool.  It is the main page of the Tool search.

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true">

	<psdi:grid id="grid2" vspacing="-3" colwidths="175,115,300,370"  border="true" form="mainForm" >
		<!-- Row One -->			
		<psdi:textinput label="Tool:" 			gridrow="1" gridcol="2" 		mboattribute="toolnum"		mbosetid="set"	    query="true"  />
		<psdi:textinput title="Tool Description"	gridrow="1" gridcol="3"  	mboattribute="description"	mbosetid="set"	    query="true"    displaytype="DESCRIPTION"  />
		<psdi:textinput label="Vendor:" 			gridrow="2" gridcol="2" 		mboattribute="vendor"		mbosetid="set"	    query="true" 	lookup="companies" menutype="normal" applink="company" />
		
	
		<psdi:grid id="grid3" buttons="2" form="mainForm"  top="55"> 
			<psdi:button text="Find" 	name="commonqueryfind" default="true"/>
			<psdi:button text="Clear" 	name="commonqueryclear"/>
		</psdi:grid>
			
</psdi:grid>

<!-- Save Query Grid -->
<%@ include file="../../common/system/querysave.jsp" %>	

</psdi:grid>
</form>

<!-- end jsp\app\tool\qbe.jsp. -->