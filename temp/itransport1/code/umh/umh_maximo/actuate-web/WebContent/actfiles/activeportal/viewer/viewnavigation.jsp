<%-- --------------------------------------------------------------------------
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
		
	Description:
		Top Navigation Bar in viewframeset.jsp Viewer's Frame Src
	
-------------------------------------------------------------------------- --%>

<%-- SET THE JSP CONTAINER'S ENCODING --%>
<%@ page contentType="text/html; charset=utf-8" %>

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>
<%@ taglib uri="/viewer" prefix="viewer"%>

<jsp:useBean id="userinfobean" class="com.actuate.activeportal.beans.UserInfoBean" 
	scope="session"/>
<%
	String sId = paramBean.getParameter("id");
	String sName = paramBean.getParameter("name");
	String sOutputName = paramBean.getParameter("outputName");
	String sConnectionHandle = paramBean.getParameter("connectionhandle");
	boolean bCloseOnX = paramBean.urlCheckboxState("closex");
	boolean isPersistent = paramBean.urlCheckboxState("saveOutput");

	String sVersionId = StaticFuncs.getVersionFromFilename(sName);
	sName = StaticFuncs.stripVersionNumber(sName);

	String sType = StaticFuncs.getFileExtension(sName);

	String sPage = paramBean.getParameter("page");
	try	{
		Integer.parseInt(sPage.trim());
	} catch(Exception e)
	{
		sPage = "1";
	}

	String sFwdURL = paramBean.createQueryString(true);
%>

<script LANGUAGE="JavaScript" src="../js/viewer.js"></script>

	<%@ include file="/viewer/validatefile.jsp" %>

<%-- SET THE PAGE ENCODING --%>
        <meta http-equiv="Content-Type" content="text/html; charset=iso-8859-1">
        <meta http-equiv="Pragma" content="no-cache">
        <meta http-equiv="Cache-Control" content="no-cache">
        <meta http-equiv="Expires" content="-1">
<title>Untitled Document</title>
<logic:equal name="userinfobean" property="userAgent.NS4" value="false">
		<LINK href="<html:rewrite page="/css/allstyles.css"/>" type="text/css" rel="stylesheet">
</logic:equal>
<logic:equal name="userinfobean" property="userAgent.NS4" value="true">
		<LINK href="<html:rewrite page="/css/allstylesns4.css"/>" type="text/css" rel="stylesheet">
</logic:equal>	
<link rel="stylesheet" href="css/nav.css" type="text/css">
<script language="javascript" src='../js/encoder.js'></script>
<script language="javascript" src="../js/cookie.js"></script>
<script language="javascript" src="../js/browsertype.js"></script>

