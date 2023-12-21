VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "IWMPAppication"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
'-----------------------IWMPApplication Class Module -------------------------
'Company Name: STEE InfoComm
'Author Name : Zhang Li
'Last Date of Update: 07/02/2007
'--------------------------------------------------------------
Option Explicit

Private m_pApp As IApplication
'--------------------------------------------------------
Public Property Set pApplication(inApplication As IApplication)
    Set m_pApp = inApplication
End Property
Public Property Get CurrentApp() As IApplication
    Set CurrentApp = m_pApp
End Property
Public Sub WMPApplication_initial()
On Error GoTo EH
    '------------------First need to read configure file---------
    'Call Utilities.gReadConfigFile
    Set g_mApp = m_pApp
    '------------------Start timer for MAP auto-refreshing--------------------
    Call Utilities.Start_refreshTimer
    
    Exit Sub

EH:
    MsgBox "WMPApplication_initial Error: " & Err.Description
    
End Sub
Private Sub Class_Terminate()
    Call Utilities.Stop_refreshTimer
    
    Set m_pApp = Nothing
End Sub
