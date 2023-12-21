function formatDataString(dataString, old, NEW)
{

	switch(old)
	{
	case 1:
		remsquote="&#39;"
		remdquote="&#34;"
		break;
	case 2:
		remsquote="[squote]"
		remdquote="[dquote]"
		break;
	case 3:
		remsquote="\\\'"
		remdquote="\\\""
		break;
	default:
		remsquote="\'"
		remdquote="\""
		break;
	}


	switch(NEW)
	{
	case 0:
		squote="\\\'"
		dquote="\\\""
		break;
	case 1:
		squote="&#39;"
		dquote="&#34;"
		break;
	case 2:
		squote="[squote]"
		dquote="[dquote]"
		break;
	case 3:
		squote="\'"
		dquote="\""
		break;
	}

	
	// take care of double quote problem.
	if(dataString.indexOf(remdquote)>-1)
	{
		newString1 = new Array
		newString1 = dataString.split(remdquote)
		newString=""
		
		for (j=0;j<newString1.length;j++)
		{
			newString=newString+newString1[j]+dquote
		}	
		dataString = newString.substr(0,newString.length-dquote.length)
	}
	
	// take care of single quote problem.
	if(dataString.indexOf(remsquote)>-1)
	{
		newString3 = new Array
		newString=""
		newString3 = dataString.split(remsquote)
		
		for (j=0;j<newString3.length;j++)
		{
			newString=newString+newString3[j]+squote
		}	
		dataString = newString.substr(0,newString.length-squote.length)
	}

	return dataString
}


function dblBytEnc(original)
{
	newValue=""
	for(i = 0; i < original.length; i++)
	{
		badChars=","

		chr = original.substr(i,1)

		if(chr!=" " && chr!="" && badChars.indexOf(chr) == -1)
		{
			newValue = newValue + encodeURIComponent(chr);
		}
		else
			newValue = newValue + chr
			
	}
	return newValue

}