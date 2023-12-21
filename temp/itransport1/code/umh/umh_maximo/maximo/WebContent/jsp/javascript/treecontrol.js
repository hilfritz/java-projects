//var dt = new Date()
openedParents = new Array
walkDown = new Array
var ret1a = "<span onclick=\"returnSelection('"
var ret1b = "')\" >"
var ret2 = "</span>"
var initOpenedParents=""
var selectedItem = ""
var	totalLines = 0
var parentNumber = 0
var walkLevel = 0
var openAllowed = 0
var selectedLine = 1
var dt = null
var linesAdded = 0
var lineHeight = 24

//Used for debugging
var logEnabled = false
var alertTime = false
//Used for debugging

//Used to decrease size of file
var topdoc 	= window.top.document
var doc 	= document
var body 	= document.body
var drill	= doc.getElementById("DRILL")

//used to hide dropdown
body.onmousemove=clickTop
document.onmousedown=clearNavMsgs

function loaded()
{
	//Does nothing...placeholder to allow insertion of script on main drilldown pages only
}

function clearNavMsgs()
{
	clearNavMsg()
	parent.clearNavMsg()
}

function clickTop()
{
	window.top.document.body.click()
}

function scrolledDD()
{
	DDscroll = body.scrollLeft + "," + body.scrollTop
	scrollField = topdoc.getElementById("DDscroll")
	scrollField.value = DDscroll
	x = parent.setValue(scrollField, -1, 50, true, 1)
}

//this should toggle levels and scroll to correct location
function openLevels(opened)
{
	if(opened.indexOf(",")==-1)
		openedParents[0]="1"
	else
	{
		openedParents = opened.split(",")
		openedParents.sort(compare)				
	}
	
	len = openedParents.length
	
	for(i=0;i<len;i++)
	{
		NodeDIV = doc.getElementById(openedParents[i] +"DIV")

		if(NodeDIV)
		{
			NodeDIV.style.display="block"			
			filled = NodeDIV.getAttribute("filled")
			NodeIMG = doc.getElementById(openedParents[i] +"IMG")
			if(NodeIMG)
			{
				if(filled==1)
					NodeIMG.src=DrillMinus
				else if(filled==2)
					NodeIMG.src=Drillmore
			}
		}
	}
}

//used to sort opened array so items are opened in correct order
function compare(a,b)
{
	return a-b
}


function writeTop(key, text)
{
	writeLine("<br><b><span class=\"drilldownLine\" HIDEFOCUS>"+text+"</span></b><BR>")
	writeLine("<div class=\"drilldiv\" id=\"DIV"+0+key+"\">")
}

function writeParent(level, key, text, filled, opened)
{
	totalLines++
	parentNumber++;

	imgtooltip=""

	return1 = ret1a +totalLines+ ret1b
	return2 = ret2
	retTitle = DrillDownReturn + " " + key
	lineTitle = DrillDownSelect + " " + key

	levelImage = Drillplus	

	line  = "<img class=\"drillimg\" align=\"absbottom\" width=\""+(((level*DrillImageWidth) - (level*2))) +"\" src=\""+DrillBlank+"\">&nbsp;&nbsp;"
	line += "<img class=\"drillimglevel\" align=\"absbottom\" id=\""+totalLines+"IMG\" src=\""+levelImage+"\" onclick=\"javascript: togglelevel("+totalLines+","+filled+");\" onmouseout=\"this.className='drillimglevel'\" onmouseover=\"this.className='drillimglevelover'\">&nbsp;"+return1
	imgid = "ddimage"+totalLines
	line += "<img id='"+imgid+"' class=\"drillimgselect\" align=\"absbottom\" SRC=\""+DrillreturnImage+"\" onmouseout=\"this.src='"+DrillreturnImage+"'\" onmouseover=\"this.src='"+DrillreturnImageOver+"'\">"+return2+"&nbsp;-"
	writeLine(line)
	document.getElementById(imgid).title = retTitle
	lineid="ddline"+totalLines
	writeLine("<span id='"+lineid+"' class=\"drilldownLine\" HIDEFOCUS id=\""+totalLines+"link\" onmouseover=\"highlightLine("+totalLines+",true);\" onmouseout=\"highlightLine("+totalLines+",false);\" onclick=\"selectAnItem('"+totalLines+"');\"></span><BR>")
	linespan=document.getElementById(lineid) 
	linespan.innerHTML=text
	linespan.title=lineTitle
	writeLine("<div class=\"drilldiv\" id=\""+totalLines+"DIV\" style=\"display:none\" >")
	nodeDiv = document.getElementById(totalLines+"DIV")
	nodeDiv.setAttribute("filled", filled)
}


