var FIRST_DATA_ROW = 3;

var currentTable = null;

var VALID = 0;
var UPDATE_ROW = 1;
var UPDATE_ALL = 2;
var EMPTY = 3;

function tableDefaultAction(buttonname, inFormName)
{
	if (event.keyCode == 13 && event.srcElement.tagName != "A")
	{
		if(event.srcElement.type && (event.srcElement.type == 'image' || event.srcElement.type == 'textarea'))
		{
			if (fromProcessKey)
			{
				fromProcessKey = false;
				event.cancelBubble = true;
				event.returnValue=false;
			}
			return;
		}

		var button = null;
		if (tableObject != null)
		{
			if(event.srcElement.tagName == "INPUT"  && event.srcElement.id == "qf_field")
			{
				button = document.getElementById(tableObject + 'doqf');
				curInputFocus = event.srcElement;
			}
			else
			{
				var theDetails = document.getElementById(tableObject + "_details");
				if (theDetails != null && theDetails.style.display != 'none')
				{
					button = document.getElementById(buttonname);
				}
			}
		}

		if (button == null && inFormName != null)
		{
			button=document.getElementById(inFormName + "_default_hidden")
			if(button==null)
			{
				button=document.getElementById("page_default_hidden")
			}
		}
		if (delayClick(button, event.srcElement) || fromProcessKey)
		{
			fromProcessKey = false;
			event.cancelBubble = true;
			event.returnValue=false;
		}
	}
}

function countRows( tableName )
{
	showWait();
	var msg = applet.countRows(tableName);
	if (msg != "")
	{
		alert(msg);
	}
	noWait();
}

function showException(rtn, delay)
{
	if(rtn != APPLETDO_NOTHING)
		alert(applet.getExceptionString());
	else
	{
		var msg = applet.getNavBarMsg();
		var navMsg = document.getElementById("navbarmsg");
		if (navMsg != null)
		{
			navMsg.focus();
			navMsg.innerText=msg;
		}
	}
	doingTableAction = false;
	if (delay)
		window.setTimeout("noWait()",1);
	else
		noWait();
}

function sortTable(tableName, col, colIndex)
{
	var rtn = applet.sortTable(tableName, col, false);
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}

	if (rtn == APPLETEXECUTED)
	{
		
		var table = document.getElementById(tableName);
		var row = table.rows(0);
		var cell = row.cells(colIndex);
		var imgs = cell.all('_tablesort');
		if (imgs == null)
		{
			noWait();
			return;
		}
		
		var image =  imgs;
		if (imgs.length)
			image = imgs[0];
		
		if (image.name == "CLR")
		{
			image.src = "../../images/sort_arrow_asc.gif";
			image.name = "ASC";
			image.alt = sortdesc;
			image.style.display = "inline";
		}
		else if (image.name == "ASC")
		{
			image.src = "../../images/sort_arrow_desc.gif";
			image.name = "DESC";
			image.alt = sortclr;
		}
		else
		{
			image.name = "CLR";
			image.style.display = "none";
		}

		for (var i = 0; i < row.cells.length; i++)
		{
			if (i != colIndex)
			{
				imgs = row.cells(i).all('_tablesort');

				if (imgs == null)
					continue;

				image =  imgs;
				if (imgs.length)
					image = imgs[0];

				if (image != null)
				{
					image.style.display = "none"
					image.name = "CLR";
				}
			}
		}
		rebuildTable(tableName, true);
		refreshPage(tableName);
	}
	else
	{
		showException(rtn, true);
	}
}


function showHideDetails(tableName, row, detailCol, currentRow, alwaySelected)
{
	if (alwaySelected && currentRow == row)
	{
		noWait();
		return
	}
	
	var details = document.getElementById(tableName + "_details");
	if (currentRow == row && details != null && details.style.display != 'none')
	{
		closeDetails(tableName, currentRow, detailCol);
		return;
	}
	
	var rtn = applet.tableAction("showhidedetails", tableName, row, '');

	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{
		var table = document.getElementById(tableName);
		if (currentRow == row)
		{
			var openImage = table.rows[row].cells[detailCol].firstChild.firstChild;
			var closedImage = openImage.nextSibling;
			closedImage.style.display = 'none';
			openImage.style.display = 'inline';
			if (details != null)
				details.style.display = 'inline';
			var tableButtons = document.getElementById(tableName + "_buttons");
			if (tableButtons != null)
				tableButtons.style.display =  'none';
			window.setTimeout("setTableFocus('" + tableName + "', " + row + ")",1);
		}
		else
		{
			noWait();
 		 	var theRow = table.rows[row];
 			highlightRow(table, tableName, theRow, true, currentRow);
			if (details != null)
			{
				details.style.display = (applet.areDetailsOpen(tableName) ? 'inline' : 'none');
				var tableButtons = document.getElementById(tableName + "_buttons");
				if (tableButtons != null)
					tableButtons.style.display = ((details.style.display == 'none') ? 'inline' : 'none');
			}
		}
		window.setTimeout("scrollTableIntoView('" + tableName + "')", 1);
	}
	else
	{
		showException(rtn, true);
	}
}

