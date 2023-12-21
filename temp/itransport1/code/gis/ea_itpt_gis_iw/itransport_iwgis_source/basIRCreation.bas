Attribute VB_Name = "basIRCreation"
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 04/09/2003
'--------------------------------------------------------------
Option Explicit


Public Sub Get_RightFeat(m_rdFLayer As IFeatureLayer, pFeat As esriCore.IFeature, rdtype As String, pPt As IPoint, NewFeat As esriCore.IFeature)
	On Error GoTo ErrorHandler
	Dim pQFilt As IQueryFilter
	Dim pFeat1 As esriCore.IFeature
	Dim lIndex As Long
	Dim sString As String
	Dim pFeatCursor As IFeatureCursor
	Dim pFeatureClass As IFeatureClass
	Dim exLink As Long
	
	Set NewFeat = Nothing
	
	lIndex = pFeat.Fields.FindField("CAT")
	If lIndex = -1 Then Exit Sub
	If Not IsNull(pFeat.Value(lIndex)) Then sString = pFeat.Value(lIndex)
	'MsgBox "CAT=" & sString
	
	'If rdtype = "CATA" Then
	'		If sString <> rdtype Then Exit Sub
	'Else
	'		If sString = "CATA" Then Exit Sub
	'End If
				 
	lIndex = pFeat.Fields.FindField("LINK_ID")
	If lIndex = -1 Then Exit Sub
	If Not IsNull(pFeat.Value(lIndex)) Then exLink = pFeat.Value(lIndex)
	'MsgBox "First Link_iD=" & exLink & " ... " & (exLink Mod 4)
	Select Case (exLink Mod 4)
		Case 0, 1
			Set NewFeat = pFeat
			'MsgBox "It's only one direction way."
		Case 2, 3
			Dim pLine As IPolyline
			Dim locPt As IPoint
			Set pLine = pFeat.Shape
			Set locPt = FindLocatedPnt(pPt, pFeat)
			'MsgBox "locPt: " & locPt.x & "," & locPt.y
			Dim vrtn As Integer
			'vrtn = Vector_UCrossV(pline.FromPoint, pline.ToPoint, pPt)
			vrtn = Vector_UCrossV(pLine.FromPoint, locPt, pPt)
			'MsgBox "Find: Linkid=" & exLink
			'MsgBox "vrtn=" & vrtn
			If vrtn = 1 Then
				'MsgBox "Z direction is Minus"
				Set pFeatureClass = m_rdFLayer.FeatureClass
				Set pQFilt = New QueryFilter
				If (exLink Mod 4) = 2 Then
					exLink = exLink + 1
				Else
				exLink = exLink - 1
				End If
				'MsgBox "New: Linkid=" & exLink
				
				'If rdtype = "CATA" Then
				'		pQFilt.whereClause = "LINK_ID= " & exLink & " AND CAT='" & rdtype & "'"
				'Else
				'		pQFilt.whereClause = "LINK_ID= " & exLink & " AND CAT<>'CATA'"
				'End If
				
				'pQFilt.whereClause = "LINK_ID= " & exLink & " AND CAT='" & sString & "'"
				pQFilt.whereClause = "LINK_ID= " & exLink
				Set pFeatCursor = pFeatureClass.Search(pQFilt, False)
				Set pFeat1 = pFeatCursor.NextFeature
				If Not pFeat1 Is Nothing Then
					Set NewFeat = pFeat1
					'MsgBox "Find a new Feat"
				End If
			ElseIf vrtn = 2 Then
				'MsgBox "Z direction is Plus"
				Set NewFeat = pFeat
			ElseIf vrtn = 0 Then
				'MsgBox "Z direction is not sure"
				Set NewFeat = Nothing
			End If
	End Select
	Exit Sub
					
ErrorHandler:
	MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
		& Err.HelpContext & vbNewLine _
		& "In " & Err.Source & " at basIRCreation.Get_RightFeat"
	Resume Next
End Sub


Public Sub ExpTun_IRCreation(whereIR As String, m_pApp As IApplication, pFeat As IFeature, m_kmFLayer As IFeatureLayer, _
	pPt As IPoint, girstr As String, mflag As Boolean, kmFeat As IFeature)
	On Error GoTo ErrorHandler
	Dim lIndex As Long, lIndex1 As Long, lIndex2 As Long, lIndex3 As Long
	Dim lIndex4 As Long, lIndex5 As Long, lIndex6 As Long, lIndex7 As Long, lIndex8 As Long
	Dim sString As String, sString1 As String, sString2 As String, sString3 As String, sString9 As String
	Dim sString4 As String, sString5 As String, sString6 As String, sString7 As String, sString8 As String
	Dim strxy As String
	
	mflag = False
	If pPt Is Nothing Then
		Call gLogMsgHandler("In basIRCreation.ExpTun_IRCreation---Point on Map is nothing!!!")
		Exit Sub
	End If
	
	strxy = Str$(Format(pPt.X, "######.##")) + "|" + Str$(Format(pPt.Y, "######.##"))
	'Call gLogMsgHandler("strxy=" & strxy)
	
	Dim exLink As Long
	Dim pLine As IPolyline
	'-----------------Start to get attributes of pFeat -----------------
	lIndex = pFeat.Fields.FindField("LINK_ID")
	If lIndex = -1 Then Exit Sub
	If Not IsNull(pFeat.Value(lIndex)) Then exLink = pFeat.Value(lIndex)
'	MsgBox "Actual: Link_iD=" & exLink & " ... " & (exLink Mod 4)
	sString = CStr(exLink)
	
	'lIndex1 = pFeat.Fields.FindField("ROADNAME")
	'If lIndex1 = -1 Then Exit Sub
	'If Not IsNull(pFeat.Value(lIndex1)) Then sString1 = pFeat.Value(lIndex1)
	''MsgBox "RDNAME=" & sString1
	'sString1 = Newname(sString1)
	
	sString1 = ""
	sString3 = ""
	sString2 = ""
	sString4 = ""
	sString5 = ""
	sString8 = ""
	'-----------------------NO_OF_LANE--------------------------
	lIndex7 = pFeat.Fields.FindField("NO_OF_LANE")
	If lIndex7 = -1 Then Exit Sub
	If Not IsNull(pFeat.Value(lIndex7)) Then sString7 = pFeat.Value(lIndex7)
'		MsgBox "NO_OF_LANE=" & sString7
	'-----------------Check Click Point Location------------------------
	Dim new_strxy As String
	Dim NewX As Double, NewY As Double
	new_strxy = strxy
	Dim newPt As IPoint
	Set newPt = MoveToPnt(pPt, pFeat, sString7)
	If Not newPt Is Nothing Then
		new_strxy = Str$(Format(newPt.X, "######.##")) + "|" + Str$(Format(newPt.Y, "######.##"))
'		MsgBox "MoveToPnt:" & newPt.X & "," & newPt.Y
		'If (Not kmFeat Is Nothing) Then
		'		sString8 = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
		'End If
	End If
'		MsgBox "km=" & sString8
	'--------------------------Calculate KM------------------------
	If (Not m_kmFLayer Is Nothing) Then
					 
		'GetClosestFeature m_pApp, newPt, m_kmFLayer, kmFeat
		'MsgBox kmFeat.Value(kmFeat.Fields.FindField("LOC_DETAIL")) & " |||| " & kmFeat.Value(kmFeat.Fields.FindField("OBJECTID"))
		If (Not kmFeat Is Nothing) Then
			'Highlight kmfeat, m_kmFLayer, m_pApp.Document
		
			lIndex1 = kmFeat.Fields.FindField("ROADNAME")
			If lIndex1 = -1 Then Exit Sub
			If Not IsNull(kmFeat.Value(lIndex1)) Then sString1 = kmFeat.Value(lIndex1)
			'MsgBox "RoadName=" & sString1
			lIndex3 = kmFeat.Fields.FindField("LOC_CODE_ID")
			If lIndex3 = -1 Then Exit Sub
			If Not IsNull(kmFeat.Value(lIndex3)) Then sString3 = CStr(kmFeat.Value(lIndex3))
			'MsgBox "LOC_CODE=" & sString3 & "index=" & lIndex3
			lIndex4 = kmFeat.Fields.FindField("LOC_DETAIL")
			If lIndex4 = -1 Then Exit Sub
			If Not IsNull(kmFeat.Value(lIndex4)) Then sString4 = kmFeat.Value(lIndex4)
			'MsgBox "LOC_DETAIL=" & sString4
			'********************************************************************************************
			'-------KPE Version ---------------do IR creation Blocking for KPE / MCE-------------------------
			Dim tmpflag As Boolean
			girblk_flag = False
			tmpflag = False
			If CInt(sString3) = 0 Then 'sString3 = LOC_CODE_ID in GIS_EXPRESSWAY
				If sString1 = "KPE" Or sString1 = "MCE" Then 'sString1 = ROADNAME in GIS_EXPRESSWAY
					'MsgBox "It's a main KPE expressway"
					girblk_flag = True
				End If
			Else
				tmpflag = Get_IRBlockingFlag(sString4)	'sString4 = LOC_DETAIL in GIS_EXPRESSWAY
				'MsgBox "tmpflag=" & tmpflag
				If tmpflag Then
					'MsgBox "It's Ent or Exit of KPE Expressway"
					girblk_flag = True
					tmpflag = False
				End If
			End If
