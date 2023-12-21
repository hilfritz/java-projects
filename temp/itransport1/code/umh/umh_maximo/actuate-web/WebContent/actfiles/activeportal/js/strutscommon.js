/*
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.

 */

/**
 *
 */
function struts_syncRequest(sContext, sFQExecName, sServerURL, sVolume, isExecutable)
{
	fileExtension = getFileExtension(sFQExecName).toUpperCase(); // server return upper case

	if ("DOX" == fileExtension) 
	{
		openPopupWindow(sContext+'/query/create.do?dataSourceName='+sFQExecName,
			'AcWizardWindow',700,540,'status, scrollbars, resizable');	
	}
	else if ("DOV" == fileExtension)
	{
		openPopupWindow(sContext+'/query/execute.do?dataSourceName='+sFQExecName,
			'AcWizardWindow',700,540,'status, scrollbars, resizable');	
	}
	else if ( isExecutable.toLowerCase() == "true" || "ROV" == fileExtension )
	{
		sURI = sContext + "/executereport.do?jobType=sync&inputfile=" + encode(sFQExecName)
			 + "&serverURL=" + encode(sServerURL)
			 + "&volume=" + encode(sVolume);
		window.location.href = sURI;
	}
	else
	{
		sURI = sContext + "/executedocument.do?jobType=sync&name=" + encode(sFQExecName)
			 + "&serverURL=" + encode(sServerURL)
			 + "&volume=" + encode(sVolume);
		window.location.href = sURI;
	}
}

/**
 *
 */
function struts_viewJobDetail(sContext, sServerURL, sVolume, sJobID, sOptionalAdditionalParams)
{
	sURI = sContext + "/getjobdetails.do?jobID="+sJobID + "&serverURL=" + encode(sServerURL) + "&volume=" + encode(sVolume);
	if (sOptionalAdditionalParams != null)
	{
		iEqual = sOptionalAdditionalParams.indexOf("=");
		if (iEqual == -1)
		{
			sURI += "&" + encode(sOptionalAdditionalParams);
		}
		else
		{
			sURI += "&" + sOptionalAdditionalParams.substring(0, iEqual) + "=" + encode(sOptionalAdditionalParams.substring(iEqual + 1));
		}
	}
	window.location.href = sURI;
}

/**
 *
 */
function struts_cancelRequest(sContext, sServerURL, sVolume, sJobID, sJobState)
{
	sURI = sContext + "/canceljob.do"
	 + "?serverURL=" + encode(sServerURL)
	 + "&volume=" + encode(sVolume)
	 + "&jobID=" + sJobID
	 + "&jobState=" + sJobState;
	window.location.href = sURI;
}

/**
 *
 */
function struts_viewDocument(sContext, sFQFileName, sServerURL, sVolume, sViewNewBrowserWindow, sFileID, bVerifiedROV)
{
	var sUrl = "";
	var sBrowserNewWindowName = "";
	if (sViewNewBrowserWindow == null) sViewNewBrowserWindow = "false";
	sFileExtension = getFileExtension(sFQFileName);

	sDecompose = (sFileExtension.toUpperCase() == "ROW"
			   || sFileExtension.toUpperCase() == "RPW"
			   || sFileExtension.toUpperCase() == "SQW")
		? "&returnContents=true" : ""; // HARDCODED LIST OF COMPOUND DOCS

	if ((sFileExtension.toUpperCase() != "ROI") &&
		(sFileExtension.toUpperCase() != "DOI")) // DOWNLOAD ANYTHING THAT'S NOT AN ROI
	{
		sObjectReference = (sFileID == null) ? "name=" + encode(sFQFileName) : "fileid=" + encode(sFileID);
		if (sViewNewBrowserWindow == 'true')
		{
			sBrowserNewWindowName = "__view" + (new Date()).getUTCMilliseconds();
			sUrl = sContext + "/servlet/DownloadFile?" + sObjectReference + "&serverURL=" + encode(sServerURL) + "&volume=" + encode(sVolume) + sDecompose;
			openNewDefaultWindow(sUrl, sBrowserNewWindowName);
		} else
		{
			window.location.href = sContext + "/servlet/DownloadFile?" + sObjectReference + "&serverURL=" + encode(sServerURL) + "&volume=" + encode(sVolume) + sDecompose;
		}
	}
	else // VIEW ROI'S IN DHTML VIEWING FRAMEWORK
	{
		sObjectReference = (sFileID == null) ? "name=" + encode(sFQFileName) : "id=" + encode(sFileID);
		if(sViewNewBrowserWindow == 'true')
		{
			sBrowserNewWindowName = "__view" + (new Date()).getUTCMilliseconds();
			sUrl = sContext + "/viewer/viewframeset.jsp?" + sObjectReference + "&serverURL=" + encode(sServerURL) + "&volume=" + encode(sVolume) + sDecompose + "&closex=true";
			openNewDefaultWindow(sUrl, sBrowserNewWindowName);
		}
		else
		{
			window.location.href = sContext + "/viewer/viewframeset.jsp?" + sObjectReference + "&serverURL=" + encode(sServerURL) + "&volume=" + encode(sVolume) + sDecompose;
		}
	}
}


/**
 *
 */
function struts_deleteJobCompletionNotice(sContext, sServerURL, sVolume, sJobID, sJobState, sAdditionalParams)
{
	sURI = sContext + "/deletejobnotice.do"
	 + "?serverURL=" + encode(sServerURL)
	 + "&volume=" + encode(sVolume)
	 + "&jobID=" + sJobID
	 + "&jobState=" + sJobState;

	if (sAdditionalParams != null)
	{
		iEqual = sAdditionalParams.indexOf("=");
		if (iEqual == -1)
		{
			sURI += "&" + encode(sAdditionalParams);
		}
		else
		{
			sURI += "&" + sAdditionalParams.substring(0, iEqual) + "=" + encode(sAdditionalParams.substring(iEqual + 1));
		}
	}

	window.location.href = sURI;
}


/**
 *
 */
function struts_deleteJob(sContext, sServerURL, sVolume, sJobID, sJobState)
{
	sURI = sContext + "/deletejob.do"
	 + "?serverURL=" + encode(sServerURL)
	 + "&volume=" + encode(sVolume)
	 + "&jobID=" + sJobID
	 + "&jobState=" + sJobState;

	window.location.href = sURI;
}

/**
 *
 */
function struts_deleteFile(sContext, sFQFileName, sServerURL, sVolume)
{
	sQuestion = "Are you sure you want to delete the file {0}?";
	sConfirmMessage = messageFormat(sQuestion, new Array(sFQFileName));
	if (confirm(sConfirmMessage))
	{
		window.location.href = sContext + "/deletefile.do?name=" + encode(sFQFileName) + "&serverURL=" + encode(sServerURL) + "&volume=" + encode(sVolume);
	}
}

function initializeSE(forwardLocation)
{
	if ('1' == readCookie('AcSe')) {
		var serverURL = readCookie('serverURL');
		if (serverURL != 'null')
			forwardLocation += '?serverURL='+serverURL;
		window.location = forwardLocation;
	}
}