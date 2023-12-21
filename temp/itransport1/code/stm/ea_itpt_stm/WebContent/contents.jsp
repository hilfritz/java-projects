<HTML>
<HEAD>
<META HTTP-EQUIV="PRAGMA" CONTENT="NO-CACHE">
<title>Content Page</title>
<base target="main">

<script language="javascript">
function popAlert(AlertMsg){
	alert(AlertMsg);
}
</script>
<meta http-equiv=refresh content=30;url="contents.jsp">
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

<BODY bgcolor="#000080" text="#00FFFF" link="#FFFFFF" vlink="#FFFFFF" marginwidth = "10" marginheight = "0" alink="#FFFFFF" onload="welcometext()">

<% String userId = (String) session.getAttribute("userId");
   String password = (String) session.getAttribute("password"); 
   String deptId = (String) session.getAttribute("deptId"); 
   String accLevel = (String) session.getAttribute("accLevel"); 
%>

<br> 

<a href="http://10.66.8.168/website/STMMap/" onclick="NewWindow(this.href,'name','600','500','auto');return false" alt="View Detailed Singapore Map"><font size="2" face="Arial"><b>View GIS Map</b></font></a>
<BR><br>
<BR><br>

<B><font bold size="2" color="#FFFF00" face="Arial">Departments</font></B><BR>
<br>
<font face="Arial" size="2">
<%
	if(deptId == null){	%>
		<script>popAlert('Session time out!!')</script>			
		<meta http-equiv=refresh content=1;url="TMLogOn.html target=_top">
<%
	}
	else{



	if ((deptId.equals("EMAS"))||(deptId.equals("STAT"))){ 
%>
	<a class="child" target="main" alt="EMAS Reports" href="EmasRepList.htm"><b>
	<img border="0" src="../../images/emas.gif" width="27" height="27"> ITSC-EMAS</b></a><BR>
<%
	}
%>
<br>
<% 
	if ((deptId.equals("GLIDE"))||(deptId.equals("STAT"))){ 
%>
	<a class="child" href="GlideRepList.jsp" target="main"><b> 
	<img border="0" src="../../images/glide.gif" width="27" height="27"> ITSC-GLIDE</b></a><BR>	
<%
	}
%>
<br>
<% 
	if ((deptId.equals("TP"))||(deptId.equals("STAT"))){ 
%>
	<a class="child" href="TrfPlanRepList.jsp" target="main"><b>
	<img border="0" src="../../images/plan.gif" width="27" height="27"> Planning</b></a> <br>
<%
	}
%>
<br>
<% 
	if ((deptId.equals("TM"))||(deptId.equals("STAT"))){ 
%>
	<a class="child" href="TrfManageRepList.jsp" target="main"><b> 
	<img border="0" src="../../images/manage.gif" width="27" height="27"> Traffic Management</b></a><br>
<%
	}
%>
<br>
<% 
	if ((deptId.equals("TW"))||(deptId.equals("STAT"))){ 
%>
	<a class="child" href="TEWGRepList.htm" target="main"><b> 
	<img border="0" src="../../images/TEWG.gif" width="27" height="27"> Traffic Engineering Workgroup</b></a><br>
<%
	}

	}
//	<a href="test.jsp">Test</a><br><br><br>

//<a href="sample1.htm">Test upload</a><br>
%>

</font>
<p><font face="Arial" size="2">&nbsp;
&nbsp 
<BR><br>
<a href="ChangePass.jsp" onclick="NewWindow(this.href,'name','420','230','auto');return false">
<b>
<img border="0" src="../../images/changepass.gif" width="27" height="27"> Change Password</b></a></font>
<BR><br>
<A href="" onclick="window.parent.close()">Logout</A></P>
</BODY>
</HTML>




