
<!--                                           begin jsp\app\tstloc\Modification.jsp.                        -->

<%--                                          
*********************************************************************************************************
Name: Modification.jsp

Modification page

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
<title>MAXIMO - TLS Traffic Signal - Modification</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%  MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
       String locationID = "";
        
        if(msBean.isEmpty() == false){
         locationID = msBean.getMbo().getString("location");
            ste.tls.app.location.Locmdfyattr.setKeyValue(locationID);
        }
    %>
      <form	 action="Modification.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                          Main Location Section                     -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,100,328,146,194,82"	 form="mainForm"	 height="65"	 left="15"	 vspacing="-10" >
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
         <psdi:table	 form="mainForm"	 id="Modification_table"	 mbosetid="LOCMODATTR"	 parentmbo="rec"	 relationship="LOCMODATTR"	 rowsperpage="6"	 tabletype="editable"	 title="Modification History" >
            <psdi:tablebody	 norowmsg="No Modification found." >
               <psdi:columndefinition 	 dataattribute="LOC_MODIFY_DT"	 description="Implementation Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="mod_desc"	 description="Description of Modification"	 width="70%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Modification"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="147,347,127,357"	 form="mainForm"	 height="99" >
                     <psdi:grid 	 id="grid5"	 colwidths="106,143"	 form="mainForm"	 left="724"	 title="Data Modified"	 vspacing="-10" >
                        <psdi:textinput 	 readonly="true" label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOCMODATTR"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"/>
                        <psdi:textinput 	 readonly="true" label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOCMODATTR"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 />
                     </psdi:grid>
                     <psdi:textinput 	 label="Implementation Date:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOCMODATTR"	 mboattribute="LOC_MODIFY_DT"	 lookup="datelookup"/>
                     <psdi:textinput 	 gridrow="1"	 gridcol="4"	 mbosetid="LOCMODATTR"	 mboattribute="location"	 style="display:none;"/>
                     <psdi:textarea 	 gridcol="2"	 gridrow="2"	 label="Description of Modification:"	 mboattribute="mod_desc"	 mbosetid="LOCMODATTR"	 numcols="93"	 numrows="5"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="16" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Modification"/>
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

<!--                                          end jsp\app\tstloc\Modification.jsp                       -->