'-------KPE Version -------------IR Blocking End --------------------------------------------
'********************************************************************************************
			sString8 = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
			Set pLine = pFeat.Shape
			'If LocatePntKM(pLine.FromPoint, kmFeat) < LocatePntKM(pLine.ToPoint, kmFeat) Then
			Dim fpdist As Double, tpdist As Double
			fpdist = LocatePntKM(pLine.FromPoint, kmFeat)
			tpdist = LocatePntKM(pLine.ToPoint, kmFeat)
			'MsgBox "pLine.FromPoint.x=" & pLine.FromPoint.X & ", pLine.FromPoint.y=" & pLine.FromPoint.Y
			'MsgBox "pLine.ToPoint.x=" & pLine.ToPoint.X & ", pLine.ToPoint.y=" & pLine.ToPoint.Y
			'MsgBox "Link_id=" & exLink & ", fpdist=" & fpdist & ", tpdist=" & tpdist
			Select Case (exLink Mod 4)
			Case 1
				If fpdist < tpdist Then
					sString2 = "2"
				Else
					sString2 = "1"
				End If
			Case 0, 2, 3
				If fpdist < tpdist Then
					sString2 = "1"
				Else
					sString2 = "2"
				End If
			End Select
	'		MsgBox "DIR " & sString2
			'sString5 = CStr(Format(Abs(LocatePntKM(newPt, kmFeat) - LocatePntKM(pLine.FromPoint, kmFeat)), "#0.0####"))
			'sString5 = CStr(Round(Abs(1000 * (LocatePntKM(newPt, kmFeat) - LocatePntKM(pLine.FromPoint, kmFeat))), 2))
			sString5 = 1000 * LocatePntKM(newPt, pFeat)
	'		MsgBox "New KM: " & sString5
		Else
			'MsgBox "This link with CATA is not contained by any EXP or Ent/ext!!"
			Call gLogMsgHandler("In ExpTun_IRCreation---This link with CATA is not contained by any EXP or Ent/ext!!!")
		End If
	End If
	'MsgBox sString1 & ": KM=" & sString8
	'MsgBox "rname=" & sString1
	'---------------------------ZONE_ID------------------------------------
	Dim zoneID As Integer
	zoneID = 0
	lIndex6 = pFeat.Fields.FindField("ZONE_ID")
	If lIndex6 = -1 Then Exit Sub
	If Not IsNull(pFeat.Value(lIndex6)) Then zoneID = pFeat.Value(lIndex6)
	sString6 = CStr(zoneID)
	If whereIR = "TUN" Then
		If (sString1 = "FCT" Or sString1 = "SGW" Or sString1 = "SGK" Or sString1 = "SGL") Then
			'do not need to change zone id
		ElseIf Left(sString1, 4) = "WSV_" Then
			'do not need to change zone id
		Else
			sString6 = "0"
		End If
	Else
		If sString6 = "0" Then sString6 = "1"
	End If
'***********************************************************************************************
'---KPE Version ------------Check in newPt KPE Boundary--------------------------------------
	If sString6 <> "0" Then
		Dim blkflag As Boolean
		blkflag = False
		
		Dim iZonePlus As Integer
		iZonePlus = Check_IsInEWAYBoundary(m_pApp.Document, newPt)
		'=10 if within KPE zone, =20 if within MCE zone
		If iZonePlus > 0 Then
			blkflag = True
			sString6 = CStr(CInt(sString6) + iZonePlus)
		End If
	End If
	'MsgBox "ZONE_ID=" & sString6
'---KPE Version ------------End of Checking in newPt KPE Boundary-------------------------------
'*************************************************************************************************
	'-----------------------NO_OF_LONE--------------------------
''	lIndex7 = pFeat.Fields.FindField("NO_OF_LANE")
''	If lIndex7 = -1 Then Exit Sub
''	If Not IsNull(pFeat.Value(lIndex7)) Then sString7 = pFeat.Value(lIndex7)
''		'MsgBox "NO_OF_LANE=" & sString7
''		'-----------------Check Click Point Location------------------------
''		Dim new_strxy As String
''		Dim NewX As Double, NewY As Double
''		new_strxy = strxy
''		Dim newPt As IPoint
''		Set newPt = MoveToPnt(pPt, pFeat, sString7)
''		If Not newPt Is Nothing Then
''			new_strxy = Str$(Format(newPt.x, "######.##")) + "|" + Str$(Format(newPt.y, "######.##"))
''			'MsgBox "MoveToPnt:" & newPt.x & "," & newPt.y
''			If (Not kmFeat Is Nothing) Then
''				sString8 = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
''			End If
''		End If
''		'MsgBox "km=" & sString8
'-----------------Check ZoneID And KM for Tunnel-----------------------------------------
'		If Not ChkLink_ZoneID(sString6) Then
'			'Dim zids As String
'			'zids = PrintAllUsers()
'			'MsgBox "User(Selected Zone id=" & zids & ") can't create IR in other Zone(id=" & sString6 & ")"
'			ClearSelection m_pApp.Document
'			MsgBox "User can't create IR in this Zone!"
'			mflag = False
'			Exit Sub
'		End If
	Dim strZONEID As String
	strZONEID = sString6
	If blkflag Then
		strZONEID = CStr(CInt(sString6) - 10)
	End If
	If ChkLink_ZoneID(strZONEID) Then							 'Changed on 14/10/20008
		gzoneok_flag = True
	Else
		gzoneok_flag = False
	End If
	'MsgBox "gzoneok_flag =" & gzoneok_flag
'		If whereIR = "EXP" And sString8 <> "" Then
'			If sString3 = "0" Then 'Only limit 0.96<KM<6 in main carriage eway for CTE
'				If sString1 = "CTE" And CDbl(sString8) >= 0.96 And CDbl(sString8) <= 6 Then
'					MsgBox "User can't create IR in Tunnel area."
'					mflag = False
'					Exit Sub
'				End If
'			End If
'		ElseIf whereIR = "TUN" And sString8 <> "" Then
'			If sString1 = "CTE" And CDbl(sString8) < 0.96 Or CDbl(sString8) > 6 Then
'				MsgBox "User can't create IR in Tunnel outside."
'				mflag = False
'				Exit Sub
'			End If
'		End If
	
	If whereIR = "TUN" Then
		If sString1 = "CTE" Then sString1 = "TUN"
		If Left(sString1, 4) = "WSV_" Then sString1 = "WVT"
		
		If (sString1 = "SGW" Or sString1 = "SGL" Or sString1 = "SGK") Then sString1 = "SGT"
		
	End If
	'-----------------Package Message--------------------------------
	girstr = Trim(whereIR) & "|" & Trim(sString) & "|" & Trim(sString1) & "|" & Trim(sString2) & "|" & Trim(sString3) & "|" & Trim(sString4) & "|" & Trim(sString5) & "|" & Trim(sString6) & "|" & Trim(sString7) & "|" & Trim(new_strxy) & "|" & Trim(sString8)
'	MsgBox "IRC: " & girstr
	mflag = True
	
	Exit Sub
	
ErrorHandler:
	'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
			'& Err.HelpContext & vbNewLine _
			'& "In " & Err.Source & " at basIRCreation.ExpTun_IRCreation"
'	MsgBox "Error (ExpTun_IRCreation) " & Err.Description
	Resume Next
End Sub


Public Function Vector_UCrossV(sp As IPoint, eup As IPoint, evp As IPoint) As Integer
	On Error Resume Next
	Dim ucrossv(1 To 3) As Double
	Dim u(1 To 3) As Double
	Dim v(1 To 3) As Double
	u(1) = eup.X - sp.X
	u(2) = eup.Y - sp.Y
	u(3) = 0
	v(1) = evp.X - sp.X
	v(2) = evp.Y - sp.Y
	v(3) = 0
	
	ucrossv(1) = u(2) * v(3) - u(3) * v(2)
	ucrossv(2) = -u(1) * v(3) + u(3) * v(1)
	ucrossv(3) = u(1) * v(2) - u(2) * v(1)
	If ucrossv(3) < 0 Then
		Vector_UCrossV = 1
	ElseIf ucrossv(3) > 0 Then
		Vector_UCrossV = 2
	Else
		Vector_UCrossV = 0
	End If
End Function


Public Function LocatePntKM(pPoint As IPoint, pRefF As IFeature) As Double
	On Error GoTo ErrorHandler
	Dim pRefline As IPolyline
	Dim bAsRatio As Boolean
	Dim DistOnCurve As Double
	Dim nearDist As Double
	Dim bRight As Boolean
	Dim pSplitePoint As IPoint

	DoEvents
	Set pRefline = pRefF.Shape
	Set pSplitePoint = New Point
	pRefline.QueryPointAndDistance esriNoExtension, pPoint, bAsRatio, pSplitePoint, DistOnCurve, nearDist, bRight
	LocatePntKM = Round(pSplitePoint.M / 1000, 5)
	DoEvents
	'MsgBox "dis=" & pSplitePoint.M
	Set pRefline = Nothing
	Set pSplitePoint = Nothing
	Exit Function
ErrorHandler:
	'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
		'& Err.HelpContext & vbNewLine _
		'& "In " & Err.Source & " at basIRCreation.LocatePntKM"
 	Resume Next
End Function


Public Function FindLocatedPnt(pPoint As IPoint, pRefF As IFeature) As IPoint
	On Error GoTo ErrorHandler
	Dim pRefline As IPolyline
	Dim bAsRatio As Boolean
	Dim DistOnCurve As Double
	Dim nearDist As Double
	Dim bRight As Boolean
	Dim pSplitePoint As IPoint

	Set pRefline = pRefF.Shape
	Set pSplitePoint = New Point
	pRefline.QueryPointAndDistance esriNoExtension, pPoint, bAsRatio, pSplitePoint, DistOnCurve, nearDist, bRight
	Set FindLocatedPnt = pSplitePoint

	Set pRefline = Nothing
	Set pSplitePoint = Nothing
	Exit Function
ErrorHandler:
 	'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
		'& Err.HelpContext & vbNewLine _
		'& "In " & Err.Source & " at basIRCreation.FindLocatedPnt"
 	Resume Next
End Function


Public Function MoveToPnt(pPoint As IPoint, pFeat As IFeature, NoLane As String) As IPoint
	On Error Resume Next
	Dim locatedPt As esriCore.IPoint
	Dim NewX As String, NewY As String
	Set locatedPt = FindLocatedPnt(pPoint, pFeat)
	Dim locLine As esriCore.ILine
	Set locLine = New esriCore.Line
	Dim pSplitPoint As IPoint
	Set pSplitPoint = New Point
	
	locLine.PutCoords locatedPt, pPoint
	If locLine.length > (3.5 * CInt(NoLane)) Then
		'Find location along line to split
		'MsgBox "Click Point is outside of road"
		locLine.QueryPoint 0, (3.5 * CInt(NoLane)) / 2, False, pSplitPoint
		Set MoveToPnt = pSplitPoint
	Else
		Set MoveToPnt = pPoint
	End If
	
	Set locatedPt = Nothing
	Set pSplitPoint = Nothing
	Set locLine = Nothing
End Function


