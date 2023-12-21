
<!--                                                               begin jsp\app\tstsc\additional.jsp.                                  -->

<%--                                                              
*********************************************************************************************************
Name: additional.jsp

additional page

author : adji
*********************************************************************************************************
                               --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location"  apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING' ">
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="FEEDER_CABLE" defaultvalue="S"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Detector Loop - Additional Details</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
         String locationID = "";
        
        if(msBean.isEmpty() == false){
        
        }
     %>
      <form	 action="additional.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                              Main Location Section                               -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="141,109,333,141,116,69,32,39"	 form="mainForm"	 height="600"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 readonly="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
            
                              
         <%	if (!rec.isNewRow())
	{
%>
              <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
                <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT"	 readonly="true"/>
             
<%
	}else{
%>
     
     		<psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
     
     <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="5"	 mbosetid="rec"	 mboattribute="loc_region1.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            
<%
	}
%>       
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="142,126,122,100"	 form="mainForm"	 height="306"	 left="0"	 title="Clearance Details"	 top="67" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="ERP"	 mboattribute="IS_C_ERP"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Flyover"	 mboattribute="IS_C_FLYOVR"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="MRT/LRT Zone"	 mboattribute="IS_C_MRT"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="Bridge"	 mboattribute="IS_C_BRIDGE"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Red light Camera"	 mboattribute="IS_C_RED"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="4"	 label="VIP"	 mboattribute="IS_C_VIP"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="Others"	 mboattribute="IS_C_OTHERS"	 mbosetid="rec"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="6"	 mboattribute="C_RMK"	 mbosetid="rec"	 numcols="55"	 numrows="9"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="146,145,100,100"	 form="mainForm"	 height="306"	 left="489"	 title="Locality Details"	 top="67" >
               <psdi:checkbox 	 gridcol="2"	 gridrow="1"	 label="HDB Estate"	 mboattribute="IS_L_HDB"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Flyover"	 mboattribute="IS_L_FLYOVR"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="2"	 label="Private Estate"	 mboattribute="IS_L_PRIVATE"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="4"	 gridrow="2"	 label="Bridge"	 mboattribute="IS_L_BRIDGE"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Industrial Estate"	 mboattribute="IS_L_IND"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="4"	 label="Bus Interchange"	 mboattribute="IS_L_BUSINT"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="5"	 label="VIP"	 mboattribute="IS_L_VIP"	 mbosetid="rec"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="6"	 label="Others"	 mboattribute="IS_L_OTHERS"	 mbosetid="rec"/>
               <psdi:textarea 	 gridcol="2"	 gridrow="7"	 mboattribute="L_RMK"	 mbosetid="rec"	 numcols="55"	 numrows="9"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 border="true"	 colwidths="103,372,125,197,103,60,20"	 form="mainForm"	 height="228"	 left="0"	 title="Last Reinstatement Work Information"	 top="372" >
               <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Remarks:"	 mboattribute="LS_SCHD_RMK"	 mbosetid="rec"	 numcols="60"	 numrows="9"/>
               <psdi:textarea 	 gridcol="4"	 gridrow="2"	 label="Special Comments:"	 mboattribute="LS_SCHD_CMT"	 mbosetid="rec"	 numcols="60"	 numrows="9"/>
            </psdi:grid>
         </psdi:grid>
         <br>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                              end jsp\app\tstsc\additional.jsp                                 -->
