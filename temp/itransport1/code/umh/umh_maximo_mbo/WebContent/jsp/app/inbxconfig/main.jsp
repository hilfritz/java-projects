<!-- begin jsp\app\inbxconfig\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Main page for configuring the Inbox / Assignment Portlet

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.inbxconfig.*,psdi.jsp.app.scconfig.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="INBXCONFIG" actionclass="psdi.jsp.app.inbxconfig.Actions"/>
<psdi:usembosetbean scope="sacontext" id="scconfigid" mboname="SCCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutall" parentmbo="scconfigid" mboname="LAYOUT" relationship = "LAYOUTALL" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="inboxconfig" parentmbo="layoutall" mboname="INBXCONFIG"  relationship = "INBXCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean	scope="sacontext" id="inbox" mboname="WFASSIGNMENT" classname="psdi.jsp.app.inbox.InboxBean"  orderby="siteid ASC, priority DESC"/>

<html>

  <head>
  <title>MAXIMO - Inbox / Assignments Setup </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>
 
 	  <%@ include file="../../common/system/scnavbar.jsp" %>  
 	  
<psdi:handlerequest classname="psdi.jsp.common.SCNavbarHandler"/>
<psdi:handlerequest classname="psdi.jsp.app.inbxconfig.InboxConfigHandler"/>

	<body>
		   
	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  
		
		<!--Main InbxConfig Section-->  			
 		 <psdi:grid id="grid1" colwidths="75,150,100,150,125,125,255" left="15" height="45" border="true" form="mainForm">
			 <psdi:textinput label="Portlet:" title="Portlet" gridrow="1" gridcol="2"	mboattribute="portlet.description"	readonly="true" mbosetid="layoutall" size="20"/>
 			 <psdi:textinput label="Display As:" title="Display As:" gridrow="1" gridcol="4"	mboattribute="description"	mbosetid="layoutall" size="20"/>
 		</psdi:grid>
		
 		<psdi:grid id="grid1" colwidths="980" vspacing="20" left="15" border="true" form="mainForm">		
 		<BR>
			<psdi:table id="inboxTable"				
				mbosetid="inboxconfig"				
				rowsperpage = "31"
				tabletype="multiselect"
				form="mainForm"
				width="950"
				left="13">

				<psdi:tablebody norowmsg="No inbox columns to choose from" enablefilter="open" scrollable="true">
                    <%--<psdi:columncheckbox mboattribute="display" sortable="false"/>--%>
			   		<psdi:columndefinition description="Column" width="37%" 	dataattribute="inboxcolumn"	sortable="true" />
					<psdi:columntextinput description="Display As" width="60%"	mboattribute="description" size="50" sortable="true"/>
			        <psdi:columntextinput description="Order" 	mboattribute="ordernum" width="3%" size="2" sortable="true"/>
				</psdi:tablebody>
			
				<psdi:grid id="btns1" buttons="2" form="mainForm">
					<psdi:button text="OK" name="ok" default="true" />
				 	<psdi:button text="Cancel" name="cancel" />
				</psdi:grid>
			</psdi:table>	
			<BR>			
 		</psdi:grid>			
		
	  </form>
	</body>	
</html>


<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\inbxconfig\main.jsp  -->	