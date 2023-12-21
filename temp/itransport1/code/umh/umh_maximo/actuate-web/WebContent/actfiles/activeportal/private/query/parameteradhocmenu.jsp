<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

	userinfobean must be declared before using this file!
	AD HOC MENU
-------------------------------------------------------------------------- --%>

<%-- --------------------------------------------------------------------------
	Expected JavaBeans:
-------------------------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>

<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
	<div id="AdHocMenu" style="position:absolute;visibility:hidden;left:0px; top:0px;backgroundColor:white" ondeactive="javascript:deactivatePopUp();">
		<table id="AdHocMenuTable" cellspacing="0">
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('>');"> 
					> </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('<');"> 
					< </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('>=');"> 
					>= </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('<=');"> 
					<= </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('|');"> 
					Or (|) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('&');"> 
					And (&) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('!');"> 
					Not (!) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('_');"> 
					Match 1 character (_) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('%');"> 
					Match 0 or more characters (%) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('[]');"> 
					Match 1 of the characters ([ &nbsp;]) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('-');"> 
					Range of characters (-) </td>
			</tr>
			<tr> <td nowrap onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)" onclick="javascript:appendText('\\');"> 
					Escape charater (\) </td>
			</tr>
		</table>
	</div>
</logic:equal>

<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
			<layer id="AdHocMenu0" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp > <br>
			</layer>
			<layer id="AdHocMenu1" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp < <br>
			</layer>
			<layer id="AdHocMenu2" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp >= <br>
			</layer>
			<layer id="AdHocMenu3" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp <= <br>
			</layer>
			<layer id="AdHocMenu4" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Or (|) <br>
			</layer>
			<layer id="AdHocMenu5" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp And (&) <br>
			</layer>
			<layer id="AdHocMenu6" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Not (!) <br>
			</layer>
			<layer id="AdHocMenu7" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Match 1 character (_) <br>
			</layer>
			<layer id="AdHocMenu8" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Match 0 or more characters (%) <br>
			</layer>
			<layer id="AdHocMenu9" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Match 1 of the characters ([ &nbsp;]) <br>
			</layer>
			<layer id="AdHocMenu10" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Range of characters (-) <br>
			</layer>
			<layer id="AdHocMenu11" visibility="hidden" width=200 height=20 z-index=9 onload="hookupEventsNS4(this)" onmouseover="javascript:onItem(this)" onmouseout="javascript:offItem(this)"> 
					&nbsp Escape charater (\) 
			</layer>
</logic:equal>