<script>
	var g_helpBase = "../<%= sHelpBase %>";
    var sDefParams = "serverURL=<%= StaticFuncs.encode(sServerURL) %>&volume=<%= StaticFuncs.encode(sVolume) %>";

	/**
		This function has the following parameters
		sDescription - A hardcoded unique string used for identifying the button.
		sToolTip	- The tool tip for this button
		sCaption	- The String to be displayed on this button
		sState		- The current state of the button.
	 */
    function addButton(sDescription, sToolTip, sCaption, sState)
    {
        // CREATE the BUTTON AND ASSIGN the properties
        i = btnArray.length;
        btn = new Button();
        btn.Id = i + 1;
        btn.bName = "button" + (i + 1);
        btn.bDescription = sDescription;
        btn.bState = sState;
        btn.sToolTip = (sToolTip != null) ? "title='" + sToolTip + "' " : "";
        btn.aCaptions = sCaption;
        btnArray[i] = btn;
    }
    
    function getNavigationBarForm()
    {
		var btnArray = new Array();
    	return;	
       
    }
	
	function fillIconButtons() {
        var str = ""; // HOLDS THE HTML FOR THE FORM CONTAINING THE ENTIRE NAVIGATION BAR
        var cancel = 0;

        // THE START OF THE TABLE ROW HOLDING ALL NAV BUTTONS
        
        
        // SPECIAL DEFAULT STYLE FOR THE 'TOC' BUTTON
        if (!js_IsReportCompleted)
        {
            tocClass = classLinkDisable;
        }
        else if (parent.g_searchOpen)
        {
            tocClass = classLinkOff;
        }
        else if (parent.tocOpen)
        {
            tocClass = classLinkOver;
        }
        else
        {
            tocClass = classLinkOff;
        }
		
					
        var btnLocation = getBtnLocation(btnArray);

        nButtons = btnArray.length;

		
		var outputName = "<%=sOutputName%>";
		var fileType = "<%=sType%>";
		if ((outputName.indexOf("_act") > -1) || (fileType == "roi") || (outputName.indexOf("Lookup") > -1)) {
			// do nothing
		} else {
		        // HARDCODED PROPERTIES IN THE BUTTON ARRAY DATA STRUCTURE
		        if (!js_IsReportCompleted)
		        {
		            btnArray[7].fState = "disable"
		        }
		        else if (parent.tocOpen)
		        {
		            btnArray[7].fState = "on";
		        }
		        else
		        {
					btnArray[7].fState = "off";
		        }
		}
		searchClass = classLinkDisable;
 
        // THIS LOOP CREATES THE DHTML TO PRESENT THE BUTTONS WITH APPROPRIATE STYLES, ETC
        for (i = 5; i < nButtons; i++)
        {
        	var localBtn = btnArray[i];
        	
        	localBtn.left = btnLocation[i];
            // SETUP 'CLASS' FOR ALL BUTTONS
            localBtn.sClassName = "LinkDisable"; // DEFAULT STYLE FOR ALL OTHER BUTTONS
            //if (i == 0) // STYLE FOR 'TOC'
            //    localBtn.sClassName = "tocClass";
            //else if (i == 6 || i >= (10+cancel)) // STYLE FOR 'RETRIEVING', 'HELP', 'X' ARE DIFFERENT
            //    localBtn.sClassName = "LinkOff";

            // SETUP ALIGNMENT FOR THE 'HELP' BUTTON
            //localBtn.sAlign = "";
            //if (i == (10+cancel))
            //    localBtn.sAlign = " align=right width=90%";
            //else if (i == (11+cancel))
			//	localBtn.sAlign = " align=right";

	        //localBtn.bTwoState = (i == 0 || i == (7+cancel)) ? true : false;
	       // if (i != 6)
	        //{
	            localBtn.bClassOn = localBtn.bClassDown = localBtn.bClassOver = classLinkOver;
	            localBtn.bClassOff = classLinkOff;
	            localBtn.bClassDis = classLinkDisable;
	        //}
	        //else
	       // {
	       //     localBtn.bClassOn = localBtn.bClassOff = classLinkOff;
	        //}
		  	
            
            localBtn.btnType = (localBtn.Id == 1) ? BTN_HAS_NOACTION : BTN_HAS_ACTION;// DEFINE EVENT HANDLING FOR ALL BUTTONS EXCEPT 'RETRIEVING' (WHICH IS A LABEL ONLY)
            TXT_OF = "<bean:message key="TXT_OF"/>";
            localBtn.editValue  = editValue;
            
            var TOP_ALIGN = (localBtn.btnType == BTN_HAS_ACTION) ? "TOP=\"4\""  : "TOP=\"-1\"";
            
            if (ns4)
            {
            	str += "<layer bgColor=\"#31699C\" name=\""+localBtn.bName+"\" onMouseOut=\"javascript:layerOnMouseOut(this, event, "+(i+1)+")\"  "+ TOP_ALIGN +" LEFT=\""+localBtn.left+"\">";
            }
            str += localBtn.convertBtnToHtml();
		
            if (ns4)
            {
            	str += "</layer>";
            }
        }
       //document.write(str);
        
       return str;
	}
	 
	function fillReportNavButtons() {
        var str = ""; // HOLDS THE HTML FOR THE FORM CONTAINING THE ENTIRE NAVIGATION BAR
        var cancel = 0;

        // THE START OF THE TABLE ROW HOLDING ALL NAV BUTTONS
        
        
        // SPECIAL DEFAULT STYLE FOR THE 'TOC' BUTTON
        if (!js_IsReportCompleted)
        {
            tocClass = classLinkDisable;
        }
        else if (parent.g_searchOpen)
        {
            tocClass = classLinkOff;
        }
        else if (parent.tocOpen)
        {
            tocClass = classLinkOver;
        }
        else
        {
            tocClass = classLinkOff;
        }

		var LookoutTestName = "<%=sOutputName%>";

        // FIRST SET UP ALL THE BUTTONS, STYLES, ETC IN AN ARRAY OF BUTTON OBJECTS
		addButton("pagelabel", null, "", "dis");
		addButton("firstpage", "<bean:message key="TT_FIRST"/>", "<img src='images/nav_icon_first.gif' border='0' alt='Go To First'>", "dis");
		addButton("previouspage", "<bean:message key="TT_PREV"/>", "<img src='images/nav_icon_previous.gif' border='0' alt='Go To Previous'>", "dis");
		addButton("nextpage", "<bean:message key="TT_NEXT"/>", "<img src='images/nav_icon_next.gif' border='0' alt='Go To Next'>", "dis");
		addButton("lastpage", "<bean:message key="TT_LAST"/>", "<img src='images/nav_icon_last.gif' border='0' alt='Go To Last'>", "dis");
		// FIRST SET UP ALL THE BUTTONS, STYLES, ETC IN AN ARRAY OF BUTTON OBJECTS
		if (LookoutTestName.indexOf("Lookup") > -1) {
		// do nothing
		} else {
			addButton("search", "<bean:message key="TT_SEARCH"/>", "<img src='images/icon_find.gif' border='0' alt='Search'>", "dis");
			//addButton("toc", "<bean:message key="TT_TOC"/>", "<img src='images/nav_icon_toc.gif' border='0' alt='Table of Contents'>", null);
			addButton("print", "<bean:message key="TXT_PRINT"/>", "<img src='images/nav_icon_print.gif' border='0' alt='Print'>", "dis");
			addButton("download", "<bean:message key="TT_D_P"/>", "<img src='images/nav_icon_downloadcsv.gif' border='0' alt='Download'>", "dis");
		}
					
        var btnLocation = getBtnLocation(btnArray);

        nButtons = btnArray.length;

        // HARDCODED PROPERTIES IN THE BUTTON ARRAY DATA STRUCTURE
        if (!js_IsReportCompleted)
        {
            btnArray[0].fState = "disable"
        }
        else if (parent.tocOpen)
        {
            btnArray[0].fState = "on";
        }
        else
        {
			btnArray[0].fState = "off";
        }
        
        searchClass = classLinkDisable;

        // THIS LOOP CREATES THE DHTML TO PRESENT THE BUTTONS WITH APPROPRIATE STYLES, ETC
        for (i = 0; i < 5; i++)
        {
        	var localBtn = btnArray[i];
        	
        	localBtn.left = btnLocation[i];
            // SETUP 'CLASS' FOR ALL BUTTONS
            localBtn.sClassName = "LinkDisable"; // DEFAULT STYLE FOR ALL OTHER BUTTONS
            //if (i == 0) // STYLE FOR 'TOC'
            //    localBtn.sClassName = "tocClass";
            //else if (i == 6 || i >= (10+cancel)) // STYLE FOR 'RETRIEVING', 'HELP', 'X' ARE DIFFERENT
            //    localBtn.sClassName = "LinkOff";

            // SETUP ALIGNMENT FOR THE 'HELP' BUTTON
            localBtn.sAlign = "";
           // if (i == (10+cancel))
           //     localBtn.sAlign = " align=right width=90%";
           // else if (i == (11+cancel))
			//	localBtn.sAlign = " align=right";

	        //localBtn.bTwoState = (i == 0 || i == (7+cancel)) ? true : false;
	        //if (i != 6)
	        //{
	            localBtn.bClassOn = localBtn.bClassDown = localBtn.bClassOver = classLinkOver;
	            localBtn.bClassOff = classLinkOff;
	            localBtn.bClassDis = classLinkDisable;
	        //}
	        //else
	        //{
	        //    localBtn.bClassOn = localBtn.bClassOff = classLinkOff;
	        //}
				
            
            localBtn.btnType = (localBtn.Id == 1) ? BTN_HAS_NOACTION : BTN_HAS_ACTION;// DEFINE EVENT HANDLING FOR ALL BUTTONS EXCEPT 'RETRIEVING' (WHICH IS A LABEL ONLY)
            TXT_OF = "<bean:message key="TXT_OF"/>";
            localBtn.editValue  = editValue;
            
            var TOP_ALIGN = (localBtn.btnType == BTN_HAS_ACTION) ? "TOP=\"4\""  : "TOP=\"-1\"";
            
            if (ns4)
            {
            	str += "<layer bgColor=\"#31699C\" name=\""+localBtn.bName+"\" onMouseOut=\"javascript:layerOnMouseOut(this, event, "+(i+1)+")\"  "+ TOP_ALIGN +" LEFT=\""+localBtn.left+"\">";
            }
            str += localBtn.convertBtnToHtml();
		
            if (ns4)
            {
            	str += "</layer>";
            }
        }
       //document.write(str);
        
       return str;
	
	}

