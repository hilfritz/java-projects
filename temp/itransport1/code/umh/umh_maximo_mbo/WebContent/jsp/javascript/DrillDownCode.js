//var dt = new Date()
openedParents = new Array
walkDown = new Array
var ret1a = "<a href=\"javascript: returnSelection('"
var ret1b = "')\" onmousemove=\"window.status=''\">"
var ret2 = "</a>"
var initOpenedParents=""
var selectedItem = ""
var splitter = "{_}"

document.body.onscroll=scrolledDD

function DDJSlog(stringVal)
{
	var fso = new ActiveXObject("Scripting.FileSystemObject");
	//var a = fso.OpenTextFile("c:\\maximo\\MAXIMO_JS_Log.txt", true);
	var a = fso.OpenTextFile("c:\\maximo\\MAXIMO_JS_Log.txt", 8, true);
	a.WriteLine(new Date + " : " + stringVal);
	a.Close();
}

function scrolledDD()
{
	DDscroll = document.body.scrollLeft + "," + document.body.scrollTop
	if(DDType=='equipment' || DDType=='locations')
	{
		if(DDType=='equipment')
			document.getElementById("EQscroll").value = DDscroll
		else
			document.getElementById("LOCscroll").value = DDscroll			

		document.getElementById("scroll").value = DDscroll
	}
}



function setup(type, opened)
{
  //dt = new Date();
	DDType = type
	if(ReturnAllowed!=true)
	{
		returnImage = noreturnImage
	}

	if ( type == "linkdocs" )
	{
		if ( opened == "-1")
		{
			initOpenedParentsstr = getCookie( "openedParentsStr" )
			if ( initOpenedParentsstr == null )
				initOpenedParentsstr = ""
			initOpenedParents = initOpenedParentsstr.split(",")
		}
		else
		{
			initOpenedParents = opened.split(",")
			setCookie("openedParentsStr","1")		
			
		}
		initOpenedParents.sort(compare)
	}
	else
	{
		openedParents = opened.split(",")
		openedParents.sort(compare)
		opened = joinarray(openedParents)
		document.getElementById("opened").value = opened

	}
	
	
}

//used to sort opened array so items are opened in correct order
function compare(a,b)
{
	return a-b
}


function Done(opened)
{  

  //Time Testing************
  //var dt1 = new Date();
  //alert("<!-- " + ((dt1.getTime() - dt.getTime())/1000) + " seconds-->");
  //Time Testing************
}


function writeTop(key, text)
{

	
	if (DDType == 'linkdocs')
	{
		document.writeln("<br><b><span class=\"drilldownLine\" HIDEFOCUS>&nbsp;&nbsp;"+text+"</span></b><BR>")
		openAllowed=1		
	}
	else
		document.writeln("<br><b><span class=\"drilldownLine\" HIDEFOCUS>"+text+"</span></b><BR>")
	document.writeln("<div id=\"DIV"+splitter+0+splitter+key+"\">")
}

