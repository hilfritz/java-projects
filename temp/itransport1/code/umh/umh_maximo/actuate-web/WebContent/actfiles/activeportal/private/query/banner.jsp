<%-- 
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	Actuate Query banner
--%>
<%@ page contentType="text/html; charset=utf-8" %>



<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>


<TABLE width="100%" border="0" cellspacing="0" cellpadding="0">
	<TR>
   	<TD width="8" height="50">
    <img border="0" src="<html:rewrite page="/images/top_leftend.gif"/>" width="8" height="50"></TD>
    <TD id="colorBannerBG" height="50">
    	<IMG src="<html:rewrite page="/images/actuate_logo.gif"/>" width="176"></TD>
    <TD id="cellBannerLinks" width="100%">
    	<DIV align="right">

			<%-- LINK: HELP --%>
			<html:link href="../help/wwhelp.htm?single=true&context=active_portal"
				styleId="helpHyperlink"
				styleClass="lnkBanner"
				onmouseover="changeSrc();" 
				target="_help">
				<bean:message key="BNR_HELP"/>
			</html:link>
			&nbsp;&nbsp;
			
    	</DIV>
    </TD>
    <TD width="8" height="50">
    <img border="0" src="<html:rewrite page="/images/top_rightend.gif"/>" width="8" height="50"></TD>
	</TR>
	<TR height="8"><TD colspan="3"></TD>
	</TR>
</TABLE>
		
