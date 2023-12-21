
<!--                                                                   begin jsp\app\tstsc\Loops.jsp.                                    -->

<%--                                                                  
*********************************************************************************************************
Name: Loops.jsp

Loop page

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
<title>MAXIMO - TLS Detector Loop - Loop Details</title>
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
      <form	 action="loops.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                                                  Main Location Section                                 -->
         <psdi:grid 	 id="grid1"	 border="true"	 colwidths="130,87,180,103,105,85,144,146"	 form="mainForm"	 left="15"	 vspacing="-10" >
            <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="location"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="rec"	 mboattribute="description"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 readonly="true"/>
            <psdi:textinput 	 label="Intersection No:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="INTERSEC_NUM"	 displaytype="DEFAULT"/>
            <psdi:textinput 	 label="Feeder Cable Laid:"	 gridrow="2"	 gridcol="4"	 mbosetid="rec"	 mboattribute="FEEDER_CABLE"	 displaytype="DEFAULT"	 lookup="feedercables"/>
            <psdi:textinput 	 label="Last Verification Date:"	 gridrow="2"	 gridcol="8"	 mbosetid="rec"	 mboattribute="vrfy_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
         
         
                              
         <%	if (!rec.isNewRow())
	{
%>
              <psdi:textinput 	 label="Region:"	 gridrow="1"	 gridcol="8"	 mbosetid="rec"	 mboattribute="parent"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
                <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="6"	 mbosetid="rec"	 mboattribute="loc_region.parent"	 displaytype="DEFAULT"	 readonly="true"/>
             
<%
	}else{
%>
     
     		<psdi:textinput 	 label="Region:"	 gridrow="1"	 gridcol="8"	 mbosetid="rec"	 mboattribute="lo3"	 displaytype="DEFAULT"	 lookup="tlslocations"/>
               
     
     <psdi:textinput 	 label="Division:"	 gridrow="1"	 gridcol="6"	 mbosetid="rec"	 mboattribute="loc_region1.parent"	 displaytype="DEFAULT"	 readonly="true"/>
            
<%
	}
%>       

         </psdi:grid>
         <br>
         <psdi:table	 form="mainForm"	 id="Loop_table"	 mbosetid="LOC_EQ"	 orderby="EQ21"	 parentmbo="rec"	 relationship="LOC_EQ"	 rowsperpage="24"	 tabletype="editable"	 title="Loop Data (IF ANY CHANGES,PLS SAVED BEFORE SELECTING OTHER TABS(OPTIONS) )" >
            <psdi:appdefault mboattribute="location" defaultvalue="<%=locationID%>" />
            <psdi:tablebody	 norowmsg="No Loop found." >
               <psdi:columndefinition 	 dataattribute="DISABLED"	 description="Disabled"	 width="50"/>
               <psdi:columndefinition 	 dataattribute="EQ21"	 description="Loop No"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="LOOP_TYP"	 description="Type"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="FUNC"	 description="Function"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="MON_LVL"	 description="Monitoring Level"	 width="100"/>
               <psdi:columndefinition 	 dataattribute="rmk"	 description="Remarks"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="0"	 buttonwidth="120"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="132,121,136,108,121,354"	 form="mainForm"	 height="120" >
                     <psdi:textinput 	 label="Loop No:"	 gridrow="1"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="EQ21"	 readonly="true"/>
                     <psdi:checkbox 	 gridcol="4"	 gridrow="1"	 label="Loop Disabled?"	 mboattribute="DISABLED"	 mbosetid="LOC_EQ"/>
                     <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="LOOP_TYP"	 lookup="looptypes"/>
                     <psdi:textinput 	 label="Function:"	 gridrow="2"	 gridcol="4"	 mbosetid="LOC_EQ"	 mboattribute="FUNC"	 displaytype="DEFAULT"	 lookup="funclists"/>
                     <psdi:textinput 	 label="Monitoring Level:"	 gridrow="2"	 gridcol="6"	 mbosetid="LOC_EQ"	 mboattribute="MON_LVL"	 lookup="monlevels"/>
                     <psdi:textinput 	 label="Remarks:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="rmk"	 displaytype="DESCRIPTION"/>
                     <psdi:grid 	 id="grid13"	 colwidths="106,119"	 form="mainForm"	 left="738"	 title="Data Modified"	 top="3" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="CHANGEBY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="LOC_EQ"	 mboattribute="CHANGEDATE"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="1"	 buttonwidth="120"	 form="mainForm"	 top="20" >
                     <psdi:tablebutton 	 buttontype="close"	 text="Done"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--                                                                  end jsp\app\tstsc\Loops.jsp                                   -->
