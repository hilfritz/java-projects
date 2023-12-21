//********** wait.js
// File was created to fix an IIS problem loading pages in header.jsp

var isNav = (navigator.appName.indexOf("Netscape") != -1);
var isIE = (navigator.appName.indexOf("Microsoft") != -1);
var counter = 1;

waitmsg = document.getElementById("waitcursor")
waitmsg.style.top = "18"
waitmsg.style.left = "34"
waitimg = document.getElementById("wait_image")
var stopwait = null;
var waitflag = 0

// Flag used for stopping the form submit, when there is a problem
// with setValues.
// Ref: issue#003067
var stopFormSubmit = false;

// Code to make sure that the page is completely loaded.
var pageCompletelyLoaded = false;

var first = false;
var cookieString = '';
var Crumb = "";
var saveJSESSIONVal = "";
var saveMAINVal = "";

var delayedWait=false

// Reference to the table that has focus
var tableObject = null;

function isPageLoadedCompletely()
{
	return pageCompletelyLoaded;
}

function setPageLoadedCompletely()
{
	pageCompletelyLoaded = true;
}

ACTIONKEYS = new Array
ACTIONS = new Array
ob = null
var pageDesignMode="false"

if(waitimg!=null)
{
	waitimg.style.cursor="wait"
	waitimg.style.visibility = "visible"
	waitimg.style.height = document.body.clientHeight
	waitimg.style.width = document.body.clientWidth
	waitimg.style.zIndex = "30"
}


MouseX = 0
MouseY = 0

function handleMouseMoves(e)
{
	if ( isIE )
	{
		MouseX = event.clientX
		MouseY = event.clientY
	}

	if ( isNav )
	{
		MouseX = e.pageX
		MouseY = e.pageY
	}

	if ( waitinterval != -1 )
	{
		if(waitflag == 1)
			showWait()
	}
}

function cfgShowWait()
{
	if ( waitinterval != -1 )
	{

		if(delayedWait!=true)
			window.onbeforeunload = showWait

		document.onunload = showWait
		if ( waitinterval != 0 )
		{
			window.document.onstop = WaitOff
		}
	}
}

function dblClickWait()
{
	if(event.ctrlKey==true)
	{
		if(waitmsg!=null)
			waitmsg.style.visibility="hidden"

		if(waitimg!=null)
		{
			waitimg.style.cursor="wait"
			waitimg.style.visibility = "visible"
			waitimg.style.height = document.body.clientHeight
			waitimg.style.width = document.body.clientWidth
			waitimg.style.zIndex = "30"
		}
		noWait()
	}
}

function noWait()
{
	waitflag = 0
	hideWait()
	if(waitimage!=null)
	{
		waitimage.style.cursor = "default"
		waitimage.style.visibility = "hidden"
		waitimage.style.height = "1"
		waitimage.style.width = "1"
	}
	if(waitinterval && waitinterval != 0 && waitinterval != -1)
	{
		if(stopwait)
			window.clearInterval(stopwait)
	}
}

function WaitOff()
{
	stopwait = window.setInterval( "noWait()", waitinterval )
}



function showWait()
{
	waitflag = 1
	if(waitmsg!=null)
		waitmsg.style.visibility = "visible"
		var Cookies = null;

	Doc_scrollLeft = document.body.scrollLeft
	Doc_scrollTop = document.body.scrollTop

	if(Doc_scrollLeft > 0 || Doc_scrollTop > 0)
	{
		createCookie("scrollValues=", Doc_scrollLeft + "," + Doc_scrollTop)
		createCookie("actualURI=",actualRequestURI)
	}
	if(waitimage!=null)
	{
		waitimage.style.cursor="wait"
		waitimage.style.visibility = "visible"
		waitimage.style.height = parseInt(document.body.clientHeight)+document.body.scrollTop
		waitimage.style.width = parseInt(document.body.clientWidth)+document.body.scrollLeft
		waitimage.style.zIndex = "30"
	}
}

function createCookie(name, value)
{
	cookieString = ""
	Cookies = document.cookie.split("; ");
	document.cookie=name+"="+escape(value)

	for(i=0;i<Cookies.length;i++)
	{
		Crumb = Cookies[i].split("=");

		if(Crumb[0]=="JSESSIONID")
		{
			saveJSESSIONVal = Crumb[1]
		}

		cookieString=cookieString + ";" + Cookies[i]
	}

	if ( cookieString.indexOf( "JSESSIONID" ) == -1 )
	{
		path = '/';
		document.cookie="JSESSIONID="  + saveJSESSIONVal+"; path="+path
	}
}


document.onmousedown = clearNavMsg;

function clearNavMsg()
{
	if (document.all.navbarmsg != null)
		document.all.navbarmsg.innerText=' ';
}

