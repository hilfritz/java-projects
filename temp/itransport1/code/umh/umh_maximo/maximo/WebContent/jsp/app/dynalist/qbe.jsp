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

	<psdi:grid id="grid1"  vspacing="-19" border="true">

		<br>
		<psdi:grid id="grid2"  border="true">                         
	
			<psdi:grid id="grid3" colwidths="165,500"  form="mainForm" >

				
<psdi:textinput label="Modified_dt:" gridrow="10" gridcol="2" mboattribute="MODIFIED_DT" mbosetid="set" displaytype="DATETIME" lookup="datelookup" query="true"/>
<psdi:textinput label="Modified_by:" gridrow="11" gridcol="2" mboattribute="MODIFIED_BY" mbosetid="set" query="true"/>
<psdi:textinput label="Description:" gridrow="2" gridcol="2" mboattribute="DESCRIPTION" mbosetid="set" displaytype="DESCRIPTION" lookup="longdesc" query="true"/>
<psdi:textinput label="List_name:" gridrow="4" gridcol="2" mboattribute="LIST_NAME" mbosetid="set" query="true"/>
<psdi:textinput label="Siteid:" gridrow="5" gridcol="2" mboattribute="SITEID" mbosetid="set"lookup="site"	menutype="normal" applink="site" query="true"/>
<psdi:textinput label="Value:" gridrow="6" gridcol="2" mboattribute="VALUE" mbosetid="set" query="true"/>
<psdi:textinput label="List_type:" gridrow="7" gridcol="2" mboattribute="LIST_TYPE" mbosetid="set" query="true"/>
<psdi:textinput label="Orgid:" gridrow="8" gridcol="2" mboattribute="ORGID" mbosetid="set" query="true"/>
<psdi:textinput label="Disabled?" gridrow="9" gridcol="2" mboattribute="DISABLED" mbosetid="set" displaytype="YORN" query="true"/>
<psdi:textinput label="Name:" gridrow="1" gridcol="2" mboattribute="NAME" mbosetid="set" query="true"/>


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