
<!--                               begin jsp\app\location\aspect.jsp.                  -->

<%--                              
*********************************************************************************************************
Name: aspect.jsp

Aspect page

author : adji
*********************************************************************************************************
               --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - Locations - Aspect</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
      	 String locationID = "";
      	 
      	 if(msBean.isEmpty() == false){
      	 	locationID = msBean.getMbo().getString("location");
      	 }
   		
 	 	%>
      <form	 action="aspect.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                              Main Location Section               -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,750"	 form="mainForm"	 height="203"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Location:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"	 />
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 />
            <psdi:grid 	 id="grid5"	 border="true"	 colwidths="230,150,120,250,150,80"	 form="mainForm"	 title="Installation Details"	 top="50"	 vspacing="21" >
               <psdi:textinput 	 label="Installation Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASP_INSTL_CTRTR"	 displaytype="NAME"	 lookup="companies"/>
               <psdi:textinput 	 label="Installation Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASP_INSTL_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="DLP End Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="ASP_DLP_END_DT"	 displaytype="DATETIME"	 lookup="datelookup"/>
               <psdi:textinput 	 label="Number of Vehicular Aspect:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="num_veh_asp"	 displaytype="DEFAULT"	 />
               <psdi:textinput 	 label="Number of Pedestrian Crossing Aspect:"	 gridrow="4"	 gridcol="5"	 mbosetid="rec"	 mboattribute="num_ped_asp"	 displaytype="DEFAULT"	 />
            </psdi:grid>
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="aspect_table"	 mbosetid="LOCASPATTR"	 parentmbo="rec"	 relationship="LOCASPATTR"	 rowsperpage="6"	 tabletype="editable"	 title="Aspect Data" >
            <psdi:appdefault mboattribute="asp1" defaultvalue="Aspectdesc" />
            <psdi:appdefault mboattribute="location" defaultvalue="<%=locationID%>" />
            <psdi:tablebody	 norowmsg="No Aspect found." >
               <psdi:columndefinition 	 dataattribute="ASP_DESC"	 description="Aspect Description"	 width="70%"/>
               <psdi:columndefinition 	 dataattribute="ASP_VALUE"	 description="Aspect Value"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Aspect"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="134,130,300,414"	 form="mainForm" >
                     <psdi:textinput 	 label="Aspect Description:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="ASP_DESC"	 displaytype="DESCRIPTION"	 lookup="aspectdescriptions"/>
                     <psdi:textinput 	 label="Aspect Value:"	 gridrow="1"	 gridcol="4"	 mbosetid="LOCASPATTR"	 mboattribute="ASP_VALUE"/>
                  <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCASPATTR"	 mboattribute="MODIFIED_BY"	 readonly="true"/>
                     <psdi:textinput 	 label="Modified Date:"	 gridrow="2"	 gridcol="4"	 mbosetid="LOCASPATTR"	 mboattribute="MODIFIED_DT"	 lookup="datelookup"	 readonly="true"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="4"	 mbosetid="LOCASPATTR"	 mboattribute="location"	 style="display:none;"/>
                  
                  
                  
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="40" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Aspect"/>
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

<!--                              end jsp\app\location\aspect.jsp                 -->
