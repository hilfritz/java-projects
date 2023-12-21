<!-- begin jsp\app\inventor\rectrans.jsp. -->

<%-- 
*********************************************************************************************************
Name: rectrans.jsp
		
Receipts and Transactions for Inventory

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ include file="../../common/system/header.jsp" %>

<psdi:grid id="grid2" left="16" vspacing="1" border="true">


<!--  Receipts and Transactions Table --> 

<psdi:table id="rec_table" 
	mbosetid="rectrans"
	scope="sacontext" 
	startrow="0" 
	rowsperpage="6" 
	title="Receipts And Transactions"
	width="970">
	
	
	
<psdi:tablebody norowmsg="No Receipts and Transactions Found.">  					      
	<psdi:columndefinition description="Issue Type"  						dataattribute="issuetype"/> 
    <psdi:columndefinition description="Actual Date"  						dataattribute="actualdate"/>
    <psdi:columndefinition description="Quantity"  							dataattribute="quantity"/>
    <psdi:columndefinition description="Loaded Cost"  						dataattribute="loadedcost"/>
    <psdi:columndefinition description="Purchase Order"  					dataattribute="ponum"/>
    <psdi:columndefinition description="From Location"  					dataattribute="fromstoreloc"/>
    <psdi:columndefinition description="To Location"  						dataattribute="tostoreloc"/>
	
</psdi:tablebody>


	

</psdi:table>
<br><br>


</psdi:grid> 

<!-- end jsp\app\inventor\rectrans.jsp. -->