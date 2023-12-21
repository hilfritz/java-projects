
<!--                                           begin jsp\app\tstloc\features.jsp.                        -->

<%--                                          
*********************************************************************************************************
Name: features.jsp

Feature page

author : adji
*********************************************************************************************************
                     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.location.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="LOCATIONS" actionclass="psdi.jsp.app.location.Actions" orderby="location" apprestrictions="LOC_TYP = 'JUNCTION' AND TYPE='OPERATING'">
<psdi:appdefault mboattribute="IS_VIP" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PRIORITY" defaultvalue="N"/>
<psdi:appdefault mboattribute="IS_PART_TM" defaultvalue="N"/>
<psdi:appdefault mboattribute="DISABLED" defaultvalue="N"/>
<psdi:appdefault mboattribute="GLIDE_IND" defaultvalue="N"/>
<psdi:appdefault mboattribute="HAS_DL" defaultvalue="N"/>
<psdi:appdefault mboattribute="type" defaultvalue="OPERATING"/>
<psdi:appdefault mboattribute="loc_typ" defaultvalue="JUNCTION"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />
<html>
   <head>
<title>MAXIMO - TLS Traffic Signal - Feature</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
       String locationID = "";
        
        if(msBean.isEmpty() == false){
         locationID = msBean.getMbo().getString("location");
          ste.tls.app.location.Locfeatureattr.setKeyValue(locationID);
        }
    %>
      <form	 action="features.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                          Main Location Section                     -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,319,136,240,55"	 form="mainForm"	 height="65"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	size="62" 	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"/>
         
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
            
         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="Feature_table"	 mbosetid="LOCFEATATTR"	 parentmbo="rec"	 relationship="LOCFEATATTR"	 rowsperpage="6"	 tabletype="editable"	 title="Feature Data" >
            <psdi:tablebody	 norowmsg="No Feature found." >
               <psdi:columndefinition 	 dataattribute="FEAT_DESC"	 description="Code"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="LOC_FEAT_DYNA.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="false"/>
               <psdi:columndefinition 	 dataattribute="COMM_DT"	 description="Comissioning Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="RMK"	 description="Remarks"	 width="30%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Feature"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="171,154,345,308"	 form="mainForm"	 height="174" >
                     <psdi:grid 	 id="grid13"	 colwidths="106,143"	 form="mainForm"	 left="728"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCFEATATTR"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCFEATATTR"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:textinput 	 label="Code:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCFEATATTR"	 mboattribute="FEAT_DESC"	 defaultfocus="true"	 lookup="featuredescriptions"/>
                     <psdi:textinput 	 gridrow="1"	readonly="true" gridcol="3"	 mbosetid="LOCFEATATTR"	 mboattribute="LOC_FEAT_DYNA.description"	 displaytype="DESCRIPTION"	 defaultfocus="true"/>
                     <psdi:textinput 	 label="Commissioning Date:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCFEATATTR"	 mboattribute="COMM_DT"	 lookup="datelookup"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="LOCFEATATTR"	 mboattribute="location"	 style="display:none;"/>
                     <psdi:textarea 	 gridcol="2"	 gridrow="3"	 label="Remarks:"	 mboattribute="RMK"	 mbosetid="LOCFEATATTR"	 numcols="93"	 numrows="8"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="18" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Feature"/>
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

<!--                                          end jsp\app\tstloc\features.jsp                       -->
