VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 1  'Persistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Help"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 08/08/2003
'--------------------------------------------------------------
Option Explicit
Dim m_pApp As IApplication
Private m_pBitmap As IPictureDisp

Implements ICommand
' Constant used by the Error handler function - DO NOT REMOVE
Const c_ModuleFileName = "clsHelp.cls"

Private Sub Class_Terminate()
    Unload frmHelp
End Sub

Private Property Get ICommand_Enabled() As Boolean
  On Error GoTo ErrorHandler

  'If (GetMap Is Nothing) Then Exit Property
  ICommand_Enabled = True

  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Checked() As Boolean
  On Error GoTo ErrorHandler

  ICommand_Checked = False
    
  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Name() As String
  On Error GoTo ErrorHandler

  ICommand_Name = "Itransport_Iwgis.Help"


  Exit Property
ErrorHandler:
  
End Property

Private Property Get ICommand_Caption() As String
  On Error GoTo ErrorHandler

  ICommand_Caption = "Help"

  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Tooltip() As String
  On Error GoTo ErrorHandler

  ICommand_Tooltip = "Legend Help"


  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Message() As String
  On Error GoTo ErrorHandler

  ICommand_Message = "Go to Legend Help"


  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_HelpFile() As String
  On Error GoTo ErrorHandler

  ' TODO: Add your implementation here


  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_HelpContextID() As Long
  On Error GoTo ErrorHandler

  ' TODO: Add your implementation here


  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  On Error GoTo ErrorHandler
    
  Set m_pBitmap = LoadResPicture("Help", vbResBitmap)
  ICommand_Bitmap = m_pBitmap

  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Category() As String
  On Error GoTo ErrorHandler

  ICommand_Category = "iw_gis Com/tools"


  Exit Property
ErrorHandler:
  
End Property
 
Private Sub ICommand_OnCreate(ByVal hook As Object)
  On Error GoTo ErrorHandler

  Set m_pApp = hook
  
  Exit Sub
ErrorHandler:
  
End Sub
 
Private Sub ICommand_OnClick()
  On Error GoTo ErrorHandler
    Set frmHelp.pApplication = m_pApp
    Dim iret As Long
    'iret = SetParent(frmHelp.hwnd, m_pApp.hwnd)
    
    frmHelp.Visible = False
    'frmHelp.Left = 0
    'frmHelp.Top = 0
    'frmHelp.Width = (Screen.Width / 2) * 0.9
    'frmHelp.Height = (Screen.Height) * 0.9
    'frmHelp.Show
    frmHelp.Show vbModeless
    frmHelp.Visible = True
    
    Dim lhSysMenu As Long
    Dim iStyle As Long
    Dim lDBolVal As Boolean
    'iStyle = GetWindowLong(frmHelp.hwnd, GWL_STYLE)
    ''iStyle = iStyle And Not WS_MINIMIZEBOX And Not WS_MAXIMIZEBOX And Not WS_THICKFRAME
    'iStyle = iStyle And Not WS_MAXIMIZEBOX
    'SetWindowLong frmHelp.hwnd, GWL_STYLE, iStyle
    
    lhSysMenu = GetSystemMenu(frmHelp.hwnd, False)
    'lDBolVal = DeleteMenu(lhSysMenu, SC_CLOSE, MF_BYCOMMAND)
    'lDBolVal = DeleteMenu(lhSysMenu, SC_MOVE, MF_BYCOMMAND)
    lDBolVal = DeleteMenu(lhSysMenu, SC_MAXIMIZE, MF_BYCOMMAND)
    'SetWindowPos frmHelp.hwnd, _
        HWND_TOPMOST, 0, 0, 0, 0, FLAGS
        
    'iret = PutFocus(m_pApp.hwnd)
    
  Exit Sub
ErrorHandler:
  
End Sub