function writeOverFlowLine(level, key, text)
{
	totalLines++
 
 	if(level<=0)
		level++
 
 	return1 =  ""
	return2 = ""
	retTitle = ""
	lineTitle = ""

	parentNumber++;
	line="<img class=\"drillimg\" align=\"absbottom\" width=\""+(((level*DrillImageWidth) - (level*2))) +"\" src=\""+DrillBlank+"\">&nbsp;&nbsp;"
	line+="<img class=\"drillimglevel\" align=\"absbottom\" src=\""+DrillOverFlowImage+"\" >&nbsp;"+return1
	imgid = "ddimage"+totalLines
	writeLine(line)
	lineid="ddline"+totalLines
	writeLine("<span id='"+lineid+"' class=\"drilldownLine drilldownOverFlowLine\" HIDEFOCUS  id=\""+totalLines+"link\"></span><br>")
	linespan=document.getElementById(lineid) 
	linespan.innerHTML="..." + DrillDownOverFlowLine + "..."
	linespan.title=lineTitle
	
}

function writeItem(level, key, text)
{
	totalLines++

	return1 =  ret1a +totalLines+ ret1b
	return2 = ret2
	retTitle = DrillDownReturn + " " + key
	lineTitle = DrillDownSelect + " " + key

	parentNumber++;
	line="<img class=\"drillimg\" align=\"absbottom\" width=\""+(((level*DrillImageWidth) - (level*2))) +"\" src=\""+DrillBlank+"\">&nbsp;&nbsp;"
	line+="<img class=\"drillimglevel\" align=\"absbottom\" src=\""+DrillChild+"\">&nbsp;"+return1
	imgid = "ddimage"+totalLines
	line+="<img id='"+imgid+"' class=\"drillimgselect\" align=\"absbottom\" style=\"cursor:hand\" SRC=\""+DrillreturnImage+"\" onmouseout=\"this.src='"+DrillreturnImage+"';this.className='drillimgselect';\" onmouseover=\"this.src='"+DrillreturnImageOver+"';this.className='drillimgselectover';\" >"+return2+"&nbsp;-"
	writeLine(line)
	document.getElementById(imgid).title = retTitle
	lineid="ddline"+totalLines
	writeLine("<span id='"+lineid+"' class=\"drilldownLine\" HIDEFOCUS  id=\""+totalLines+"link\" onmouseover=\"highlightLine("+totalLines+",true);\" onmouseout=\"highlightLine("+totalLines+",false);\" onclick=\"selectAnItem('"+totalLines+"');\"></span><br>")
	linespan=document.getElementById(lineid) 
	linespan.innerHTML=text
	linespan.title=lineTitle
}

function endLevel(filled)
{
	totalLines++
	writeLine("")
	writeLine("</div>")
}

function togglelevel(lineNum, filled)
{
	var sElement = event

	//Return if user clicks when they are not allowed to do so
	if(sElement && openAllowed==0)
		return

	treeWait()

	openAllowed = 0

	if(!filled)
		filled==1

	if(filled==0)
		treeWait()
	
	NodeDIVId = lineNum +"DIV"
	NodeIMGId = lineNum +"IMG"

	NodeDIV = doc.getElementById(NodeDIVId)
	NodeIMG = doc.getElementById(NodeIMGId)

	vis = NodeDIV.style.display


	if(filled==0 || (filled==2 && sElement)) //this happens when parent is clicked for first time
	{
		x = addToArray(lineNum,1)
		doc.location.search="addlevel="+lineNum
		return
	}
	else
	{
		if(vis=="none")
		{
			NodeDIV.style.display="block"

			var prevSib = NodeDIV.previousSibling

			lineOpened = lineNum
	
			scrollDD()
		
			if(filled!=2)
				NodeIMG.src=DrillMinus

			x = addToArray(lineNum)
		}
		else
		{
			NodeDIV.style.display="none"
			NodeIMG.src=Drillplus

			// to set focus on a parent when it is closed with focus on one of its children
			var selLineObj = document.getElementById("ddline"+selectedLine)
			if(selLineObj)
			{
				if(NodeDIV.contains(selLineObj))
				{
					selectAnItem(lineNum)				
				}
			}

			removeFromArray(lineNum, true)
			closeChildren(lineNum)
		}
	}					    
	openAllowed=1
	noWait()
}

