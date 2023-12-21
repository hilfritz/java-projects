VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "clsRefreshEvent"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit

Private WithEvents m_pActiveViewEvents As Map
Attribute m_pActiveViewEvents.VB_VarHelpID = -1
'Private WithEvents m_pActiveViewEvents1 As Map
'Private pActiveView As IActiveView
'Private gm_phase As Integer

'Private m_pApp As IApplication
'Public Property Set pApplication(inApplication As IApplication)
'  Set m_pApp = inApplication
'End Property
Public Sub PointFlash_bybuff(pMxDoc As IMxDocument, pFeatLayer As IFeatureLayer, pPoint As esriCore.IPoint, pbuff As Double)
On Error GoTo ErrHandler
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView

    Dim Player As ILayer
    Set Player = pFeatLayer
    Dim length As Double
    'length = ConvertPixelsToMapUnits(pActiveView, 20)
    length = ConvertPixelsToMapUnits(pActiveView, pbuff)
    
    Dim pGeom As IGeometry
    Set pGeom = pPoint
    Dim pTopo As ITopologicalOperator
    Set pTopo = pGeom
    
    Dim pBuffer As IGeometry
    Set pBuffer = pTopo.Buffer(length)
        
    'pActiveView.PartialRefresh esriDPGeography, pLayer, pBuffer.Envelope
    'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, Player, pBuffer.Envelope
    Call Doing_Refresh(pMxDoc, pFeatLayer, pBuffer.Envelope)
         
     Set m_pActiveViewEvents = Nothing
     'Set Player = Nothing
     'Set pGeom = Nothing
     'Set pTopo = Nothing
     'Set pBuffer = Nothing
     
    Exit Sub
ErrHandler:

     Resume Next
End Sub
Public Sub RefreshObj_byBuff(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, pFeature As IFeature, pbuff As Double)
On Error GoTo ErrorHandler
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
'  Set pActiveView = pMxDoc.ActiveView
  
  DoEvents
  
  Dim pTopo As ITopologicalOperator
  Dim pBuffer As IGeometry
  Dim pPoint As IPoint
  Dim pGeom As esriCore.IGeometry
  Set pGeom = pFeature.Shape
  
  If pFeature.Shape.GeometryType = esriGeometryPoint Then
        Set pPoint = pFeature.Shape
        PointFlash_bybuff pMxDoc, pFeatureLayer, pPoint, pbuff
  ElseIf pFeature.Shape.GeometryType = esriGeometryPolygon Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
        Call Doing_Refresh(pMxDoc, pFeatureLayer, pBuffer.Envelope)
        Set m_pActiveViewEvents = Nothing
  ElseIf pFeature.Shape.GeometryType = esriGeometryPolyline Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
        'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
         Call Doing_Refresh(pMxDoc, pFeatureLayer, pBuffer.Envelope)
         Set m_pActiveViewEvents = Nothing
  End If
  DoEvents
  
  'Set pTopo = Nothing
  'Set pBuffer = Nothing
  'Set pPoint = Nothing
  'Set pGeom = Nothing
 Exit Sub
ErrorHandler:
  'MsgBox "Globals: RefreshObj_byBuff: " & Err.Description
  Resume Next
