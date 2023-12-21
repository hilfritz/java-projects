VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "clsSelectLUS"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit

Implements ICommand
Implements ITool

Private m_pApp As IApplication
Private m_pFeedbackEnv As INewEnvelopeFeedback
Private m_pPoint As IPoint
Private m_bIsMouseDown As Boolean
Private m_pBitmap As IPictureDisp
Private m_pCursor As IPictureDisp
Private m_pCursorMove As IPictureDisp

Dim pMouseCursor As IMouseCursor

Private Sub Class_Initialize()
  On Error GoTo ErrorHandler

  Set m_pBitmap = LoadResPicture("SELECT", vbResBitmap)
  'Set m_pCursorMove = LoadResPicture("SelectMove", vbResCursor)
  Set m_pCursor = LoadResPicture("CSELECT", vbResCursor)

  Exit Sub
ErrorHandler:
  'MsgBox "clsSelectLUS_Class_Initialize: " & Err.Description
  Resume Next
  
End Sub

Private Sub Class_Terminate()
  On Error GoTo ErrorHandler

  Set m_pApp = Nothing
  Set m_pBitmap = Nothing
  Set m_pCursor = Nothing
  Set m_pCursorMove = Nothing

  Exit Sub
ErrorHandler:
  'MsgBox "clsSelectLUS_Class_Terminate: " & Err.Description
  Resume Next
End Sub

Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  ICommand_Bitmap = m_pBitmap
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "SelectLUS"
End Property

Private Property Get ICommand_Category() As String
  ICommand_Category = "iw_gis Com/tools"
End Property

Private Property Get ICommand_Checked() As Boolean
  ICommand_Checked = False
End Property

Private Property Get ICommand_Enabled() As Boolean
  ICommand_Enabled = True
End Property

Private Property Get ICommand_HelpContextID() As Long
  ' No help implemented for this tool
End Property

Private Property Get ICommand_HelpFile() As String
  ' No help implemented for this tool
End Property

Private Property Get ICommand_Message() As String
  ICommand_Message = "Selects LUS in the map By Rectangle Or Single Click"
End Property

Private Property Get ICommand_Name() As String
  ICommand_Name = "Itransport_Iwgis.SelectLUS"
End Property

Private Sub ICommand_OnClick()
    Call ClearMapSelection(m_pApp)
   
End Sub

Private Sub ICommand_OnCreate(ByVal hook As Object)
  Set m_pApp = hook
End Sub

Private Property Get ICommand_Tooltip() As String
  ICommand_Tooltip = "Select LUS"
End Property

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
  'If Not m_bIsMouseDown Then ' not in the middle of rubber banding
    ITool_Cursor = m_pCursor
  'Else
    'ITool_Cursor = m_pCursorMove
  'End If
End Property

Private Function ITool_Deactivate() As Boolean
  ITool_Deactivate = True
End Function

Private Function ITool_OnContextMenu(ByVal X As Long, ByVal Y As Long) As Boolean
    Dim pMxDoc As IMxDocument
    Dim pActiveView As IActiveView
    
    ITool_OnContextMenu = True
    
    Set pMxDoc = m_pApp.Document
    Show_LUSdlg pMxDoc.FocusMap
    
End Function

Private Sub ITool_OnDblClick()

End Sub

