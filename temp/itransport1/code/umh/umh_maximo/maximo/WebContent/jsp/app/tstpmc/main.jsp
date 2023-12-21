
<!--           begin jsp\app\tool\main.jsp.        -->

<%--           
*********************************************************************************************************
Name: main.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="PM_SCHD_LST"      />
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
 <title>MAXIMO - Contractor Schedule </title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="150,120,422,140,148"	 form="mainForm"	 left="16"	 vspacing="10" >
            <psdi:textinput 	 label="Contractor:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LST_UID"/>
            <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="lst_desc"	 displaytype="DESCRIPTION"/>
         </psdi:grid>
         <br>
         <br>
         <psdi:table	 form="mainForm"	 id="schedule_table"	 mbosetid="PMSCHD_LST"	 orderby="pmnum,location"	 parentmbo="rec"	 relationship="PMSCHD_LST"	 rowsperpage="10"	 tabletype="editable"	 title="Contractor Schedule Data" >
            <psdi:appdefault mboattribute="siteid" defaultvalue="TLS"/>
            <psdi:tablebody	 norowmsg="No Contractor Schedule found." >
               <psdi:columndefinition 	 dataattribute="PMNUM"	 description="PM No"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="PM_TYP"	 description="PM Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="PMSCHD_LST_LOC.parent"	 description="Region"	 width="10%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="Location"	 description="Traffic Signal ID"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="PMSCHD_LST_LOC.description"	 description="Location"	 width="30%" sortable="false" showfilterfield="true"/>
               <psdi:columndefinition 	 dataattribute="schd_dt"	 description="Schedule Date"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="0"	 buttonwidth="120"	 form="mainForm" >
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="194,182,166,136,109,107,81"	 form="mainForm" >
                     <psdi:grid 	 id="grid13"	 colwidths="106,119"	 form="mainForm"	 left="738"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="PMSCHD_LST"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="PMSCHD_LST"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:textinput 	 label="PM No:"	 gridrow="1"	 gridcol="2"	 mbosetid="PMSCHD_LST"	 mboattribute="pmnum"	 readonly="true"/>
                     <psdi:textinput 	 label="PM Type:"	 gridrow="1"	 gridcol="4"	 mbosetid="PMSCHD_LST"	 mboattribute="pm_typ"	 readonly="true"/>
                     <psdi:textinput 	 label="Traffic Signal ID:"	 gridrow="2"	 gridcol="2"	 mbosetid="PMSCHD_LST"	 mboattribute="location"	 displaytype="DEFAULT"	 readonly="true"/>
                     <psdi:textinput 	 label="Region:"	 gridrow="2"	 gridcol="4"	 mbosetid="PMSCHD_LST"	 mboattribute="PMSCHD_LST_LOC.parent"	 displaytype="DEFAULT"	 readonly="true"/>
                     <psdi:textinput 	 label="Location:"	 gridrow="3"	 gridcol="2"	 mbosetid="PMSCHD_LST"	 mboattribute="PMSCHD_LST_LOC.description"	 displaytype="DESCRIPTION"	 readonly="true"/>
                     <psdi:textinput 	 label="Schedule Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="PMSCHD_LST"	 mboattribute="schd_dt"	 displaytype="DATETIME"	 lookup="datelookup"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="2"	 buttonwidth="120"	 form="mainForm"	 top="40" >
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

<!--          end main.jsp       -->
