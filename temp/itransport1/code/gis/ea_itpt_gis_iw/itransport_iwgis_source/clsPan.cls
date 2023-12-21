VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 1  'Persistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Pan"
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
Private m_pPoint As esriCore.IPoint
Private m_bInUse As Boolean
Private m_pBitmap As IPictureDisp
Private m_pCursor As IPictureDisp
Private m_pCursorMove As IPictureDisp

Implements ICommand
Implements ITool

Const c_ModuleFileName = "clsPan.cls"
Private Sub Class_Initialize()
  On Error GoTo ErrorHandler

  Set m_pBitmap = LoadResPicture("Pan", vbResBitmap)
  Set m_pCursorMove = LoadResPicture("PanMove", vbResCursor)
  Set m_pCursor = LoadResPicture("Pan", vbResCursor)

  Exit Sub
ErrorHandler:
  'MsgBox c_ModuleFileName & "_Class_Initialize: " & Err.Description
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
  'MsgBox c_ModuleFileName & "_Class_Terminate: " & Err.Description
  Resume Next
End Sub

Private Property Get ICommand_Enabled() As Boolean
  On Error GoTo ErrorHandler

  ICommand_Enabled = True

  Exit Property
ErrorHandler:
  'MsgBox c_ModuleFileName & "_ICommand_Enabled: " & Err.Description
  Resume Next
End Property
 
Private Property Get ICommand_Checked() As Boolean
  On Error GoTo ErrorHandler

  ICommand_Checked = False

  Exit Property
ErrorHandler:
  'MsgBox c_ModuleFileName & "_ICommand_Checked: " & Err.Description
  Resume Next
End Property
 
Private Property Get ICommand_Name() As String
  On Error GoTo ErrorHandler

  ICommand_Name = "Itransport_Iwgis.Pan"
  Exit Property
ErrorHandler:
  Resume Next
End Property

Private Property Get ICommand_Caption() As String
  On Error GoTo ErrorHandler

  ICommand_Caption = "Pan"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Tooltip() As String
  On Error GoTo ErrorHandler

  ICommand_Tooltip = "Pan by Grab"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Message() As String
  On Error GoTo ErrorHandler

  ICommand_Message = "Pans The Display By Grabbing"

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
  pActiveView.ScreenDisplay.PanStart m_pPoint

  m_bInUse = True
  'SetCapture m_pApp.hWnd

  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
    
  If (Not m_bInUse) Then Exit Sub
  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  pActiveView.ScreenDisplay.PanMoveTo pActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnMouseUp(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  
  If (Not m_bInUse) Then Exit Sub
  
  'If GetCapture = m_pApp.hWnd Then
  '  ReleaseCapture
  'End If
  
  Dim pEnv As esriCore.IEnvelope
  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  Set pEnv = pActiveView.ScreenDisplay.PanStop
  If (Not pEnv Is Nothing) Then
    pActiveView.Extent = pEnv
    'pActiveView.Refresh
    Set pMxDoc.ActiveView = pActiveView
    Globals.RefreshActViewByDoc pMxDoc
  End If
  m_bInUse = False

  Exit Sub
ErrorHandler:
  Resume Next
End Sub
 
Private Sub ITool_OnDblClick()
  On Error GoTo ErrorHandler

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