Public Sub GetClosestFeature(m_pApp As IApplication, pSearchPt As esriCore.IPoint, Player As esriCore.ILayer, _
	ByRef pFeatureClosest As esriCore.IFeature)
	On Error GoTo ErrorHandler

	Dim testDistance As Double
	Dim pProximity As esriCore.IProximityOperator
	Dim pGeom As esriCore.IGeometry
	Dim pTestFeature As esriCore.IFeature
	Dim tempDist As Double
	Dim searchDist As Double
	Dim pPointFeature As esriCore.IFeature
	Dim pLineFeature As esriCore.IFeature
	Dim pAreaFeature As esriCore.IFeature
	Dim pointTestDistance As Double
	Dim lineTestDistance As Double
	Dim areaTestDistance As Double
	Dim pCursor As esriCore.IFeatureCursor
	Dim pFilter As esriCore.ISpatialFilter
	Dim pSrchEnv As esriCore.IEnvelope
	Dim i As Long
	
	Set pSrchEnv = pSearchPt.Envelope
	Dim pMxDoc As IMxDocument
	Set pMxDoc = m_pApp.Document
	'searchDist = 14			 '14 pixels
	'searchDist = ConvertPixelsToMapUnits(pMxDoc.FocusMap, searchDist)
	searchDist = pMxDoc.SearchTolerance * 4
	'MsgBox "SDist=" & searchDist
	pSrchEnv.Width = searchDist
	pSrchEnv.Height = searchDist
	pSrchEnv.CenterAt pSearchPt
	
	
	'Dim pLayer As esriCore.ILayer
	Dim pGeoLayer As esriCore.IGeoFeatureLayer
	Dim pIDArray As IArray
	Dim pUID As New esriCore.UID
	Dim pSelected As Collection
	Set pSelected = New Collection
	
	Set pGeoLayer = Player
	If (pGeoLayer.Selectable And pGeoLayer.Visible And (Not pGeoLayer.FeatureClass Is Nothing)) Then
	
		Dim pID As IIdentify2
		Set pID = pGeoLayer

		'pID.Scale = m_phook.ActiveView.ScreenDisplay.DisplayTransformation.ScaleRatio
		Set pIDArray = pID.Identify(pSrchEnv, Nothing)

		Dim ipFeatIdObj As IFeatureIdentifyObj
		Dim pRowObj As IRowIdentifyObject
		Dim pFeature As IFeature

		' Add the features to the collection and clear the current ID array
		If Not pIDArray Is Nothing Then
			Dim j As Long
			For j = 0 To pIDArray.Count - 1
				If TypeOf pIDArray.Element(j) Is IFeatureIdentifyObj Then
					Set ipFeatIdObj = pIDArray.Element(j)
						Set pRowObj = ipFeatIdObj
						Set pFeature = pRowObj.Row
						pSelected.Add pFeature
				End If
			Next j
			pIDArray.RemoveAll

		End If
	End If
	
	' Search through selected features and get the closest one
	' in the order of points lines then areas
	' First check that we have at least one object within tolerance
	If (pSelected.Count = 0) Then Exit Sub
	
	' initialise some variables before entering the loop
	pointTestDistance = -1
	lineTestDistance = -1
	areaTestDistance = -1
	testDistance = -1
	
	' find the closest feature to the cursor position
	Set pProximity = pSrchEnv
	For i = 1 To pSelected.Count
	Set pTestFeature = pSelected.item(i)
	Set pGeom = pTestFeature.Shape
	tempDist = pProximity.ReturnDistance(pGeom)
	
	Select Case pGeom.GeometryType
		Case esriGeometryPoint
			If (pointTestDistance < 0) Then pointTestDistance = tempDist + 1
			If (tempDist < pointTestDistance) Then
				pointTestDistance = tempDist
				Set pPointFeature = pTestFeature
			End If
		Case esriGeometryMultipoint
			If (pointTestDistance < 0) Then pointTestDistance = tempDist + 1
			If (tempDist < pointTestDistance) Then
				pointTestDistance = tempDist
				Set pPointFeature = pTestFeature
			End If
		Case esriGeometryPolyline
			If (lineTestDistance < 0) Then lineTestDistance = tempDist + 1
			If (tempDist < lineTestDistance) Then
				lineTestDistance = tempDist
				Set pLineFeature = pTestFeature
			End If
		Case esriGeometryPolygon
			If (areaTestDistance < 0) Then areaTestDistance = tempDist + 1
			If (tempDist < areaTestDistance) Then
				areaTestDistance = tempDist
				Set pAreaFeature = pTestFeature
			End If
	End Select
	Next i
	
	' Now return the correct feature in geometry order
	If (Not pPointFeature Is Nothing) Then
		Set pFeatureClosest = pPointFeature
	ElseIf (Not pLineFeature Is Nothing) Then
		Set pFeatureClosest = pLineFeature
	ElseIf (Not pAreaFeature Is Nothing) Then
		Set pFeatureClosest = pAreaFeature
	End If
	
	Set pSelected = Nothing
	Exit Sub
ErrorHandler:
	'MsgBox "basIRCreation_GetClosestFeature: " & Err.Description
	'HandleError False, "GetClosestFeature " & c_ModuleFileName & " " & GetErrorLineNumberString(Erl), Err.Number, Err.Source, Err.Description, 1
	Resume Next
End Sub


Public Function Newname(roadname As String) As String
	On Error Resume Next
	If roadname = "PAN ISLAND EXPRESSWAY" Then
		Newname = "PIE"
	ElseIf roadname = "BUKIT TIMAH EXPRESSWAY" Then
		Newname = "BKE"
	ElseIf roadname = "CENTRAL EXPRESSWAY" Then
		Newname = "CTE"
	ElseIf roadname = "KRANJI EXPRESSWAY" Then
		Newname = "KJE"
	ElseIf roadname = "SELETAR EXPRESSWAY" Then
		Newname = "SLE"
	ElseIf roadname = "TAMPINES EXPRESSWAY" Then
		Newname = "TPE"
	ElseIf roadname = "AYER RAJAH EXPRESSWAY" Then
		Newname = "AYE"
	ElseIf roadname = "EAST COAST PARKWAY" Then
		Newname = "ECP"
	Else
		Newname = roadname
	End If
End Function


Public Sub Highlight(pFeature As IFeature, pFeatureLayer As IFeatureLayer, pMxDoc As IMxDocument)
	On Error Resume Next
	Dim pActiveView As IActiveView
	Dim pFeatureSelection As IFeatureSelection
	Dim pSelectionSet As ISelectionSet
	Dim pSelectionEvents As ISelectionEvents
	Dim pMap As IMap
	Set pActiveView = pMxDoc.FocusMap
	Set pMap = pMxDoc.FocusMap
	 
	Set pFeatureSelection = pFeatureLayer
	'Set pSelectionSet = pFeatureSelection.SelectionSet
	pMap.ClearSelection
	pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
	
	pFeatureSelection.Add pFeature
	'pSelectionSet.Add pFeature.OID
	'MsgBox "pSelectionSet.Count=" & pSelectionSet.Count
		
	'pFeatureSelection.SelectionChanged
	'Set pSelectionEvents = pMap
	'pSelectionEvents.SelectionChanged
	
	pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
	'MsgBox "pSelectionSet.Count=" & pSelectionSet.Count
	
End Sub


Public Sub HighlightFeatures(pFeatCur As IFeatureCursor, pFeatureLayer As IFeatureLayer, pMxDoc As IMxDocument)
	On Error Resume Next
	Dim pActiveView As IActiveView
	Dim pFeatureSelection As IFeatureSelection
	Dim pSelectionSet As ISelectionSet
	Dim pSelectionEvents As ISelectionEvents
	Dim pMap As IMap
	Dim pFeature As IFeature
	Set pActiveView = pMxDoc.FocusMap
	Set pMap = pMxDoc.FocusMap
	Set pFeatureSelection = pFeatureLayer
	
	Set pSelectionSet = pFeatureSelection.SelectionSet
	
	Set pFeature = pFeatCur.NextFeature
	While Not pFeature Is Nothing
		pSelectionSet.Add pFeature.OID
		Set pFeature = pFeatCur.NextFeature
	Wend
	
	pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
End Sub

