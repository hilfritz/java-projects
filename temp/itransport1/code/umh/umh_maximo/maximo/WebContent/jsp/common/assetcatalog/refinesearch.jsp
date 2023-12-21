<!-- begin jsp\common\assetcatalog\refinesearch.jsp -->
<%--
*************************************************************************************
Name	:	refinesearch.jsp

This include is the content of the refine search tab for the searchresults screen.

Copyright 2001 MRO Software, Inc.
*************************************************************************************
--%>
<form name="refine" action="assetmain.jsp" method="post" >
<div class="tabletitle">Category List</div>
<psdi:grid id="Catalogheader0" border="true" left="15">
	<br>
	<br>

<% catpaths.setUpAssetClassLevels(" \\ "); %>

		<psdi:table id="catresults"
			mbosetid="catpaths"
			tabletype="dataonly"
			scope="sacontext"
			rowsperpage="12"
			title="Product Categories"
			form="refine">


			<psdi:tablebody norowmsg="<br>No category paths found.<br><br>">
 					<psdi:columndefinition description="Categories" dataattribute="fullpath" />
				<psdi:columndefinition columntype="link" href="assetmain.jsp" description="Filter Results" parameters="tabletab,classstructure" returnvalues="{attributes},CATEGORY_ID" image="../../images/img_filter.gif" width="34" imagealttextkey="filtercategory" sortable="false"/>
			</psdi:tablebody>
			<br>


			</psdi:table>
			<psdi:grid id="Refinebuttons" buttons="3" buttonwidth="100,80,80" form="refine">
				<psdi:button text="All Results" name="results" buttonlink="assetmain.jsp?tabletab=results" />
				<psdi:button text="Reset" name="reset" buttonlink="assetmain.jsp?findcat=All&tabletab=cattab" />
				<psdi:button text="Cancel" name="cancel" />
			</psdi:grid>
</psdi:grid>
</form>
<!-- end jsp\common\assetcatalog\refinesearch.jsp -->