function tableSetValue(component, varType, tableName, row)
{
   	var theTable = document.getElementById(tableName);
   	if (theTable.rows(row).onclick == null)
   	{
		eval(tableName + "_curRow=" + row);
   	}

	setValue(component, varType, row);
}

function highlightRow(table, tableName, inRow, noCheck, currentRow)
{
	var index = inRow.rowIndex;
	if (index == currentRow)
	{
		doingTableAction = false;
		return;
	}
	else
	{
		showWait();
			
		if (currentRow > -1 && event != null && event.srcElement.tagName == "TD")
		{
			var span = table.rows(currentRow).cells(event.srcElement.cellIndex).firstChild;
			if (span != null && span.id == '_MX' && span.firstChild.type=="text")
			{
				curInputFocus = span.firstChild;
			}
		}
		var rtn = applet.tableAction("highlightrow", tableName, index, '');

		if (rtn == APPLETTIMEOUT)
		{
			window.location = applet.getLoginPath();
			return;
		}
		else if (rtn == APPLETEXECUTED)
		{
			if (currentRow >= 0)
			{
				swapRows(table, tableName, inRow, currentRow, true)
				window.setTimeout("updateScrollbar(null,'" + tableName + "', true ," + index + ")",1);
			}
			else
			{
				rebuildTable(tableName, false);
			}
			refreshPage(tableName);
		}
		else
		{
			if(rtn != APPLETDO_NOTHING)
				alert(applet.getExceptionString());
			setTableFocus(tableName, currentRow);
			window.setTimeout("noWait()",1);
		}
	}
}

function updateScrollbar(theTable, tableName, justRowChange, currentRow)
{
	if(theTable == null)
   		theTable = currentTable;
	if(theTable == null)
   		theTable = document.getElementById(tableName);

	var moreRows = applet.moreRows(tableName);
	var startRow = applet.getStartRow(tableName);
	var rowcount = applet.getRowCount(tableName);

	if (currentRow == -1 && rowcount > 0)
	{
		//do nothing scrolled to a new page of rows
	}
	else
	{
		var nxtrowon = document.getElementById(tableName + "nxtrowon");
		var nxtrowoff = document.getElementById(tableName + "nxtrowoff");
		if (nxtrowon != null && nxtrowoff != null)
		{
			if ( rowcount > 0  && (moreRows == 'true' || currentRow < (rowcount + (FIRST_DATA_ROW -1))) )
			{
				nxtrowon.style.display="inline";
				nxtrowoff.style.display="none";
			}
			else
			{
				nxtrowon.style.display="none";
				nxtrowoff.style.display="inline";
			}
		}

		var prvrowon = document.getElementById(tableName + "prvrowon");
		var prvrowoff = document.getElementById(tableName + "prvrowoff");
		if (prvrowon != null && prvrowoff != null)
		{
			if (currentRow > FIRST_DATA_ROW || (startRow > 0 && currentRow == FIRST_DATA_ROW))
			{
				prvrowon.style.display="inline";
				prvrowoff.style.display="none";
			}
			else
			{
				prvrowon.style.display="none";
				prvrowoff.style.display="inline";
			}
		}
		if (justRowChange)
		{
			return;
		}
	}

	var msgcell = document.getElementById(tableName + "scrmsg");
	var msg = applet.getScrollMessage(tableName);
	if (msg.length != 0)
		msgcell.innerHTML= msg;

	var srcnxton = document.getElementById(tableName + "scrnxton");
	var srcnxtoff = document.getElementById(tableName + "scrnxtoff");
	if (moreRows == 'true')
	{
		srcnxton.style.display="inline";
		srcnxtoff.style.display="none";
	}
	else
	{
		srcnxton.style.display="none";
		srcnxtoff.style.display="inline";
	}

	var srcprvon = document.getElementById(tableName + "scrprvon");
	var srcprvoff = document.getElementById(tableName + "scrprvoff");
	if (startRow > 0)
	{
		srcprvon.style.display="inline";
		srcprvoff.style.display="none";
	}
	else
	{
		srcprvon.style.display="none";
		srcprvoff.style.display="inline";
	}

	var tableTitle = document.getElementById(tableName+"title");
	if (tableTitle != null)
	{
		var newtitle = applet.getTitle(tableName);
		if (newtitle.length == 0 || newtitle == "null" || newtitle == "&nbsp;")
		{
			tableTitle.innerHTML = "&nbsp;";
		}
		else if (newtitle != tableTitle.innerHTML)
		{
			tableTitle.innerHTML = applet.getTitle(tableName);
		}
	}

	var counton = document.getElementById(tableName + "counton");
	var countoff = document.getElementById(tableName + "countoff");
	if (counton != null && countoff != null)
	{
		if (rowcount > 0)
		{
			counton.style.display="inline";
			countoff.style.display="none";
		}
		else
		{
			counton.style.display="none";
			countoff.style.display="inline";
		}
	}
}

