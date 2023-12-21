<!-- begin jsp\common\lookup\glnavigator.jsp-->
<%--
*************************************************************************************
Name:	glnavigator.jsp

GL Navigator lookup for selecting GLAccount.

Copyright 2000 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.* , psdi.jsp.util.* , psdi.mbo.* , psdi.util.* " %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:lookupmboset mboname="glcomponents" classname="psdi.jsp.common.GLNavigatorBean" />
<%
	if (GLLookup.handleRequest(pageContext))
		return;
%>

<html>
<head>
<!-- import the style sheet -->
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Select GL Account</title>
</head>

<body>

<psdi:dialogtitle title="Select GL Account" />

<%@ include file="../../common/system/menubar.jsp" %>


<script language="JavaScript1.1">
  function segSelected()
  {
  	var idx = document.glnavigator.compdropdown.selectedIndex;
  	var selStrg = document.glnavigator.compdropdown.options[idx];
	var callStrg;
	callStrg ="glnavigator.jsp?segment="+selStrg.value;
	window.navigate(callStrg);
  }
  function compSelected()
  {
  	var selStrg = document.glnavigator.compvalue.value;
	if ( selStrg != null )
	{
		var callStrg ="glnavigator.jsp?compselect="+selStrg;
		window.navigate(callStrg);
	}

  }

</script>

<form name="glnavigator" method="post">

<%
	  int curseg;
	  curseg = lookup_mboSet.getCurrentSegment();
	  String segname = lookup_mboSet.getSegmentName(curseg);
	  String segval=lookup_mboSet.getSegmentValue(curseg);
	  String placeHolder = lookup_mboSet.getPlaceHolder();
	  if ( placeHolder ==null || placeHolder.equals("") || segval.startsWith(placeHolder))
			segval = "";
%>

<psdi:grid id="helpgrid" colwidths="980" left="15" border="true" vspacing="-10">
	<table width="97%" align="center">
		<tr>
			<td class="help">
				Build your GL Account by selecting values for each component from the table below using
				&nbsp<IMG border="0" SRC="../../images/lookup_select.gif"><br>
				Press <b>OK</b> to return the GL Account.
			</td>
		</tr>
	</table>
</psdi:grid>

	<psdi:grid id="grid1" left="15" colwidths="50,100,300,130,100,100,200" border="true">
		<psdi:label 		gridcol="2" gridrow="1" text="GL Account:" />
		<psdi:outputhtml 	gridcol="3" gridrow="1" text="<%= GLLookup.generateSegmentHTML(request) %>" align="left" adjtop="0" />
		<psdi:label 		gridcol="4" gridrow="1" text="Current Component:" />
		<psdi:outputhtml 	gridcol="5" gridrow="1" text="<SELECT id='compdropdown' name='compdropdown' border=1 onChange='segSelected()'>" align="left" />
		<% for (int i=0;i<lookup_mboSet.getSegmentCount();i++)
		{
			String cseg = String.valueOf(curseg);
			if ( i == curseg)
				{
			%>
					<option value="<%=i%>" selected><%=lookup_mboSet.getSegmentName(i)%></option>
			<%
				}
				else
				{
			%>
					<option value="<%=i%>" ><%=lookup_mboSet.getSegmentName(i)%></option>
			<%
				}
		}
			
				String segmentInput = "<input type='text' name='compvalue' size='"+ lookup_mboSet.getSegmentSize(curseg) +"' value='"+ segval+"'";
			%>
		</SELECT>
		<psdi:outputhtml gridcol="6" gridrow="1" text="<%= segmentInput %>" align="left" />
		<psdi:button text="Refresh GL Account" gridcol="6" gridrow="0" name="update" top="-2" width="150"/>
	</psdi:grid>

<br>

<psdi:table id="lookupTbl"
		mbosetid="lookup_mboSet"
		scope="session"
		rowsperpage="15"
		form="glnavigator"
		tabletype="lookup"
		form="glnavigator">

	<psdi:tablebody norowmsg="No GL Components found." parameter="compselect" returnattribute="compvalue" >
		<psdi:columndefinition description="GL Component" 	dataattribute="compvalue" width="20%"/>
		<psdi:columndefinition description="Description" 	dataattribute="comptext" width="80%"/>
	</psdi:tablebody>

	<psdi:grid id="grid8" buttons="2" form="glnavigator" >
	 	<psdi:button text="OK" name="select" default="true"/>
	 	<psdi:button text="Cancel" name="cancel" />
	</psdi:grid>

</psdi:table>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\lookup\glnavigator.jsp-->