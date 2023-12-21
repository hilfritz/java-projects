//********** wait.js 
// File was created to fix an IIS problem loading pages in header.jsp

var isNav = (navigator.appName.indexOf("Netscape") != -1);
var isIE = (navigator.appName.indexOf("Microsoft") != -1);
var counter = 1;

waitmsg = document.getElementById("waitcursor")
waitmsg.style.top = "6"
waitmsg.style.left = (document.body.clientWidth / 2) - (waitmsg.clientWidth / 2)
waitimg = document.getElementById("wait_image")

// Code to make sure that the page is completely loaded.
var pageCompletelyLoaded = false;

var first = false;
var cookieString = '';
var Crumb = "";
var saveJSESSIONVal = "";
var saveMAINVal = "";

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
	waitimg.style.visibility = "visible"
	waitimg.style.height = document.body.clientHeight
	waitimg.style.width = document.body.clientWidth
	waitimg.style.zIndex = "30"
}	

waitflag = 0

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
		waitimage.style.visibility = "hidden"
		waitimage.style.height = "1"
		waitimage.style.width = "1"
	}
	if(waitinterval && waitinterval != 0 && waitinterval != -1)
		window.clearInterval("stopwait")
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
	document.cookie=name+"="+value
	counter++
	Cookies = document.cookie.split("; ");

	for(i=0;i<Cookies.length;i++)
	{
		Crumb = Cookies[i].split("=");

		if(Crumb[0]=="JSESSIONID")
		{
			saveJSESSIONVal = Crumb[1]
		}

		if(Crumb[0]=="MAIN")
		{
			saveMAINVal = Crumb[1]
		}
		cookieString=cookieString + ";" + Cookies[i]
	}


	if(cookieString.indexOf("JSESSIONID")==-1 || cookieString.indexOf("MAIN")==-1)
	{
		document.cookie="JSESSIONID="  + saveJSESSIONVal
		document.cookie="MAIN="  + saveMAINVal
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
	}
	else
	{
		firstfield = document.mainForm.getElementsByTagName("INPUT")[0];
	}

	if(firstfield != null && firstfield.type != 'hidden' && canFieldHaveFocus(firstfield))
	{
		firstfield.focus()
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
		
var tabpressed = false
var invokedObj = null

function delayClick(involkedObject, eventObject)
{		
	
	if (involkedObject != null && eventObject.type && (eventObject.type == "text" || eventObject.type == "radio" || eventObject.type == "checkbox"))
	{
		var hidden = eval("document." + eventObject.form.name+"." + "inputwithfocus");
		if (hidden != null &&  hidden != '')
		{
			hidden.value = eventObject.name;
		}

		if(eventObject.type=='checkbox')
			return false;

		var applet = getApplet()
		if (applet != null && applet.isBound(eventObject.name))
		{
			invokedObj = involkedObject;
			eventObject.blur();
			return true;
		}
	}
	return false;
}

function tableKeyAction(theEvent)
{

	if (theEvent.ctrlKey &&  tableObject != null)
	{
		if ( theEvent.keyCode == 40)
		{
			var nxtrow = document.all(tableObject + "nxtrowon");
			if (nxtrow != null && nxtrow.style.display != "none")
				nxtrow.click();
			return true;
		}
		else if (theEvent.keyCode == 38 )	
		{
			var prvrow = document.all(tableObject + "prvrowon");
			if (prvrow != null && prvrow.style.display != "none")
				prvrow.click();
			return true;
		}			
	}
	return false;
}

function processKey()
{
	if(pageCompletelyLoaded!=true)
		return

	clearNavMsg();

	if(event.keyCode == 8 && !(event.srcElement.type && 
		((event.srcElement.type == "text" || event.srcElement.type == "pasword") && !(event.srcElement.readOnly || event.srcElement.disabled))))
	{
		event.keyCode = 0;
		return;
	}

	if(event.keyCode == 9)
		tabpressed = true
		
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
		}

	}


	accesskeys()


	if(DBMenuVisible == true)
	{
		return
	}
	
	if (tableKeyAction(event))
	{
		return false
	}

	if(event.srcElement.type)
		elementtype = event.srcElement.type;
	else
	{
		return true
	}


	if(event.keyCode == 13 && elementtype != 'image' && elementtype != 'textarea')
	{
		if(event.srcElement.tagName == "input" && event.srcElement.type == "image")
 		{
			event.srcElement.click() 
			return false
		}

		if(event.srcElement.form)
		{
			frmDefault = event.srcElement.form.name + "_default_hidden"

			var inp=document.getElementById(frmDefault)
			
			if(inp==null)
			{
				//if there is no default on the current form use page_default if there is one
				inp=document.getElementById("page_default_hidden")
			}

			if(inp != null && !delayClick(inp, event.srcElement))
			{
				inp.click()
			}
		}
		return false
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
	
	if (focusfields[0] != null &&  focusfields[0] != '')
	{
		focusfields[0].focus()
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
				def.focus()
		}	
	}
}



function showEsigLoginDialog(forwardPage,esigArray)
{
	var rtn = window.showModalDialog("../../common/system/esiglogindialog.jsp",esigArray,"dialogHeight:230px;dialogWidth:380px;edge:sunken;scroll:no;status:no;unadorned:yes");
	if ( rtn == 0 )
	{
		window.top.document.location=forwardPage;
	}
	else if ( rtn == -2 )
	{
		window.top.document.location="../../common/system/login.jsp";	
	}
}

function canFieldHaveFocus(focusField)
{
	if (focusField == null)
		return false;
	else if (focusField.style.visibility == "hidden" || focusField.style.display == "none")
		return false;

	var obj = focusField.parentNode;
	while(obj != null && obj.style.display != "none" && obj.style.visibility != "hidden")
	{
		obj = obj.parentElement;
	}
	
	return (obj == null || obj.style.display != "none")
}
