Declare
Global Server as String
Global encryptPass as String
Global pageCount as Integer
Global reportName As String
End Declare

' This function creates a javascript function which extracts the base URL path of the report
Function DHTMLHead() As String
	Dim code as String
	Dim NL as String
	NL = Chr$(10 )
	code = "<FORM NAME='submitform' METHOD='POST' ACTION=''> "
	code = code & "<SCRIPT LANGUAGE=""JavaScript"">" & NL
	code = code & " function getBasePath(roi_path) " & NL 
	code = code & " { "	& NL
	code = code & " var index = roi_path.indexOf(""/acweb/"");" & NL   
	code = code & " var web_server = roi_path.substring(0, index); " & NL
	code = code & " var base_path = web_server + ""/acweb/"" + " & "'" & GetServerName() & "';" & NL
	code = code & " return base_path; " & NL
	code = code & " } " & NL	
	code = code & " </SCRIPT>"
	DHTMLHead = code
End Function

' This Function Parses thru a report's Connect password and  
' checks that it is in the proper format
Function parsePassword( password as String) As String

	Dim x as Integer
	Dim y as Integer
	x = Len(password)
	
	For y = 1 To x Step 1
	password = StrSubst(password, " ", "+")
	Next y
	
	parsePassword = password
End Function


' This function creates the unique name for reports by appending a randomly 
' generated number to the end of the String passed into the function
Function getUniqueRoiName( old_roi as String ) As String
	' Insert your code here
	Dim new_roi as String
	
	Dim time_stamp as String
	'Dim temp_date as Double
	'temp_date = Date( ) 
	Dim temp_time as Double
	temp_time = Time( )
	' time_stamp = Cstr( temp_date ) & CStr( temp_time )
	time_stamp = CStr( temp_time )
	'MsgBox time_stamp
	time_stamp = StrSubst( time_stamp, "0.", "_" )
	'MsgBox time_stamp
	
	Randomize
	Dim random_number as Integer
	' Between 0 and 100
	random_number = Int(101 * Rnd)
	Dim random_string as String
	random_string = CStr( random_number )
	
	getUniqueRoiName = old_roi & ".1." & time_stamp & "_" & random_string
	reportName = old_roi
End Function

'This function decrypts the user's password passed in from MAXIMO
Function Decrypt(Password as String ) As String
	Dim x as Integer
	Dim y as Integer
	x = Len(ParmPassword)
	For y = 1 To x Step 1
		ParmPassword = StrSubst(ParmPassword, " ", "+")
	Next y
	encryptPass = ParmPassword

	Dim decPass as String
	Dim jdecrypt as Object
'showfactorystatus(":" & Password)	
	Set jdecrypt = CreateJavaObject("psdi.util.CipherPlusBase64")
	decPass = jdecrypt.decrypt(Password, "berns")
	decPass = LTrim(decPass)
	decPass = RTrim(decPass)
	
	Decrypt = decPass

End Function

'This function changes the Date passed in to the local timezone date.
Function convertTZ(startDate as Date, tz as String ) As Date
	If Not IsNull(startDate) Then
		If (Not IsNull(tz)) AND (Not (tz = "")) Then
			Dim objTZ as Object
			Dim localTZ As String
			Dim strStartDate As String
			Set objTZ = CreateJavaObject("dst")
			strStartDate = Format$(startDate, "Short Date") & " " & Format$(startDate, "hh:nn AMPM")
			localTZ = objTZ.getLocalTZ(strStartDate, tz)
			convertTZ = CDate(localTZ)
		Else
			convertTZ = startDate
		End If
	Else
		convertTZ = startDate
	End If
End Function


