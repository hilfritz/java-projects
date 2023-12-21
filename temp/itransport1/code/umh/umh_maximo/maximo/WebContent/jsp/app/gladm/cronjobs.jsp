
<!--   begin jsp\app\tool\main.jsp.    -->

<%--   
*********************************************************************************************************
Name: main.jsp

display and modify dynamic value list

author : adji
*********************************************************************************************************
 --%>
<%@ page buffer="256kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>
<psdi:standardappsets mboname="DYNA_MASTER" />



<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler"/>


<html>
   <head>
 <title>MAXIMO - GLIDE Administration Application </title>
 <link rel=stylesheet type="text/css" href="../../css/power.css"> 
</head>
   <body>
      <%@ include file="../../common/system/navbar.jsp" %>
      <%@ include file="tabbar.jsp" %>

<psdi:grid id="grid1" left="15" border="true" height="453" colwidths="980" vspacing="20">	
	<psdi:grid id="grid2" border="true" colwidths="980" left="0" top="0" height="450" >
<iframe name="ste_frame" id="ste_frame" width="100%" height="450" src="main_contents.jsp" 
  frameborder="0" scrolling="no" ></iframe>
	</psdi:grid>
</psdi:grid>



   </body>
</html>
<%@ include file="../../common/system/footer.jsp" %>

<!--  end main.jsp   -->

<%@ include file="../../common/system/footer.jsp" %>
<!--end jsp\app\emeqpt\ste_discrepancy_listing.jsp  -->

