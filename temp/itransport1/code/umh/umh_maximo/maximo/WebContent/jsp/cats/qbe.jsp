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

				{0}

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