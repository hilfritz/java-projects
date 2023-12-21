VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 1  'Persistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "ZoomOut"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit

'Windows API functions to capture mouse and keyboard
'input to a window when the mouse is outside the window
Private Declare Function SetCapture Lib "user32" (ByVal hwnd As Long) As Long
Private Declare Function GetCapture Lib "user32" () As Long
Private Declare Function ReleaseCapture Lib "user32" () As Long

Private m_pApp As IApplication
Private m_pBitmap As IPictureDisp
Private m_pCursor As IPictureDisp
Private m_pCursorMove As IPictureDisp
Private m_pPoint As esriCore.IPoint
Private m_pFeedback As esriCore.INewEnvelopeFeedback
Private m_bInUse As Boolean

Implements ICommand
Implements ITool
' Constant used by the Error handler function - DO NOT REMOVE
Const c_ModuleFileName = "clsZoomOut.cls"
Private Sub Class_Initialize()
  On Error GoTo ErrorHandler

  Set m_pBitmap = LoadResPicture("ZoomOut", vbResBitmap)
  Set m_pCursorMove = LoadResPicture("ZoomOutMove", vbResCursor)
  Set m_pCursor = LoadResPicture("ZoomOut", vbResCursor)
  
  Exit Sub
ErrorHandler:
  'MsgBox c_ModuleFileName & "_Class_Initialize: " & Err.Description
  Resume Next
End Sub

Private Sub Class_Terminate()
  On Error GoTo ErrorHandler

  Set m_pBitmap = Nothing
  Set m_pCursor = Nothing
  Set m_pCursorMove = Nothing

  Exit Sub
ErrorHandler:
  'MsgBox c_ModuleFileName & "_Class_Terminate: " & Err.Description
  Resume Next
End Sub

Private Property Get ICommand_Enabled() As Boolean
  On Error GoTo ErrorHandler

  ICommand_Enabled = True
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Checked() As Boolean
  On Error GoTo ErrorHandler

  ICommand_Checked = False
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Name() As String
  On Error GoTo ErrorHandler

  ICommand_Name = "Itransport_Iwgis.Zoom Out"
  Exit Property
ErrorHandler:
  Resume Next
End Property

Private Property Get ICommand_Caption() As String
  On Error GoTo ErrorHandler

  ICommand_Caption = "Zoom Out"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Tooltip() As String
  On Error GoTo ErrorHandler

  ICommand_Tooltip = "Zoom Out"
  Exit Property
ErrorHandler:
 Resume Next
End Property
 
Private Property Get ICommand_Message() As String
  On Error GoTo ErrorHandler

  ICommand_Message = "Zooms the Display Out By Rectangle Or Single Click"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_HelpFile() As String
  On Error GoTo ErrorHandler
  
  Exit Property
ErrorHandler:
 Resume Next
End Property
 
Private Property Get ICommand_HelpContextID() As Long
  On Error GoTo ErrorHandler

  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  On Error GoTo ErrorHandler

  ICommand_Bitmap = m_pBitmap
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Category() As String
  On Error GoTo ErrorHandler

  ICommand_Category = "iw_gis Com/tools"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Sub ICommand_OnCreate(ByVal hook As Object)
  On Error GoTo ErrorHandler

  Set m_pApp = hook
  Exit Sub
ErrorHandler:
 Resume Next
End Sub
 
Private Sub ICommand_OnClick()
  On Error GoTo ErrorHandler
 
  Exit Sub
ErrorHandler:
  Resume Next
End Sub

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
  On Error GoTo ErrorHandler

  If (m_bInUse) Then
    ITool_Cursor = m_pCursorMove
  Else
    ITool_Cursor = m_pCursor
  End If
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Sub ITool_OnMouseDown(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler
  If Button <> 1 Then Exit Sub
  
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document

  Call ClearFshBuffer(gRefresh_cmds)

  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  Set m_pPoint = pActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)

  m_bInUse = True
    
  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler

  If (Not m_bInUse) Then Exit Sub
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  If (m_pFeedback Is Nothing) Then
    Set m_pFeedback = New NewEnvelopeFeedback
    Set m_pFeedback.Display = pActiveView.ScreenDisplay
    m_pFeedback.Start m_pPoint
  End If
  m_pFeedback.MoveTo pActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnMouseUp(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler

  If (Not m_bInUse) Then Exit Sub
    
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  Dim pEnv As esriCore.IEnvelope
  Dim pFeedEnv As esriCore.IEnvelope
  Dim newWidth As Double
  Dim newHeight As Double
  
  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  
  If (m_pFeedback Is Nothing) Then
    Set pEnv = pActiveView.Extent
    pEnv.Expand 2#, 2#, True
    pEnv.CenterAt m_pPoint
  Else
    Set pFeedEnv = m_pFeedback.Stop
    If (pFeedEnv.Width = 0) Or (pFeedEnv.Height = 0) Then
      Set m_pFeedback = Nothing
      m_bInUse = False
      Exit Sub
    End If
    
    newWidth = pActiveView.Extent.Width * (pActiveView.Extent.Width / pFeedEnv.Width)
    newHeight = pActiveView.Extent.Height * (pActiveView.Extent.Height / pFeedEnv.Height)
      
    ' know the new extent but not the coords, so go and set them now
    'clear the envelope first
      
    Set pEnv = New Envelope
    pEnv.PutCoords pActiveView.Extent.XMin - ((pFeedEnv.XMin - pActiveView.Extent.XMin) * (pActiveView.Extent.Width / pFeedEnv.Width)), _
                   pActiveView.Extent.YMin - ((pFeedEnv.YMin - pActiveView.Extent.YMin) * (pActiveView.Extent.Height / pFeedEnv.Height)), _
                  (pActiveView.Extent.XMin - ((pFeedEnv.XMin - pActiveView.Extent.XMin) * (pActiveView.Extent.Width / pFeedEnv.Width))) + newWidth, _
                  (pActiveView.Extent.YMin - ((pFeedEnv.YMin - pActiveView.Extent.YMin) * (pActiveView.Extent.Height / pFeedEnv.Height))) + newHeight
  End If
  
  pActiveView.Extent = pEnv
  'pActiveView.Refresh
  Set pMxDoc.ActiveView = pActiveView
  Globals.RefreshActViewByDoc pMxDoc
  
  Set m_pFeedback = Nothing
  m_bInUse = False


  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnDblClick()
  On Error GoTo ErrorHandler

  ' TODO: Add your implementation here
  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnKeyDown(ByVal keyCode As Long, ByVal Shift As Long)
  On Error GoTo ErrorHandler

  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnKeyUp(ByVal keyCode As Long, ByVal Shift As Long)
  On Error GoTo ErrorHandler

  ' TODO: Add your implementation here
  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Function ITool_OnContextMenu(ByVal X As Long, ByVal Y As Long) As Boolean
  On Error GoTo ErrorHandler

  ITool_OnContextMenu = True
  Exit Function
ErrorHandler:
  Resume Next
End Function
 
Private Sub ITool_Refresh(ByVal hDC As esriCore.OLE_HANDLE)
  On Error GoTo ErrorHandler

  ' TODO: Add your implementation here
  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Function ITool_Deactivate() As Boolean
  On Error GoTo ErrorHandler

  ITool_Deactivate = True
  Exit Function
ErrorHandler:
  Resume Next
End Function

