<!-- begin jsp\common\lookup\longdesc.jsp   -->
<%--
*********************************************************************************************************
Name: longdesc.jsp

This page is used to create, edit and display long descriptions.

Copyright MRO Software, Inc.
*********************************************************************************************************
--%>

<%-- Every application page should include the following 2 directives first --%>
<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* " %>

<%@ include file="../../common/system/header.jsp" %>


<psdi:handlerequest classname="psdi.jsp.common.Longdesc" />

<html>
<head>
		<title>MAXIMO - Long Description</title>
		<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Long Description" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" >
<psdi:grid id="main" height="560" left="15" border="true" form="mainForm" vspacing="-10">

	<%
		LongdescState ldstate = (LongdescState)saContext.getValue("longdesc_State");
	%>
	<psdi:grid id="descgrid" colwidths="800" left="25" border="false" form="mainForm">
		<psdi:label gridrow="1" gridcol="1" style="promptleft" text="<%= (ldstate.getMboSetBean()).getString( ldstate.getMboAttribute() ) %>" />
	</psdi:grid>

	<CENTER>
	<BR>
	<TEXTAREA class="longdesc" id="longdesc" name="longdesc" ROWS="34" COLS="120" ><%= (String)saContext.getValue("returnlongdesc")%></TEXTAREA>
	</CENTER>


	<%
		if(ldstate.isReadOnly())
		{
		%>
		<psdi:grid id="buttons" form="mainForm" buttons="1">
		 	<psdi:button text="Cancel" name="cancel"/>
		</psdi:grid>
		<% }
		else
		{
		%>
		<psdi:grid id="buttons" form="mainForm" buttons="3" buttonwidth="150,80,80" >
			<psdi:button text="Check Spelling" name="checkspelling" image="../../images/txt_btn_blank_spelling.gif" />
			<psdi:button text="OK" name="save"/>
		 	<psdi:button text="Cancel" name="cancel"/>
		</psdi:grid>
		<% } %>
</psdi:grid>
</form>

</body>
<SCRIPT language="JavaScript">
	document.getElementById("longdesc").focus()

	function reloadPage()
	{
		document.location = document.location + "?spellchecked=true";
	}

</SCRIPT>

</html>

<%-- Every application page should include this directive last --%>
<%@ include file="../../common/system/footer.jsp" %>