Public Sub PopUp_IRMenu(m_pApp As IApplication, cx As Long, cy As Long, dispview As String, Optional bJIRFlag As Boolean = False)
	On Error GoTo ErrorHandler
	Dim pSubMenu As ICommandBar
	Dim pContextMenu As ICommandBar
	Dim pcmdItem As ICommandItem, pcmdItem1 As ICommandItem, pcmdItem2 As ICommandItem
	Dim pcmdItem3 As ICommandItem, pcmdItem4 As ICommandItem, pcmdItem5 As ICommandItem, pcmdItem6 As ICommandItem
	Dim pcmdItem7 As ICommandItem, pcmdItem8 As ICommandItem, pcmdItem9 As ICommandItem, pcmdItem10 As ICommandItem
	Dim pcmdItem11 As ICommandItem, pcmdItem12 As ICommandItem, pcmdItem13 As ICommandItem
	Dim pcmdItem14 As ICommandItem, pcmdItem15 As ICommandItem, pcmdItem16 As ICommandItem
	
	Set pContextMenu = m_pApp.Document.CommandBars.Create("MyContextMenu", _
			esriCmdBarTypeShortcutMenu)
	
	'** OSH
	If bJIRFlag = True Then
		Dim pSubMenuJIR As ICommandBar
		Dim pCmdItmJIRAcc As ICommandItem, pCmdItmJIRRdWks As ICommandItem
		Dim pCmdItmJIRVehBD As ICommandItem, pCmdItmJIRObs As ICommandItem, pCmdItmJIRHTraff As ICommandItem
		
		Set pSubMenuJIR = pContextMenu.CreateMenu("Create EAC Junction IR")
		
		'Set pCmdItmJIRAcc = pSubMenuJIR.CreateMacroItem("ACCIDENT", 10, "Normal.ThisDocument.JAccident")
		Set pCmdItmJIRAcc = pSubMenuJIR.CreateMacroItem("ACCIDENT", 10, "Normal.ThisDocument.Accident")
		pCmdItmJIRAcc.FaceID = LoadPicture(gresfilesDir & "ir_types\accident.bmp")
		
		'Set pCmdItmJIRRdWks = pSubMenuJIR.CreateMacroItem("ROAD WORKS", 9, "Normal.ThisDocument.JRoadwork")
		Set pCmdItmJIRRdWks = pSubMenuJIR.CreateMacroItem("ROAD WORKS", 9, "Normal.ThisDocument.Roadwork")
		pCmdItmJIRRdWks.FaceID = LoadPicture(gresfilesDir & "ir_types\roadwork2.bmp")
		
		Set pCmdItmJIRVehBD = pSubMenuJIR.CreateMacroItem("VEHICLE BREAKDOWN", 8, "Normal.ThisDocument.Vehicle")
		pCmdItmJIRVehBD.FaceID = LoadPicture(gresfilesDir & "ir_types\breakdown.bmp")
		
		Set pCmdItmJIRObs = pSubMenuJIR.CreateMacroItem("OBSTACLE", 7, "Normal.ThisDocument.Obstacle")
		pCmdItmJIRObs.FaceID = LoadPicture(gresfilesDir & "ir_types\obstacle.bmp")
		
		Set pCmdItmJIRHTraff = pSubMenuJIR.CreateMacroItem("HEAVY TRAFFIC", 6, "Normal.ThisDocument.Heavy")
		pCmdItmJIRHTraff.FaceID = LoadPicture(gresfilesDir & "ir_types\straffic.bmp")
		
		Set pcmdItem12 = pContextMenu.CreateMacroItem("Congestion End point", 3, "Normal.ThisDocument.CEPoint")
		pcmdItem12.FaceID = LoadPicture(gresfilesDir & "ir_types\cepoint.bmp")
		'MsgBox "Pass cmd CEPoint"
		Set pcmdItem13 = pContextMenu.CreateMacroItem("Cancel", 4, "Normal.ThisDocument.Cancel")
		pcmdItem13.FaceID = LoadPicture(gresfilesDir & "ir_types\Delete.bmp")
		
	Else
		Set pSubMenu = pContextMenu.CreateMenu("Create an IR")

		Set pcmdItem1 = pSubMenu.CreateMacroItem("ACCIDENT", 10, "Normal.ThisDocument.Accident")
		pcmdItem1.FaceID = LoadPicture(gresfilesDir & "ir_types\accident.bmp")
		'MsgBox "Pass cmd 1"
		Set pcmdItem2 = pSubMenu.CreateMacroItem("ROAD WORKS", 9, "Normal.ThisDocument.Roadwork")
		pcmdItem2.FaceID = LoadPicture(gresfilesDir & "ir_types\roadwork2.bmp")
		 'MsgBox "Pass cmd 2"
		Set pcmdItem3 = pSubMenu.CreateMacroItem("UNATTENDED VEHICLE", 1, "Normal.ThisDocument.Unattended")
		pcmdItem3.FaceID = LoadPicture(gresfilesDir & "ir_types\unvehicle1.bmp")
		 'MsgBox "Pass cmd 3"
		Set pcmdItem4 = pSubMenu.CreateMacroItem("VEHICLE BREAKDOWN", 1, "Normal.ThisDocument.Vehicle")
		pcmdItem4.FaceID = LoadPicture(gresfilesDir & "ir_types\breakdown.bmp")
		 'MsgBox "Pass cmd 4"
		Set pcmdItem5 = pSubMenu.CreateMacroItem("OBSTACLE", 9, "Normal.ThisDocument.Obstacle")
		pcmdItem5.FaceID = LoadPicture(gresfilesDir & "ir_types\obstacle.bmp")
		 'MsgBox "Pass cmd 5"
		Set pcmdItem7 = pSubMenu.CreateMacroItem("ROAD BLOCK", 9, "Normal.ThisDocument.Roadblock")
		pcmdItem7.FaceID = LoadPicture(gresfilesDir & "ir_types\roadblock.bmp")
		 'MsgBox "Pass cmd 7"
		Set pcmdItem8 = pSubMenu.CreateMacroItem("DIVERSION", 1, "Normal.ThisDocument.Diversion")
		pcmdItem8.FaceID = LoadPicture(gresfilesDir & "ir_types\diversion.bmp")
		 'MsgBox "Pass cmd 8"
		Set pcmdItem9 = pSubMenu.CreateMacroItem("MISC", 9, "Normal.ThisDocument.Misc")
		pcmdItem9.FaceID = LoadPicture(gresfilesDir & "ir_types\misc1.bmp")
		 'MsgBox "Pass cmd 9"
		Set pcmdItem6 = pSubMenu.CreateMacroItem("HEAVY TRAFFIC", 9, "Normal.ThisDocument.Heavy")
		pcmdItem6.FaceID = LoadPicture(gresfilesDir & "ir_types\straffic.bmp")
		 'MsgBox "Pass cmd 6"
		'----------For FCT There is no WEATHER ir type----------------
		If dispview = "FCT" Then GoTo NextItem
		
		Set pcmdItem10 = pSubMenu.CreateMacroItem("WEATHER", 9, "Normal.ThisDocument.Weather")
		pcmdItem10.FaceID = LoadPicture(gresfilesDir & "ir_types\weather.bmp")
		'MsgBox "Pass cmd 10"
'		Set pcmdItem14 = pSubMenu.CreateMacroItem("FIRE", 9, "Normal.ThisDocument.FireIR")
'		pcmdItem14.FaceID = LoadPicture(gresfilesDir & "ir_types\fire.bmp")
'		'MsgBox "Pass cmd 14"
'		Set pcmdItem15 = pSubMenu.CreateMacroItem("PLANT FAILURE", 9, "Normal.ThisDocument.PlantFailure")
'		pcmdItem15.FaceID = LoadPicture(gresfilesDir & "ir_types\plant_failure.bmp")
'		'MsgBox "Pass cmd 15"
'		Set pcmdItem16 = pSubMenu.CreateMacroItem("REVERSE FLOW", 9, "Normal.ThisDocument.ReverseFolw")
'		pcmdItem16.FaceID = LoadPicture(gresfilesDir & "ir_types\reverse.bmp")
'		'MsgBox "Pass cmd 16"
NextItem:
		Set pcmdItem = pContextMenu.CreateMacroItem("Start Point", 1, "Normal.ThisDocument.SPoint")
		pcmdItem.FaceID = LoadPicture(gresfilesDir & "ir_types\spoint.bmp")
		'MsgBox "Pass cmd spoint"
		Set pcmdItem11 = pContextMenu.CreateMacroItem("End Point", 2, "Normal.ThisDocument.EPoint")
		pcmdItem11.FaceID = LoadPicture(gresfilesDir & "ir_types\epoint.bmp")
		'MsgBox "Pass cmd end point"
		Set pcmdItem12 = pContextMenu.CreateMacroItem("Congestion End point", 3, "Normal.ThisDocument.CEPoint")
		pcmdItem12.FaceID = LoadPicture(gresfilesDir & "ir_types\cepoint.bmp")
		'MsgBox "Pass cmd CEPoint"
		Set pcmdItem13 = pContextMenu.CreateMacroItem("Cancel", 4, "Normal.ThisDocument.Cancel")
		pcmdItem13.FaceID = LoadPicture(gresfilesDir & "ir_types\Delete.bmp")
		'MsgBox "Pop Up Context menu"
		'Call ClipMPointApp(m_pApp, cx, cy)		 'Limit to popup menu in App.

	End If
	'**

	pContextMenu.Popup
	Exit Sub
	
ErrorHandler:
	'MsgBox "basIRCreation_PopUp_IRMenu: " & Err.Description
	Resume Next
End Sub


Public Function Check_IsInEWAYBoundary(pMxDoc As IMxDocument, cPoint As IPoint) As Integer
	On Error GoTo ErrorHandler
	Dim pRelOp As IRelationalOperator
	Dim olapflag As Boolean
	Dim pPolygon As IPolygon
	Dim kpeFeat As IFeature
	Dim mceFeat As IFeature
	Dim boundaryLayer As IFeatureLayer
	Dim strSQL As String
	Dim retVal As Integer

	retVal = 0
	
	Check_IsInEWAYBoundary = False
	Set boundaryLayer = Get_pfeatureLayer(pMxDoc, "openexp_overview", "zonet5")
	If Not boundaryLayer Is Nothing Then

		strSQL = "ZONE_ID = 10" 'KPE boundary
		Set kpeFeat = FindFeat_ByAttr(boundaryLayer, strSQL)

		If Not kpeFeat Is Nothing Then
			If kpeFeat.Shape.GeometryType = esriGeometryPolygon Then
				Set pPolygon = kpeFeat.Shape
				If Check_PolygonContainsPoint(pPolygon, cPoint) = True Then ' if point is within the zone boundary
						retVal = 10
				End If
			End If
		End If
		
		If retVal = 0 Then 'point not found in KPE boundary
		strSQL = "ZONE_ID = 20" 'MCE boundary
		Set mceFeat = FindFeat_ByAttr(boundaryLayer, strSQL)
			If Not mceFeat Is Nothing Then
				If mceFeat.Shape.GeometryType = esriGeometryPolygon Then
					Set pPolygon = mceFeat.Shape
					If Check_PolygonContainsPoint(pPolygon, cPoint) = True Then ' if point is	within the zone boundary
						retVal = 20
					End If
				End If
			End If
		End If
			
	End If
	Check_IsInEWAYBoundary = retVal
	Exit Function

ErrorHandler:
	'MsgBox "basIRCreation_Check_IsInEWAYBoundary: " & Err.Description
	Resume Next
End Function


Public Function Check_IsInKPEBnd(pMxDoc As IMxDocument, cPoint As IPoint) As Boolean 'to delete function if Check_IsInEWAYBoundary is OK
	On Error GoTo ErrorHandler
	Dim pRelOp As IRelationalOperator
	Dim olapflag As Boolean
	Dim kpe_polygon As IPolygon
	Dim kpeFeat As IFeature
	Dim kpeLayer As IFeatureLayer
	Dim strSQL As String
	
	Check_IsInKPEBnd = False
	Set kpeLayer = Get_pfeatureLayer(pMxDoc, "openexp_overview", "zonet5")
	If Not kpeLayer Is Nothing Then
		strSQL = "ZONE_ID = 10 or ZONE_ID = 20" 'KPE or MCE boundary
		Set kpeFeat = FindFeat_ByAttr(kpeLayer, strSQL)
		If Not kpeFeat Is Nothing Then
			If kpeFeat.Shape.GeometryType = esriGeometryPolygon Then
				Set kpe_polygon = kpeFeat.Shape
				Check_IsInKPEBnd = Check_PolygonContainsPoint(kpe_polygon, cPoint)
			End If
		End If
	End If
	Exit Function

