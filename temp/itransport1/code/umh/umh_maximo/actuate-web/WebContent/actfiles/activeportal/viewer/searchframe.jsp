<%--	
	Actuate Corporation	
	Copyright (C) 2003
	
	Viewer > Search > Search Result Page

--%>
<%@ page contentType="text/html; charset=utf-8"
	import="
		java.util.Locale,
		java.util.Hashtable,
		java.util.LinkedList,
		java.util.Properties,
		java.util.Enumeration,
		com.actuate.reportcast.dstruct.SearchResult"

	errorPage="../errors/error.jsp"
%>

<%-- TAG LIBRARIES ------------------------------------------------------- --%>
<%@ taglib uri="/struts-bean" prefix="bean" %>
<%@ taglib uri="/struts-html" prefix="html" %>
<%@ taglib uri="/struts-logic" prefix="logic" %>

<jsp:useBean id="dphBean" scope="page" class="com.actuate.reportcast.utils.DefaultParamHandler" />
<jsp:setProperty name="dphBean" property="request" value="<%= request %>" />

<%-- GATHER AUTHENTICATION CREDENTIALS AT THE TOP OF ALL LEVEL 0 PAGES --%>
<%@ include file="/authenticate.jsp" %>
<% if (sAuthID == null) return; %>

<%-- DECLARE ANY RESOURCE BUNDLES USED IN THIS PAGE --%>
<%@ taglib uri="/i18n" prefix="i18n" %>
<%@ taglib uri="/viewer" prefix="viewer"%>
<%@ taglib uri="/common" prefix="common"%>

<%
	StringBuffer sFwdURLBuf = new StringBuffer();
	sFwdURLBuf.append(paramBean.createQueryString("id", false));
	//sFwdURL += paramBean.createQueryString("id", false);
	if (paramBean.exists("id"))
	{
		sFwdURLBuf.append(paramBean.createQueryString("name", true));
	}
	else
	{
		sFwdURLBuf.append(paramBean.createQueryString("name", false));
	}
	String sFwdURL = sFwdURLBuf.toString();

	String sId = dphBean.getParameter("id");
	String sName = dphBean.getParameter("name");
	String strConnectionHandle = paramBean.getParameter("connectionhandle");

	String sVersionId = StaticFuncs.getVersionFromFilename(sName);
	sName = StaticFuncs.stripVersionNumber(dphBean.getParameter("name"));

	String sOutputName = dphBean.getParameter("outputname");
	String sType = StaticFuncs.getFileExtension(sName);

	String sFormatType = dphBean.getParameter("format");
	if (sFormatType == null) sFormatType = "XMLDisplay";

	String sHits = dphBean.getParameter("hits");
	String sStartingPoint = dphBean.getParameter("startingpoint");
	
	Hashtable htSearchSelectParam = dphBean.getSearchParameters();
	
	Hashtable htSelectParam = (Hashtable) htSearchSelectParam.get("selectlist");
	Hashtable htSelectType = (Hashtable) htSearchSelectParam.get("selecttype");
	LinkedList llSelectParam = (LinkedList) htSearchSelectParam.get("llselectlist");
	
	Hashtable htSearchParam = (Hashtable) htSearchSelectParam.get("searchlist");
	Hashtable htSearchType = (Hashtable) htSearchSelectParam.get("searchtype");
	LinkedList llSearchParam = (LinkedList) htSearchSelectParam.get("llsearchlist");

	boolean isAbsent = (htSearchParam.isEmpty() && htSelectParam.isEmpty());
	
	String sEnablecolumnheaders	= dphBean.getParameter("enablecolumnheaders");
	String sUsequotedelimiter	= dphBean.getParameter("usequotedelimiter");
	
%>

<%-- --------------------------------------------------------------------- --%>

