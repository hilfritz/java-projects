<!--

	DB = document
    DB.onclick = processClick
	DBmenu=0
	DBMenuVisible = false
	menusToBeBuilt=9
	menuItemHeight=21
	menuwidth=200
	helpMenuWidth=250
	ttlMenuHeight=0
	baseMenuItems=2

	SSmenu=0
	SSMenuVisible = false;
	SSmenuItemHeight=15
	SSMenuWidth=155
	SSttlMenuHeight=0

	SSmenuItems = new Array
	SSmenuFunctions = new Array
	SSmenuCaptions = new Array


	activemenu=""
	activemodule=""
	activeButton=""
	activemenulength=0
	var currentKeyValue=null
	currentAppLink=""
	currentAppLink1=""
	currentLookup=""
	currentAppDesc=""
	currentAppDesc1=""
	currentRequest=""
	currentDDLine=""
	ALmboattribute=""
	ALMboSetID="rec"
	ALmoveToAttribute=""
	ALmoveToResultSet="set"
	ALquery="false"
	ALmovetoqbe="true"
	ALdefaultData="false"
	last=""
	menuImageMENUSEP=""
	notavail=""

	menuIDs = new Array
	menuItems = new Array
	menuFunctions = new Array
	menuCaptions = new Array
	menuImages = new Array
	hideempty = new Array
	hideWhenNoValue=""
	hideItems = new Array
	menutype = ""
	menulength = 0
	appmenulength = 0
	gotoMenuActive=0
	gotoSelected=""

	var EffectsOSVersion = 0
	var OSVersion = 0
	var Version = window.navigator.appVersion.substring(window.navigator.appVersion.indexOf(";")+2)
	var navVer = Version.substring(0,Version.indexOf(";")).toUpperCase()
	var IEVer = navVer.substring(navVer.indexOf(" ") + 1)
	var OSVer = Version.substring(Version.indexOf(";")+2, Version.length-3).toUpperCase()


	var menuOpacity = 100
	var dropOpacity = 100

	oldfocus=null

	var DB_menuLayer = null
	var DetailButtonOwnerId = null

	menuFunctionSELECTVALUE = "selectValue();"
	menuFunctionDRILLDOWN = "loadDrillDown();"
	menuFunctionASSETCAT = "loadAssetCat(false);"
	menuFunctionASSETCAT_Ecat = "loadAssetCat(true);"
	menuFunctionHYPERLINK = "gotoAppLink();"
	menuFunctionHYPERLINK1 = "gotoAppLink(1);"
	menuFunctionDEFAULT = "setDefault();"
	menuFunctionLONGDESC = "longDesc();"
	menuFunctionWOPM = "viewWOPMs();"
	menuFunctionMOVETO = "moveto();"
	menuFunctionITEMAVAIL = "itemAvail();"
	menuFunctionECAT1 = "loadECatalog(\""
	menuFunctionECAT2 = "\");"
	menuFunctionMENUSEP = ""

	menuFunctionGOTO1 = "gotoApp(\""
	menuFunctionGOTO2 = "\");"

	if(detailimages == true)
	{
		menuwidth = parseInt(menuwidth) + 15
	}

	//This is called on start-up
   	buildStartCenterMenus()
	buildHardCodedStartCenterMenus()
   	buildMenus()
   	buildGotoMenu()

function dblBytEnc(original)
{
	newValue=""

	for(i = 0; i < original.length; i++)
	{
		checkchars = "!\"£$%&*()[{]};:\'@#~<>/?|\\.+`^,=_";

		chr = original.substr(i,1)



		if( chr=="" || checkchars.indexOf(chr) >= 0 )
			newValue = newValue + encodeURI(chr);
		else
			newValue = newValue + chr
	}

	return newValue
}

//SETUP THE MENU STRUCTURES, CALLED BY BUILDMENUS FUNCTION BEFORE CREATING EACH MENU
function setmenuDefinition(menus)
{
	//clear arrays
	for(i=0; i < menuFunctions.length ; i++)
	{
		delete menuFunctions[i]
		delete menuCaptions[i]
		delete menuImages[i]
	}

	menutype = ""
	menuentries=0
	menulength=0


	//Add menus to this list to not show when there is no value in field or field is of type query!
	hidewhennovalue = "wopm,itemavail,moveto"
	hideempty = hidewhennovalue.split(",")

	switch(menus)
	{
		case 0:
			menutype = "CUSTOM"
		 	break;
		case 1:
			menutype="NORMAL"
			addMenuItem("selectvalue", menuFunctionSELECTVALUE, menuCaptionSELECTVALUE, menuImageSELECTVALUE)
			addMenuItem("hyperlink", menuFunctionHYPERLINK, menuCaptionHYPERLINK, menuImageHYPERLINK)
			break;
		case 2:
			menutype="EQLOC"
			addMenuItem("selectvalue", menuFunctionSELECTVALUE, menuCaptionSELECTVALUE, menuImageSELECTVALUE)
			addMenuItem("drilldown", menuFunctionDRILLDOWN, menuCaptionDRILLDOWN, menuImageDRILLDOWN)
			addMenuItem("assetcat", menuFunctionASSETCAT, menuCaptionASSETCAT, menuImageASSETCAT)
			addMenuItem("hyperlink", menuFunctionHYPERLINK, menuCaptionHYPERLINK, menuImageHYPERLINK)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("wopm", menuFunctionWOPM, menuCaptionWOPM, menuImageWOPM)
			break;
		case 3:
			menutype="ITEM"
			addMenuItem("selectvalue", menuFunctionSELECTVALUE, menuCaptionSELECTVALUE, menuImageSELECTVALUE)
			addMenuItem("assetcat", menuFunctionASSETCAT, menuCaptionASSETCAT, menuImageASSETCAT)
			addMenuItem("hyperlink", menuFunctionHYPERLINK, menuCaptionHYPERLINK, menuImageHYPERLINK)
			addMenuItem("hyperlink1", menuFunctionHYPERLINK1, menuCaptionHYPERLINK, menuImageHYPERLINK)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("itemavail", menuFunctionITEMAVAIL, menuCaptionITEMAVAIL, menuImageITEMAVAIL)
			break;
		case 4:
			menutype="ITEMHIER"
			addMenuItem("selectvalue", menuFunctionSELECTVALUE, menuCaptionSELECTVALUE, menuImageSELECTVALUE)
			addMenuItem("assetcat", menuFunctionASSETCAT, menuCaptionASSETCAT, menuImageASSETCAT)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("itemavail", menuFunctionITEMAVAIL, menuCaptionITEMAVAIL, menuImageITEMAVAIL)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("moveto", menuFunctionMOVETO, menuCaptionMOVETO, menuImageMOVETO)
			break;
		case 5:
			menutype="HIER"
			addMenuItem("selectvalue", menuFunctionSELECTVALUE, menuCaptionSELECTVALUE, menuImageSELECTVALUE)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("moveto", menuFunctionMOVETO, menuCaptionMOVETO, menuImageMOVETO)
			break;
		case 6:
			menutype="EQLOCHIER"
			addMenuItem("selectvalue", menuFunctionSELECTVALUE, menuCaptionSELECTVALUE, menuImageSELECTVALUE)
			addMenuItem("drilldown", menuFunctionDRILLDOWN, menuCaptionDRILLDOWN, menuImageDRILLDOWN)
			addMenuItem("assetcat", menuFunctionASSETCAT, menuCaptionASSETCAT, menuImageASSETCAT)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("wopm", menuFunctionWOPM, menuCaptionWOPM, menuImageWOPM)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			addMenuItem("moveto", menuFunctionMOVETO, menuCaptionMOVETO, menuImageMOVETO)
			break;
		case 7:
			menutype = "HELP"
			menuFunction = 'javascript:openHelp(helpURL + "/maximo.htm", "toolbar=1,location=0,directories=0,status=0,menubar=0,scrollbars=1,resizable=1")'
			menuCaption = help_maximo
			addMenuItem("maximohelp", menuFunction, menuCaption, "")

			if (appDir != "startcenters")
			{
				menuFunction = 'openHelp("' + helpURL + '/' + appDir +'/' + appDir +'.htm", "toolbar=1,location=0,directories=0,status=0,menubar=0,scrollbars=1,resizable=1")'
				menuCaption = help_app
				addMenuItem("apphelp", menuFunction, menuCaption, "")
				addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			}

			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			menuFunction = 'javascript:openHelp("http://www.mro.com", "width=1010,height=768,menubar=1,resizable=1,scrollable=1,status=1,toolbar=1,top=0,left=0,location=1")'
			addMenuItem("MRO", menuFunction, "MRO Software", "")
			menuFunction = 'javascript:openHelp("http://support.mro.com", "width=1010,height=768,menubar=1,resizable=1,scrollable=1,status=1,toolbar=1,top=0,left=0,location=1")'
			addMenuItem("MROSupport", menuFunction, "MRO Software Product Support", "")
			menuFunction = 'javascript:openHelp("http://ocs.mro.com", "width=1010,height=768,menubar=1,resizable=1,scrollable=1,status=1,toolbar=1,top=0,left=0,location=1")'
			addMenuItem("MROOCS", menuFunction, "Online Commerce Services", "")
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			menuFunction = 'javascript:showPopupWindow("../../common/system/helpabout.jsp", "About Maximo", "")'
			menuCaption = help_about
			addMenuItem("helpabout", menuFunction, menuCaption, "")
			break;
		case 8:
			menutype = "ECAT"
			addMenuItem("assetcat", menuFunctionASSETCAT_Ecat, "Local Inventory", menuImageASSETCAT)
			addMenuItem("", menuFunctionMENUSEP, menuCaptionMENUSEP, "")
			eCatalogs = new Array()
			eCatalogs = EcatalogList.split(",")
			for(i=0;i<eCatalogs.length;i++)
			{
				addMenuItem("eCat"+i, menuFunctionECAT1 + eCatalogs[i] + menuFunctionECAT2, eCatalogs[i], "")
			}
		 	break;
	}

}

