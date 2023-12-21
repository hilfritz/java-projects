var isNav = (navigator.appName.indexOf("Netscape") != -1);
var isIE = (navigator.appName.indexOf("Microsoft") != -1);

var DATE = 0;
var INTEGER = 1;
var FLOAT = 2;
var UPPER = 3;
var YORN = 4;
var ALN = 5;



var APPLETSAME = null;
var APPLETCHANGED = null;
var APPLETTRUE = null;
var APPLETFALSE = null;

var APPLETEXECUTED = null;
var APPLETSYSTEM_EXCEPTION = null;
var APPLETAPPLICATION_EXCEPTION = null;
var APPLETUNKNOWN_EXCEPTION = null;
var APPLETLOGIN_FAILED = null;
var APPLETBLOCKED = null;
var APPLETWARNING = null;
var APPLETTIMEOUT = null;
var APPLETEXECUTED_NORETURN = null;
var APPLETRELOAD = null;


function getError(type, entry)
{
	if(type == "requiredBlank")
		return requiredBlank;

	var rtnText = eval(type);

	// replace _xyz_ with entry
	return rtnText.replace("_xyz_", entry);
}

var changedInput = null;
var activeInput = null;

function setValue(component, varType, row, nowait)
{
	if (component == null)
		return;

	var applet = getApplet();

	var jsComponentName = component.name;

	var newValue = component.value;

	var comparision = applet.compareWithCachedValue(jsComponentName, newValue);

	// if comparision is APPLETSAME, then nothing changed so return

	if(comparision == APPLETSAME)
	{
		stopFormSubmit = false;
		tabpressed = false;
		component.setAttribute("validated", true)
		return;
	}

	if(!nowait)
		showWait()

	switch (varType)
	{
		case 0://DATE:

			// Let the server validate the format for dates
			// because JavaScript does not do it properly
			// for different date formats.

			break;

		case 1://INTEGER:
			// Let the server validate because query fields can have < or > in them
			break;

		case 2://FLOAT:
			// Let the server validate because query fields can have < or > in them
			break;

		case 4://YORN:
			if(component.type.toLowerCase() == "checkbox")
			{
				cbImage=document.getElementById(component.id+"_image")
				if(component.checked)
				{
					cbImage.src=CB_CHECKED_IMAGE
					newValue = YES;
				}
				else
				{
					cbImage.src=CB_UNCHECKED_IMAGE
					newValue = NO;
				}
			}

		case 5://COMBOBOX:
			if(component.type.toLowerCase() == "select-one")
			{

				var index = component.selectedIndex;
				var selectedValue = "";
				if (index != -1)
					selectedValue = component.options[index].value;

				newValue = selectedValue;

			}
			break;
	}

	doingSetValue = true;

	var rtn = applet.setValue(jsComponentName, newValue, false, row);

	if (rtn == APPLETWARNING)
	{
		  if (confirm(applet.getExceptionString()))
		  {
			rtn = applet.setValue(jsComponentName, newValue, true, row);
		  }
	}

	if (rtn == APPLETTIMEOUT)
	{
		noWait();
		window.location = applet.getLoginPath();
		return;
	}

	if ( rtn == APPLETUNKNOWN_EXCEPTION )
	{
		noWait();
		return;
	}

	if(rtn != APPLETEXECUTED)
	{
		doingSetValue = false;
		tabpressed = false;
		if (rtn != APPLETWARNING)
		{
			var excString = applet.getExceptionString()
			if(excString!=null && excString!="")
				alert(excString);
		}


		if(component.type.toUpperCase() != "CHECKBOX" && component.type.toUpperCase() != "RADIO" && component.type.toUpperCase() != "SELECT-ONE" )
		{
			if(canFieldHaveFocus(component))
			{
				component.focus();
				component.select();
			}
		}
		stopFormSubmit = true;
	}
	else
	{
		var fieldNames = getFieldNames();
		changedInput = component;
		if (tableList && tableList != null)
		{
			rebuildTables();
		}

		updateFields(fieldNames);

		var setFocus = false;
		var x = 0
		var retMsg = null;

		while ( ( retMsg = applet.getWarningMsg(x) ) != null && retMsg != "" )
		{
			alert( retMsg );
			setFocus = true;
			x++;
		}

		if ( setFocus)
		{
			component.focus();
			component.select();
		}

		activeInput = null;
		changedInput = null;
		doingSetValue = false;
		tabpressed = false;
		stopFormSubmit = false;
		component.setAttribute("validated", true)
	}

	noWait()

}