End Sub
Public Sub RefreshObj_byExtent(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error GoTo ErrorHandler
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
'  Set pActiveView = pMxDoc.ActiveView
  'MsgBox "Into RefreshObj_byExtent"
  Call Doing_Refresh(pMxDoc, pFeatureLayer, fsh_extent)
  Set m_pActiveViewEvents = Nothing
  'MsgBox "Out of RefreshObj_byExtent"
  Exit Sub
ErrorHandler:
  'MsgBox "Globals: RefreshObj_byExtent: " & Err.Description
  Resume Next
End Sub
Public Sub Map_GlobalRefresh(pMxDoc As IMxDocument)
On Error GoTo Errh
  Dim pMap As IMap
  Set pMap = pMxDoc.FocusMap
   'Set m_pActiveViewEvents = pMxDoc.FocusMap
  Dim pActiveView As IActiveView
  Set pActiveView = pMxDoc.ActiveView
  'Call pActiveView.PartialRefresh(esriViewGeography + esriViewGraphics, Nothing, Nothing)
  'Call pActiveView.PartialRefresh(esriViewGeography, Nothing, Nothing)
  'Call pActiveView.Refresh
  Call ClearFshBuffer(gRefresh_cmds)                'Clear all refresh commands in buffer
  gremovemsg_flag = False
  gGblfsh_flag = True
  'Call gLogMsgHandler("Clear Fshbuffer and do Global refresh, grefshing_flag=" & grefshing_flag)
  If grefshing_flag Then
    'gRefresh_cmds.Add "GLOBAL_REFRESH"
    'Call gLogMsgHandler("put in queue and wait for last refresh finished")
    gRefresh_cmds.Add "GLOBAL_REFRESH", "GLOBAL"
  Else
    'Call gLogMsgHandler("start to do refresh")
'    If pMap.SelectionCount = 0 Then
'        Call Doing_Refresh_SelectGB(pMxDoc, Nothing, pActiveView.Extent)
'        Call Globals.WaitingFor_Refresh
'        'Call Doing_Refresh(pMxDoc, Nothing, Nothing)
'        'Call Doing_Refresh(pMxDoc, Nothing, pActiveView.Extent)
'        Call Doing_Refresh_LyrViewGB(pMxDoc, Nothing, Nothing)
'    Else
'        Call Doing_Refresh(pMxDoc, Nothing, Nothing)
'    End If
    Call Doing_Refresh(pMxDoc, Nothing, Nothing)
    Set m_pActiveViewEvents = Nothing
  End If
  Exit Sub
Errh:
    Call gLogMsgHandler("clsRefreshEvent.Map_GlobalRefresh: " & Err.Description)
    Resume Next
End Sub
Public Sub Map_SelectRefresh(pMxDoc As IMxDocument)
On Error GoTo Errh
    'Call gLogMsgHandler("start to do refresh")
     Dim pActiveView As IActiveView
     Set pActiveView = pMxDoc.ActiveView
     Call Doing_Refresh_Select(pMxDoc, Nothing, pActiveView.Extent)
        
    Set m_pActiveViewEvents = Nothing
  
  Exit Sub
Errh:
    Call gLogMsgHandler("clsRefreshEvent.Map_SelectRefresh: " & Err.Description)
    Resume Next
End Sub
Public Sub POS_GlobalRefresh(pMxDoc As IMxDocument)
     Dim pActiveView As IActiveView
     Set pActiveView = pMxDoc.ActiveView
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
'  Set pActiveView = pMxDoc.ActiveView
  'Call pActiveView.PartialRefresh(esriViewGeography + esriViewGraphics, Nothing, Nothing)
  'Call pActiveView.PartialRefresh(esriViewGeography, Nothing, Nothing)
  'Call pActiveView.Refresh
  Call ClearFshBuffer(gRefresh_cmds)                'Clear all refresh commands in buffer
  'Call gLogMsgHandler("Clear Fshbuffer and do refresh for POS, grefshing_flag=" & grefshing_flag)
  If grefshing_flag Then
    gfshcancel_flag = True
    'gRefresh_cmds.Add "GLOBAL_REFRESH"
    gRefresh_cmds.Add "GLOBAL_REFRESH", "GLOBAL"
  Else
    Call Doing_Refresh(pMxDoc, Nothing, Nothing)
    'Call Doing_Refresh(pMxDoc, Nothing, pActiveView.Extent)
    
    Set m_pActiveViewEvents = Nothing
  End If
   
End Sub
Public Sub Map_LayerRefresh(pMxDoc As IMxDocument, Player As ILayer)
     Dim pFeatureLayer As IFeatureLayer
     'Set m_pActiveViewEvents = pMxDoc.FocusMap
     Dim pActiveView As IActiveView
     Set pActiveView = pMxDoc.ActiveView
     Dim pMap As IMap
     Set pMap = pMxDoc.FocusMap
  
     Set pFeatureLayer = Player
     'pActiveView.PartialRefresh esriDPGeography, Player, Nothing
     'Call Doing_Refresh(pMxDoc, Nothing, Nothing)
     Call Doing_Refresh(pMxDoc, Player, Nothing)
     
     Set m_pActiveViewEvents = Nothing
     Set pFeatureLayer = Nothing
     
End Sub

Public Function Doing_Refresh(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error Resume Next
  Dim pMap As IMap
  Set pMap = pMxDoc.FocusMap
  'Dim pActiveView As IActiveView
  'Set pActiveView = pMxDoc.ActiveView
 
  If pMap.SelectionCount = 0 Then
          'pActiveView.PartialRefresh esriViewGeoSelection + esriViewGraphics, Nothing, Nothing
          Call Doing_Refresh_LyrView(pMxDoc, pFeatureLayer, fsh_extent)
  Else
          Call Doing_Refresh_All(pMxDoc, pFeatureLayer, fsh_extent)
          'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics + esriViewGeoSelection, Nothing, Nothing
          'Call gLogMsgHandler("Selection refresh done!")
  End If
    
End Function
Public Function Doing_Refresh_New(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope, Optional selectfsh As Boolean = False)
On Error Resume Next
  Dim pMap As IMap
  Set pMap = pMxDoc.FocusMap
  'Dim pActiveView As IActiveView
  'Set pActiveView = pMxDoc.ActiveView
  If selectfsh Then
    Call Doing_Refresh_Select(pMxDoc, pFeatureLayer, fsh_extent)
  Else
    If pMap.SelectionCount = 0 Then
            'pActiveView.PartialRefresh esriViewGeoSelection + esriViewGraphics, Nothing, Nothing
            Call Doing_Refresh_LyrView(pMxDoc, pFeatureLayer, fsh_extent)
    Else
            Call Doing_Refresh_All(pMxDoc, pFeatureLayer, fsh_extent)
            'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics + esriViewGeoSelection, Nothing, Nothing
            'Call gLogMsgHandler("Selection refresh done!")
    End If
  End If
    
End Function
Public Function Doing_Refresh_LyrView(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error Resume Next
    'MsgBox "Into Doing_Refresh"
    Set m_pActiveViewEvents = pMxDoc.FocusMap
    'Set m_pActiveViewEvents1 = Nothing
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView
    'Call gLogMsgHandler("++++++ in Doing Refresh")
    If (grefshing_flag = False) Then
        gm_phase = 0
        'Call gLogMsgHandler("++++++" & grefshing_flag)
        'grefshing_flag = True
        'Call gLogMsgHandler("------" & grefshing_flag)
        'MsgBox "gm_phase =" & gm_phase
        'MsgBox "Start timer"
        'Call Start_FshdlyTimer
        If Not fsh_extent Is Nothing Then
            fsh_extent.Intersect pActiveView.Extent
            If fsh_extent.IsEmpty Then
                gm_phase = 0
                grefshing_flag = False
                'Call gLogMsgHandler("Not in current screen view")
                Call Process_NextMsg(pMxDoc)
                Exit Function
            End If
        End If
        
        grefshing_flag = True
        DoEvents
        '-----------start to call refresh command---------------------
        'Call gLogMsgHandler("start to call refresh command")
        Call SetViewScale(pActiveView)
        pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, pFeatureLayer, fsh_extent
        
        'MsgBox "Runing refresh"
        'pActiveView.PartialRefresh esriViewGeography, pFeatureLayer, fsh_extent
        'pActiveView.Refresh
        DoEvents
        Dim Maxsec As Integer
        Maxsec = 0
        
        Do While (1)
'          If gfshcancel_flag Then
'            gfshcancel_flag = False
'            Exit Do
'          End If
          If gexit_flag Then
            Call Exit_IWGIS
            Exit Function
          End If
          If gm_phase = esriViewGeography + esriViewGraphics Then Exit Do
          If Maxsec >= 10 Then
            'Call gLogMsgHandler("Can't capture refresh finished")
            Exit Do
          End If
          'If gm_phase >= 101011 Then Exit Do
          DoEvents
          Sleep (20)
          'Call gLogMsgHandler("gm_phase" & gm_phase)
          Maxsec = Maxsec + 1
        Loop
        
        'Call gLogMsgHandler("Maxsec=" & Maxsec & ", gm_phase=" & gm_phase)
        gm_phase = 0
        grefshing_flag = False
        'MsgBox "Maxsec=" & Maxsec
        'Call gLogMsgHandler("Maxsec=" & CStr(Maxsec))
        'Call gLogMsgHandler("name=" & pFeatureLayer.name)
        'Call gLogMsgHandler("gRefresh_cmds.Count=" & gRefresh_cmds.Count & ",gremovemsg_flag=" & gremovemsg_flag)
        'Call gLogMsgHandler("gRefresh_cmds.Count=" & gRefresh_cmds.Count)
        If pFeatureLayer Is Nothing Then
            If fsh_extent Is Nothing Then
                gGblfsh_flag = False
                'Call gLogMsgHandler("Finish Global Refreshing")
                'Exit Function
            End If
        Else
            If pFeatureLayer.name = "GIS_TUN_VMS_ATTR" Then Exit Function
        End If
        
        'Call gLogMsgHandler("gRefresh_cmds.Count=" & gRefresh_cmds.Count & ",gremovemsg_flag=" & gremovemsg_flag)
        'to process next message in refresh buffer queue
        'Call gLogMsgHandler("Call Process_NextMsg")
        Call Process_NextMsg(pMxDoc)
    '   MsgBox "Finished for esriViewGeography"
        'MsgBox "Finished"
    '    Set m_pActiveViewEvents = Nothing
    '    Set m_pActiveViewEvents1 = pMxDoc.FocusMap
    '    Set pActiveView = pMxDoc.ActiveView
    '    pActiveView.PartialRefresh esriViewGraphics, pFeatureLayer, fsh_extent
    '    'pActiveView.Refresh
    '    Do While (1)
    '      DoEvents
    '      Sleep (20)
    '      If gm_phase = esriViewGraphics Then Exit Do
    '    Loop
    '    gm_phase = 0
        'MsgBox "Finished for esriViewGraphics"
        
        'MsgBox "Go out of Doing_Refresh"
    Else
        'Call gLogMsgHandler("No Action")
    End If
        
End Function
Public Function Doing_Refresh_LyrViewGB(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error Resume Next
    'MsgBox "Into Doing_Refresh"
    Set m_pActiveViewEvents = pMxDoc.FocusMap
    'Set m_pActiveViewEvents1 = Nothing
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView
    'Call gLogMsgHandler("++++++ in Doing Refresh")
    If (grefshing_flag = False) Then
        gm_phase = 0
        If Not fsh_extent Is Nothing Then
            fsh_extent.Intersect pActiveView.Extent
            If fsh_extent.IsEmpty Then
                gm_phase = 0
                grefshing_flag = False
                'Call gLogMsgHandler("Not in current screen view")
                Call Process_NextMsg(pMxDoc)
                Exit Function
            End If
        End If
        
        grefshing_flag = True
        DoEvents
        '-----------start to call refresh command---------------------
        'Call gLogMsgHandler("start to call refresh command")
        Call SetViewScale(pActiveView)
        pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, pFeatureLayer, fsh_extent
        DoEvents
        Dim Maxsec As Integer
        Maxsec = 0
        
        Do While (1)
          If gexit_flag Then
            Call Exit_IWGIS
            Exit Function
          End If
          If gm_phase = esriViewGeography + esriViewGraphics Then Exit Do
          If Maxsec >= 10 Then
            'Call gLogMsgHandler("Can't capture refresh finished")
            Exit Do
          End If
          'If gm_phase >= 101011 Then Exit Do
          DoEvents
          Sleep (20)
          'Call gLogMsgHandler("gm_phase" & gm_phase)
          Maxsec = Maxsec + 1
        Loop
        
        'Call gLogMsgHandler("Maxsec=" & Maxsec & ", gm_phase=" & gm_phase)
        gm_phase = 0
        grefshing_flag = False
        If pFeatureLayer Is Nothing Then
            If fsh_extent Is Nothing Then
                gGblfsh_flag = False
                'Call gLogMsgHandler("Finish Global Refreshing")
                'Exit Function
            End If
        Else
            If pFeatureLayer.name = "GIS_TUN_VMS_ATTR" Then Exit Function
        End If
        Call Process_NextMsg(pMxDoc)
        'MsgBox "Go out of Doing_Refresh"
    Else
        'Call gLogMsgHandler("No Action")
    End If
        
End Function
Public Function Doing_Refresh_All(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error Resume Next
    'MsgBox "Into Doing_Refresh"
    Set m_pActiveViewEvents = pMxDoc.FocusMap
    'Set m_pActiveViewEvents1 = Nothing
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView
    'Call gLogMsgHandler("++++++ in Doing Refresh")
    If (grefshing_flag = False) Then
        gm_phase = 0
        'Call gLogMsgHandler("++++++" & grefshing_flag)
        'grefshing_flag = True
        'Call gLogMsgHandler("------" & grefshing_flag)
        'MsgBox "gm_phase =" & gm_phase
        'MsgBox "Start timer"
        'Call Start_FshdlyTimer
        If Not fsh_extent Is Nothing Then
            fsh_extent.Intersect pActiveView.Extent
            If fsh_extent.IsEmpty Then
                gm_phase = 0
                grefshing_flag = False
                'Call gLogMsgHandler("Not in current screen view")
                Call Process_NextMsg(pMxDoc)
                Exit Function
            End If
        End If
        
        grefshing_flag = True
        DoEvents
        '-----------start to call refresh command---------------------
        'Call gLogMsgHandler("start to call refresh command")
        'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, pFeatureLayer, fsh_extent
        Call SetViewScale(pActiveView)
        pActiveView.PartialRefresh esriViewGeography + esriViewGraphics + esriViewGeoSelection, pFeatureLayer, fsh_extent
        'MsgBox "Runing refresh"
        'pActiveView.PartialRefresh esriViewGeography, pFeatureLayer, fsh_extent
        'pActiveView.Refresh
        DoEvents
        Dim Maxsec As Integer
        Maxsec = 0
        
        Do While (1)
'          If gfshcancel_flag Then
'            gfshcancel_flag = False
'            Exit Do
'          End If
          If gexit_flag Then
            Call Exit_IWGIS
            Exit Function
          End If
          'If gm_phase = esriViewGeography + esriViewGraphics Then Exit Do
          If gm_phase = esriViewGeography + esriViewGraphics + esriViewGeoSelection Then Exit Do
          If Maxsec >= 10 Then
            'Call gLogMsgHandler("Can't capture refresh finished")
            Exit Do
          End If
          'If gm_phase >= 101011 Then Exit Do
          DoEvents
          Sleep (20)
          'Call gLogMsgHandler("gm_phase" & gm_phase)
          Maxsec = Maxsec + 1
        Loop
        
        'Call gLogMsgHandler("Maxsec=" & Maxsec & ", gm_phase=" & gm_phase)
        gm_phase = 0
        grefshing_flag = False
        'MsgBox "Maxsec=" & Maxsec
        'Call gLogMsgHandler("Maxsec=" & CStr(Maxsec))
        'Call gLogMsgHandler("name=" & pFeatureLayer.name)
        'Call gLogMsgHandler("gRefresh_cmds.Count=" & gRefresh_cmds.Count & ",gremovemsg_flag=" & gremovemsg_flag)
        'Call gLogMsgHandler("gRefresh_cmds.Count=" & gRefresh_cmds.Count)
        If pFeatureLayer Is Nothing Then
            If fsh_extent Is Nothing Then
                gGblfsh_flag = False
                'Call gLogMsgHandler("Finish Global Refreshing")
                'Exit Function
            End If
        Else
            If pFeatureLayer.name = "GIS_TUN_VMS_ATTR" Then Exit Function
        End If
        
        'Call gLogMsgHandler("gRefresh_cmds.Count=" & gRefresh_cmds.Count & ",gremovemsg_flag=" & gremovemsg_flag)
        'to process next message in refresh buffer queue
        'Call gLogMsgHandler("Call Process_NextMsg")
        Call Process_NextMsg(pMxDoc)
    '   MsgBox "Finished for esriViewGeography"
        'MsgBox "Finished"
    '    Set m_pActiveViewEvents = Nothing
    '    Set m_pActiveViewEvents1 = pMxDoc.FocusMap
    '    Set pActiveView = pMxDoc.ActiveView
    '    pActiveView.PartialRefresh esriViewGraphics, pFeatureLayer, fsh_extent
    '    'pActiveView.Refresh
    '    Do While (1)
    '      DoEvents
    '      Sleep (20)
    '      If gm_phase = esriViewGraphics Then Exit Do
    '    Loop
    '    gm_phase = 0
        'MsgBox "Finished for esriViewGraphics"
        
        'MsgBox "Go out of Doing_Refresh"
    Else
        'Call gLogMsgHandler("No Action")
    End If
        
End Function
Public Function Doing_Refresh_Select(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error Resume Next
    Set m_pActiveViewEvents = pMxDoc.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView
    'Call gLogMsgHandler("++++++ in Doing Refresh")
    If (grefshing_flag = False) Then
        gm_phase = 0
        If Not fsh_extent Is Nothing Then
            fsh_extent.Intersect pActiveView.Extent
            If fsh_extent.IsEmpty Then
                gm_phase = 0
                grefshing_flag = False
                Call Process_NextMsg(pMxDoc)
                Exit Function
            End If
        End If
        
        grefshing_flag = True
        DoEvents
        Call SetViewScale(pActiveView)
        pActiveView.PartialRefresh esriViewGeoSelection, pFeatureLayer, fsh_extent
        DoEvents
        Dim Maxsec As Integer
        Maxsec = 0
        
        Do While (1)
          If gexit_flag Then
            Call Exit_IWGIS
            Exit Function
          End If
          If gm_phase = esriViewGeoSelection Then Exit Do
          If Maxsec >= 3 Then
            Exit Do
          End If
          DoEvents
          Sleep (20)
          Maxsec = Maxsec + 1
        Loop
        'Call gLogMsgHandler("Maxsec=" & Maxsec & ", gm_phase=" & gm_phase)
        gm_phase = 0
        grefshing_flag = False
'        If pFeatureLayer Is Nothing Then
'            If fsh_extent Is Nothing Then
'                gGblfsh_flag = False
'            End If
'        Else
'            If pFeatureLayer.name = "GIS_TUN_VMS_ATTR" Then Exit Function
'        End If
        Call Process_NextMsg(pMxDoc)
    Else
        'Call gLogMsgHandler("No Action")
    End If
        
End Function
Public Function Doing_Refresh_SelectGB(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error Resume Next
    Set m_pActiveViewEvents = pMxDoc.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView
    'Call gLogMsgHandler("++++++ in Doing Refresh")
    If (grefshing_flag = False) Then
        gm_phase = 0
        If Not fsh_extent Is Nothing Then
            fsh_extent.Intersect pActiveView.Extent
            If fsh_extent.IsEmpty Then
                gm_phase = 0
                grefshing_flag = False
                'Call Process_NextMsg(pMxDoc)
                Exit Function
            End If
        End If
        
        grefshing_flag = True
        DoEvents
        Call SetViewScale(pActiveView)
        pActiveView.PartialRefresh esriViewGeoSelection, pFeatureLayer, fsh_extent
        DoEvents
        Dim Maxsec As Integer
        Maxsec = 0
        
        Do While (1)
          If gexit_flag Then
            Call Exit_IWGIS
            Exit Function
          End If
          If gm_phase = esriViewGeoSelection Then Exit Do
          If Maxsec >= 1 Then
            Exit Do
          End If
          DoEvents
          Sleep (20)
          Maxsec = Maxsec + 1
        Loop
        'Call gLogMsgHandler("Maxsec=" & Maxsec & ", gm_phase=" & gm_phase)
        gm_phase = 0
        grefshing_flag = False
'        If pFeatureLayer Is Nothing Then
'            If fsh_extent Is Nothing Then
'                gGblfsh_flag = False
'            End If
'        Else
'            If pFeatureLayer.name = "GIS_TUN_VMS_ATTR" Then Exit Function
'        End If
        'Call Process_NextMsg(pMxDoc)
    Else
        'Call gLogMsgHandler("No Action")
    End If
        
End Function
Private Function SetViewScale(pActiveView As esriCore.IActiveView)
On Error Resume Next
    Dim pDisplayTransform As IDisplayTransformation
    Dim ipMap As IMap
    Set ipMap = pActiveView
    Set pDisplayTransform = pActiveView.ScreenDisplay.DisplayTransformation
    pDisplayTransform.ScaleRatio = ipMap.MapScale
End Function
Private Function Process_NextMsg(pMxDoc As IMxDocument)
    Dim pMap As IMap
    Set pMap = pMxDoc.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.ActiveView
    Dim fshmsg As String
    'Call gLogMsgHandler("----Process_NextMsg Called------")
    If gRefresh_cmds.Count = 0 Then
        Call gLogMsgHandler("Process one refresh msg")
        Exit Function
    End If
    
    'Call gLogMsgHandler("refreshed_msg: " & gRefresh_cmds.item(1) & ",cur_Qcount= " & (gRefresh_cmds.Count - 1))
    'DoEvents
    fshmsg = gRefresh_cmds.item(1)
    If gremovemsg_flag Then
        'fshmsg = gRefresh_cmds.item(1)
        gRefresh_cmds.remove 1
        gremovemsg_flag = False
        'Call gLogMsgHandler("Clear one Msg")
    End If
     
    DoEvents
    'MsgBox "Next Count=" & gRefresh_cmds.Count
    'to process next refresh message in buffer
    Dim rtn As Boolean
    Call gLogMsgHandler("processed_msg: " & fshmsg & ",cur_Qcount= " & gRefresh_cmds.Count)
    If gRefresh_cmds.Count = 0 Then Exit Function
    
    fshmsg = gRefresh_cmds.item(1)
    'MsgBox "Next Msg=" & fshmsg
    
    If fshmsg = "GLOBAL_REFRESH" Then
        Call ClearFshBuffer(gRefresh_cmds)
        gremovemsg_flag = False
'        If pMap.SelectionCount = 0 Then
'            Call Doing_Refresh_SelectGB(pMxDoc, Nothing, pActiveView.Extent)
'            Call Globals.WaitingFor_Refresh
'            'Call Doing_Refresh(pMxDoc, Nothing, Nothing)
'            'Call Doing_Refresh(pMxDoc, Nothing, pActiveView.Extent)
'            Call Doing_Refresh_LyrViewGB(pMxDoc, Nothing, Nothing)
'        Else
'            Call Doing_Refresh(pMxDoc, Nothing, Nothing)
'        End If
        
        Call Doing_Refresh(pMxDoc, Nothing, Nothing)
        Set m_pActiveViewEvents = Nothing
    Else
        rtn = intepret_receivedmsg(fshmsg, True)
    End If
    
End Function

Private Sub Class_Terminate()
    Set m_pActiveViewEvents = Nothing
    'Set pActiveView = Nothing
End Sub

Private Sub m_pActiveViewEvents_AfterDraw(ByVal Display As IDisplay, ByVal phase As esriViewDrawPhase)
    DoEvents
    Select Case phase
        Case esriViewBackground

        Case esriViewForeground

        Case esriViewGeography
            gm_phase = gm_phase + phase
        Case esriViewGeoSelection
            gm_phase = gm_phase + phase        'For selection refresh
        Case esriViewGraphics
            gm_phase = gm_phase + phase
        Case esriViewGraphicSelection

        Case esriViewNone

        Case Else
            ' after everything else
  End Select
  DoEvents
'  Select Case (phase)
'  Case 0: gm_phase = gm_phase + 0
'  Case 1: gm_phase = gm_phase + 1
'  Case 2: gm_phase = gm_phase + 10
'  Case 4: gm_phase = gm_phase + 100
'  Case 8: gm_phase = gm_phase + 1000
'  Case 16: gm_phase = gm_phase + 10000
'  Case 32: gm_phase = gm_phase + 100000
'  End Select
'  Debug.Print gm_phase, " | ", phase
  'Call gLogMsgHandler("---------------------> Refresh Parameter -- " & gm_phase & "--" & phase)
  'DoEvents
  
End Sub
'Private Sub m_pActiveViewEvents1_AfterDraw(ByVal Display As esriCore.IDisplay, ByVal phase As esriCore.esriViewDrawPhase)
'     Select Case phase
'        Case esriViewBackground
'
'        Case esriViewForeground
'
'        Case esriViewGeography
'
'        Case esriViewGeoSelection
'
'        Case esriViewGraphics
'            gm_phase = phase
'        Case esriViewGraphicSelection
'
'        Case esriViewNone
'
'        Case Else
'            ' after everything else
'  End Select
'End Sub

