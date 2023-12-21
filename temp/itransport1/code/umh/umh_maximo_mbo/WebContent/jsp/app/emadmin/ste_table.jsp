
<script type="text/javascript">
<!--
/* http://www.alistapart.com/articles/zebratables/ */
function removeClassName (elem, className) {
	elem.className = elem.className.replace(className, "").trim();
}

function addCSSClass (elem, className) {
	removeClassName (elem, className);
	elem.className = (elem.className + " " + className).trim();
}

String.prototype.trim = function() {
	return this.replace( /^\s+|\s+$/, "" );
}

function stripedTable() {
	if (document.getElementById && document.getElementsByTagName) {  
		var allTables = document.getElementsByTagName('table');
		if (!allTables) { return; }

		for (var i = 0; i < allTables.length; i++) {
			if (allTables[i].className.match(/[\w\s ]*scrollTable[\w\s ]*/)) {
				var trs = allTables[i].getElementsByTagName("tr");
				for (var j = 0; j < trs.length; j++) {
					removeClassName(trs[j], 'alternateRow');
					addCSSClass(trs[j], 'normalRow');
				}
				for (var k = 0; k < trs.length; k += 2) {
					removeClassName(trs[k], 'normalRow');
					addCSSClass(trs[k], 'alternateRow');
				}
			}
		}
	}
}

window.onload = function() { stripedTable(); }
-->
</script>
<style type="text/css">
<!--

/* define height and width of scrollable area. Add 16px to width for scrollbar          */
div.tableContainer {
	clear: both;
	border: 1px solid #963;
	height: 285px;
	overflow: auto;
	width: 760px
}

/* Reset overflow value to hidden for all non-IE browsers. */
html>body div.tableContainer {
	overflow: hidden;
	width: 756px
}

/* define width of table. IE browsers only                 */
div.tableContainer table {
	float: left;
	width: 740px
}

/* define width of table. Add 16px to width for scrollbar.           */
/* All other non-IE browsers.                                        */
html>body div.tableContainer table {
	width: 756px
}

/* set table header to a fixed position. WinIE 6.x only                                       */
/* In WinIE 6.x, any element with a position property set to relative and is a child of       */
/* an element that has an overflow property set, the relative value translates into fixed.    */
/* Ex: parent element DIV with a class of tableContainer has an overflow property set to auto */
thead.fixedHeader tr {
	position: relative
}

/* set THEAD element to have block level attributes. All other non-IE browsers            */
/* this enables overflow to work on TBODY element. All other non-IE, non-Mozilla browsers */
html>body thead.fixedHeader tr {
	display: block
}

/* make the TH elements pretty */
thead.fixedHeader th {
	background: #C96;
	border-left: 1px solid #EB8;
	border-right: 1px solid #B74;
	border-top: 1px solid #EB8;
	font-weight: normal;
	padding: 4px 3px;
	text-align: left
}

/* make the A elements pretty. makes for nice clickable headers                */
thead.fixedHeader a, thead.fixedHeader a:link, thead.fixedHeader a:visited {
	color: #FFF;
	display: block;
	text-decoration: none;
	width: 100%
}

/* make the A elements pretty. makes for nice clickable headers                */
/* WARNING: swapping the background on hover may cause problems in WinIE 6.x   */
thead.fixedHeader a:hover {
	color: #FFF;
	display: block;
	text-decoration: underline;
	width: 100%
}

/* define the table content to be scrollable                                              */
/* set TBODY element to have block level attributes. All other non-IE browsers            */
/* this enables overflow to work on TBODY element. All other non-IE, non-Mozilla browsers */
/* induced side effect is that child TDs no longer accept width: auto                     */
html>body tbody.scrollContent {
	display: block;
	height: 262px;
	overflow: auto;
	width: 100%
}

/* make TD elements pretty. Provide alternating classes for striping the table */
/* http://www.alistapart.com/articles/zebratables/                             */
tbody.scrollContent td, tbody.scrollContent tr.normalRow td {
	background: #FFF;
	border-bottom: 1px solid #EEE;
	border-left: 1px solid #EEE;
	border-right: 1px solid #AAA;
	border-top: 1px solid #AAA;
	padding: 2px 3px
}

