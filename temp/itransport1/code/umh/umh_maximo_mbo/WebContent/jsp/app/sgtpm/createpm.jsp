<!-- begin jsp\app\sgtpm\createpm.jsp.   -->
<%--
*********************************************************************************************************
Name: createpm.jsp

PM's create associated pms page.
This page is used to

Copyright 2000 PSDI and MRO.com, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>


<!--  Equipment bean -->
<psdi:usembosetbean scope="sacontext" id="Equip" parentmbo="rec" relationship="ASSOCEQ" classname="psdi.jsp.beans.MboSetBean" />

<!--  Location bean -->
<psdi:usembosetbean scope="sacontext" id="Location" parentmbo="rec" relationship="ASSOCLOC" classname="psdi.jsp.beans.MboSetBean" />

<!-- Include handlers here -->
<psdi:handlerequest classname="psdi.jsp.app.pm.CreatePMHandler" />

<html>

<head>
<title>MAXIMO - Preventive Maintenance - Create Associated PMs</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Create Associated PMs" />
<%@ include file="../../common/system/menubar.jsp" %>
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				<li>To refine your list, enter filter criteria for the column(s) and press <b>Enter</b>
				 or click <IMG border="0" SRC="../../images/qf_find.gif">.</li>	
				<li>Select the check box for each row containing equipment and/or a location that need PMs created for them.</li>
				<li>To create associated PMs, click <b>OK</b>. </li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br><br>
<form name="mainForm" method="post" action="createpm.jsp">

			<psdi:tabgroup id="createpm" tabcount="2" type="table" param="tabletab" left="15">

								<psdi:tab
									tabid="equip"
									text="Equipment"
									href="createpm.jsp?tabletab=equip"
									default="true"/>

								<psdi:tab
									tabid="location"
									text="Location"
									href="createpm.jsp?tabletab=location"/>
					 
			</psdi:tabgroup>

<psdi:tabbody tabgroup="createpm" tabid="equip" include="createequip.jsp" />
<psdi:tabbody tabgroup="createpm" tabid="location" include="createloc.jsp" />

</form>
</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\sgtpm\createpm.jsp.   -->