function refreshCurrentRows()
{
	var rtn = applet.tableAction('refreshcurrentrows', 'ALL', -1, '');
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{
		for (var i = 0; i < tableList.length; i ++)
		{
			if (applet.getDataStatus(tableList[i]) == VALID)
				continue
			else
			{
				refreshRow(tableList[i], -1);
				setDivHeight(tableList[i]);
			}
		}
	}
	else
	{
		showException(rtn, true);
	}

	doFieldInits()
}


function refreshRow(tableName, rowIndex)
{
	var table = document.getElementById(tableName);
	if (table == null)
		return;

	if (rowIndex < 0)
	{
		rowIndex  = eval(tableName + "_curRow");
		if (rowIndex < 0)
			return
	}
	var cols = table.rows[0].cells.length;
	var row = table.rows[rowIndex];
	var rowData = applet.getRowData(tableName, rowIndex);

	if (rowData != null)
		var colData = rowData.split("\t");
	else
		return;

	row.className = colData[0];

	for (var j = 0; j < cols; j++)
	{
		if (row.cells(j).all('_MX'))
		{
			continue;
		}
		row.cells(j).innerHTML = colData[j + 1];
	}
}

function rebuildTables(tableName)
{
	if (tableList.length > 1 || (tableName == null && tableList.length > 0))
	{
		for (var i = 0; i < tableList.length; i ++)
		{
			if (tableList[i] == tableName)
			{
				continue;
			}
			switch (applet.getDataStatus(tableList[i]))
			{
				case VALID:
					continue;
				case UPDATE_ROW:
					refreshRow(tableList[i], -1);
					break;
				default:
					rebuildTable(tableList[i], false);
			}
		}
	}
	doFieldInits()
}

function rebuildTable(tableName, clearInputs)
{
	var table = document.getElementById(tableName);
	if (table == null)
		return;

	if (applet.isTableEmpty(tableName))
	{
		if (table.rows(FIRST_DATA_ROW - 1).style.display != "none")
			return;
		for (var x = FIRST_DATA_ROW; x < table.rows.length; x++)
		{
			table.rows(x).style.display="none";
		}
		table.rows(FIRST_DATA_ROW - 1).style.display="inline";
		var theDetails = document.getElementById(tableName + "_details");

	   	if (theDetails != null)
	   	{
	   		theDetails.style.display = "none";
			var tableButtons = document.getElementById(tableName + "_buttons");
			if (tableButtons != null)
				tableButtons.style.display = "inline";
		}
		eval(tableName + "_curRow=-1");
	}
	else
	{
		table.rows(FIRST_DATA_ROW-1).style.display="none";
		var cols = table.rows[0].cells.length;
		var rowcount = applet.getRowCount(tableName);
		var startrow = FIRST_DATA_ROW;
		var lastrow =  rowcount + (FIRST_DATA_ROW - 1);


		var currentRow = -1;
		for (var i=startrow; i <= lastrow; i++)
		{
			var row =  table.rows(i);
			var rowData = applet.getRowData(tableName, i);
			if (rowData != null)
				var colData = rowData.split("\t");

			row.className = colData[0];
			if (row.className.substring(0,7) == "current")
			{
				currentRow = i;
			}
			for (var j = 0; j < cols; j++)
			{
				if (currentRow == i || j==0)
				{
					var span = row.cells(j).firstChild;
					if (span != null && span.id == '_MX')
					{
						if (clearInputs)
						{
							if (span.firstChild.type=="text")
								span.firstChild.value="";
							else
								span.firstChild.checked=false;
						}
						continue;
					}
				}
				row.cells(j).innerHTML = colData[j + 1];
			}
			var mscb = document.getElementById(tableName + "multi_" + i);
			if (mscb != null)
			{
				mscb.checked = (colData[cols+ 1] == "1")
			}
			if (currentRow == i)
			{
				var theDetails = document.getElementById(tableName + "_details");
				if (theDetails != null)
				{
					theDetails.style.display = (applet.areDetailsOpen(tableName) ? 'inline' : 'none');
					var tableButtons = document.getElementById(tableName + "_buttons");
					if (tableButtons != null)
						tableButtons.style.display = ((theDetails.style.display == 'none') ? 'inline' : 'none');
				}
			}
			row.style.display="inline";
		}
		eval(tableName + "_curRow=" + currentRow);
		for (var x=rowcount + FIRST_DATA_ROW; x < table.rows.length; x++)
		{
			table.rows(x).style.display="none";
			for (var k = 0; k < cols; k++)
			{
				table.rows(x).cells(k).innerHTML = "&nbsp;";
			}
		}
	}
	//table.style.visibility = "visible";
	setDivHeight(tableName);
	window.setTimeout("updateScrollbar(null,'" + tableName + "', false ," + currentRow + ")",1);
	applet.clearDataStatus(tableName);
}

