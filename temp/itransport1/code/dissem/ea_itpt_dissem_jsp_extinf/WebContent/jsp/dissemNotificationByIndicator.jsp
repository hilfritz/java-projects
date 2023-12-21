<script>
var indicatorList = new Array();

function contains(a, obj) {
    var i = a.length;
    while (i--) {
	   var strValue = "" + a[i];
       if (strValue.localeCompare(obj)==0) {
           return true;
       }
    }
    return false;
}

function recordCurrentIndicator(newIndicator){
	if(contains(indicatorList, newIndicator)){
		// Indicator already exist...
	} else {
		indicatorList.push(newIndicator);
	}
	return;
}

function showNotification(message){
	alert(message);
	return;
}

//function updateLocalStorage(localStorageElementName, newValue){
	//alert("enter updateLocalStorage" + newValue);
//	localStorage.setItem(localStorageElementName, newValue);
//	return;
//}

function getDeliminator(){
	return "|";
}

function convertArrayToString(convertingArray){
	var resultString = "";
	console.log("convertArrayToString:: converting Array = " + convertingArray);
	if(convertingArray){
		for(var i=0; i<convertingArray.length; i++){
			resultString += convertingArray[i];
			if(i!=(convertingArray.length-1)){
				resultString += getDeliminator();
			}
		}
	}
	console.log("convertArrayToString:: converted Result String = " + resultString);
	return resultString;
}

function convertStringToArray(convertingString){
	var resultArray = new Array();
	console.log("convertStringToArray:: converting String = " + convertingString);
	if(convertingString){
		resultArray = convertingString.split(getDeliminator());
	}
	console.log("convertStringToArray:: converted Result Array = " + resultArray);
	return resultArray;
}

function updateLocalStorage(localStorageElementName){
	var storingItems = convertArrayToString(indicatorList);
	console.log("Storing Items = " + storingItems);
	localStorage.setItem(localStorageElementName, storingItems);
	return;
}

function getLocalStorage(localStorageElementName){
	var retrievedList = convertStringToArray(localStorage.getItem(localStorageElementName));
	console.log("Stored Items = " + retrievedList);
	return retrievedList;
}

function getItemNotInListA(arrayA, arrayB){
	var result = new Array();
	
    var i = arrayB.length;
	while (i--) {
		if(contains(arrayA, arrayB[i])){
			// this object is contained in array1
		} else {
			result.push(arrayB[i]);
		}
    }
	return result;
}

function getNewLineChar(){
	return "\n";
}

function getBreakLine(breakChar, minLenght, titleLenght){
	var result = "";
	for (i = 0; i < titleLenght.length || i < minLenght; i++) {
		result += breakChar;
	}
	return result;
}

function getTitleMessage(title){
	var strTitle = "**" + title + "**";
	var titleBreakString = getBreakLine("*", 0, strTitle);
	var result = "";
	
	result += titleBreakString;
	result += getNewLineChar();
	result += strTitle;
	result += getNewLineChar();
	result += titleBreakString;
	result += getNewLineChar();
	
	return result;
}

function getListMessage(title, list){
	var message = "";
	message += title;
	message += getNewLineChar();
	message += getBreakLine("-", 10, title);
	message += getNewLineChar();
	for(i = 0; i<list.length; i++){
		message += list[i];
		message += getNewLineChar();
	}
	return message;
}

function getDisplayMessage(title, newIndicator, removedIndicator){
	var message = getTitleMessage(title);
	var titleNew = "New:";
	var titleRemoved = "Removed:";
	
	if( newIndicator.length!=0 ){
		message += getListMessage(titleNew, newIndicator);
	}
	
	if( removedIndicator.length!=0 ){
		message += getListMessage(titleRemoved, removedIndicator);
	}
	
	return message;
}

function showNotificationIfNecessary(localStorageElementName, title){
    if(typeof(Storage) !== "undefined") {
		if(localStorageElementName in localStorage){
			console.log("Current Indicator List = " + indicatorList);
			
			var oldIndicatorList = getLocalStorage(localStorageElementName);
			console.log("Old Indicator List = " + oldIndicatorList);	
			
			var newIndicatorList = getItemNotInListA(oldIndicatorList, indicatorList);
			console.log("New Indicator List = " + newIndicatorList);	
		
			var removedIndicatorList = getItemNotInListA(indicatorList, oldIndicatorList);
			console.log("Removed Indicator List = " + removedIndicatorList);	
//			if(newIndicatorList.length!=0 || removedIndicatorList.length!=0){
			if(newIndicatorList.length!=0){
				var displayMessage = getDisplayMessage(title, newIndicatorList, removedIndicatorList);
				showNotification(displayMessage);
			} else {
//				showNotification("No changes");
			}
		}
		updateLocalStorage(localStorageElementName);
	}
	return;
}

</script>
