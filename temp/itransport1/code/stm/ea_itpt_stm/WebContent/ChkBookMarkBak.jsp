<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Page</title>
<base target="main">
</HEAD>

<%@ include file="webaddress.jsp"%>


<% 

	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else {%>
	<SCRIPT TYPE="text/javascript" LANGUAGE="JavaScript">	
		alert('test1');
		var mapHost = "136.10.1.232";
		var mapUrl = "http://" + mapHost + "/website/STMMap/";
		var resSrc = mapUrl+"javascript/aimsResource.js";
	alert('test2');
	</SCRIPT>
	<SCRIPT LANGUAGE="JavaScript" SRC=resSrc TYPE="text/javascript"></SCRIPT>
	<SCRIPT TYPE="text/javascript" LANGUAGE="JavaScript">	
		// Designer will set the next variable - theTitle
		var theTitle = "STM GIS Map";
		if (theTitle.indexOf("###TITLE##")!=-1) theTitle = titleList[0];
		var cmdString = document.location.search;

		var webParams = cmdString;
		var reloadTimer=0;
		var browser = navigator.appName;
		//var moreStuff = "";
		var moreStuff = 'onresize="reloadApp()"';
		var addNS = 0;
		if (browser=="Netscape") {
			//moreStuff = 'onresize="reloadApp()"';
			addNS = 3;
		}
		
		var formURL = "jsForm.htm";
		var connectorType = "Servlet"; //Types are "Servlet" or "JSP"
		if (connectorType=="JSP") formURL = "jspForm.jsp";

		document.writeln("<TITLE>" + theTitle + "</TITLE>");
		
		function doIt() {
			//MapFrame.useJava=false;
			//MapFrame.checkParams();
		}
		function replacePlus(inText) {
		     var re = /\+/g;
		      inText = inText.replace(re," ");
		     return inText;
		}
		
		function reloadApp() {
				//document.location = "default.htm";
				window.clearTimeout(reloadTimer);
				reloadTimer = window.setTimeout("document.location = 'viewer.htm' + cmdString",1000);
		}	
		

		
	document.writeln('</HEAD>');
	
	document.writeln('<FRAMESET ROWS="*" FRAMEBORDER="No" FRAMESPACING="0" onload="doIt()" BORDER=0 ' + moreStuff + '>');
	document.writeln('	<FRAME NAME="MapFrame" SRC='+mapUrl+'blank.htm" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>');	
	document.writeln('</FRAMESET>');
	/*
	document.writeln('<FRAMESET ROWS="0,*,30,0,0" FRAMEBORDER="No" FRAMESPACING="0" onload="doIt()" BORDER=0 ' + moreStuff + '>');
	document.writeln('	<FRAME NAME="TopFrame" SRC=mapUrl+"top.htm" MARGINWIDTH="5" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE>');
	document.writeln('	<FRAMESET COLS="' + (25+addNS) + ',*,300" FRAMEBORDER="No" FRAMESPACING="0" BORDER=0>');
	document.writeln('		<FRAME NAME="ToolFrame" SRC=mapUrl+"blank.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE FRAMESPACING="0" BORDER="0">');
	document.writeln('		<FRAMESET ROWS="*,150">	');
	document.writeln('			<FRAME NAME="MapFrame" SRC=mapUrl+"MapFrame.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="Yes" RESIZE="YES">');
	document.writeln('			<FRAME NAME="TextFrame" SRC=mapUrl+"text.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="Auto" FRAMEBORDER="Yes" RESIZE="YES">');
	document.writeln('		</FRAMESET> ');
	document.writeln('		<FRAME NAME="TOCFrame" SRC=mapUrl+"TOCFrame.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="Auto" FRAMEBORDER="Yes" RESIZE="YES">');
	document.writeln('	</FRAMESET>');
	document.writeln('	<FRAMESET COLS="180,*" FRAMEBORDER="0" BORDER=0 FRAMESPACING="0">');
	document.writeln('		<FRAME NAME="ModeFrame" SRC=mapUrl+"bottom.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="No" NORESIZE>');		
	document.writeln('		<FRAME NAME="BottomFrame" SRC=mapUrl+"bottom.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="No" NORESIZE>');
	document.writeln('	</FRAMESET>');
	document.writeln('	<FRAME NAME="PostFrame" SRC=mapUrl+"' + formURL + '" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE FRAMESPACING="0" BORDER="0">');
	document.writeln('	<FRAME NAME="STMFrame" SRC=mapUrl+"blank.htm" MARGINWIDTH="0" MARGINHEIGHT="0" SCROLLING="No" FRAMEBORDER="0" NORESIZE FRAMESPACING="0" BORDER="0">');	
	document.writeln('</FRAMESET>');*/
</SCRIPT>

<NOFRAMES>
<BODY>
<P>
</BODY>
</NOFRAMES>

<%	
	}

%>

</HTML>