function populateCustom(custItems)
{
	for(i=0;i<custItems.length;i++)
	{
		itemName = custItems[i];
		addMenuItem(itemName, eval("menuFunction"+itemName), eval("menuCaption"+itemName), eval("menuImage"+itemName))
	}
}

function addMenuItem(menuid, func, text, image)
{
	menuIDs[menuentries] = menuid
	menuFunctions[menuentries] = func
	menuCaptions[menuentries] = text
	menuImages[menuentries] = image
	menuentries++
	menulength++
}

function showAppMenu(moduleName)
{
	var pageX = MouseX - event.offsetX
 	var pageY = MouseY - event.offsetY

	topval = document.getElementById("gotoMenu").offsetTop + event.srcElement.offsetTop
	leftval = document.getElementById("gotoMenu").offsetLeft + 3

 	showstartcenterMenu(moduleName, leftval, topval, 1)
}


function buildStartCenterMenus()
{

	modules = new Array
	apps    = new Array
	modules = moduleList.split(",")
	var itemId
	var itemSubid
	cls = "StartMenu"

	for(menu=0; menu<modules.length; menu++)
	{
		appdesc = 	eval("module" + menu + "AppDesc").split(",")
		appnames = eval("module" + menu + "AppNames").split(",")
		DB.writeln("<div ID='" + modules[menu] + "_StartMenu' class='"+cls+"' style='position:absolute; visibility:hidden ; top:-1000; width:"+SSMenuWidth+";' >")
	    for(app=0; app<appnames.length; app++)
		{
	 		itemId = modules[menu] + "_StartMenu" + app

			if (document.iconsForm == null)
			{
				link = "document.location = \"" +  document.location.pathname + "?actions=newapp&appname=" + appnames[app].toLowerCase() + "\""
			}
			else
			{
			   	link=" document.iconsForm.actions.value=\"newapp\"; document.iconsForm.appname.value=\"" + appnames[app].toLowerCase()+ "\"; document.iconsForm.submit();"
			}

			bordertop = ""

			DB.writeln("   	<DIV id='" + itemId + "' class=\""+cls+ "_inner\" onfocus='this.className=\""+cls+"_inner_on\"' onmouseover='this.focus()' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.blur()'  style='width:" + (SSMenuWidth-4) + ";"+bordertop+" top:"+ ((SSmenuItemHeight * app) + 1) +"; height:"+ SSmenuItemHeight +"' onclick='"+ link +"'  onkeydown='event.returnValue=false; menukeystroke();' >")
			DB.writeln("   	   	<SPAN class=\""+cls+ "\">" + appdesc[app] + "</SPAN>")
			DB.writeln(" 	</DIV>")

	 		SSttlMenuHeight = SSttlMenuHeight + SSmenuItemHeight
		}
		DB.writeln("</div>")
		setStartLayer(modules[menu])
		SS_menuLayer.style.height = SSttlMenuHeight + 1
		fixMenuDisplay(SS_menuLayer)
	}
	SSactivemenu=''
}



function buildHardCodedStartCenterMenus()
{

	modules = new Array
	modules = hardCodedMenuNames
	var itemId
	var itemSubid
	cls = "StartMenu"


	for(menu=0; menu<hardCodedMenuNames.length; menu++)
	{

		appdesc = 	eval("hardModule" + menu + "menuCaptions").split(",")
		appnames = eval("hardModule" + menu + "menuLinks").split(",")


		DB.writeln("<div ID='" + modules[menu] + "_StartMenu' class='"+cls+"' style='position:absolute; top:-1000; width:"+SSMenuWidth+";  ' >")
	    for(app=0; app<appdesc.length; app++)
		{
	 		itemId = modules[menu] + "_StartMenu" + app

			link = "javascript: document.location = \""+appnames[app]+"\""
			bordertop = ""
			DB.writeln("   	<DIV id='" + itemId + "' class=\""+cls+ "_inner\" onfocus='this.className=\""+cls+"_inner_on\"' onmouseover='this.focus()' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.blur()'  style='left:1; width:" + (SSMenuWidth-4) + ";"+bordertop+" top:"+ ((SSmenuItemHeight * app) + 1) +"; height:"+ SSmenuItemHeight +"' onclick='"+ link +"'  onkeydown='event.returnValue=false; menukeystroke();' >")
			DB.writeln("   	   	<SPAN class=\""+cls+ "\">" + appdesc[app] + "</SPAN>")
			DB.writeln(" 	</DIV>")

	 		SSttlMenuHeight = SSttlMenuHeight + SSmenuItemHeight
		}
		DB.writeln("</div>")
		setStartLayer(modules[menu])
		SS_menuLayer.style.height = SSttlMenuHeight + 1
	}
	SSactivemenu=''
}


function buildGotoMenu()
{
	menutype="gotoMenu"
	cls="gotoMenu"
	ttlMenuHeight = 0
	StartCenter=false
	if(actualRequestURI.toLowerCase().indexOf("startcenter")>=0){
		StartCenter=true
	}

	DB.writeln("<div ID='" + menutype + "' class='" + cls + "' style='top:-1000; visibility:hidden; width:"+ menuwidth +";  ' >")

		//Check and add Start Center menu item
		if(!StartCenter){
			menucaption = StartCentermenuCaption
			thishref = " showAppMenu(\"" + "\")"
			thishref1 = " document.location = \"" + actualRequestURI + "?actions=newapp&appname=startcenter\""
			addNonAppMenuItem(menucaption, thishref, thishref1, !StartCenter)
		}

		//Add Reports menu item
		menucaption = ReportsMenuCaption
		if(StartCenter)
		{
			thishref = " showAppMenu(\"" + "\")"
			thishref1 = " window.location = \"../reports/reportlaunch.jsp\""		
		}
		else
		{
			thishref = " showAppMenu(\"" + "\")"
			thishref1 = " document.location = \"" + actualRequestURI + "?actions=runreports\""
		}
		addNonAppMenuItem(menucaption, thishref, thishref1, StartCenter)

		for(i = 0;i<gotoModules.length; i++){
			menucaption = gotoModuleDescs[i]
			thishref = " showAppMenu(\"" + gotoModules[i].toUpperCase() + "\")"
			thishref1 = thishref
			addAppMenuItem(menucaption, thishref, thishref1, i)
		}

	DB.writeln("</div>")

	setLayer(menutype)
}