ErrorHandler:
	'MsgBox "basIRCreation_Check_IsInKPEBnd: " & Err.Description
	Resume Next
End Function


Public Function Check_PolygonContainsPoint(source_polygon As IPolygon, cPoint As IPoint) As Boolean
	On Error GoTo ErrorHandler
	Dim pRelOp As IRelationalOperator
	Dim olapflag As Boolean
	
	Check_PolygonContainsPoint = False
	
	Set pRelOp = source_polygon
	olapflag = pRelOp.Contains(cPoint)
	If olapflag Then
		Check_PolygonContainsPoint = True
		'MsgBox "This point is contained in KPEBoundary."
		Exit Function
	End If

 Exit Function

ErrorHandler:
	MsgBox "basIRCreation_Check_PolygonContainsPoint: " & Err.Description
	Resume Next
End Function


'Public Function CheckExitEntry(cFeat As IFeature, pkmLayer As IFeatureLayer) As Boolean
'On Error GoTo ErrorHandler
'		Dim pFeatcls As IFeatureClass
'		Dim pQFilt As IQueryFilter
'		Dim pFeatCur As IFeatureCursor
'		Dim pFeat As IFeature
'		Dim pRelOp As IRelationalOperator
'		Dim cpolyline As IPolyline
'		Dim each_polygon As IPolygon
'		Dim olapflag As Boolean
'		Dim pTopo As ITopologicalOperator
'
'		CheckExitEntry = False
'
'		If Not cFeat.Shape.GeometryType = esriGeometryPolyline Then Exit Function
'		Set cpolyline = cFeat.Shape
'
'		Set pFeatcls = pkmLayer.FeatureClass
'		If Not pFeatcls.ShapeType = esriGeometryPolyline Then Exit Function
'
'		Set pQFilt = New QueryFilter
'		pQFilt.whereClause = "CAT = 'SLIP_ROAD'"
'		Set pFeatCur = pFeatcls.Search(pQFilt, False)
'		Set pFeat = pFeatCur.NextFeature
'		If pFeat Is Nothing Then
'			 Exit Function
'		End If
'		Do
'				Set pTopo = pFeat.Shape
'				Set each_polygon = pTopo.Buffer(0.001)
'
'				Set pRelOp = each_polygon
'				olapflag = pRelOp.Contains(cpolyline)
'				If olapflag Then
'						CheckExitEntry = True
'						Exit Function
'				End If
'				Set pFeat = pFeatCur.NextFeature
'		Loop Until pFeat Is Nothing
'
'		Exit Function
'
'ErrorHandler:
'	MsgBox "basIRCreation_CheckExitEntry: " & Err.Description
'	Resume Next
'End Function


Public Function Get_ContainKMFeat_old(pDoc As IMxDocument, cFeat As IFeature, pcLayer As IFeatureLayer, pkmLayer As IFeatureLayer) As IFeature
	On Error GoTo ErrorHandler
	Dim pMap As IMap
	Dim pFeatcls As IFeatureClass
	Dim pQFilt As IQueryFilter
	Dim pFeatCursor As IFeatureCursor
	Dim pFeat As IFeature
	Dim pRelOp As IRelationalOperator
	Dim cpolyline As IPolyline
	Dim mpolyline As IPolyline
	
	Dim each_polygon As IGeometry
	Dim olapflag As Boolean
	Dim pTopo As ITopologicalOperator
	Dim pFeatures As Collection
	Dim pBufGeom As IGeometry
	Dim pFilter As ISpatialFilter
	Dim pDisTable As IDisplayTable
	Dim strShapeFieldName As String
	Dim pFeatureClass As IFeatureClass
	Dim pPolygon As IPolygon
	
	Set pMap = pDoc.FocusMap
	Set pFeatures = New Collection
	Set Get_ContainKMFeat_old = Nothing
	Set pFilter = New SpatialFilter
	'---------------------------------------------------------
	If Not cFeat.Shape.GeometryType = esriGeometryPolyline Then Exit Function
	Set cpolyline = cFeat.ShapeCopy
	Dim pPt As IPoint
	Set pPt = cpolyline.FromPoint
	Set pTopo = pPt
	'Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 0.001)
	Set pBufGeom = pTopo.Buffer(0.001)
	Set pFilter.Geometry = pBufGeom
	
'		Set pTopo = cFeat.ShapeCopy
'		'Set pBufGeom = pTopo.Buffer(0.001)
'		Set pPolygon = pTopo.Buffer(0.01)
'		Set pFilter.Geometry = pPolygon
'		'Set pFilter.Geometry = pBufGeom
	
	pFilter.SpatialRel = esriSpatialRelIntersects
	
	Set pDisTable = pkmLayer
	Set pFeatureClass = pDisTable.DisplayTable
	 
	strShapeFieldName = pFeatureClass.ShapeFieldName
	Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
	pFilter.GeometryField = pFeatureClass.ShapeFieldName
	
	Set pFeatCursor = pFeatureClass.Search(pFilter, False)
	Set pFeat = pFeatCursor.NextFeature
	
	If Not pFeat Is Nothing Then
		Do While Not pFeat Is Nothing
			pFeatures.Add pFeat
			Set pFeat = pFeatCursor.NextFeature
		Loop
	End If
	'MsgBox "pFeatures.Count=" & pFeatures.Count
	If pFeatures.Count = 0 Then Exit Function
	 
	Dim i As Long
	For i = 1 To pFeatures.Count
		Set pFeat = pFeatures.item(i)
		Set mpolyline = pFeat.Shape
'		Set pTopo = pFeat.ShapeCopy
						
'		Set each_polygon = pTopo.Buffer(10)
'		Set pRelOp = each_polygon
		Set pRelOp = mpolyline
		olapflag = pRelOp.Contains(cpolyline)
		If olapflag Then
			Set Get_ContainKMFeat_old = pFeat
			'Highlight pFeat, pkmLayer, pDoc
			'MsgBox "Find a right kmfeat"
			Exit Function
		End If
			
	Next i
	MsgBox "Can't find a right kmfeat"
			 
	Exit Function
					
ErrorHandler:
	'MsgBox "basIRCreation.Get_ContainKMFeat: " & Err.Description
	Resume Next
End Function


Public Function Get_ContainKMFeat(pDoc As IMxDocument, cFeat As IFeature, pcLayer As IFeatureLayer, pkmLayer As IFeatureLayer) As IFeature
	On Error GoTo ErrorHandler
	Dim pMap As IMap
	Dim pFeatCursor As IFeatureCursor
	Dim pFeat As IFeature
	Dim pFeatures As Collection, pFeatures1 As Collection, pFeatCol As Collection
	Dim pBufGeom As IGeometry
	Dim cpolyline As IPolyline
	Dim pDisTable As IDisplayTable
	Dim pFeatureClass As IFeatureClass
	Dim whereClause As String, str_objectid As String
	Dim linepts As IPointCollection
	Dim i As Long, j As Long, lIndex As Long
	
	Dim sFeat As IFeature
	Dim pFeatCur As IFeatureCursor
	Dim k As Long
	
	Set pMap = pDoc.FocusMap
	Set pFeatures = New Collection
	Set pFeatures1 = New Collection
	Set Get_ContainKMFeat = Nothing
	 
	'---------------------------------------------------------
	If Not cFeat.Shape.GeometryType = esriGeometryPolyline Then Exit Function
	Set cpolyline = cFeat.ShapeCopy
	Set linepts = cpolyline
	'MsgBox "point_count = " & linepts.PointCount
	Dim pPt As IPoint
'		Set pPt = cpolyline.FromPoint
	Set pDisTable = pkmLayer
	Set pFeatureClass = pDisTable.DisplayTable
	whereClause = ""
	Set pPt = linepts.Point(0)
	Set pFeatures = GetkmFeatCol(pFeatureClass, whereClause, pPt)
	 
	'MsgBox "First point pFeatures.count=" & pFeatures.Count
	If pFeatures.Count = 0 Then Exit Function
	
	For i = 1 To linepts.PointCount - 1
		Set pPt = linepts.Point(i)
		'MsgBox "pFeatures.count=" & pFeatures.Count
		If pFeatures.Count = 0 Then Exit Function
		Set pFeatCol = GetNewFeatCol(pFeatures, pFeatureClass, pPt)
		'MsgBox i + 1 & " point pFeatures.count=" & pFeatcol.Count
		Set pFeatures = Nothing
		Set pFeatures = New Collection
		If pFeatCol.Count > 0 Then
			For j = 1 To pFeatCol.Count
				Set pFeat = pFeatCol.item(j)
				pFeatures.Add pFeat
			Next j
		End If
		Set pFeatCol = Nothing
	Next i
	'MsgBox "last point pFeatures.count=" & pFeatures.Count
	If pFeatures.Count = 1 Then
		If linepts.PointCount > 3 Then
			'Set pfeat = pFeatcol.item(0)
			Set pFeat = pFeatures.item(0)
			Set Get_ContainKMFeat = pFeat
			'Highlight pFeat, pkmLayer, pDoc
			'MsgBox "Find right kmfeat"
			'MsgBox "last pFeatures.count=" & pFeatures.Count
			Exit Function
		 Else
			lIndex = cFeat.Fields.FindField("LINK_ID")
			If lIndex = -1 Then Exit Function
			If Not IsNull(cFeat.Value(lIndex)) Then whereClause = "LINK_ID=" & cFeat.Value(lIndex)
			'Set pFeat = pFeatures.item(1)
			Set pFeat = pFeatures.item(0)
			Set pFeatCur = Get_ContainFeatsByExp(pDoc, pFeat, pcLayer, whereClause)
			Set sFeat = pFeatCur.NextFeature
			If Not sFeat Is Nothing Then
				Set Get_ContainKMFeat = pFeat
				'Highlight pFeat, pkmLayer, pDoc
				'MsgBox "Find right kmfeat, " & whereClause
				Exit Function
			Else
