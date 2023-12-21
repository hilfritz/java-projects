<%@ page contentType="text/html; charset=utf-8" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/i18n" prefix="i18n" %>

<jsp:useBean id="__ERROR__MESSAGE" class="com.actuate.reportcast.utils.beans.message.MessageItem" scope="request"/>

<%
	String key="";
	if ( __ERROR__MESSAGE.getKey() != null )
		key = __ERROR__MESSAGE.getKey();
		
	String msg="";
	if ( __ERROR__MESSAGE.getMessage() != null )
		msg = __ERROR__MESSAGE.getMessage();
	
	Object[] arglist = __ERROR__MESSAGE.getArguments();
	
	String[] para = new String[] {"","","",""};
	
	String para1, para2, para3, para4;
	for ( int i =0; i< arglist.length; i++ )
	{
		para[i] = arglist[i].toString();	
	}
			
	
		
%>

<tr> Following error occurred ( Temp error msg).</tr>
<table>

<tr><td> ErrorCode 			= <%=key%> </td></tr>
<tr><td> ErrorMessageDesc 	= <%=msg%> </td></tr>
<tr><td> Para1				= <%=para[0]%> </td></tr>
<tr><td> Para2 				= <%=para[1]%> </td></tr>
<tr><td> Para3 				= <%=para[2]%> </td></tr>
<tr><td> Para4 				= <%=para[3]%> </td></tr>

</table>