function hideWait()
{
	if(waitmsg!=null)
		waitmsg.style.visibility = "hidden"
	if(waitimage!=null)
	{
		waitimage.style.cursor="default"
		waitimage.style.visibility = "hidden"
		waitimage.style.height = "1"
		waitimage.style.width = "1"
	}
}

function loadimages()
{
	if(document.readyState != "complete")
		return;

	for(i=0;i<document.images.length; i++)
	{
		im = document.images[i]

		if(im.readyState != "loaded" && im.readyState != "complete")
		{
			source = im.src
			im.src = source
		}
	}

	var inputs = document.body.getElementsByTagName("INPUT")

	for(i=0;i<inputs.length; i++)
	{
		if(inputs[i].type)
		{
			if(inputs[i].type == "image")
			{
				if(inputs[i].readyState == "uninitialized")
				{
					source = inputs[i].src
					inputs[i].src = source
				}
			}
		}
	}
}

function firstfieldLink()
{

	if(document.mainForm == null)
	{
		firstfield = document.getElementsByTagName("INPUT")[0];

		if(canFieldHaveFocus(firstfield))
			firstfield.focus()
	}
	else
	{
		var inputs = document.mainForm.getElementsByTagName("INPUT")

		for ( var i = 0; i < inputs.length; i++ )
		{
			firstfield = inputs[i];

			if(canFieldHaveFocus(firstfield))
			{
				firstfield.focus()
				return;
			}
		}
	}
}

function clickButtonTag(buttonid)
{
	hiddenid = buttonid + "_hidden";
 	document.getElementById(hiddenid).click();
}

function tableButtonClick(form, tableid)
{
 	form.tableActedOn.value = tableid;
}

document.onkeydown = processKey
document.onkeyup = accesskeys
document.body.onactivate = setTableRow;

var tabpressed = false
var curInputFocus = null;

function delayClick(involkedObject, eventObject)
{

	if (involkedObject == null)
		return false;

	if (eventObject != null && eventObject.type && eventObject.type == "text")
	{
		eventObject.blur();
		if (!stopFormSubmit)
		{
			window.setTimeout("document.getElementById('" + involkedObject.id+"').click()", 1);
		}
		else
		{
			doingTableAction = false;
		}
		stopFormSubmit = false;
		return true;
	}

	involkedObject.click();
	return true;
}

var doingTableAction = false;

function tableKeyAction()
{

	if (event.ctrlKey &&  tableObject != null)
	{
		var objectToClick = null;
		if ( event.keyCode == 40)
		{
			objectToClick = document.getElementById(tableObject + "nxtrowon");
			doselect = false;
		}
		else if (event.keyCode == 38 )
		{
			objectToClick = document.getElementById(tableObject + "prvrowon");
			doselect = false;
		}
		else if (event.keyCode == 190 )
		{
			objectToClick = document.getElementById(tableObject + "scrnxton");
		}
		else if (event.keyCode == 188 )
		{
			objectToClick = document.getElementById(tableObject + "scrprvon");
		}
		else if (event.keyCode == 90 )
		{
			objectToClick = document.getElementById(tableObject + "qfbutton");
		}
		else if (event.keyCode == 65 )
		{
			if (!doingTableAction)
			{
				showWait();
				doingTableAction = true;
				if(event.srcElement.tagName == "INPUT" && event.srcElement.type  && (event.srcElement.type == "text" || event.srcElement.type == "textarea"))
					event.srcElement.blur();
				event.cancelBubble = true;
				event.returnValue=false;
				window.setTimeout("addrow('" + tableObject + "', " + tableObject +"_curRow)", 1);
			}
			return true;
		}

		if (objectToClick != null && objectToClick.style.display != "none")
		{
			if (!doingTableAction)
			{
				doingTableAction = true;
				if(event.srcElement.tagName == "INPUT" && event.srcElement.id && (event.keyCode == 40 || event.keyCode == 38))
					curInputFocus = event.srcElement;

				delayClick(objectToClick, event.srcElement);
			}
			return true;
		}
		doselect = true;
	}
	return false;
}

function calendarKeyAction()
{
	if (event.ctrlKey)
	{
		// process ctrl up/down for year (and hit go button) and next/right for month

		var objectToClick = null;
		var monthList = document.getElementById("month");
		var monthSelection = 0;
		
		// if monthlist is null we're not on a calendar lookup
		if (monthList != null)
		{
			if ( event.keyCode == 40)
			{
				objectToClick = document.getElementById("decyear");
			}
			else if (event.keyCode == 38)
			{
				objectToClick = document.getElementById("incyear");
			}
			if ( event.keyCode == 37)
			{
				monthSelection = monthList.selectedIndex;
				monthSelection --;
				if (monthSelection < 0)
					monthSelection = monthList.length - 1;
				monthList.selectedIndex = monthSelection;
			}
			else if (event.keyCode == 39)
			{
				monthSelection = monthList.selectedIndex;
				monthSelection ++;
				if (monthSelection >= monthList.length)
					monthSelection = 0;
				monthList.selectedIndex = monthSelection;
			}

			if (objectToClick != null)
			{
				objectToClick.click();
				return true;
			}
		}
	}

	return false;
}