function addAppMenuItem(menucaption, thishref, thishref1, i){
	menutype="gotoMenu"
	cls="gotoMenu"
	ttlMenuHeight = 0

	itemId = menutype + "_dm" + appmenulength
	itemImgid = itemId + "img"
	appmenulength += 1

	submenuclick = ""
	submenuover= " " + thishref1 + "; "

	if(i==0){
		bordertop = " border-top:1px solid #808080; "
		ttlMenuHeight += (menuItemHeight + 2)
	}
	else{
		bordertop = ""
		ttlMenuHeight += menuItemHeight
	}
	itemTop = (menuItemHeight * (i+1)) + 1

	document.writeln("   	<DIV id='" + itemId + "' class=\""+cls+ "_inner\" onfocus='this.className=\""+cls+"_inner_on\" ;" + submenuover + " " + itemId + "_arrow_wht.style.visibility=\"visible\";' onmouseover='this.focus()' onblur='this.className=\""+cls+"_inner\" ; " + itemId + "_arrow_wht.style.visibility=\"hidden\";' onmouseout='this.blur()' style='cursor:hand; width:" + (menuwidth-3) + ";"+bordertop+" top:0;left:0;visibility:visible; height:"+ menuItemHeight +"' onclick='"+submenuclick+"' onkeydown='event.returnValue=false; menukeystroke();' >")

		if(gotoimages == "true"){
			if(gotoModuleImages[i]!="NONE"){
				document.writeln("   		<img class=\""+cls+ "\" src=\"../../images/" + gotoModuleImages[i] + "\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus()' >" )
			}
			else{
				document.writeln("   		<img class=\""+cls+ "\" src=\"../../images/img_menu_blank.gif\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus()' >" )
			}
		}
		document.writeln("   	   	<SPAN class=\""+cls+ "\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus()' >" + menucaption + "</SPAN>")
		document.writeln("   		<img id='" + itemId + "_arrow' src=\"../../images/menuarrow.gif\" style='position:absolute; top: 8; left:"+(menuwidth - 10)+" ;'  onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus()' >" )
		document.writeln("   		<img id='" + itemId + "_arrow_wht' src=\"../../images/menuarrow_wht.gif\" style='position:absolute; visibility: hidden; top: 8; left:"+(menuwidth - 10)+" ; '  onmouseover='javascript: event.cancelBubble=true;  this.parentElement.focus()'  >" )

	document.writeln(" 		</DIV>");
}

function addNonAppMenuItem(menucaption, thishref, thishref1){
	menutype="gotoMenu"
	cls="gotoMenu"
	ttlMenuHeight = 0

	itemId = menutype + "_dm" + appmenulength
	itemImgid = itemId + "img"
	appmenulength += 1

	submenuclick = "  " + thishref1 + "; "
	submenuover=" " + thishref + "; "

	itemTop = 1

	document.writeln("   	<DIV id='" + itemId + "' class=\""+cls+ "_inner\" onfocus='this.className=\""+cls+"_inner_on\" ;" + submenuover + "' onmouseover='this.focus()' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.blur()' style='width:" + (menuwidth-3) + ";"+bordertop+" top:0; left:0; visibility:visible; height:"+ menuItemHeight +"' onclick='"+submenuclick+"' onkeydown='event.returnValue=false; menukeystroke();' >")
	document.writeln("   	   	<SPAN class=\""+cls+ "\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus()' >" + menucaption + "</SPAN>")
	document.writeln(" 		</DIV>");
}


function buildMenus()
{
	var itemId
	var itemSubid
	var cls

	for(menus=0; menus<menusToBeBuilt; menus++)
	{
		ttlMenuHeight = 0
		setmenuDefinition(menus)
		tmpmenuwidth = menuwidth
		if(menutype == "HELP")
		{
			cls="gotoMenu"
		}
		else
		{
			cls="DetailMenu"
			tmpmenuwidth = menuwidth - 50
		}

		nextone = false
		seps = 0
		document.writeln("<DIV class=\"" + cls + "\" ID='" + menutype + "_DetailMenu' style='top:-10000; width:"+tmpmenuwidth+"; height:0;  ' >");
	    for(var i=0; i<menulength; i++)
		{

			itemId = ""
	 		itemId = menutype + "_dm" + i
			if(menuCaptions[i] == "-") //Handle HRs
		 	{
				nextone = true
				seps += 1
			}
		 	else
			{
				divid = "id = '" + menutype + menuIDs[i] + "'"
				spanid = "id = '" + menutype + menuIDs[i] + "span'"

				if(nextone==true)
				{
					document.writeln("   	<DIV "+divid+" class=\"" + cls + "_inner\" onfocus='this.className=\""+cls+"_inner_on\"' onmouseover='this.className=\""+cls+"_inner_on\"' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.className=\""+cls+"_inner\"; this.blur()' style='border-top:1px solid #808080; width:" + (tmpmenuwidth-3) + "; left:0; height:"+ menuItemHeight +"' onclick='DBmenu = 2; hideDetailMenu();" + menuFunctions[i] + "; event.cancelBubble=true;' onkeydown='menukeystroke();event.cancelBubble=true;'>")
			  		ttlMenuHeight += (menuItemHeight + 2)
				}
				else
				{

					document.writeln("   	<DIV "+divid+" class=\"" + cls + "_inner\" onfocus='this.className=\""+cls+"_inner_on\"' onmouseover='this.className=\""+cls+"_inner_on\"' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.className=\""+cls+"_inner\"; this.blur()' style='width:" + (tmpmenuwidth-3) + "; left:0; height:"+ menuItemHeight +"' onclick='DBmenu = 2; hideDetailMenu();" + menuFunctions[i] + "; event.cancelBubble=true;'  onkeydown='menukeystroke();event.cancelBubble=true;'>")
			  		ttlMenuHeight += menuItemHeight
				}

				if(detailimages == "true")
				{
					if(menuImages[i] != null && menuImages[i] != '' && menuImages[i] != 'NONE' )
						document.writeln("   		<img src='../../images/"+ menuImages[i] +"' onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus();'>")
					else
						document.writeln("   		<img src=\"../../images/img_menu_blank.gif\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus();'>")

				}
				document.writeln("   	   	<SPAN "+spanid+" class=\"" + cls + "\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.className=\""+cls+"_inner_on\"' >" + menuCaptions[i] + "</SPAN>")
				document.writeln(" 		</DIV>");
				nextone = false
			}
		}
		document.writeln("</DIV>");
		setLayer(menutype)

	}
}




function fixMenuDisplay(menuLayer)
{
	if(menuLayer.id=="dropMenu")
		OP=dropOpacity
	else
		OP=menuOpacity


	menuitems = menuLayer.children

	if(menuitems)
	{
		first = menuitems.item(0)
		if(first)
		{
			first.style.border="none"
		}
	}

	menuLayer.style.filter = "alpha(opacity="+OP+")"

}


function setStartLayer(type) //Which menu are we using?
{
 	type = type + "_StartMenu"
	SSactivemenu = type

	SS_menuLayer = DB.getElementById(type)

	if(SS_menuLayer)
		SSactivemenulength = SS_menuLayer.children.length

}

function setLayer(type) //Which menu are we using?
{
	if(type != "gotoMenu")
		type = type + "_DetailMenu"
	DB_menuLayer = DB.getElementById(type)
}



function showstartcenterMenu(type, left, top, adjust)
{
 	typeA = type + "_StartMenu"

 	if(SSactivemenu == typeA)
		return

	if(event.srcElement.id.indexOf("gotoMenu") == -1)
	{
		DBmenu = 2
		hideDetailMenu()
	}

	type = type.toUpperCase()

	hideStartMenu()

	SSmenu = SSmenu + 1

	SSMenuVisible = true

	setStartLayer(type)

	if(!SS_menuLayer)
		return


	if(SS_menuLayer.children[0].innerText=="" && SS_menuLayer.children.length==1 )
		return


	SS_menuLayer.style.width=SSMenuWidth


	gotowidth = document.getElementById("gotoMenu").style.posWidth


	if(adjust != null)
	{
		newleft = left + gotowidth
		left = newleft - 5
	}

	SS_menuLayer.style.height = (SSactivemenulength * SSmenuItemHeight) + 4

	SSmenuHeight = (SSactivemenulength * SSmenuItemHeight) + 4

	SS_menuLayer.style.top = parseInt(top) + 1
	SS_menuLayer.style.left = left

	wdth = SS_menuLayer.style.posWidth

	ss_children = SS_menuLayer.children

	fixMenuDisplay(SS_menuLayer)


	for(i=0; i < ss_children.length; i++)
	{
		ss_children[i].style.visibility="visible"
	}

	SS_menuLayer.style.visibility="visible"

	if(event.srcElement.id.indexOf("gotoMenu") == -1)
		SS_menuLayer.firstChild.focus()

}