function updateOpenedParents(makeWait)
{
	openedParentsField = topdoc.getElementById("DDopened")
	if(openedParentsField)
	{
		openedParentsField.value=openedParents.join(",")
		if(makeWait)
			x = parent.setValue(openedParentsField, -1, 50, true)
		else
			x = parent.setValue(openedParentsField, -1, 50, true, 1)
	}
	return
}

function addToArray(lineNum, makeWait)
{
	temp = joinarray(openedParents)

	inArray = false

	len = openedParents.length
	
	for(i=0;i<len;i++)
	{
		if(openedParents[i]==lineNum)
		{
			inArray=true
			break
		}
	}
	

	if(!inArray)
	{
		openedParents[openedParents.length] = lineNum
		openedParents.sort(compare)
	}

	if(makeWait)
		x = updateOpenedParents(makeWait)
	else
		x = updateOpenedParents()
	
	return
}


function closeChildren(lineNum)
{
	NodeDIVId = lineNum +"DIV"
	NodeDIV = doc.getElementById(NodeDIVId)

	childDivs = NodeDIV.children.tags("div")

	for(childr=0;childr<childDivs.length;childr++)
	{
		treeWait()
		id=childDivs[childr].id
		childLine = id.substr(0,id.indexOf("DIV"))
		NodeIMGId = childLine +"IMG"
		NodeIMG = doc.getElementById(NodeIMGId)
		childDivs[childr].style.display="none"
		removeFromArray(childLine)
		NodeIMG.src=Drillplus
		if(childDivs[childr].children.tags("div").length > 0)
		{
			closeChildren(childLine)
		}
	}
	updateOpenedParents(1)
	noWait()
}

function joinarray(array)
{
	temp = array.join(",")
	if(temp!=null && temp.indexOf(",")==0)
		temp = temp.substring(1)

	return temp
}

function removeFromArray(id, makeWait)
{	  					   
	openedParents.sort(compare)
	len = openedParents.length
	newArray = new Array
	count=0
	for(i=0;i<len;i++)
	{
		if(id==openedParents[i])
			continue
		
		newArray[count] = openedParents[i]
		count++
	}

	openedParents = newArray
	
	if(makeWait)
		updateOpenedParents(makeWait)
}


function highlightLine(lineNum, highlight, first)
{
	var fst = first

	var newSel = document.getElementById("ddline"+lineNum)

	selectedLine=ddDiv.getAttribute("selected")

	parent.focusSet(lineNum)

	if(fst)
	{
		if(newSel && newSel.disabled==false && newSel.visibility!="hidden")
		{
			newSel.className="drilldownLine drilldownLineSel"
			ddDiv.setAttribute("selected", lineNum)
		}
		
		return		
	}
	
	var hl = highlight
	
	if(hl==true || hl=="true")
	{
		if(lineNum==selectedLine)
		{
			newSel.className="drilldownLine drilldownLineSelOver"
			ddDiv.setAttribute("selected", lineNum)
		}
		else
		{
			newSel.className="drilldownLine drilldownLineOver"			
		}
	}
	else
	{
		if(lineNum==selectedLine)
		{
			newSel.className="drilldownLine drilldownLineSel"
			ddDiv.setAttribute("selected", lineNum)
		}
		else
			newSel.className="drilldownLine"
	}

	

}

function selectAnItem(lineNum)
{
	var oldSel = document.getElementById("ddline"+selectedLine)

	if(!oldSel)
		oldSel=document.getElementById(ddDiv.getAttribute("selected"))

	if(oldSel)	
		oldSel.className="drilldownLine"


	newSel = document.getElementById("ddline"+lineNum)
	if(newSel)
	{
		ddDiv.setAttribute("selected", lineNum)
		newSel.className="drilldownLine drilldownLineSel"
	}


	var lnField = topdoc.getElementById("DDlinenum")
	if(lnField)
	{
		lnField.value=lineNum
		parent.setValue(lnField, -1, -1, false)
	}

	
	selectedLine=lineNum

	noWait()
	
	return 1
}

function returnSelection(lineNum)
{
	x = selectAnItem(lineNum)
	topdoc.location.search = "returnselected=" + lineNum 
}
	SCROLLX = 0
	SCROLLY = 0

window.onload = scrollDD

function setScroll(x, y, addedLines)
{
	linesAdded = addedLines
	SCROLLX = x
	SCROLLY = y
}


