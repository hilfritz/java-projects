
<!--                                                                             begin jsp\app\tstpm\mainCoverage.jsp.                                         -->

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
<psdi:standardappsets mboname="PM" actionclass="psdi.jsp.app.pm.Actions" orderby="pmnum" >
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
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="118,110,71,208,184,197,92"	 form="mainForm"	 left="0"	 top="0" >
               <psdi:textinput 	 label="PM:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmnum"/>
               <psdi:textinput 	  size="72" gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
               <psdi:textinput 	 label="System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="contract"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="PM_SERV.end_dt"	 displaytype="DATETIME" readonly="true"/>
               <psdi:checkbox 	 gridcol="7"	 gridrow="2"	 label="Exclude Holiday"	 mboattribute="IS_HLDY"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Contract No:"	 readonly="true"  gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="PM_SERV.VENDORSCONTRACTNUM"/>
               <psdi:checkbox 	 gridcol="5"	 gridrow="3"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="rec"/>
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
         
         
               
<%	if (rec.getString("PM_TYP").equalsIgnoreCase("POLE-PAINT"))
	{
%>
     
         <psdi:table	 form="mainForm"	 id="coverage_table"	 mbosetid="PM_ROUTE"	 parentmbo="rec"	 relationship="PM_ROUTE"	 rowsperpage="10"	 tabletype="editable"	 title="PM Coverage Data" >
         
            <psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
            <psdi:tablebody	 norowmsg="No PM Coverage found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="TSID/Region"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="PM_ROUTE_LOC.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="PM_ROUTE_LOC.loc_typ"	 description="Location Type"	  sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="junc_typ"	 description="Junction Type"	 />
               
<%--       
               <psdi:columndefinition 	 dataattribute="sys_disabled"	 description="Painting Disabled (System)"	/>
               <psdi:columndefinition 	 dataattribute="usr_disabled"	 description="Painting Disabled (User)"	 />
                 --%>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 />
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 />
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="194,182,116,175,91,107,110"	 form="mainForm" >
                  
                  
                  
<%--       
                  
                   	<psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Painting Disabled (System):"	 mboattribute="SYS_DISABLED"	 mbosetid="PM_ROUTE" readonly="true"/>
                  	<psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Painting Disabled (User):"	 mboattribute="USR_DISABLED"	 mbosetid="PM_ROUTE" readonly="true"/>
                  	
                  	  --%>
                  
                     <psdi:textinput 	 label="Junction Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="junc_typ"	 displaytype="DEFAULT"	 lookup="junctiontypes"/>
                     <psdi:textinput 	 label="Location Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="loc_typ"	 displaytype="DEFAULT"	 lookup="locationtypes"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="PM_ROUTE"	 mboattribute="pmnum"	 style="display:none;"/>
                     <psdi:textinput 	 label="TSID/Region:"	 gridrow="3"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="location"	 displaytype="NAME"	 lookup="allLocations"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="PM_ROUTE"	 mboattribute="PM_ROUTE_LOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,119"	 form="mainForm"	 left="738"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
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
         
         <br>
         <br>
         
         <psdi:table	 form="mainForm"	 id="region_list_table"	 mbosetid="REGION_LIST"	 
         orderby="location"	 parentemptytitle="Traffic Signal ID"	 parentmbo="PM_ROUTE"
         	 parenttable="coverage_table"	 relationship="PM_LOC"	 rowsperpage="10"	
         	  tabletype="dataonly"	 title="Traffic Signal ID for {0}"	 titleattributes="location" >
            <psdi:tablebody	 	 enablefilter="true" norowmsg="No Traffic Signal ID" >
            
               <psdi:columndefinition 	 dataattribute="location"	 description="Traffic Signal ID"	/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"	 />
               
               
               <psdi:columndefinition 	 dataattribute="sys_disabled"	 description="Painting Disabled (System)"	/>
               <psdi:columndefinition 	 dataattribute="usr_disabled"	 description="Painting Disabled (User)"	 />
               
               <psdi:columndefinition 	 dataattribute="disabled"	 description="Traffic Signal Disabled"	/>
               <psdi:columndefinition 	 dataattribute="junc_typ"	 description="Junction Type"	 />
               
               
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
            </psdi:grid>
         </psdi:table>
                     
<%
	}
	else
	{
%>


         <psdi:table	 form="mainForm"	 id="coverage_table"	 mbosetid="PM_ROUTE"	 parentmbo="rec"	 relationship="PM_ROUTE"	 rowsperpage="10"	 tabletype="editable"	 title="PM Coverage Data" >
            
            <psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
            <psdi:tablebody	 norowmsg="No PM Coverage found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="TSID/Region/Division"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="PM_ROUTE_LOC.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="PM_ROUTE_LOC.loc_typ"	 description="Location Type"	 width="15%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="junc_typ"	 description="Junction Type"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="194,182,116,175,91,107,110"	 form="mainForm" >
                     <psdi:textinput 	 label="Junction Type:"	 gridrow="1"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="junc_typ"	 displaytype="DEFAULT"	 lookup="junctiontypes"/>
                     <psdi:textinput 	 label="Location Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="loc_typ"	 displaytype="DEFAULT"	 lookup="locationtypes"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="PM_ROUTE"	 mboattribute="pmnum"	 style="display:none;"/>
                     <psdi:textinput 	 label="TSID/Region/Division:"	 gridrow="3"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="location"	 displaytype="NAME"	 lookup="allLocations"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="PM_ROUTE"	 mboattribute="PM_ROUTE_LOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,119"	 form="mainForm"	 left="738"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="PM_ROUTE"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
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
         
         
<%
	}
%>

      
         
         
         
         
         
         
         
         
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                            end jsp\app\tstsc\mainCoverage.jsp                                        -->