function updateFields(componentNames)
{
	if (componentNames == null || componentNames.length == 0)
		return;

//	var time = new Date().getTime();
	names = componentNames.split(",");

	var applet = getApplet();

	for(var i = 0; i < names.length; i++)
	{
		var component = document.getElementById(names[i]);

		if (component == null)
			continue;

		var newValue = applet.getCachedValueFor(names[i])
		var readonly = applet.isFieldReadOnly(names[i])
		var required = (applet.isFieldRequired(names[i])  == APPLETTRUE ? "visible" : "hidden");
		var hasLD = applet.hasLongDesc(names[i])

		var compType;
		// is comptype an array??
		if( component != null && component.type == null)
		{
			compType = component[0].type;
		}
		else
		{
			compType = component.type;
		}

		if(compType.toUpperCase() == "CHECKBOX")
		{
			if( component != null && component.type == null)
			{
				for(j = 0; j < component.length; j++)
				{
					component[j].checked = (newValue == YES);
					inputImage=document.getElementById(component[j].id+"_image")

					if(component[j].checked)
					{
						inputImage.src=CB_CHECKED_IMAGE
					}

				}
			}
			else
			{
				component.checked = (newValue == YES);
				inputImage=document.getElementById(component.id+"_image")

				if(component.checked)
				{
					inputImage.src=CB_CHECKED_IMAGE
				}

			}
		}
		else if(compType.toUpperCase() == "RADIO")
		{
			if( component != null && component.type == null)
			{
				for(j = 0; j < component.length; j++)
				{
					component[j].checked = (newValue == component[j].value);
				}
			}
			else
			{
				component.checked = (newValue == component.value);
			}
		}
		else
		{
			component.value = newValue;
		}
		setReadOnly(component, null, readonly)
		setRequired(names[i], required)
		setLongDesc(names[i],hasLD)

	}

	if (activeInput != null && activeInput.type)
	{
		if(activeInput.type.toUpperCase() == "CHECKBOX" && activeInput.tagName.toUpperCase() == "SELECT")
		{
			if(!(activeInput.disabled))
			{
				activeInput.select()
			}
		}
		else
		{
			if(!(activeInput.readOnly))
			{
				activeInput.focus()
			}
		}
	}
}

var doingSetValue = false;

//Special handling for Dates (support for CTRL+ or CTRL- keys)
//When CTRL+ is pressed, if there is a date, increment the date (next day)
//                       else, put current date and time in the field
//When CTRL- is pressed, if there is a date, decrement the date (previous day)
//                       else, put current date and time in the field
function handleKeyDownForDates(component){
    var NUMERIC_PAD_KEY_CODE_PLUS = 107;
    var NUMERIC_PAD_KEY_CODE_MINEU = 109;
    var KEY_CODE_PLUS = 187;
    var KEY_CODE_MINUS = 189;
    var MILLISECONDS_IN_A_DAY = 24*60*60*1000;

    var dateString = "";
    var newDate = null;
    var bDateAndTime = true;

    var applet = getApplet();

    if(component.value!=""){
	if(String(component.value).search(":") == -1){
	    bDateAndTime = false;
        }
    }

    switch(event.keyCode){
        case KEY_CODE_PLUS:
        case NUMERIC_PAD_KEY_CODE_PLUS:
            dateString = applet.incrementDate(component.value);
            component.value = getMaximoSpecificDateFormat(dateString, bDateAndTime);
            break;
        case KEY_CODE_MINUS:
        case NUMERIC_PAD_KEY_CODE_MINEU:
            dateString = applet.decrementDate(component.value);
            component.value = getMaximoSpecificDateFormat(dateString, bDateAndTime);
            break;
        default: break;
    }
}


//Using the JScript date object and return date params as expected by MAXIMO
function getMaximoSpecificDateFormat(dateString, bDateAndTime){
	//For Date and Time only add the time
	if(!bDateAndTime)
	{
        if(dateString.indexOf(" ")!=-1)
        {
            dateString = dateString.substring(0, dateString.indexOf(" ")+1);
        }
	}
    return dateString;
}

