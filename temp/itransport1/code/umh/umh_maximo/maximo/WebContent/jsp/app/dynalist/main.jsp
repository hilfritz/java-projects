<!-- begin jsp\app\tool\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="DYNA_LIST" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 

<html>

<head>
	<title>MAXIMO - Dynalist Application - Dynalist </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>
	<%@ include file="../../common/system/navbar.jsp" %>
	<%@ include file="tabbar.jsp" %>

	<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  

		<psdi:grid id="grid3" colwidths="150,120,422,140,140" vspacing="10" form="mainForm" left="16" border="true" gridpadding="1">

			
<psdi:textinput label="Modified_dt:" gridrow="10" gridcol="2" mboattribute="MODIFIED_DT" mbosetid="rec" displaytype="DATETIME" lookup="datelookup"/>
<psdi:textinput label="Modified_by:" gridrow="11" gridcol="2" mboattribute="MODIFIED_BY" mbosetid="rec"/>
<psdi:textinput label="Description:" gridrow="2" gridcol="2" mboattribute="DESCRIPTION" mbosetid="rec" displaytype="DESCRIPTION" lookup="longdesc"/>
<psdi:textinput label="List_name:" gridrow="4" gridcol="2" mboattribute="LIST_NAME" mbosetid="rec"/>
<psdi:textinput label="Siteid:" gridrow="5" gridcol="2" mboattribute="SITEID" mbosetid="rec"lookup="site"	menutype="normal" applink="site"/>
<psdi:textinput label="Value:" gridrow="6" gridcol="2" mboattribute="VALUE" mbosetid="rec"/>
<psdi:textinput label="List_type:" gridrow="7" gridcol="2" mboattribute="LIST_TYPE" mbosetid="rec"/>
<psdi:textinput label="Orgid:" gridrow="8" gridcol="2" mboattribute="ORGID" mbosetid="rec"/>
<psdi:checkbox label="Disabled?" gridrow="9" gridcol="2" mboattribute="DISABLED" mbosetid="rec"/>
<psdi:textinput label="Name:" gridrow="1" gridcol="2" mboattribute="NAME" mbosetid="rec"/>


		</psdi:grid>

		<br>
		<br>

	</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>		

<!--end main.jsp  -->
				
