<!-- begin jsp\app\craft\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Craft Main Form.
This page is used to create a new craft, view an existing craft, and edit a craft.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.craft.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
		 
<%@ include file="../../common/system/header.jsp" %>

<%--  set, rec, query, bookmarks, tempforkey, & prefs beans --%>
<psdi:standardappsets mboname="LABOR" actionclass="psdi.jsp.app.craft.Actions"/>


<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 
<psdi:handlerequest classname="psdi.jsp.app.craft.LaborCraftsHandler"/> 
<html>

<head>
<title>MAXIMO - Crafts - Craft</title>
<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>
<%@ include file="../../common/system/navbar.jsp" %>
<%@ include file="tabbar.jsp" %>

<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  
  
<!--Main Craft Section-->  
<!-- Search Grid 1 -->
<psdi:grid id="grid1" border="true" height="160" left="15" vspacing="-10">

	<psdi:grid id="grid2" border="true" height="50" colwidths="120,100,760"  top="0"	form="mainForm" >
	
			<psdi:textinput 	label="Craft:" 				gridrow="1" gridcol="2" mboattribute="laborcode"	mbosetid="rec"	/>
			<psdi:textinput	title="Craft Description"		gridrow="1" gridcol="3" mboattribute="name" 	mbosetid="rec"	displaytype="DESCRIPTION"	lookup="longdesc"		/>
	
	</psdi:grid>
	
	<psdi:grid id="grid4" colwidths="420" title="Details" top="49" border="true" height="115" >
		<psdi:grid id="grid5"  vspacing="-20" colwidths="120,110,80,120" form="mainForm" >	
			<psdi:textinput label="Calendar:"				gridrow="1" gridcol="2" mboattribute="calnum"		mbosetid="rec" lookup="calendar"/>
			<psdi:textinput label="Quantity:"				gridrow="1" gridcol="4" mboattribute="quantity"		mbosetid="rec"	/>
			<psdi:checkbox	 label="Outside?"				gridrow="2" gridcol="2" mboattribute="outside"    	mbosetid="rec"	/>
		</psdi:grid>				
	</psdi:grid>	
	
	<psdi:grid id="grid6" colwidths="270" title="Pay/Cost" top="49" left="419" border="true" height="115" >
		<psdi:grid id="grid7"  vspacing="-20" colwidths="120,160" form="mainForm" >	
			<psdi:textinput label="Pay Rate:"				gridrow="1" gridcol="2" mboattribute="payrate" 	     mbosetid="rec"	 />
			<psdi:textinput label="Overtime Scale:"			gridrow="2" gridcol="2" mboattribute="otscale"		mbosetid="rec"		lookup="valuelist"		/>
		</psdi:grid>				
	</psdi:grid>	
	
	<psdi:grid id="grid8" colwidths="292" title="YTD Hours" top="49" left="688" border="true" height="115" >
		<psdi:grid id="grid9"  vspacing="-20" colwidths="120,140" form="mainForm" >	
			<psdi:textinput label="Regular:"				gridrow="1" gridcol="2" mboattribute="reportedhrs" 	mbosetid="rec"	 />
			<psdi:textinput label="Overtime:"				gridrow="2" gridcol="2" mboattribute="ytdothrs"		mbosetid="rec"	 />
		</psdi:grid>				
	</psdi:grid>
</psdi:grid>			
		

<psdi:table id="labor_table" 
		mbosetid="associatelabor"
		scope="sacontext" 
		rowsperpage="8" 
		title="Associated Labor"
		tabletype="editable"
		form="mainForm" mboname="LABOR" parentmbo="rec" relationship="laborcraft"  orderby="laborcode">
		
		<psdi:tablebody norowmsg="No labor found."	enablefilter="true">
				<psdi:columndefinition description="Labor"  dataattribute="laborcode"	width="16%" />
				<psdi:columndefinition description="Name"  	dataattribute="name" />		
		</psdi:tablebody>

		<psdi:grid id="buttongrid1" buttons="1"  form="mainForm"> 
				<psdi:tablebutton  text="New Row" buttontype="new" />
		</psdi:grid>
	
		<psdi:tabledetails>
			<psdi:grid id="grid6" colwidths="100,110,50,300,420" form="mainForm"  border="true"	gridpadding="15">	
				<psdi:textinput label="Labor:" 			gridcol="2"		gridrow="1"		mboattribute="laborcode"		mbosetid="associatelabor" defaultfocus="true"	lookup="laboronly" applink="labor" menutype="normal" />
				<psdi:textinput label="Name:" 			gridcol="4"		gridrow="1" 		mboattribute="name" 		mbosetid="associatelabor" displaytype="DESCRIPTION"		lookup="longdesc" readonly="true" longdescreadonly="true" />

				<psdi:grid id="buttongrid2" buttons="3" form="mainForm" top="30"> 
					<psdi:tablebutton text="New Row" buttontype="new"	default="true"/> 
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
<!--end jsp\app\craft\main.jsp  -->
				