//Add a leading Zero for a number which is less than 10. Used for displaying time
function padZeros(value){
    if(value <= 9){value = "0" + String(value) }
    return value;
}

function handleKeyDown(component, fldType)
{
	if(event.keyCode==9)
	{
		setValue(component, eval(fldType), -1);
		if(component.getAttribute("validated")!=true)
		{
			return false
		}
	}
	else
	{
		if(isFieldReadOnly(component))
		{
				return true
		}

	}

    //check to see if the text field is of type DATE (i.e. fldType=DATE)
    //Special handling for Dates (support for CTRL+ or CTRL- keys)
    if(event.ctrlKey)
    {
        if(component){
            var fldType = component.getAttribute("fldType")
            if(fldType=="DATE"){
                handleKeyDownForDates(component);
            }
        }
    }
}

function handleKeyPress(component)
{
	if(isFieldReadOnly(component))
		return true

	// key pressed in text field
	if(waitflag==1)
		return false

	var fieldName = component.name;

	var applet = getApplet();

	if(doingSetValue == true)
	{
		component.value = applet.getCachedValueFor(fieldName);
		return false;
	}
	else
	{
		// not doing setValue... so return based in ui level readonly

		readOnlyFieldsArray = getJspReadOnlyFieldNames().split(",");

		// see if the fieldName is in this array.... just do a linear search
		// as there shouldn't be too many of them
		for(i = 0; i < readOnlyFieldsArray.length; i++)
		{
			if (readOnlyFieldsArray[i] == null && readOnlyFieldsArray[i] != "" && readOnlyFieldsArray[i].toUpperCase() == temp.toUpperCase())
			{
				if(isNav)
					return false;

				// this is IE.. we have some weird behavior with the backspace key
				updateFields(fieldName);
				return false;
			}
		}

		// based on componentName, find out if the field is readonly
		if(applet.isFieldReadOnly(fieldName) == APPLETTRUE)
		{
			if(isNav)
				return false;

			// this is IE.. we have some weird behavior with the backspace key
			updateFields(fieldName);
			return false;
		}

		stopFormSubmit = false;
		return true;
	}
}

function getApplet()
{
	return document.linkApplet;
}

var lookupBtn = false;

function fieldInitRadioButton(fldName, fldType, maxValue )
{
	var component = document.getElementsByName(fldName);

	if (component)
	{
		if( component != null && component.type == null)
		{
			for(i = 0; i < component.length; i++)
			{
				component[i].onclick=function()
				{
					if (!isPageLoadedCompletely())
						return;
					setValue(this, eval(fldType), -1);
				}
				component[i].onkeypress=function()
				{
					if (!isPageLoadedCompletely())
						return;
					return handleKeyPress(this);
				}

				if(isIE)
				{
					component[i].onkeyup=function()
					{
						if (!isPageLoadedCompletely())
							return;
						return handleKeyPress(this);
					}
				}
			}
		}
		else
		{
			component.onclick=function()
			{
				if (!isPageLoadedCompletely())
					return;
				setValue(this, eval(fldType), -1);
			}

			component.onkeypress=function()
			{
				if (!isPageLoadedCompletely())
					return;
				return handleKeyPress(this);
			}

			if(isIE)
			{
				component.onkeyup=function()
				{
					if (!isPageLoadedCompletely())
						return;
					return handleKeyPress(this);
				}
			}
		}

		if( component != null && component.type == null)
		{
			for(i = 0; i < component.length; i++)
			{
				component[i].checked=(maxValue  == component[i].value);
			}
		}
		else
		{
			component.checked=(maxValue  == component.value);
		}
	}
}

