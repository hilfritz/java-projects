
<!--         begin jsp\app\tool\main.jsp.       -->

<%--         
*********************************************************************************************************
Name: main.jsp

display and modify dynamic value list

author : adji
*********************************************************************************************************
    --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="DYNA_MASTER"  apprestrictions="SITEID = 'CTE'"/>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
 <title>MAXIMO - CTE Administration </title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="150,120,94,468,140"	 form="mainForm"	 gridpadding="10"	 left="16"	 vspacing="10" >
            <psdi:textinput 	 label="List Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="LIST_NAME"/>
  
            <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="list_desc"	 displaytype="Description"/>
         </psdi:grid>
         <br>
         <br>
            
 
         <psdi:table	 form="mainForm"	 id="dyna_list_table"	 mbosetid="DYN_MST_LIST"	 orderby="name"	 parentmbo="rec"	 relationship="DYN_MST_LIST"	 rowsperpage="10"	 tabletype="editable"	 title="Dynamic List Data" >
            
            <psdi:tablebody	 norowmsg="No Dynamic List Data found." >
               <psdi:columndefinition 	 dataattribute="Disabled"	 description="Disabled"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="name"	 description="Name"	 width="15%"/>
               <psdi:columndefinition 	 dataattribute="description"	 description="Description"	 width="25%"/>
               <psdi:columndefinition 	 dataattribute="list_type"	 description="Type"	 width="20%"/>
               <psdi:columndefinition 	 dataattribute="value"	 description="Value"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Data"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="132,143,88,217,257,135"	 form="mainForm" >
                     <psdi:textinput 	 label="Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="DYN_MST_LIST"	 mboattribute="name"	 displaytype="CARDNUM"/>
                     <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="4"	 mbosetid="DYN_MST_LIST"	 mboattribute="description"	 displaytype="NAME"/>
                     <psdi:textinput 	 gridrow="1"	 gridcol="6"	 mbosetid="DYN_MST_LIST"	 mboattribute="list_name"	 style="display:none;"/>
                     <psdi:grid 	 id="grid13"	 colwidths="166,143"	 form="mainForm"	 left="649"	 title="Data Modified"	 top="-7" >
                        <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="DYN_MST_LIST"	 mboattribute="MODIFIED_BY"	 displaytype="DEFAULT"	 readonly="true"/>
                        <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="DYN_MST_LIST"	 mboattribute="MODIFIED_DT"	 displaytype="DATETIME"	 readonly="true"/>
                     </psdi:grid>
                     <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="DYN_MST_LIST"	 mboattribute="list_type"	 displaytype="CARDNUM"/>
                     <psdi:textinput 	 label="Value:"	 gridrow="2"	 gridcol="4"	 mbosetid="DYN_MST_LIST"	 mboattribute="value"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="DYN_MST_LIST"	 mboattribute="siteid"	 style="display:none;"/>
                     <psdi:checkbox 	 gridcol="2"	 gridrow="3"	 label="Disabled"	 mboattribute="DISABLED"	 mbosetid="DYN_MST_LIST"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="25" >
                     <psdi:tablebutton 	 buttontype="new"		 text="New Data"/>
                     <psdi:tablebutton 	 buttontype="close"	  default="true" text="Done"/>
                     <psdi:tablebutton 	 buttontype="delete"	 text="Delete"/>
                  </psdi:grid>
               </psdi:grid>
            </psdi:tabledetails>
         </psdi:table>
         
         

      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--        end main.jsp      -->
