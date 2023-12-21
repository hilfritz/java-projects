<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>ITSC Content Page</title>
<base target="main">

<%@ include file="webaddress.jsp" %>

<script language="javascript">
function LogOffConfirmation(Msg){
	if(confirm(Msg) == true){
		top.document.location="<%=STATweb%>LogOff.jsp";
	}
	else top.document.location="<%=STATweb%>Template.html";
}
</script>
</HEAD>
<script language="javascript">

/*
Auto center window script- Eric King (http://redrival.com/eak/index.shtml)
Permission granted to Dynamic Drive to feature script in archive
For full source, usage terms, and 100's more DHTML scripts, visit http://dynamicdrive.com
*/

var win = null;
function NewWindow(mypage,myname,w,h,scroll){
LeftPosition = (screen.width) ? (screen.width-w)/2 : 0;
TopPosition = (screen.height) ? (screen.height-h)/2 : 0;
settings =
'height='+h+',width='+w+',top='+TopPosition+',left='+LeftPosition+',scrollbars='+scroll+',resizable'
win = window.open(mypage,myname,settings)
}
</script>

<script language="JavaScript">
	<!--
		var hellotext="Welcome to Statistical Module";
		var thetext="";
		var started=false;
		var step=0;
		var times=1;
		
		function welcometext(){
			times--;
			if(times==0){
				if(started==false){
					started=true;
					window.status=hellotext;
					setTimeout("anim()",1);
				}
				thetext = hellotext;
			}
		}
		
		function showstatustext(txt){
			thetext = txt;
			setTimeout("welcometext()", 4000);
			times++;
		}
		
		function anim(){
			step++;
			if(step == 7)	{step=1};
			if(step == 1) {window.status='>==='+thetext+'===<'};
			if(step == 2) {window.status='=>=='+thetext+'==<='};
			if(step == 3) {window.status='>=>='+thetext+'=<=<'};
			if(step == 4) {window.status='=>=>'+thetext+'<=<='};
			if(step == 5) {window.status='==>='+thetext+'=<=='};
			if(step == 6) {window.status='===>'+thetext+'<==='};
			setTimeout("anim()",200);
		}
</script>

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
	top.document.location="<%=STATweb%>TMLogOn.jsp";
}
</script>

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF" onload="welcometext()">

<br> 
<%
	String deptId = (String) session.getAttribute("deptId"); 
	if(deptId == null){
		response.sendRedirect(STATweb + "CheckNull.jsp");
	}
	else{
%>
	<a href="<%=STATweb%>ChkBookMark.jsp" onclick="NewWindow(this.href,'name','600','500','auto');return false" alt="View Detailed Singapore Map"><font size="2" face="Arial"><b>View GIS Map</b></font></a>

<%
	}
%>
<BR><br>
<BR><br>
<%
	if(deptId.equals("ITSC")||deptId.equals("STAT")){
	//if(deptId.equals("ITSC")){
%>
<B><font bold size="2" color="#FFFF00" face="Arial">Departments</font></B><BR>
<br>
<font face="Arial" size="2">
	<a class="child" target="main" alt="EMAS Reports" href="IndexContent.jsp?Sel=EMAS"><b>
	 ITSC-EMAS</b></a><BR><BR>

	<a class="child" target="main" alt="EMAS Arterial Reports" href="IndexContent.jsp?Sel=EA"><b>
	 ITSC-EMAS Arterial</b></a><BR><BR>
	 
	<a class="child" href="IndexContent.jsp?Sel=GLIDE" target="main"><b> 
	 ITSC-GLIDE</b></a><BR><BR>	

	</font>
<p><font face="Arial" size="2">&nbsp;
&nbsp 
<BR><br>
<a href="ChangePass.jsp" onclick="NewWindow(this.href,'name','420','230','auto');return false">
<b>
 Change Password</b></a></font>
<BR><br>
<A href="" onclick="LogOffConfirmation('User Log Out')">Logout</A></P>
<%
	}
	else{
%>
	<script>popMsg('You are not authorised to view this page!!')</script>

<%
	}
%>
</BODY>
</HTML>