'				MsgBox "1 Can't find right kmfeat." & whereClause
			End If
		 End If
	ElseIf pFeatures.Count > 1 Then
		lIndex = cFeat.Fields.FindField("LINK_ID")
		If lIndex = -1 Then Exit Function
		If Not IsNull(cFeat.Value(lIndex)) Then whereClause = "LINK_ID=" & cFeat.Value(lIndex)
			
		For k = 1 To pFeatures.Count
			Set pFeat = pFeatures.item(k)
			Set pFeatCur = Get_ContainFeatsByExp(pDoc, pFeat, pcLayer, whereClause)
			Set sFeat = pFeatCur.NextFeature
			If Not sFeat Is Nothing Then
				Set Get_ContainKMFeat = pFeat
				'Highlight pFeat, pkmLayer, pDoc
				'MsgBox "Find right kmfeat, " & whereClause
				Exit Function
			Else
'				MsgBox "2 Can't find right kmfeat." & whereClause
			End If
		Next k
		
	End If
	'MsgBox "Exit Get_ContainKMFeat"
	Exit Function
					
ErrorHandler:
	'MsgBox "basIRCreation.Get_ContainKMFeat: " & Err.Description
	Resume Next
End Function


Public Function GetkmFeatCol(pFeatureClass As IFeatureClass, whereClause As String, pPt As IPoint) As Collection
	On Error GoTo ErrorHandler
	Dim pFeatures As Collection
	Dim pBufGeom As IGeometry
	Dim pTopo As ITopologicalOperator
	Dim pFeat As IFeature
	Dim pFeatCursor As IFeatureCursor
	
	Set pFeatures = New Collection
	Set GetkmFeatCol = Nothing
	Set pTopo = pPt
	'Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 0.001)
	Set pBufGeom = pTopo.Buffer(0.001)
	Set pFeatCursor = SpatialQuery(pFeatureClass, pBufGeom, esriSpatialRelIntersects, whereClause)
	Set pFeat = pFeatCursor.NextFeature
	If Not pFeat Is Nothing Then
			Do While Not pFeat Is Nothing
				pFeatures.Add pFeat
				Set pFeat = pFeatCursor.NextFeature
			Loop
	End If
	Set GetkmFeatCol = pFeatures
	'MsgBox "In pFeatures.Count=" & pFeatures.Count
	'MsgBox "GetkmFeatCol.Count=" & GetkmFeatCol.Count
	
ErrorHandler:
	'MsgBox "basIRCreation.GetkmFeatCol: " & Err.Description
	Resume Next
End Function


Public Function GetNewFeatCol(pFeatures As Collection, pFeatureClass As IFeatureClass, pPt As IPoint) As Collection
	On Error GoTo ErrorHandler
	Dim pFeatCol As Collection, pFeatures1 As Collection
	Dim j As Long, lIndex As Long
	Dim pFeat As IFeature
	Dim str_objectid	As String
	Set GetNewFeatCol = Nothing
	Dim strclause As String
	
	Set GetNewFeatCol = Nothing
	Set pFeatCol = New Collection
	
	For j = 1 To pFeatures.Count
		Set pFeat = pFeatures.item(j)
		lIndex = pFeat.Fields.FindField("OBJECTID")
		'MsgBox "lIndex =" & lIndex
		If lIndex = -1 Then Exit Function
		If Not IsNull(pFeat.Value(lIndex)) Then str_objectid = CStr(pFeat.Value(lIndex))
		strclause = "OBJECTID=" & str_objectid
		'MsgBox "whereClause=" & strclause
		Set pFeatures1 = GetkmFeatCol(pFeatureClass, strclause, pPt)
		'MsgBox "pFeatures1.count=" & pFeatures1.Count
		If pFeatures1.Count > 0 Then
				pFeatCol.Add pFeat
		End If
	Next j
	'MsgBox "in pFeatcol.Count=" & pFeatcol.Count
	Set GetNewFeatCol = pFeatCol
	
ErrorHandler:
	'MsgBox "basIRCreation.GetkmFeatCol: " & Err.Description
	Resume Next
End Function


Public Function Get_ContainKMFeat_old2(pDoc As IMxDocument, cFeat As IFeature, pcLayer As IFeatureLayer, pkmLayer As IFeatureLayer) As IFeature
	On Error GoTo ErrorHandler
	Dim pMap As IMap
	Dim pFeatcls As IFeatureClass
	Dim pQFilt As IQueryFilter
	Dim pFeatCursor As IFeatureCursor
	Dim pFeat As IFeature
	Dim pRelOp As IRelationalOperator
	Dim cpolyline As IPolyline
	Dim mpolyline As IPolyline
	
	Dim each_polygon As IGeometry
	Dim olapflag As Boolean
	Dim pTopo As ITopologicalOperator, pTopo1 As ITopologicalOperator
	Dim pFeatures As Collection
	Dim pBufGeom As IGeometry
	Dim pFilter As ISpatialFilter
	Dim pDisTable As IDisplayTable
	Dim strShapeFieldName As String
	Dim pFeatureClass As IFeatureClass
	Dim pPolygon As IPolygon
	
	Set pMap = pDoc.FocusMap
	Set pFeatures = New Collection
	Set Get_ContainKMFeat_old2 = Nothing
	Set pFilter = New SpatialFilter
	'---------------------------------------------------------
	If Not cFeat.Shape.GeometryType = esriGeometryPolyline Then Exit Function
	Set cpolyline = cFeat.ShapeCopy
	Dim pPt As IPoint
	Set pPt = cpolyline.FromPoint
	Set pTopo = pPt
	'Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 0.001)
	Set pBufGeom = pTopo.Buffer(0.001)
	Set pFilter.Geometry = pBufGeom
	
'	Set pTopo = cFeat.ShapeCopy
'	'Set pBufGeom = pTopo.Buffer(0.001)
'	Set pPolygon = pTopo.Buffer(0.01)
'	Set pFilter.Geometry = pPolygon
'	'Set pFilter.Geometry = pBufGeom
	
	pFilter.SpatialRel = esriSpatialRelIntersects
	
	Set pDisTable = pkmLayer
	Set pFeatureClass = pDisTable.DisplayTable
	
	strShapeFieldName = pFeatureClass.ShapeFieldName
	Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
	pFilter.GeometryField = pFeatureClass.ShapeFieldName
	
	Set pFeatCursor = pFeatureClass.Search(pFilter, False)
	Set pFeat = pFeatCursor.NextFeature
	
	If Not pFeat Is Nothing Then
		Do While Not pFeat Is Nothing
			pFeatures.Add pFeat
			Set pFeat = pFeatCursor.NextFeature
		Loop
	End If
	'MsgBox "pFeatures.Count=" & pFeatures.Count
	If pFeatures.Count = 0 Then Exit Function
	 
	Dim i As Long
	Dim searchgeom As esriCore.IGeometry
	Dim whereClause As String, str_linkid As String
	Dim lIndex As Long
	Dim sFeat As IFeature
	Dim pFeatCursor1 As IFeatureCursor
	str_linkid = ""
	lIndex = cFeat.Fields.FindField("LINK_ID")
	If lIndex = -1 Then Exit Function
	If Not IsNull(cFeat.Value(lIndex)) Then str_linkid = cFeat.Value(lIndex)
	whereClause = "LINK_ID=" & str_linkid
	Set pDisTable = pcLayer
	'Set pFeatureClass = pDisTable.DisplayTable
	Set pFeatureClass = pcLayer.FeatureClass
	'Set pFeatureClass = cFeat.Class
	For i = 1 To pFeatures.Count
		Set pFeat = pFeatures.item(i)
		'Highlight pFeat, pkmLayer, pDoc
		'MsgBox "step1"
		Set mpolyline = pFeat.Shape
		Set pTopo1 = mpolyline
		Set searchgeom = pTopo1.Buffer(0.001)
		Set pFeatCursor1 = Nothing
		Set pFeatCursor1 = SpatialQuery(pFeatureClass, searchgeom, esriCore.esriSpatialRelContains, whereClause)
'		Set pFeatCursor = SpatialQuery(pFeatureClass, searchgeom, esriSpatialRelOverlaps)
		Set sFeat = pFeatCursor1.NextFeature
		If Not sFeat Is Nothing Then
			Set Get_ContainKMFeat_old2 = pFeat
			'Highlight pFeat, pkmLayer, pDoc
			'Highlight sFeat, pcLayer, pDoc
			'MsgBox "Find a right kmfeat"
			'MsgBox "i=" & i
			Exit Function
		End If
'			Do Until sFeat Is Nothing
'				If (str_linkid = (sFeat.Value(sFeat.Fields.FindField("LINK_ID")))) Then
'					Set Get_ContainKMFeat = pFeat
'					'Highlight pFeat, pkmLayer, pDoc
'					Highlight sFeat, pcLayer, pDoc
'					'MsgBox "Find a right kmfeat"
'					MsgBox "whereClause=" & whereClause
'					Exit Function
'				End If
'				Set sFeat = pFeatCursor.NextFeature
'			Loop
	Next i
			 
	Exit Function
					
ErrorHandler:
	'MsgBox "basIRCreation.Get_ContainKMFeat: " & Err.Description
	Resume Next
End Function


Public Function Get_ContainFeatsByExp(pDoc As IMxDocument, kmFeat As IFeature, pexpLayer As IFeatureLayer, wclause As String) As IFeatureCursor
	On Error GoTo ErrorHandler
	Dim pMap As IMap
	Dim pFeatureClass As IFeatureClass
	Dim pFeatCursor As IFeatureCursor
	Dim pFilter As ISpatialFilter
	Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
	Dim pDisTable As IDisplayTable
	Dim strShapeFieldName As String
	
	Set pMap = pDoc.FocusMap
	Set Get_ContainFeatsByExp = Nothing
	 
	If pexpLayer Is Nothing Then Exit Function
	Set pTopo = kmFeat.ShapeCopy
	Set pBufGeom = pTopo.Buffer(0.001)
	Set pFilter = New SpatialFilter
	Set pFilter.Geometry = pBufGeom
	pFilter.SpatialRel = esriSpatialRelContains
	
	Set pDisTable = pexpLayer
	'If Not TypeOf pDisTable.DisplayTable Is IRelQueryTable Then
		'MsgBox "The ir_fclyr is not joined"
	'Else
		'MsgBox "The ir_fclyr is joined"
	'End If
	Set pFeatureClass = pDisTable.DisplayTable
	 
	DoEvents
	strShapeFieldName = pFeatureClass.ShapeFieldName
	Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
	pFilter.GeometryField = pFeatureClass.ShapeFieldName
	pFilter.whereClause = wclause
	Set pFeatCursor = pFeatureClass.Search(pFilter, False)
	Set Get_ContainFeatsByExp = pFeatCursor
	DoEvents
	
	Exit Function
					