function writeParent(level, key, text, filled, image, imagehref, imagetooltip, texttooltip)
{
	parentNumber++;
	return1 = ""
	return2 = ""
	retTitle = ""
	retCur = "default"
	imgtooltip=""
	parentID = parentNumber
	
	if(DDType=='linkdocs')
	{		  
		displayKey = key
		charKey = key
		repKey = key

		if(imagehref!=null && imagehref!="")
		{
			return1 = "<a href=\"" + imagehref + "\" onmousemove=\"window.status=''\">"
			return2 = ret2
			imgtooltip=imagetooltip
		}
	}
	else
	{
		displayKey = formatDataString(key,0,0)
		charKey = formatDataString(key,0,1)
		repKey = formatDataString(key,0,2)


		if(ReturnAllowed==true)
		{
			return1 = ret1a +repKey+ ret1b
			return2 = ret2
			retTitle = DrillDownReturn + ": "+charKey
			retCur = "hand"
		}
	}

	//writes indented image and text with +/- and DIV start
	if(DDType=='equipment')
	{
		document.writeln("<img align=\"absbottom\" width=\""+(((level*img_width) - (level*2))) +"\" src=\""+blank+"\">&nbsp;&nbsp;<img style=\"cursor:hand\" align=\"absbottom\" id=\""+parentID+splitter+"IMG"+splitter+level+splitter+repKey+"\" src=\""+plus+"\" onclick=\"javascript: togglelevel(this, "+filled+");\">&nbsp;"+return1+"<img style=\"cursor:"+retCur+"\" align=\"absbottom\" SRC=\""+returnImage+"\" title=\""+retTitle+"\">"+return2+"&nbsp;-<span class=\"drilldownLine\" HIDEFOCUS onmouseout=\"window.status=''\" onmouseover=\"window.status='"+DrillDownFields+"';\" > "+text+"</a><BR><div id=\""+parentID+splitter+"DIV"+splitter+level+splitter+repKey+"\" style=\"display:none\" >")	
	}
	else
	{ 
		if(DDType=='locations')
		{
			line="<img align=\"absbottom\" width=\""+(((level*img_width) - (level*2))) +"\" src=\""+blank+"\">&nbsp;&nbsp;<img style=\"cursor:hand\" align=\"absbottom\" id=\""+parentID+splitter+"IMG"+splitter+level+splitter+repKey+"\" src=\""+plus+"\" onclick=\"javascript: togglelevel(this, "+filled+");\">&nbsp;"+return1+"<img style=\"cursor:"+retCur+"\" align=\"absbottom\" SRC=\""+returnImage+"\" title=\""+retTitle+"\">"+return2+"&nbsp;-<a class=\"drilldownLink\" HIDEFOCUS id=\""+repKey+splitter+"link\" href=\"javascript: hideWait(); \" onmouseout=\"window.status=''\" onmousemove=\"window.status='"+DrillDownFields+"';\" onclick=\"javascript: selectAnItem('" + repKey + "','" + repKey + "')\" title=\""+DrillDownSelect+" "+charKey+"\"> "+text+"</a><BR><div id=\""+parentID+splitter+"DIV"+splitter+level+splitter+repKey+"\" style=\"display:none\" >"
			document.writeln(line)
		}
	    else
		{   
			document.writeln("<img class=\"linkdocs\" align=\"absbottom\" width=\""+(((level*img_width) - (level*2))) +"\" src=\""+blank+"\">&nbsp;&nbsp;<img  class=\"linkdocs\" style=\"cursor:\" align=\"absbottom\" id=\""+parentID+splitter+"IMG"+splitter+level+splitter+repKey+"\" src=\""+plus+"\" onclick=\"javascript: togglelevel(this, '1');\">&nbsp;"+return1+"<img  class=\"linkdocs\" style=\"cursor:hand"+retCur+"\" align=\"absbottom\" SRC=\""+image+"\" title=\""+imagetooltip+"\">"+return2+"&nbsp;-<span class=\"drilldownLink\" style=\"font-size:12\" HIDEFOCUS onmouseout=\"window.status=''\"> "+text+"</span><BR><div  class=\"linkdocs\"id=\""+parentID+splitter+"DIV"+splitter+level+splitter+repKey+"\" style=\"display:none\" >")
			len = initOpenedParents.length
			for(i=0;i<len;i++)
			{
				if(initOpenedParents[i]==parentNumber)
				{
					togglelevel(document.getElementById(parentNumber+splitter+"IMG"+splitter+level+splitter+repKey), filled)
					break
				}
			}
			
		}
	}
	if(filled==1  && DDType != 'linkdocs')
	{
		len = openedParents.length
		for(i=0;i<len;i++)
		{
			if(openedParents[i]==parentNumber)
			{
				togglelevel(document.getElementById(parentNumber+splitter+"IMG"+splitter+level+splitter+repKey), filled)
				break
			}
		}

		if(level==0 && (newtop!='null' || init))
		{
			togglelevel(document.getElementById(parentNumber+splitter+"IMG"+splitter+level+splitter+repKey), filled)
		}
	}

}

