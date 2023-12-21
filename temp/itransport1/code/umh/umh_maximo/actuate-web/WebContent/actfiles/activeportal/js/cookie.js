/**
 * cookie.js
 *
 * @author  Actuate Corporation
 * @version 1.0
 */

///////////////////////////////////////////////////////////////////////////////
// Globals
///////////////////////////////////////////////////////////////////////////////

function dbout(value)
{
//	alert(value);
}

///////////////////////////////////////////////////////////////////////////////

function readCookie( key )
{
	var value = "";

	var allcookies = document.cookie;

	dbout( allcookies );

	var pos = allcookies.indexOf( key + "=");

	if ( pos != -1 )
	{
		var start = pos + key.length;

		var end = allcookies.indexOf( ";", start );

		if ( end == -1 )
			end = allcookies.length;

		value = allcookies.slice( start+1, end );

		value = decodeCookie(value);
	}

	return value;
}

///////////////////////////////////////////////////////////////////////////////

function writeCookie( key, value, expirationDate, path )
{
	cookieString = key + "=" + encodeCookie(value);
	if ( expirationDate )
	{
		cookieString += ";expires=" + expirationDate;
	}

	if ( path )
	{
	        cookieString += ";path=" + path;
	}

	document.cookie = cookieString;
}

///////////////////////////////////////////////////////////////////////////////

function listCookies()
{
	dbout( 'in listCookies cookies = ' + document.cookie );
}

///////////////////////////////////////////////////////////////////////////////

function clearCookies()
{
	document.cookie = "";
}




