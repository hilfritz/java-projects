<!-- begin jsp\app\tsteqpt\search.jsp. -->
<%--
*********************************************************************************************************
Name: search.jsp

This page is used to search by example for a work order.  It is the main page of the work order tracking search.

Copyright 2000-2001 MRO Software, Inc.
*********************************************************************************************************
--%>

<%@ page buffer="512kb" autoFlush="false" errorPage="../../common/system/error.jsp" %>
<%@ include file="../../common/system/header.jsp" %>

<psdi:handlerequest classname="psdi.jsp.common.NavbarHandler" />

<head>
	<title>MAXIMO - TLS Equipment - Search</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">
</head>


<!-- begin jsp\common\system\navbar.jsp. -->
	<img id="wait_image" src="../../images/invis.gif" style="position:absolute;top:0;left:0;visibility:visible;z-index:30;height:0;width:0;cursor:wait" ondblclick='dblClickWait()' DISABLED  galleryimg="no">
	<DIV id="waitcursor" style="position:absolute;top:-1000;left:320;visibility:visible;z-index:10;height:0">
		<CENTER>
			<span class="navrowmessage"><STRONG>&nbsp;Loading...&nbsp;</STRONG></span>
		</CENTER>
	</DIV>
	
	<div id="dropMenu" class="dropmenu">
	</div>

	<SCRIPT LANGUAGE="JavaScript1.2" src="../../javascript/wait.js"></script>

	<SCRIPT LANGUAGE="JavaScript1.2">
		actualRequestURI="/maximo/jsp/app/tsteqpt/search.jsp"
		hardCodedMenuNames=''
		waitimage=document.getElementById(wait_image) 
	</script>






<table width="100%" cellspacing="0" cellpadding="0" border="0">
	<tr> <!--  first line of navbar -->
		<td class="bgnavbar">
			<table width="100%" cellspacing="0" cellpadding="0" border="0">
				<tr>
					<td rowspan="2" width="1%">
						<a id="appImageAnchor" title="" href='javascript: firstfieldLink(); noWait();'><img class="appimage" border="0" src="../../images/appimg_equipment.gif" valign = "bottom" align = "right" vspace = "0" hspace =  "0" alt="">
</a>
					</td>
					<td  class="txtappname" align="left" width="80%">
						&nbsp;TLS Equipment
					</td>

					
											
					
						<form name="siteForm" method="post" action="search.jsp?actions=lookupsite&appname=TSTEQPT">
						<td class="menubarlinkbtn" nowrap>
							S<b STYLE="ACCELERATOR:true">i</b>te:&nbsp;<input class="navmenu" accesskey="i" name="site" id="site" size="15" value="TLS" style="position:relative;top:-1;color:#000000" onkeydown="clickNewSite()" onclick="this.select()"><input id="sitelookup" type="image" src="../../images/img_valuelist.gif" tooltip="Look Up Site" style="position:relative;cursor:hand;top:2;border:0px">
						</td>
						</form>
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
                      		<a href="main.jsp?actions=newapp&appname=startcenter"	id="Start_Center" accesskey="c" class="powerwhite"  style="cursor:hand"><img src="../../images/btn_startcenter.gif"	border="0">&nbsp;Start <b STYLE="ACCELERATOR:true">C</b>enter</a>
						</td>
						
						
						
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a class="powerwhite" accesskey="s" href="/maximo/jsp/app/tsteqpt/search.jsp?actions=exitapp"><img src="../../images/btn_signout.gif"  border="0">&nbsp;<b STYLE="ACCELERATOR:true">S</b>ign Out</a>
						<td class="menubardivider">
							<img border="0" src="../../images/menubar_divider.gif" alt="">
						</td>
						<td class="menubarlinkbtn" nowrap >
							<a id="HELP" accesskey="h" class="powerwhite" href="javascript: noWait();" onclick='javascript:showDetailMenu("HELP")' style="cursor:hand"><img src="../../images/btn_help.gif" border="0">&nbsp;<b STYLE="ACCELERATOR:true">H</b>elp</a>
						</td>
					
				</tr>
				
				<tr>	<!-- Row 2 for messages -->
					<td id="navbarmsg" colspan="9" class="navrowmessage">
						&nbsp;
					</td>
				</tr>
			</table>
		</td>
	</tr>
	<tr>  <!-- Row 3 for toolbar -->
	  <td class="bgtoolbar">
	    <table border="0" cellpadding="1" 	align="left" width="100%" cellspacing="0">
		  <tr>
				<form name="queryForm" method="post" action="search.jsp?doingQuery=true">
					<td class="prompt" width="360"	valign="top"	align="left" nowrap>		
						<span class="prompt" >Current Query:&nbsp;</span>
						<!-- get  all stored queries -->	
						<script>
	querytext='app#QUERYALLBOOKMARKS,app#QUERYALL,app#QUERYFIND'
	queryvalues='-4,-2,-3'
