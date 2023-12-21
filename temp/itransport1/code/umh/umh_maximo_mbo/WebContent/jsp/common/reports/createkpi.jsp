<!-- begin jsp\common\report\createkpi.jsp.   -->
<%-- 
*********************************************************************************************************
Name: creatkpi.jsp

This page is called from result set pages of selected apps for creating a KPi based on the result

Copyright 2003 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:usembosetbean scope="sacontext" id="creatkpi" mboname="KPIMAIN" actionset="true" classname="psdi.jsp.beans.MboSetBean" />

<psdi:handlerequest classname="psdi.jsp.common.KPIFromQBEHandler"/> 

<html>

<head>
	<title>MAXIMO - KPI - Create KPI </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>
<psdi:dialogtitle title="Create KPI" />

<%@ include file="../../common/system/menubar.jsp" %>
		<br>
		
<psdi:helpgrid id="help" cssclass="helpgrid">
	<table width="100%" align="center">
		<tr>    
			<td width="3%" valign="top">
			<IMG border="0" SRC="../../images/icon_details.gif">
			</td>
			<td class="help">
				To create a KPI using your current query, fill out the form below. To run or edit the KPI, go to the KPI application or set up your personalized Start Center to display the corresponding KPI.
			</td>
		</tr>
	</table>			  
</psdi:helpgrid>

	<form name="mainForm" method="post" action="../../common/reports/createkpi.jsp?delayedValidation=mainForm">  

	<psdi:grid id="grid1" left="15" border="true" form="mainForm">
	   <psdi:grid id="grid2" left="10" colwidths="150,120,200,70,200,220"  border="true" form="mainForm">
	   
			<psdi:textinput label="KPI Name:" 	defaultfocus="true"	gridrow="1" gridcol="2" mboattribute="KPINAME" mbosetid="creatkpi" size="16"/>
			<psdi:textinput 				 		gridrow="1" gridcol="3" mboattribute="DESCRIPTION" mbosetid="creatkpi" displaytype="DESCRIPTION" lookup="longdesc"/>					
			<psdi:combobox label="Calculation Type:" 	gridrow="1" gridcol="6" mboattribute="FORMAT" mbosetid="creatkpi" width="120"/>
			
			<psdi:label	text="Select:" 			gridrow="3" gridcol="1"       />
				<psdi:textarea  				gridrow="3" gridcol="2"    	mbosetid="creatkpi"	mboattribute="SELECTSTMT" numrows="6" numcols="60" />
			<psdi:label	text="Where:" 			gridrow="3" gridcol="4"       />
				<psdi:textarea  				gridrow="3" gridcol="5"    	mbosetid="creatkpi"	mboattribute="CLAUSE" numrows="6" numcols="60" />				

	 		<psdi:textinput label="Caution At:" gridrow="8" gridcol="2" mboattribute="CAUTIONMIN" mbosetid="creatkpi" size="16"/>
			<psdi:textinput label="Alert At:" gridrow="9" gridcol="2" mboattribute="CAUTIONMAX" mbosetid="creatkpi" size="16"/>			
			<psdi:textinput label="Target:" 		gridrow="10"  gridcol="2" mboattribute="TARGET" mbosetid="creatkpi" size="16"/>
			<psdi:checkbox	label="Real Time:"		gridrow="11" gridcol="2" 	mbosetid="creatkpi"	mboattribute="REALTIME"	/>						
						
			<psdi:textinput label="Created By:" 	gridrow="8" gridcol="4" mboattribute="OWNER" mbosetid="creatkpi" displaytype="DATETIME" lookup="labor" menutype="normal" applink="labor"  applinkkey="laborcode"  />
			<psdi:textinput label="Created On:" 	gridrow="9" gridcol="4" mboattribute="KPIDATE" mbosetid="creatkpi" displaytype="DATETIME" lookup="datelookup" readonly="true"/>			
			<psdi:checkbox	label="Make Public?"	gridrow="10" gridcol="4" mbosetid="creatkpi"	mboattribute="ISPUBLIC"	/>			
			<psdi:textinput		label="Link ID:"		gridrow="11" gridcol="4"	mboattribute="REPORTNAME" displaytype="DATETIME" 	mbosetid="creatkpi" />			

    </psdi:grid>
		
	<psdi:grid id="btnGrid" buttons="2"  form="mainForm" >
			<psdi:button text="OK" name="ok" default="true" />
			<psdi:button text="Cancel" name="cancel" />
    </psdi:grid>
</psdi:grid>
				
</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>		

<!--end jsp\common\report\createkpi.jsp  -->
				

				