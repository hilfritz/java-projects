<!-- begin jsp\app\item\storeroom.jsp.   -->
<%--
*********************************************************************************************************
Name: storeroom.jsp

Add Items to Storerooms Form.
This page is used to items to storerooms that belong to the logged-in users site.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.item.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>

<html>

  <head>
  <title>MAXIMO - Item Master - Storerooms</title>
  <link rel=stylesheet type="text/css" href="../../css/power.css">
  </head>

  <body>
  <%@ include file="../../common/system/navbar.jsp" %>
  <%@ include file="tabbar.jsp" %>

  <form name="mainForm" method="post" action="storeroom.jsp?delayedValidation=mainForm">

    <!--Main IAS Section-->
    <!-- Search Grid 1 -->

    <psdi:grid id="grid2" colwidths="150,150,680"   form="mainForm" border="true"  border="true" left="15" vspacing="-10">
          <psdi:textinput label="Item:" 	gridrow="1" gridcol="2" 	displaytype="DATETIME" mboattribute="ITEMNUM"			mbosetid="rec"	 menutype="item"/>
          <psdi:textinput    				gridrow="1" gridcol="3" 	title="Description" 		mboattribute="DESCRIPTION"		mbosetid="rec"	displaytype="DESCRIPTION" lookup="longdesc"/>
    </psdi:grid>

    <psdi:table id="inventorytable"
                mbosetid="inventory"
                rowsperpage="12"
                title="Storeroom Information"
                form="mainForm"
                mboname="INVENTORY"
                parentmbo="rec"
                relationship="INVENTORY"
                width="980">

               <psdi:tablebody norowmsg="No storeroom information found."	enablefilter="true">
                      <psdi:columndefinition description="Storeroom"		dataattribute="location"/>
                     <psdi:columndefinition description="Stock Category"	dataattribute="category" />
                     <psdi:columndefinition description="Standard Cost"	dataattribute="stdcost" />
                     <psdi:columndefinition description="Average Cost"		dataattribute="avgcost" />
                     <psdi:columndefinition description="Last Receipt Cost"	dataattribute="lastcost" />
                     <psdi:columndefinition description="Storeroom Balance"	dataattribute="curbaltotal" sortable="false"/>
                      <psdi:columndefinition description="Default Bin"		dataattribute="binnum" />
                      <psdi:columndefinition columntype="markfordelete" />
             </psdi:tablebody>

    </psdi:table>

 </form>
 </body>
</html>

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\ias\storeroom.jsp  -->

