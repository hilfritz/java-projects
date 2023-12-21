<!-- begin jsp\app\company\contacts.jsp.   -->
<%--
*********************************************************************************************************
Name: contacts.jsp

Companies contacts page.
This page is used to

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.company.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<!-- Include handlers here -->

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<head>
<title>MAXIMO - Companies - Contacts</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>

<body>

<!-- Include navbar here -->
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="contacts.jsp">

<psdi:grid id="grid1" colwidths="125,100,755" form="mainForm" border="true" left="15" vspacing="-10">
		<psdi:textinput label="Company:"		gridrow="1" gridcol="2"		mbosetid="rec"		mboattribute="company"			displaytype="DEFAULT"	 />
		<psdi:textinput title="Company Description"	gridrow="1" gridcol="3"	mbosetid="rec"		mboattribute="name"				displaytype="DESCRIPTION"		lookup="longdesc"/>
</psdi:grid>

<psdi:table id="contacts_table"
	mbosetid="CompContact"
	parentmbo="rec"
	relationship="CONTACT"
	scope="sacontext"
	form="mainForm"
	rowsperpage="13"
	title="Contacts"
	tabletype="editable">
	
	

	<psdi:tablebody norowmsg="No contacts found." enablefilter="true">
		<psdi:columndefinition description="Contact" 							dataattribute="contact" />
   		<psdi:columndefinition description="Position" 							dataattribute="position" />
		<psdi:columndefinition description="Phone" 	 							dataattribute="voicephone" />
		<psdi:columndefinition description="Fax" 	 							dataattribute="faxphone" />
		<psdi:columndefinition description="E-mail" 	 							dataattribute="email"/>
	</psdi:tablebody>

	<psdi:grid id="Tblbuttons1" buttons="1">
		<psdi:tablebutton text="New Row" buttontype="new"/>
	</psdi:grid>

	<psdi:tabledetails>
	<psdi:grid id="grid3" colwidths="212,300,150,318" form="mainForm" left="15" gridpadding="10" border="true">
			<psdi:textinput label="Contact:"								gridrow="1" gridcol="2" 			mbosetid="CompContact"		mboattribute="contact"					displaytype="NAME"	 defaultfocus="true"/>
			<psdi:textinput label="Position:"								gridrow="1" gridcol="4" 			mbosetid="CompContact"		mboattribute="position"					displaytype="NAME"/>
			<psdi:textinput label="Phone:"									gridrow="2" gridcol="2" 			mbosetid="CompContact"		mboattribute="voicephone"				displaytype="PHONE"/>
			<psdi:textinput label="Fax:"									gridrow="2" gridcol="4" 			mbosetid="CompContact"		mboattribute="faxphone"					displaytype="PHONE"/>
			<psdi:textinput label="E-mail:"									gridrow="3" gridcol="2"   			mbosetid="CompContact"		mboattribute="email"					displaytype="DESCRIPTION"/>
			<psdi:textinput label="Pager Phone:"							gridrow="3" gridcol="4" 			mbosetid="CompContact"		mboattribute="pagerphone"				displaytype="PHONE"/>
			<psdi:textinput label="Home Phone:"								gridrow="4" gridcol="2" 			mbosetid="CompContact"		mboattribute="homephone"				displaytype="PHONE"/>
			<psdi:textinput label="Procurement Card #:"						gridrow="4" gridcol="4" 			mbosetid="CompContact"		mboattribute="procurementcardnum"		displaytype="NAME"/>
			<psdi:textinput label="Procurement Card Expiration Date:"		gridrow="5" gridcol="2" 			mbosetid="CompContact"		mboattribute="proccardexpiredate"		displaytype="GLACCOUNT" lookup="datelookup"/>

		<psdi:grid id="TblButtons2" top="120" buttons="3" form="mainForm">
			<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
			<psdi:tablebutton text="Done" buttontype="close"/>
			<psdi:tablebutton text="Delete" buttontype="delete"/>
		</psdi:grid>
	</psdi:grid>
  	</psdi:tabledetails>

</psdi:table>

</form>
</body>
</html>
<%@ include file="../../common/system/footer.jsp" %>


<!-- end jsp\app\company\contacts.jsp.   -->