var fromProcessKey = false;
function processKey()
{
	if(pageCompletelyLoaded!=true || doingTableAction)
	{
		event.keyCode = 0;
		event.cancelBubble = true;
		event.returnValue=false;
		return
	}

	clearNavMsg();

	if(event.keyCode == 8 && !(event.srcElement.type &&
		((event.srcElement.type == "text" || event.srcElement.type == "pasword") && !(event.srcElement.readOnly || event.srcElement.disabled))))
	{
		event.keyCode = 0;
		return;
	}

	tabpressed = (event.keyCode == 9)
	shiftTab = (tabpressed && event.shiftKey)
	if(tabpressed)
	{
		return;
	}

	//CTRL+ENTER should invoke field list
	if(event.keyCode==13 && event.ctrlKey==true)
	{
		//get fields parent <p> and then click parent.children(2)
		//works with current field structure
	 	next = event.srcElement.parentElement.children(1)

		if(next)
		{
			event.srcElement.blur()
			next.click()
			event.keyCode = 0;
			event.cancelBubble = true;
			event.returnValue=false;
		}

	}

	if(DBMenuVisible == true)
	{
		return
	}

	if (calendarKeyAction(event))
	{
		event.keyCode = 0;
		event.cancelBubble = true;
		event.returnValue=false;
		return false
	}

	if (tableKeyAction(event))
	{
		event.keyCode = 0;
		event.cancelBubble = true;
		event.returnValue=false;
		return false
	}

	if(event.keyCode == 13)
	{
		if(event.srcElement.tagName == 'A' || (event.srcElement.type &&  (event.srcElement.type == 'image' || event.srcElement.type == 'textarea')))
			return;

		if(!event.srcElement.form)
		{
			if (tableObject != null)
			{
				var tableDiv = document.getElementById(tableObject + "_alldiv");
				if (tableDiv != null)
				{
					fromProcessKey = true;
					tableDiv.fireEvent("onkeydown", event);
					event.keyCode = 0;
					event.cancelBubble = true;
					event.returnValue=false;
					return;
				}
			}
			else
			{
				for (var i=0; i < document.forms.length; i++)
				{
					inp=document.getElementById(document.forms[i].name + "_default_hidden");
					if (inp != null)
						break;
				}

			}
		}
		else
		{
			inp=document.getElementById(event.srcElement.form.name + "_default_hidden")
		}
		if(inp==null)
		{
			//if there is no default on the current form use page_default if there is one
			inp=document.getElementById("page_default_hidden")
		}

		if (inp == null)
		{
			if (event.srcElement.tagName == "INPUT" && event.srcElement.type == "text")
			{
				event.srcElement.blur();
				window.setTimeout("document.getElementById('" + event.srcElement.id +"').focus()" , 1);
			}
			event.keyCode = 0;
			event.cancelBubble = true;
			event.returnValue=false;
		}
		else if (delayClick(inp, event.srcElement))
		{
			event.cancelBubble = true;
			event.returnValue=false;
		}
	}
}


function accesskeys()
{

	if(event.keyCode>=16 && event.keyCode <=18)
		return

	//check to see if an action key was pressed...

	var key, keyPressed = -1, RUNACTION = "";
	var SHIFT = true, CTRL = true, ALT = true;
	for(key in ACTIONKEYS)
	{
		actionKey = ACTIONKEYS[key].toUpperCase()

		lastplus = actionKey.lastIndexOf("+") + 1

		actionkeycode = actionKey.substr(lastplus)

		if(actionKey.charCodeAt(actionKey.length-1)==event.keyCode || actionkeycode == event.keyCode)
		{
			if(actionKey.length>4)
			{
				if(actionKey.search("CTRL") > -1 && event.ctrlKey == false)
				{
					CTRL = false;
				}
				if(actionKey.search("ALT") > -1 && event.altKey == false)
				{
					ALT = false;
				}
				if(actionKey.search("SHIFT") > -1 && event.shiftKey == false)
				{
					SHIFT = false;
				}
			}
			if(SHIFT == true && ALT == true && CTRL == true)
			{
				RUNACTION = ACTIONS[key]
			}
			break
		}
	}

	if(RUNACTION != "")
	{
		itemtoclick = document.getElementById(RUNACTION)
		if(itemtoclick)
		{
                        //Set value in the case when the value is entered but its not tabbed,
                        //   so that the Applet can pick up the value.
                        if(event.srcElement!=null && event.srcElement.type)
                        {
				var fldType = event.srcElement.getAttribute("fldType");
				if(fldType!=null)
				{
					setValue(event.srcElement, fldType, -1);
				}
                        }

			event.returnValue = false
			event.cancelBubble=true
			itemtoclick.click()
			return false
		}
	}
}