function fieldInitText(fldName, fldType, maxLength, maxValue )
{
	var applet = getApplet();

	var component = document.getElementById(fldName);

	if (component)
	{
		//Set the fldType as attribute so that it can used by other script method
                //Ex: special handling for Dates
		component.setAttribute("fldType", fldType);

		component.ondeactivate=function()
		{
			if (!isPageLoadedCompletely())
			{
				return;
			}
			if(component.getAttribute("validated")!=true)
			{
				setValue(this, eval(fldType), -1);
			}

			clearFocusStyle();
		}

		component.onfocus=function()
		{
			if (!isPageLoadedCompletely())
				return;

			component.setAttribute("validated", false)
			DetailButtonOwnerId = component.id
			setFocusStyle();
		}

		component.onkeypress=function()
		{
			if (!isPageLoadedCompletely())
				return;
			return handleKeyPress(this);
		}

		if(isIE)
		{
			component.onkeyup=function()
			{
				if (!isPageLoadedCompletely())
					return;
				return handleKeyPress(this);
			}

			component.onkeydown=function()
			{
				if (!isPageLoadedCompletely())
					return;
				return handleKeyDown(this, fldType);
			}
		}

		if ( maxLength != -1 )
			component.maxLength=maxLength;

		component.value=maxValue;

		var applet = getApplet();
		applet.setStartValue(fldName, component.value);
	}

}

function fieldInitCheckBox(fldName, fldType, maxValue )
{
	var component = document.getElementById(fldName);

	if (component)
	{
		if( component != null && component.type == null)
		{
			for(i = 0; i < component.length; i++)
			{
				component[i].onclick=function()
				{
					if (!isPageLoadedCompletely())
						return;
					setValue(this, eval(fldType), -1);
				}
				component[i].onkeypress=function()
				{
					if (!isPageLoadedCompletely())
						return;
					return handleKeyPress(this);
				}

				if(isIE)
				{
					component[i].onkeyup=function()
					{
						if (!isPageLoadedCompletely())
							return;
						return handleKeyPress(this);
					}
				}
			}
		}
		else
		{
			component.onclick=function()
			{
				if (!isPageLoadedCompletely())
					return;
				setValue(this, eval(fldType), -1);
			}

			component.onkeypress=function()
			{
				if (!isPageLoadedCompletely())
					return;
				return handleKeyPress(this);
			}

			if(isIE)
			{
				component.onkeyup=function()
				{
					if (!isPageLoadedCompletely())
						return;
					return handleKeyPress(this);
				}
			}
		}

		if( component != null && component.type == null)
		{
			for(i = 0; i < component.length; i++)
			{
				component[i].checked=maxValue;
			}
		}
		else
		{
			component.checked=maxValue;
		}

		var applet = getApplet();
		if(component.checked)
		{
			applet.setStartValue(fldName, YES);
		}
		else
		{
			applet.setStartValue(fldName, NO);
		}

		inputImage=document.getElementById(component.id+"_image")

		if(component.checked)
		{
			inputImage.src=CB_CHECKED_IMAGE
		}

	}
}

function setReadOnly(input, fieldName, readonly)
{
	if (readonly == "null")
		return;

	if (input == null)
		input = document.getElementById(fieldName);
	if(input != null)
	{
		var classtxt = "readonly";

		if (input.parentNode && input.parentNode.id == '_MX')
		{
			if (input.parentNode.parentNode.parentNode.className == "currentdeleted")
			{
				classtxt = "tbldelreadonly";
			}
			else
			{
				classtxt = "tblreadonly";
			}
		}

		if (readonly == "TRUE")
		{
			if (input.className == classtxt + 'TRUE')
				return;

			if (input.type == "checkbox" || input.tagName == "SELECT" || input.type == "radio")
			{
				if (input.type == "checkbox")
				{
					input.className = classtxt + 'cbTRUE'
					input.setAttribute('RO', true)
					inputImage = document.getElementById(input.id+"_image")
					if(input.checked)
						inputImage.src=CB_RO_CHECKED_IMAGE
					else
						inputImage.src=CB_RO_UNCHECKED_IMAGE
				}
				else if (input.type == "radio")
					input.className = classtxt + 'rbTRUE'
				else
					input.className = classtxt + 'TRUE'

				if (changedInput != null && document.activeElement && document.activeElement == input)
				{
					//If after changing the value of a text input you click on a checkbox or radiobuttion
					//and that checkbox or radio button becomes disabled because of the change of the
					//change to the text input the browser freezes until it loses Windows focus.  This fixes that.
					changedInput.focus()
					changedInput.select()
					activeInput = changedInput;
					if (tabpressed)
						input.disabled = true

					var detail = document.getElementById(input.id+"_Detail");
					if(detail)
					{
						detail.className = detail.className + classtxt + 'TRUE'
					}

				}
				else
				{
					input.disabled = true
				}

				input.tabIndex = -1
			}
			else
			{
				input.className = classtxt + 'TRUE'
				input.disabled = false
				input.tabIndex = -1
				input.readOnly = true
			}
			input.style.cursor="default"
		}
		else
		{
			if (input.className == classtxt + 'FALSE' || input.className == classtxt + 'cbFALSE')
				return;

			if (input.type == "checkbox")
			{
				input.className = classtxt + 'cbFALSE'
				input.setAttribute('RO', false)
				inputImage = document.getElementById(input.id+"_image")
				if(input.checked)
					inputImage.src=CB_CHECKED_IMAGE
				else
					inputImage.src=CB_UNCHECKED_IMAGE
			}
			else if (input.type == "radio")
				input.className = classtxt + 'rbFALSE'
			else
				input.className = classtxt + 'FALSE'
			input.tabIndex = 0
			input.disabled = false
			input.readOnly = false
			input.style.cursor="auto"
		}

	}
}

