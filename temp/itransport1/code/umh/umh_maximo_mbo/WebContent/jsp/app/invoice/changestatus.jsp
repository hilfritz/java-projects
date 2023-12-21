<!-- begin jsp\app\invoice\changestatus.jsp -->
<%-- 
*************************************************************************************
Name: changestatus.jsp

This page allows the user to change the status of invoices.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*,  java.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean	id="virtualset" parentmbo="rec"	relationship="INVOICECHANGESTATUS" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.common.purchasing.ChangeStatusHandler" />

<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Invoice - Change Status</title>
</head>

<body>

<psdi:dialogtitle title="Change Status" height="280" width="510"/> 


<%@ include file="../../common/system/menubarpopup.jsp" %>

<br>

<form name="mainForm" method="post" action="changestatus.jsp">

<psdi:grid id="grid1" border="true" height="75" colwidths="480" >
<br><br>
<%
	boolean isSet = psdi.jsp.common.purchasing.ChangeStatusHandler.isSet(pageContext);
	if (isSet)
	{
		MboSetBean set = Util.getResultSetBean(pageContext);
		Vector selected = set.getSelection();
		int count = selected.size();
		if(count==0)
		{
			count=set.count();
		}
%>
		<psdi:grid id="grid2a" colwidths="20,420,20" form="mainForm" border="true" vspacing="-20" > 	
			<psdi:label style="promptleft" gridrow="1" gridcol="2" text="<%= \"Change Status for \" + count + \" Invoices.\" %>"  adjtop="-5"/>
		</psdi:grid>
<%
	}
 else
 	{ 
 %>
 		<psdi:grid id="grid2b" colwidths="130,40,100,190" form="mainForm" border="true" vspacing="-20" > 	
			<psdi:label	text="Invoice:" 			gridrow="1" gridcol="1" />
			<psdi:value mboattribute="invoicenum"	gridrow="1" gridcol="2" 	mbosetid="rec" />
			<psdi:label	text="Description:" 		gridrow="1" gridcol="3" />
			<psdi:value mboattribute="description"	gridrow="1" gridcol="4" 	mbosetid="rec" />	
			<psdi:label	text="Current Status:" 		gridrow="2" gridcol="1" />
			<psdi:value mboattribute="status"		gridrow="2" gridcol="2" 	mbosetid="rec" />	    
		</psdi:grid>
<%
	}
%>
	
	
<psdi:grid id="grid3" colwidths="140,5,300" height="100" form="mainForm" >
	
	<psdi:changestatuscombobox label="New Status:"		gridrow="1" gridcol="2"			mbosetid="virtualset"	mboattribute="Status"  width="280"/>
	<psdi:textinput label="Date Changed:"	gridrow="2" gridcol="2"			mbosetid="virtualset"	mboattribute="statusdate"	displaytype="DATETIME"	lookup="datelookup" />
	<psdi:textinput label="Memo:"			gridrow="3" gridcol="2"			mbosetid="virtualset"	mboattribute="Memo"			displaytype="DESCRIPTION" />
	<psdi:checkbox label="Close PO:"		gridrow="4" gridcol="2"			mbosetid="virtualset"	mboattribute="poclose"/>
</psdi:grid>
		
		
<psdi:grid id="grid4" colwidths="480" buttons="2" form="mainForm" > 
	<psdi:button text="OK" name="savestatus" default="true"  />
 	<psdi:button text="Cancel" name="cancelstatus" />
</psdi:grid>

</psdi:grid>

</form>
</body>
</html>


<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\invoice\changestatus.jsp -->