function setPageFocus(elementName)
{
	focusfields = document.getElementsByName(elementName)

	if (focusfields[0] != null &&  focusfields[0] != '' && focusfields[0].disabled==false)
	{
		focusfields[0].focus()
	}
	if (tableObject != null)
	{
		var theDetails = document.getElementById(tableObject + "_details");
		if (theDetails != null && theDetails.style.display != 'none' && theDetails.contains(focusfields[0]))
		{
			
			theDetails.scrollIntoView(false);
		}
	}
}

function scrollTWDetails(elementName)
{
	focusfields = document.getElementsByName(elementName)
	def = null

	if (focusfields[0] != null &&  focusfields[0] != '')
	{
		var focform = focusfields[0].form

		if(focform!=null && focform.name != null)
		{
			def = document.getElementById(focform.name + "_default")
		}

		if(def!=null && def!="undefined")
		{
			var parentObj = def.parentElement;
			while (parentObj != null && parentObj.style.display != "none")
			{
				parentObj = parentObj.parentElement;
			}
			if (parentObj != null && parentObj.style.display != "none")
			{
				def.focus()
			}
		}
	}
}

function showEsigLoginDialog(forwardPage,esigArray)
{
	var rtn = window.showModalDialog("../../common/system/esiglogindialog.jsp",esigArray,"dialogHeight:230px;dialogWidth:400px;edge:sunken;scroll:no;status:no;unadorned:yes");
	if ( rtn == 0 || rtn == -2)
	{
		if ( rtn == -2 )
			forwardPage = "../../common/system/login.jsp";

		if (getPopupCount() > 0)
		{
			popupObj = getCurrentPopup();
			popupFrame = getPopupFrame(popupObj.container);
			popupFrame.src = forwardPage;
		}
		else
		{
			window.top.document.location=forwardPage;
		}
	}
}

function setFocusOnFirstInputElement(parent)
{
	var focused = false
    if(parent==null)
	{
		parent = document.mainForm;
	}
    if (parent != null)
	{
		var inputfocus = parent.getElementsByTagName("INPUT")
		for(i=0;i<inputfocus.length; i++)
		{
			if(inputfocus[i].type)
			{
				if(canFieldHaveFocus(inputfocus[i]) && (inputfocus[i].type.toLowerCase() == "checkbox" || inputfocus[i].type.toLowerCase() == "text"))
				{
			        inputfocus[i].className=inputfocus[i].className+" hasfocus";
	                inputfocus[i].focus();
					inputfocus[i].select();
					break
				}
			}
		}
    }
}

function canFieldHaveFocus(focusField)
{
	
	if (focusField == null)
		return false;

	if (focusField.type.toLowerCase()=="image" || focusField.type.toLowerCase()=="hidden")
		return false;
	
	if (focusField.style.visibility == "hidden" || focusField.style.display == "none" || focusField.readOnly == true || focusField.disabled == true)
		return false;

	var obj = focusField.parentNode;
	while(obj != null && obj.style.display != "none" && obj.style.visibility != "hidden")
	{
		obj = obj.parentElement;
	}

	return (obj == null || obj.style.display != "none")
}

var doselect = true;

function setFocusStyle()
{
	// only set focus style if you can tab to the field (if readOnly doesn't always work)
	if (event.srcElement.tabIndex >= 0)
	{
        event.srcElement.className=event.srcElement.className+" hasfocus";
        if (doselect)
    	   	event.srcElement.select();
    }

}

function clearFocusStyle()
{
	// only set readonlyFALSE style if you can tab to the field (if readOnly doesn't always work)
	var classtxt = "readonly";

	if (event.srcElement.parentNode && event.srcElement.parentNode.id == '_MX')
		classtxt = "tblreadonly";

	if (event.srcElement.tabIndex >= 0)
		event.srcElement.className=classtxt + "FALSE";
	else
		event.srcElement.className=classtxt + "TRUE";
}
var tableRow = null;

function setTableRow()
{
	if(!pageCompletelyLoaded)
	{
		return;
	}
	if (tabpressed && tableRow != null)
	{
		doingTableAction = true;
		var index = tableRow.rowIndex;
		tableRow = null;
		window.setTimeout("delayHighlight(" + index + ");", 1);
		event.cancelBubble = true;
		event.returnValue=false;
		return;
	}
	else
	{
		tabpressed = false;
	}
}