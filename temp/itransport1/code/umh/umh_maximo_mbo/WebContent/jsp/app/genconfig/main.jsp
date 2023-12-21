<!-- begin jsp\app\genconfig\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Main page for configuring the Result Set  Portlet

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.genconfig.*,psdi.jsp.app.scconfig.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="GENCONFIG" actionclass="psdi.jsp.app.scconfig.Actions"/>
<psdi:usembosetbean scope="sacontext" id="scconfigid" mboname="SCCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutall" parentmbo="scconfigid" mboname="LAYOUT" relationship = "LAYOUTALL" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="genconfig" parentmbo="layoutall" mboname="GENCONFIG"  relationship = "GENERICCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="savedqueries" mboname="QUERY" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="rscols" mboname="RESULTSETCOLS" classname="psdi.jsp.beans.MboSetBean"/>

<html>

  <head>
  <title>MAXIMO - Result Set Setup </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>
 
 	  <%@ include file="../../common/system/scnavbar.jsp" %>  
 	  
<psdi:handlerequest classname="psdi.jsp.common.SCNavbarHandler"/>
<psdi:handlerequest classname="psdi.jsp.app.genconfig.GenericConfigHandler"/>


<%
String sQueryName = GenericConfigHandler.getQueryName(pageContext);
String sQueryMessage = "";
String sColumnMessage = "";

if(!sQueryName.equals(""))
{	
	sColumnMessage  = "Column Layout for '"+sQueryName+"'";
	sQueryMessage = "Current Query: '"+sQueryName+"'";
}
else
{
	sQueryMessage = "Select a Saved Query";
	sColumnMessage = "Column Layout";
}

%>

	<body>
		   
	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  
	
		<!--Main GenConfig Section-->  			
 		 <psdi:grid id="grid1" colwidths="75,150,100,150,125,125,255" left="15" height="45" border="true" form="mainForm">
			 <psdi:textinput label="Portlet:" title="Portlet" gridrow="1" gridcol="2"	mboattribute="portlet.description"	readonly="true" mbosetid="layoutall" size="20"/>
 			 <psdi:textinput label="Display As:" title="Display As:" gridrow="1" gridcol="4"	mboattribute="description"	mbosetid="layoutall" size="20"/>
 		</psdi:grid>
 	<br>			
	<psdi:tabgroup id="gentabs" tabcount="2" type="table" param="tabletab" width ="240" left="13">

		<psdi:tab
			default="true"
			tabid="Queries"
			text="Saved Queries"			
			href="main.jsp?tabletab=Queries" />

		<psdi:tab
			tabid="Columns"
			text="Column Layout"
			href="main.jsp?tabletab=Columns" />

	</psdi:tabgroup>

	<psdi:tabbody tabgroup="gentabs" tabid="Queries">
	
		<psdi:grid id="grid1" left="15" vspacing="0" colwidths="980" form="mainForm" border="true">
		<br>
			<psdi:table id="queries_table"
				mbosetid="savedqueries"
				rowsperpage="20"
				title = "<%= sQueryMessage %>"
				form="mainForm">

				<psdi:tablebody norowmsg="No Saved Queries Found." enablefilter="true" returnattribute="clausename">
					<psdi:columndefinition columntype="returnrow" parameters="selectedrow" image="../../images/lookup_select.gif" imagealttextkey="selectrecord"/>				
					<psdi:columndefinition description="Name"	dataattribute="clausename"	width="33%" />
					<psdi:columndefinition description="Description"	dataattribute="description"	width="33%" />
					<psdi:columndefinition description="Application"	dataattribute="maxapps.description"	width="33%" sortable="false" showfilterfield="false	"/>				
				</psdi:tablebody>			
			</psdi:table>
				<psdi:grid id="btns1" buttons="2" form="mainForm">
				 	<psdi:button text="OK" name="ok" default="true" />				
				 	<psdi:button text="Cancel" name="cancel" />
				</psdi:grid>			
		</psdi:grid>
	</psdi:tabbody>

	<psdi:tabbody tabgroup="gentabs" tabid="Columns">
	
		<psdi:grid id="grid2" left="15" vspacing="0" colwidths="980" form="mainForm" border="true">
				<br>
			<psdi:table id="columns_table"
				mbosetid="genconfig"
				tabletype="multiselect"
				rowsperpage="20"
				title = "<%= sColumnMessage %>"
				form="mainForm">

				<psdi:tablebody norowmsg="No columns to choose from" enablefilter="true">
			   		<psdi:columndefinition description="Column" width="30%" 	dataattribute="querycolumn"	/>
					<psdi:columntextinput description="Display As" width="67%"	mboattribute="description" size="50"/>
			        <psdi:columntextinput description="Order" 	mboattribute="columnorder" width="3%" size="2"/>
				</psdi:tablebody>
			</psdi:table>			
				<psdi:grid id="btns2" buttons="2" form="mainForm">
					<psdi:button text="OK" name="ok" default="true" />
				 	<psdi:button text="Cancel" name="cancel" />
				</psdi:grid>
			</psdi:grid>
	</psdi:tabbody>
			
	  </form>
	</body>	
</html>


<%@ include file="../../common/system/footer.jsp" %>		
<!-- begin jsp\app\genconfig\main.jsp.   -->