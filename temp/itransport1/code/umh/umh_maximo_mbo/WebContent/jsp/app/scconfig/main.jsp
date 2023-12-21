<!-- begin jsp\app\scconfig\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Main page for configuring the Start Center

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.scconfig.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
		 
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="SCCONFIG" actionclass="psdi.jsp.app.scconfig.Actions"/>
<psdi:usembosetbean scope="sacontext" id="scconfigid" mboname="SCCONFIG" classname="psdi.jsp.beans.MboSetBean"/>

<psdi:handlerequest classname="psdi.jsp.common.SCNavbarHandler"/>
<psdi:handlerequest classname="psdi.jsp.app.scconfig.SCConfigHandler"/>
     
<html>

  <head>
  <title>MAXIMO - Layout and Configuration </title>
  <link rel=stylesheet type="text/css" href="../../css/power.css"> 
  </head>
 

	<body>
	
	  <%@ include file="../../common/system/scnavbar.jsp" %>
	  	   
<br>
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				Choose your content by selecting the Add Content button in the respective column.  To add multiple instances of the same portlet type within the same column, repeat this process. To revert to the default Start Center, clear the Activate check box. 
			</td>
		</tr>
	</table>			
</psdi:helpgrid>

	  <form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  
		
		<!--Main SCConfig Section-->  			
 		<psdi:grid id="grid1"  left="15" top="125" height="240" border="true" colwidths="980" form="mainForm">
 		
				<!-- Select Layout Grid -->
				<psdi:grid id="grid2" colwidths="200,50,200,510" left="10" top="10" vspacing="-10" height="45" form="mainForm"  border="true" >
					<%-- <psdi:textinput label="Select Column Layout:" required="true" title="Select Column Layout:" gridrow="1" gridcol="2"	mboattribute="layout"	mbosetid="scconfigid"	lookup="valuelist"/> --%>
					<psdi:combobox	label="Select Column Layout:"		gridrow="1" gridcol="2"	mboattribute="layout" 	mbosetid="scconfigid" width="155"/>
					<psdi:checkbox  label="Activate"  	gridrow="1"	gridcol="4"    mboattribute="active" 	mbosetid="scconfigid"/>
  				</psdi:grid>
					
			 <!-- Table to display left column data -->
  				<%--<psdi:grid id="grid3" colwidths="482" top="65" left="2" vspacing="-10" form="mainForm"  border="false" > --%>
  				<div id="grid3" style="position:absolute; top:65; left:2;width:482; margin:-1; height:44"  >
					<psdi:table id="left_col_table"   											
						mbosetid="leftcolcontent"  
						scope="sacontext" 
						parentmbo="scconfigid"
						relationship="LAYOUTLEFT"
						rowsperpage="5" 
						title="Left Column"
						tabletype="editablenodetails"
						form="mainForm"
						width ="470">

						<psdi:tablebody norowmsg="No content selected for left column." enablefilter="false" scrollable ="true">
							<psdi:columndefinition description="Portlet Type" 	dataattribute="portlet.description" width="220" sortable="false"/>
							<psdi:columntextinput description="Display As" 	mboattribute="description" width="220" displaytype="DESCRIPTION" sortable="false"/>
					         <psdi:columntextinput description="Order" 	mboattribute="ordernum" width="30" size="2" sortable="false"/>
						</psdi:tablebody>				

						<psdi:grid id="BtnGrid1" buttons="1" form="mainForm">
							<psdi:button text="Add Content" name="addleft" />
						</psdi:grid>							
					</psdi:table>
   				<%-- </psdi:grid> --%>
				</div>

			 <!-- Table to display right column data -->
  				<%--<psdi:grid id="grid5" colwidths="482" left="492" top="65" vspacing="-10"  form="mainForm"  border="false" > --%>
  				<div id="grid5" style="position:absolute; top:65; left:492;width:482; margin:-1; height:44" >
  				
					<psdi:table id="right_col_table"   											
						mbosetid="rightcolcontent"  
						scope="sacontext"  
						rowsperpage="5" 
						title="Right Column"
						tabletype="editablenodetails"
						parentmbo="scconfigid"
						relationship="LAYOUTRIGHT"
						form="mainForm"
						width ="470">

						<psdi:tablebody norowmsg="No content selected for right column." enablefilter="false" scrollable ="true">
							<psdi:columndefinition description="Portlet Type" 	dataattribute="portlet.description" width="220" sortable="false"/>
							<psdi:columntextinput description="Display As" 	mboattribute="description" width="220" displaytype="DESCRIPTION" sortable="false"/>
					         <psdi:columntextinput description="Order" 	mboattribute="ordernum" width="30" size="2" sortable="false"/>
						</psdi:tablebody>
					 	
						<psdi:grid id="BtnGrid3" buttons="1" form="mainForm">
						 	<psdi:button text="Add Content" name="addright"/>
						</psdi:grid>										
					</psdi:table>   					
  				</div>  
  				
  				<psdi:grid id="grid6" top="240" buttons="2" form="mainForm">
					 	<psdi:button text="OK" name="ok"/>
					 	<psdi:button text="Cancel" name="cancel"/>
				 </psdi:grid>
				 
  				
		</psdi:grid>
		
	  </form>
	</body>	
</html>


<%@ include file="../../common/system/footer.jsp" %>		
<!--end jsp\app\scconfig\main.jsp  -->