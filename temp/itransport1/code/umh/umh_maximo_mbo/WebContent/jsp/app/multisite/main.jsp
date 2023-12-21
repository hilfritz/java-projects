<!-- begin jsp\app\multisite\main.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Multisite  Main Form.


Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.multisite.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets  mboname="ORGANIZATION" actionclass="psdi.jsp.app.multisite.Actions"/>

<!--SITE bean needs to be instantiated here to do any site level actions with
	out clicking on site tab -->
<psdi:usembosetbean scope="sacontext" id="site" relationship="SITE"  parentmbo="rec" classname="psdi.jsp.beans.MboSetBean" />


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Multisite Setup - Organization </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">

	<!--Main Section-->
		<psdi:grid id="grid3" colwidths="130,110,740"   form="mainForm"  border="true" left="15" vspacing="-10">
			<psdi:textinput 	label="Organization:" 				gridrow="1" gridcol="2" 	mbosetid="rec"	mboattribute="orgid" />
			<psdi:textinput	title="Organization Description"		gridrow="1" gridcol="3" 	mbosetid="rec"	mboattribute="description"        displaytype="DESCRIPTION"	lookup="longdesc"		/>

			<psdi:textinput  	label="Base Currency 1:"				gridrow="2" gridcol="2" 	 	mbosetid="rec" 	mboattribute="basecurrency1"  lookup="currency"	  />
			<psdi:textinput	title="Base Currency 1 Description"	gridrow="2" gridcol="3" 		mbosetid="rec"		mboattribute="basecurrency1.description"        displaytype="DESCRIPTION"	lookup="longdesc" readonly="true" longdescreadonly="true"	/>

			<psdi:textinput  	label="Base Currency 2:"				gridrow="3" gridcol="2" 		mbosetid="rec" 	mboattribute="basecurrency2"  lookup="currency" />
			<psdi:textinput	title="Base Currency 2 Description"	gridrow="3" gridcol="3"  	mbosetid="rec"		mboattribute="basecurrency2.description"        displaytype="DESCRIPTION"		lookup="longdesc"	readonly="true" longdescreadonly="true" />

			<psdi:checkbox   	label="Disabled?"					gridrow="4" gridcol="2" 		mbosetid="rec"  	mboattribute="disabled" />

		</psdi:grid>

	  </form>

	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\multisite\main.jsp  -->

