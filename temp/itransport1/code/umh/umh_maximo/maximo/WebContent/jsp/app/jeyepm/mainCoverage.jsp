
<!--                                 begin jsp\app\jeyespm\mainCoverage.jsp.                                             -->

<%--                                                                                    
*********************************************************************************************************
Name: mainCoverage.jsp

mainCoverage page

author : adji
*********************************************************************************************************
                                          --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="PM" actionclass="psdi.jsp.app.pm.Actions" orderby="pmnum" apprestrictions="SITEID = 'JEYES'">
<psdi:appdefault mboattribute="ROUTE_TO_MTEAM" defaultvalue="N"/>
<psdi:appdefault mboattribute="disabled" defaultvalue="N"/>
<psdi:appdefault mboattribute="ismasterpm" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_ssdy" defaultvalue="Y"/>
<psdi:appdefault mboattribute="is_hldy" defaultvalue="Y"/>
<psdi:appdefault mboattribute="is_loc" defaultvalue="N"/>
<psdi:appdefault mboattribute="is_leadtime" defaultvalue="N"/>
<psdi:appdefault mboattribute="wostatus" defaultvalue="WAPPR"/>
<psdi:appdefault mboattribute="worktype" defaultvalue="PM"/>
<psdi:appdefault mboattribute="adjnext_due" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_CNTRTOR_SCHD" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Preventive Maintenance - PM Coverage</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="mainCoverage.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 form="mainForm"	 left="16" >
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="118,128,163,116,138,238,79"	 form="mainForm"	 left="0"	 top="0" >
               
               
               
            <psdi:textinput 	 label="PM ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="1"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Contract ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 lookup="servicecontracts"/>
            <psdi:textinput 	 label="Contract End Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="PM_SERV.end_dt"	 displaytype="DATETIME"	 readonly="true"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="2"	 label="Exclude Holiday"	 mboattribute="IS_HLDY"	 mbosetid="rec"/>
            <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PM_SERV.VENDORSCONTRACTNUM"	 readonly="true"/>
            <psdi:textinput 	 label="MT Code:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="MT_CODE"	 displaytype="DATETIME"	 lookup="mtcodetype"	 size="1" required="true"/>
            <psdi:checkbox 	 gridcol="7"	 gridrow="3"	 label="Exclude Saturday and Sunday"	 mboattribute="IS_SSDY"	 mbosetid="rec"/>
            <psdi:textinput 	 label="PM Type:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PM_TYP"	 lookup="pmtypes"/>
        
        
            
            
            </psdi:grid>
         </psdi:grid>
         <br>
         <br>
         <br>
         <br>
         <br>
         <br>
         <psdi:table	 form="mainForm"	 id="coverage_table"	 mbosetid="PM_ROUTE"	 parentmbo="rec"	 relationship="PM_ROUTE"	 rowsperpage="10"	 tabletype="editable"	 title="PM Coverage Data" >
           
            <psdi:tablebody	 norowmsg="No PM Coverage found." >
               <psdi:columndefinition 	 dataattribute="loc_typ"	 description="Location Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="location"	 description="Location"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="PM_ROUTE_LOC.description"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="eqpt_typ"	 description="Equipment Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="eqnum"	 description="Equipment ID"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="PM_ROUTE_EQ.description"	 description="Description"	 showfilterfield="true"	 sortable="false"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="198,115,293,74"	 form="mainForm" >
                     <psdi:textinput 	 label="Location Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="loc_typ"	 displaytype="DEFAULT"	 lookup="locationtypes"/>
                     <psdi:textinput 	 label="Location:"	 gridrow="2"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="location"	 lookup="allLocations_fct"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="PM_ROUTE"	 mboattribute="PM_ROUTE_LOC.description"	 displaytype="DESCRIPTION"	 readonly="true" size="28"/>
                     <psdi:textinput 	 label="Equipment Type:"	 gridrow="3"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="eqpt_typ"	 displaytype="DEFAULT"	 lookup="equipmentypes"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="4"	 mbosetid="PM_ROUTE"	 mboattribute="pmnum"	 style="display:none;"/>
                     <psdi:textinput 	 label="Equipment ID:"	 gridrow="4"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="eqnum"	 lookup="equipment_fct"/>
                     <psdi:textinput 	 gridrow="4"	 gridcol="3"	 mbosetid="PM_ROUTE"	 mboattribute="PM_ROUTE_EQ.description"	 displaytype="DESCRIPTION"	 readonly="true" size="28"/>
                  </psdi:grid>
                  <psdi:grid 	 id="grid13"	 colwidths="157,139"	 form="mainForm"	 left="679"	 title="Data Modified"	 top="10" >
                     <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                     <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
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

<!--                                                      end jsp\app\jeyessc\mainCoverage.jsp                                            -->
