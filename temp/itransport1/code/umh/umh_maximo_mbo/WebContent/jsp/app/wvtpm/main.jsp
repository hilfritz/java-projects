
<!--      begin jsp\app\wvtpm\main.jsp.                                           -->

<%--                                                                                
*********************************************************************************************************
Name: main.jsp

PM's Main Form.
This page is used to create a new pm, view an existing pm, and edit a pm.

author : florence
*********************************************************************************************************
                                        --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.pm.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                                                  set, rec, query, bookmarks, tempforkey, & prefs beans                                         --%>
<psdi:standardappsets mboname="PM" actionclass="psdi.jsp.app.pm.Actions" orderby="pmnum" apprestrictions="SITEID = 'WVT'">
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
<title>MAXIMO - Preventive Maintenance - PM</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                                                Main PM Section                                        -->
         <psdi:grid 	 id="grid2"	 border="true"	 colwidths="128,116,128,136,142,197,133"	 form="mainForm"	 height="109"	 left="15"	 vspacing="-10" >

            <%--                                                                                
<psdi:checkbox   gridcol="6"  gridrow="1"  label="Rectify Status"  mboattribute="RECTIFY_STATUS"  mbosetid="rec"/>
            
                                        --%>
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

         <%--                                                                
         <!--                  Details Section         -->
         <psdi:grid   id="grid4"  border="true"  colwidths="118,110,341,25,149,237"  form="mainForm"  height="110"  left="15"  title="Work Assets"  vspacing="-10" >
           
            <psdi:textinput   label="Equipment:"  gridrow="1"  gridcol="2"  mbosetid="rec"  mboattribute="eqnum"  applink="equipmnt"  lookup="equipment"  menutype="eqloc"/>
            <psdi:textinput   gridrow="1"  gridcol="3"  mbosetid="rec"  mboattribute="equipment.description"  displaytype="DESCRIPTION"  longdescreadonly="true"  lookup="longdesc"  readonly="true"/>
                           
<psdi:textinput   label="Equipment Type:"  gridrow="1"  gridcol="6"  mbosetid="rec"  mboattribute="EQPT_TYP"  displaytype="CARDNUM"  lookup="equipmentypes"/>
         
            
            
            <psdi:textinput   label="Location:"  gridrow="2"  gridcol="2"  mbosetid="rec"  mboattribute="location"  applink="location"  lookup="locations"  menutype="eqloc"/>
            <psdi:textinput   gridrow="2"  gridcol="3"  mbosetid="rec"  mboattribute="locations.description"  displaytype="DESCRIPTION"  longdescreadonly="true"  lookup="longdesc"  readonly="true"/>
            <psdi:textinput   label="Junction Type:"  gridrow="2"  gridcol="6"  mbosetid="rec"  mboattribute="JUNC_TYP"  displaytype="CARDNUM"  lookup="junctiontypes"/>
            <psdi:textinput   label="Route:"  gridrow="3"  gridcol="2"  mbosetid="rec"  mboattribute="route"  applink="routes"  lookup="routes"  menutype="normal"/>
            <psdi:textinput   gridrow="3"  gridcol="3"  mbosetid="rec"  mboattribute="routes.description"  displaytype="DESCRIPTION"  longdescreadonly="true"  lookup="longdesc"  readonly="true"/>
         </psdi:grid>
                      
    
                                        --%>
         <psdi:grid 	 id="grid5"	 border="true"	 colwidths="149,206,625"	 form="mainForm"	 height="209"	 left="15"	 vspacing="-10" >
            <psdi:grid 	 id="grid7"	 border="true"	 colwidths="162,156,190,143"	 form="mainForm"	 height="97"	 left="0"	 title="Job Details"	 top="0" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="Lead Time Active"	 mboattribute="is_leadtime"	 mbosetid="rec"/>
               <psdi:textinput 	 label="Lead Time (days):"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="leadtime"	 displaytype="PRIORITYOP"/>
               <psdi:textinput 	 label="Min Duration (days):"	 gridrow="1"	 gridcol="4"	 mbosetid="rec"	 mboattribute="DUR_MIN_DAY"	 displaytype="PRIORITYOP"/>
               <psdi:textinput 	 label="Max Duration (days):"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="DUR_MAX_DAY"	 displaytype="PRIORITYOP"/>
            </psdi:grid>
            <psdi:grid 	 id="grid7"	 border="true"	 colwidths="168,162"	 form="mainForm"	 height="97"	 left="650"	 title="Data Modified"	 top="0" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="DEFAULT" readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid10"	 border="true"	 colwidths="980"	 height="113"	 left="0"	 top="96" >
               <psdi:grid 	 id="grid8"	 border="true"	 colwidths="326"	 form="mainForm"	 height="113"	 left="0"	 title="Work Order Generation Information"	 top="0" >
                  <psdi:grid 	 id="grid9"	 colwidths="142,141"	 form="mainForm"	 left="21"	 top="35" >
                     <psdi:textinput 	 label="First Start Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="firstdate"	 displaytype="DATETIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="Last Completion Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="lastcompdate"	 displaytype="DATETIME"	/>
                     <psdi:textinput 	 label="Next Due Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="nextdate"	 displaytype="DATETIME"	 />
                  </psdi:grid>
               </psdi:grid>
               <psdi:grid 	 id="grid8"	 border="true"	 colwidths="326"	 form="mainForm"	 height="113"	 left="325"	 title="Time Details"	 top="0" >
                  <psdi:grid 	 id="grid9"	 colwidths="133,141"	 form="mainForm"	 left="24"	 top="35" >
                     <psdi:textinput 	 label="Counter:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pmcounter"	 readonly="true"/>
                     <psdi:textinput 	 label="Frequency:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="frequency"/>
                     <psdi:textinput 	 label="Frequency Units:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="frequnit"	 lookup="valuelist"/>
                  </psdi:grid>
               </psdi:grid>
               <psdi:grid 	 id="grid13"	 border="true"	 colwidths="330"	 form="mainForm"	 height="113"	 left="650"	 title="Override Due Date"	 top="0" >
                  <psdi:grid 	 id="grid14"	 colwidths="167,146"	 form="mainForm"	 left="10"	 top="38" >
                     <psdi:textinput 	 label="Extended Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ext_date"	 displaytype="DATETIME"	 lookup="datelookup"/>
                     <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Adjust Next Due Date"	 mboattribute="adjnext_due"	 mbosetid="rec"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--              end jsp\app\wvtpm\main.jsp                                          -->
