function revealModal(divID, message)
{
	//createModalDiv(message);

    //window.onscroll = function () { document.getElementById(divID).style.top = document.body.scrollTop; };
    document.getElementById(divID).style.display = "block";
    document.getElementById(divID).style.top = document.body.scrollTop;
}

function hideModal(divID)
{
    document.getElementById(divID).style.display = "none";
}

function createModalDiv(message)
{
    var divTag = document.createElement("div");
    divTag.id = "modalPage";
    
	var divTag1 = document.createElement("div");
    divTag1.className = "modalBackground";

    var divTag2 = document.createElement("div");
    divTag2.className = "modalContainer";

    var divTag3 = document.createElement("div");
    divTag3.className = "modal";

    var divTag4 = document.createElement("div");
    divTag4.className = "modalTop";
	//divTag4.innerHTML = "<a href=\"javascript:void(0)\" onclick=\"hideModal('modalPage')\">[Close/X]</a>";
	divTag4.innerHTML = "<center><b>Message</b></center>";

    var divTag5 = document.createElement("div");
    divTag5.className = "modalBody";
	divTag5.innerHTML = "<p><font face=\"Bookman Old Style\" color=\"#FF0000\" size=\"3\">"+message+"</font></p>";

    divTag3.appendChild(divTag4);
	divTag3.appendChild(divTag5);

    divTag2.appendChild(divTag3);

    divTag.appendChild(divTag1);
	divTag.appendChild(divTag2);
   
    document.body.appendChild(divTag);
}

/*function sessionExpired(path)
{
	top.document.location = path+"/displaymessage?err=SE";
}

function accessRightError(path)
{
	top.document.location = path+"/displaymessage?err=AR";
}*/

function LogOffConfirmation(msg, path)
{
    var isLogOff = confirm(msg);
 
    if(isLogOff == true)
    {
		top.document.location= path+"logoff";
                alert(path+"logoff");
                alert(top.document.location);
    }
}

//Collapsed menu
/*$(document).ready(function() {
	setTimeout(function() {
		// Slide
		$('#treemenu1 > li > a.expanded + ul').slideToggle('medium');
		$('#treemenu1 > li > a').click(function() {
			$(this).toggleClass('expanded').toggleClass('collapsed').parent().find('> ul').slideToggle('medium');
		});
		$('#treemenu .expand_all').click(function() {
			$('#treemenu1 > li > a.collapsed').addClass('expanded').removeClass('collapsed').parent().find('> ul').slideDown('medium');
		});
		$('#treemenu .collapse_all').click(function() {
			$('#treemenu1 > li > a.expanded').addClass('collapsed').removeClass('expanded').parent().find('> ul').slideUp('medium');
		});
	}, 250);
});*/


function changeDropDown(frmName, prefix, suffix, name, targetName, relatedArrName) 
{
  var frm = eval('document.' + frmName);
  var selectedValue = eval('document.' + frmName + '.' + name + '.options[document.' + frmName + '.' + name + '.selectedIndex].value');
  var total = 0;

  if (frm.name == null)
  {
	  alert('Don\'t know the form name!');
	  return false;
  }

  // remove the contents of relatedArr
  if (relatedArrName != null) 
  {
	  total = relatedArrName.length;

      for (var j = 0; j < total; j++) 
	  {
		var relatedArrLen = eval('document.' + frmName + "." + relatedArrName[j] + ".options.length");

		for (var i = relatedArrLen; i > 1; i--)
	          eval('document.' + frmName +  "." + relatedArrName[j] + ".options[(" + i + " - 1)] = null");

		eval('document.' + frmName + "." + relatedArrName[j] + ".selectedIndex = 0");
	  }
  }

  if (eval("'"+selectedValue + "'.indexOf('none')") < 0) 
  {
     var selectedArray = eval(prefix + selectedValue + suffix);
	 if (selectedArray == null)
		 return;

     if (selectedArray.length <= 0)
     {
		eval('document.' + frmName + "." + targetName +".options.length = 0;");
     }

	 for (var i=0; i < selectedArray.length; i++) 
	 {
        eval('document.' + frmName + "." + targetName + ".options[" + i + "]= new Option ('" + selectedArray[i][0] + "','"+selectedArray[i][1]+"');");
     }

     if (eval('document.' + frmName + "." + name + ".options[0].value == ''")) 
	 {
        eval('document.' + frmName + "." + name + ".options[0] = null;");
     }
  } 
  else
  {
	 eval('document.' + frmName + "." + targetName +".options.length = 0;");
  }

  return true;
}

function analyzeString(password)
{	
	var num = {};
	num.Upper = 0;
	num.Numbers = 0;
	num.Symbols = 0;

	var charPassword;
    charPassword = password.split("");

	for (i=0; i<charPassword.length;i++)
	{
		if (charPassword[i].match(/[a-zA-Z]/g)) {num.Upper++;}
		if (charPassword[i].match(/[0-9]/g)) {num.Numbers++;}
		if (charPassword[i].match(/(.*[#,$,_])/)) {num.Symbols++;} 
	}

	if (!charPassword[0].match(/[a-zA-Z]/g) || num.Upper <= 0 || num.Numbers <=0 || num.Symbols <= 0)
	{
		return false;
	}

	return true;
}

function enableButton(button) 
{

	window.clearInterval(fileDownloadCheckTimer);
	$.cookie('fileDownloadToken', null); //clears this cookie value

	document.getElementById(button).value = "Submit";
	//document.getElementById(button).disabled = false;
	document.getElementById(button).removeAttribute('disabled');
}

var fileDownloadCheckTimer;

function disableButtonForDownload(button) 
{	
	var token = new Date().getTime(); //use the current timestamp as the token value
	//console.log("token:" + token);
	document.forms[0].token.value = token;

	$('#download_token_value').val(token);

	document.getElementById(button).style.font = "13px arial,serif";
	document.getElementById(button).value = "Generating Report ....";
	//document.getElementById(button).disabled = true;
	document.getElementById(button).setAttribute('disabled','disabled');

	fileDownloadCheckTimer = window.setInterval(function() 
	{

		var cookieValue = $.cookie('fileDownloadToken');
		var token2 = new Date().getTime();

		//console.log("token2-token=" + (token2 - token));
		//console.log("cookieValue=" + cookieValue);

		if ((token2 - token) >= 300000) {
			
			enableButton(button);
		} else if (cookieValue == token)
			enableButton(button);
	}, 1000);

}