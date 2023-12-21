function addItemData(theForm)
{
  var itSelection = theForm.itemType.selectedIndex;
  var itmType = theForm.itemType.options[itSelection].value;
  var iDS = theForm.dsType.selectedIndex;
  var dSource = theForm.dsType.options[iDS].value;
  var valIID = theForm.itemID.value;
  var valItem = theForm.itemValue.value;

  if (valIID == "")
  {
    alert("Enter an item ID and try again!");
    return;
  }
  if (valItem == "")
  {
    alert("Enter an item value and try again!");
    return;
  }
  if (isNaN(valIID))
  {
    alert(valIID + " is not a valid item ID.  A valid item ID must be a positive integer.  Please try again!");
    return;
  }
  if (dSource == "RATING" && isNaN(valItem))
  {
    alert(valItem + " is not valid rating value.  A valid rating value must be a numeric between 1 and 5.  Please try again!");
    return;
  }
  if (dSource == "RATING" && (valItem < 1 || valItem > 5))
  {
    alert(valItem + " is not valid rating value.  A valid rating value must be a numeric between 1 and 5.  Please try again!");
    return;
  }

  var itemStr = dSource + "\t" +
  		itmType + "\t" +
                valIID + "\t" +
                valItem + "\n";
   var items = theForm.itemList.value + itemStr;
   theForm.itemList.value = items;

   // Reset item ID and Item value
   theForm.itemID.value = "";
   theForm.itemValue.value = "";
}

function addItem(theForm)
{
  var itSelection = theForm.itemType.selectedIndex;
  var itmType = theForm.itemType.options[itSelection].value;
  var iDS = theForm.dsType.selectedIndex;
  var dSource = theForm.dsType.options[iDS].value;
  var itmID = theForm.itemID.value;

  if (itmID == "")
  {
    alert("Enter an item ID and try again!");
    return;
  }
  if (isNaN(itmID))
  {
    alert(itmID + " is not a valid item ID.  A valid item ID must be a positive integer.  Please try again!");
    return;
  }

  var itemStr = itmType + "\t" +
                itmID + "\n";
  var items = theForm.itemList.value + itemStr;
  theForm.itemList.value = items;

  // Reset item ID and Item value
  theForm.itemID.value = "";
}

// Declaring constants
ZONE_NAME = '/OP/'
APP_NAME  = 'reapidemo'
ACT_NAME  = ZONE_NAME+APP_NAME