</script>

		<script language="javascript">
            var js_CurrentPage = <%= sPage %>;
            var js_ObjectURL = "<%= sFwdURL %>";

            parent.sConnectionHandle = "<%= StaticFuncs.jsEncode(connectionHandle) %>";
            <% if (connectionHandle != null){ %>
                js_ObjectURL = replaceDuplicateParams(js_ObjectURL , "connectionHandle" , "<%= StaticFuncs.encode(connectionHandle) %>");
            <% } %>

            var js_ObjURL = removeParams(js_ObjectURL, "searchcriteria");
            js_ObjURL = removeParams(js_ObjURL, "componentid");

            var js_TotalPages = <%= pageCount %>;
            if (js_TotalPages == null) js_TotalPages = "ERR";
            var js_IsReportCompleted = <%= isReportCompleted %>;
            if (js_IsReportCompleted == null) js_IsReportCompleted = false;
            var js_IsPersistent = <%= isPersistent %>;
            if (js_IsPersistent == null) js_IsPersistent = false;
            var g_Page = "Page:&nbsp;&nbsp;";
            var g_Retrieving = "Page:&nbsp;&nbsp;";
            var g_searchTipURL = "../<%= sHelpBase %>" + "wwhelp.htm?single=true&context=jsp_viewer&topic=ViewingFramework_search";
			
			if(parent.reportframe.location.href.substr(parent.reportframe.location.href.length - 13)  == "blanknav.html")
			{
				parent.reportframe.location.replace(replaceDuplicateParams(parent.g_reportFrameURL,"&connectionHandle",encode(parent.sConnectionHandle)));
			}
        </script>

        <script language="javascript" src="../js/viewnav.js"></script>
        
        <script language="javascript">
        	ERRMSG_INVALID_PAGE_NUMBER = "<bean:message key="ERRMSG_INVALID_PAGE_NUMBER"/>";
			g_sessionID = "<%= String.valueOf(Math.abs(request.getSession().getId().hashCode())) %>";
        </script>
		
		<style type="text/css">
            #parLayer { position: absolute; top: 0; left: 0; }
            #tip { position: absolute; }
            #tipBox { position: absolute; width: 150px; z-index: 100; border: 1pt black solid; background: white; visibility: hidden; }
            #toolbar { position: absolute; }
            #report { position: absolute; top: 35; left: 0; }
            #text0 { position: absolute; }
            #text1 { position: absolute; }
        </style>
