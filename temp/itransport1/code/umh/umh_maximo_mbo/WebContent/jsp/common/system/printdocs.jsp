<!-- begin jsp\common\system\printdocs.jsp. -->
<%-- 
*********************************************************************************************************
Name: printdocs.jsp
		
Page to print report and linked documents

Copyright 2002 MRO Software, Inc.
*********************************************************************************************************
--%>
 
<%@ page buffer="128kb" autoFlush="false" errorPage="../../common/system/error.jsp"
         import="psdi.jsp.beans.*, psdi.jsp.common.*, psdi.jsp.util.* , psdi.mbo.* , psdi.util.*"%>

<%@ include file="../../common/system/header.jsp" %>
<psdi:handlerequest classname="psdi.jsp.common.PrintDocsHandler" />

<html>
<head>
<title>MAXIMO - Print Documents</title>
	<link rel=stylesheet type="text/css" href="../../css/power.css">    
</head>


<body onunload="unloadWindow()">


<script language=jscript>


<%
	Vector printList = (Vector)session.getValue("PRINT_LIST");
	String rtnPage = (String)((SAContext.get(request)).get("printdocsrtnpage"));
	
	// change the following value to use a new report error page
	session.putValue("reporterrorpage", "/resources/defaults/reporterror.pdf");

	out.println("documentList = new Array(" + printList.size() + ");");
		
	// loop through each doc and generate javascript array of documents to print
	for (int i = 0; i < printList.size(); i ++)
	{
		String document = (String)printList.elementAt(i);
		out.println("documentList[" + i + "] = \"" + document + "\";");
	}
%>


var printWindow;
var printTimer;
var timerCount = 0;
var errorString = "";
var curDoc = 0;
var printStatus = new Array(documentList.length);



function setStatus(index, value)
{
	printStatus[index] = value;
}

function unloadWindow()
{
	window.status = "Printing Complete";
}

var dots="."

function onPrintTimer()
{
	// timer is used to print next doc and limit wait period to 30 seconds per document
	if(curDoc==0)
		timerLimit = 1000
	else
		timerLimit = 30
	timerCount ++;

	dots=dots+"."
	
	if(curDoc < documentList.length)
		window.status="Printing Document #"+(parseInt(curDoc)+1)+" " + dots

	// see if print has been called on child window (status = 1)
	if (printStatus[curDoc] == 1) 
	{
		printNextDoc();
	}
	// print timed out
	else if (timerCount >= timerLimit) 
	{
		errorString = errorString + "Could not print document " + (curDoc + 1).toString() + "\n"
		printNextDoc();
	}

}

function printNextDoc()
{
	window.clearInterval(printTimer);
	curDoc++;
	timerCount = 0;
	if (curDoc < documentList.length) 
	{
		setTimeout("printCurDoc()",1000);
		dots="."
	}
	else 
	{
		window.status="Done!"
		if (printWindow != null)
			setTimeout("printWindow.close()", 4000);
		if (errorString != "")
			alert ("Printed with errors: \n\n" + errorString);
		setTimeout("document.location='<%=rtnPage%>'", 4000);
	}
}


function printCurDoc()
{

	// if doc is a report then let pdf page handle it
	if (documentList[curDoc].indexOf(".rox") > 0) {
		printWindow.navigate("../../common/system/printacrobat.jsp?vectorindex=" + curDoc.toString());
	}
	// if doc is a pdf then let pdf page handle it
	else if (documentList[curDoc].indexOf(".pdf") > 0) {
		printWindow.navigate("../../common/system/printpdf.jsp?vectorindex=" + curDoc.toString());
	}
	// just open doc with print page to print the document
	else {
		printWindow.navigate("../../common/system/printother.jsp?vectorindex=" + curDoc.toString());
	}
	// set up a timer to handle printing timeouts
 
   	printTimer = window.setInterval("onPrintTimer()", 1000);
	
}


// javascript function to print all documents.  loops through above documentList array
function printAllDocs()
{
	// the first document will be a report if reports are present.  we want to print reports in a seperate
	// window because they are most likely to fail, which can cause the entire print process to fail.  if the

	curDoc = 0;

	// if there are still docs left, print them
	if (curDoc < documentList.length) {
		printWindow = window.open();
		printCurDoc();
	}
}


// javascript function called when user clicks ok
function ok()
{
	printAllDocs();
}


</script>


<psdi:dialogtitle title="Print with Attachments" />

<%@ include file="../../common/system/menubar.jsp" %>

<form name="mainForm" method="post" action="../../common/system/printdocs.jsp">
<psdi:grid id="grid1" border="true">
	
<br>
<Center>
	<b><%=printList.size()%></b> &nbsp;documents will be printed.<br>
	The printed documents will include a detail report plus all of the documents flagged<br>
	to be printed in the attachment/registration process.  <br>
	This set of documents will be printed for each of your selected records.
</center>
<!-- Note: in the below <a> tag if user wants to change the height or width of the grid box then also
     modify the left and top position of the <a> tag so that it overlays the OK button. -->

		<a href="javascript:ok();" class="button" style="position:absolute;top:94;left:798;z-index:1">&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;OK&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;&nbsp;</a>

		<psdi:grid id="Tblbuttons1"  buttons="2" form="mainForm" >
			<psdi:button text=" " name="ok" buttonlink="javascript:noWait();" /> 
			<psdi:button text="Cancel" name="cancel" /> 
		</psdi:grid>

</psdi:grid>

</form>
</body>
</html>
 
<%@ include file="../../common/system/footer.jsp" %>	


<!-- end jsp\common\system\printdocs.jsp. -->