function setRequired(field, hidden)
{
	var req = document.getElementById('__reqfld_' + field);
	if(req != null)
		req.style.visibility = hidden
}

function setLongDescImage(field)
{
	var field = document.getElementById(field);
	if(field != null)
		field.src = "../../images/img_longdescription_on.gif"
}

function initializeAppletConstants()
{
	var applet = getApplet();

	APPLETSAME = applet.getAppletFinal("SAME");
	APPLETCHANGED = applet.getAppletFinal("CHANGED");

	APPLETEXECUTED = applet.getAppletFinal("EXECUTED");
	APPLETSYSTEM_EXCEPTION = applet.getAppletFinal("SYSTEM_EXCEPTION");
	APPLETAPPLICATION_EXCEPTION = applet.getAppletFinal("APPLICATION_EXCEPTION");
	APPLETUNKNOWN_EXCEPTION = applet.getAppletFinal("UNKNOWN_EXCEPTION");
	APPLETLOGIN_FAILED = applet.getAppletFinal("LOGIN_FAILED");
	APPLETBLOCKED = applet.getAppletFinal("BLOCKED");
	APPLETWARNING = applet.getAppletFinal("WARNING");
	APPLETTIMEOUT = applet.getAppletFinal("TIMEOUT");
	APPLETTRUE = applet.getAppletString("TRUE");
	APPLETFALSE = applet.getAppletString("FALSE");
	APPLETDO_NOTHING = applet.getAppletFinal("DO_NOTHING");
	APPLETRELOAD  = applet.getAppletFinal("RELOAD");
}

function initializeFormOnLoad()
{
	initializeAppletConstants();
	if (getFieldNames() == null || getFieldNames().length == 0)
		return;

	var names = getFieldNames().split(",");

	var applet = getApplet();

	for ( i = 0; i < names.length; i++ )
	{
		applet.setFieldRequired(names[i], APPLETFALSE)
		setRequired(names[i], 'hidden')

		var component = document.getElementById(names[i]);

		if (component == null)
			continue;

		if(component.type != null && component.type == "checkbox" && !component.checked)
		{
			component.checked = (applet.getCachedValueFor(names[i]) == YES);
		}
	}

	names = getMboReadOnlyFieldNames().split(",");
	for ( i = 0; i < names.length; i++ )
	{
		applet.setFieldReadOnly(names[i], APPLETTRUE)
		setReadOnly(null, names[i], 'TRUE')
	}

	names = getJspReadOnlyFieldNames().split(",");

	for ( i = 0; i < names.length; i++ )
	{
		setReadOnly(null, names[i], 'TRUE')
	}

	names = getMboRequiredFieldNames().split(",");

	for ( i = 0; i < names.length; i++ )
	{
		applet.setFieldRequired(names[i], APPLETTRUE)
		setRequired(names[i], 'visible')
	}

	names = getJspRequiredFieldNames().split(",");

	for ( i = 0; i < names.length; i++ )
	{
		setRequired(names[i], 'visible')
	}

	names = getMboLongDescFieldNames().split(",");

	for ( i = 0; i < names.length; i++ )
	{
		setLongDescImage(names[i])
	}
}

var cursor;
var oldZIndex;


function moveovercolumn(column)
{
	column.alt = column.alt + event.srcElement.style.left.substr(0,event.srcElement.style.left.length-2)
}

