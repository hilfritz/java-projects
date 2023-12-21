Attribute VB_Name = "basFlash"
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 08/08/2003
'--------------------------------------------------------------
Option Explicit
Private Declare Sub Sleep Lib "kernel32" (ByVal dwMilliseconds As Long)
Private Sub FlashLine(pDisplay As IScreenDisplay, pGeometry As IGeometry)
On Error Resume Next
  Dim pLineSymbol As ISimpleLineSymbol
  Dim pSymbol As ISymbol
  Dim pRGBColor As IRgbColor
  
  Set pRGBColor = New RgbColor
  'pRGBColor.Green = 128
  pRGBColor.RGB = RGB(0, 255, 255)
  Set pLineSymbol = New SimpleLineSymbol
  pLineSymbol.Width = 4
  pLineSymbol.Color = pRGBColor
  
  Set pSymbol = pLineSymbol
  pSymbol.ROP2 = esriROPNotXOrPen
  
  pDisplay.SetSymbol pLineSymbol
  pDisplay.DrawPolyline pGeometry
  Sleep 300
  pDisplay.DrawPolyline pGeometry
  
  Set pLineSymbol = Nothing
  Set pSymbol = Nothing
  Set pRGBColor = Nothing
End Sub
Private Sub FlashPolygon(pDisplay As IScreenDisplay, pGeometry As IGeometry)
On Error Resume Next
  Dim pFillSymbol As ISimpleFillSymbol
  Dim pSymbol As ISymbol
  Dim pRGBColor As IRgbColor
  
  Set pRGBColor = New RgbColor
  'pRGBColor.Green = 128
  pRGBColor.RGB = RGB(0, 255, 255)
  Set pFillSymbol = New SimpleFillSymbol
  pFillSymbol.Outline = Nothing
  pFillSymbol.Color = pRGBColor
  
  
  Set pSymbol = pFillSymbol
  pSymbol.ROP2 = esriROPNotXOrPen
  
  pDisplay.SetSymbol pFillSymbol
  pDisplay.DrawPolygon pGeometry
  Sleep 300
  pDisplay.DrawPolygon pGeometry
  
  Set pFillSymbol = Nothing
  Set pSymbol = Nothing
  Set pRGBColor = Nothing
End Sub
Private Sub FlashPoint(pDisplay As IScreenDisplay, pGeometry As IGeometry)
On Error Resume Next
  Dim pMarkerSymbol As ISimpleMarkerSymbol
  Dim pSymbol As ISymbol
  Dim pRGBColor As IRgbColor
  
  Set pRGBColor = New RgbColor
  'pRGBColor.Green = 128
  pRGBColor.RGB = RGB(0, 255, 255)
  Set pMarkerSymbol = New SimpleMarkerSymbol
  'pMarkerSymbol.Style = esriSMSCircle
  With pMarkerSymbol
    .Size = 13
    .Color = pRGBColor
    .Style = esriSMSCircle
    '.Style = esriSMSX
  End With
   
  Set pSymbol = pMarkerSymbol
  pSymbol.ROP2 = esriROPNotXOrPen
  
  pDisplay.SetSymbol pMarkerSymbol
  pDisplay.DrawPoint pGeometry
  Sleep 300
  pDisplay.DrawPoint pGeometry
  
  Set pMarkerSymbol = Nothing
  Set pSymbol = Nothing
  Set pRGBColor = Nothing
End Sub
Private Sub FlashMultiPoint(pDisplay As IScreenDisplay, pGeometry As IGeometry)
On Error Resume Next
  Dim pMarkerSymbol As ISimpleMarkerSymbol
  Dim pSymbol As ISymbol
  Dim pRGBColor As IRgbColor
  
  Set pRGBColor = New RgbColor
  'pRGBColor.Green = 128
  pRGBColor.RGB = RGB(0, 255, 255)
  'pRGBColor.RGB = RGB(128, 128, 0)
  Set pMarkerSymbol = New SimpleMarkerSymbol
  With pMarkerSymbol
    .Size = 13
    .Color = pRGBColor
    .Style = esriSMSCircle
    '.Style = esriSMSX
  End With
  
  Set pSymbol = pMarkerSymbol
  pSymbol.ROP2 = esriROPNotXOrPen
  
  pDisplay.SetSymbol pMarkerSymbol
  pDisplay.DrawMultipoint pGeometry
  Sleep 400
  pDisplay.DrawMultipoint pGeometry
  
  Set pMarkerSymbol = Nothing
  Set pSymbol = Nothing
  Set pRGBColor = Nothing