<viewer:searchReport authID="<%= sAuthID.trim() %>" volume="<%= sVolume %>"
	serverURL="<%= sServerURL %>" locale="<%= acLocale %>"
	timeZone="<%= tzTimeZone %>" connectionHandle="<%= strConnectionHandle %>"
	id="<%= sId %>" name="<%= sName %>" type="<%= sType %>" 
	version="<%= sVersionId %>" format="<%= sFormatType %>" 
	startingPoint="<%= sStartingPoint %>" hits="<%= sHits %>"
	enableColumnHeaders="<%= sEnablecolumnheaders %>"
	useQuoteDelimiter="<%= sUsequotedelimiter %>">
	
<%
	if (!isAbsent)
	{
		if (!htSelectParam.isEmpty())
		{
			%>
			<viewer:componentIdentifierList name="SelectList">
			<%
			int itr = 0;
			while (itr < llSelectParam.size())
			{
				String sParamId = (String)llSelectParam.get(itr);
				itr++;

				String sParamType = (String)htSelectType.get(sParamId);
				if ("id".equalsIgnoreCase(sParamType))
				{
					%>
					<viewer:componentIdentifier id="<%= sParamId.trim() %>"/>
					<%
				}
				else
				{
					%>
					<viewer:componentIdentifier name="<%= sParamId.trim() %>"/>
					<%
				}
			}
			%>
			</viewer:componentIdentifierList>
			<%
		}

		if (!htSearchParam.isEmpty())
		{
			%>
			<viewer:componentList name="SearchList" >
			<%
			int itr = 0;
			while (itr < llSearchParam.size())
			{
				String sParamId = (String)llSearchParam.get(itr);
				itr++;

				String sParamValue = (String)htSearchParam.get(sParamId);
				String sParamType = (String)htSearchType.get(sParamId);
				if ("id".equalsIgnoreCase(sParamType))
				{
					%>
					<viewer:component id="<%= sParamId.trim() %>" value="<%= sParamValue %>" />
					<%
				}
				else
				{
					%>
					<viewer:component name="<%= sParamId.trim() %>" value="<%= sParamValue %>" />
					<%
				}
			}
			%>
			</viewer:componentList>
			<%
		}
	}
%>
</viewer:searchReport>
<%

		if (errorSearchReport != null)
		{
			errorSearchReport.setProperty("clienterrsource", "Custom JSP Tag");
			errorSearchReport.setProperty("clientrequest", "searchReport");
			if(sName != null)
			{
				errorSearchReport.setProperty("item", sName);
			}
			errorSearchReport.setProperty("operation", "RETRIEVE SearchResult");
			ErrorObject eo = errorSearchReport;
			%>
			<script src="../js/help.js"></script>
			<%@ include file="/errors/detail.jsp" %>
			<%
			return;
		}

		%>
		<viewer:getFormats authID="<%= sAuthID %>" volume="<%= sVolume %>" serverURL="<%= sServerURL %>" locale="<%= acLocale %>"
			timeZone="<%= tzTimeZone %>" id="<%= sId %>" name="<%= sName %>" type="<%= sType %>" version="<%= sVersionId %>"
			formatType="2" connectionHandle="<%= strConnectionHandle %>" />
		<%

		if (errorFormats != null)
		{
			errorFormats.setProperty("clienterrsource", "Custom JSP Tag");
			errorFormats.setProperty("clientrequest", "getFormats");
			if(sName != null)
			{
				errorFormats.setProperty("item", sName);
			}
			errorFormats.setProperty("operation", "RETRIEVE FORMATS");
			ErrorObject eo = errorFormats;
			%>
			<script src="../js/help.js"></script>
			<%@ include file="/errors/detail.jsp" %>
			<%
			return;
		}

		if (sFormatType != null && !sFormatType.equalsIgnoreCase("XMLDisplay"))
		{
			%>
			<%= analysisResult %>
			<%
			return;
		}

		int iStartHitNumber = 0;
		int iNumberOfHitsOnPage = 0;

		try	{
			iStartHitNumber = Integer.parseInt(sStartingPoint);
		} catch (Exception ex)
		{
			iStartHitNumber = 0;
		}

		try	{
			iNumberOfHitsOnPage = Integer.parseInt(sHits);
		} catch (Exception ex)
		{
			iNumberOfHitsOnPage = 20;
			if (sHits == null)
			{
				iStartHitNumber = 0;
			}
		}

		int iEndHitNumber = searchResult.getHits().intValue();
		int iTotalNumberOfHits = searchResult.getNumberOfEntries().intValue();
		int iEndCurrentHit = iStartHitNumber + iTotalNumberOfHits;
		String CommandName = "searchReport";
		%>