function writeItem(level, key, text, image, imagehref, imagetooltip, texthref, texttooltip)
{
	//writes indented image and text
	add = 0
	return1 = ""
	return2 = ""
	retTitle = ""
	retCur = "default"
	
	if(level==0)
		add++

	if(DDType=='linkdocs')
	{
		displayKey = key
		charKey = key
		repKey = key
		if(imagehref!=null && imagehref!="")
		{
			return1 = "<a href=\"" + imagehref + "\" onmousemove=\"window.status=''\">"
			return2 = ret2
		}
		if(texthref!=null && texthref!="")
		{
			return1a = "<a href='javascript:noWait()' onclick='javascript:displayItem(\""+texthref+"\")' onmouseout=\"window.status=''\" onmousemove=\"window.status='"+texttooltip+"'\" title=\""+texttooltip+"\" hidefocus>"
			return2a = ret2
		}
		else
		{
			return1a = "<span>"
			return2a = "</span>"
		}
	}
	else
	{
		displayKey = formatDataString(key,0,0)
		charKey = formatDataString(key,0,1)
		repKey = formatDataString(key,0,2)
		if(ReturnAllowed==true)
		{
			return1 =  ret1a +repKey+ ret1b
			return2 = ret2
			retTitle = DrillDownReturn + ": "+charKey
			retCur = "hand"
		}
	}

	parentNumber++;

	if(DDType=='equipment')
	{
		document.writeln("<img align=\"absbottom\" width=\""+(((level*img_width) - (level*2))) +"\" src=\""+blank+"\">&nbsp;&nbsp;<img style=\"cursor:default\" align=\"absbottom\" src=\""+child+"\">&nbsp;"+return1+"<img align=\"absbottom\" style=\"cursor:"+retCur+"\" SRC=\""+returnImage+"\" title=\""+retTitle+"\">"+return2+"&nbsp;-<span class=\"drilldownLine\" HIDEFOCUS onmouseout=\"window.status=''\" onmouseover=\"window.status='"+DrillDownFields+"';\"> "+text+"</span><br>");
  	}
  	else
  	{

  		 if(DDType=='locations')
			document.writeln("<img align=\"absbottom\" width=\""+(((level*img_width) - (level*2))) +"\" src=\""+blank+"\">&nbsp;&nbsp;<img style=\"cursor:default\" align=\"absbottom\" src=\""+child+"\">&nbsp;"+return1+"<img align=\"absbottom\" style=\"cursor:"+retCur+"\" SRC=\""+returnImage+"\" title=\""+retTitle+"\">"+return2+"&nbsp;-<a class=\"drilldownLink\" HIDEFOCUS  id=\""+repKey+splitter+"link\" href=\"javascript: hideWait();\" onmouseout=\"window.status=''\" onmousemove=\"window.status='"+DrillDownFields+"';\" onclick=\"javascript: selectAnItem('" + repKey + "','" + repKey + "')\"  title=\""+DrillDownSelect+" "+charKey+"\"> "+text+"</a><br>");
		 else
			document.writeln("<img class=\"linkdocs\" align=\"absbottom\" width=\""+(((level*img_width) - (level*2))) +"\" src=\""+blank+"\">&nbsp;&nbsp;<img  class=\"linkdocs\" style=\"cursor:default\" align=\"absbottom\" src=\""+child+"\">&nbsp;"+return1+"<img  class=\"linkdocs\" align=\"absbottom\" style=\"cursor:hand"+retCur+"\" SRC=\""+image+"\" title=\""+imagetooltip+"\">"+return2+"&nbsp;-"+return1a+" "+text+""+return2a+"<br>");
	}

}

function endLevel()
{
	//writes DIV end for level
	document.writeln("</div>")
}


function togglelevel(img, filled)
{
	if(openAllowed==0)
		return
	
	openAllowed = 0
	
	showWait()
	params = new Array
	params = img.id.split(splitter)	
	
	parentID = params[0]
	level = params[2]
	key = params[3]

	NodeDIVId = parentID +splitter+"DIV"+splitter+ level + splitter + key 

	NodeDIV = document.getElementById(NodeDIVId)


	vis = NodeDIV.style.display
	if(filled==0) //this happens when parent is clicked for first time
	{

		DDscroll = document.body.scrollLeft + "," + document.body.scrollTop
		document.getElementById("toptab").value = DDType
		document.getElementById("add").value = key
		document.getElementById("level").value = level
		document.getElementById("clicked").value = parentID
		document.getElementById("scroll").value = DDscroll
		openedParents[openedParents.length] = parentID
		openedParents.sort(compare)
		temp = joinarray(openedParents)
		
		if(temp.indexOf("," + parentID) ==-1 && temp.indexOf(parentID + "," ) ==-1)
			openedParents[openedParents.length] = parentID

		temp = joinarray(openedParents)		
		document.getElementById("opened").value = temp
		document.getElementById("drilldownForm").submit()
	}
	else
	{
		if(vis=="none")
		{
			NodeDIV.style.display="block"
			img.src=minus
			temp = joinarray(openedParents)
			if(temp.indexOf("," + parentID) ==-1 && temp.indexOf(parentID + "," ) ==-1)
			{
				openedParents[openedParents.length] = parentID
				openedParents.sort(compare)
			}
		}
		else
		{
			NodeDIV.style.display="none"
			img.src=plus
			removeFromArray(parentID)
			closeChildren(NodeDIV)
		}
		if ( DDType == 'linkdocs' )
			setCookie("openedParentsStr",openedParents.join())		
			
	}
	if ( isPageLoadedCompletely() && DDType == 'linkdocs' )
		noWait()
	else
		hideWait()
	openAllowed=1	
}


