<!-- begin jsp\app\multisite\qbe.jsp. -->
<%--
*********************************************************************************************************
Name: qbe.jsp

This page is used to search by example for a multisite.
Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ include file="../../common/system/header.jsp" %>

<form name="mainForm" method="post" action="search.jsp">

<!-- Search Grid 1 -->
<psdi:grid id="grid1"  vspacing="-19" left="17" height="450" border="true">
      <psdi:grid id="grid2" left="8"  vspacing="-3" border="true" colwidths="960">

		<psdi:grid id="grid21"  colwidths="100,100,760" form="mainForm" gridpadding="10">
		<!-- Row One -->
			<psdi:textinput label="Organization:" 			gridrow="1" gridcol="2" 	mboattribute="orgid"		mbosetid="set"	 query="true" />
			<psdi:textinput title="Organization Description"	gridrow="1" gridcol="3"  mboattribute="description"	mbosetid="set"	 displaytype="DESCRIPTION" query="true" 	/>

			<psdi:textinput  label="Site:" 				gridrow="2" gridcol="2" mboattribute="site.siteid"	mbosetid="set"  query="true"	lookup="site"  />
			<psdi:checkbox   label="Disabled?"				gridrow="3" gridcol="2" mboattribute="disabled"		mbosetid="set"  query="true"	 />
            </psdi:grid>
            <psdi:grid id="grid3" buttons="2" form="mainForm">
                  <psdi:button text="Find" 	name="commonqueryfind" default="true" />
                  <psdi:button text="Clear" 	name="commonqueryclear" />
            </psdi:grid>

      </psdi:grid>

    <%@ include file="../../common/system/querysave.jsp" %>

</psdi:grid>
</form>

<!-- end jsp\app\multisite\qbe.jsp. -->