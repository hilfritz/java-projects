Attribute VB_Name = "basSelect"
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 05/11/2003
'--------------------------------------------------------------
Option Explicit
Public Sub SelectFeats_BySpace(pApp As IApplication)
On Error Resume Next
    Dim pMxApp As IMxApplication
    Dim pMxDoc As IMxDocument
    Dim pMap As IMap
    Dim pActiveView As IActiveView
    Dim pEnvelope As IEnvelope
    
    Set pMxApp = pApp
    Set pMxDoc = pApp.Document
    Set pMap = pMxDoc.FocusMap
    Set pActiveView = pMap
   
    Set pEnvelope = pMxDoc.CurrentLocation.Envelope
    pEnvelope.Expand pMxDoc.SearchTolerance * 4, pMxDoc.SearchTolerance * 4, False
    'pEnvelope.Expand pMxDoc.SearchTolerance, pMxDoc.SearchTolerance, False
    'Refresh the old selection to erase it
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    'MsgBox "step1"
    'Perform the selection using a point (MousePointer Location)
    'pMap.SelectByShape pEnvelope, pMxApp.SelectionEnvironment, False
    
    pMap.SelectByShape pEnvelope, Nothing, False
    'Refresh again to draw the new selection
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'MsgBox "step2"
End Sub
Public Sub GetClosestSelectedFeature(pMap As IMap, pPoint As esriCore.IPoint, pFeature As esriCore.IFeature)
  On Error GoTo ErrorHandler

  Dim testDist As Double
  Dim pProximity As esriCore.IProximityOperator
  Dim pGeom As esriCore.IGeometry
  Dim pTestFeature As esriCore.IFeature
  Dim tempDist As Double
  Dim pSelected As esriCore.IEnumFeature
  
  ' find the closest feature to the cursor position
  Set pProximity = pPoint
  
  'MsgBox "mapSelect_Count=" & pMap.SelectionCount
  
  Set pSelected = pMap.FeatureSelection
  pSelected.Reset
  
  ' get the first point to test the rest against
  Set pTestFeature = pSelected.Next
  
  Set pGeom = pTestFeature.ShapeCopy
  
  testDist = pProximity.ReturnDistance(pGeom)
  
  Set pFeature = pTestFeature
  Do
    Set pTestFeature = pSelected.Next
    If (Not pTestFeature Is Nothing) Then
      Set pGeom = pTestFeature.Shape
      tempDist = pProximity.ReturnDistance(pGeom)

      If (tempDist < testDist) Then
        testDist = tempDist
        Set pFeature = pTestFeature
      End If
    End If
  Loop While (Not pTestFeature Is Nothing)
  
  pMap.ClearSelection
  Exit Sub
ErrorHandler:
  'MsgBox "basSelect.GetClosestSelectedFeature:  " & Err.Description
  Resume Next
End Sub

Public Sub GetClosestFeatureInCol(pMap As IMap, pSelected As Collection, pPoint As esriCore.IPoint, pFeature As esriCore.IFeature)
  On Error GoTo ErrorHandler
  Dim pActiveView As IActiveView
  Dim testDist As Double
  Dim pProximity As esriCore.IProximityOperator
  Dim pGeom As esriCore.IGeometry
  Dim pTestFeature As esriCore.IFeature
  Dim tempDist As Double
  Dim i As Long

  ' find the closest feature to the cursor position
  Set pProximity = pPoint
   ' MsgBox "mapSelect_Count=" & pSelected.Count
  ' get the first point to test the rest against
  Set pTestFeature = pSelected.item(1)
  Set pGeom = pTestFeature.ShapeCopy
  testDist = pProximity.ReturnDistance(pGeom)
  Set pFeature = pTestFeature
  
  If pSelected.Count > 1 Then
    For i = 2 To pSelected.Count
      Set pTestFeature = pSelected.item(i)
      If (Not pTestFeature Is Nothing) Then
        Set pGeom = pTestFeature.Shape
        tempDist = pProximity.ReturnDistance(pGeom)
        If (tempDist < testDist) Then
          testDist = tempDist
          Set pFeature = pTestFeature
        End If
      End If
    Next i
  End If
  
  Exit Sub
ErrorHandler:
  'MsgBox "basSelect.GetClosestFeatureInCol:  " & Err.Description
  Resume Next
End Sub


