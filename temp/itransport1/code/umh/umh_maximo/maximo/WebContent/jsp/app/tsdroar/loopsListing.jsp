
<!--                                                                   begin jsp\app\location\main.jsp.                                    -->

<%--                                                                  
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                                 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="java.text.SimpleDateFormat,psdi.server.*,java.sql.*,psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                           
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="132,121,136,108,121,354"	 form="mainForm"	 height="120" >
                     <psdi:textinput 	 label="Loop No:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="EQ21"/>
                     <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Loop Disabled?"	 mboattribute="DISABLED"	 mbosetid="LOC_EQ"/>
                     <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="LOOP_TYP"	 lookup="looptypes"/>
                     <psdi:textinput 	 label="Function:"	 gridrow="2"	 gridcol="4"	 mbosetid="LOC_EQ"	 mboattribute="FUNC"	 displaytype="DEFAULT"	 readonly="true"/>
                     <psdi:textinput 	 label="Monitoring Level:"	 gridrow="2"	 gridcol="6"	 mbosetid="LOC_EQ"	 mboattribute="MON_LVL"	 lookup="monlevels"/>
                     <psdi:textinput 	 label="Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="rmk"	 displaytype="DESCRIPTION"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,119"	 form="mainForm"	 left="738"	 title="Data Modified"	 top="3" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"/>
                     </psdi:grid>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="1"	 buttonwidth="120"	 form="mainForm"	 top="20" >
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>                                         set, rec, query, bookmarks, tempforkey, & prefs beans                                  --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location"  apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING' ">
</psdi:standardappsets>
<psdi:actionpopupslist actionslist="LOCSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />


<html>
   <head>
<title>TLS Road Opening Restriction</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
<link rel=stylesheet type="text/css" href="../../css/power.css">
<%@ include file="ste_table.jsp" %>
      
      
<psdi:grid id="grid1" left="15" border="true" height="50" colwidths="980" vspacing="20">

   <h3 align="center" >Restriction & Monthly Report of Faulty Detector</h3>
    
    
    <br>
    
    
    
	<table width="100%" border="0" cellspacing="2" cellpadding="2" >
	  <tr>
	    <td valign="middle" valign="top"  width="*" align="center">
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm2" target="_blank">  
			<input type="submit" value="Save to Excel File CENTRAL DIVISION" onClick="window.location.reload()">

			<input type="hidden" name="file_type" value="1"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm3" target="_blank">  
			<input type="submit" value="Save to Excel File EAST DIVISION" onClick="window.location.reload()">

			<input type="hidden" name="file_type" value="2"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm4" target="_blank">  
			<input type="submit" value="Save to Excel File NORTH DIVISION" onClick="window.location.reload()">

			<input type="hidden" name="file_type" value="3"></form>
			<form action="ste_discrepancy_listing_main_save_file.jsp" method="post" name="addFileForm5" target="_blank">  
			<input type="submit" value="Save to Excel File WEST DIVISION" onClick="window.location.reload()">

			<input type="hidden" name="file_type" value="4"></form>
			
		</td>	
	  </tr>
	</table>

	
</psdi:grid>
      
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>