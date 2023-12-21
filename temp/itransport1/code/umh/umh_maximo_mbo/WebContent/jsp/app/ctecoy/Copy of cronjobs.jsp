
<!--           begin jsp\app\tool\main.jsp.        -->

<%--           
*********************************************************************************************************
Name: main.jsp

display and modify cronjob list

author : adji
*********************************************************************************************************
     --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="DYNA_MASTER" />
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
 <title>MAXIMO - EMAS Administration Application </title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <% MboSetBean msBean = psdi.jsp.util.Util.getRecordBean(pageContext);
         String sSiteid = "";
         String sList_name = "";
        
        if(msBean.isEmpty() == false){
         sSiteid = msBean.getMbo().getString("siteid");
        }
        
        
        
    %>
      <form	 action="cronjobs.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >
         <psdi:grid 	 id="grid3"	 border="true"	 colwidths="150,120,422,140,140"	 form="mainForm"	 gridpadding="1"	 left="16"	 vspacing="10" >
            <psdi:textinput 	 label="Site ID:"	 gridrow="1"	 gridcol="2"	 mbosetid="rec"	 mboattribute="siteid"/>
         </psdi:grid>
         <br>
         <br>
         <psdi:table	 form="mainForm"	 id="cronjob_list_table"	 mbosetid="DYN_CRON_LIST"	 orderby="CLASS_NAME"	 parentmbo="rec"	 relationship="DYN_CRON_LIST"	 rowsperpage="6"	 tabletype="editable"	 title="Cron Job List" >
            <psdi:appdefault mboattribute="siteid" defaultvalue="<%=sSiteid%>" />
            <psdi:tablebody	 norowmsg="No Cron Job Data found." >
               <psdi:columndefinition 	 dataattribute="CLASS_NAME"	 description="Class Name"	 width="30%"/>
               <psdi:columndefinition 	 dataattribute="CLASS_DESC"	 description="Description"	 width="40%"/>
               <psdi:columndefinition 	 dataattribute="CLASS_TYPE"	 description="Type"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_BY"	 description="Modified By"	 width="10%"/>
               <psdi:columndefinition 	 dataattribute="MODIFIED_DT"	 description="Modified Date"	 width="10%"/>
            </psdi:tablebody>
            <psdi:grid 	 id="Tblbuttons1"	 buttons="1"	 buttonwidth="120"	 form="mainForm" >
               <psdi:tablebutton 	 buttontype="new"	 text="New Job"/>
            </psdi:grid>
            <psdi:tabledetails>
               <psdi:grid 	 id="griddetails"	 border="true"	 colwidths="980"	 form="mainForm" >
                  <psdi:grid 	 id="griddetails1"	 colwidths="132,155,130,114,105,101,105,130"	 form="mainForm" >
                     <psdi:textinput 	 label="Class Name:"	 gridrow="1"	 gridcol="2"	 mbosetid="DYN_CRON_LIST"	 mboattribute="CLASS_NAME"	 displaytype="DESCRIPTION"/>
                     <psdi:textinput 	 label="Description:"	 gridrow="1"	 gridcol="6"	 mbosetid="DYN_CRON_LIST"	 mboattribute="CLASS_DESC"	 displaytype="DESCRIPTION"/>
                     <psdi:textinput 	 label="Type:"	 gridrow="2"	 gridcol="2"	 mbosetid="DYN_CRON_LIST"	 mboattribute="CLASS_TYPE"	 displaytype="NAME"/>
                     <psdi:textinput 	 gridrow="2"	 gridcol="6"	 mbosetid="DYN_CRON_LIST"	 mboattribute="siteid"/>
                     <psdi:textinput 	 label="Start Date:"	 gridrow="3"	 gridcol="2"	 mbosetid="DYN_CRON_LIST"	 mboattribute="START_TIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="Start Time:"	 gridrow="3"	 gridcol="4"	 mbosetid="DYN_CRON_LIST"	 mboattribute="START_TIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="End Date:"	 gridrow="3"	 gridcol="6"	 mbosetid="DYN_CRON_LIST"	 mboattribute="END_TIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="End Time:"	 gridrow="3"	 gridcol="8"	 mbosetid="DYN_CRON_LIST"	 mboattribute="END_TIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="Execution Date:"	 gridrow="4"	 gridcol="2"	 mbosetid="DYN_CRON_LIST"	 mboattribute="EXECUTION_TIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="Execution Time:"	 gridrow="4"	 gridcol="4"	 mbosetid="DYN_CRON_LIST"	 mboattribute="EXECUTION_TIME"	 lookup="datelookup"/>
                     <psdi:textinput 	 label="Interval Time:"	 gridrow="4"	 gridcol="6"	 mbosetid="DYN_CRON_LIST"	 mboattribute="INTERVAL_TIME"/>
                     <psdi:textinput 	 gridrow="4"	 gridcol="7"	 mbosetid="DYN_CRON_LIST"	 mboattribute="INTERVAL_TYPE"/>
                     <psdi:textinput 	 label="Modified By:"	 gridrow="5"	 gridcol="2"	 mbosetid="DYN_CRON_LIST"	 mboattribute="MODIFIED_BY"	 readonly="true"/>
                     <psdi:textinput 	 label="Modified Date:"	 gridrow="5"	 gridcol="4"	 mbosetid="DYN_CRON_LIST"	 mboattribute="MODIFIED_DT"	 lookup="datelookup"	 readonly="true"/>
                  </psdi:grid>
                  <psdi:grid 	 id="TblButtons4"	 buttons="3"	 buttonwidth="120"	 form="mainForm"	 top="25" >
                     <psdi:tablebutton 	 buttontype="new"	 default="true"	 text="New Job"/>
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
