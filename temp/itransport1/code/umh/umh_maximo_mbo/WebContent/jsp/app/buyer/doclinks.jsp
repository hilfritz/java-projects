<%--
*************************************************************************************
Name	:	doclinks.jsp
Author	:	SCS

This page allows to attach a new doc which is not in docinfo. It will create a
new doclink entry for the specified MRLine.

Copyright 2000 PSDI and MRO.COM
*************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.app.inventory.*, psdi.app.labor.*,psdi.jsp.app.buyer.* " %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<psdi:usembosetbean scope="sacontext" id="req" mboname="MR" classname="psdi.jsp.app.buyer.MRBean"/>

<psdi:usembosetbean scope="sacontext" id="reqLine" 	parentmbo="req"  relationship="MRLINE" classname="psdi.jsp.app.buyer.MRLineBean" />

<psdi:usembosetbean scope="sacontext" id="scrdoclinks" parentmbo="reqLine" relationship="DOCLINKS" classname="psdi.jsp.app.buyer.DocLinksBean"/>

<psdi:usembosetbean scope="sacontext" id="docinfo" mboname="DOCINFO" classname="psdi.jsp.app.buyer.DocInfoBean"/>

<psdi:usembosetbean scope="sacontext" id="appdoctype" mboname="APPDOCTYPE" classname="psdi.jsp.app.buyer.AppDocTypeBean"/>

<psdi:usembosetbean scope="sacontext" id="doctypes" mboname="DOCTYPES" classname="psdi.jsp.app.buyer.DocTypesBean"/>

<%

	if ( Util.isNull((String)saContext.getValue("doclink_prevPage")))
		saContext.putValue("doclink_prevPage", (String)session.getValue("previousPage"));
 	if (DocLinksHandler.handleRequest(pageContext))
		return;
%>


<html>
	<head>
		<title>Doclinks</title>
		<link rel=stylesheet type="text/css" href="../../css/power.css">
	</head>

<body>


<%-- Standard navigation bar for receiving--%>
<%@ include file="../../common/system/ssnavbar.jsp" %>

<form name="mainForm" method="post" action="../../app/buyer/doclinks.jsp">

<psdi:grid id="grid1" left="16" colwidths="980" height="150" border="true" vspacing="-10">

	<table width="97%" align="center">
		<tr>
			<td class="help">
				<IMG border="0" SRC="../../images/icon_details.gif">&nbsp;
					Use this screen to attach either existing or new documents to a requisition line.
				<hr>
			</td>
		</tr>
		<tr>
			<td class="help">
				<ul>
					<li>Select existing documents from the <b>Document Library Tab</b>.</li>
						<ul type="square">
							<li>You can use the <b>Document Folder</b> field to specify the folder
							 of documents you want to view.</li>
						</ul>
					<li>Locate new documents on the <b>Document Browse Tab</b>.</li>
						<ul type="square">
							<li>You can <b>Click Browse</b> to search for Documents or URLs.</li>
						</ul>
					<li>When you have found the document you want, <b>Click Attach to Req Line</b>.</li>
				</ul>
			 </td>
		</tr>

	</table>

</psdi:grid>



</form>
<psdi:grid id="linkdocsgrid" left="17" colwidths="980" border="true" vspacing="-20">

<!-- scrdoclinks table -->
<form name="doclineForm" method="post" action="../../app/buyer/doclinks.jsp?mboSetBeanId=scrdoclinks">

