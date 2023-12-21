<!-- begin jsp\app\sgtwocm\selsafety.jsp.   -->
<%--
*********************************************************************************************************
Name: selsafety.jsp

Work Order Trackings Select Safety Plan page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>


<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.sgtwocm.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  WO Safety Plans bean --%>
<psdi:usembosetbean scope="sacontext" id="SelectSafety" mboname="SAFETYPLAN" parentmbo="rec" classname="psdi.jsp.beans.MboSetBean" actionset="true"/>

<psdi:handlerequest classname="psdi.jsp.app.sgtwocm.SelSafetyHandler" />

<html>

<head>
<title>MAXIMO - Work Orders - Select Safety Plan</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>
<Script language="JavaScript">
function updateCheckBoxes()
{
	var chbx1 = document.all("3a");
	var chbx2 = document.all("3b");

	if( document.all("safety")[2].checked)
	{
		chbx1.checked = true;
		chbx2.checked = true;
	}
	else
	{
		chbx1.checked = false;
		chbx2.checked = false;
	}
}
</script>
<%-- Menu Bar --%>

<psdi:dialogtitle title="Select Safety Plans" />
<%@ include file="../../common/system/menubar.jsp" %>

<br>

<%@ include file="../../common/lookup/searchbar.jsp" %>


<% 	String reqSafety = request.getParameter("safety");
	if (Util.isNull(reqSafety))
	{
		reqSafety = "1";
	}
	String checked1 = reqSafety.equals("1") ? "Checked" : "";
	String checked2 = reqSafety.equals("2") ? "Checked" : "";
	String checked3 = "";
	String checked3a = "";
	String checked3b = "";
	if (reqSafety.equals("3"))
	{
		checked3 =  "Checked";
		checked3a = Util.isParam(request, "3a") ? "true" : "false";
		checked3b = Util.isParam(request, "3b") ? "true" : "false";
	}
	String button1 = "<input type='radio' style='border:0px' name='safety' value='1' " + checked1 + " onClick='updateCheckBoxes();'>Show All Safety Plans";
	String button2 = "<input type='radio' style='border:0px' name='safety' value='2' " + checked2 + " onClick='updateCheckBoxes();'>Show Safety Plans for the Current Work Order's Job Plan";
	String button3 = "<input type='radio' style='border:0px' name='safety' value='3' " + checked3 + " onClick='updateCheckBoxes();'>Show Safety Plans for the Current Work Order's:";
	%>
	<form name="mainForm" method="post" action="selsafety.jsp">
	
	<psdi:grid id="grid3" colwidths="20,350,120,75,100,100,215" form="mainForm" border="true" vspacing="-5">
		<psdi:label text="<%= button1 %>" gridrow="1" gridcol="2" style="promptleft" adjtop="-5" />
		<psdi:label text="<%= button2 %>" gridrow="2" gridcol="2" style="promptleft" adjtop="-5"/>

		<psdi:grid id="grid3b" colwidths="20,305,25,65,10,25,60,468" form="mainForm" >
			<psdi:label text="<%= button3 %>" gridrow="3" gridcol="2" style="promptleft" adjtop="-5"/>
			<psdi:unboundcheckbox 			  gridrow="3" gridcol="3" label="Equipment" align="left" name="3a" checked="<%= checked3a %>" />
			<psdi:unboundcheckbox 			  gridrow="3" gridcol="6" label="Location" 	align="left" name="3b" checked="<%= checked3b %>" />
		</psdi:grid>

		<psdi:grid id="Tblbuttons1" buttons="1" form="mainForm" >
			<psdi:button text="Refresh" name="submit"/>
		</psdi:grid>

	</psdi:grid>	

	<br>

	<psdi:table id="select_table"
			mbosetid="SelectSafety"
			scope="sacontext"
			rowsperpage="20"
			tabletype="lookup"
			form="mainForm"
			width="980" >

			<psdi:tablebody norowmsg="No safety plans found." returnattribute="safetyplanid" enablefilter="open">
				<psdi:columndefinition description="Safety Plan" 	dataattribute="safetyplanid" width="200"/>
		   		<psdi:columndefinition description="Description" 	dataattribute="description" />
			</psdi:tablebody>

		<psdi:grid id="Tblbuttons3" buttons="1" form="mainForm">
	 		<psdi:button text="Cancel" name="cancel" />
		</psdi:grid>
	</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\app\sgtwocm\selsafety.jsp.   -->