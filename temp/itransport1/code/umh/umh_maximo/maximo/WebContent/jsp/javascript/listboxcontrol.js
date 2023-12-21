//ListBox functions

function LBhighlight(obj, highlight)
{
	hl = highlight
	if(hl==null)
	{
 		obj = event.srcElement
		chld = obj.children
		if(chld)
		{
			for(i=0;i<chld.length;i++)
			{
				child = chld[i]
				child.className='listboxItem'
				sel = child.getAttribute("selected")
				if(sel=="true" || sel==true)
					className='listboxItemSel'
			}			
		}
 
		return 
	}
	
	clsName = 'listboxItem'
	LBsel = obj.getAttribute("selected")

	if(highlight==true)
	{
		if(LBsel=="true" || LBsel==true)
		{
			clsName='listboxItemSelOver';
		}
		else
		{
			clsName='listboxItemOver';
		}

		obj.parentNode.setAttribute("highlight",obj.id)
	}
	else
	{
		if(LBsel=="true" || LBsel==true)
		{
			clsName='listboxItemSel';
		}
	}
	obj.className=clsName
}

function listBoxTabKey(obj)
{
	shift=event.shiftKey
	LBhighlight(event.srcElement, false)

	for(i=0;i<20;i++)
	{
		obj=obj.parentNode
		if(obj)
		{
			if(shift)
				obj=obj.previousSibling.children[0]
			else
				obj=obj.nextSibling.children[0]
		}
		else
			break

		if(obj)
		{
			objType = obj.type
			if(objType && (objType=="image" || objType=="text") && obj.style.visibility!="hidden")
			{
				obj.focus()
				break
			}
		}
	}

	
}


function listBoxKey()
{
	key = event.keyCode
	adjust=0	
	switch (key)
	{
		case 9:
		//case 27:
			textField=document.getElementById(event.srcElement.getAttribute("textField"))
			if(textField)
			{
				listBoxTabKey(textField)
				return false
			}
			break;
		case 13:
		case 32:
			event.srcElement.click()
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

function populateListBox(listbox)
{
	//listbox.onmouseout=LBhighlight

	listbox.innerHTML=""
	visibleItems=listbox.getAttribute("visibleItems")
	txt = eval(listbox.getAttribute("textVar"))
	vals = eval(listbox.getAttribute("valuesVar"))

	textItems=txt.split(",")
	valueItems=vals.split(",")

	valueField=document.getElementById(listbox.getAttribute("valueFieldId"))
	textField=document.getElementById(listbox.getAttribute("textFieldId"))
	changedFieldId = listbox.getAttribute("changedFieldId")
	itemHeight=listbox.getAttribute("menuItemHeight")
	fldVal=valueField.value
	selOne=false
	wdth = textField.clientWidth+2
	treeFrame = document.getElementById('locdrilldown_TREE_FRAME')
	for(i=0;i<visibleItems;i++)
	{
		sel=false

		if(textItems[i])
		{
			submitForm=""
			clsName = "listboxItem"
			if(valueItems[i]==fldVal)
			{
				clsName = "listboxItemSel"
				sel = true
				selOne = true
			}
			else
			{
				frmName = document.getElementById(valueField.id).form.name
				submitForm = frmName+".submit();"
				//submitForm = "treeFrame.src=treeFrame.src+'?systemlist_changed=true';"
			}
			setval = "setValue(document.getElementById('"+valueField.id+"'), 5, -1, 1);"
			listbox.innerHTML+="<span id='menuitem"+i+"' class='listboxItem' onkeydown='return listBoxKey();'  onclick=\"document.getElementById('"+changedFieldId+"').value='true';document.getElementById('"+valueField.id+"').value='"+valueItems[i]+"';"+setval+submitForm+"\" onmouseover=\"this.focus()\" onblur=\"LBhighlight(this,false);\"  onfocus=\"LBhighlight(this,true);\"  style='height:"+itemHeight+"'>"+textItems[i]+"</span>"

		 	menuItem = document.getElementById("menuItem"+i)	

			if(sel==true)
			{
				prior = menuItem.previousSibling

				if(prior)
					prior.style.borderBottomColor=prior.style.borderTopColor
			}

			menuItem.setAttribute("listNumber", i)
			menuItem.setAttribute("valueField",valueField.id)
 			menuItem.className=clsName
			menuItem.setAttribute("selected",sel)
			
		}
	}

	vis=listbox.getAttribute('visibleItems')
	listbox.style.height=(itemHeight*vis+3)
	listbox.style.left = textField.parentNode.style.posLeft+textField.offsetLeft
 	listbox.style.top = textField.parentNode.style.posTop+textField.offsetTop
	listbox.style.width = wdth
}