<% String titleStr = "Attached documents for requisition #"+req.getString("MRNUM")+", line #"+reqLine.getString("MRLINENUM");%>
		<psdi:table id="doclines"
			mbosetid="scrdoclinks"
			scope="sacontext"
			rowsperpage="3"
			title="<%=titleStr%>"
			tabletype="editable"
			form="doclineForm">

			<psdi:tablebody norowmsg="No documents attached to current requisition line">
				<psdi:columndefinition columntype="data"		description="Send?"					dataattribute="printthrulink"   sortable="false"/>
				<psdi:columndefinition columntype="data"		description="Document Name"			dataattribute="document" columntype="openurl" href="weburl"/>
				<psdi:columndefinition columntype="data"		description="Description"			dataattribute="description" />
				<psdi:columndefinition columntype="data"		description="Type"					dataattribute="urltype" />
				<psdi:columndefinition columntype="data"		description="Doc Folder"			dataattribute="doctype" />
				<psdi:columndefinition columntype="data"		description="Created By"			dataattribute="createby" />
				<psdi:columndefinition columntype="data"		description="Creation Date"			dataattribute="createdate" />
				<psdi:columndefinition columntype="data"		description="Changed By"			dataattribute="changeby" />
				<psdi:columndefinition columntype="data"		description="Changed Date"			dataattribute="changedate" />
			</psdi:tablebody>

			<psdi:tabledetails>
					<psdi:grid id="grid3" colwidths="250,200,150,100,260" left="9" form="doclineForm" gridpadding="10" border="true">
						<psdi:checkbox label="Send to Vendor?"		gridrow="1" gridcol="2" mbosetid="scrdoclinks"		mboattribute="printthrulink"/>
						<psdi:grid id="TblButtons4" buttons="2" form="doclineForm" top="30" >
							<psdi:tablebutton text="Done" buttontype="close"/>
							<psdi:tablebutton text="Delete" buttontype="delete"/>
						</psdi:grid>
					</psdi:grid>
			</psdi:tabledetails>
		</psdi:table>

</form>

<!-- form for doclink browse and library -->
<form name="libForm" method="post" action="doclinks.jsp">

	<table align="center" cellspacing="0" cellpadding="0" border="0" width="99%" style="position:relative;top=-15">
		<tr>
			<td align="left">

				<psdi:tabgroup id="doclinks" tabcount="2" type="table" param="tabletab" width ="335">

					<psdi:tab
						default="true"
						width="150"
						tabid="lib"
						text="Document Library"
						href="doclinks.jsp?tabletab=lib" />

					<psdi:tab
						width="150"
						tabid="browse"
						text="Document Browse"
						href="doclinks.jsp?tabletab=browse" />

				</psdi:tabgroup>

			</td>
		</tr>
	</table>




<!-- end of form for lib and browse -->
<psdi:tabbody tabgroup="doclinks" tabid="lib">
<psdi:grid id="linkdocsgrid1" left="7" colwidths="960" border="true" vspacing="-15">

	<table class="gridA" width="97%" cellspacing="0" cellpadding="0" border="0" align="center">
	<tr>
		<td>
			<table width="100%">
				<tr>
					<td class="title" width="60%">&nbsp;
					</td>

					<td class="prompt" width="20%">
						Document Folder:&nbsp;
					</td>
					<td class="data">
						<select name="filterdoctype" size="1" onchange="submit()">
							<%  String fildoctype = (String) SAContext.get(request).getValue("filterdoctype");
								if ( fildoctype == null )
									fildoctype ="";
								for ( int i = 0 ; i < appdoctype.count() ; i++ )
								{
									String optfildoctype = appdoctype.getString(i,"doctype");
									if ( optfildoctype.equals(fildoctype))
									{
							%>
										<option value=<%=optfildoctype%> selected><%=optfildoctype%>
							<%
									}
									else
									{
							%>
										<option value=<%=optfildoctype%>><%=optfildoctype%>
							<%
									}
								}
								if ( fildoctype.equals("All"))
								{
							%>
										<option value=All selected>All
							<%
								}
								else
								{
							%>
										<option value=All>All
							<%
								}
							%>

						</select>
					</td>
				</tr>
			</table>
		</td>
	</tr>