function setTableFocus(tableName, rowIndex)
{
	if (tabpressed)
	{
		tabpressed = false;
		var table = document.getElementById(tableName);
		var row = table.rows[rowIndex];
		var cell = null;
		var focusObj = null
		if (shiftTab)
		{
			shiftTab = false;
			for (var x = row.cells.length -1; x >= 0; x--)
			{
				cell = row.cells[x];
				try
				{
					if (cell.firstChild.tagName == "SPAN")
						focusObj = cell.firstChild.firstChild;
					else
						focusObj = cell.firstChild;
					
					focusObj.focus();
					noWait();
					doingTableAction = false;
					return;
				}
				catch(e)
				{
					//do nothing
				}
			}
		}
		else
		{
			var cells = new Enumerator(row.cells);
			for (;!cells.atEnd();cells.moveNext())
			{
				try
				{
					cell = cells.item();
					if (cell.firstChild.tagName == "SPAN")
						focusObj = cell.firstChild.firstChild;
					else
						focusObj = cell.firstChild;
					focusObj.focus();
					noWait()
					doingTableAction = false;
					return;
				}
				catch(e)
				{
					//do nothing
				}
			}
		}
	}

	if (curInputFocus == null)
	{
		var theDetails = document.getElementById(tableName + "_details");
		if (theDetails != null && theDetails.style.display != "none")
		{
			eval( tableName + "SDF()");
			doingTableAction = false;
			noWait();
			return true;
		}
	}
	else 
	{
		if (curInputFocus.type && ((curInputFocus.type == 'text' && curInputFocus.readOnly) || (curInputFocus.type == 'checkbox' && curInputFocus.disabled)))
			curInputFocus = null;

		if (curInputFocus != null)
		{
			curInputFocus.focus()
			if (document.activeElement != curInputFocus)
			{
				window.setTimeout("document.getElementById('" + curInputFocus.id + "').focus();doingTableAction = false;", 1);
			}
			else
				doingTableAction = false;
			noWait();
			if (!doselect)
				window.setTimeout("document.getElementById('" + curInputFocus.id + "').select(); doselect=false;", 80);	
			curInputFocus = null;
			return true;
		}
	}

	if (rowIndex >= FIRST_DATA_ROW )
	{
		var table = document.getElementById(tableName);
		var row = table.rows[rowIndex];
		var cell = null;
		var focusObj = null
		var cells = new Enumerator(row.cells);
		var focusItem = null;

		for (;!cells.atEnd();cells.moveNext())
		{
			cell = cells.item();
			var span = cell.firstChild;
			if (span != null && span.id)
			{
				if (span.id == '_MX')
				{
					if (span.firstChild.type=="text" && !span.firstChild.readOnly)
					{
						span.firstChild.focus()
						if (document.activeElement != span.firstChild)
						{
							span.firstChild.focus()
						}
						doingTableAction = false;
						noWait();
						return;
					}
				}
				if (span.id == 'row_focus' && span.firstChild)
				{
					focusItem = span.firstChild;
				}
			}
		}
		if (focusItem != null)
		{
			focusItem.focus();
			if (document.activeElement != focusItem)
			{
				focusItem.focus();
			}
		}

	}
	doingTableAction = false;
	noWait();
}

function delaySelectRow(tableName, rowIndex)
{
	showWait();
	window.setTimeout("selectRow('" + tableName + "', " + rowIndex + ")", 1);
}

function selectRow(tableName, rowIndex)
{
	var table = document.getElementById(tableName);
	var row = table.rows[rowIndex];

   	if (row == null)
		return;

	var rtn = applet.tableAction("selectrow", tableName, row.rowIndex, '');

	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn != APPLETEXECUTED)
	{
		showException(rtn, true);
	}

	var selectAll = document.getElementById(tableName + "_SelectAll");
	var selectAll_Image = document.getElementById(tableName + "_SelectAll_image");

	if (selectAll != null)
	{
		var cBoxes = document.getElementsByName(tableName + "_multi");

		if (cBoxes && cBoxes.length)
		{
			for (var i = 0; i < cBoxes.length; i++)
			{
				if(cBoxes[i].parentElement.parentElement.parentElement.style.display=="none")
				{
					break;
				}
				if (!cBoxes[i].checked)
				{
					selectAll.checked = false;
					selectAll_Image.src=CB_UNCHECKED_IMAGE
					noWait();
					return;
				}
			}
			selectAll.checked = true;
			selectAll_Image.src=CB_CHECKED_IMAGE
		}
	}
	noWait();
}

