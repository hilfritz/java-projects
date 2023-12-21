<%-- 
	Actuate Corporation
	Copyright (C) 2003 Actuate Corporation. All rights reserved.
	
	This page is used to update the properties of a given channel such
	as channel description, small/large icon Urls, expiration in days,
	pollingInterval (refreshSecond) and role privileges.

	PATH     : do_setdetails.jsp
	LEVEL    : 0
	LOCATION : N/A

	PARAMETERS :
	name = <string> ; The channel name whose details are to be set
	description = <string> ; The newly set description for the channel
	siconurl = <string> ; The small icon url for the channel
	liconurl = <string> ; The large icon url for the channel
	refreshSecond = <string> ; The polling interval for the channel
	expirationdays = <string> ; The expiration limit for the channel in days
	addRoles = A pipe separated list of role names added with their privileges set
	removeRoles = A pipe separated list of role names whose privileges are to be removed
	volume = The volume name to which the user is connected to
	authID = An authentication ID that is internally obtained
	serverURL = <string>
	redirect = <string>

--%>

<jsp:forward page="/updatechannel.do" />


