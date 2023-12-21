<!-- begin jsp\app\invoice\copypoline.jsp.   -->
<%--
*********************************************************************************************************
Name: copypoline.jsp

Copy polines to invoice page.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="512kb" autoFlush="true" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.invoice.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!-- polines bean -->
<psdi:usembosetbean scope="sacontext" id="polines" 		parentmbo="rec"	relationship="POLINE" 		classname="psdi.jsp.beans.MboSetBean" orderby="ponum, polinenum" actionset="true"/>

<!-- matrectrans bean -->
<psdi:usembosetbean scope="sacontext" id="materials" 	parentmbo="rec"	relationship="POMATRECTRANS" 	classname="psdi.jsp.beans.MboSetBean" orderby="ponum, polinenum" actionset="true"/>

<!-- servrectrans bean -->
<psdi:usembosetbean scope="sacontext" id="services" 	parentmbo="rec"	relationship="POSERVRECTRANS" classname="psdi.jsp.beans.MboSetBean" orderby="ponum, polinenum" actionset="true"/>


<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.invoice.CopyPOLinesHandler" />

<html>

<head>
<title>MAXIMO - Invoices - Copy PO Lines</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<psdi:dialogtitle title="Copy PO Lines" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<%@ include file="../../common/lookup/searchselectallhelp.jsp" %>
<br>

<form name="mainForm" method="post" action="copypoline.jsp">
<table border="0" cellspacing="0" cellpadding="0" width="97%" align="center" style="position:relative;top=-15">
	<tr>
		<td align="left">
			<psdi:tabgroup id="copypoline" tabcount="3" type="table" param="tabletab" width ="335">

			<psdi:tab
					width = "100"
					default="true"
					tabid="polines"
	 				text="PO Lines"
					href="copypoline.jsp?tabletab=polines" />

			   <psdi:tab
					width = "100"
					tabid="materials"
					text="Materials"
					href="copypoline.jsp?tabletab=materials" />

				<psdi:tab
					width = "100"
					tabid="services"
					text="Services"
					href="copypoline.jsp?tabletab=services" />

				
			</psdi:tabgroup>
		</td>
	</tr>
</table>


<psdi:tabbody tabgroup="copypoline" tabid="materials" include="materials.jsp" />
<psdi:tabbody tabgroup="copypoline" tabid="services" 	include="services.jsp"/>
<psdi:tabbody tabgroup="copypoline" tabid="polines" 	include="polines.jsp" />


</form>


</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\invoice\copypoline.jsp.   -->