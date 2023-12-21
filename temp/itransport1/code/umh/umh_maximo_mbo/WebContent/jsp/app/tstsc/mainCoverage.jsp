
<!--                                                                 begin jsp\app\tstsc\mainCoverage.jsp.                                   -->

<%--                                                                
*********************************************************************************************************
Name: mainCoverage.jsp

mainCoverage page

author : adji
*********************************************************************************************************
                                --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.serv.*,   psdi.jsp.util.* , psdi.mbo.* , psdi.util.* "%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="SERVICECONTRACT" actionclass="psdi.jsp.app.serv.Actions" />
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
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 form="mainForm"	 height="110"	 left="16" >
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="223,205,126,160,170,96"	 form="mainForm"	 left="0"	 title="Contract Details"	 top="0" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 displaytype="DEFAULT"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="VENDORSCONTRACTNUM"/>
               <psdi:textinput 	 label="Contract Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="CONTRACTTYPE"	 lookup="contractypes"/>
               <psdi:textinput 	 label="Contract Sum:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="AMT"/>
               <psdi:textinput 	 label="% Variance:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PCT_VAR"/>
               <psdi:textinput 	 label="Contractor Name:"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="SERV_COMP.name"	 displaytype="NAME"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="coverage_table"	 mbosetid="SERV_SVCOVER"	 parentmbo="rec"	 relationship="SERV_SVCOVER"	 rowsperpage="10"	 tabletype="editable"	 title="Service Coverage Data" >
           
            <psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
            <psdi:tablebody	 norowmsg="No Service Coverage found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="TSID/Region/Division"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="SERV_SVCOVER_LOC.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="SERV_SVCOVER_LOC.loc_typ"	 description="Location Type"	 width="10%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="failurecode"	 description="Equipment"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="194,182,166,181,35,107,110"	 form="mainForm" >
                     <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="loc_typ"	 displaytype="DEFAULT"	 lookup="locationtypes"/>
                     <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="SERV_SVCOVER"	 mboattribute="contract"	 style="display:none;"/>
                     <psdi:textinput 	 label="TSID/Region/Division:"	 gridrow="2"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="location"	 displaytype="NAME"	 lookup="allLocations"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="SERV_SVCOVER"	 mboattribute="SERV_SVCOVER_LOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 label="Equipment:"	 gridrow="3"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="failurecode"	 displaytype="CARDNUM"	 lookup="tlsfailurelist"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,143"	 form="mainForm"	 left="699"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="SERV_SVCOVER"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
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

<!--                                                                end jsp\app\tstsc\mainCoverage.jsp                                  -->