</head>
<SCRIPT LANGUAGE="JavaScript1.2" src="/javascript/wait.js"></script>
<body bgcolor="#FFFFFF" text="#000000" OnLoad='onLoad()' OnUnLoad='onUnload()'onReload='refillSession()'>
<div id="toolbar" name="toolbar" style="visibility:visible">
<form name='form1' onSubmit='handlePageEdit(event); return false'>
  <table width="100%" cellpadding="0" cellspacing="0" border="0">
    <tr> 
      <td class="bgnavbar"> 
        <table width="100%" cellpadding="0" cellspacing="0" border="0">
          <tr> 
            <td rowspan="2" width="1%"><img src="images/appimg_reports.gif"></td>
            <td><span class="txtappname">Reporting</span></td>
            <td> 
              <table class="navmenu" cellpadding="1" cellspacing="0" border="0" align="right">
                <tr> 
                  <td> 
                    <div class="menubarlinkbtn"><img src="images/btn_startcenter.gif"></div>
                  </td>
                  <td nowrap>
				  <script>
				  function GetCookie(name) 
					{
						var start = document.cookie.indexOf(name+"=");
						var len = start+name.length+1;
						
						if ((!start) && (name != document.cookie.substring(0,name.length))) return null;
						if (start == -1) return null;
						
						var end = document.cookie.indexOf("||",len);
						
						if (end == -1) end = document.cookie.length;
						
						return unescape(document.cookie.substring(len,end));
					}
				  
				  
				  <% 
					/*String folderPath3 = userinfobean.getCurrentfolder();
					int lenStrPath = 0;
					int splitMarkPath = 0;
					String folderPathTemp = "";
					lenStrPath = folderPath3.length();
					folderPathTemp = folderPath3.substring(1, lenStrPath);
					splitMarkPath = folderPathTemp.indexOf("/");
					splitMarkPath++;
					String folderPathTest = "";
					folderPathTest = folderPath3.substring(0, splitMarkPath);*/
				  %>
				  var newLocale0 = GetCookie("folder");
				  document.write('<a accesskey="g" class="powerwhite" target="_top" href="../getfolderitems.do?folder=' + newLocale0 + '" style="cursor:hand"><b style="ACCELERATOR:true">R</b>eporting Home </a>');
				  </script>
				  </td>
				  <td class="menubardivider">
					<img border="0" src="images/menubar_divider.gif" alt="">
				  </td>
                  <td> 
                    <div class="menubarlinkbtn"><img src="images/btn_signout.gif"></div>
                  </td>
                  <td nowrap>
				  <script>
				  
				  var newLocale = GetCookie("folderRedirect");
				  if (newLocale == null || newLocale == "") {
				  	newLocale = "<%=userinfobean.getCurrentfolder()%>"
				  }
				  document.write('<a accesskey="s" title="Exit Report" class="powerwhite" target="_top" href="../getfolderitems.do?folder=' + newLocale + '" style="cursor:hand"><b style="ACCELERATOR:true">C</b>lose Report </a>');
				  </script>
				  </td>
				  <td class="menubardivider">
					<img border="0" src="images/menubar_divider.gif" alt="">
				  </td>
                  <td> 
                    <div class="menubarlinkbtn"><img src="images/btn_help.gif"></div>
                  </td>
                  <td nowrap><a  accesskey="h" class="powerwhite" href="javascript:goToHelp();" style="cursor:hand"><b style="ACCELERATOR:true">H</b>elp</a></td>
                  <td nowrap>&nbsp;</td>
                </tr>
              </table>
            </td>
          </tr>
          <tr> 
            <td class="navmessage" colspan="2">&nbsp;</td>
          </tr>
        </table>
      </td>
    </tr>
    <tr> 
      <td>
	  <div id="subtoolbar1" name="subtoolbar1" style="visibility:hidden;display:none">
        <table cellpadding="0" cellspacing="0" border="0" width="100%">
          <tr> 
            <td width="20" class="bgtoolbar">&nbsp;</td>
            <td width="20" class="bgtoolbar">
              <table cellpadding="0" cellspacing="0" border="0">
                <tr> 
                    <div class="toolbaricon"></div>
				 <script>
				 var strNav = fillReportNavButtons();
				 document.write(strNav);
				 </script>
                </tr>
              </table>
            </td> 
            <td class="bgtoolbar"> 
              <table cellpadding="0" cellspacing="0" border="0">
                <tr>
                 	<script>
					var strIcon = fillIconButtons();
					document.write(strIcon);
					</script>
                </tr>
              </table>
            </td>
          </tr>
        </table>
		</div>
      </td>
    </tr>
  </table>
</form>
</div>
</body>
</html>
<script language="javascript">
var outputName = "<%=sOutputName%>";
var fileType = "<%=sType%>";
if ((outputName.indexOf("_act") > -1) || (fileType == "roi") || (outputName.indexOf("Lookup") > -1)) {
	document.all['subtoolbar1'].style.display = "block";
	document.all['subtoolbar1'].style.visibility = "visible";
}

function goToHelp(){
window.open('/actuate/default/help/viewhelp.html');
}
</script>
