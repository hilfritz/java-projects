/**
 * 
 *
 * @author  Actuate Corporation
 * @version 1.0
 */

var url = null;
// This function does some error checking for the entered page range
function isValidPageRange(range)
{
	// strip off white spaces	
	var newRange = range.replace(/ /g, "");
	// need to add white spaces in front and behind to make it work -- don't know why
	newRange = " " + newRange + " ";
				
	// check for neg. numbers
	if( (newRange.search(/\D-\d/) != -1) || (newRange.search(/\d-\D/) != -1) )
	{
		g_pageRange = "";
	}
	else
	{
		g_pageRange = newRange.replace(/ /g, "");
	}
}

function selectAll()
{
	var allPages = "1-" + TotalPages;
	
	isValidPageRange(allPages);
	
	applyURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation" , "print") , "range" , allPages);
	
	applyURL = removeParams(applyURL, "page");
		
}

function selectCurrent()
{
	applyURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation" , "print") , "page" , currentPage);
	
	applyURL = removeParams(applyURL, "range");	
	document.forms[0].CustomRange.onkeypress=catchEnter;
	document.forms[1].CustomRange.onkeypress=catchEnter;
}

function selectRange(formNo)
{
	// If its Netscape on SunOS, then the onkeyup method is not called for the input page range text box.
	// Thus the hyperlink is never updated correctly. For Netscape on SunOS, the hyperlink around the apply button
	// is changed to be handled by a method - applyLinkClick().
	var platform = navigator.platform;
	g_saveAsForm = document.forms[formNo];
	if (ns4 && platform.indexOf("SunOS") != -1)
	{
		applyLinkClick(0 , formNo);	
		applyLinkClick(1 , formNo);
	}
	else
	{ 
		isValidPageRange(g_saveAsForm.CustomRange.value);
    	applyURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation" , "print") , "range" , g_pageRange);
    	
    	applyURL = removeParams(applyURL, "page");
	}
}

function changeRange(formNo)
{
	g_saveAsForm = document.forms[formNo];
	if( g_saveAsForm.elements[2].checked )
	{
		isValidPageRange(g_saveAsForm.CustomRange.value);
		
		applyURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation" , "print") , "range" , g_pageRange);
		
    	applyURL = removeParams(applyURL, "page");
	}
} 

function applyLinkClick(action, formNo)
{
	g_saveAsForm = document.forms[formNo];   
	if(g_saveAsForm.elements[0].checked)
	{
		selectAll();
	}
	else if(g_saveAsForm.elements[1].checked)
	{
		selectCurrent();
	}
	else if(g_saveAsForm.elements[2].checked)
	{
		selectRange(formNo);
	}
	isValidPageRange(g_saveAsForm.CustomRange.value);
	
	var bPDF = true;
	switch (action)
	{
		case 0:
			url = replaceDuplicateParams(replaceDuplicateParams(applyURL , "action" , "view") , "format" , "PDF");
			bPDF = false;
			break;
		case 1:
			url = replaceDuplicateParams(replaceDuplicateParams(applyURL , "action" , "save") , "format" , "PDF");
			bPDF = true;
			break;
		case 2:
			url = replaceDuplicateParams(replaceDuplicateParams(applyURL , "action" , "view") , "format" , "EXCELDisplay");
			bPDF = false;
			break;
		case 3:
			url = replaceDuplicateParams(replaceDuplicateParams(applyURL , "action" , "view") , "format" , "EXCELData");
			bPDF = false;
			break;
		default:
			return;
	}
	if (bPDF)
		document.location.replace(url);
	else
	{
		var current = (new Date()).getUTCMilliseconds();
		// this is done in order to give different names to each windows
		//else Excel plugin creates problem opening two files with same name at a time
		url += "&dummy=" + current;
		
		var winName = "__saveas" + current;
		openNewWindow(url, winName);
	}
}

function catchEnter(keypressed) 
{
	var key;
			        
    if (ns4) 
    {
		key=keypressed.which;
	}
	else 
	{
		key=getEventKeyCode(keypressed);
	}
					      
	// Check each key pressed for character code 13 (carriage return), AND
	// then SUBMIT the form for the user
	if (key==13) 
	{
		if( g_saveAsForm.elements[2].checked )
		{
			isValidPageRange(g_saveAsForm.CustomRange.value);
			if(g_saveAsForm.name == "frmSaveasEXL")
				newURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation" , "print") , "range" , g_pageRange) , "format" , "EXCELDisplay");
			else
				newURL = "../servlet/ViewPage" + replaceDuplicateParams(replaceDuplicateParams(replaceDuplicateParams(g_objectURL , "operation" , "print") , "range" , g_pageRange) , "format" , "PDF");
			newURL = removeParams(newURL, "page");
			g_saveAsForm.action = newURL;
			g_saveAsForm.submit();
		}
		else
		{
			g_saveAsForm.action = "#";
			alert("Please enter the page range and click the corresponding radio button to proceed.");
		}
    }
}

///////////// Use this instead of window.open
function openNewWindow(url, windowName)
{
	window.open(url, windowName, "toolbar=no, resizable=yes, menubar=yes, height=580, width=780, scrollbars=yes");
}