function closeChildren(NodeDIV)
{
	childDivs = NodeDIV.children.tags("div")
	for(childr=0;childr<childDivs.length;childr++)
	{
		params = new Array
		params = childDivs[childr].id.split(splitter)
		NodeImg = document.getElementById(params[0] +splitter+"IMG"+splitter+ params[2] + splitter + params[3])
		childDivs[childr].style.display="none"
		removeFromArray(params[0])
		NodeImg.src=plus
		if(childDivs[childr].children.tags("div").length > 0)
		{
			closeChildren(childDivs[childr])
		}
	}
}

function joinarray(array)
{
	temp = array.join(",")
	
	if(temp!=null && temp.indexOf(",")==0)
		temp = temp.substring(1)

	return temp
}

function removeFromArray(id)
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
}


function selectAnItem(selected)
{

	if(selected=="NONE")
		return

	if(selected=="")
	{
		selected=selectedItem
	}
	else
	{
		document.getElementById("selectedLoc").value = selected
	}

	field = document.getElementById(selected+splitter+"link")

	if(selectedItem==selected)
	{
		if(field!=null)
		{
			field.setActive()			
		}
		return
	}

	if(DDType!='linkdocs')
		selectedFMT = formatDataString(selected,2,3)
	else
		selectedFMT = key
		
	if(window.top.document.frames(1).name == "LOC")
	{
		window.top.document.frames(2).location = "haseq.jsp?haseq=" + encodeURI(selectedFMT)

		if(document.location.search.indexOf("newtop=NONE&toptab=locations")>-1)
		{
			window.top.document.frames(1).location = "locfilter.jsp?newtop=NONE&toptab=locations"			
		}
		else
		{
			window.top.document.frames(1).location = "locfilter.jsp?top=" + encodeURI(selectedFMT)
		}

	}
	else
		window.top.document.frames(1).location =   "eqfilter.jsp?location=" + encodeURI(selectedFMT)

	selectedItem=selected
	if(field!=null)
	{
		field.setActive()
	}

}

function returnSelection(key)
{
	window.top.document.location = window.top.document.location.pathname + "?returnSelected=" + encodeURI(key) + "&toptab=" + DDType
}

function setScroll(x, y)
{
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
	var prefix = fwdUrl.substr(0,4)
	if(prefix == "www.")
	{
		fwdUrl = "http://" + fwdUrl
	}
	fwdUrl = fwdUrl.replace(/%%%%/g, "\\")
	fwdUrl  = URLDecode(fwdUrl);
	var newWindow = window.open(fwdUrl,'newWindow','location=no,status=yes,menubar=yes,scrollbars=yes,resizable=yes')
	newWindow.focus()
}

function URLDecode(psEncodeString) 
{
  // Create a regular expression to search all +s in the string
  var lsRegExp = /\+/g;
  // Return the decoded string
  return unescape(String(psEncodeString).replace(lsRegExp, " ")); 
}

function setCookie( name, value )
{
	Cookies = document.cookie.split("; ");		

	document.cookie=name+"="+escape(value)

	for(i=0;i<Cookies.length;i++)
	{
		Crumb = Cookies[i].split("=");

		if(Crumb[0]=="JSESSIONID")
		{
			saveJSESSIONVal = Crumb[1]
		}

	}

	if ( document.cookie.toString().indexOf( "JSESSIONID" ) == -1 )
	{
		path = '/';
		document.cookie="JSESSIONID="  + saveJSESSIONVal+"; path="+path 
	}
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
  var clen = document.cookie.length;
  var i = 0;

  while ( i < clen )
  {
    var j = i + alen;

    if ( document.cookie.substring( i, j ) == arg )
    {
      return getCookieVal ( j );
    }

    i = document.cookie.indexOf( " ", i ) + 1;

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
  var endstr = document.cookie.indexOf ( ";", offset );

  if ( endstr == -1 )
  {
    endstr = document.cookie.length;
  }
  return unescape( document.cookie.substring( offset, endstr ) );
}
