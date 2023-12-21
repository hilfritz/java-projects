<!-- begin jsp\common\linkdocs\registerdocs.jsp. -->
<%--
*********************************************************************************************************
Name: registerdocs.jsp

Page to display the docinfo for the specific doctype.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.common.linkdocs.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<%--  DOCINFO bean --%>
<psdi:usembosetbean scope="sacontext" id="docinfo" mboname="DOCINFO"  classname="psdi.jsp.beans.MboSetBean" actionset="true" orderby="document" apprestrictions="show='{YES}'" />

<psdi:handlerequest classname="psdi.jsp.common.linkdocs.RegisterDocHandler" />

<html>
<head>
<title>MAXIMO - Manage Document Library</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<psdi:dialogtitle title="Manage Document Library" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="../../common/linkdocs/registerdocs.jsp">

<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
			<li>To refine your search, enter filter criteria for the column(s) and press <b>Enter</b>
			 or click &nbsp<IMG border="0" SRC="../../images/qf_find.gif">.</li>
			<li>To edit the details of a document in the library, click  
			<img border="0" SRC="../../images/img_row_unselect.gif"> 
			next to the row.</li>
			<li>To add a new document to the library, click <b>Add a Document to the Library</b>.</li>
			</td>
		</tr>
	</table>			
</psdi:helpgrid>
<br>

<psdi:grid id="grid1" left="15" border="true">
	<psdi:table id="docinfos_table"
		mbosetid="docinfo"
		tabletype="details"
		rowsperpage="18"
		form="mainForm"
		vspacing="10">

		<psdi:tablebody norowmsg="No documents found." enablefilter="open">
			<psdi:columndefinition description="Document Name" 	dataattribute="document" columntype="openurl" href="weburl" />
			<psdi:columndefinition description="Description" 	dataattribute="description"/>
			<psdi:columndefinition description="Doc Folder"  	dataattribute="doctype"/>
			<psdi:columndefinition description="Type"	     	dataattribute="urltype"/>
			<psdi:columndefinition description="Path" 			dataattribute="urlname"/>
			<psdi:columndefinition description="Created By" 	dataattribute="createby"/>
			<psdi:columndefinition description="Created Date" 	dataattribute="createdate" width="120" />
			<psdi:columndefinition description="Changed By" 	dataattribute="changeby"/>
			<psdi:columndefinition description="Changed Date" 	dataattribute="changedate" width="120" />
			<psdi:columndefinition description="Print?"			dataattribute="printthrulinkdflt"/>
		</psdi:tablebody>
		<psdi:tabledetails >
				<psdi:grid id="grid3" colwidths="150,100,100,200,100,120,190" left="9" form="mainForm" gridpadding="10" border="true">
					<psdi:textinput label="Document Name:"		  	gridrow="1"  gridcol="2" mbosetid="docinfo"		mboattribute="document"			displaytype="DEFAULT"  />
					<psdi:textinput title="Description"			gridrow="1"  gridcol="3" mbosetid="docinfo"  	mboattribute="description"		displaytype="DESCRIPTION" defaultfocus="true"/>
					<psdi:textinput label="Document Folder:" 	 	gridrow="2"  gridcol="2" mbosetid="docinfo"		mboattribute="doctype"			displaytype="DEFAULT" />
					<psdi:textinput title="Document Folder Description"     gridrow="2"  gridcol="3" mbosetid="docinfo" 		mboattribute="doctypes.description"		displaytype="DESCRIPTION"  />
					<psdi:textinput label="Created By:"			gridrow="2"  gridcol="7" mbosetid="docinfo"		mboattribute="createby"			displaytype="DEFAULT"  />
					<psdi:textinput label="Type:"				gridrow="3"  gridcol="2" mbosetid="docinfo"		mboattribute="urltype"			displaytype="DEFAULT" />
					<psdi:textinput label="Created Date:"			gridrow="3"  gridcol="7" mbosetid="docinfo"		mboattribute="createdate"		displaytype="DEFAULT"  />
					<psdi:textinput label="Path:"				gridrow="4"  gridcol="2" mbosetid="docinfo"		mboattribute="urlname"			displaytype="DESCRIPTION" />
					<psdi:textinput label="Changed By:"			gridrow="4"  gridcol="7" mbosetid="docinfo"		mboattribute="changeby"			displaytype="DEFAULT"  />
					<psdi:checkbox  label="Print with Work Pack:" 		gridrow="5"  gridcol="2" mbosetid="docinfo"		mboattribute="printthrulinkdflt" />
					<psdi:textinput label="Changed Date:"			gridrow="5"  gridcol="7" mbosetid="docinfo"		mboattribute="changedate"		displaytype="DEFAULT"  />
					<psdi:textinput label="DMS Name:" 		   	gridrow="6"  gridcol="2" mbosetid="docinfo"		mboattribute="dmsname"	 size="30"	displaytype="DESCRIPTION" />
					<psdi:textinput label="DMS Parameter 1:"   	  	gridrow="7"  gridcol="2" mbosetid="docinfo"		mboattribute="urlparam1" size="32"	displaytype="DEFAULT" />
					<psdi:textinput label="DMS Parameter 2:"   	 	gridrow="8"  gridcol="2" mbosetid="docinfo"		mboattribute="urlparam2" size="32"	displaytype="DEFAULT" />
					<psdi:textinput label="DMS Parameter 3:"   	  	gridrow="6"  gridcol="7" mbosetid="docinfo"		mboattribute="urlparam3" size="8"	displaytype="DEFAULT" />
					<psdi:textinput label="DMS Parameter 4:"   	  	gridrow="7"  gridcol="7" mbosetid="docinfo"		mboattribute="urlparam4" size="8"	displaytype="DEFAULT" />
					<psdi:textinput label="DMS Parameter 5:"   	  	gridrow="8"  gridcol="7" mbosetid="docinfo"		mboattribute="urlparam5" size="8"	displaytype="DEFAULT" />
					
					<psdi:grid id="TblButtons4" buttons="2" form="mainForm" top="190">
						<psdi:tablebutton text="Done" buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>
				</psdi:grid>
		</psdi:tabledetails>
	</psdi:table>

	<psdi:grid id="buttongrid1" buttons="3" buttonwidth="200,80,80" form="mainForm">
			<psdi:button text="Add a Document to the Library" name="regnew" buttonlink="../../common/linkdocs/docregistrationfile.jsp?PreviousPage=registerdocs.jsp" />
			<psdi:button text="OK" name="regsave" default="true"/>
			<psdi:button text="Cancel" name="regcancel" default="true"/>
	</psdi:grid>
</psdi:grid>

</form>

</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\common\linkdocs\registerdocs.jsp. -->
