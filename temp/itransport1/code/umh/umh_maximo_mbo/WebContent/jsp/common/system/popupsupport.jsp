<%-- Copyright 2001 MRO Software, Inc. --%>


	<img id="wait_image" src="../../images/invis.gif" style="position:absolute;top:0;left:0;visibility:visible;z-index:30;height:0;width:0;cursor:wait" ondblclick='dblClickWait()' DISABLED>
	<DIV id="waitcursor" style="position:absolute;top:-1000;left:320;visibility:visible;z-index:10;height:0">
	</DIV>
	
	<div id="dropMenu" class="dropmenu">
	</div>

	<SCRIPT LANGUAGE="JavaScript1.2" src="../../javascript/wait.js"></script>

	<SCRIPT LANGUAGE="JavaScript1.2">
		actualRequestURI="<%=request.getRequestURI() %>"
		hardCodedMenuNames=''
		waitimage=document.getElementById(wait_image) 
	</script>
<%
	Util.clearTableList(pageContext);

%>