function removeLastRow(table, row, dataStatus)
{
	var inputRow = table.rows[row];
	if (dataStatus == UPDATE_ALL)
	{
		var moreRows = (applet.moreRows(table.id) == 'true');
		if (!moreRows)
		{
			var dataRow = table.rows[row-1];
			inputRow.swapNode(dataRow);
		}
		var rowData = applet.getRowData(table.id, inputRow.rowIndex);
		if (rowData != null)
			var colData = rowData.split("\t");

		for (var j = 0; j < inputRow.cells.length; j++)
		{
			var span = inputRow.cells(j).firstChild;
			if (span != null && span.id == '_MX')
			{
				if (span.firstChild.type=="text")
					span.firstChild.value= (moreRows ? "" : dataRow.cells(j).innerText);
				else
					span.firstChild.checked=false;
			}
			else
			{
				inputRow.cells(j).innerHTML = colData[j + 1];
			}
		}
		if (!moreRows)
		{
			dataRow.style.display="none";
			eval(table.id + "_curRow=" + inputRow.rowIndex);
		}
	}
	else
	{
		inputRow.style.display="none";
		table.rows[FIRST_DATA_ROW - 1].style.display="inline";
		eval(table.id + "_curRow=-1");
	}
	setDivHeight(table.id);
	window.setTimeout("updateScrollbar(null,'" + table.id + "', false ," + row + ")",1);
}

function closeDetails(tableName, currentRow, detailCol)
{
	var rtn = applet.tableAction("closedetails", tableName, -1, '');
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{
		var dataStatus = applet.getDataStatus(tableName);

		var details = document.getElementById(tableName + "_details");
		details.style.display = 'none';

	   	var tableButtons = document.getElementById(tableName + "_buttons");
		if (tableButtons != null)
			tableButtons.style.display = "inline";

		var table = document.getElementById(tableName);
		if (dataStatus > 1)
		{
			removeLastRow(table, currentRow, dataStatus)
			refreshPage(tableName);
		}
		else
		{
			var openImage = table.rows[currentRow].cells[detailCol].firstChild.firstChild;
			var closedImage = openImage.nextSibling;
			closedImage.style.display = 'inline';
			openImage.style.display = 'none';
		}
		window.setTimeout("noWait()",1);
	}
	else
	{
		showException(rtn, true);
	}

}

var interval = null;

function scrollTableIntoView(tableName){

	var scrollIntoViewElement;
	scrollIntoViewElement = document.getElementById(tableName + "_details");
	if(scrollIntoViewElement!=null)
	{
		scrollIntoViewElement = scrollIntoViewElement.parentElement;
	}
	else
	{
		scrollIntoViewElement = document.getElementById(tableName + "_allDiv");
	}
	if(scrollIntoViewElement==null)
	{
		scrollIntoViewElement = document.getElementById(tableName);
	}
	if(scrollIntoViewElement!=null)
	{
		scrollIntoViewElement.scrollIntoView(false);
	}
}

function addrow(tableName, currentRow)
{
	var table = document.getElementById(tableName);
	if(table.rows[1].style.display != 'none' && table.rows[2].style.display != 'none')
	{
		toggleFilter(table);
	}
	
	if (currentRow < FIRST_DATA_ROW)
	{
		tableAction('addrow', tableName, -1, '');
		window.setTimeout("scrollTableIntoView('" + tableName + "')", 1);
		return;
	}

	var rtn = applet.tableAction('addrow', tableName, -1, '');
	var rowcount = applet.getRowCount(tableName);
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{
		var newRowIndex = table.rows.length - 1;
		if (newRowIndex > (rowcount + FIRST_DATA_ROW) -1)
			newRowIndex = (rowcount + FIRST_DATA_ROW) -1;

		if (newRowIndex != currentRow)
		{
			var newRow = table.rows[newRowIndex];
			newRow.style.display = 'inline';
			swapRows(table, tableName, newRow, currentRow, false);
		}
		else
			refreshRow(tableName, currentRow);

		var details = document.getElementById(tableName + "_details");
		if (details != null)
		{
			details.style.display = 'inline';

			var tableButtons = document.getElementById(tableName + "_buttons");
			if (tableButtons != null)
				tableButtons.style.display = "none";
		}
		setDivHeight(tableName);
		window.setTimeout("updateScrollbar(null,'" + tableName + "', false ," + newRowIndex + ")",1);
		refreshPage(tableName);
		window.setTimeout("scrollTableIntoView('" + tableName + "')", 1);
	}
	else
	{
		showException(rtn, false);
	}

}

