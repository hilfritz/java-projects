<!-- begin jsp\app\multisite\site.jsp.   -->
<%--
*********************************************************************************************************
Name: site.jsp

Multisite sitepage

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.multisite.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Multisite Setup - Sites </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>


	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="site.jsp?delayedValidation=mainForm">
              <psdi:grid id="grid2" colwidths="100,100,780" form="mainForm"    border="true" left="15" vspacing="-10">
                    <psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
                    <psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"		/>
              </psdi:grid>
              <psdi:table id="site1"
			mbosetid="site"
			tabletype="editable"
			rowsperpage="6"
			form="mainForm"
			title = "Sites" relationship="SITE"  parentmbo="rec">

			<psdi:tablebody norowmsg="No sites found." noactioncolumn="true" enablefilter="true" >
				<psdi:columndefinition description="Site" dataattribute="siteid"/>
				<psdi:columndefinition description="Description" dataattribute="description"/>
				<psdi:columndefinition description="Disabled?" dataattribute="disabled"/>
				<psdi:columndefinition description="Ship To Address Code" dataattribute="shiptoaddresscode"/>
				<psdi:columndefinition description="Bill To Address Code" dataattribute="billtoaddresscode"/>
			</psdi:tablebody>

			<psdi:grid id="Tblbuttons1" buttons="1">
				<psdi:tablebutton text="New Row" buttontype="new"/>
			</psdi:grid>

				<psdi:tabledetails >

					<psdi:grid id="grid3" colwidths="150,140,690"  form="mainForm" border="true" gridpadding="10">
						<psdi:textinput label="Site :"						gridrow="1" gridcol="2" 		mbosetid="site"  mboattribute="siteid"				displaytype="DATETIME"	defaultfocus="true"/>
						<psdi:textinput title="Description:"					gridrow="1" gridcol="3" 		mbosetid="site"  mboattribute="description"			displaytype="DESCRIPTION" lookup="longdesc"/>
						<psdi:checkbox  label="Disabled?"						gridrow="2" gridcol="2" 		mbosetid="site"  mboattribute="disabled" />

						<psdi:textinput label="Ship To Contact:" 				gridrow="3" gridcol="2"  	mbosetid="site"  mboattribute="shiptolaborcode"		displaytype="DATETIME" lookup="labor"	/>
						<psdi:textinput title="Ship To Contact Description" 		gridrow="3" gridcol="3" 		mbosetid="site"  mboattribute="laborshipto.name"		displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true" />

						<psdi:textinput label="Ship To Address Code:"			gridrow="4" gridcol="2" 		mbosetid="site"  mboattribute="shiptoaddresscode"		displaytype="DATETIME" lookup="address"/>
						<psdi:textinput title="Ship To Address Code Description" 	gridrow="4" gridcol="3" 		mbosetid="site"  mboattribute="addressshipto.description"	displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>

						<psdi:textinput label="Bill To Contact:" 				gridrow="5" gridcol="2"  	mbosetid="site"  mboattribute="billtolaborcode"		displaytype="DATETIME" lookup="labor"	/>
						<psdi:textinput title="Bill To Contact Description"		gridrow="5" gridcol="3"		mbosetid="site"  mboattribute="laborbillto.name"		displaytype="DESCRIPTION" readonly="true" lookup="longdesc" longdescreadonly="true"/>

						<psdi:textinput label="Bill To Address Code:"			gridrow="6" gridcol="2"  	mbosetid="site"  mboattribute="billtoaddresscode"		displaytype="DATETIME" lookup="address"	/>
						<psdi:textinput title="Bill To Address Code Description" 	gridrow="6" gridcol="3"  	mbosetid="site"  mboattribute="addressbillto.description"	displaytype="DESCRIPTION" readonly="true"	lookup="longdesc" longdescreadonly="true" />


						<psdi:grid id="Tblbuttons2" buttons="3" form="mainForm" top="140">
							<psdi:tablebutton text="New Row" buttontype="new" default="true"/>
							<psdi:tablebutton text="Done" buttontype="close"/>
							<psdi:tablebutton text="Delete"		buttontype="delete"/>
						</psdi:grid>

					</psdi:grid>

				</psdi:tabledetails>
			  </psdi:table>

	  </form>

	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\multisite\site.jsp  -->