</table>
</form>
<form name="libForm2" method="post" action="doclinks.jsp">
	<psdi:grid id="linkdocsgrid2" colwidths="940" vspacing="-30">
			<psdi:table id="doclinks"
				mbosetid="docinfo"
				scope="sacontext"
				rowsperpage="10"
				width="940"
				tabletype="multiselect"
				title="Document Library"
				form="libForm2">

				<psdi:tablebody norowmsg="No library documents found.">
					<psdi:columndefinition columntype="data"		description="Document Name"		dataattribute="document" />
					<psdi:columndefinition columntype="data"		description="Description"		dataattribute="description" />
					<psdi:columndefinition columntype="data"		description="Document Folder"	dataattribute="doctype" />
					<psdi:columndefinition columntype="data"		description="Type"				dataattribute="urltype" />
				</psdi:tablebody>
				<psdi:grid id="buttongrid20" buttons="2" colwidths="940" buttonwidth="150,80" >
					<psdi:button 	text="Attach to Req Line" 	name="attachtoreq"/>
					<psdi:button 	text="Clear All" 			name="clearall"/>
				</psdi:grid>
			</psdi:table>

	</psdi:grid>
</psdi:grid>

</psdi:tabbody>
</form>
<form enctype="multipart/form-data" name="doclineForm3" method="post" action="../../app/buyer/doclinks.jsp?attachandlink=true">
<psdi:tabbody tabgroup="doclinks" tabid="browse">
<% String selectStr = "<select name=\"doctype\" size=1>";
	for ( int i = 0 ; i < appdoctype.count() ; i++ )
	{
		String optfildoctype = appdoctype.getString(i,"doctype");
		selectStr = selectStr + " <option value="+optfildoctype+">"+optfildoctype;
	}
	selectStr = selectStr + " </select>";
%>
<psdi:grid id="linkdocsgrid11" left="7" colwidths="960" border="true" vspacing="-34">
	<psdi:grid id="grid22" title="Document Information" titlealign="left" colwidths="150,300,200,30,270"  form="doclineForm3" >
		<psdi:outputhtml text="<INPUT type='radio' style='border:0px' name='filetype' size='40' value='file' checked >Attach File" adjleft="-225" gridrow="2" gridcol="2" />
		<psdi:outputhtml text="<INPUT type='radio' style='border:0px' name='filetype' size='40' value='www'>Attach Web Page" adjleft="-275" gridrow="2" gridcol="3" />
		<psdi:outputhtml text="File/URL Name:" gridrow="3" gridcol="1" />
		<psdi:outputhtml style="promptleft" text="<INPUT type='file' name='urlname' size='40' >" gridrow="3" gridcol="2" />
		<psdi:outputhtml text="Document Folder:" gridrow="3" gridcol="3" />
		<psdi:outputhtml style="promptleft" text="<%=selectStr%>"  gridrow="3" gridcol="4" />
		<psdi:outputhtml text="Document Name:" gridrow="4" gridcol="1" />
		<psdi:outputhtml style="promptleft" text="<input name='document' size='8' type='text' >" gridrow="4" gridcol="2" />
		<psdi:outputhtml text="Description:" gridrow="4" gridcol="3" />
		<psdi:outputhtml style="promptleft" text="<input name='description' size='40' type='text' >"  gridrow="4" gridcol="4" />
		<psdi:unboundcheckbox 	gridrow="5" gridcol="4" checked="true"  name="printthrulink"	label="Send to Vendor?" />
	</psdi:grid>
	<psdi:grid id="buttongrid22" buttons="1" colwidths="980" form="doclineForm3">
			<psdi:button text="Attach" name="saveattachment" gridcol="1" default="true"/>
	</psdi:grid>

</psdi:grid>

</psdi:tabbody>
</form>
<form name="submitCancelForm" method="post" action="../../app/buyer/doclinks.jsp?mboSetBeanId=scrdoclinks">
		<psdi:grid id="buttongrid19" buttons="1">
			<psdi:button text="OK" name="savelinkdocs" gridcol="1"/>
		</psdi:grid>
</psdi:grid>
</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
