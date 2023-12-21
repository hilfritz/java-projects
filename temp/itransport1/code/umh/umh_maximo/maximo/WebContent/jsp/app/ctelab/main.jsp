
<!--                 begin jsp\app\ctelab\main.jsp.                       -->

<%--                                        
*********************************************************************************************************
Name: main.jsp

Labor Main Form.
This page is used to create a new laborcode, view an existing laborcodes, and edit a laborcode.

author : florence
*********************************************************************************************************
                    --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.app.labor.*,  psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>
<%@ include file="../../common/system/header.jsp" %>

<%--                                          set, rec, query, bookmarks, tempforkey, & prefs beans                     --%>
<psdi:standardappsets mboname="LABOR" actionclass="psdi.jsp.app.labor.Actions"  apprestrictions="PRIMARYSITEID = 'CTE'" >
<psdi:appdefault mboattribute="IS_CONTRACTOR" defaultvalue="N"/>
</psdi:standardappsets>
<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>
<html>
   <head>
<title>MAXIMO - Labor - Labor</title>
<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>
      <%@ page import="java.text.*" %>
        
      <form	 action="main.jsp?delayedValidation=mainForm"	 method="post"	 name="mainForm" >

         <!--                                        Main Labor Section                    -->

         <!--                                         Search Grid 1                     -->
         <psdi:grid 	 id="grid1"	 border="true"	 height="400"	 left="15"	 vspacing="-10" >
            <psdi:grid 	 id="grid2"	 colwidths="112,183,321,156,176"	 form="mainForm"	 title="Labor" >
               <psdi:textinput 	 label="Labor:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="laborcode"/>
               <psdi:textinput 	 label="Description:"	 gridrow="2"	 gridcol="3"	 mbosetid="rec"	 mboattribute="name"	 displaytype="DESCRIPTION"	 lookup="longdesc"	 title="Labor Description"/>
               <psdi:textinput 	 label="Primary Site:"	 gridrow="2"	 gridcol="5"	 mbosetid="rec"	 mboattribute="primarysiteid"	 lookup="site"/>
               <psdi:textinput 	 label="Company:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="lab_company.company"/>
               <psdi:textinput 	 label="Description:"	 gridrow="3"	 gridcol="3"	 mbosetid="rec"	 mboattribute="lab_company.name"	 displaytype="DESCRIPTION"	 readonly="true"	 title="Company Description"/>
               <psdi:textinput 	 label="Mobile Phone:"	 gridrow="3"	 gridcol="5"	 mbosetid="rec"	 mboattribute="mobilephone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Address:"	 gridrow="4"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address1"	 displaytype="ADDRESS"/>
               <psdi:textinput 	 label="Pager:"	 gridrow="4"	 gridcol="5"	 mbosetid="rec"	 mboattribute="pagerphone"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Postal Code:"	 gridrow="5"	 gridcol="2"	 mbosetid="rec"	 mboattribute="address4"	 displaytype="ZIP"/>
               <psdi:textinput 	 label="Direct Line:"	 gridrow="6"	 gridcol="2"	 mbosetid="rec"	 mboattribute="phonenum"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="Fax:"	 gridrow="7"	 gridcol="2"	 mbosetid="rec"	 mboattribute="fax"	 displaytype="PHONE"/>
               <psdi:textinput 	 label="E-mail:"	 gridrow="8"	 gridcol="2"	 mbosetid="rec"	 mboattribute="pagepin"	 displaytype="DESCRIPTION"/>
               <psdi:checkbox 	 gridcol="2"	 gridrow="9"	 label="Contractor"	 mboattribute="IS_CONTRACTOR"	 mbosetid="rec"/>
            </psdi:grid>
            <psdi:grid 	 id="grid2"	 colwidths="156,176"	 form="mainForm"	 left="616"	 title="Data  Modified"	 top="142" >
               <psdi:textinput 	 label="Modified By:"	 gridrow="2"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_by"	 readonly="true"/>
               <psdi:textinput 	 label="Modified Date/Time:"	 gridrow="3"	 gridcol="2"	 mbosetid="rec"	 mboattribute="modified_dt"	 displaytype="DATETIME"	 readonly="true"/>
            </psdi:grid>
         </psdi:grid>
      </form>
   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--             end jsp\app\ctelab\main.jsp                      -->