ErrorHandler:
	'MsgBox "basIRCreation.Get_ContainFeatsByExp: " & Err.Description
	Resume Next
End Function


Public Function GetClosestFeature2(geom As IGeometry, searchDist As Double, pQueryFilter As IQueryFilter, pInFeatureClass As IFeatureClass) As IFeature
	Dim testDistance As Double
	Dim pProximity As IProximityOperator
	Dim pGeom As IGeometry
	Dim pTestFeature As IFeature
	Dim tempDist As Double
	Dim pPointFeature As IFeature
	Dim pLineFeature As IFeature
	Dim pAreaFeature As IFeature
	Dim pFeature As IFeature
	Dim pointTestDistance As Double
	Dim lineTestDistance As Double
	Dim areaTestDistance As Double
	
	On Error GoTo ErrorHandler
	
	' initialise some variables before entering the loop
	pointTestDistance = -1
	lineTestDistance = -1
	areaTestDistance = -1
	testDistance = -1
	
	Dim pFeatureCursor As IFeatureCursor
	
	Set pFeatureCursor = pInFeatureClass.Search(pQueryFilter, False)
			
	' find the closest feature to the cursor position
	Set pProximity = geom
	Set pTestFeature = pFeatureCursor.NextFeature
'	If pTestFeature Is Nothing Then
'		MsgBox "There is no feature in FClass!"
'	Else
'		MsgBox "There are features in FClass!"
'	End If
	Do While (Not pTestFeature Is Nothing)
		Set pGeom = pTestFeature.Shape
		tempDist = pProximity.ReturnDistance(pGeom)
		'[MsgBox "tempDist=" & tempDist & "searchDist=" & searchDist
		If (tempDist < searchDist) Then
			'MsgBox tempDist & " < " & searchDist & pTestFeature.Value(pTestFeature.Fields.FindField("eqt_id"))
			Select Case pGeom.GeometryType
				Case esriGeometryPoint
					If (pointTestDistance < 0) Then pointTestDistance = tempDist + 1
					If (tempDist < pointTestDistance) Then
						pointTestDistance = tempDist
						Set pPointFeature = pTestFeature
					End If
				Case esriGeometryPolyline
					If (lineTestDistance < 0) Then lineTestDistance = tempDist + 1
					If (tempDist < lineTestDistance) Then
						lineTestDistance = tempDist
						Set pLineFeature = pTestFeature
					End If
				Case esriGeometryPolygon
					If (areaTestDistance < 0) Then areaTestDistance = tempDist + 1
					If (tempDist < areaTestDistance) Then
						areaTestDistance = tempDist
						Set pAreaFeature = pTestFeature
					End If
			End Select
		End If
		Set pTestFeature = pFeatureCursor.NextFeature
	Loop
	
	' if a feature was found within search tolerance return it
	' in order of geometry priority
	If (Not pPointFeature Is Nothing) Then
		Set pFeature = pPointFeature
	ElseIf (Not pLineFeature Is Nothing) Then
		Set pFeature = pLineFeature
	ElseIf (Not pAreaFeature Is Nothing) Then
		Set pFeature = pAreaFeature
	End If

	Set GetClosestFeature2 = pFeature
	
	Exit Function
ErrorHandler:
	Set GetClosestFeature2 = Nothing
	'MsgBox "An unexpected error has occured with the Find Nearest Feature tool." & vbCr & vbCr & _
			'"Details : " & Err.Description, vbExclamation + vbOKOnly, "Error"
	Resume Next
End Function


Public Function Get_IRBlockingFlag(loc_detail As String) As Boolean
	On Error GoTo ErrorHandler
	Dim exp_conn As ADODB.Connection
	Dim strSQL As String
	Dim rstlink As ADODB.Recordset
	Dim blkvalue As Integer
			
	Get_IRBlockingFlag = False
			
	Set exp_conn = OpenDBOConn
	If exp_conn Is Nothing Then
		MsgBox "Can't open DB"
		Call gLogMsgHandler("Can't open DB for accessing table KPE_ITPT_ENTEXT_MAPPING")
		Exit Function
	End If
			
	Set rstlink = New ADODB.Recordset
	'strSQL = "Select * from " & gdbpath & "KPE_ITPT_ENTEXT_MAPPING WHERE ITPT_LOC_DETAIL = '" & loc_detail & "'"
	strSQL = "Select * from " & gdbpath & "KPE_MCE_ITPT_ENTEXT_MAPPING WHERE ITPT_LOC_DETAIL = '" & loc_detail & "'"
	'MsgBox strSQL
	rstlink.Open strSQL, _
			exp_conn, _
			ADODB.adOpenDynamic, _
			ADODB.adLockOptimistic
	'MsgBox "Open Table OK"
	
	If Not rstlink.EOF Then
		rstlink.MoveFirst
		If Not IsNull(rstlink!ITPT_CREATE_FLAG) Then
			blkvalue = rstlink!ITPT_CREATE_FLAG
			'MsgBox "Got create_flag=" & blkvalue
			If blkvalue = 0 Then
				Get_IRBlockingFlag = True
				'MsgBox "Got KPE EntExt"
			Else
				Get_IRBlockingFlag = False
			End If
		End If
			
	Else
		Get_IRBlockingFlag = False
		'MsgBox "There is no this ZONE Info."
	End If

	rstlink.Close
	Set rstlink = Nothing
	exp_conn.Close
	Set exp_conn = Nothing
	Exit Function
ErrorHandler:
	rstlink.Close
	Set rstlink = Nothing
	exp_conn.Close
	Set exp_conn = Nothing
	'MsgBox "basIRCreation: Get_IRBlockingFlag: " & Err.Description
	Resume Next
End Function

Public Function Check_EACJunction_Selected(pMxDoc As IMxDocument, pFeatLayer As IFeatureLayer, SelPoint As IPoint, _
				ByRef pJnFeat As IFeature) As Boolean
	On Error GoTo ErrHandler
	If pFeatLayer Is Nothing Then
		Exit Function
	End If
	
	Set pJnFeat = Nothing
	
	Dim pJunctPolygon As IPolygon
	Dim pFeature As IFeature
	Dim pFtrSel As IFeatureSelection
	Dim pSpFltr As ISpatialFilter

	Set pFtrSel = pFeatLayer
	
	'locate EAC junction within extent
	Set pSpFltr = New SpatialFilter
	pSpFltr.SpatialRel = esriSpatialRelIntersects
	Set pSpFltr.Geometry = pMxDoc.ActiveView.Extent
	
	pFtrSel.Clear
	pFtrSel.SelectFeatures pSpFltr, esriSelectionResultNew, False
	
	Dim pEnumFeat As IEnumFeature
	Set pEnumFeat = pMxDoc.FocusMap.FeatureSelection
	
	Dim pEnumFeatureSetup As IEnumFeatureSetup
	Set pEnumFeatureSetup = pEnumFeat 'QI
	pEnumFeatureSetup.AllFields = True
	
	Set pFeature = pEnumFeat.Next
	Do While (Not pFeature Is Nothing)
		Set pJunctPolygon = pFeature.ShapeCopy

		If Check_PolygonContainsPoint(pJunctPolygon, SelPoint) = True Then
			Set pJnFeat = pFeature
			Check_EACJunction_Selected = True
			pFtrSel.Clear
			Exit Function
		End If
		Set pFeature = pEnumFeat.Next
	Loop
	pFtrSel.Clear
	Check_EACJunction_Selected = False
	Exit Function
ErrHandler:
	MsgBox "basIRCreation (Check_EACJunction_Selected) Err:" & Err.Description
	pFtrSel.Clear
	Check_EACJunction_Selected = False
End Function


Public Function GetJunctionLinkFeatSet(pJunctFeat As esriCore.IFeature, pLinkFClass As IFeatureClass, pJPt As esriCore.IPoint) As Collection
	On Error GoTo ErrHandler
	Dim str1stLinkID As String
	'str1stLinkID = pJunctFeat.Value(pJunctFeat.Fields.FindField("FirstLk"))
	
	Dim strLinkID As String
	Dim pPolyline As IPolyline
	Dim pEndPt As IPoint
	
	Dim pJuncPolygon As IPolygon
	Set pJuncPolygon = pJunctFeat.ShapeCopy
	
	Dim pFeatureCol As Collection
	Dim pTopo As ITopologicalOperator
	Dim pFeat As IFeature
	Dim pFeatCursor As IFeatureCursor
	Set pFeatureCol = New Collection
	
	Dim pGeom As IGeometry
'	Set pGeom = pJunctFeat.Shape
'	Set pTopo = pGeom
	
	'using the junction pt to create a buffer
	Set pTopo = pJPt
	Set pGeom = pTopo.Buffer(0.01)
	
	Set pFeatCursor = SpatialQuery(pLinkFClass, pGeom, esriSpatialRelIntersects, "")
	
'	Dim tmpCnt As Integer
'	tmpCnt = 0
	Set pFeat = pFeatCursor.NextFeature
	Do While Not pFeat Is Nothing
'		tmpCnt = tmpCnt + 1
		Set pPolyline = pFeat.Shape
		Set pEndPt = New Point
		Set pEndPt = pPolyline.ToPoint

		If Check_PolygonContainsPoint(pJuncPolygon, pEndPt) = True Then
'			MsgBox "found"
'			strLinkID = pFeat.Value(pFeat.Fields.FindField("LINK_ID"))
'			MsgBox pFeat.OID
			pFeatureCol.Add pFeat
		End If
			
		Set pFeat = pFeatCursor.NextFeature
	Loop
'		MsgBox tmpCnt
	Set GetJunctionLinkFeatSet = pFeatureCol
	Exit Function
ErrHandler:
	MsgBox "basIRCreation (GetJunctionLinkFeatSet): " & Err.Description
End Function


