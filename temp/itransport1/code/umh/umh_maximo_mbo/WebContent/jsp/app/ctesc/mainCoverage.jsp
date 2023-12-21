
<!--                     begin jsp\app\ctesc\mainCoverage.jsp.                                        -->

<%--                                                                          
*********************************************************************************************************
Name: mainCoverage.jsp

mainCoverage page

author : florence
*********************************************************************************************************
                                     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="SERVICECONTRACT" actionclass="psdi.jsp.app.serv.Actions"  apprestrictions="PRIMARYSITEID = 'CTE'" >
<psdi:appdefault mboattribute="Processed" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Service Contracts - Coverage</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%@ page import="java.text.*" %>
      <form	 action="mainCoverage.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 form="mainForm"	 height="88"	 left="16" >
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="161,267,126,160,170,96"	 form="mainForm"	 left="0"	 title="Contract Details"	 top="0" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Contract Sum:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="AMT"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="VENDORSCONTRACTNUM"/>
               <psdi:textinput 	 label="% Variance:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="PCT_VAR"/>
            </psdi:grid>
         </psdi:grid>
         <br>
         <br>
         <br>
         <psdi:table	 form="mainForm"	 id="coverage_table"	 mbosetid="SERV_SVCOVER"	 parentmbo="rec"	 relationship="SERV_SVCOVER"	 rowsperpage="10"	 tabletype="editable"	 title="Service Coverage Data" >
            
            <psdi:tablebody	 norowmsg="No Service Coverage found." >
               <psdi:columndefinition 	 dataattribute="loc_typ"	 description="Location Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="SERV_SVCOVER_LOC.description"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="SERV_SVCOVER_EQ.description"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="eqpt_typ"	 description="Equipment Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="156,220,166,125"	 form="mainForm" >
                     <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="loc_typ"	 displaytype="DEFAULT"	 lookup="locationtypes"/>
                     <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="location"	 displaytype="DEFAULT"	 lookup="allLocations_fct"/>
                     <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="3"	 mbosetid="SERV_SVCOVER"	 mboattribute="SERV_SVCOVER_LOC.description"	 displaytype="NAME"	 readonly="true"  size="28"/>
                     <psdi:textinput 	 label="Equipment Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="eqpt_typ"	 displaytype="DEFAULT"	 lookup="equipmentypes"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="4"	 mbosetid="SERV_SVCOVER"	 mboattribute="contract"	 style="display:none;"/>
                     <psdi:textinput 	 label="Equipment ID:"	 gridrow="4"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="eqnum"	 displaytype="DEFAULT"	 lookup="equipment"/>
                     <psdi:textinput 	 label="Description:"	 gridrow="4"	 gridcol="3"	 mbosetid="SERV_SVCOVER"	 mboattribute="SERV_SVCOVER_EQ.description"	 displaytype="NAME"	 readonly="true"  size="28"/>
                  </psdi:grid>
                  <psdi:grid 	 id="grid13"	 colwidths="163,150"	 form="mainForm"	 left="666"	 title="Data Modified"	 top="10" >
                     <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                     <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Data"/>
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                   end jsp\app\ctesc\mainCoverage.jsp                                       -->
