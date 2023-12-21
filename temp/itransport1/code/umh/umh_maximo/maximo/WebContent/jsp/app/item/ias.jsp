<!-- begin jsp\app\item\ias.jsp.   -->
<%--
*********************************************************************************************************
Name: main.jsp

Item Assembly Structures screen.
This page is used to create a new item assembly structure , view an existing item assembly structure, and edit one.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="ias" parentmbo="rec" relationship="TOPITEMSTRUCT" />
<psdi:usembosetbean scope="sacontext" id="parentitem" parentmbo="ias" relationship="PARENT"  />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Item Master - Item Assembly Structure</title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

	<body>
	  <%@ include file="../../common/system/navbar.jsp" %>
	  <%@ include file="tabbar.jsp" %>

	  <form name="mainForm" method="post" action="ias.jsp?delayedValidation=mainForm">

<%
	SAContext sac = SAContext.get(request);
	MboSetBean rec = (MboSetBean)sac.getValue("rec");
	if (rec.getBoolean(0,"hasIAS"))
	{
%>
		<psdi:grid id="grid2" colwidths="150,120,710" form="mainForm" border="true" left="15" vspacing="-10">
			<psdi:textinput label="Top Level Item:"		gridrow="1" gridcol="2" 		mbosetid="rec" 		mboattribute="itemnum" 	menutype="item"	applink="inventor"/>
			<psdi:textinput						gridrow="1" gridcol="3" 		mbosetid="rec" 		mboattribute="description"				displaytype="DESCRIPTION" lookup="longdesc" />
			<psdi:textinput label="Current Level:"		gridrow="2" gridcol="2" 		mbosetid="ias" 		mboattribute="itemnum"	 menutype="item"/>
			<psdi:textinput						gridrow="2" gridcol="3" 		mbosetid="ias" 		mboattribute="item.description"			displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true" />
			<psdi:textinput label="Belongs To:"		gridrow="3" gridcol="2" 		mbosetid="parentitem" 	mboattribute="itemnum"  	lookup="item" menutype="itemhier" applink="item" movetoresultset="ias" movetoattribute="itemnum" movetoqbe="false" />
			<psdi:textinput						gridrow="3" gridcol="3" 		mbosetid="ias" 		mboattribute="parentitem.description"	displaytype="DESCRIPTION" lookup="longdesc" readonly="true" longdescreadonly="true" />
			<psdi:textinput label="Remark:"			gridrow="4" gridcol="2" 		mbosetid="ias" 		mboattribute="remark"					displaytype="DESCRIPTION" lookup="longdesc" />
		</psdi:grid>

		<psdi:table id="children_table"
				mbosetid="iaschildren"
				rowsperpage="12"
				tabletype="editable"
				title="Children"
				tabletype="editable"
				form="mainForm"
				parentmbo="ias"
				relationship="CHILDREN">

			<psdi:tablebody norowmsg="No children found."	enablefilter="true">
				<psdi:columndefinition description="Item" 			dataattribute="itemnum" />
				<psdi:columndefinition description="Description" 	dataattribute="item.description"	sortable="false" showfilterfield="true"/>
				<psdi:columndefinition description="Quantity" 		dataattribute="quantity" />
				<psdi:columndefinition description="Remark" 		dataattribute="remark" />
			</psdi:tablebody>

			<psdi:grid id="buttongrid1" buttons="1">
				<psdi:tablebutton text="New Row" buttontype="new"/>
			</psdi:grid>

			<psdi:tabledetails >

				<psdi:grid id="grid3"  colwidths="150,150,150,530"  form="mainForm" gridpadding="10" border="true">
					<psdi:textinput label="Item:"			gridrow="1" gridcol="2" 	mbosetid="iaschildren"		mboattribute="itemnum"			lookup="item" menutype="itemhier" applink="item" movetoresultset="ias" movetoattribute="itemnum"  defaultfocus="true" movetoqbe="false" secondapplink="inventor"/>
					<psdi:textinput label="Description:"	gridrow="1" gridcol="4" 	mbosetid="iaschildren"  	mboattribute="item.description"	displaytype="DESCRIPTION" 	lookup="longdesc" readonly="true" longdescreadonly="true" />
					<psdi:textinput label="Quantity:"		gridrow="2" gridcol="2" 	mbosetid="iaschildren"		mboattribute="quantity" />
					<psdi:textinput label="Remark:"			gridrow="2" gridcol="4" 	mbosetid="iaschildren"		mboattribute="remark"			displaytype="DESCRIPTION" 	lookup="longdesc" />

					<psdi:grid id="buttongrid2" buttons="3" top="50" form="mainForm">
						<psdi:tablebutton text="New Row" 	buttontype="new" default="true"/>
						<psdi:tablebutton text="Done" 		buttontype="close"/>
						<psdi:tablebutton text="Delete"		buttontype="delete"/>
					</psdi:grid>
				</psdi:grid>
			</psdi:tabledetails>
		</psdi:table>
<%
	}
	else
	{
%>

<table width="98%" border="0" cellspacing="0" cellpadding="0" align="center">
  <tr>
    <td class="txtmsg1">This item does not currently have an <span class="txtmsg7">Item
      Assembly Structure</span>. To create one, click on the Create
      IAS button. </td>
  </tr>
  <tr>
    <td class="bggridline1" align="left" valign="bottom"><img src="../../Supplier%20Inbox%20-%20Orders%20Tab/images/spacer_transparentpixel.gif" width="1" height="1"></td>
  </tr>
  <tr>

    <td class="txtmsg1" valign="top">
      	<div id='mainForm_default'  class='buttondiv' STYLE='position:relative; left:885; width:75; height:19; text-align:center; display:block;top:2'>
			<img class='buttonimage' id='mainForm_default_img' SRC='../../images/txt_btn_blank_on_100.gif' style='left:500; width:100; height:19' z-index='4' alt="">
			<A class='button'  style='position:absolute; top:0; left:13; width:75; height:19' href="<%= request.getContextPath() %>/jsp/app/item/ias.jsp?actions=createias&checkSecurity=true" >
			<CENTER>Create IAS</CENTER>
			</A>
			<input id='mainForm_default_hidden' type='image' src=''  border='0' name='createias' style='visibility:hidden;height:0'>
		</div>
    </td>
  </tr>
</table>
<%
	}
%>
	  </form>
	</body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\item\ias.jsp  -->