function moveRow(tableaction, tableName, currentRow, clickMsg)
{
	var time = new Date().getTime();
	var table = document.getElementById(tableName);
	var inputName = null;
	var justRowArrows = true;

	var dataRow;
	var inputRow;

	if (currentRow >= 0)
	{
		if (tableaction == "nextrow")
		{
			if(currentRow < table.rows.length - 1)
			{
				if (table.rows[currentRow + 1].style.display == "none")
					return;
				highlightRow(table, tableName, table.rows[currentRow + 1], true, currentRow);
				return;
			}
		}
		else
		{
			if(currentRow > FIRST_DATA_ROW)
			{
				highlightRow(table, tableName, table.rows[currentRow - 1], true, currentRow);
				return;
			}
			else if (currentRow == FIRST_DATA_ROW && applet.getStartRow(tableName) == 0)
				return;
		}
	}
	var rtn = applet.tableAction(tableaction, tableName, currentRow, clickMsg);
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{
		rebuildTable(tableName, true)
		refreshPage(tableName);
	}
	else
	{
		if(rtn != APPLETDO_NOTHING)
			alert(applet.getExceptionString());
		setTableFocus(tableName, currentRow);
		window.setTimeout("noWait()",1);
	}
}

function tableAction(tableaction, tableName, row, clickMsg)
{
	var rtn = applet.tableAction(tableaction, tableName, row, clickMsg);
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{

		var msg = applet.getNavBarMsg();
		var navMsg = document.getElementById("navbarmsg");
		if (navMsg != null)
		{
			navMsg.focus();
			navMsg.innerText=msg;
		}
		rebuildTable(tableName, true);
		refreshPage(tableName);
	}
	else
	{
		showException(rtn, true);
	}
}

function markdelete(tableName, row, currentRow)
{
	var rtn = applet.tableAction("markdelete", tableName, row, '');

	if (row < 0 )
	{
		row = currentRow;
	}

	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn == APPLETEXECUTED)
	{
		var dataStatus = applet.getDataStatus(tableName)
		if (dataStatus == 1)
		{
			refreshRow(tableName, row);
		}
		else
		{
			var table = document.getElementById(tableName);
			removeLastRow(table, row, dataStatus);
		}
		if (row == currentRow)
		{
			var details = document.getElementById(tableName + "_details");
			if (details != null)
			{
				details.style.display = 'none';

				var tableButtons = document.getElementById(tableName + "_buttons");
				if (tableButtons != null)
					tableButtons.style.display = "inline";
			}
		}
		refreshPage(tableName);
	}
	else
	{
		showException(rtn, true);
	}

}

function setFilterWidths(inTable)
{
	for (var i = 0; i < inTable.rows(0).cells.length; i++)
	{
		var child = inTable.rows(1).cells(i).firstChild;
		if (child != null && child.tagName == "INPUT")
		{
			var saveWidth = inTable.rows(0).cells(i).width;
			if (saveWidth.length == 0)
				saveWidth = (inTable.rows(0).cells(i).offsetWidth - 3)
			inTable.rows(0).cells(i).width = saveWidth;
			child.style.pixelWidth = (inTable.rows(0).cells(i).offsetWidth - 10);
		}
	}


}

function tableFiltered(tableName)
{
	var filteredText = applet.hasTableBeenFiltered(tableName);
	var filtered = "none";
	if (filteredText == null || filteredText.length < 4)
	{
		var qf_clr = document.getElementById(tableName + "clrqf");
		if (qf_clr != null)
			filtered = qf_clr.style.display;
	}
	else if (filteredText == "true")
		filtered = "inline";
	return filtered;
}

