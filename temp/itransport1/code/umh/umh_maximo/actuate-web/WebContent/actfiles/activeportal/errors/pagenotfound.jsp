<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
--%>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n" %>
<i18n:bundle baseName="com.actuate.reportcast.resources.rc.General" id="bdlPageNotFoundJsp" locale="<%= lLocale %>" />
<table border="1" bordercolor="#000000" cellspacing="0" cellpadding="10" width="100%" height="100%">
  <strong>
  <tr>
    <td>
	
	<p ALIGN="CENTER">
	<font FACE="Arial" COLOR="#008080" size="+8">
	<b><i18n:message bundleRef="bdlPageNotFoundJsp" key="MSG_PAGE_UNAVAILABLE" /></b>
    </font>
	</p>
	
	<p ALIGN="CENTER">
	<font FACE="Arial" COLOR="#ff0000">
	<i18n:message bundleRef="bdlPageNotFoundJsp" key="MSG_PAGE__REQ_UNAVAILABLE" /><br>
    <i18n:message bundleRef="bdlPageNotFoundJsp" key="MSG_URL_CORRECT" /> 
	</font>
	</p>

	<p ALIGN="CENTER">
	<font FACE="Arial" COLOR="#009000" size="-1"><b>
<%=
	MessageFormat.format(StaticFuncs.htmlEncode(bdlPageNotFoundJsp.getString("MSG_CONTACT_ACTUATE")),
			new Object[] {"<br>"})
%>
	</b></font>
	</p>

	</td>
  </tr>
</table>
