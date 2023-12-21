VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 1  'Persistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Search"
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
Const c_ModuleFileName = "clsSearch.cls"

Private Sub Class_Terminate()
    Unload dlgSearch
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

  ICommand_Name = "Itransport_Iwgis.Search"


  Exit Property
ErrorHandler:
  
End Property

Private Property Get ICommand_Caption() As String
  On Error GoTo ErrorHandler

  ICommand_Caption = "Search"

  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Tooltip() As String
  On Error GoTo ErrorHandler

  ICommand_Tooltip = "Go To Search Dialog"


  Exit Property
ErrorHandler:
  
End Property
 
Private Property Get ICommand_Message() As String
  On Error GoTo ErrorHandler

  ICommand_Message = "Search Road/Junction/Device/Accident"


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
    
  Set m_pBitmap = LoadResPicture("Search", vbResBitmap)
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
    Call gLogMsgHandler("Search button is pressed.")
    Set dlgSearch.pApplication = m_pApp
    Dim iret As Long
    'iret = SetParent(dlgSearch.hwnd, m_pApp.hwnd)
    
    dlgSearch.Visible = False
    dlgSearch.Height = 3000
    dlgSearch.Width = 7290
    dlgSearch.SSTab1.Tab = 0
    dlgSearch.expOption.Value = True
    dlgSearch.artOption.Value = False
    dlgSearch.Show vbModeless
    dlgSearch.Visible = True
    SetWindowPos dlgSearch.hwnd, _
        HWND_TOPMOST, 0, 0, 0, 0, FLAGS
        
    'iret = PutFocus(m_pApp.hwnd)
    Call gLogMsgHandler("Search button is OK.")
  Exit Sub
ErrorHandler:
    Call gLogMsgHandler("Search button Click error!")
  Resume Next
End Sub