<html>

	<head>
				<meta http-equiv="Content-Type" content="text/html; charset=unicode">
				<meta http-equiv="Pragma" content="no-cache">
				<meta http-equiv="Cache-Control" content="no-cache">
				<meta http-equiv="Expires" content="-1">
				<LINK href="<html:rewrite page="/css/allstyles.css"/>" type="text/css" rel="stylesheet">
				
				<script language="javascript" src='../js/encoder.js'></script>
				<script language="javascript" src='../js/search.js'></script>
				<script language="javascript" src='../js/array.js'></script>
				<script language="javascript" src='../js/layer.js'></script>
				<script language="javascript" src='../js/cookie.js'></script>
				<script language="javascript" src='../js/browsertype.js'></script>
	
				<script>
					var js_ObjectURL = "<%= sFwdURL %>";
					var hiddenFormStr ="";
				</script>

				<script language="javascript">
					ns4 = (document.layers)? true:false;

					var sServerURL = "<%= StaticFuncs.jsEncode(sServerURL) %>";
					var sVolume = "<%= StaticFuncs.jsEncode(sVolume) %>";
					var complParams = "serverURL="+encode(sServerURL)+"&volume="+encode(sVolume);

					var g_documentString	= "";
					var g_startHitNumber	= <%= iStartHitNumber %>;
					var g_endHitNumber		= g_startHitNumber + <%= iTotalNumberOfHits %>;
					var g_totalNumberOfHits = <%= iEndHitNumber %>;
					var g_searchTipURL      = "../<%= sHelpBase%>" + "wwhelp.htm?single=true&context=jsp_viewer&topic=ViewingFramework_search";

					// g_amountHitsPerPage is the number of search results which get display per page.
					// If the total number of matches exceeds this the user will need to use
					// the previous/next links on the results page to move through the results.
					// The value is set from viewframeset.jsp and can be changed if needed.

					var g_amountHitsPerPage = (eval('parent.g_amountSearchHitsPerPage'))
						? parent.g_amountSearchHitsPerPage
						: <%= iNumberOfHitsOnPage %>;

					var g_selectedDownloadFormat =  "CSV";
					var g_resultSetNavigationLine = "";
					var g_changeSearchButtonLine = "";
					var g_downloadAsButtonLine = ""
					var blankPage = "blanknav.html";

					var searchToolbarPage = "searchtoolbar.jsp?serverURL=<%= StaticFuncs.encode(sServerURL) %>&volume=<%= StaticFuncs.encode(sVolume) %>";
					var inViewFrameset = (eval('parent.g_inViewFrameset') || parent.g_inViewFrameset == true) ? true : false

					var searchForm  = "hiddenSearchForm";
					<%
					if (CommandName.equalsIgnoreCase("submitSearch"))
					{
						%>
						var extractForm = "hiddenExtractResultsForm";
						<%
					}
					else if (CommandName.equalsIgnoreCase("searchReport"))
					{
						%>
						var extractForm = "hiddenExtractResultsForm";
						<%
					}
					else
					{
						%>
							alert("<bean:message key="TXT_UNEXPECTED_DIRECTIVE" arg0="<%= CommandName %>"/>);
						<%
					}
					%>

					var isAnalysisSupported = false;
					var showAnalysisButton = true;
					var theAnalysisWindow = null;
					var analysisFormat    = "ANALYSIS";
					var winName = "";

					/**
					 *
					 */
					function addToDocument(str)
					{
						g_documentString += str + "\n";
					}

					/**
					 *
					 */
					function writeDocument()
					{
						document.write(g_documentString);
					}

					/**
					 *
					 */
					function submitExtractForm(formPointer)
					{
						if (isAnalysisSupported && !showAnalysisButton && g_selectedDownloadFormat == analysisFormat)
						{
							submitAnalysisForm(formPointer);
							return;
						}
						else
						{
							<%
							if (CommandName.equalsIgnoreCase("submitSearch"))
							{
								%>
								formPointer.searchFormat.value = g_selectedDownloadFormat;
								<%
							}
							else if (CommandName.equalsIgnoreCase("searchReport"))
							{
								%>
								formPointer.format.value = g_selectedDownloadFormat;
								<%
							}
							else
							{
								%>
									alert("<bean:message key="TXT_UNEXPECTED_DIRECTIVE" arg0="<%= CommandName %>"/>);
									return;
								<%
							}
							%>

							var browser = navigator.userAgent;
							if( browser.lastIndexOf("IE 4") != -1 )
							{
								formPointer.target = "_blank";
							}
							formPointer.target = "_top";
							formPointer.submit();
							return;
						}
					}

					/**
					 *
					 */
					function submitAnalysisForm(formPointer)
					{
						<%
						if (CommandName.equalsIgnoreCase("submitSearch"))
						{
							%>
							formPointer.searchFormat.value = analysisFormat;
							<%
						}
						else if (CommandName.equalsIgnoreCase("searchReport"))
						{
							%>
							formPointer.format.value = analysisFormat;
							<%
						}
						else
						{
							%>
								alert("<bean:message key="TXT_UNEXPECTED_DIRECTIVE" arg0="<%= CommandName %>"/>);
							<%
						}
						%>

						var todayDate = new Date();
						var unique_num = (Math.abs(todayDate.getTime()));
						g_windowName = "ANALYSIS" + unique_num.toString();
						theAnalysisWindow = window.open( blankPage , g_windowName, "toolbar=no,resizable=yes,height=580,width=780, scrollbars=yes" );
						theAnalysisWindow.opener = this;
						theAnalysisWindow.focus();
						formPointer.target = g_windowName;
						formPointer.submit();
						return;
					}

					/**
					 *
					 */
					function gotoPreviousResults()
					{
						var newStartPoint = g_startHitNumber - g_amountHitsPerPage;
						if ( newStartPoint < 0 )
						{
							newStartPoint = 0;
						}

						if ( newStartPoint != g_startHitNumber )
							getChunkOfSearchResults(newStartPoint);
					}

					/**
					 *
					 */
					function gotoNextResults()
					{
						if (g_endHitNumber <= g_totalNumberOfHits) getChunkOfSearchResults(g_endHitNumber);
					}

					/**
					 *
					 */
					function gotoStartOfResults()
					{
						var newStartPoint = 0;
						if ( newStartPoint != g_startHitNumber ) getChunkOfSearchResults(newStartPoint);
					}

					/**
					 *
					 */
					function onLoad()
					{
						if (!inViewFrameset) return;
						parent.g_searchOpen		= true;
						parent.g_searchResults	= true;
						parent.g_searchInitiated = false;

						var reportFrame	= eval( 'parent.frames.reportframe' );
						parent.g_inSearchRequestForm = false;
						if (parent.frames.searchtoolbar && parent.frames.searchtoolbar.searchToolbarLoaded)
						{
							parent.frames.searchtoolbar.enableSearchToolbar();
						}
					}

					/**
					 *
					 */
					function onUnload()
					{
						if (!inViewFrameset)
							return;

						parent.g_searchOpen		= true;
						parent.g_searchResults	= false;
					}

					/**
					 *
					 */
					function handleLinkClick(objectUrl, componentID, connectionHandle, outputName)
					{
						if (!inViewFrameset) return;
						var scalingFactorValue = readCookie("scalingFactor");
						if (scalingFactorValue == "")
						{
							scalingFactorValue = "100";
						}

						var url = "../servlet/ViewPage?"+ complParams +"&"+ objectUrl + "&format=DHTML&componentid=" + componentID + "&scalingFactor=" + scalingFactorValue;
						if (connectionHandle != null) url += "&connectionHandle=" + connectionHandle;
						if (outputName != null) url += "&outputName=" + encode(outputName);
						var reportFrame	= eval('parent.frames.reportframe');
						var toolbar = eval('parent.frames.toolbarframe');
						if (!ns4) parent.frames.searchtoolbar.disableSearchToolbar();

						if (reportFrame)
						{
							if (toolbar && !ns4)
							{
								toolbar.disableToolBarButtons();
							}
							reportFrame.location.replace(url);
						}
					}

					/**
					 *
					 */
					function handleFormatChange(form)
					{
						g_selectedDownloadFormat = form.format.options[form.format.selectedIndex].value;
					}

					/**
					 *
					 */
					function showSearchRequestForm()
					{
						if (!inViewFrameset) return;
						parent.g_searchResults = false;
						var url = "requestsearch.jsp?"+ js_ObjectURL;
						location.replace(url);
						parent.frames.searchtoolbar.location.replace( searchToolbarPage );
					}

					/**
					 *
					 */
					function getChunkOfSearchResults(newStartPoint)
					{
						var formPointer = document.hiddenSearchForm;
						formPointer.startingpoint.value = newStartPoint;
						formPointer.hits.value = g_amountHitsPerPage;
						<%
						if (CommandName.equalsIgnoreCase("searchReport"))
						{
							%>
							formPointer.format.value = 'XMLDisplay';
							formPointer.target="";
							<%
						}
						%>
						formPointer.submit();
					}

					<%
					if (CommandName.equalsIgnoreCase("submitSearch"))
					{
						%>

						/**
						 *
						 */
						function createSearchForm(formName, bExtractForm)
						{
							var actionStr = "";//"$(ObjectURL)";
							var varFields;

							if (bExtractForm == true)
							{
								actionStr + ="../servlet/DownloadSearchResult";
								varFields = "<input TYPE='hidden' NAME='searchFormat' VALUE=''>";
							}
							else
							{
								actionStr += "?submitSearch" + parent.g_escapedObjectID;
								varFields  = "<input TYPE='hidden' NAME='startingpoint' VALUE=''>";
								varFields += "<input TYPE='hidden' NAME='amount' VALUE='" + g_amountHitsPerPage + "'>";
							}

							var str = "<form name='" + formName + "' ";

							if (bExtractForm && g_browserType.postedDataLostGettingCSV) {
								str += "method='get' ";
							}
							else {
								str += "method='post' ";
							}
							str		+= "action='" + actionStr + "'>";

							if (bExtractForm && g_browserType.postedDataLostGettingCSV) {
								str += "<input type='hidden' name='extractSearchResults' value=''>";
							}
							str     += varFields;

							var value;
							str += "<input type='hidden' name='" + $(ComponentID) + "' ";
							value = "controlname=$(ControlName)";
							value += "&searchvalue=$(SearchValue)";
							value += "&selected=$(Selected)";
							if (bExtractForm && g_browserType.postedDataLostGettingCSV) value = encode(value);
							str += "value=\"" + value + "\">";
							str += "</form>";
							addToDocument(str);
						}
						<%
					}
					else if (CommandName.equalsIgnoreCase("searchReport"))
					{
						%>

						/**
						 *
						 */
						function createSearchReportForm(formName, bExtractForm)
						{
							var actionStr = "";
							if (bExtractForm)
							{
								actionStr += "../servlet/DownloadSearchResult";
							}
							else
							{
								actionStr += "searchframe.jsp";
							}

							var str = "<form name='" + formName + "' ";

							if (bExtractForm && g_browserType.postedDataLostGettingCSV)
							{
								str += "method='get' ";
							}
							else
							{
								str += "method='post' ";
							}
							if (bExtractForm)
							{
								str +="target='_top' ";
							}
							str += " action='" + actionStr + "'>";

							/******************************END *************************/
							if (bExtractForm)
							{
								str += "<input type='hidden' name='startingpoint' value='0'>";
								str += "<input TYPE='hidden' name='hits' value='" + g_totalNumberOfHits + "'>";
							}
							else
							{
								str += "<input type='hidden' name='startingpoint' value='<%= StaticFuncs.formValueEncode(dphBean.getParameter("startingpoint")) %>'>";
								str += "<input TYPE='hidden' name='hits' value='<%= StaticFuncs.formValueEncode(dphBean.getParameter("hits")) %>'>";
							}
							str += "<input TYPE='hidden' name='format' value='<%= StaticFuncs.formValueEncode(dphBean.getParameter("format")) %>'>";
							<%
							Enumeration eParameters = request.getParameterNames();
							while (eParameters.hasMoreElements())
							{
								String sParameterName = (String) eParameters.nextElement();
								if (sParameterName.equalsIgnoreCase("format") || sParameterName.equalsIgnoreCase("startingpoint") || sParameterName.equalsIgnoreCase("hits")) continue;
								%>
								str += "<input TYPE='hidden' NAME='<%= sParameterName %>' VALUE='<%= StaticFuncs.formValueEncode(dphBean.getParameter(sParameterName)) %>'>";
								<%
							}
							%>
							str += "</FORM>";

							addToDocument(str);
							hiddenFormStr = str;
						}
						<%
					}
					else
					{
					%>
						alert("<bean:message key="TXT_UNEXPECTED_DIRECTIVE" arg0="<%= CommandName %>"/>);
					<%
					}
					%>

				</script>

				
	</head>

	<body class='searchresultlink' bgcolor='white' onLoad='onLoad()' onUnload='onUnload()'>
				<script>

					addToDocument("<font face='sans-serif'>");
					addToDocument("<P><bean:message key="TXT_SMART_SEARCH" arg0="<%= String.valueOf(searchResult.getHits()) %>"/></P>");
					addToDocument("<P></P>");

					if (g_totalNumberOfHits > 0)
					{
						if (g_startHitNumber > g_totalNumberOfHits)
						{
							addToDocument("<p>Go to the <a class='searchresultlink' href='javascript:gotoStartOfResults()'><B>Start</B></A> of the result set.</P>");
						}
						g_resultSetNavigationLine += "<table><tr><td nowrap>";

						if (g_startHitNumber != 0)
						{
							g_resultSetNavigationLine += "<a class='searchresultlink' href='javascript:gotoPreviousResults()'><B><bean:message key="BTN_SEARCH_PREV" /></B></A>";
						}
						else
						{
							g_resultSetNavigationLine += "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
						}
						g_resultSetNavigationLine += "</td>";

						if (g_startHitNumber < g_endHitNumber)
						{
							g_resultSetNavigationLine +="<TD NOWRAP><bean:message key="TXT_SEARCH_RESULT2"
									arg0="<%= String.valueOf(iStartHitNumber + 1) %>"
									arg1="<%= String.valueOf(iEndCurrentHit) %>"/>";
						}
						else if (g_startHitNumber == g_endHitNumber)
						{
							g_resultSetNavigationLine += "<TD NOWRAP><bean:message key="TXT_SEARCH_RESULT1"
									arg0="<%= String.valueOf(iStartHitNumber + 1) %>"
								/>";
						}
						g_resultSetNavigationLine += "&nbsp;&nbsp</TD>";

						g_resultSetNavigationLine += "<TD NOWRAP>";

						if (g_startHitNumber <= g_endHitNumber  &&  g_endHitNumber < g_totalNumberOfHits)
						{
							g_resultSetNavigationLine += "<A class='searchresultlink' HREF='javascript:gotoNextResults()'><B><bean:message key="BTN_SEARCH_NEXT" /></B></A>";
						}
						else
						{
							g_resultSetNavigationLine += "&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;";
						}
						g_resultSetNavigationLine += "</TD></TR></TABLE>";

						addToDocument(g_resultSetNavigationLine);
					}

					addToDocument("<TABLE BORDER='0' CELLPADDING='0' CELLSPACING='5'>");

					<%
					LinkedList llTHResult = searchResult.getTHResult();
					for (int i = 0; i < llTHResult.size(); i++)
					{
						Properties pr = (Properties)llTHResult.get(i);
						if (i == 0)
						{
							%>
							addToDocument("<TR>");
							addToDocument("<TD WIDTH='8'>&nbsp;</TD>");
							<%
						}
						%>
						addToDocument("<TD NOWRAP><strong><%= StaticFuncs.convertUTF8toUCS2(pr.getProperty("value")) %></strong></TD>");
						<%
						if( i==llTHResult.size() - 1)
						{
							%>
							addToDocument("<TD WIDTH='8'>&nbsp;</TD>");
							addToDocument("</TR>");
							<%
						}
					}
					%>

					////////////////////////////////////////////// End of selected Result Fields //////////////////////////////////////////////

					addToDocument("<TR>");
					addToDocument("<TD>&nbsp;</TD>");
					addToDocument("</TR>");

					////////////////////////////////////////////// Result Hits //////////////////////////////////////////////
					// The search result URL  (objURL) may contain a multibyte character whose second byte character is a
					// backslash.  The backslash will be unescaped by the IE browser when it is passed into a JavaScript
					// function. Detect the backslash before going into the function and add another backslash in front of it
					// to escape it twice.  We only do this for IE browsers since that's where the problem exists.

					<%
					LinkedList llResult = searchResult.getSearchResult();
					int ctrResult = 1;
					String sCH = (strConnectionHandle != null && !strConnectionHandle.equals("")) ? ", \"" + StaticFuncs.encode(strConnectionHandle) + "\"" : "";
					String sON = (sName != null) ? ", \"" + StaticFuncs.encode(sName) + "\"" : null;
					sON = (sON == null && sOutputName != null) ? ", \"" + StaticFuncs.encode(sOutputName) + "\"" : "";

					while(ctrResult < llResult.size())
					{
						for(int j = 0; j < llTHResult.size(); j++)
						{
							if (j == 0)
							{
								%>
								addToDocument("<TR>");
								addToDocument("<TD>&nbsp;</TD>");
								<%
							}

							Properties pr = (Properties)llResult.get(ctrResult);
							String sValue = pr.getProperty("value");
							if (sValue == null || sValue.length() == 0)
							{
								%>
								var displayStr = "<Null>";
								<%
							}
							else
							{
								%>
								var displayStr = "<%= StaticFuncs.jsEncode(StaticFuncs.convertUTF8toUCS2(sValue)) %>";
								<%
							}
							%>

							var objURL = js_ObjectURL;
							var compID =  "<%= pr.getProperty("id") %>";
							var linkClickStr = "<A class='searchresultlink' onClick='handleLinkClick(";
							linkClickStr += '"' + objURL + '", "' + compID + '"<%= sCH %><%= sON %>); return false';
							linkClickStr += "' HREF='$(hrefLinkError)'>";

							addToDocument("<TD>");
							if (compID != "0")
							{
								addToDocument(linkClickStr + htmlEncode(displayStr) + "</A>");
							}
							else
							{
								addToDocument(htmlEncode(displayStr));
							}

							addToDocument("</TD>");
							<%
							if (j == llTHResult.size() - 1)
							{
								%>
								addToDocument("<TD>&nbsp;</TD>");
								addToDocument("</TR>");
								<%
							}
							ctrResult++;
						}
						ctrResult ++;
					}
					%>

					addToDocument("<TR>");
					addToDocument("<TD WIDTH='8'>&nbsp;</TD>");
					addToDocument("</TR>");
					addToDocument("</TABLE>");
					addToDocument("<BR>");

					<%
					for (int i = 0; i < llFormats.size(); i ++)
					{
						String sValue = (String) llFormats.get(i);
						if (sValue.equalsIgnoreCase("analysis"))
						{
							%>
							isAnalysisSupported = true;
							<%
							break;
						}
					}
					%>

					if (g_totalNumberOfHits > 0)
					{
						addToDocument(g_resultSetNavigationLine);
					}

					g_changeSearchButtonLine = "<FORM NAME='newSearchForm'><TABLE><TR><TD NOWRAP>";
					g_changeSearchButtonLine += "<input TYPE='button' VALUE='"+"<bean:message key="BTN_NEW_SEARCH" />"+"' BORDER=0 ONCLICK='showSearchRequestForm()'>";

					if (isAnalysisSupported && showAnalysisButton && g_totalNumberOfHits > 0)
					{
						g_changeSearchButtonLine += "<TD NOWRAP>&nbsp;</TD>";
						g_changeSearchButtonLine += "<TD NOWRAP><input TYPE='button' VALUE='"+"<bean:message key="BTN_ANALYSIS" />"+"' BORDER=0 ONCLICK='submitAnalysisForm(eval(extractForm))'></TD>";
					}

					g_changeSearchButtonLine += "</TD></TR></TABLE></FORM>";
					addToDocument(g_changeSearchButtonLine);
					addToDocument("</FONT>");

					if ( g_totalNumberOfHits )
					{
						g_downloadAsButtonLine =  "<FORM NAME='downloadSearchForm'>";
						g_downloadAsButtonLine += "<TABLE><TR>";
						g_downloadAsButtonLine += "<TD NOWRAP><bean:message key="TXT_DOWNLOAD_SEARCH_RES" /></TD>";
						g_downloadAsButtonLine += "<TD>&nbsp;</TD>";
						g_downloadAsButtonLine += "<TR><TD NOWRAP>";
						g_downloadAsButtonLine += "<SELECT NAME='format' onChange ='handleFormatChange(document.downloadSearchForm)'>";
						g_downloadAsButtonLine += "<OPTION VALUE='CSV' SELECTED><bean:message key="OPTION_CSV" />";
						g_downloadAsButtonLine += "<OPTION VALUE='UNCSV'><bean:message key="OPTION_UCSV" />";
						g_downloadAsButtonLine += "<OPTION VALUE='TSV'><bean:message key="OPTION_TSV" />";
						g_downloadAsButtonLine += "<OPTION VALUE='UNTSV'><bean:message key="OPTION_UTSV" />";
						g_downloadAsButtonLine += "<OPTION VALUE='EXCEL'><bean:message key="OPTION_EXCEL" />";
						if (isAnalysisSupported && !showAnalysisButton)
						{
							g_downloadAsButtonLine += "<OPTION VALUE='ANALYSIS'>Analysis";
						}
						g_downloadAsButtonLine += "</SELECT>";
						g_downloadAsButtonLine += "<input TYPE='button' VALUE='"+"<bean:message key="BTN_GO" />"+"' BORDER=0 ONCLICK='submitExtractForm(eval(extractForm))'>";
						g_downloadAsButtonLine += "</TD>";
						g_downloadAsButtonLine += "<TD>&nbsp;</TD></TR></TABLE>";
						g_downloadAsButtonLine += "</FORM>";
						addToDocument(g_downloadAsButtonLine);
					}

					// Form that will be used for the next/prev link click actions and the download action.
					<%
					if (CommandName.equalsIgnoreCase("submitSearch"))
					{
						%>
						createSearchForm("hiddenSearchForm", false);		// Used for Prev/Next link
						createSearchForm("hiddenExtractResultsForm", true); // Used for CSV, TAB and ANALYSIS formats.
						<%
					}
					else if (CommandName.equalsIgnoreCase("searchReport"))
					{
						%>
						createSearchReportForm("hiddenSearchForm",false);
						createSearchReportForm("hiddenExtractResultsForm",true);
						<%
					}
					else
					{
						%>
						alert("<bean:message key="TXT_UNEXPECTED_DIRECTIVE" arg0="<%= CommandName %>"/>");
						<%
					}
					%>

					writeDocument();

				</script>
	</body>
</html>
