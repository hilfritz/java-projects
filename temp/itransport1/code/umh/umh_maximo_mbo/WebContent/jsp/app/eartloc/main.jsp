
<!--        begin jsp\app\eartloc\main.jsp.                                             -->

<%--                                                                                    
*********************************************************************************************************
Name: main.jsp

Location Main Form.
This page is used to create a new piece of location, view existing location information, and edit also to edit a location.

author : florence
*********************************************************************************************************
  --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                                                                      set, rec, query, bookmarks, tempforkey, & prefs beans                                           --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="SITEID = 'EA'  and TYPE <> 'LABOR'">
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
</psdi:standardappsets>
<psdi:actionpopupslist actionslist="LOCSTATUS"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Locations - Location</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ page import="java.text.*" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
             
        String checkingString,equipmentString;  
        equipmentString = "";
        int totalEquipment = 0;
        MboSetRemote mbosetremote;
        MboRemote mboremote;
  
        NumberFormat nf = NumberFormat.getInstance();
  
        if(msBean.isEmpty() == false){
          
         mbosetremote = msBean.getMbo().getMboSet("LOC_EQ");
         mbosetremote.reset();
         totalEquipment = mbosetremote.count();
        
        }
       
       
          equipmentString = nf.format(totalEquipment) + " Equipment(s)";
           
     %>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 form="mainForm"	 height="500"	 left="15" >

            <!--                                                                                                    Main Location Section                                                  -->
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="192,153,20,81,250,284"	 form="mainForm"	 height="200"	 left="0"	 title="Location Details"	 top="10" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="CARDNUM"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Location Description"/>
               <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="loc_typ"	 displaytype="CARDNUM"	 lookup="locationtypes"/>
               <psdi:textinput 	 label="MT Code:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="MT_CODE"	 displaytype="DEFAULT"	 lookup="mtcodetype"/>
			   <psdi:textinput 	 label="Corridor ID:"	 gridrow="2"	 gridcol="6"	 mbosetid="rec"	 mboattribute="CORRIDOR_ID"	 displaytype="DEFAULT"	/>
               <psdi:textinput 	 label="Commissioning Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:checkbox 	 gridcol="5"	 gridrow="3"	 label="Disabled"	 mboattribute="disabled"	 mbosetid="rec"/>
               <!--psdi:textinput 	 label="Phase:"	 gridrow="4"	 gridcol="5"	 mbosetid="rec"	 mboattribute="EQ_LOCATIONS.PHASE_NO" displaytype="DEFAULT" readonly="true" /-->
			   <psdi:textinput 	 label="Total No of Equipment:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_EQ"	readonly="true" displaytype="DEFAULT"/>

               <!--psdi:label 	 align="right"	 gridcol="1"	 gridrow="5"	 text="Total No of Equipment:"/ -->
               <!--psdi:label 	 align="left"	 gridcol="2"	 gridrow="5"	 text="<%=equipmentString%>"/-->

               <!--psdi:textinput 	 label="Telco No:"	 gridrow="5"	 gridcol="5"	 mbosetid="rec"	 mboattribute="EQ_LOCATIONS.TELCO_NO"	 displaytype="DEFAULT" readonly="true" /-->
               <!--psdi:textinput 	 label="Power Grid Account No:"	 gridrow="5"	 gridcol="6"	 mbosetid="rec"	 mboattribute="EQ_LOCATIONS.PUB_ACC_NUM"	 displaytype="DEFAULT" readonly="true" /-->
               <psdi:textarea 	 gridcol="2"	 gridrow="6"	 label="Remarks on Commissioning:"	 mboattribute="COMM_RMK"	 mbosetid="rec"	 numcols="80"	 numrows="2"/>
          
               	<%	if (!rec.isNewRow())
				{
		%>
 				<psdi:textinput 	 label="Parent Location:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="locations"	 />
               
		<%
				}else{
		%>
      			<psdi:textinput 	 label="Parent Location:"	  gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="locations"	 />
               
     
		<%
				}
		%>       
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="191,300"	 form="mainForm"	 left="0"	 title="Installation Details"	 top="209" >
               <psdi:textinput 	 label="Installation Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Contract ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.END_DT"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="191,300"	 form="mainForm"	 left="489"	 title="Maintenance Details"	 top="209" >
               <psdi:textinput 	 label="Contract ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contract End Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.END_DT"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="190,490,300"	 form="mainForm"	 height="100"	 left="0"	 title="Data Modified"	 top="362" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--        end jsp\app\eartloc\main.jsp                                            -->