Private Sub ITool_OnKeyDown(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnKeyUp(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnMouseDown(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  ' Get the ActiveView for the map
  If Button <> 1 Then Exit Sub
  
  Dim pMxDoc As IMxDocument
  Dim pActiveView As IActiveView
  Set pMxDoc = m_pApp.Document
  Set pActiveView = pMxDoc.FocusMap
  
  'Store current point, set mousedown flag
  Set m_pPoint = pActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
  m_bIsMouseDown = True
  
End Sub

Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler
  
  If Not m_bIsMouseDown Then Exit Sub
  
  ' Get the ActiveView for the map
  Dim pMxDoc As IMxDocument
  Dim pActiveView As IActiveView
  Set pMxDoc = m_pApp.Document
  Set pActiveView = pMxDoc.FocusMap
  
  ' Create a rubber banding box, if it hasn't been created already
  If (m_pFeedbackEnv Is Nothing) Then
    Set m_pFeedbackEnv = New NewEnvelopeFeedback
    Set m_pFeedbackEnv.Display = pActiveView.ScreenDisplay
    m_pFeedbackEnv.Start m_pPoint
  End If
  
  'Store current point, and use to move rubberband
  Set m_pPoint = pActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
  m_pFeedbackEnv.MoveTo m_pPoint

  Exit Sub
ErrorHandler:
  'MsgBox "clsSelectLUS_ITool_OnMouseMove: " & Err.Description
  Resume Next
End Sub

Private Sub ITool_OnMouseUp(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
On Error Resume Next
  Dim pEnv As IEnvelope
  Dim pActiveView As IActiveView
  Dim pMxDoc As IMxDocument
  Dim pMap As IMap

  On Error GoTo ErrorHandler
  If (Not m_bIsMouseDown) Then Exit Sub
  
  Set pMouseCursor = New MouseCursor
  pMouseCursor.SetCursor 2
  m_pApp.StatusBar.Message(0) = "Selecting LUS ......"
        
  ' Get the ActiveView for the map
  Set pMxDoc = m_pApp.Document
  Set pActiveView = pMxDoc.FocusMap
  Set pMap = pMxDoc.FocusMap
   
  ' If user dragged an envelope...
  Dim pGeom As esriCore.IGeometry
  Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
  Set pTopo = m_pPoint
  Set pBufGeom = pTopo.Buffer(pMxDoc.SearchTolerance * 2)
  If (m_pFeedbackEnv Is Nothing) Then
    Set pGeom = pBufGeom
    'Set pGeom = m_pPoint            'Select by Point
  Else
    Set pGeom = m_pFeedbackEnv.Stop
    If (pGeom.IsEmpty) Then Set pGeom = pBufGeom 'm_pPoint
  End If
  
  ' Set the spatial reference of the search geometry to that of the Map
  Dim ipSpatialReference As ISpatialReference
  Set ipSpatialReference = pMap.SpatialReference
  Set pGeom.SpatialReference = ipSpatialReference
  
  'pMap.SelectByShape pGeom, Nothing, False
  Dim pSpatialFilter As ISpatialFilter

  Dim pFeatureLayer As IFeatureLayer
  Dim pFeatureSelection As IFeatureSelection
  Dim pSelectionSet As ISelectionSet
  Dim pSelectionSet1 As ISelectionSet
  Dim pSelectionSet2 As ISelectionSet
  Dim set1_count0_flag As Boolean
  
  Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, "lus", "GIS_TUN_LUS_ATTR")
  If pFeatureLayer Is Nothing Then
     'MsgBox "Don't Find feature Layer you wanted"
     Set m_pFeedbackEnv = Nothing
     m_bIsMouseDown = False
     Exit Sub
  End If
  'MsgBox "Find feature Layer you wanted"
  set1_count0_flag = False
  Set pFeatureSelection = pFeatureLayer
  Dim pFeatureClass As IFeatureClass
  Set pFeatureClass = pFeatureLayer.FeatureClass
  
  If Not pFeatureLayer.Selectable Then Exit Sub
  'MsgBox "Set the spatial filter"
  Set pSpatialFilter = New SpatialFilter
  With pSpatialFilter
    Set .Geometry = pGeom
    '.SpatialRel = esriSpatialRelRelation
    .SpatialRel = esriSpatialRelIntersects
    '.SpatialRelDescription = Description
    Set .OutputSpatialReference(pFeatureClass.ShapeFieldName) = pMap.SpatialReference
    .GeometryField = pFeatureClass.ShapeFieldName
  End With

  'MsgBox "Execute the selection"
  'Dim pCursor As IFeatureCursor
  'Set pCursor = pFeatureClass.Search(pSpatialFilter, False)
  If Shift > 0 Then
    'MsgBox "The shift key is pressed"
     Dim pScratchWorkspace As IWorkspace
     Dim pScratchWorkspaceFactory As IScratchWorkspaceFactory
     Set pScratchWorkspaceFactory = New ScratchWorkspaceFactory
     Set pScratchWorkspace = pScratchWorkspaceFactory.DefaultScratchWorkspace
     Dim pQueryFilter As IQueryFilter
     Set pQueryFilter = New QueryFilter
          
     'MsgBox "Before EQT_ID=" & EQIDInSet(pFeatureSelection.SelectionSet)
     set1_count0_flag = False
     Set pSelectionSet1 = pFeatureSelection.SelectionSet
     'MsgBox "First Set1.count=" & pSelectionSet1.Count
     If pSelectionSet1.Count = 0 Then set1_count0_flag = True
     'Set pSelectionSet1 = pFeatureSelection.SelectionSet.Select(pQueryFilter, esriSelectionTypeHybrid, esriSelectionOptionNormal, pScratchWorkspace)
     'MsgBox "After EQT_ID=" & EQIDInSet(pSelectionSet1)
     'MsgBox "middle Set1 Count=" & pSelectionSet1.Count
     'MsgBox "Set1.IDs=" & ListIDs(pSelectionSet1)
     'Set pSelectionSet1 = pFeatureSelection.SelectionSet
  Else
    'pMap.ClearSelection
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  End If
  pMap.ClearSelection
  pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  
  Dim pCursor As IFeatureCursor
  Set pCursor = pFeatureClass.Search(pSpatialFilter, False)
  'MsgBox "Retrieve the selected features"
  Dim pFeature As IFeature
  Set pFeature = pCursor.NextFeature
  
  While Not pFeature Is Nothing
    pFeatureSelection.Add pFeature
    Set pFeature = pCursor.NextFeature
    
  Wend
 
  Set pSelectionSet = pFeatureSelection.SelectionSet
  'MsgBox "Set.IDs=" & ListIDs(pSelectionSet)
  If Shift > 0 Then
    'MsgBox "shift is pressed"
    'MsgBox "Set.Count=" & pSelectionSet.Count
    'MsgBox "After Set1.Count=" & pSelectionSet1.Count
    'MsgBox "Bfore Set.IDs=" & ListIDs(pSelectionSet)
    'MsgBox "Bfore Set1.IDs=" & ListIDs(pSelectionSet1)
    If set1_count0_flag Then
        Set pSelectionSet2 = pSelectionSet
    Else
        pSelectionSet.Combine pSelectionSet1, esriSetSymDifference, pSelectionSet2
    'MsgBox "Set2.Count=" & pSelectionSet2.Count
    'MsgBox "After Set2.IDs=" & ListIDs(pSelectionSet2)
    End If
  Else
    'MsgBox "No shift is pressed"
    Set pSelectionSet2 = pSelectionSet
  End If
  'MsgBox "Current Count=" & pSelectionSet2.Count
  
  Set pFeatureSelection.SelectionSet = pSelectionSet2
  'MsgBox "Refresh the selected features"
  pActiveView.PartialRefresh esriViewGeoSelection, Nothing, pActiveView.Extent
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'MsgBox "Count=" & pFeatureSelection.SelectionSet.Count
  'Reset rubberband and mousedown state
  Set m_pFeedbackEnv = Nothing
  m_bIsMouseDown = False

  Exit Sub

ErrorHandler:
  'MsgBox "clsSelectLUS_ITool_OnMouseUp: " & Err.Description
  Resume Next
End Sub

Private Sub ITool_Refresh(ByVal hDC As esriCore.OLE_HANDLE)

End Sub
Private Sub Show_LUSdlg(pMap As IMap)
On Error Resume Next
    Dim pSelected As esriCore.IEnumFeature
    Dim pFeature As esriCore.IFeature
    Dim lusSelected As Boolean
    Dim lusid As String, glus_str
    Dim tIndex0 As Long
    
    lusSelected = False
    lusid = ""
    glus_str = ""
    Set pSelected = pMap.FeatureSelection
    pSelected.Reset
    Set pFeature = pSelected.Next
    Do While (Not pFeature Is Nothing)
        'MsgBox "alianame=" & pFeature.Class.AliasName
        If pFeature.Class.AliasName = "GIS_TUN_LUS_ATTR" Then
            tIndex0 = pFeature.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then Exit Do
            If Not IsNull(pFeature.Value(tIndex0)) Then lusid = CStr(pFeature.Value(tIndex0))
            If glus_str = "" Then
                glus_str = lusid
            Else
                glus_str = glus_str & "|" & lusid
            End If
            lusSelected = True
        Else
            lusSelected = False
            Exit Do
        End If
        Set pFeature = pSelected.Next
    Loop
    'MsgBox "In cls: " & glus_str
    If Not lusSelected Then
        'MsgBox "no lus selected"
        Exit Sub
    End If
    girstr = glus_str
    
    Dim pSelContMenu As ICommandBar
    Dim pitem1 As ICommandItem, pitem2 As ICommandItem
    ' Create a new context menu
    Set pSelContMenu = m_pApp.Document.CommandBars.Create("SelContextMenu", esriCmdBarTypeShortcutMenu)
    
    Set pitem1 = pSelContMenu.CreateMacroItem("Send LUS to CCM", 4, "Normal.ThisDocument.SendLUS_ToCCM")
    'pitem1.FaceID = LoadPicture(gresfilesDir & "ir_types\Delete.bmp")
    Set pitem2 = pSelContMenu.CreateMacroItem("Cancel", 4, "Normal.ThisDocument.SelCancel")
    pitem2.FaceID = LoadPicture(gresfilesDir & "ir_types\Delete.bmp")
    pSelContMenu.Popup
    
End Sub
Property Get Get_LUSstr() As String
   Get_LUSstr = girstr
End Property
Private Function ListIDs(pSelectionSet As ISelectionSet) As String
On Error Resume Next
        ' Display a list of the IDs of the features in the set.
        Dim Count As Long
        Dim pEnumIDs As IEnumIDs
        Set pEnumIDs = pSelectionSet.IDs
        Dim sIDList As String
        sIDList = ""
        Count = 0
        Do
            sIDList = sIDList & " " & pEnumIDs.Next
            Count = Count + 1
        Loop Until Count = pSelectionSet.Count
        
        ListIDs = sIDList
End Function
Private Function EQIDInSet(pSelectionSet As ISelectionSet) As String
On Error Resume Next
    Dim pFeatureCursor As IFeatureCursor
    Dim pFeature As IFeature
    
    EQIDInSet = ""
    If pSelectionSet.Count = 0 Then Exit Function
    pSelectionSet.Search Nothing, False, pFeatureCursor
    Set pFeature = pFeatureCursor.NextFeature
    EQIDInSet = pFeature.Value(pFeature.Fields.FindField("EQT_ID"))
End Function
