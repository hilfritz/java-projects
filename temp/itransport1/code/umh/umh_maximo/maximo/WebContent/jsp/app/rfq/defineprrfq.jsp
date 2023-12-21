<!-- begin jsp\app\rfq\defineprrfq.jsp   -->
<%-- 
*********************************************************************************************************
Name: defineprrfq.jsp

Define PR to RFQ Form.
This page is used to provide...

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.rfq.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
		 
<%@ include file="../../common/system/header.jsp" %>


<html>
<head>
<title>MAXIMO - Request for Quotation - Define PR to RFQ</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>   
 
<body>
<psdi:dialogtitle title="Define PR to RFQ" /> 
<%@ include file="../../common/system/menubar.jsp" %>

<table width="100%" cellspacing="0" cellpadding="0" border="0">
		
		<tr> <!--  row 1 swirl + first line of navbar -->
		<td class="navrow" rowspan="2" width="5%" colspan="1" align="left">
			<img src="../../images/img_logo_4i.gif" valign="bottom" align="left"    
			vspace="0" hspace="0">
		</td>
		
		<td class="navrow" align="left">
			Define PR to RFQ
		</td>

		<td class="navrow" valign="bottom" width="15%">
			<table width="50%" cellspacing="0" cellpadding="0" border="0" align="right">
				<tr>  
					<td class="navmenu" valign="bottom">
						<img src="../../images/img_header_curve.gif" valign="bottom" align="left"   
							vspace="0" hspace="0">
					</td>
					<td class="navmenu">
						<a class="powerwhite" target="Help" href="../../help/main/mainhelp.htm">
						Help</a>
					</td>
				</tr>
			</table>
		</td>
	</tr>
	
	<tr>	<!-- Row 2 for messages and logo -->
		<td class="navrow"  colspan="3" align="right">
			<img src="../../images/img_logo_maximo.gif" valign="bottom" align="right" 
			vspace="0" hspace="0">
		</td>
	</tr>
</table>

<!-- navbar -->

<form name="mainForm" method="post" action="main.jsp">


</form>
		
</body>     
</html>      
 
<%@ include file="../../common/system/footer.jsp" %>		
<!-- end jsp\app\rfq\defineprrfq.jsp   -->