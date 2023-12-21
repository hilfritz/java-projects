VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "FixedZoomOut"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit

Private m_pApp As IApplication
Private m_pBitmap As IPictureDisp

Implements ICommand

Private Sub Class_Initialize()
  Set m_pBitmap = LoadResPicture("FixedZoomOut", vbResBitmap)
End Sub

Private Sub Class_Terminate()
  Set m_pApp = Nothing
  Set m_pBitmap = Nothing
End Sub

Private Property Get ICommand_Enabled() As Boolean
  ICommand_Enabled = True
End Property
 
Private Property Get ICommand_Checked() As Boolean
  ICommand_Checked = False
End Property
 
Private Property Get ICommand_Name() As String
  ICommand_Name = "Itransport_Iwgis.FixedZoomOut"
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "Fixed Zoom Out"
End Property
 
Private Property Get ICommand_Tooltip() As String
  ICommand_Tooltip = "Fixed Zoom Out"
End Property
 
Private Property Get ICommand_Message() As String
  ICommand_Message = "Zoom out from the center of the map"
End Property
 
Private Property Get ICommand_HelpFile() As String
  'Not implemented
End Property
 
Private Property Get ICommand_HelpContextID() As Long
  'Not implemented
End Property
 
Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  ICommand_Bitmap = m_pBitmap
End Property
 
Private Property Get ICommand_Category() As String
  ICommand_Category = "iw_gis Com/tools"
End Property
 
Private Sub ICommand_OnCreate(ByVal hook As Object)
  Set m_pApp = hook
End Sub
 
Private Sub ICommand_OnClick()
On Error GoTo ErrorHandler
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  Dim pActiveView As IActiveView
  Set pActiveView = pMxDoc.FocusMap
  'Get IEnvelope interface
  Dim pEnvelope As IEnvelope
  Set pEnvelope = pActiveView.Extent
  
  Call ClearFshBuffer(gRefresh_cmds)
  
  'Expand envelope and refresh the view
  pEnvelope.Expand 1.25, 1.25, True
  pActiveView.Extent = pEnvelope
  'pActiveView.Refresh
  Set pMxDoc.ActiveView = pActiveView
  Globals.RefreshActViewByDoc pMxDoc
  Exit Sub
ErrorHandler:
  Resume Next
End Sub