End Sub
Public Sub FlashFeature(pFeature As IFeature, pMxDoc As IMxDocument)
On Error Resume Next
  ' Start Drawing on screen
'  Dim lIndex0 As Long
'  Dim eqtid As String
'  lIndex0 = pFeature.Fields.FindField("EQT_ID")
'  If lIndex0 = -1 Then
'    Exit Sub
'  End If
'  If Not IsNull(pFeature.Value(lIndex0)) Then eqtid = CStr(pFeature.Value(lIndex0))
'  MsgBox "Refreshed eqt_id=" & eqtid
  
  pMxDoc.ActiveView.ScreenDisplay.StartDrawing 0, esriNoScreenCache
  
  ' Switch functions based on Geomtry type
  Select Case pFeature.Shape.GeometryType
    Case esriGeometryPolyline
        'MsgBox "This This Is Polyline."
        FlashLine pMxDoc.ActiveView.ScreenDisplay, pFeature.Shape
    Case esriGeometryPolygon
        'MsgBox "This is Polygon!"
        FlashPolygon pMxDoc.ActiveView.ScreenDisplay, pFeature.Shape
    Case esriGeometryMultipoint
        'MsgBox "This is Multipoint!"
        FlashMultiPoint pMxDoc.ActiveView.ScreenDisplay, pFeature.Shape
    Case esriGeometryPoint
        'MsgBox "This is Point!"
        FlashPoint pMxDoc.ActiveView.ScreenDisplay, pFeature.Shape
  End Select
  
  ' Finish drawing on screen
  pMxDoc.ActiveView.ScreenDisplay.FinishDrawing
End Sub

Public Sub RefreshRouteEventLayer(pMxDoc As IMxDocument, groupname As String, etab_name As String, elyr_name As String, reflyr_name As String, _
    routid As String, eventid As String, fromfld As String, tofld As String, Optional offsetfld As String)
On Error Resume Next
  ' Get the Event Table
  'Dim pMxDoc As IMxDocument
  'Set pMxDoc = ThisDocument
  Dim pMap As IMap
  Set pMap = pMxDoc.FocusMap
  
  'DoEvents
  
  Dim pDS As IDataset
  
  Dim pEventTable As ITable
  'Set pEventTable = OpenSDETable("GISDBO.GIS_PMCS_LIGHTING_LINEDIMLVL")
'  If gfallback_flag Then
'    Set pEventTable = OpenGEOTable(gfbackDBfileDir, etab_name)
'  Else
    Set pEventTable = OpenSDETable(etab_name)