</script>
		<input type="hidden" id="query" name="query" value="" >
		<input type="text"  class="dropmenuField" style="width:125;" id="querydisplay" name="querydisplay" value="app#QUERYALL" onkeydown="if(event.keyCode!=9){queryIMG.click(); return false;}" onclick="this.select();showDropDown('query',querytext,queryvalues, 20, 'true');event.cancelBubble=true;">
		<img class="dropmenuImage" id="queryIMG" tabindex="-1" name="queryIMG" src="../../images/dropdown.gif" onclick="document.getElementById('querydisplay').click();event.cancelBubble=true;" onkeyDown="if(event.keyCode==40 || (event.ctrlKey==true && event.keyCode==13)){queryIMG.click(); return false;}">
	
						<input type="text" size="12" form="queryForm" name="querykey" onkeydown='javascript: clickQuery()'>
						
						<input id="QueryButton" type="image" valign="bottom" border="0" src="../../images/icon_find.gif" name="find" alt="app#QUERYFIND" style="border:0px;cursor:hand">&nbsp;&nbsp;&nbsp;&nbsp;	   
					</td>
				</form>	

				<form name="actionsForm" method="post" action=search.jsp>
					<td width="230"  valign="top"	text-align="left" nowrap>
							<script>
	actionimages='Select Action'
	actionstext='Select Action'
	actionsvalues='Select Action'
</script>
		<input type="hidden" id="actions" name="actions" value="Select Action" >
		<input type="text"  class="dropmenuField" style="width:200;" id="actionsdisplay" name="actionsdisplay" value="Select Action" onkeydown="if(event.keyCode!=9){actionsIMG.click(); return false;}" onclick="this.select();showDropDown('actions',actionstext,actionsvalues, 25, 'true', '', actionimages);event.cancelBubble=true;">
		<img class="dropmenuImage" id="actionsIMG" tabindex="-1" name="actionsIMG" src="../../images/dropdown.gif" onclick="document.getElementById('actionsdisplay').click();event.cancelBubble=true;" onkeyDown="if(event.keyCode==40 || (event.ctrlKey==true && event.keyCode==13)){actionsIMG.click(); return false;}">
		
					</td>
				</form>
	
				<form name="iconsForm" method="post" action=main.jsp>	
					<td class="hdrtoolbar" width="10" >&nbsp;</td>
					<td align="center" valign="center"width="30">
	<input id='ACTION_INSERT' class="toolbarbutton" type="image" border="0" src="../../images/nav_icon_insert.gif" alt="New Equipment	[]" onclick='actions.value="INSERT"'>
</td>
<script language="javascript">
	actionList = "ACTION_INSERT"
	actionKeyList = ""
	ACTIONS = actionList.split(",")
	ACTIONKEYS = actionKeyList.split(",")
</script>
 <input type="hidden" name="actions" value="">
 <input type="hidden" name="appname" value="">

					<td width="*" >&nbsp;</td>					
				</form> 
		  </tr>
		</table>
	  </td>
	</tr>
</table>


<SCRIPT language="JavaScript">
	var oldSite = "TLS"
	helpURL=""
	function clickQuery()
	{
		if(event.keyCode == 13)
		{ 
			document.getElementById("QueryButton").click()
			event.cancelBubble = true;
			event.returnValue=false;
		}
	}
</SCRIPT>

<SCRIPT language="JavaScript" src="../../javascript/changesite.js"></SCRIPT>

<!-- end jsp\common\system\navbar.jsp. -->
<%@ include file="tabbar.jsp" %>

	<psdi:tabgroup id="search" tabcount="5" type="table" param="tabletab" left="15">
			<psdi:tab
				tabid="qbe"
				text="Find"
				href="search.jsp?tabletab=qbe"/>

			<psdi:tab
				tabid="advanced"
				text="Advanced"
				href="search.jsp?tabletab=advanced"/>

			<psdi:tab
				tabid="stored"
				text="Saved Queries"
				href="search.jsp?tabletab=stored"/>

			<psdi:tab
				tabid="bookmarks"
				text="Bookmarks"
				href="search.jsp?tabletab=bookmarks"/>

			<psdi:tab
				tabid="results"
				text="Results"
				href="search.jsp?tabletab=results"/>
	</psdi:tabgroup>

<psdi:tabbody tabgroup="search" tabid="qbe" include="qbe.jsp" />
<psdi:tabbody tabgroup="search" tabid="advanced" include="advanced.jsp" />
<psdi:tabbody tabgroup="search" tabid="stored" include="stored.jsp" />
<psdi:tabbody tabgroup="search" tabid="bookmarks" include="bookmarks.jsp" />
<psdi:tabbody tabgroup="search" tabid="results" include="showlist.jsp" />

<%@ include file="../../common/system/footer.jsp" %>

<!-- end jsp\app\tsteqpt\find.jsp. -->