<!-- begin jsp\common\assetcatalog\results.jsp -->
<%--
*************************************************************************************
Name	:	results.jsp

This is an include for searching for items that will display all items found.

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<form name="results" action="../../common/assetcatalog/assetmain.jsp" method="post" >
<div class="tabletitle" style="position:relative;top=-10">Results</div>
<psdi:grid id="Catalogheader0" border="true" left="15" vspacing="-10">
	<br>
	<br>
	<br>
<%	int resultCount = 0;
	if(fieldType.equals("Item"))
	{
		resultCount = item.count();
		%>
		<psdi:table id="itemresult"
			mbosetid="item"
			tabletype="lookup"
			scope="sacontext"
			rowsperpage="10"
			width="960"
			form="results">

			<psdi:tablebody norowmsg="<br>No items found.<br><br>" returnattribute="ITEM_ID">
				<psdi:columndefinition description="Item" dataattribute="ITEM_ID"  width="30%"/>
				<psdi:columndefinition columntype="returnrow" href="../../common/itemavail/viewitemavailability.jsp" description="Check availability" parameters="mbosetid,mboattribute,page,row" 	returnvalues="<%= \"{item},{ITEM_ID},{\" + request.getRequestURI() + \"}\" %>" 													image="../../images/img_checkavail.gif" width="100" imagealttextkey="DetailmenuCaptionITEMAVAIL" sortable="false"/>
				<psdi:columndefinition description="Description" dataattribute="ITEM_DESCRIPTION" width="70%"/>
			</psdi:tablebody>
			<br>

		</psdi:table>
		<%	if(resultCount > 1)
			{	%>
			<psdi:grid id="Resultbuttons1" buttons="3"  left="1" form="results" >
				<psdi:button text="Refine" name="refine" buttonlink="assetmain.jsp?tabletab=refine" />
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		<% 	}
			else
			{	%>
			<psdi:grid id="Resultbuttons2" buttons="2" left="1" form="results" >
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		<%	}	%>
<%	}
	else if(fieldType.equals("Location"))
	{
		resultCount = locasset.count();
		%>
		<psdi:table id="locresult"
			mbosetid="locasset"
			tabletype="lookup"
			scope="sacontext"
			rowsperpage="10"
			width="960"
			form="results">

			<psdi:tablebody norowmsg="<br>No locations found.<br><br>" returnattribute="location">
				<psdi:columndefinition description="Location" dataattribute="location"  width="30%"/>
				<psdi:columndefinition description="Description" dataattribute="description" width="70%"/>
			</psdi:tablebody>
			<br>


		</psdi:table>
		<%	if(resultCount > 1)
			{	%>
			<psdi:grid id="Resultbuttons3" buttons="3"  left="1" form="results" >
				<psdi:button text="Refine" name="refine" buttonlink="assetmain.jsp?tabletab=refine" />
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		<% 	}
			else
			{	%>
			<psdi:grid id="Resultbuttons4" buttons="2"  left="1" form="results" >
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		<%	}	%>
<%	}
	else
	{
		resultCount = eqasset.count();
		%>
		<psdi:table id="eqresult"
			mbosetid="eqasset"
			tabletype="lookup"
			scope="sacontext"
			rowsperpage="12"
			width="960"
			form="results">
			<psdi:tablebody norowmsg="<br>No equipment found.<br><br>" returnattribute="eqnum">
				<psdi:columndefinition description="Equipment" dataattribute="eqnum"  width="30%"/>
				<psdi:columndefinition description="Description" dataattribute="description" width="70%"/>
			</psdi:tablebody>
			<br>

		</psdi:table>

		<%	if(resultCount > 1)
			{	%>
			<psdi:grid id="Resultbuttons5" buttons="3"  left="1" form="results" >
				<psdi:button text="Refine" name="refine" buttonlink="assetmain.jsp?tabletab=refine" />
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		<% 	}
			else
			{	%>
			<psdi:grid id="Resultbuttons6" buttons="2"  left="1" form="results" >
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
		<%	}	%>

<%	}	%>


</psdi:grid>
</form>
<!-- end jsp\app\dr\results.jsp -->