function toggleFilter(inTable)
{
	var filtered = tableFiltered(inTable.id);
	if (inTable.rows(1).style.display!= "none")
	{
		inTable.rows(1).style.display="none";
		var qf_open = document.getElementById(inTable.id + "openqf");
		if (qf_open != null)
			qf_open.style.display="inline";
		var qf_close = document.getElementById(inTable.id + "closeqf");
		if (qf_close != null)
			qf_close.style.display="none";
		var qf_d1 = document.getElementById(inTable.id + "qf_d1");
		if (qf_d1 != null)
			qf_d1.style.display=filtered;
		var qf_find = document.getElementById(inTable.id + "doqf");
		if (qf_find != null)
			qf_find.style.display="none";
		var qf_clr = document.getElementById(inTable.id + "clrqf");
		if (qf_clr != null)
			qf_clr.style.display=filtered;
		var qf_d2 = document.getElementById(inTable.id + "qf_d2");
		if (qf_d2 != null)
			qf_d2.style.display="none";
		var qflabel = document.getElementById(inTable.id + "qflabel");
		if (qflabel != null)
			qflabel.title=qf_open.alt;
	}
	else
	{
		setFilterWidths(inTable);
		var qf_open = document.getElementById(inTable.id + "openqf");
		if (qf_open != null)
			qf_open.style.display="none";
		var qf_close = document.getElementById(inTable.id + "closeqf");
		if (qf_close != null)
			qf_close.style.display="inline";
		var qf_d1 = document.getElementById(inTable.id + "qf_d1");
		if (qf_d1 != null)
			qf_d1.style.display="inline";
		var qf_find = document.getElementById(inTable.id + "doqf");
		if (qf_find != null)
			qf_find.style.display="inline";
		var qf_d2 = document.getElementById(inTable.id + "qf_d2");
		if (qf_d2 != null)
			qf_d2.style.display=filtered;
		var qf_clr = document.getElementById(inTable.id + "clrqf");
		if (qf_clr != null)
			qf_clr.style.display=filtered;

		var qflabel = document.getElementById(inTable.id + "qflabel");
		if (qflabel != null)
			qflabel.title=qf_close.alt;
		inTable.rows(1).style.display="inline";
		for (var i = 0; i < inTable.rows(1).cells.length; i++)
		{
			var child = inTable.rows(1).cells(i).firstChild;
			if (child != null && child.tagName == "INPUT")
			{
				child.focus();
				break;
			}
		}
	}
	setDivHeight(inTable.id);
	doingTableAction = false;
	noWait();
}

function filterTable(inTable)
{
//	toggleQuickSearch(inTable);
	tableAction("filter", inTable.id, -1, '');
	var filtered = tableFiltered(inTable.id);

	var qf_d2 = document.getElementById(inTable.id + "qf_d2");
	if (qf_d2 != null)
		qf_d2.style.display=filtered;
	var qf_clr = document.getElementById(inTable.id + "clrqf");
	if (qf_clr != null)
		qf_clr.style.display=filtered;
}

function clearFilter(inTable)
{
//	toggleQuickSearch(inTable);
	tableAction("clearfilter", inTable.id, -1, '');
	var filtered = tableFiltered(inTable.id);
	var qf_d2 = document.getElementById(inTable.id + "qf_d2");
	if (qf_d2 != null)
		qf_d2.style.display=filtered;
	var qf_clr = document.getElementById(inTable.id + "clrqf");
	if (qf_clr != null)
		qf_clr.style.display=filtered;
}

function showTableHelp()
{
	var w = 360;
	var leftpos = "left="+(screen.width - (w + 10));
	openHelp(helpURL + "/tablehelp.htm", "width="+w+",height=700,top=0,"+leftpos+",toolbar=0,directories=0,status=0,menubar=0,scrollbars=1,resizable=1");
}

function openURL(url)
{
	url = URLDecode(url);
	var newWindow = window.open(url,'newWindow','left=100,top=100,height=500,width=800,location=no,status=yes,menubar=yes,scrollbars=yes,resizable=yes')
	newWindow.focus()
	noWait();
}
function URLDecode(psEncodeString) 
{
  // Create a regular expression to search all +s in the string
  var lsRegExp = /\+/g;
  // Return the decoded string
  return unescape(String(psEncodeString).replace(lsRegExp, " ")); 
}
function refreshPage(tableName)
{
	window.setTimeout("rebuildTables('" + tableName + "')",1);
	if(boundInputs)
	{
		window.setTimeout("updateFields(getFieldNames())", 1);
		window.setTimeout("setTableFocus('" + tableName + "', " + tableName + "_curRow)", 1);
	}
	else
	{
		window.setTimeout("doingTableAction = false;noWait()",1);
	}
}

function swapRows(table, tableName, inRow, currentRow, useData)
{
	var curRow = table.rows[currentRow];
	var cols = inRow.cells.length;
	var fromCell = null;
	var toCell = null;

	var rowData = applet.getRowData(tableName, curRow.rowIndex);
	var rowData2 = applet.getRowData(tableName, inRow.rowIndex);
	if (rowData != null)
		var colData = rowData.split("\t");
	else
		return;
	if (rowData2 != null)
		var colData2 = rowData2.split("\t");
	else
		return;

	curRow.className = colData[0];
	inRow.className = colData2[0];
	for (var j = 0; j < cols; j++)
	{
		fromCell = curRow.cells(j);
		toCell = inRow.cells(j);
	
		var span = fromCell.firstChild;
		var span2 = toCell.firstChild;

		if (span != null && span.id == '_MX')
		{
			if (span2 != null && span2.id == '_MX')
				continue;
				
			if (span.firstChild.type=="text")
			{
				if (useData)
					span.firstChild.value=toCell.innerText;
				else
					span.firstChild.value="";
			}
			else
				span.firstChild.checked=false;
			fromCell.swapNode(toCell);
		}
		else
		{
			inRow.cells(j).innerHTML = colData2[j + 1];
		}
		curRow.cells(j).innerHTML = colData[j + 1];
	}
	eval(tableName + "_curRow=" + inRow.rowIndex);
}

