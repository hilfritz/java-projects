<!-- begin jsp\common\lookup\spellingform.jsp-->
<%--
*************************************************************************************
Name:SpellingForm.jsp

Used to make spelling changes with Spellchecker

Copyright 2002 MRO Software, Inc.
*************************************************************************************
--%>

<%@ page buffer="64kb" autoFlush="false" errorPage="../../common/system/error.jsp" 
	import= "psdi.jsp.beans.* , psdi.jsp.common.*, psdi.jsp.util.* " %>

<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.SpellingHandler" />

<html>
<head>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
	<title>MAXIMO - Spell Checker</title>
</head>
<BODY scroll="no" class="dialog">

<psdi:dialogtitle title="Spell Checker" height="215" width="555"/> 

<%@ include file="../../common/system/menubarpopup.jsp" %>


<FORM METHOD="GET" NAME="spellingForm" action="../../common/lookup/spellingform.jsp">

<psdi:grid id="grid0" border="false" colwidths="50,100,200,50,100,50" form="spellingForm"  height="180" style="background-color:#FFFFFF"  vspacing="10">

	<psdi:outputhtml text="<span id='context' class='spellingContext' onclick='return false;'></span>" gridrow="1" gridcol="2" />
	<psdi:label text="Word:" gridrow="3" gridcol="2" />
	<psdi:outputhtml text="<input type='text' name='changeto' id='changeto' class='changeto' value=''>" gridrow="3" gridcol="3"/>
	<psdi:label text="Suggestions:" gridrow="4" gridcol="2" />
	<psdi:outputhtml text="<select id='suggestions' name='suggestions' size='5' class='suggestions' onChange='suggestionChange()'></select><br><br><br>" gridrow="4" gridcol="3" />

	<psdi:grid id="buttons" colwidths="1" buttons="0" form="spellingForm" left="370" top="30" rowheight="21" style="background-color:#FFFFFF"> 
		<psdi:button text="Change" 		name="spell_change" gridcol="1" gridrow="1" width="100" default="true"/>
		<psdi:button text="Change All" 	name="spell_changeall" gridcol="1" gridrow="2" width="100" />	
		<psdi:button text="Ignore" 		name="spell_ignore" gridcol="1" gridrow="4" width="100" />
	 	<psdi:button text="Ignore All" 	name="spell_ignoreall" gridcol="1" gridrow="5" width="100" />
	</psdi:grid>
</psdi:grid>
<psdi:grid id="buttons1" colwidths="555" form="spellingForm" top="0" left="0" height="30" buttons="2" buttonwidth="80,80" style="background-color: #EDEDED; border-top:1px solid #C0C0C0"> 
 	<psdi:button text="OK" 		name="done" />
 	<psdi:button text="Cancel" 	name="cancel" />
</psdi:grid>

</FORM>
</BODY>

</HTML>
<script language="Javascript">
	//document.getElementById("buttons").style.top=window.clientHeight-20
</script>

<script language="Javascript" src="../../javascript/dynamic.js"></script>
<script language="Javascript" src="../../javascript/spellChecker.js"></script>
<!-- Here is the script -->
<% psdi.jsp.common.SpellingHandler.createJS(pageContext); %>


 
<%@ include file="../../common/system/footer.jsp" %>
<!-- end jsp\common\lookup\spellingform.jsp-->