//Used for dynamic menu items
function hidemenuitem(obj)
{
	if(obj)
	{
	    obj.style.visibility = "hidden"
		obj.style.position = "absolute"

		objChildren = obj.children
		for(i=0; i < objChildren.length; i++)
 		{
 			objChildren[i].style.visibility="hidden"
 		}
		activemenulength--
	}
}

function showmenuitem(obj, text, textobj)
{

	if(obj)
	{
		obj.style.position = "relative"
		obj.style.visibility = "visible"

		objChildren = obj.children
		for(i=0; i < objChildren.length; i++)
 		{
 			objChildren[i].style.visibility="visible"
 		}

		if(text)
		{
			if(textobj)
				textobj.innerText = text
			else
				obj.innerText = text
		}
	}
}

function dynamicItems(DB_menuLayer, type)
{

	// hide|show 'Go to' menuItem
	if(DB_menuLayer.all(type + "hyperlink"))
	{
		if(currentAppLink=="NONE" || currentAppLink=="null" || currentAppLink=="")
		{
		   	hidemenuitem(DB_menuLayer.all(type + "hyperlink"))
		}
		else
		{
			showmenuitem(DB_menuLayer.all(type + "hyperlink"), menuCaptionHYPERLINK + " " + currentAppDesc, DB_menuLayer.all(type + "hyperlinkspan"))
		}

	}

	if(DB_menuLayer.all(type + "hyperlink1"))
	{
		if(currentAppLink1=="NONE" || currentAppLink1=="null" || currentAppLink1=="")
		{
		   	hidemenuitem(DB_menuLayer.all(type + "hyperlink1"))
		}
		else
		{
			showmenuitem(DB_menuLayer.all(type + "hyperlink1"), menuCaptionHYPERLINK + " " + currentAppDesc1, DB_menuLayer.all(type + "hyperlink1span"))
		}

	}


	if(currentKeyValue==null || currentKeyValue=="" || ALquery == "true")
	{
		for(k=0; k < hideempty.length; k++)
		{
			obj = DB_menuLayer.all(type + hideempty[k])
			if(obj!=null)
				hidemenuitem(obj)
		}
	}
	else
	{


		showmenuitem(DB_menuLayer.all(type + "moveto"), menuCaptionMOVETO + " " + currentKeyValue, DB_menuLayer.all(type + "movetospan"))
		for(k=0; k < hideempty.length; k++)
		{
			showmenuitem(DB_menuLayer.all(type + hideempty[k]))
		}

	}

	firstChild = DB_menuLayer.children[1]
	// hide|show 'Select value' menuItem
	if(currentLookup=="NONE")
	{
		hidemenuitem(DB_menuLayer.all(type + "selectvalue"))
	}
	else
	{
	    showmenuitem(DB_menuLayer.all(type + "selectvalue"))
	}


	if(ALdefaultData=="true")
	{
		hidemenuitem(DB_menuLayer.all(type + "drilldown"))
	}
	else
	{
		showmenuitem(DB_menuLayer.all(type + "drilldown"))
	}

	DBchildren = DB_menuLayer.children
	for(i=0; i<DBchildren.length;i++)
	{
		child = DBchildren[i]
		if(child.style.visibility="visible")
		{
			child.style.border="0px solid"
			break;
		}

	}

}


//END Used for dynamic menu items


function buildCustom(items)
{
	var itemId
	var itemSubid
	var cls

	setmenuDefinition(0)
	ttlMenuHeight = 0
	custlength = items.length
	tmpmenuwidth = menuwidth
	cls="DetailMenu"
	tmpmenuwidth = menuwidth - 50
	nextone = false
	seps = 0
	innerString = ""
	activemenulength=0
	populateCustom(items)

	for(i=0; i<custlength; i++)
	{
		itemId = ""
 		itemId = menutype + "_dm" + i
		if(menuCaptions[i] == "-") //Handle HRs
	 	{
			nextone = true
			seps += 1
		}
	 	else
		{
		   	activemenulength++
			divid = "id = '" + menutype + menuIDs[i] + "'"
			spanid = "id = '" + menutype + menuIDs[i] + "span'"
			if(nextone==true)
			{
				innerString+="   	<DIV "+divid+" class=\"" + cls + "_inner\" onfocus='this.className=\""+cls+"_inner_on\"' onmouseover='this.className=\""+cls+"_inner_on\"' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.className=\""+cls+"_inner\"; this.blur()' style='border-top:1px solid #808080; width:" + (tmpmenuwidth-3) + "; left:0; height:"+ menuItemHeight +"' onclick='DBmenu = 2; hideDetailMenu();" + menuFunctions[i] + "; event.cancelBubble=true;' onkeydown='menukeystroke();event.cancelBubble=true;'>"
		  		ttlMenuHeight += (menuItemHeight + 2)
			}
			else
			{
				innerString+="   	<DIV "+divid+" class=\"" + cls + "_inner\" onfocus='this.className=\""+cls+"_inner_on\"' onmouseover='this.className=\""+cls+"_inner_on\"' onblur='this.className=\""+cls+"_inner\"' onmouseout='this.className=\""+cls+"_inner\"; this.blur()' style='width:" + (tmpmenuwidth-3) + "; left:0; height:"+ menuItemHeight +"' onclick='DBmenu = 2; hideDetailMenu();" + menuFunctions[i] + "; event.cancelBubble=true;'  onkeydown='menukeystroke();event.cancelBubble=true;'>"
		  		ttlMenuHeight += menuItemHeight
			}

			if(detailimages == "true")
			{
				if(menuImages[i] != null && menuImages[i] != '' && menuImages[i] != 'NONE' )
					innerString+="   		<img src='../../images/"+ menuImages[i] +"' onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus();'>"
				else
					innerString+="   		<img src=\"../../images/img_menu_blank.gif\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.focus();'>"

			}
			innerString+="   	   	<SPAN "+spanid+" class=\"" + cls + "\" onmouseover='javascript: event.cancelBubble=true; this.parentElement.className=\""+cls+"_inner_on\"' >" + menuCaptions[i] + "</SPAN>"
			innerString+=" 		</DIV>"
			nextone = false

		}

	}

	customMenuDiv = document.getElementById("CUSTOM_DetailMenu")
	customMenuDiv.innerHTML=""
	customMenuDiv.innerHTML=innerString
	setLayer(menutype)
}

function showButtonMenu(type, ALmboattribute,ALquery, ALMboSetID)
{
	showDetailMenu(type,'','','','','','','',ALmboattribute,ALquery,ALMboSetID)
}


