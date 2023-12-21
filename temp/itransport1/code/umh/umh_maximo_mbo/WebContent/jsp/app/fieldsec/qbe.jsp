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

	<psdi:grid id="grid1"  vspacing="-19" left="17" height="470" border="true">
	
<br>
		<psdi:grid id="grid3" vspacing="-11" form="mainForm">	
							
			<psdi:grid id="grid4" colwidths="140,50,130,100,120,148,100,173" form="mainForm" border="true"> 			
				<psdi:textinput label="Organization ID:" gridrow="1" gridcol="2" mboattribute="bygroup.orgid" mbosetid="set" query="true" />
				<psdi:textinput label="Site ID:" gridrow="1" gridcol="4" mboattribute="bygroup.siteid" mbosetid="set" query="true" />
				<psdi:textinput label="Table Name:" gridrow="1" gridcol="6" mboattribute="tbname" mbosetid="set" query="true" />
			</psdi:grid>
			<br>
			<psdi:grid id="grid5"  colwidths="140,100,130,50,120,148,100,173" form="mainForm" border="true" title="By Group Security"> 			
				<psdi:textinput label="Group:" gridrow="1" gridcol="2" mboattribute="bygroup.grpname" mbosetid="set" size="50" query="true"/>
				<psdi:textinput label="Field Name:" gridrow="2" gridcol="2" mboattribute="bygroup.fieldname" mbosetid="set" size="50" query="true"/>
				<psdi:textinput label="Field Attribute:" gridrow="3" gridcol="2" mboattribute="bygroup.fieldattrib" mbosetid="set" size="50" query="true"/>
			</psdi:grid>
			<br>
			<psdi:grid id="grid6"  colwidths="140,100,130,50,120,148,100,173" form="mainForm" border="true" title="By User Security"> 			
				<psdi:textinput label="User ID:" gridrow="1" gridcol="2" mboattribute="byuser.username" mbosetid="set" size="50" query="true"/>
				<psdi:textinput label="Field Name:" gridrow="2" gridcol="2" mboattribute="byuser.fieldname" mbosetid="set" size="50" query="true"/>
				<psdi:textinput label="Field Attribute:" gridrow="3" gridcol="2" mboattribute="byuser.fieldattrib" mbosetid="set" size="50" query="true"/>
			</psdi:grid>
			
			<psdi:grid id="grid7" buttons="2" form="mainForm" > 																		 
				<psdi:button text="Find" name="commonqueryfind" default="true" />
		 		<psdi:button text="Clear" name="commonqueryclear" />		
			</psdi:grid>				
			<%@ include file="../../common/system/querysave.jsp" %>
		</psdi:grid>	
	
</psdi:grid>	
</form>

<!-- end qbe.jsp. -->