



<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.wotrack.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<%--  Result set, Workorder, query, bookmark, userprefs beans --%>
<psdi:standardappsets mboname="WORKORDER" recordclass="psdi.jsp.app.wotrack.WorkOrderBean" actionclass="psdi.jsp.app.wotrack.Actions" />



	<!-- Handler for page -->
	<psdi:handlerequest classname="psdi.jsp.app.wotrack.mycustompage" />



<html>

<head>
<title>MAXIMO - Work Order - My custom Page</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>



<%-- Menu Bar --%>
<psdi:dialogtitle title="My Custom Page" />

<%@ include file="../../common/system/menubar.jsp" %><%@ include file="tabbar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<h3>Mycustom Help</h3>
			</td>
		</tr>
	</table>
</psdi:helpgrid>


<form name="mainForm" method="post" action="mycustompage.jsp">

<psdi:grid id="grid4"  border="true" >

		
	<psdi:grid id="grid7" buttons="2" form="mainForm" >
		<psdi:button text="OK" 		name="ok" 		default="true"/>
	 	<psdi:button text="Cancel" 	name="cancel" />
	</psdi:grid>
	
</psdi:grid>
	
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\sgtwocm\moveeq.jsp.   -->