function doFieldInits()
{
	var theCount = applet.getTableFieldInitsCount();
	for (var j = 0; j < theCount; j++)
	{
		eval(applet.getTableFieldInit(j));
	}
}

function setDivHeight(tableName)
{
	var tableDiv = document.getElementById(tableName + "_div");
	var table = document.getElementById(tableName);
	table.className="body";
	tableDiv.className = "tablebodydiv";
	if (tableDiv.clientWidth != tableDiv.scrollWidth && tableDiv.clientHeight != tableDiv.scrollHeight)
	{
		table.className="bodyscroll";
		tableDiv.className = "tablebodydivscroll";
	}
}

function toggleTable(inDiv, tableName)
{
	if (inDiv != null)
	{
		var rtn = applet.tableAction("toggletable", tableName, -1, '');
		if (rtn == APPLETTIMEOUT)
		{
			window.location = applet.getLoginPath();
			return;
		}
		else if (rtn != APPLETEXECUTED)
		{
			showException(rtn, false);
			return;
		}

		var tableTitle = document.getElementById(tableName+"title");
		if (tableTitle != null)
		{
			var newtitle = applet.getTitle(tableName);
			tableTitle.innerHTML = newtitle;
		}
		if (inDiv.style.display != 'none')
		{
			inDiv.style.display = 'none';
			noWait();
		}
		else
		{
			inDiv.style.display = 'inline';
			window.setTimeout("setDivHeight('" + tableName + "')",1);
			window.setTimeout("noWait()",1);
		}
	}
}

function delayPageSelectAll(tableName)
{
	showWait();
	window.setTimeout("pageSelectAll(document.getElementById('"+tableName+"_SelectAll'), '" +tableName+"')" , 1);
}

function pageSelectAll(inCB, tableName)
{
	var rtn = applet.tableAction((inCB.checked ? "pageselectall" : "pageunselectall"), tableName, -1, '');
	
	if (rtn == APPLETTIMEOUT)
	{
		window.location = applet.getLoginPath();
		return;
	}
	else if (rtn != APPLETEXECUTED)
	{
		showException(rtn, false);
		return;
	}
	var cBoxes = document.getElementsByName(tableName + "_multi");
	if (cBoxes && cBoxes.length)
	{
		for (var i = 0; i < cBoxes.length; i++)
		{
			cBoxes[i].checked = inCB.checked;
		}
	}
	noWait();
}

function allowHighlight(tableName, inRow, currentRow)
{
	if (doingTableAction)
		return false;

	if (inRow.rowIndex == currentRow)
		return false;
	
	if (!tabpressed && (event.srcElement.tagName == "A" || (event.srcElement.tagName == "SPAN" &&  event.srcElement.id == "_MX") ||event.srcElement.tagName == "IMG" || event.srcElement.tagName == "INPUT") )
		return false;
	showWait();
	if (tabpressed)
	{
		tableRow = inRow;
		event.cancelBubble = true;
		event.returnValue=false;
		window.setTimeout("document.body.focus()", 1);
	}
	else
	{
		var table = document.getElementById(tableObject);
		if (table != null)
		{
			doingTableAction = true;
			highlightRow(table, tableName, inRow, false, currentRow);
		}
	}
	
	return false;
}

function delayHighlight(rowIndex)
{
	if (tableObject != null)
	{
		var table = document.getElementById(tableObject);
		if (table != null)
		{
			highlightRow(table, tableObject, table.rows[rowIndex], false, eval(tableObject+"_curRow"));
		}
		else
			doingTableAction = false;
 	}
	else
		doingTableAction = false;
}

function setDetailFocus(inInput, inDetailsDiv)
{
	if (inInput != null && !inInput.readOnly)
	{
		inInput.focus();
		return;
	}
	if (inDetailsDiv.firstChild && inDetailsDiv.firstChild.tagName == "DIV")
	{
		var inputs = inDetailsDiv.firstChild.all.tags("INPUT");
		for (i=0; i<inputs.length; i++) 
		{
			if (inputs[i].type == "text" && !inputs[i].readOnly)
			{
				inputs[i].focus();
				return;
			}
		}
	}
}