function scrollDD()
{
	x = SCROLLX

	parentimage=null
	parentDiv=null
	
	if(lineOpened>=0)
	{
		parentimage = document.getElementById(lineOpened+"IMG")
		parentDiv = document.getElementById(lineOpened+"DIV")
		
		frameHeight = parseInt(document.parentWindow.frameElement.offsetHeight)

		imageTop = parseInt(parentimage.offsetTop)
		heightAdded = parseInt((linesAdded*lineHeight))
		scrollNeeded = imageTop + heightAdded
		difference = scrollNeeded - frameHeight
		if(difference>1)
		{
			if(parentDiv)
			{
				if(heightAdded>frameHeight)
				{
					parentDiv.previousSibling.scrollIntoView(true)
					//window.scrollTo(body.scrollLeft,body.scrollTop+lineHeight)
				}
				else
					parentDiv.scrollIntoView(false)

			}
			return
		}
		else
			y = SCROLLY

	}
	else
		y = SCROLLY		


	if (x != null && y != null)
	{
		body.scrollLeft = x
		body.scrollTop = y
		scrollX = x
		scrollY = y
	}
	else
	{
		scrollX = body.scrollLeft
		scrollY = body.scrollTop
	}
}

function noReset()
{
	return false;
}


function displayItem(url)
{
	var fwdUrl=url;
	var pattern = /http/i;
	if ( pattern.test(fwdUrl) )
	{
		var newWindow = window.open(fwdUrl,'newWindow','location=no,status=yes,menubar=yes,scrollbars=yes,resizable=yes')
		newWindow.focus()
	}
}

function setCookie( name, value )
{
  var argv = setCookie.arguments;
  var argc = setCookie.arguments.length;
  var expires = (argc > 2) ? argv[2] : null;
  var path = (argc > 3) ? argv[3] : null;
  var domain = (argc > 4) ? argv[4] : null;
  var secure = (argc > 5) ? argv[5] : false;

  doc.cookie = name + "=" + escape (value) +
    ( ( expires == null ) ? "" : ( "; expires=" + expires.toGMTString() ) ) +
    ( ( path == null ) ? "" : ( "; path=" + path ) ) +
    ( ( domain == null ) ? "" : ( "; domain=" + domain ) ) +
    ( ( secure == true ) ? "; secure" : "" );
}

function deleteCookie ( name )
{
  var exp = new Date();
  exp.setTime ( exp.getTime() - 1 );  // This cookie is history
  setCookie( name, "", exp, cookiePath );
}

function getCookie( name )
{
  var arg = name + "=";
  var alen = arg.length;
  var clen = doc.cookie.length;
  var i = 0;

  while ( i < clen )
  {
    var j = i + alen;

    if ( doc.cookie.substring( i, j ) == arg )
    {
      return getCookieVal ( j );
    }

    i = doc.cookie.indexOf( " ", i ) + 1;

    if ( i == 0 )
    {
      break;
    }
  }
  return null;
}

var cookiePath = '/';

function getCookieVal( offset )
{
  var endstr = doc.cookie.indexOf ( ";", offset );

  if ( endstr == -1 )
  {
    endstr = doc.cookie.length;
  }
  return unescape( doc.cookie.substring( offset, endstr ) );
}


function dblBytEnc(original)
{
	newValue=""
	for(i = 0; i < original.length; i++)
	{
		badChars=","

		chr = original.substr(i,1)

		if(chr!=" " && chr!="" && badChars.indexOf(chr) == -1)
		{
			newValue = newValue + encodeURIComponent(chr);
		}
		else
			newValue = newValue + chr
			
	}
	return newValue

}

function writeLine(line)
{
	if(logEnabled)
		DDJSlog(line)
	
	doc.writeln(line)
}

//Used for logging
function DDJSlog(stringVal)
{
//	var fso = new ActiveXObject("Scripting.FileSystemObject");
//	var a = fso.OpenTextFile("c:\\MAXIMO_JS_Log.txt", 8, true);
//	a.WriteLine(new Date + " : " + stringVal);
//	a.Close();		
}

//Used to check timing on drilldown javascript build
function Begin()
{  
	dt = new Date();
}

function End()
{  
	var dt1 = new Date();
	timing = "<!-- " + ((dt1.getTime() - dt.getTime())/1000) + " seconds-->"
	DDJSlog(timing)
	if(alertTime)
		alert(timing)
}



function treeWait()
{
	parent.showWait()
	waitmsg=null
	showWait()
}

function noWait()
{
	waitmsg = document.getElementById('waitcursor')
	waitimage = document.getElementById('wait_image')
	if(waitmsg!=null)
		waitmsg.style.visibility = 'hidden'

	if(waitimage!=null)
	{
		waitimage.style.visibility = 'hidden'
		waitimage.style.height = '1'
		waitimage.style.width = '1'
	}
	parent.noWait()
}

openAllowed = 1