function showDetailMenu(type, applink, applink1, appdesc, appdesc1, lookup, request, DDLine, ALmboattribute, ALquery, ALMboSetID, ALdefaultData, ALmoveToResultSet, ALmoveToAttribute, ALmoveFromAttribute, ALmovetoqbe, ALappLinkQuery, linkedAppKeyField, linkedAppReturnField)
{

	this.ALmoveToResultSet = ALmoveToResultSet
	this.ALmoveToAttribute = ALmoveToAttribute
	this.ALmoveFromAttribute = ALmoveFromAttribute
	this.ALmboattribute = ALmboattribute
	this.ALquery = ALquery
	this.ALMboSetID = ALMboSetID
	this.ALmovetoqbe = ALmovetoqbe
	this.ALappLinkQuery=ALappLinkQuery
	this.ALlinkedAppKeyField=linkedAppKeyField
	this.ALlinkedAppReturnField=linkedAppReturnField
	this.ALdefaultData = ALdefaultData

	var custType = null
    if(type.toUpperCase().indexOf("CUSTOM:")==0 || type.toUpperCase().indexOf("QUICKLINK:")==0)
	{
		cutOff = type.indexOf(":")
		customItemsStr = type.substr(cutOff+1, type.length)
		custType = type.toUpperCase().substr(0,cutOff)
		customItems = new Array()
		customItems = customItemsStr.split(",")

		if(custType=="CUSTOM")
		{
			type="CUSTOM"
			buildCustom(customItems)
		}
	}

	if(type!='gotoMenu')
	{
		type = type.toUpperCase()
	}
	else
	{
		if(activemenu == 'gotoMenu')
		{
			DBmenu=2
			hideDetailMenu()
			return
		}
		gotoMenuActive = true
	}


	if(!DBmenu)
		DBmenu=1

	DBmenu = DBmenu + 1


	hideDetailMenu()


	hideStartMenu()

	DBMenuVisible = true
	activemenu = type


	if(event && event.srcElement.id!=null)
		DetailButtonOwnerId = event.srcElement.id.substr(0,event.srcElement.id.indexOf("_"))
	else
		DetailButtonOwnerId = ""


	if(DetailButtonOwnerId != 'GOTO' && DetailButtonOwnerId != '')
	{
		currentAppLink = applink
	 	currentAppLink1 = applink1
		currentLookup = lookup

		currentAppDesc = appdesc
		currentAppDesc1 = appdesc1

		currentRequest = request
		currentDDLine = DDLine
	}


	var owner = null
	if(DetailButtonOwnerId!=null && DB.all(DetailButtonOwnerId)!=null)
	{
		owner = DB.getElementById(DetailButtonOwnerId)
		if(owner==null)
		{
			owner = DB.all(DetailButtonOwnerId)
		}
		currentKeyValue = owner.value
	}

	if(currentKeyValue!=null && currentKeyValue.indexOf("=") == 0)
		currentKeyValue = currentKeyValue.substr(1)


	//Need to return in case menutype="QUICKLINK"
	if( (custType!=null) && (custType=="QUICKLINK") )
	{
		eval(eval("menuFunction"+customItems[0]))
		return;
	}


	setLayer(type)

	currentmenuwidth = menuwidth
	//activemenulength should not include separators

	switch(type)
	{
		case "NORMAL":
			activemenulength = 2	   //basemenuitems = 2
			break;
		case "EQLOC":
			activemenulength = 5
			break;
		case "ITEM":
			activemenulength = 4
			break;
		case "ITEMHIER":
			activemenulength = 4
			break;
		case "HIER":
			activemenulength = 2
			break;
		case "EQLOCHIER":
			activemenulength = 5
			break;
		case "gotoMenu":
			DB_menuLayer.style.width=menuwidth
			activemenulength = appmenulength
			break;
		case "HELP":
			if (appDir != "startcenters")
				activemenulength = 5
			else
				activemenulength = 4
			break;
		case "ECAT":
			DB_menuLayer.style.width= event.srcElement.scrollWidth - 4
			currentmenuwidth= event.srcElement.scrollWidth - 4
			break;
		case "ASSET":
			activemenulength = 1
			break;
	}

	var pageX = MouseX - event.offsetX
 	var pageY = MouseY - event.offsetY

	menuheight = DB_menuLayer.style.posHeight

	wdth = DB_menuLayer.style.posWidth

	//Show children 2 levels deep
	DBchildren = DB_menuLayer.children
	for(i=0; i < DBchildren.length; i++)
	{
		DBchildren[i].style.visibility="visible"
		for(j=0; j < DBchildren[i].children.length; j++)
		{
			childid = DB_menuLayer.children[i].children[j].id
			if(childid.indexOf("_arrow_wht")<0)
			{
			   	DB_menuLayer.children[i].children[j].style.visibility="visible"
			}
			DB_menuLayer.children[i].style.width=currentmenuwidth
		}
	}



	dynamicItems(DB_menuLayer, type)

	if(type == "gotoMenu")
		DB_menuLayer.style.height = ((activemenulength) * menuItemHeight) + 4
	else
	  	DB_menuLayer.style.height = ((activemenulength) * menuItemHeight) + 4

	menuheight = DB_menuLayer.style.posHeight


	swidth = parseInt(DB.body.clientWidth)
	sheight = parseInt(DB.body.clientHeight)


	hrequired = parseInt(swidth) - parseInt(menuwidth)
	vrequired = parseInt(sheight) - parseInt(menuheight)

	if(pageX >= hrequired)
	{
		menu_width = DB_menuLayer.style.posWidth
  		pageX = (pageX - menu_width) + 5
 	}

	if(pageY >= vrequired)
	{
		pageY = (pageY - menuheight) + 25
	}

	pageY = pageY + document.body.scrollTop
	pageX = pageX + document.body.scrollLeft

	fixMenuDisplay(DB_menuLayer)

	//Position of menu when shown
	if(DB_menuLayer.id == 'gotoMenu')
	{
		DB_menuLayer.style.top = 18

		if(document.location.href.indexOf("startcenter")>-1)
			DB_menuLayer.style.left = 650
		else
			DB_menuLayer.style.left = 650
	}
	else if(DB_menuLayer.id == "HELP_DetailMenu")
	{
		DB_menuLayer.style.top = 20
		DB_menuLayer.style.left = pageX + 35
		DB_menuLayer.style.height = ((activemenulength) * menuItemHeight) + 4
		for(m=0; m < DB_menuLayer.children.length; m++)
		{
			showmenuitem(DB_menuLayer.children[m])
		}
	}
	else if(DB_menuLayer.id == "ECAT_DetailMenu")
	{
		DB_menuLayer.style.top = pageY + 1 + event.srcElement.scrollHeight
		DB_menuLayer.style.left = pageX - 4
	}
	else
	{
		DB_menuLayer.style.top = pageY
		DB_menuLayer.style.left = pageX
	}

    var lefter = event.offsetX+10;
    var topper = event.offsetY+10;

	hght = DB_menuLayer.style.posHeight

	DB_menuLayer.left = 100 //lefter
	DB_menuLayer.top = 100 //topper

	DB_owner = event.srcElement.id
	DB_owner = DB_owner.substr(0, DB_owner.length - 7)


	if(type == 'gotoMenu')
	{
		gotoMenuActive=1
	}

	event.cancelBubble=true

	DB_menuLayer.style.visibility="visible"

	for(i=0; i < DB_menuLayer.children.length; i++)
	{
		if(DB_menuLayer.children[i].style.visibility == "visible")
		{
			DB_menuLayer.children[i].focus();
			break
		}
	}
}



function hideStartMenu(id)
{

  if(!id)
  	id=""




  if(SSactivemenu && (SSactivemenu == id || SSactivemenu == ""))
  	return


  if(event && event.srcElement.id == "gotoMenu")
  	return


 if(SSmenu && SSmenu >= 1)
 {
	if(SSactivemenu != "")
		SSmenutoHide = DB.getElementById(SSactivemenu)

	if(SSmenutoHide == null)
		SSmenutoHide = SS_menuLayer


	if(!SSmenutoHide)
		return

	for(i=0; i < SSmenutoHide.children.length; i++)
	{
		SSmenutoHide.children[i].style.visibility="hidden"
	}

	hide = DB.all(SSactivemenu)

	SSmenutoHide.style.visibility = "hidden"

	SSmenu= 0
	SSMenuVisible = false
	SSactivemenu = ""
  }
}


function hideDetailMenu(id)
{

  hideDropDown()

  if((activemenu == id) && DBmenu <= 2)
  {
	  DBmenu = 1
      return
  }

  if(DBmenu >= 1 && activemenu != null)
  {
 	if(activemenu != 'gotoMenu')
 	{
 		hide = DB.all(activemenu + "_Detailmenu")
 	}
 	else
 	{
 		hide = DB.all(activemenu)
		gotoMenuActive == false
 	}
 	if(hide!=null)
 	{
 		for(i=0; i < hide.children.length; i++)
 		{
 			hide.children[i].style.visibility="hidden"

	 	 		for(j=0; j < hide.children[i].children.length; j++)
	 			{
					childid = hide.children[i].children[j].id
	 				if(childid.indexOf("_arrow_wht")<0)
		 				hide.children[i].children[j].style.visibility="hidden"
	 			}
		}
 		hide.style.visibility = "hidden"
 	}

	DBmenu= 0
	DBMenuVisible = false
	activemenu = ""
  }

	if(id != null && id.indexOf("gotoMenu") >= 0)
		gotoMenuActive=0

}





//BEGIN menu action functions

function selectValue()
{
	DBmenu=3
	hideDetailMenu()
	showWait()
	document.location = currentRequest
}


function loadDrillDown()
{
	hideDetailMenu()
	showWait()
	// Always go to the locations tab as it is the main one,
	//  it will determine if it needs to switch to EQ

	loc = "../../common/drilldown/locationsdrilldown.jsp?init=true&fromfield=" + currentLookup +"&mboattribute=" + ALmboattribute + "&queryfield=" + ALquery + "&mbosetid=" + ALMboSetID + "&fieldName="+DetailButtonOwnerId+"&defaultdata="+ALdefaultData
	document.location = loc
}

