Declare
Global encryptPass as String
Global pageCount as Integer
Global uroi_path as String
End Declare


' This Function Parses thru a report's Connect password and  
' checks that it is in the proper format
Function parsePassword( password as String) As String

	Dim x as Integer
	Dim y as Integer
	x = Len(password)
	
	For y = 1 To x Step 1
	password = StrSubst(password, " ", "+")
	Next y
	encryptPass = password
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

End Function

'This function decrypts the user's password passed in from MAXIMO
Function Decrypt(Password as String ) As String
	Dim x as Integer
	Dim y as Integer
	x = Len(Password)
	For y = 1 To x Step 1
		Password = StrSubst(Password, " ", "+")
	Next y
	encryptPass = Password

	Dim decPass as String
	Dim jdecrypt as Object
showfactorystatus(":" & Password & ":")	
	Set jdecrypt = CreateJavaObject("psdi.util.CipherPlusBase64")
	decPass = jdecrypt.decrypt(Password, "berns")
	decPass = LTrim(decPass)
	decPass = RTrim(decPass)
	
	Decrypt = decPass

End Function


' This function creates a javascript function which extracts the base URL path of the report
Function DHTMLHead() As String
	Dim code as String
	Dim NL as String
	NL = Chr$(10 )
	code = "<FORM NAME='submitform' METHOD='POST' ACTION=''> " & NL
	code = code & "<SCRIPT LANGUAGE=""JavaScript"">" & NL
	code = code & " function getBasePath(roi_path) " & NL 
	code = code & " { "	& NL
	code = code & " var index = roi_path.indexOf(""/acweb/"");" & NL   
	code = code & " var web_server = roi_path.substring(0, index); " & NL
	code = code & " var base_path = web_server + ""/acweb/"" + " & "'" & GetServerName() & "';" & NL
	code = code & " return base_path; " & NL
	code = code & " } " & NL	
	code = code & " </SCRIPT>" & NL
	code = code & "<INPUT type='HIDDEN' name='iServerURL' value=''>" & NL
	code = code & "<INPUT type='HIDDEN' name='__executableName' value=''>" & NL
	code = code & "<INPUT type='HIDDEN' name='__volume' value=''>" & NL
	code = code & "<INPUT type='HIDDEN' name='__serverURL' value=''>" & NL
	code = code & "<INPUT type='HIDDEN' name='postback' value=''>" & NL
	code = code & "<INPUT type='HIDDEN' name='localTZ' value=''>"
	DHTMLHead = code
End Function

' This function assigns appropriate values to input fields on a request page from cookies passed from MAXIMO
' Use this function on a request page if you are using the Currentrecord / Selected record / All records radio buttons
Function DHTMLFoot() As String
	Dim code as String
	Dim NL as String
	NL = Chr$(10 )
	code = "</FORM>" & NL
	code = code & "<SCRIPT LANGUAGE=""JavaScript"">" & NL
	code = code & " var iServerURL = GetCookie('iServerURL');" & NL
	code = code & "document.all('iServerURL').value = iServerURL;" & NL
	code = code & "document.all('current').value = result1;" & NL
	code = code & "document.all('selected').value = result2;" & NL
	code = code & "document.all('admin').value = admin;" & NL
	code = code & "document.all('fromEmail').value = fromEmail;" & NL
	code = code & "document.all('smtpHost').value = smtpHost;" & NL
	code = code & "document.all('Emails').value = emails;" & NL
	code = code & "document.all('emailList').value = emList;" & NL
	code = code & "document.all('__onceDate').value = onceDate;" & NL
	code = code & "document.all('connectString').value = connectString;" & NL
	code = code & "var loc = document.all('locale').value;" & NL
	code = code & "radioButton('/" & GetServerName() & "' + loc + '/');" & NL
	code = code & " </SCRIPT>"
	DHTMLFoot = code
End Function

' This function assigns appropriate values to input fields on a request page from cookies passed from MAXIMO
' Use this function on a request page if you are NOT using the Current record / Selected record / All records radio buttons
Function DHTMLFoot2() As String
	Dim code as String
	Dim NL as String
	NL = Chr$(10 )
	code = "</FORM>" & NL
	code = code & "<SCRIPT LANGUAGE=""JavaScript"">" & NL
	code = code & " var iServerURL = GetCookie('iServerURL');" & NL
	code = code & "document.all('iServerURL').value = iServerURL;" & NL
	code = code & "document.all('admin').value = admin;" & NL
	code = code & "document.all('fromEmail').value = fromEmail;" & NL
	code = code & "document.all('smtpHost').value = smtpHost;" & NL
	code = code & "document.all('Emails').value = emails;" & NL
	code = code & "document.all('emailList').value = emList;" & NL
	code = code & "document.all('__onceDate').value = onceDate;" & NL
	code = code & "document.all('connectString').value = connectString;" & NL
	code = code & " </SCRIPT>"
	DHTMLFoot2 = code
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
