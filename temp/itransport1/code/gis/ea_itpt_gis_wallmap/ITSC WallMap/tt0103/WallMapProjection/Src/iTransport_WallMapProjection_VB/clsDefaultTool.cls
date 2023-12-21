VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "DefaultTool"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit

Implements ICommand
Implements ITool

Private m_pApp As IApplication
Private m_pBitmap As IPictureDisp
Private m_pCursor As IPictureDisp

Private Sub Class_Initialize()
  Set m_pBitmap = LoadResPicture("DTOOL", vbResBitmap)
  Set m_pCursor = LoadResPicture("DTOOL", vbResCursor)
End Sub

Private Sub Class_Terminate()
  Set m_pApp = Nothing
  Set m_pBitmap = Nothing
  Set m_pCursor = Nothing
End Sub

Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  ICommand_Bitmap = m_pBitmap
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "Default Tool"
End Property

Private Property Get ICommand_Category() As String
  ICommand_Category = "WallMapProjection/tools"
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
  ICommand_Message = "Default Tool"
End Property

Private Property Get ICommand_Name() As String
  ICommand_Name = "WallMapProjection.DefaultTool"
End Property

Private Sub ICommand_OnClick()
  
End Sub

Private Sub ICommand_OnCreate(ByVal hook As Object)
  Set m_pApp = hook
End Sub

Private Property Get ICommand_Tooltip() As String
  ICommand_Tooltip = "DefaultTool"
End Property

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
  ITool_Cursor = m_pCursor
End Property

Private Function ITool_Deactivate() As Boolean
  ITool_Deactivate = True
End Function

Private Function ITool_OnContextMenu(ByVal X As Long, ByVal Y As Long) As Boolean
    ITool_OnContextMenu = True
End Function

Private Sub ITool_OnDblClick()

End Sub

Private Sub ITool_OnKeyDown(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnKeyUp(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnMouseDown(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
    
End Sub

Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  On Error GoTo ErrorHandler
    
  Exit Sub
ErrorHandler:
  Resume Next
End Sub

Private Sub ITool_OnMouseUp(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  
  Exit Sub

ErrorHandler:
  Resume Next
End Sub

Private Sub ITool_Refresh(ByVal hDC As esriCore.OLE_HANDLE)

End Sub