function loadAssetCat(ecat)
{
	hideDetailMenu()
	ecat = "&ecat=" + ecat
	showWait()
	fieldType = ALmboattribute.substr(ALmboattribute.indexOf(".") + 1)

	document.location="../../common/assetcatalog/assetcatalog.jsp?findcat=All&tabletab=cattab&mboattribute=" + ALmboattribute + "&queryfield=" + ALquery + "&fieldtype=" + fieldType + "&msbid=" + ALMboSetID + "&fieldName="+DetailButtonOwnerId + ecat
}


function gotoAppLink(linkOne)
{
	hideDetailMenu()
	showWait()
	applinkKey = ""

	if(ALquery!="true")
		applinkKey = currentKeyValue

	APPLINKAPP = currentAppLink.toUpperCase()
	if(linkOne)
		APPLINKAPP = currentAppLink1.toUpperCase()

	linkedAppKeyField = ""
	linkedAppReturnField=""
	appLinkQuery = ""



	if(ALappLinkQuery!= null && ALappLinkQuery != "")
		appLinkQuery = "&applinkquery=" + ALappLinkQuery

	if(ALlinkedAppKeyField!= null && ALlinkedAppKeyField != "")
		linkedAppKeyField = "&linkedappkeyfield=" + ALlinkedAppKeyField

	if(ALlinkedAppReturnField!= null && ALlinkedAppReturnField != "")
		linkedAppReturnField = "&linkedappreturnfield=" + ALlinkedAppReturnField

 	gotoLine = "actions=handleapplink&gotoapp=" + APPLINKAPP + "&gotoappfield=" + DetailButtonOwnerId + "&gotoappform=" + document.getElementById(DetailButtonOwnerId).form.name + "&fromApp=" + CurrentPage + "&mboattribute=" + ALmboattribute + "&queryfield=" + ALquery + "&msbid=" + ALMboSetID + appLinkQuery + linkedAppKeyField + linkedAppReturnField
 	gotoLine = "?" + gotoLine

	document.location = actualRequestURI + gotoLine
}

function itemAvail()
{
	hideDetailMenu()
	showWait()
	document.location="../../common/itemavail/viewitemavailability.jsp?mbosetid=" + ALMboSetID + "&mboattribute=" + ALmboattribute
}

function viewWOPMs()
{
	hideDetailMenu()
	showWait()
	document.location="../../common/wopms/viewwoandpms.jsp?init=true&mbosetid=" + ALMboSetID + "&key=" + currentLookup + "&mboattribute=" + ALmboattribute
}

function moveto()
{
	hideDetailMenu()
	if(currentKeyValue != null && currentKeyValue != "")
	{
		showWait()
		document.location= actualRequestURI + "?actions=moveToNewHierarchyLevel&mboattribute=" + ALmboattribute + "&msbid=" + ALMboSetID + "&movetoresultset=" + ALmoveToResultSet + "&movetoattribute=" + ALmoveToAttribute + "&movefromattribute=" + ALmoveFromAttribute + "&movetoqbe=" + ALmovetoqbe
	}
}

function openHelp(url, properties, modal)
{
	DBmenu = 3
	hideDetailMenu("HELP")
	noWait()

	if(modal!=true)
	{
		window.open(url,"", properties)
	}
	else
	{
		window.showModalDialog(url, "", properties)
	}

	return false
}


function loadECatalog(val)
{
	hideDetailMenu()
	document.getElementById("cataloginput").value = val
	document.getElementById("cataloglist").submit()
}


//END menu action functions

//BEGIN - Page processing functions

function processClick()
{

	if(event.srcElement.id.indexOf("_Detail") < 0 && event.srcElement.id.indexOf("_GOTO") < 0)
	{
		if( event.srcElement.id.indexOf("module") == -1)
		{
			DBmenu = DBmenu + 1
		}
	}


	if(event.srcElement != null)
	{
		if(event.srcElement.id.indexOf("gotoMenu") == -1)
		{
			hideStartMenu()
	  		hideDetailMenu()
		}

		if(event.srcElement.tagName!="CENTER" && event.srcElement.tagName!="A" && event.srcElement.tagName!="IMG" && event.srcElement.tagName!="SELECT" && event.srcElement.tagName!="INPUT" && DetailButtonOwnerId != null && DetailButtonOwnerId != "")
		{
			old = document.getElementById(DetailButtonOwnerId)
			if(canFieldHaveFocus(old))
				old.focus()
		}
	}

}




function keynext(srcEl, parentEl, top)
{
	if(top)
		srcEl = parentEl.firstChild
	else
		srcEl = srcEl.nextSibling

	while(srcEl && srcEl.style.visibility == "hidden")
	{
		srcEl = srcEl.nextSibling
	}

	if(srcEl)
		srcEl.focus()
	else
		 keynext(srcEl, parentEl, '1')
}

function keyback(srcEl, parentEl, bottom)
{

	if(bottom)
		srcEl = parentEl.lastChild
	else
		srcEl = srcEl.previousSibling


	while(srcEl && srcEl.style.visibility == "hidden")
	{
		srcEl = srcEl.previousSibling
	}


	if(srcEl)
		srcEl.focus()
	else
		 keyback(srcEl, parentEl, '1')
}


function menukeystroke()
{
	srcEl = event.srcElement
	parentEl = srcEl.parentNode

	key = event.keyCode
	hideit = 0

	switch(key)
	{
		case 38: //up
			keyback(srcEl, parentEl)
			break;
		case 40: //down
			keynext(srcEl, parentEl)
			break;
		case 39: //right
			if(srcEl.id.indexOf("gotoMenu") >= 0)
			{
				document.all(SSactivemenu).firstChild.focus()
				gotoSelected = srcEl.id
			}
			break;
		case 27: //escape
		case 37: //left
			if((srcEl.id.indexOf("_StartMenu") >= 0 && gotoMenuActive == false) || srcEl.id.indexOf("gotoMenu") >= 0 || srcEl.id.indexOf("DetailMenu"))
			{
				hideit=1
				if(srcEl.id.indexOf("_StartMenu")==-1)
					hideit=2
			}

			if(srcEl.id.indexOf("_StartMenu") >= 0)
			{
				var gotoEl = document.all(gotoSelected)
				if(gotoEl)
				{
					if(gotoEl.style.visibility=="visible")
						gotoEl.focus()
				}
			}
			gotoSelected=""
			break;
		case 13:
		case 32: //spacebar or enter

			if(srcEl.id.indexOf("gotoMenu") < 0 || parentEl.firstChild.id == srcEl.id )
			{
				srcEl.click()
				break;
			}

			if(parentEl.id.indexOf("_DetailMenu") >= 0)
			{
				srcEl.click()
				break;
			}
			break;
	}

	event.cancelBubble=true

	if(hideit > 0)
	{
		DBmenu = 1

		hideStartMenu()
		if(hideit==2)
		{
			hideDetailMenu()
			if(DetailButtonOwnerId != null && DetailButtonOwnerId != "")
			{
				old = document.getElementById(DetailButtonOwnerId)
				if(canFieldHaveFocus(old))
					old.focus()
			}
		}
	}
	event.returnValue=false
   return false
}

// BEGIN dropmenu functions


var iEL = ""
var dEL = ""
var dropMenuItems = 0
var dropMenu = document.getElementById("dropMenu")
var dropSubmit = false

function hideDropDown()
{
	if(!dropMenu.getAttribute("open"))
		return

	dropMenu.style.display="none"

	DMchildren = dropMenu.children

	if(DMchildren)
	{
		for(i=0;i<DMchildren.length;i++)
		{
			DMchildren[i].removeNode(true)
		}
	}
	dropMenu.innerHTML=""
	dropMenu.setAttribute("open", false)

	var focusElement = document.getElementById(dropMenu.visibleElementId)

	if(focusElement)
	{
		focusElement.select()
	}
}

//Checks for contents of an array, starting at a location passed as a param
function bIsArrEmpty(arr, startAt)
{
    for(i=startAt; i<arr.length; i++){
        if( (arr[i]!=""))
        {
            return false;
        }
    }
    return true;
}

//check to see if a value is null, empty or undefined
function undef(p){
    var bUndef = false;
    switch(typeof(p)){
        case "undefined": bUndef = true; break;
        case "null": bUndef = true; break;
        case "object": if(p==null) bUndef = true; break;
        case "number": if(null==p) bUndef = true;break;
        case "string":
            if(""==p) bUndef = true;
            if("null"==p) bUndef = true;
            if("undefined"==p) bUndef = true;
            break;
    }
    return bUndef;
}

