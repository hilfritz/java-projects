<!-- begin jsp\app\rfq\changestatus.jsp -->

<%-- 
*************************************************************************************
Name: changestatus.jsp

This page allows the user to change the status of RFQs.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*,  java.util.* "%>

<%@ include file="../../common/system/header.jsp" %>


<psdi:usembosetbean	id="virtualset" parentmbo="rec"	relationship="RFQCHANGESTATUS" actionset="true" />

<psdi:handlerequest classname="psdi.jsp.common.purchasing.ChangeStatusHandler" />

<html>
<head>
	<title>MAXIMO - Request for Quotation - Change Status</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Change Status"  height="280" width="510"/> 

<%@ include file="../../common/system/menubarpopup.jsp" %>

<br>

<form name="mainForm" method="post" action="changestatus.jsp">

<psdi:grid id="grid1" border="true" height="75" colwidths="480">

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
		<psdi:grid id="grid2" colwidths="20,420,20" form="mainForm" border="true" vspacing="-20" > 	
			<psdi:label style="promptleft" adjtop="0" gridrow="1" gridcol="2" text="<%= \"Change Status for \" + count + \" Request for Quotations.\" %>"  adjtop="-5"/>
		</psdi:grid>
<%
	}
 else
 	{ 
 %>
 		<psdi:grid id="grid3" colwidths="130,40,100,190" form="mainForm" border="true" vspacing="-20"> 	
			<psdi:label	text="RFQ:" 				gridrow="1" gridcol="1" />
			<psdi:value mboattribute="rfqnum"		gridrow="1" gridcol="2" mbosetid="rec" />
			<psdi:label	text="Description:" 		gridrow="1" gridcol="3" />
			<psdi:value mboattribute="description"	gridrow="1" gridcol="4" mbosetid="rec" />	
			<psdi:label	text="Current Status:" 		gridrow="2" gridcol="1" />
			<psdi:value mboattribute="status"		gridrow="2" gridcol="2" mbosetid="rec" />	    
		</psdi:grid>
<%
	}
%>
	
<br><br>
		
<psdi:grid id="grid4" colwidths="140,5,300" height="80" form="mainForm" vspacing="-20">
	<psdi:changestatuscombobox label="New Status:"	      	gridrow="1" gridcol="2"		mbosetid="virtualset"	mboattribute="status"  width="185"/>
	<psdi:textinput label="Date Changed:"		gridrow="2" gridcol="2"		mbosetid="virtualset"	mboattribute="statusdate"	displaytype="DATETIME"	lookup="datelookup" />
	<psdi:textinput label="Memo:"				gridrow="3" gridcol="2"		mbosetid="virtualset"	mboattribute="memo"		displaytype="DESCRIPTION" />
</psdi:grid>
		
	
<psdi:grid id="grid5" buttons="2" colwidths="480" form="mainForm" > 
	<psdi:button text="OK" name="savestatus" default="true"   />
 	<psdi:button text="Cancel" name="cancelstatus" />
</psdi:grid>

</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\rfq\changestatus.jsp -->
