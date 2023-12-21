//var problemField = document.getElementById("problem")
var wordField = document.getElementById("word")
var contextField = document.getElementById("context")
var changeToField = document.getElementById("changeto")
var suggestions = document.getElementById("suggestions")
			
document.onreadystatechange=startInit
changeToField.onfocus=selectIt
changeToField.onkeydown=enterPress

function enterPress()
{
	if(event.keyCode==13)
	{
		event.cancelBubble=true
		document.getElementById('spellingForm_default_hidden').click()
		return false
	}

		
}

function selectIt()
{
	changeToField.select()
}

// Copy the selected suggestion to the Change To field
function suggestionChange()
{
   var i = suggestions.selectedIndex
   changeToField.value = document.getElementById("suggestions").options[i].text
}

function startInit()
{
	if (document.readyState=="complete")
	{
		changeToField.focus()
	}
}

function setSpellerValues(problem, word, context, changeto)
{
	//problemField.value=problem
	//wordField.value=wordval
	contextField.innerHTML="&nbsp;&nbsp;"+context+"&nbsp;&nbsp;"
	changeToField.value=changeto
}