tbody.scrollContent tr.alternateRow td {
	background: #EEE;
	border-bottom: 1px solid #EEE;
	border-left: 1px solid #EEE;
	border-right: 1px solid #AAA;
	border-top: 1px solid #AAA;
	padding: 2px 3px
}

/* define width of TH elements: 1st, 2nd, and 3rd respectively.          */
/* Add 16px to last TH for scrollbar padding. All other non-IE browsers. */
/* http://www.w3.org/TR/REC-CSS2/selector.html#adjacent-selectors        */
html>body thead.fixedHeader th {
	width: 200px
}

html>body thead.fixedHeader th + th {
	width: 240px
}

html>body thead.fixedHeader th + th + th {
	width: 316px
}

/* define width of TD elements: 1st, 2nd, and 3rd respectively.          */
/* All other non-IE browsers.                                            */
/* http://www.w3.org/TR/REC-CSS2/selector.html#adjacent-selectors        */
html>body tbody.scrollContent td {
	width: 200px
}

html>body tbody.scrollContent td + td {
	width: 240px
}

html>body tbody.scrollContent td + td + td {
	width: 300px
}



/* Main Frame Table */
.MFTableHeader {font-family:Arial,Verdana, Helvetica, sans-serif;font-size: 11px;font-weight:Bold;color: #333333; background-color: #D1D1D1}

.MFTableContentRowEven {  font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #C8E3FF }
.MFTableContentRowEven a:link{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowEven a:visited{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowEven a:active{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowEven a:hover{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}

.MFTableContentRowOdd {  font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #333333; background-color: #FFFFFF }
.MFTableContentRowOdd a:link{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowOdd a:visited{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowOdd a:active{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowOdd a:hover{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}

.MFTableContentRowEvenBold {  font-family: Arial, Verdana, Helvetica,sans-serif;font-weight:Bold; font-size: 11px; color: #333333; background-color: #C8E3FF }
.MFTableContentRowEvenBold a:link{	font-weight: normal;color:#0066FF;text-decoration:underline;}
.MFTableContentRowEvenBold a:visited{	font-weight: normal;color:#0066FF;text-decoration:underline;}
.MFTableContentRowEvenBold a:active{	font-weight: normal;color:#0066FF;text-decoration:underline;}
.MFTableContentRowEvenBold a:hover{	font-weight: normal;color:#0066FF;text-decoration:underline;}
.MFTableContentRowEvenRed { font-weight: Bold; font-size: 11px; color:#FF0000; font-family: Arial, Verdana, Helvetica, sans-serif;  background-color: #C8E3FF }


.MFTableContentRowOddBold {  font-family: Arial, Verdana, Helvetica, sans-serif;font-weight: Bold; font-size: 11px; color: #333333; background-color: #99CCFF }
.MFTableContentRowOddBold a:link{	font-weight:normal;color:#0066FF;text-decoration:underline;}
.MFTableContentRowOddBold a:visited{	font-weight: normal;	color:#0066FF;text-decoration:underline;}
.MFTableContentRowOddBold a:active{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowOddBold a:hover{	font-weight: normal;	color:#0066FF;	text-decoration:underline;}
.MFTableContentRowOddRed {  font-weight: Bold; font-size: 11px; color:#FF0000 ;font-family: Arial, Verdana, Helvetica, sans-serif;  background-color: #99CCFF }

/* Main Frame Object like: Radio Button,Check Box,Text Area etc..*/
.MFBackToTopText {  font-family:  Arial, Verdana, Helvetica, sans-serif; font-size: 10px; color: #999999}
.MFTBRadioButton {  font-family:  Arial, Verdana, Helvetica, sans-serif; color: #333333}
.MFTBCheckBox {  font-family:  Arial, Verdana, Helvetica, sans-serif; color: #333333}
.MFTBDropDown {  font-family:  Arial, Verdana, Helvetica, sans-serif; color: #333333}
.MFTBTextField {  font-family:  Arial, Verdana, Helvetica, sans-serif; color: #333333}
.MFTBTextArea {  font-family:  Arial, Verdana, Helvetica, sans-serif; color: #333333}

.MFToolsText {  font-family: Arial, Verdana, Helvetica, sans-serif; font-size: 11px; color: #FF6600}
-->
</style>



