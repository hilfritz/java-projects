VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 1  'Persistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "GoToNextExtent"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit

Private m_pApp As IApplication
Private m_pBitmap As IPictureDisp

Implements ICommand
' Constant used by the Error handler function - DO NOT REMOVE
Const c_ModuleFileName = "clsRedoExtentStack.cls"
Private Sub Class_Initialize()
  On Error GoTo ErrorHandler

  Set m_pBitmap = LoadResPicture("ReDoDrawExtent", vbResBitmap)

  Exit Sub
ErrorHandler:
  'MsgBox c_ModuleFileName & "_Class_Initialize: " & Err.Description
  Resume Next
End Sub

Private Sub Class_Terminate()
  On Error GoTo ErrorHandler

  Set m_pApp = Nothing
  Exit Sub
ErrorHandler:
  Resume Next
End Sub

Private Property Get ICommand_Enabled() As Boolean
  On Error GoTo ErrorHandler
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  Dim pMapStack As esriCore.IExtentStack
  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  
  Set pMapStack = pActiveView.ExtentStack
  
  ICommand_Enabled = pMapStack.CanRedo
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

  ICommand_Name = "Itransport_Iwgis.GoToNextExtent"

  Exit Property
ErrorHandler:
  Resume Next
End Property

Private Property Get ICommand_Caption() As String
  On Error GoTo ErrorHandler

  ICommand_Caption = "Redo Extent"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Tooltip() As String
  On Error GoTo ErrorHandler

  ICommand_Tooltip = "Redo Previous Extent"
  Exit Property
ErrorHandler:
  Resume Next
End Property
 
Private Property Get ICommand_Message() As String
  On Error GoTo ErrorHandler

  ICommand_Message = "Redo Previous Screen location"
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
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  
  Call ClearFshBuffer(gRefresh_cmds)
  
  Dim pMapExtent As esriCore.IExtentStack
  Dim pActiveView As esriCore.IActiveView
  Set pActiveView = pMxDoc.FocusMap
  Set pMapExtent = pActiveView.ExtentStack
  
  Call ClearFshBuffer(gRefresh_cmds)
  
  If pMapExtent.CanRedo Then
    pMapExtent.Redo
  End If

  Exit Sub
ErrorHandler:
  Resume Next
End Sub


