	/********************************************************************************************************
	* Name: portlet.js
	*
	* This is the javascript file for the functions common to every portlet on the configurable start center
	*
	* Copyright 2001 MRO Software, Inc.
	*********************************************************************************************************/

	/**************************************************************************************************************
	* FUNCTIONS AND VARIABLES SPECIFIC TO ALL PORTLETS
	**************************************************************************************************************/

	var  sPortletDir = "../../common/portlets/"; //Portlet display pages directory

	/**
	 * Links to portlet configuration app.
	 *
	 * @param	appname		name of the application to load
	 * @param	layoutid	layout id for the portlet
	 */
	function editPortlet(appname,layoutid)
	{
		var  sAppConfigDir = "../../app/"+appname+"/main.jsp?layoutid="+layoutid;
		document.location = sAppConfigDir;
	}

	/**
	 * Toggles the portlet size and image
	 *
	 * @param	imageId		current image on portlet
	 * @param	tableDiv	id of div to resize
	 */
	function togglePortlet(imageId,tableDiv,portletId)
	{
			if (tableDiv.style.display != 'none')
			{
				document[imageId].src = "../../images/startcenters/btn_maximizeportlet.gif";
				document[imageId].alt = "Maximize Portlet Window";
				tableDiv.style.display = 'none';
				setHiddenFrameField("resizeAction","min");
				setHiddenFrameField("portletid",portletId);
				submitHiddenForm();
				submitHiddenForm();
				noWait();
			}
			else
			{
				document[imageId].src = "../../images/startcenters/btn_minimizeportlet.gif";
				document[imageId].alt = "Minimize Portlet Window";
				tableDiv.style.display = 'inline';
				setHiddenFrameField("resizeAction","max");
				setHiddenFrameField("portletid",portletId);
				submitHiddenForm();
				submitHiddenForm();
				window.setTimeout("noWait()",1);
			}
	}

	/**
	 * Calls the functionality for deleting the portlet and related data.
	 *
	 * @param	appname		name of the app
	 * @param	layoutid	layout id for the current portlet
	 */
	function deletePortlet(layoutid,column)
	{
		if (confirm("Are you sure you want to remove this portlet?"))
		{
			document.location = document.location.pathname + "?todelete="+layoutid+"&column=" + column;
        }

		noWait();
	}

	/**************************************************************************************************************
	 * FUNCTIONS SPECIFIC TO FAVORITE APPLICATIONS PORTLET
	 **************************************************************************************************************/

	/**
	 * Loads the main page for the selected application
	 *
	 * @param	appname		name of the application to load
	 */
	function gotoApp(appname)
	{
		if(appname == "reports")
			document.location = "../reports/reportlaunch.jsp"
		else
			document.location = document.location.pathname + "?actions=newapp&appname=" + appname;
	}



	/**************************************************************************************************************
	 * FUNCTIONS SPECIFIC TO INBOX PORTLET
	 **************************************************************************************************************/

	/**
	 * Calls the routing functionality for the selected application
	 *
	 * @param	app				the related application
	 * @param	wfid            WFASSIGNMENT Id
	 * @param	assignid		assignment id
	 * @param	newsite			site name
	 */
	function routeInbox(app,wfid,assignid,newsite)
	{

		document.location = document.location.pathname + "?actions=inbox&appname=" + app+"&wfid="+wfid+"&assignid="+assignid+"&newsite="+newsite;

		noWait();
	}

	/**
	 * Calls the routing functionality for the selected application
	 *
	 * @param	app				the related application
	 * @param	wfid            WFASSIGNMENT Id
	 * @param	assignid		assignment id
	 * @param	newsite			site name
	 */
	function gotoInboxRecord(app,wfid,newsite)
	{

		document.location = document.location.pathname + "?actions=inbox&appname=" + app+"&wfid="+wfid+"&newsite="+newsite;

		noWait();
	}

	/**
	 * Scrolls to next or previous 5 records in the inbox list
	 *
	 * @param	NorP			next or previous
	 * @param	start           start index
	 * @param	end				end index
	 */
	function scrollData(NorP,forPorlet,layoutId)
	{
		var scrollto =  passScrollValue();

		document.location = document.location.pathname + "?scroll="+NorP+"&"+forPorlet+"="+layoutId+"&scrollto="+scrollto;

		noWait();
	}

	/**************************************************************************************************************
	 * FUNCTIONS SPECIFIC TO KPI GRAPH PORTLET
	 **************************************************************************************************************/


	/**
	 * Calls the funcionality to update the selected KPI
	 *
	 * @param	kpiId				current KPI Id
	 */
	function updateKPI(portletid)
	{
		var scrollto =  passScrollValue();

		document.location = document.location.pathname + "?updatekpifor="+portletid+"&scrollto="+scrollto;

		noWait();
	}

	/**
	 * Loads the main page for the selected aaction
	 *
	 * @param	appname		name of the application to load
	 */
	function gotoReport(reportName,folder)
	{
				document.location = "../reports/reportlaunch.jsp?mroRepName="+reportName+"&mroApp="+folder+"&mroReport=overview";
	}


	/**
	 * Goes into KPI App to view the current KPI
	 *
	 * @param	appname		name of the application to load
	 */
	function openKPI(kpiName)
	{
		document.location = "../../app/kpi/main.jsp?selectkpi="+kpiName;
	}


	function setHiddenFrameField(field, value)
	{
		var hiddenFrame = getHiddenFrame();
		var component = hiddenFrame.document.getElementById(field);

		if (component != null)
		{
			// if field is there, set it
			component.value = value;
		}
		else
		{
			// if field is not there, add it and set it
			var html = "<input type='hidden' name='" + field + "' value='" + value + "'>"
			hiddenFrame.document.dynamicForm.insertAdjacentHTML("beforeEnd", html);
		}
	}

	function getHiddenFrame()
	{
		return top.document.frames("ddframe");
	}

	function submitHiddenForm()
	{
		var hiddenFrame = getHiddenFrame();
		hiddenFrame.document.dynamicForm.submit();
	}


	/**************************************************************************************************************
	 * FUNCTIONS SPECIFIC TO Generic PORTLET
	 **************************************************************************************************************/

	/**
	 * Loads the main page for the selected aaction
	 *
	 * @param	appname		name of the application to load
	 */
	function gotoRecord(sAppName,sBookmarkKey)
	{
		document.location = "../../app/"+sAppName+"/main.jsp?actions=bookmarkkey&key="+sBookmarkKey;
	}


	/**************************************************************************************************************
	 * FUNCTIONS GENERAL TO NAVBAR
	 **************************************************************************************************************/

	function changeContent()
	{
		//document.location = document.location.pathname + "?actions=newapp&appname=scconfig";
		document.location = document.location.pathname+ "?configuresc=true";
	}

	function signOut()
	{
		document.location = "../../common/system/logout.jsp";
	}

	//Gets the scroll value
	function passScrollValue()
	{
		 var scrollValue = (typeof document.getElementsByTagName('body')[0] != 'undefined') ? 	document.getElementsByTagName('body')[0].scrollTop : (typeof window.PageYOffset != 'undefined') ? window.PageYOffset : null;

		 return  scrollValue;

	}