var textItem = ""
var temptextItems = new Array

function showDropDown(sourceElementId, textVar, valueVar, visibleItems, submitParam, bound, imageVar, type)
{
	var droptype=type
    bShowImages = true;
    if(undef(imageVar))
    {
        bShowImages = false;
    }

	if(dropMenu.getAttribute("open"))
	{
		hideDropDown()
		return
	}


	DBmenu=3
	hideDetailMenu()
	hideStartMenu()



	if(!bound)
		bound=false

	if(!submitParam)
		submitParam=""

	if(!visibleItems)
		visibleItems=10

    if(bShowImages)
    {
        imageItems = new Array
    }
	textItems = new Array
	valueItem = new Array

	inputImage = document.getElementById(sourceElementId+"IMG")

	if(textVar.length==0 || valueVar.length==0)
	{
		return
	}

        if(bShowImages)
        {
            imageItems=imageVar.split("_|_")
            if(bIsArrEmpty(imageItems, 1))
            {
                bShowImages = false;
            }
        }
	textItems=textVar.split("_|_")
	valueItems=valueVar.split("_|_")
	temptextItems = textItems
	inputElement = document.getElementById(sourceElementId)
	inputDisplay = document.getElementById(sourceElementId+"display")

	inputElementValue=inputElement.value
	dropMenu.setAttribute("visibleElementId", sourceElementId+"display")

	dropMenuItemHeight = 16
    dropMenuItemImageWidth = 16;
	dropMenuItemImageHeight = 16;

	//must build menu items here!

	for(i=0;i<textItems.length;i++)
	{
		if(inputElementValue!=valueItems[i])
		{
			HTMLclass="dropitemdiv"

            if(bShowImages)
            {
                imageItem = imageItems[i]
            }
			textItem = textItems[i]
			if(textItem.indexOf("{-}")==0)
			{
				HTMLclass="dropitemdivsep"
				textItem=textItem.substr(3)
			}

			temptextItems[i]=textItem

			if(submitParam=='true')
				submitIt = 'dropSubmit=true; hideDropDown(); iEL.form.submit();'
			else
			{
				if(submitParam=='false')
					submitIt = 'hideDropDown();'
				else
					submitIt = submitParam
			}


			if(bound)
				setval = "setValue(iEL, 5, -1, 1);"
			else
				setval = ""

			newItemDiv = document.createElement("<div class=\""+HTMLclass+"\" style=\"height:"+dropMenuItemHeight+"\" onmouseover=\"this.children[0].focus()\"></div>")

			if(submitParam==submitIt)
			{
				newItemSpan = document.createElement("<span style=\"height:"+dropMenuItemHeight+"\" id=\"menuItem" + i +"\" class=\"dropmenuItem\" onkeydown=\"return dropDownKey();\"  onclick=\"showWait(); iEL.value='"+valueItems[i]+"'; dEL.value=temptextItems["+i+"];"+setval+" document.location.search='"+submitParam+"=true'\" onmouseover=\"this.focus()\" onmouseout=\"this.blur()\" onblur=\"this.className='dropmenuItem';event.cancelBubble=true;\" onfocus=\"iEL = document.getElementById(this.inputElementId); dEL = document.getElementById(this.inputDisplayId); this.className='dropmenuItemOver';event.cancelBubble=true;\"></span>");
			}
			else
			{
				newItemSpan = document.createElement("<span style=\"height:"+dropMenuItemHeight+"\" id=\"menuItem" + i +"\" class=\"dropmenuItem\" onkeydown=\"return dropDownKey();\"  onclick=\"iEL.value='"+valueItems[i]+"'; dEL.value=temptextItems["+i+"]; dEL.title=dEL.value;"+setval+ submitIt +" return false;\" onmouseover=\"this.focus()\" onmouseout=\"this.blur()\" onblur=\"this.className='dropmenuItem';event.cancelBubble=true;\" onfocus=\"iEL = document.getElementById(this.inputElementId); dEL = document.getElementById(this.inputDisplayId); this.className='dropmenuItemOver';event.cancelBubble=true;\"></span>");
			}

			newItemDiv.insertAdjacentElement('beforeEnd',newItemSpan)

			dropMenu.insertAdjacentElement('beforeEnd',newItemDiv)

            if(bShowImages)
            {
                if(imageItem=="")
                {
                    newItemSpan.innerHTML="&nbsp;<img class='actionDropDownMenuitem' src='../../images/blank_menu_image.gif'/>&nbsp;&nbsp;" + textItem
                }
                else
                {
                    newItemSpan.innerHTML="&nbsp;<img class='actionDropDownMenuitem' src='../../images/" + imageItem + "'/>&nbsp;&nbsp;" + textItem
                }
            }
            else
            {
				newItemSpan.innerText = " "+textItem
            }

			newItemSpan.setAttribute("listNumber", i)
			newItemSpan.setAttribute("inputElementId", sourceElementId)
			newItemSpan.setAttribute("inputDisplayId", sourceElementId+"display")

		}
	}

	pageX = event.clientX - event.offsetX + event.srcElement.clientWidth - 2
 	pageY = event.clientY - event.offsetY-2


	dropMenu.style.width=inputDisplay.clientWidth
	if(droptype=='status')
	{
		dropMenu.style.left=pageX-inputDisplay.clientWidth+2

		dropMenu.style.top=pageY+inputDisplay.clientHeight+2
	}
	else
	{
		dropMenu.style.left=pageX-inputDisplay.clientWidth
		dropMenu.style.top=pageY+inputDisplay.clientHeight
	}


	if(i<=visibleItems)
	{
		visibleItems=i-1
		dropMenu.style.overflow="visible"
	}
	else
	{
		dropMenu.style.overflow="auto"
	}

	dropMenu.style.height=(visibleItems*dropMenuItemHeight)+"px"
	fixMenuDisplay(dropMenu)
	dropMenu.style.display="block"
	dropMenu.setAttribute("open", true)
	if(dropMenu.children[0] && dropMenu.children[0].children[0])
		dropMenu.children[0].children[0].focus()


}

function dropDownKey()
{
	key = event.keyCode
	adjust=0

	switch (key)
	{
		case 13:
		case 32:
			event.srcElement.click()
			return false
			break
		case 27:
			hideDropDown()
			return false
			break
		case 38:
			adjust=-1
			break
		case 40:
			adjust=1
			break
	}


	var moveToItem = document.getElementById(('menuItem'+(parseInt(event.srcElement.listNumber)+parseInt(adjust))))
	var moveToNextItem = document.getElementById(('menuItem'+(parseInt(event.srcElement.listNumber)+parseInt(adjust*2))))

	if(moveToItem)
	{
		moveToItem.focus()
	}
	else if(moveToNextItem)
	{
		moveToNextItem.focus()
	}

	return false
}


// END dropmenu functions
function cb_mouseover(cbId)
{
	CBIMAGE = event.srcElement
	CBID = CBIMAGE.id.substr(0,CBIMAGE.id.length-6)
	CB = document.getElementById(CBID)

	if(!CB)
		return

	CB_RO = CB.getAttribute('RO')

	if(CB_RO==true)
		return

	if(CB.checked)
	{
		CBIMAGE.src='../../images/rollover_cb_checked.gif';
	}
	else
	{
		CBIMAGE.src='../../images/rollover_cb_unchecked.gif';
	}
}

function cb_mouseout()
{
	CBIMAGE = event.srcElement
	CBID = CBIMAGE.id.substr(0,CBIMAGE.id.length-6)
	CB = document.getElementById(CBID)


	if(!CB)
		return

	CB_RO = CB.getAttribute('RO')

	if(CB_RO==true)
		return

	if(CB.checked)
	{
		CBIMAGE.src='../../images/cb_checked.gif';
	}
	else
	{
		CBIMAGE.src='../../images/cb_unchecked.gif';
	}
}

function toggleCheckBox(el)
{

	if(event.propertyName!='checked')
		return

	cbInputField=event.srcElement

	cbImage=document.getElementById(cbInputField.id+"_image")
	if(!canFieldHaveFocus(cbInputField))
	{
		return
	}

	if(cbInputField.checked)
	{
		cbImage.src=CB_CHECKED_IMAGE
	}
	else
	{
		cbImage.src=CB_UNCHECKED_IMAGE
	}
}

























