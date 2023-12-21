	
	function clickNewSite()
	{
		siteVal = document.getElementById("site").value
		var keyC = event.KeyCode
	
		if(siteVal==oldSite)
			return

		if(event.keyCode==13 && event.ctrlKey==true)
		{
			document.getElementById("sitelookup").click()
		}
		else if(event.type=='blur' || event.keyCode == 13)
		{
			window.location.search='?actions=changesite&newsite='+siteVal+'&appname=startcenters'
		}

	}

	var siteField = document.getElementById("site")

	if(siteField)
		siteField.onblur=clickNewSite
