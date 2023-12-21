
<!--                                                     begin jsp\app\tstjcr\main.jsp.                             -->

<%--                                                    
*********************************************************************************************************
Name: main.jsp

TS/Region Switch page

author : adji
*********************************************************************************************************
                          --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="LOC_CHNG_MAS" />
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
 <title>MAXIMO - TS/Region Switch</title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% 
      
       MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
      
  String JOB_NO = "";
  String checkingString = "";
  
  if(msBean.isEmpty() == false){
    JOB_NO = msBean.getMbo().getString("JOB_NO");
    ste.tls.app.location.Chng_mas_lst.setKeyValue(JOB_NO);
 
  
  }
 %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="150,120,422,140,140"	 form="mainForm"	 gridpadding="1"	 left="16"	 vspacing="10" >
            <psdi:textinput 	 label="Job No:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="JOB_NO"/>
            <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="job_desc"	 displaytype="DESCRIPTION"/>
         </psdi:grid>
         <br>
         <br>
<%	if (!rec.isNewRow())
	{
%>
         <psdi:table	 form="mainForm"	 id="list_table"	 mbosetid="CHNG_MAS_LST"	 parentmbo="rec"	 relationship="CHNG_MAS_LST"	 rowsperpage="6"	 tabletype="editable"	 title="TS/Region Switch Data" >
            <psdi:appdefault mboattribute="siteid" defaultvalue="TLS"/>
            <psdi:appdefault mboattribute="orgid" defaultvalue="LTA"/>
            <psdi:tablebody	 norowmsg="No Records found." >
               <psdi:columndefinition 	 dataattribute="location"	 description="TSID/Region"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="CHNG_LOC.description"	 description="Description"	 width="30%" sortable="false" showfilterfield="false"/>
               <psdi:columndefinition 	 dataattribute="old_parent"	 description="Old Region/Division"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="parent"	 description="New Region/Division"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="TRGT_DT"	 description="Effective Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="191,118,126,195,163,156"	 form="mainForm"	 height="123" >
                     <psdi:grid 	 id="grid5"	 colwidths="106,143"	 form="mainForm"	 left="699"	 title="Data Modified"	 top="0" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:textinput 	 label="TSID/Region:"	 gridrow="1"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="location"	 displaytype="DEFAULT"	 lookup="allLocations"/>
                     <psdi:textinput 	 gridrow="1"	 gridcol="3"	 mbosetid="CHNG_MAS_LST"	 mboattribute="CHNG_LOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 label="Old Region/Division:"	 gridrow="2"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="old_parent"	 readonly="true"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="3"	 mbosetid="CHNG_MAS_LST"	 mboattribute="CHNG_OPLOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 label="New Region/Division:"	 gridrow="3"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="parent"	 lookup="allLocations"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="3"	 mbosetid="CHNG_MAS_LST"	 mboattribute="CHNG_PLOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 gridrow="3"	 gridcol="6"	 mbosetid="CHNG_MAS_LST"	 mboattribute="JOB_NO"	 style="display:none;"/>
                     <psdi:textinput 	 label="Target Effective Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="TRGT_DT"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="Processed Date:"	 gridrow="5"	 gridcol="2"	 mbosetid="CHNG_MAS_LST"	 mboattribute="PROC_DT"	 readonly="true"/>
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

<!--              end main.jsp         -->
