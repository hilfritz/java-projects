<!-- begin jsp\app\tool\main.jsp.   -->
<%-- 
*********************************************************************************************************
Name: main.jsp

Copyright 2000 MRO Software, Inc.
*********************************************************************************************************
--%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:standardappsets mboname="{5}" />

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/> 

<html>

<head>
	<title>MAXIMO - {2} - {3} </title>
	<link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>

<body>
	<%@ include file="../../common/system/navbar.jsp" %>
	<%@ include file="tabbar.jsp" %>

	<form name="mainForm" method="post" action="main.jsp?delayedValidation=mainForm">  

		<psdi:grid id="grid3" colwidths="150,120,422,140,140" vspacing="10" form="mainForm" left="16" border="true" gridpadding="1">

			{1}

		</psdi:grid>

		<br>
		<br>

	</form>

</body>

</html>

<%@ include file="../../common/system/footer.jsp" %>		

<!--end main.jsp  -->
				
