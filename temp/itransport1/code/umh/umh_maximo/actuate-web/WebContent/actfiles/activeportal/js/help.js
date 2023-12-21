/*
 *	@author 	Actuate Corporation
 *				Copyright (C) 2001 Actuate Corporation. All rights reserved.
 *	@version	1.0
 */

//This is global variable which holds the 'src' for the help link.
//This is a workaround to bring up the context sensitive help in NS4
var slink = "";

/**
 * This function is called when the mouse pointer brought over 
 * the Help link provided in the index.jsp pages. The function
 * changes the 'src' of the document.link[] object to bring the 
 * Context Sensitive help page.
 * This is a workaround to bring up the context sensitive help 
 * in NS4 
 */
function changeSrc()
{
	if (document.layers)
	{
		document.links[0].href = slink;
	}
}

/**
 *
 */
function attachHelp(sHelpBase, sTopic, dDoc)
{
	if (sHelpBase == "null" || document == null) return;

	sLink = "../" + sHelpBase + "wwhelp.htm?single=true&context=active_portal&topic=" + sTopic;
	if (document.all)
	{
		if (document.anchors("helpHyperlink") == null) return;
		document.anchors("helpHyperlink").href = sLink;
	}
	else if (!document.layers)
	{
		if (document.anchors["helpHyperlink"] == null) return;
		document.anchors["helpHyperlink"].href = sLink;
	}
	else if (document.layers)
	{
		slink = sLink;
	}
}

