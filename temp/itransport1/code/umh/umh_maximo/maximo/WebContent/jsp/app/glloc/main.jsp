
<!--                                 begin jsp\app\glloc\main.jsp.                   -->

<%--                                
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

author : adji
*********************************************************************************************************
                --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                  set, rec, query, bookmarks, tempforkey, & prefs beans                 --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="SITEID = 'GLIDE' and TYPE <> 'LABOR'">
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="loc_typ" defaultvalue="LOCATION"/>
</psdi:standardappsets>
<psdi:actionpopupslist actionslist="LOCSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - GLIDE Locations - Location</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
             
        String checkingString;  
        
        MboSetRemote mbosetremote;
        MboRemote mboremote;

       
       
     %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="183,797"	 form="mainForm"	 height="463"	 left="15"	 title="Location Details"	 vspacing="-10" >

            <!--                                                    Main Location Section                          -->
            <psdi:grid 	 id="grid2"	 colwidths="182,121,159,141,177,156,38"	 form="mainForm"	 height="246"	 left="3"	 top="30"	 vspacing="10" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Location Description"/>
               <psdi:textinput 	 label="Leased Line No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LEASE_LINE_NUM"	 title="Location"/>
               <psdi:textinput 	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="loc_typ"	 style="display:none;"/>
               <psdi:textinput 	 label="Power Supply Account No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PUB_ACC_NUM"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Asset No:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="ASSET_NUM"	 displaytype="DEFAULT"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="3"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"	 title="Equipment Up?"/>
               <psdi:textinput 	 label="Construction Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Demolished Date:"	 gridrow="4"	 gridcol="4"	 mbosetid="rec"	 mboattribute="DECOMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Construction Cost:"	 gridrow="4"	 gridcol="6"	 mbosetid="rec"	 mboattribute="ASSET_COST"	 displaytype="DEFAULT"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="5"	 label="Commisioning Remarks:"	 mboattribute="COMM_RMK"	 mbosetid="rec"	 numcols="75"	 numrows="10"/>
            
            
                                         
         <%	if (!rec.isNewRow())
	{
%>
 				<psdi:textinput 	 label="Parent Location:"	  gridrow="1"	 gridcol="6"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="locations"	 />
               
<%
	}else{
%>
      			<psdi:textinput 	 label="Parent Location:"	   gridrow="1"	 gridcol="6"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="locations"	 />
              
<%
	}
%>       
        
        
        
            </psdi:grid>
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="141,197"	 form="mainForm"	 left="642"	 title="Installation Details"	 top="124" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contract Start Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.str_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.end_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="141,197"	 form="mainForm"	 height="186"	 left="642"	 title="Maintenance Details"	 top="277" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contract Start Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.str_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.end_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:textarea 	 gridcol="2"	 gridrow="12"	 label="Location Remarks:"	 mboattribute="rmk"	 mbosetid="rec"	 numcols="75"	 numrows="9"/>
            <psdi:grid 	 id="grid5"	 colwidths="106,143"	 form="mainForm"	 left="77"	 top="410"	 vspacing="0" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                end jsp\app\glloc\main.jsp                  -->
