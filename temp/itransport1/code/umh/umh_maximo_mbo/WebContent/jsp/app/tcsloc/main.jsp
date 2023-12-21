
<!--               begin jsp\app\emloc\main.jsp.          -->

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

<%--                set, rec, query, bookmarks, tempforkey, & prefs beans        --%>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location"  apprestrictions="SITEID = 'TCS'  and TYPE <> 'LABOR'">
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
       
       
          equipmentString = nf.format(totalEquipment) + " Equipment(s)" ;
           
     %>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="980"	 form="mainForm"	 height="445"	 left="15"	 vspacing="-10" >

            <!--                                Main Location Section                -->
            <psdi:grid 	 id="grid2"	 colwidths="204,144,148,286,162"	 form="mainForm"	 left="3" >
               <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="CARDNUM"	 title="Location"/>
               <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Location Description"/>
               <psdi:textinput 	 label="Type:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_typ"	 displaytype="DEFAULT"	 lookup="locationtypes"/>
               <psdi:textinput 	 label="Commissioning Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="COMM_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <%--     
               
               <psdi:textinput 	 label="Contract Route:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="CNTRT_ROUTE_FLG"	 displaytype="DEFAULT"	 lookup="contractroutes"/>
                 --%>
               
               <psdi:textinput 	 label="Total No of Equipment:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_EQ"	readonly="true" displaytype="DEFAULT"/>

               <!--psdi:label 	 align="right"	 gridcol="1"	 gridrow="5"	 text="Total No of Equipment:"/ -->
               <!--psdi:label 	 align="left"	 gridcol="2"	 gridrow="5"	 text="<%=equipmentString%>"/-->
			   <psdi:textinput 	 label="GPS Coordinate:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="gpscoordinate"	 displaytype="DEFAULT"  />
               <!--psdi:textinput 	 label="Expressway Code:"	 gridrow="3"	 gridcol="4"	 mbosetid="rec"	 mboattribute="EXPRESSWAYCODE"	 displaytype="DEFAULT"/-->
               <psdi:textinput 	 label="Direction Code:"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="DIRECTION"	 displaytype="DEFAULT"/>
           
                                      
         <%	if (!rec.isNewRow())
	{
%>
 				<psdi:textinput 	 label="Parent Location:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="locations"	 />
               
<%
	}else{
%>
      			<psdi:textinput 	 label="Parent Location:"	  gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="locations"	 />
               
     
<%
	}
%>       




            </psdi:grid>
            <psdi:grid 	 id="grid3"	 colwidths="180,150,109,201,199,129"	 form="mainForm"	 height="340"	 left="3"	 top="95" >
               <psdi:textarea 	 gridcol="2"	 gridrow="8"	 label="Remarks on Commissioning:"	 mboattribute="COMM_RMK"	 mbosetid="rec"	 numcols="91"	 numrows="11"/>
            </psdi:grid>
            <psdi:grid 	 id="grid4"	 border="true"	 colwidths="171,310"	 form="mainForm"	 height="154"	 left="499"	 title="Maintenance Details"	 top="81" >
               <psdi:textinput 	 label="System ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="MAINT_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_MAINT.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
            
            
		        <psdi:textinput 	 label="Contract End Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	
             readonly="true" mboattribute="LOC_SERV_MAINT.END_DT" 	 displaytype="DATETIME"		 
             />
		        


            
            </psdi:grid>
            <psdi:grid 	 id="grid7"	 colwidths="116,135"	 form="mainForm"	 left="700"	 title="Data Modified"	 top="287" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changeby"	 displaytype="DEFAULT"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="changedate"	 displaytype="DATETIME"	 lookup="datelookup"	 readonly="true"/>
            </psdi:grid>
            <psdi:grid 	 id="grid6"	 border="true"	 colwidths="186,314"	 form="mainForm"	 height="154"	 left="0"	 title="Installation Details"	 top="81" >
               <psdi:textinput 	 label="Installation Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="System ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INSTL_CTRT"	 displaytype="CARDNUM"	 lookup="servicecontracts"/>
               <psdi:textinput 	 label="Contract No:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.VENDORSCONTRACTNUM"	 displaytype="CARDNUM"	 readonly="true"/>
               <psdi:textinput 	 label="Contractor:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.vendor"	 displaytype="CARDNUM"	 readonly="true"/>
            
            


		         <psdi:textinput 	 label="Contract End Date:"	gridrow="5"	 gridcol="2"	 
               mbosetid="rec"	 mboattribute="LOC_SERV_INSTL.END_DT"	 
               readonly="true" displaytype="DATETIME"		 title="Contract End Date"/>





            </psdi:grid>
         </psdi:grid>
      </form>
      <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--              end jsp\app\emloc\main.jsp         -->
