<!-- begin jsp\common\changesite\searchbar.jsp-->
<%--
*************************************************************************************
Name	:	searchbar.jsp

Search Area for changesite lookup.

Copyright 2001 MRO Software
*************************************************************************************
--%>

<psdi:grid id="grid1" left="15" colwidths="100,100,110,670" border="true" >
	<psdi:label text="Current Site:" gridrow="1" gridcol="1" />
	<psdi:outputhtml	gridrow="1"  gridcol="2"  text="<input size=25 id='currSite' type='text'READONLY style='border:1px solid #000000'>" />
	<psdi:label text="Search For:" 	 gridrow="2" gridcol="1" />
	<psdi:outputhtml	gridrow="2"  gridcol="2"  text="<INPUT size=25 id='queryfield' TYPE='input' NAME='queryfield' VALUE='' onkeydown='keystroke()'>" />
	<psdi:outputhtml	gridrow="2"  gridcol="3"  text="<INPUT type='image' id='QueryButton' border='0'  src='../../images/icon_find.gif' NAME='querybutton' style='cursor:hand'>" />
</psdi:grid>

<script language="javascript">
	document.getElementById("QueryField").value = <%= "\"" + userSites.getQbe() + "\"" %>
	function keystroke()
	{
		if(event.keyCode==13)
		{
			document.getElementById("QueryButton").click();
		}
	
	}
</script>
<BR>
<BR>
<div class="tabletitle">Search Results</div>

<SCRIPT LANGUAGE="JavaScript">
	document.getElementById("QueryField").focus();
</SCRIPT>



<!-- end jsp\common\lookup\searchbar.jsp-->