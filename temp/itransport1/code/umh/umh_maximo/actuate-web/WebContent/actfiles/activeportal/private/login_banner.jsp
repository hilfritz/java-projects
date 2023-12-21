<%--
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
--%>



<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>


<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>

<div style="visibility:hidden;">
<table width="100%" border="0" cellspacing="0" cellpadding="0">
  
	<%-- VISUAL EFFECTS: THE UPPER ROUNDED CORNER SLAB --%>
	<tr style="width: 100%">
		<td width="8" height="8">
		<img border="0" src="<html:rewrite page="/images/top_left_corner.gif"/>" width="8" height="8"></td>

		<td height="8" colspan="3">
		<img border="0" src="<html:rewrite page="/images/horz_stretch.gif"/>" width="100%" height="8"></td>
		
		<td width="8" height="8">
		<img border="0" src="<html:rewrite page="/images/top_right_corner.gif"/>" width="8" height="8"></td>
	</tr>

	<%-- THE UPPER SECTION --%>
	<tr style="width: 100%">
		<td id="colorBannerBG" width="8">
		<img border="0" src="<html:rewrite page="/images/vert_stretch.gif"/>" height="1" width="0"></td>

		<%-- ACTUATE LOGO --%>
		<td id="colorBannerBG" width="170">
		<img border="0" src="<html:rewrite page="/images/actuate_logo.gif"/>" align="middle"></td>

		<%-- SYSTEM NAME --%>
		<td id="colorBannerBG" align="left">
			<font id="fntGlobalPropName">
							&nbsp;&nbsp;&nbsp;
				<bean:message key="PROP_SERVER"/>
			</font>
			<font id="fntGlobalPropValue">
				<bean:write name="userinfobean" property="systemname"/>
			</font>
		</td>
		
				<%-- PROPERTY: SERVER --%>
						
						
		
		
		<%-- LINKS: THE UPPER RIGHT SECTION DISPLAYING GLOBALLY ACCESSIBLE HYPERLINKS --%>
		<td id="cellBannerLinks" align="right">
			<%-- LINK: HELP --%>
			<a id="helpHyperlink" name="helpHyperlink" href="help/wwhelp.htm" class="lnkBanner"  onMouseOver="" target="_help">
				<%--
				<%= StaticFuncs.htmlEncode(bdlCommon.getString("BNR_HELP")) %></a>
				--%>
				Help
		</td>
		<td id="colorBannerBG" width="8">
		<img border="0" src="<html:rewrite page="/images/vert_stretch.gif"/>" height="1" width="0"></td>
	</tr>

	<%-- VISUAL EFFECTS: THE LOWER ROUNDED CORNER SLAB --%>
	<tr style="width: 100%">
		<td width="8" height="8">
		<img border="0" src="<html:rewrite page="/images/bottom_left_corner.gif"/>" width="8" height="8"></td>

		<td height="8" colspan="3">
		<img border="0" src="<html:rewrite page="/images/horz_stretch.gif"/>" width="100%" height="8"></td>
		
		<td width="8" height="8">
		<img border="0" src="<html:rewrite page="/images/bottom_right_corner.gif"/>	" width="8" height="8"></td>
	</tr>

</table>
</div>