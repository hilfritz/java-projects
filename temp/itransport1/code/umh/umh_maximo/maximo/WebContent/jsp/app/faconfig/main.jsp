<!-- begin jsp\app\faconfig\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Main page for configuring the Favorite Applications Portlet

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.faconfig.*,psdi.jsp.app.scconfig.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="FACONFIG" actionclass="psdi.jsp.app.faconfig.Actions"/>
<psdi:usembosetbean scope="sacontext" id="scconfigid" mboname="SCCONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="layoutall" parentmbo="scconfigid" mboname="LAYOUT" relationship = "LAYOUTALL" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="faconfig" parentmbo="layoutall" mboname="FACONFIG"  relationship = "FACONFIG" classname="psdi.jsp.beans.MboSetBean"/>
<psdi:usembosetbean scope="sacontext" id="mua" mboname="MAXUSERAUTH" classname="psdi.jsp.beans.MboSetBean"/>
<html>

  <head>
  <title>MAXIMO - Favorite Applications Setup</title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>
 
 	  <%@ include file="../../common/system/scnavbar.jsp" %>  
 	  
<psdi:handlerequest classname="psdi.jsp.common.SCNavbarHandler"/>
<psdi:handlerequest classname="psdi.jsp.app.faconfig.FAConfigHandler"/>

	<body>

	   
	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  
		
		<!--Main FAConfig Section-->  			
 		 <psdi:grid id="grid1" colwidths="75,150,100,150,125,125,255" left="15" height="45" border="true" form="mainForm">
			 <psdi:textinput label="Portlet:" title="Portlet" gridrow="1" gridcol="2"	mboattribute="portlet.description"	readonly="true" mbosetid="layoutall" size="20"/>
 			 <psdi:textinput label="Display As:" title="Display As:" gridrow="1" gridcol="4"	mboattribute="description"	mbosetid="layoutall" size="20"/>
 		</psdi:grid>
		
 		<psdi:grid id="grid1" colwidths="980" vspacing="20" left="15" border="true" form="mainForm">		
 		<BR>
			<psdi:table id="allapps"				
				mbosetid="mua"				
				rowsperpage = "50"
				tabletype="multiselect"
				form="mainForm"
				width="950"
				left="13">

				<psdi:tablebody norowmsg="No applications accessible to choose from." enablefilter="false">
			   		<psdi:columndefinition description="Application" width="50%" 	dataattribute="maxapps.description"	sortable="false"/>
			   		<psdi:columndefinition description="Module" width="50%"	dataattribute="maxapps.maxmodules.description" sortable="false"/>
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
<!--end jsp\app\faconfig\main.jsp  -->	