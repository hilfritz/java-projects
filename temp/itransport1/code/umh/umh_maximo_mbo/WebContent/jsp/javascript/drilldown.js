var hasLines=false
var focusLine = 1

function focusSet(linenum)
{
	focusLine = linenum
}


function loaded()
{
	if(hasLines)
	{
		lnField = document.getElementById("DDlinenum")

		lnField.value=focusLine

		setValue(lnField, -1, -1, false)
	}
}


function addLegend(str)
{
	drillFields = document.getElementById("drillStatus")
	if(drillFields)
	{
		drillFields.innerHTML=str
	}
}

function toggleImage(imgId, val)
{
	if(event.propertyName!='value')
		return


	if(imgId=='SYSCOUNT')
	{
		if(val>1)
			val=2
		else
			val=1
	}

	if(imgId=='ISNETWORK')
	{
		if(val==YES)
		{
			val="1"			
		}
		else
			val="0"

		imgSrc = "../../images/"+imgId+val+".gif"

		syslist = document.getElementById("systemlistDIV")

		if(syslist)
		{
			sel = syslist.getAttribute("selected")
		}
	}



	if(!val)
		val=0

	imgObj = document.getElementById(imgId)

	imgSrc = "../../images/"+imgId+val+".gif"

	if(imgObj)
	{
		imgObj.src=imgSrc
	}

}	

function changeSystemText(val)
{
	if(event.propertyName!='value')
		return

	systemlisttext=val	

	buildSysList()
}

function changeSystemValues(val)
{
	if(event.propertyName!='value')
		return

	systemlistvalues=val

	buildSysList()
}	

function buildSysList()
{
	if(event.propertyName!='value')
		return
	
	if(isPageLoadedCompletely() && systemlistvalues!="" && systemlisttext!="")
		populateListBox(document.getElementById("systemlistDIV"))
}


function toggleButton(buttonId, val)
{
	if(event.propertyName!='value')
		return

	buttonObj = document.getElementById(buttonId)

	if(buttonObj)
	{
		if(val==YES)
		{	//disable the button
			buttonObj.children(1).disabled=true
		}
		else
		{	//enable the button
			buttonObj.children(1).disabled=false
		}

		
	}
	
}