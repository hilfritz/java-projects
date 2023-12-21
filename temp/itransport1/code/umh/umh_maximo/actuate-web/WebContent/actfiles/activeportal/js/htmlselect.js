// functions for <SELECT> <OPTION> 

// move 1 option
function moveOption(source, target) 
{
  o_sl = source.selectedIndex;
  d_sl = target.length;

  if (o_sl != -1 && source.options[o_sl].value > "") {
    oText = source.options[o_sl].text;
    oValue = source.options[o_sl].value;
    source.options[o_sl] = null;
    target.options[d_sl] = new Option (oText, oValue, false, true);
  }
}  

// move selected options
function moveSelectedOptions(source, target) 
{
	while (true)
	{
		o_sl = source.selectedIndex;
		if (-1 == o_sl)
			break;
		moveOption(source,target);
	}
}  

// move all options
function selectOptionMoveAll(source,target) {
  l = source.length;
  for (i=0;i<l;i++) {
	optionText = source.options[0].text;
    	optionValue = source.options[0].value;
	source.options[0] = null;

	targetLength = target.length;
	target.options[targetLength] = new
		Option(optionText, optionValue, false, false);
  }
}

/* down = 0 (up) or 1 (down) */
function orderOption(down, selectControl) 
{
  sl = selectControl.selectedIndex;
  if (sl != -1 && selectControl.options[sl].value > "") {
    oText = selectControl.options[sl].text;
    oValue = selectControl.options[sl].value;
    if (selectControl.options[sl].value > "" && sl > 0 && down == 0) {
      selectControl.options[sl].text = selectControl.options[sl-1].text;
      selectControl.options[sl].value = selectControl.options[sl-1].value;
      selectControl.options[sl-1].text = oText;
      selectControl.options[sl-1].value = oValue;
      selectControl.selectedIndex--;
    } else if (sl < selectControl.length-1 && selectControl.options[sl+1].value > "" && down == 1) {
      selectControl.options[sl].text = selectControl.options[sl+1].text;
      selectControl.options[sl].value = selectControl.options[sl+1].value;
      selectControl.options[sl+1].text = oText;
      selectControl.options[sl+1].value = oValue;
      selectControl.selectedIndex++;
    }
  }
}

// convert option list to comma separated list
function makeList(selectControl) 
{
  val = "";
  for (j=0; j<selectControl.length; j++) {
    if (val > "") { val += ","; }
    if (selectControl.options[j].value > "") 
	val += selectControl.options[j].value;
  } 
  return val;
}