'This Function calls to the Mailer report which will email a pdf of the report
Function Email( )

	if (Len( Email_Choice ) > 0 ) then
		if (Len( Emails ) > 3 ) then
			ShowFactoryStatus("My Entering the Finish Method")
			
			Dim myROX as String
			Dim ret as Long
			Dim fileNum as Long	
			Dim fileNumber as Long
			Dim lngConnection  As Long 
			Dim theErrorStr as String
			Dim options as Long
			Dim req_num as Long
			Dim pgCnt as String
			Dim thisROXpath as String
		
			pgCnt = CStr(pageCount)
			
			options   = AC_REQ_GENERATE+AC_REQ_HIDE+AC_REQ_ASYNC
			admin = Decrypt(admin)
			
			
			' Get the name of the host report server
			Dim report_server as String
			report_server = GetServerName()
			
			ShowFactoryStatus("New Version")
			
			lngConnection = AcReqConnect( report_server, "administrator", admin )  
			if ( lngConnection < 0) then
			ShowFactoryStatus("My Can't Connect")
			end if
			
			myROX="rotp://" & report_server &"/MRO/Mailer.rox"
			
			ShowFactoryStatus("My Start Reading: " & myRox )
			
			fileNum = AcReqReadFile( myROX )
			
			If (AcReqGetError(fileNum)) Then
			ShowFactoryStatus(AcReqGetErrorString(fileNum))
			Exit Function
			End If
			
			ShowFactoryStatus("My Finish Reading: " & fileNum )
		
			
			AcReqSetValueString( fileNum, "RoiFileName", "/MRO/Mail_result.roi" )
			AcReqSetValueString( fileNum, "RoxFileName",  "/MRO/Mailer.rox")
			AcReqSetValueString( fileNum, "Emails", Emails )
			AcReqSetValueString( fileNum, "Roi_Path", uroi_path )	
			AcReqSetValueString( fileNum, "pageCount", pgCnt)
			'AcReqSetValueString( fileNum, "emailText", "MAXIMO Report123")
			
			AcReqSetValueString( fileNum, "emailText", Format(now(),"DD-MM-YYYY") & "_" & Left(reportName, Len(reportName)-4))
			AcReqSetValueString( fileNum, "admin", admin)
			AcReqSetValueString( fileNum, "fromEmail", fromEmail)
			AcReqSetValueString( fileNum, "smtpHost", smtpHost)
			AcReqSetValueString( fileNum, "Comments", Comments)
			AcReqSetValueString( fileNum, "iServerURL", iServerURL)
			' AcReqWriteFile( fileNum, SmallDetailRov )
			
			
			ShowFactoryStatus("My Start Generating..." & myROX )
			ret = AcReqGenerateReport(myROX, options, fileNum)
			ShowFactoryStatus("My Returned: " & ret & " ROX: " & myROX )
			
			If ret < 1024 Then
			theErrorStr = AcReqGetErrorString(ret)
			ShowFactoryStatus(theErrorStr)
			Exit Function
			End If
			
			Dim version_num as Long
			version_num = AcReqGetReportVersion( ret )
			
			ShowFactoryStatus("Version Number for Generated ROI: " & version_num )
			
			ShowFactoryStatus("My Exiting the Finish Method")
			ShowFactoryStatus("My Closing ROV file...")
			AcReqCloseFile(fileNum)
			ShowFactoryStatus("My Closed ROV file...DONE")
			ShowFactoryStatus("My Disconnecting...")
			AcReqDisconnect(lngConnection)
			ShowFactoryStatus("My Disconnected...DONE")
			
			
			' AcReqUnInitialize( req_num)
		end if
	end if

End Function

' This function parses an input parameter and puts it into a specific format
Function parseParam(param as String ) As String
	' Insert your code here
	Dim x as Integer
	Dim y as Integer
	Dim z as Integer
	Dim temp as String
	Dim paramString as String
	
	param = param & ","
	
	y = InStr(param, ",")
	z = 1
	
	While y<>0
		temp = Mid(param, z, y - z)
		temp = "'" & trim(temp) & "', "
		paramString = paramString & temp
	
		z = y + 1
		y = InStr(z, param, ",")
	WEnd
	
	x = Len(paramString)
	paramString = Left(paramString, x - 2)
	
	parseParam = paramString


End Function

' This function parses an input parameter and puts it into a specific format
Function parseParam2(param as String, field as String ) As String
	' Insert your code here
	Dim x as Integer
	Dim y as Integer
	Dim z as Integer
	Dim temp as String
	Dim paramString as String
	
	param = param & ","
	
	y = InStr(param, ",")
	z = 1
	
	While y<>0
		temp = Mid(param, z, y - z)
		temp = LCase(field) & " = '" & trim(temp) & "' OR "
		paramString = paramString & temp

		z = y + 1
		y = InStr(z, param, ",")
	WEnd
	
	x = Len(paramString)
	paramString = Left(paramString, x - 4)
	
	parseParam2 = "( " & paramString & " ) "


End Function

Function replaceAllChar(sourceString, replaceChar, substituteChar)
	Dim charIdx as Integer
	Dim lastIdx as Integer
	Dim bufferStr as String

	bufferStr = ""
	lastIdx = 1
	charIdx = InStr(1, sourceString, replaceChar)

	If charIdx <= 0 Then
		replaceAllChar = sourceString
		Exit Function
	End If

	While charIdx > 0
		bufferStr = bufferStr & Mid(sourceString, lastIdx, charIdx - lastIdx) & substituteChar
		lastIdx = charIdx + Len(replaceChar)
		If lastIdx <= Len(sourceString) Then
			charIdx = InStr(lastIdx, sourceString, replaceChar)
		Else
			charIdx = 0
		End If
	Wend

	If lastIdx <= Len(sourceString) Then 
		bufferStr = bufferStr & Mid(sourceString, lastIdx)
	End If

	replaceAllChar = bufferStr
End Function

' This function parses through a report's From Clause and adds 
' the schema name passed from MAXIMO to the beginning of each table
Function parseSchema(param as String ) As String
	' Insert your code here
	Dim x as Integer
	Dim y as Integer
	Dim z as Integer
	Dim temp as String
	Dim paramString as String
	
	param = param & ","
	
	y = InStr(param, ",")
	z = 1
	
	While y<>0
	Dim b as Integer
	b = 0
	Dim a as Integer
	a = 0
	temp = Mid(param, z, y - z)
	'a = Len(temp)
	'b = InStr(temp, ".")
	
	'temp = Mid(temp, b, a)
	
	temp = Schema & "." & trim(temp) & ", "
	paramString = paramString & temp
	
	z = y + 1
	y = InStr(z, param, ",")
	WEnd
	
	x = Len(paramString)
	paramString = Left(paramString, x - 2)
	parseSchema = paramString


End Function

