<!-- begin jsp\app\multisite\address.jsp.   -->
<%--
*********************************************************************************************************
Name: address.jsp

Multisite addresspage


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.multisite.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Multisite Setup - Address </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="address.jsp?delayedValidation=mainForm">

		  <!--Main Section-->
		  <!-- Search Grid 1 -->
              <psdi:grid id="grid2" colwidths="100,100,780" form="mainForm"   		 border="true"  left="15" vspacing="-10">
                    <psdi:textinput label="Organization:" 			gridrow="1" gridcol="2"  	mboattribute="orgid"			mbosetid="rec"	 />
                    <psdi:textinput title="Organization Description" 	gridrow="1" gridcol="3"  	mboattribute="description" 		mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"		/>
              </psdi:grid>

		  <!-- Address Table -->
		  <psdi:table id="add1"
			  mbosetid="address"
			  tabletype="editable"
			  rowsperpage="6"
			  form="mainForm"
			  title = "Addresses" relationship="ADDRESS" parentmbo="rec">

			  <psdi:tablebody norowmsg="No addresses found." enablefilter="true">
				  <psdi:columndefinition description="Address Code" dataattribute="addresscode"/>
				  <psdi:columndefinition description="Address " dataattribute="address1"/>
				  <psdi:columndefinition description="City" dataattribute="address2"/>
				  <psdi:columndefinition description="State/Province" dataattribute="address3"/>
				  <psdi:columndefinition description="Country" dataattribute="address5"/>
				  <psdi:columndefinition description="Zip/Mail Code" dataattribute="address4"/>
			  </psdi:tablebody>

			  <psdi:grid id="Tblbuttons1" buttons="1">
				  <psdi:tablebutton text="New Row" buttontype="new"/>
			  </psdi:grid>

			  <psdi:tabledetails >

				  <psdi:grid id="grid3" colwidths="150,110,300,420"  form="mainForm" border="true"gridpadding="10">
					  <psdi:textinput label="Address Code:"		gridrow="1" gridcol="2" 		mbosetid="address"  mboattribute="addresscode"	displaytype="ZIP" defaultfocus="true"	/>
					  <psdi:textinput title="Description:"		gridrow="1" gridcol="3" 		mbosetid="address"  mboattribute="description"	displaytype="DESCRIPTION" lookup="longdesc"/>
					  <psdi:textinput label="Address :"		gridrow="2" gridcol="2" 		mbosetid="address"	mboattribute="address1"		displaytype="DESCRIPTION"/>
					  <psdi:textinput label="City:"			gridrow="3" gridcol="2" 		mbosetid="address"	mboattribute="address2"		displaytype="DESCRIPTION" sizeintable="20"/>
					  <psdi:textinput label="State/Province:"	gridrow="4" gridcol="2" 		mbosetid="address"	mboattribute="address3"		displaytype="DESCRIPTION" sizeintable="20"/>
					  <psdi:textinput label="Zip/Mail Code:"	gridrow="5" gridcol="2" 		mbosetid="address"	mboattribute="address4"		displaytype="ZIP"	/>
					  <psdi:textinput label="Country:"			gridrow="5" gridcol="4" 		mbosetid="address"  mboattribute="address5"		displaytype="DATETIME"/>


					  <psdi:grid id="Tblbuttons2" buttons="3" form="mainForm" top="125">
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
<!--end jsp\app\multisite\main.jsp  -->