'  End If
  
  If pEventTable Is Nothing Then
    'MsgBox "Could not find event table", vbExclamation, "RefreshRouteEventLayer"
    Exit Sub
  End If
  
  Dim pFPntLayer As IFeatureLayer
  Dim pFPntFCls As IFeatureClass
  Set pFPntLayer = Get_pfeatureLayer(pMxDoc, groupname, reflyr_name)
  Dim pEvntLayer As IFeatureLayer
  'Set pEvntLayer = GetFeatureLayer(elyr_name, pMap)
  Set pEvntLayer = Get_pfeatureLayer(pMxDoc, groupname, elyr_name)
  If pFPntLayer Is Nothing Then
    'MsgBox "Could not find the equipement feature class", vbExclamation, "LocateEqptOnEwaybyKM"
    Exit Sub
  End If
  Set pFPntFCls = pFPntLayer.FeatureClass
      
  '+++ Create the route event source ...
  Dim pName As IName
  Dim pRMLName As IRouteLocatorName
  Set pDS = pFPntFCls
  Set pName = pDS.FullName
  Set pRMLName = New RouteMeasureLocatorName
  With pRMLName
    Set .RouteFeatureClassName = pName
    '.RouteIDFieldName = "DIM_EQT_ID"
    .RouteIDFieldName = routid
    .RouteIDIsUnique = True
    .RouteMeasureUnit = esriUnknownUnits
  End With

  '+++ Create the route event properties
  Dim pRtProp As IRouteEventProperties2
  Dim pRMLnProp As IRouteMeasureLineProperties
  Set pRtProp = New RouteMeasureLineProperties
  With pRtProp
    .EventMeasureUnit = esriUnknownUnits
    '.EventRouteIDFieldName = "EQT_ID"
    .EventRouteIDFieldName = eventid
    .MDirectionOffsetting = True
  End With
  Set pRMLnProp = pRtProp
  'pRMLnProp.FromMeasureFieldName = "START_LEVEL"
  'pRMLnProp.ToMeasureFieldName = "DIM_LEVEL"
  pRMLnProp.FromMeasureFieldName = fromfld
  pRMLnProp.ToMeasureFieldName = tofld
  
  Set pDS = pEventTable
  Set pName = pDS.FullName
  Dim pRESN As IRouteEventSourceName
  Set pRESN = New RouteEventSourceName
  With pRESN
    Set .EventTableName = pName
    Set .EventProperties = pRMLnProp
    Set .RouteLocatorName = pRMLName
  End With

  '+++ Set the route event source data
  Dim pEventFC As IFeatureClass
  Dim pFLayer As IFeatureLayer
  Set pName = pRESN
  Set pEventFC = pName.Open
  
  '+++ Create the layer and add it to the current map
  Dim pActive As IActiveView
  Set pEvntLayer.FeatureClass = pEventFC
  
  '------------------------- Change the source one more time-----------------------------
  With pRtProp
    '.LateralOffsetFieldName = "OFFSET"
    If (Not IsMissing(offsetfld)) Then .LateralOffsetFieldName = offsetfld
    
  End With
  Set pRMLnProp = pRtProp
  pRMLnProp.FromMeasureFieldName = fromfld
  pRMLnProp.ToMeasureFieldName = tofld
     
  Set pDS = pEventTable
  Set pName = pDS.FullName
  With pRESN
    Set .EventProperties = pRMLnProp
  End With

  '+++ Open a route event source name object
  Set pName = pRESN
  Set pEventFC = pName.Open
  
  '+++ Create the layer and add it to the current map
  Set pEvntLayer.FeatureClass = pEventFC
  '-----------------------Go to refresh Event layer---------------------
  'Set pFLayer.FeatureClass = pEventFC
  'pFLayer.Name = pDS.BrowseName + "_Events"  '+++ "Pavement_Events"
  'pMap.DeleteLayer pEvntLayer
  'pMap.AddLayer pEvntLayer
    
  Set pActive = pMxDoc.ActiveView
  'pActive.Refresh
  pActive.PartialRefresh esriViewGeography, pEvntLayer, Nothing
  'MsgBox "Refresh EventLayer"
  'Set pEventTable = Nothing
  Set pRMLName = Nothing
End Sub
'-----------------------FCT EQT Refresh in FCT Tunnel View--------------------------------------------
Public Sub Refresh_FCTunView(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, wclause As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    'MsgBox "Layer=" & pFeatureLayer.name
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
    'MsgBox "Into FCTunView..."
    If pFeature Is Nothing Then
        'MsgBox "Can't find a Fearure"
        Exit Sub
    End If
    'MsgBox "Find a Fearure:  etype=" & etype
    Set tmpvent = New Envelope
    Select Case UCase(etype)
        Case "FCTDET"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 11
        Case "FCTETS"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "FCTPTZ"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 11
        Case "FCTNES_NLTS"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
             'MsgBox "Finish refresh NES or NLTS in Tunnel view"
        Case "FCTLUS", "FCTIR"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            tmpvent.XMin = cPoint.X - 200
            tmpvent.XMax = cPoint.X + 200
            tmpvent.YMin = cPoint.Y - 200
            tmpvent.YMax = cPoint.Y + 200
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            'MsgBox "Finish refresh LUS in Tunnel view"
        Case "FCTAVMS"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_ST_FCTUN_BSVMS" Then
                tmpvent.XMin = cPoint.X - 150
                tmpvent.XMax = cPoint.X + 220
                tmpvent.YMin = cPoint.Y - 210
                tmpvent.YMax = cPoint.Y + 210
            Else
                tmpvent.XMin = cPoint.X - 80
                tmpvent.XMax = cPoint.X + 1200
                tmpvent.YMin = cPoint.Y - 1550
                tmpvent.YMax = cPoint.Y + 150
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            'MsgBox "Finish refresh TTD in Tunnel view"
            
        Case "FCTTMD"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_ST_FCTUN_BSVMS" Then
                tmpvent.XMin = cPoint.X - 200
                tmpvent.XMax = cPoint.X + 180
                tmpvent.YMin = cPoint.Y - 300
                tmpvent.YMax = cPoint.Y + 300
            Else
                tmpvent.XMin = cPoint.X - 80
                tmpvent.XMax = cPoint.X + 2000
                tmpvent.YMin = cPoint.Y - 1394
                tmpvent.YMax = cPoint.Y + 110
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
       Case "FCTAMS"
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 2
       Case "FCTTLS"
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 2
            
    End Select
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_TunView: " & Err.Description
    Resume Next
End Sub
