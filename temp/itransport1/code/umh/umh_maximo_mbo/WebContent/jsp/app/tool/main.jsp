<!-- begin jsp\app\tool\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Tools Main Form.
This page is used to create a new tool, view an existing tool.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.tool.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey beans --%>
<psdi:standardappsets mboname="TOOL" actionclass="psdi.jsp.app.tool.Actions"/>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 

<html>

  <head>
  <title>MAXIMO - Tools - Tool </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>
 

	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  

		<!--Main Tools Section-->  			
			<psdi:grid id="grid3" colwidths="100,110,300,100,100,100,170"   left="15" vspacing="-10" form="mainForm"  border="true" >
				<psdi:textinput label="Tool:" 			gridrow="1" gridcol="2" mbosetid="rec" 	mboattribute="toolnum" />
				<psdi:textinput title="Tool Description"	gridrow="1" gridcol="3" mbosetid="rec" 	mboattribute="description" 	displaytype="DESCRIPTION"	lookup="longdesc"	adjleft="-2"	/>	
				<psdi:textinput label="Quantity:"			gridrow="1" gridcol="5" mbosetid="rec" 	mboattribute="toolqty"				  />
				<psdi:checkbox  label="Stocked?"			gridrow="1" gridcol="7" mbosetid="rec" 	mboattribute="stocked"		 />
				<psdi:textinput  label="Vendor:"			gridrow="2" gridcol="2" mbosetid="rec" 	mboattribute="vendor"  		lookup="companies" menutype="NORMAL" applink="company" />
				<psdi:textinput title="VendorDescription"	gridrow="2" gridcol="3" mbosetid="rec" 	mboattribute="companyname" 	displaytype="DESCRIPTION"	lookup="longdesc"	mboattribute="companies.name" readonly="true" longdescreadonly="true"	adjleft="-2"	/>
				<psdi:textinput  label="Rate:"			gridrow="2" gridcol="5" mbosetid="rec" 	mboattribute="toolrate"	 />	
				<psdi:checkbox  label="Outside?"	  		gridrow="2" gridcol="7" mbosetid="rec" 	mboattribute="outside"		 />
			</psdi:grid>
	  </form>

	</body>
	
</html>

<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\tool\main.jsp  -->
				
