
<!--                                   begin jsp\app\tstreg\main.jsp.                    -->



<%--                                  
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
                 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                    set, rec, query, bookmarks, tempforkey, & prefs beans                  --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="LOC_TYP = 'REGION' AND TYPE='OPERATING'">
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_ctlr" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="FEEDER_CABLE" defaultvalue="S"/>
<psdi:appdefault mboattribute="LOC_TYP" defaultvalue="REGION"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
</psdi:standardappsets>



<psdi:actionpopupslist actionslist="LOCSTATUS"/>
      <% 
       
        MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
        %>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Regions - Region</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="150,830"	 form="mainForm"	 height="251"	 left="15"	 title="Region Details"	 vspacing="-10" >

            <!--                                                      Main Location Section                           -->
            <psdi:grid 	 id="grid2"	 colwidths="150,110,152,199,176,139,48"	 form="mainForm"	 height="70"	 left="3"	 top="30"	 vspacing="10" >

               <%--               <psdi:textinput   label="Type:"  gridrow="1"  gridcol="6"  mbosetid="rec"  mboattribute="loc_typ"  displaytype="DEFAULT" readonly="true"  />
                               --%>
               <psdi:textinput 	 label="Region ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	/>
               
         <%	if (!rec.isNewRow())
	{
%>
               <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="6"	 mbosetid="rec"	 
               mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tstlocations1"/>
               
<%
	}else{
          msBean.getMbo().setValue("LO1","DIVISION");
%>
     
     			<psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="6"	 mbosetid="rec"	 
               mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tstlocations1"/>
     
     
<%
	}
%>          
               <psdi:checkbox 	gridcol="2"	 gridrow="2"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"/>
               
               
	<%--                 
	
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Priority"	 mboattribute="IS_PRIORITY"	 mbosetid="rec"	 />
               <psdi:textinput 	 label="Contract Route:"	 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="CNTRT_ROUTE_FLG"	 lookup="contractroutes"/>
               <psdi:textinput 	 label="Priority:"	 gridrow="3"	 gridcol="6"	 mbosetid="rec"	 mboattribute="priority"	 displaytype="DEFAULT"/>
                             
                 --%>
            </psdi:grid>
            <psdi:grid 	 id="grid5"	 colwidths="106,143"	 form="mainForm"	 left="709"	 title="Data Modified"	 top="131"	 vspacing="10" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT" readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME" readonly="true" 	 lookup="datelookup"/>
            </psdi:grid>
            <psdi:textarea 	 gridcol="2"	 gridrow="4"	 label="Region Remarks:"	 mboattribute="rmk"	 mbosetid="rec"	 numcols="90"	 numrows="9"/>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                  end jsp\app\tstreg\main.jsp                   -->