function MouseDown(e)
{
	if(pageDesignMode.toLowerCase()=="false")
	{
		return
	}

	ob = event.srcElement

	if(pageDesignMode.toLowerCase().indexOf("drag")>-1)
	{
		cursor = ob.style.cursor
		ob.style.cursor = "hand"
		oldZIndex=event.srcElement.style.zIndex
		event.srcElement.style.zIndex=100
	}


	if(ob.id=="LABEL" || ob.tagName=="INPUT" || ob.tagName=="SELECT" || ob.id=="HELPDIV" || ob.type=="prompt")
	{
		window.status=ob.tagName + ": " + ob.id
		ob=null
		return false
	}

	X=event.offsetX;
	if	(event.srcElement.style.left)
		left = event.srcElement.style.left.substr(0,event.srcElement.style.left.length-2)
	else
		left = 0

	adjustX = event.clientX-left
	Y=event.offsetY;
	if(event.srcElement.style.top)
		tp = event.srcElement.style.top.substr(0,event.srcElement.style.top.length-2)
	else
		tp = 0
	adjustY = event.clientY-tp
	window.status=ob.tagName + ": " + ob.id
}

function MouseMove(e)
{

	if (ob)
	{
		handleMouseMoves()
		window.status=""
		if(event.ctrlKey==false)
		{
			moveObject(0, ob, (event.clientX-adjustX))
		}
		if(event.altKey==false && ob.tagName!="IMG")
		{
			moveObject(1, ob, (event.clientY-adjustY))
		}

		if(pageDesignMode.toLowerCase().indexOf("drag")>-1)
		{
			window.status = (event.clientX-adjustX) + ", " + (event.clientY-adjustY)
		}
		else
		{
			window.status = (event.clientX) + ", " + (event.clientY)
		}
		return false;
	}
}

function moveObject(param, obj, val)
{
	if(pageDesignMode.toLowerCase().indexOf("drag")>-1)
	{

		if(param==0) //left
		{
			obj.style.left = val
		}
		else //top
		{
			obj.style.top = val
		}
	}
}

function MouseUp()
{
	if(ob)
	{
		if(pageDesignMode.toLowerCase().indexOf("drag")>-1)
		{
			ob.style.cursor=cursor
			ob.style.zIndex = oldZIndex
		}
		ob = null
	}
}

function refreshData()
{
	var applet = getApplet();
	var rtn = applet.dynamicServletAction("action=refreshdata");
	if(rtn == APPLETEXECUTED)
	{
		var fieldNames = getFieldNames();
		if (tableList && tableList != null)
		{
			rebuildTables();
		}
		updateFields(fieldNames);
		doingSetValue = false;
		tabpressed = false;
		stopFormSubmit = false;
		var focusField = applet.getFocusField();
		if (focusField != null && focusField.length > 0)
		{
			var inputFocus = document.getElementById(focusField);
			if (inputFocus != null)
			{
				noWait();
				inputFocus.focus();
				return;
			}
		}

		var navMsg = applet.getNavBarMsg();
		if (navMsg != null && navMsg.length > 0)
		{
			var component = document.getElementById("navbarmsg");
			if (component != null)
				component.innerText = navMsg;
		}

	}
	else if (rtn == APPLETRELOAD)
	{
		window.location.reload(true);
	}
	else if (rtn == APPLETTIMEOUT)
	{
		noWait();
		window.location = applet.getLoginPath();
		return;
	}
	noWait()
}

function setLongDesc(fieldName, hasLongDesc)
{
	if (hasLongDesc == null || hasLongDesc.length == 0)
		return;

	var ldImage = document.getElementById("__s2__" + fieldName);
	if (ldImage != null)
	{
		ldImage.src = (hasLongDesc == "true" ?  "../../images/img_longdescription_on.gif" : "../../images/img_longdescription_off.gif")
	}

}

//Check to see if field is readonly!
function isFieldReadOnly(component)
{
	readOnlyFieldsArray = getJspReadOnlyFieldNames().split(",");

	var fieldId = component.id

	for(i = 0; i < readOnlyFieldsArray.length; i++)
	{
		if (readOnlyFieldsArray[i] == fieldId)
		{
			return true;
		}
	}

	var applet = getApplet();

	// based on componentName, find out if the field is readonly
	if(applet.isFieldReadOnly(fieldId) == APPLETTRUE)
	{
		return true;
	}

	return false;

}