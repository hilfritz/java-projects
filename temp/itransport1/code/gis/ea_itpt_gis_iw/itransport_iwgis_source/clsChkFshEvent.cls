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
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = False
Option Explicit

Private WithEvents m_pActiveViewEvents As Map
Attribute m_pActiveViewEvents.VB_VarHelpID = -1
'Private WithEvents m_pActiveViewEvents1 As Map
Private pActiveView As IActiveView
Private m_phase As Integer
'Private m_pApp As IApplication
'Public Property Set pApplication(inApplication As IApplication)
'  Set m_pApp = inApplication
'End Property
Public Sub PointFlash_bybuff(pMxDoc As IMxDocument, pFeatLayer As IFeatureLayer, pPoint As esriCore.IPoint, pbuff As Double)
On Error GoTo ErrHandler
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
'  Set pActiveView = pMxDoc.ActiveView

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
  ElseIf pFeature.Shape.GeometryType = esriGeometryPolyline Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
        'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
         Call Doing_Refresh(pMxDoc, pFeatureLayer, pBuffer.Envelope)
  End If
  DoEvents
  
 Exit Sub
ErrorHandler:
  'MsgBox "Glable: RefreshObj_byBuff: " & Err.Description
  Resume Next
End Sub
Public Sub RefreshObj_byExtent(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error GoTo ErrorHandler
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
'  Set pActiveView = pMxDoc.ActiveView
  'MsgBox "Into RefreshObj_byExtent"
  Call Doing_Refresh(pMxDoc, pFeatureLayer, fsh_extent)
  'MsgBox "Out of RefreshObj_byExtent"
  Exit Sub
ErrorHandler:
  'MsgBox "Glable: RefreshObj_byExtent: " & Err.Description
  Resume Next
End Sub
Public Sub Map_GlobalRefresh(pMxDoc As IMxDocument)
'  Set m_pActiveViewEvents = pMxDoc.FocusMap
'  Set pActiveView = pMxDoc.ActiveView
  'Call pActiveView.PartialRefresh(esriViewGeography + esriViewGraphics, Nothing, Nothing)
  'Call pActiveView.PartialRefresh(esriViewGeography, Nothing, Nothing)
  'Call pActiveView.Refresh
  Call Doing_Refresh(pMxDoc, Nothing, Nothing)
  
End Sub
Public Sub Map_LayerRefresh(pMxDoc As IMxDocument, Player As ILayer)
     Dim pFeatureLayer As IFeatureLayer
     'Set m_pActiveViewEvents = pMxDoc.FocusMap
     'Set pActiveView = pMxDoc.ActiveView
     Set pFeatureLayer = Player
     'pActiveView.PartialRefresh esriDPGeography, Player, Nothing
     Call Doing_Refresh(pMxDoc, pFeatureLayer, Nothing)
End Sub
Public Function Doing_Refresh(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
    'MsgBox "Into Doing_Refresh"
    Set m_pActiveViewEvents = pMxDoc.FocusMap
    'Set m_pActiveViewEvents1 = Nothing
    Set pActiveView = pMxDoc.ActiveView
    m_phase = 0
    DoEvents
    'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, fsh_extent
    pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, pFeatureLayer, fsh_extent
    'pActiveView.PartialRefresh esriViewGeography, pFeatureLayer, fsh_extent
    'pActiveView.Refresh
    Do While (1)
      DoEvents
      Sleep (20)
      If m_phase = esriViewGeography + esriViewGraphics Then Exit Do
      'If m_phase = esriViewGeography Then Exit Do
    Loop
    m_phase = 0
    'MsgBox "Finished for esriViewGeography"
    
'    Set m_pActiveViewEvents = Nothing
'    Set m_pActiveViewEvents1 = pMxDoc.FocusMap
'    Set pActiveView = pMxDoc.ActiveView
'    pActiveView.PartialRefresh esriViewGraphics, pFeatureLayer, fsh_extent
'    'pActiveView.Refresh
'    Do While (1)
'      DoEvents
'      Sleep (20)
'      If m_phase = esriViewGraphics Then Exit Do
'    Loop
'    m_phase = 0
    'MsgBox "Finished for esriViewGraphics"
    
    'MsgBox "Go out of Doing_Refresh"
End Function
Private Sub Class_Terminate()
    Set m_pActiveViewEvents = Nothing
    Set pActiveView = Nothing
End Sub

Private Sub m_pActiveViewEvents_AfterDraw(ByVal Display As IDisplay, ByVal phase As esriViewDrawPhase)
    Select Case phase
        Case esriViewBackground
        
        Case esriViewForeground
          
        Case esriViewGeography
            m_phase = m_phase + phase
        Case esriViewGeoSelection
             
        Case esriViewGraphics
            m_phase = m_phase + phase
        Case esriViewGraphicSelection
        
        Case esriViewNone
        
        Case Else
            ' after everything else
  End Select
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
'            m_phase = phase
'        Case esriViewGraphicSelection
'
'        Case esriViewNone
'
'        Case Else
'            ' after everything else
'  End Select
'End Sub