//******* popup implementation

var zindex = 75;
var showingPopup = false;
var debugPopup = false;

function Popup(c, f, t, l)
{
	this.container = c;
	this.frame = f
	this.top = t;
	this.left = l;
}

// there will be a popup stack so no methods should hardcode outer popup container name
// ** all popups will contain an inner iframe called popupFramePage
var popupObjects = new Array;

//** these methods are called outside of this file

function showPopupWindow(requestPage, title, buttons)
{
	top.showingPopup = true;

	// adds a new popup
	popupObj = createPopupObject(requestPage, title, buttons);
	popupFrame = getPopupFrame(popupObj.container);

	// set zIndex for popup object (so it's in front of wait cursor)
	showWaitForPopup();

	// set required src and style attributes
	if (requestPage.indexOf("?") > 0)
		requestPage = requestPage + "&popupPage=true"
	else
		requestPage = requestPage + "?popupPage=true"
	
	popupFrame.src = requestPage;
	popupObj.container.style.display = ((debugPopup==true) ? "block" : "none");

}

function hidePopupWindow()
{
	// remove popup object from document
	popupObj = getCurrentPopup();
	self.document.body.removeChild(popupObj.container);
	popPopup();

	// call refresh data on underlying popup if present, or on main window
	if (getPopupCount() > 0)
	{
		parentPopup = getPopupObj(getPopupCount() - 1);
		parentPopup.frame.refreshData();
	}
	else
	{
		refreshData();
	}

	// clear wait cursor
	hideWaitForPopup();

	showingPopup = false;
}

function displayPopup(title, ptop, pleft, pheight, pwidth)
{
	popupObj = getCurrentPopup();

	// set title
	var spans = popupObj.container.all.tags("span");
	if (spans.length > 0)
	{
		for (i = 0; i < spans.length; i ++)
		{
			if (spans[i].id == "popupTitle") {
				spans[i].innerHTML = title;
				break;
			}
		}
	}

	// resize
	resizePopup(pheight, pwidth);

	// position popup.  use last coordinates if it has already been moved
	if (popupObj.top < 0 && popupObj.left < 0)
	{
		// reposition horizontally centered, somewhat vertically above center
		scrHeight = window.screen.height;
		scrWidth = window.screen.width;

		// scroll offset makes sure popup still appears in middle of visible area if page is scrolled
		scrollOffset = window.document.body.scrollTop;

		popupObj.top = (scrHeight - pheight)/4 + scrollOffset;
		popupObj.left = (scrWidth - pwidth)/2;
	}
	popupObj.container.style.top = popupObj.top;
	popupObj.container.style.left = popupObj.left;

	// show
	popupObj.container.style.display="block";
}


//** these methods are "inner" methods

// gets called when dialog header close button is clicked
function clickPopupClose()
{
	popupObj = getCurrentPopup();

	// get and "click()" the appropriate close button if present
	// we will look for and click the cancel button.  if there is no cancel button we'll look
	// for a close button

	frameDoc = popupObj.frame.document;

	// try getting cancel button by id (any dialog should have this button)
	closebutton = frameDoc.getElementById("cancel_button_hidden")

	// try cancel
	if (closebutton == null)
		closebutton = frameDoc.getElementById("cancel");

	// try mainFormcancel_button
	if (closebutton == null)
		closebutton = frameDoc.getElementById("mainFormcancel_button_hidden");

	// try mainFormcancelstatus_button
	if (closebutton == null)
		closebutton = frameDoc.getElementById("mainFormcancelstatus_button_hidden");

	// try mainFormcsconfirmok_button_hidden
	if (closebutton == null)
		closebutton = frameDoc.getElementById("mainFormcsconfirmok_button_hidden");

	// try looping through and looking for inputs named XXXclose_button_hidden
	if (closebutton == null)
	{
		cbuttons = frameDoc.all.tags("input");

		for (i = 0; i < cbuttons.length; i ++)
		{
			buttonid = (cbuttons[i].id).toUpperCase();
			if (buttonid.indexOf("_BUTTON_HIDDEN") >= 0)
			{
				closebutton = cbuttons[i];
				break;
			}
		}
	}

	// see if we got it
	if (closebutton != null)
	{
		closebutton.click();
	}

}

// creates and returns a new popup object
function createPopupObject(requestPage, title, buttons)
{
	// create id for new popup
	var popupId = "popup_" + getPopupCount();
	var popupFrameId = "popupFrame_" + getPopupCount();

	titleBar = "<table width='100%' border='0' cellspacing='0' cellpadding='0' height='20'><tr><td width='10' class='dialogTitleBar'>&nbsp;</td><td class='dialogTitleText'><span id=popupTitle class='dialogTitleText'></span></td><td width='20' class='dialogTitleBar'><input style='border:1px solid #80A0C0;' type='image' id='redX' src='../../images/dialogclose.gif' border='0' accesskey='x' alt='Close Window' tabindex='1' ondeactivate='getCurrentPopup().frame.focus();' onclick='top.window.clickPopupClose();'> </td></tr></table>"

	top.window.document.body.insertAdjacentHTML("beforeEnd","<mro:iframez id='" + popupId + "' class='iframez' style='top:40; left:50; width:0; z-index:" + top.zindex + "; display:none'>"+titleBar+"<IFRAME class='iframepage' ID='"+popupFrameId+"' name='"+popupFrameId+"' FRAMEBORDER=0 SCROLLING=no style='position:absolute; top:21; left:-1; width:" + ((debugPopup==true) ? "800" : "1") + "; height:" + ((debugPopup==true) ? "600" : "1") + "; z-index:1' ondeactivate='getRedX().focus();'></IFRAME></mro:iframez>");

	// push popup reference onto popup stack (popup objects array)
	popup = new Popup(top.window.document.getElementById(popupId), top.window.frames(top.window.frames.length - 1), -1, -1);
	pushPopup(popup);

	// return added popup object
	return getCurrentPopup();
}

function resizePopup(pheight, pwidth)
{
	popupObj = getCurrentPopup();
	popupFrame = getPopupFrame(popupObj.container);

	// resize
	popupObj.container.style.width = pwidth;
	popupFrame.style.width = pwidth - 2;
	popupFrame.style.height = pheight;

}

function showWaitForPopup()
{
	// show wait
	top.showWait();

	// move zindex of wait ahead of previous popup (if there is one)
	popupCount = getPopupCount();
	if (popupCount > 1)
	{
		popupObj = getPopupObj(popupCount - 2);
		waitz = popupObj.container.style.zindex + 30;
		setWaitZIndex(waitz);
	}

	// set new popup to wait zindex + 30
	waitz = getWaitZIndex();
	popupObj = getCurrentPopup();
	popupObj.container.style.zindex = waitz + 30;
}

function hideWaitForPopup()
{
	// do this after removing the popup from document

	// clear wait cursor
	top.noWait();

	// if there is still an open popup, reset wait
	popupCount = getPopupCount();
	if (popupCount > 0)
	{
		showWaitForPopup();
	}
}

function getWaitZIndex()
{
	waitimg = document.getElementById("wait_image")
	return waitimg.style.zindex;
}

function setWaitZIndex(zIndex)
{
	waitimg = document.getElementById("wait_image")
	waitimg.style.zindex = zIndex;
}

// this method is called by the behavior to store the position of the current popup when it
// is moved.  this allows us to position the popup in the same place when it is redrawn.
function setCurrentPopupPosition(left, top)
{
	popup = getCurrentPopup();
	popup.left = left;
	popup.top = top;
}

// gets the current popup object (the topmost popup)
function getCurrentPopup()
{
	popup = top.popupObjects[top.popupObjects.length - 1];
	return popup;
}

function getPopupFrame(wnd)
{
	// every popup object should have one iframe in it
	var iframes = wnd.children.tags("iframe");
	return iframes[0];
}

// returns new size of objects array
function pushPopup(obj)
{
	return top.popupObjects.push(obj);
}

// removes last object
function popPopup()
{
	return top.popupObjects.pop();
}

function getPopupCount()
{
	return top.popupObjects.length;
}

function getPopupObj(index)
{
	return top.popupObjects[index];
}

function getRedX()
{
	var popupCount = getPopupCount();

	if (popupCount > 1)
		return redX[popupCount - 1];
	else
		return redX;
}


//END - Page processing functions


-->