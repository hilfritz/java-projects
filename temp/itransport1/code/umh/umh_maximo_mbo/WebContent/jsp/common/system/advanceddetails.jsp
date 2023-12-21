<!-- begin jsp\common\system\advanceddetails.jsp. -->
<%--
*********************************************************************************************************
Name: advanceddetails.jsp

Advanced search for all apps.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>
<psdi:grid id="grid1" vspacing="0" height="450" left="17" border="true" >
  <psdi:grid id="grid2" left="0" vspacing="-3" height="230">
	<form name="mainForm" method="post" action="search.jsp">

	<psdi:handlerequest classname="psdi.jsp.common.AdvancedDetailsHandler" />
	<%
	String display = (String)SAContext.get(request).getValue("advancedDetailsQuery");
	%>
		<psdi:grid id="grid1" border="true" gridpadding="10">

			<div class="tabletitle">Current Query</div>

				<table border="0" cellspacing="0" cellpadding="0" width="%" align="center">
					<tr>
						<td>
							<textarea onfocus='setFocusStyle()' onblur='clearFocusStyle()' class="readonlyFALSE" name="sql" cols="180" rows="10" align="left" ><% if (display != null){ %><%= display %><%}%></textarea>
						</td>
					</tr>
				</table>

			<psdi:grid id="Tblbuttons1" buttons="1" colwidths="50">
				<psdi:button text="Find" name="commonqueryexecute" gridcol="1"/>
			</psdi:grid>
		</psdi:grid>
  </psdi:grid>
<%@ include file="../../common/system/querysave.jsp" %>
<script language='JavaScript'>
document.mainForm.sql.focus();
</script>
<form>
</psdi:grid>
<!-- end jsp\common\system\advanceddetails.jsp. -->