Public Function SequenceJuncFeat(ByRef pFeatureCol As Collection, p1stFeat As esriCore.IFeature, ByRef arrFeatOID() As String)
	On Error GoTo ErrHandler
	Dim pFeat As IFeature
	Dim p1stFeatPolyline As IPolyline
	Dim p1stFeatFromPt As IPoint
	Dim p1stFeatToPt As IPoint
	Dim pFeatPolyline As IPolyline
	Dim pFeatFromPt As IPoint
	
	Dim p1stFeatPolylineRev As IPolyline
	Dim pFeatPolylineRev As IPolyline
	
	Dim pLine As ILine
	Dim dLenShortestFeat As Double
	Dim dLenFeat As Double
	
	Set p1stFeatPolyline = p1stFeat.Shape
	Set p1stFeatFromPt = New Point
	Set p1stFeatFromPt = p1stFeatPolyline.FromPoint
	Set p1stFeatToPt = New Point
	Set p1stFeatToPt = p1stFeatPolyline.ToPoint
	
	Dim dLen1stFeat As Double
	dLen1stFeat = p1stFeatPolyline.length
	
	dLenShortestFeat = p1stFeatPolyline.length
'	MsgBox "1st Feat Len " & dLenShortestFeat
	Dim pPtOut As IPoint
	Dim pPtFrom As IPoint
	Dim pPtTo As IPoint
	Set pPtOut = New Point
	
	Dim iFeatColCount As Integer
	iFeatColCount = pFeatureCol.Count
	
	'ReDim pSortFeat(iFeatColCount - 1) As IFeature
	ReDim strSortFeat(iFeatColCount - 1) As String
	ReDim dSortFeatAngle(iFeatColCount - 1) As Double
'	Dim j As Integer
'
'	Dim pSortFeatCol As ICollection
'	Set pSortFeatCol = New Collection
	
	Dim i As Integer
	For i = 1 To iFeatColCount
		Set pFeat = pFeatureCol.item(i)
		If pFeat Is Nothing Then
			MsgBox i & " No feat in collection"
			Exit Function
		End If
		If pFeat.OID <> p1stFeat.OID Then
			Set pFeatPolyline = pFeat.Shape
			dLenFeat = pFeatPolyline.length
			If dLenFeat < dLen1stFeat Then 'this feat is shorter than the 1st Feat
				'If dLenFeat < dLenShortestFeat Then 'this feat is shorter than the 1st Feat
				dLenShortestFeat = dLenFeat

				Set p1stFeatPolylineRev = p1stFeatPolyline
				p1stFeatPolylineRev.ReverseOrientation
				p1stFeatPolylineRev.QueryPoint esriExtendTangentAtFrom, dLenShortestFeat, False, pPtOut
				If pPtOut Is Nothing Then
						MsgBox "No OutPt"
						Exit Function
				End If
				Set pPtFrom = pPtOut
				Set pPtTo = pFeatPolyline.FromPoint
			Else
				'From Pt is the 1st Feat From Pt
				'To Pt is the Pt on Feat that is Len (Radius) away from the Feat End Pt
				dLenShortestFeat = dLen1stFeat
				Set pPtFrom = p1stFeatFromPt
				Set pFeatPolylineRev = pFeatPolyline
				pFeatPolylineRev.ReverseOrientation
				pFeatPolylineRev.QueryPoint esriExtendTangentAtFrom, dLenShortestFeat, False, pPtOut
				If pPtOut Is Nothing Then
						MsgBox "No OutPt"
						Exit Function
				End If
				Set pPtTo = pPtOut
			End If
				
			Set pLine = New esriCore.Line
			pLine.PutCoords pPtFrom, pPtTo
			Dim dAngle As Double
			dAngle = CalculateArcAngle(pPtFrom, pPtTo, dLenShortestFeat)
			If GetPointSide(pLine, p1stFeatToPt) = False Then
				dAngle = 360 - dAngle
			End If
			dSortFeatAngle(i - 1) = dAngle
			'Set pSortFeat(i - 1) = pFeat
			strSortFeat(i - 1) = pFeat.OID
'			MsgBox pFeat.OID & ", " & dAngle
		Else
			dSortFeatAngle(i - 1) = 0
			'Set pSortFeat(i - 1) = pFeat
			strSortFeat(i - 1) = pFeat.OID
		End If
	Next i
'
'	For i = 0 To iFeatColCount - 1 'UBound(pSortFeat)
''		Set pFeat = pSortFeat(j)
''		MsgBox pFeat.OID
'		MsgBox "b4 sort : " & dSortFeatAngle(i)
'	Next i
	
	SortArray dSortFeatAngle(), strSortFeat()
	
	'SequenceJuncFeat = pSortFeat()
	arrFeatOID() = strSortFeat()
'	Dim j As Integer
'	For j = 0 To iFeatColCount - 1 'UBound(pSortFeat)
'		Set pFeat = pSortFeat(j)
'		MsgBox pFeat.OID
''		MsgBox dSortFeatAngle(j)
'	Next j
	Exit Function
ErrHandler:
	MsgBox "basIRCreation (SequenceJuncFeat): " & Err.Description
End Function


Public Function ReSetJunctLocCode(strIn As String) As String
	On Error GoTo ErrHandler
	Dim Position As Integer
	Dim n As Integer
	Dim retStr As String
	
	n = 5 'fifth occurrence
'	MsgBox "Input Str: " & strIn
	Position = 0
	Do
		Position = InStr(Position + 1, strIn, "|")
		n = n - 1
	Loop Until Position = 0 Or n = 0
	
	retStr = Left$(strIn, Position) & "3|" & Right$(strIn, Len(strIn) - Position - 2)
'		MsgBox retStr
	ReSetJunctLocCode = retStr
	Exit Function
ErrHandler:
	MsgBox "basIRCreation (ReSetJunctLocCode): " & Err.Description
End Function


Private Function SortArray(ByRef AngleArray() As Double, ByRef FeatArray() As String)
	On Error GoTo ErrHandler
	Dim Sorted As Boolean
	Sorted = False
	Dim Temp As Double
	'Dim pTempFeat As IFeature
	Dim TempFeatOID As String
	Dim X As Integer
	Do While Not Sorted
		Sorted = True
		For X = 0 To UBound(AngleArray) - 1
			If AngleArray(X) > AngleArray(X + 1) Then
				Temp = AngleArray(X + 1)
				'Set pTempFeat = FeatArray(X + 1)
				TempFeatOID = FeatArray(X + 1)
				AngleArray(X + 1) = AngleArray(X)
				FeatArray(X + 1) = FeatArray(X)
				AngleArray(X) = Temp
				'Set FeatArray(X) = pTempFeat
				FeatArray(X) = TempFeatOID
				Sorted = False
			End If
		Next X
	Loop
	Exit Function
ErrHandler:
	MsgBox "basIRCreation (SortArray): " & Err.Description
End Function


Private Function CalculateAngle(pPt1 As IPoint, pPt2 As IPoint) As Double
	On Error GoTo ErrHandler

	Dim pLine As esriCore.ILine
	Set pLine = New esriCore.Line
	pLine.PutCoords pPt1, pPt2

	Dim Angle As Double
	Angle = (pLine.Angle * 180) / 3.14159

	If Angle < 0 Then 'negative- clockwise from 0 deg at right plane
		Angle = 360 + Angle 'do this to get the +ve angle from 0 deg at right plane, anti-clockwise dir
	End If

	CalculateAngle = Angle
	Exit Function
ErrHandler:
	MsgBox "basIRCreation (CalculateAngle): " & Err.Description
End Function


Private Function CalculateArcAngle(pFromPt As IPoint, pToPt As IPoint, dRadius As Double) As Double
	On Error GoTo ErrHandler
	
	Dim bCCW As Boolean 'default is false
	Dim bMinor As Boolean
	Dim pConstructCircularArc As IConstructCircularArc2
	Dim pCArc As ICircularArc
	
	Set pConstructCircularArc = New CircularArc
	Set pCArc = pConstructCircularArc

	Dim strmsg As String
	pConstructCircularArc.ConstructEndPointsRadius pFromPt, pToPt, bCCW, dRadius, True

	Dim pNewCArc As ICircularArc
	Set pNewCArc = pCArc

	CalculateArcAngle = ((pCArc.CentralAngle * 180) / 3.14159) * -1 '-ve value, *1 to return +ve

	Exit Function
ErrHandler:
'	MsgBox "basIRCreation (CalculateArcAngle): " & Err.Description & ", " & Err.Number
'	MsgBox "Radius : " & dRadius & " ToPt : " & pToPt.X & ", " & pToPt.Y & " FromPt " & pFromPt.X & ", " & pFromPt.Y
	CalculateArcAngle = -1
End Function

Private Function CalculateArcAngle0(pCentrePt As IPoint, pFromPt As IPoint, dChordLen As Double) As Double
	On Error GoTo ErrHandler

	Dim pConstructCircularArc As IConstructCircularArc2
	Dim pCArc As ICircularArc
	
	Set pConstructCircularArc = New CircularArc
	Set pCArc = pConstructCircularArc

'	On Error Resume Next
	pConstructCircularArc.ConstructChordDistance pCentrePt, pFromPt, False, dChordLen
'	pConstructCircularArc.ConstructChordDistanceEx pCentrePt, pFromPt, True, dChordLen, False
	
	CalculateArcAngle0 = (pCArc.CentralAngle * 180) / 3.14159

	Exit Function
ErrHandler:
	MsgBox "basIRCreation (CalculateArcAngle0): " & Err.Description & ", " & Err.Number
	CalculateArcAngle0 = -1
End Function


Private Function GetPointSide(pLine As ILine, pPoint As IPoint) As Boolean
	Dim pCurve As ICurve
	Dim outPoint As IPoint
	Dim dAlong As Double, dFrom As Double
	Dim bRight As Boolean
	On Error GoTo EH
'	Set pCurve = pLine
'	pCurve.QueryPointAndDistance 0, pPoint, False, outPoint, dAlong, dFrom, bRight
	pLine.QueryPointAndDistance 0, pPoint, False, outPoint, dAlong, dFrom, bRight
	GetPointSide = bRight
	Set pCurve = Nothing
	Set outPoint = Nothing
	Exit Function
EH:
	MsgBox Err.Description
End Function
