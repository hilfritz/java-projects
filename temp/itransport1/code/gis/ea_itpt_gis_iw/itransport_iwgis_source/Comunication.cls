VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Comunication"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
Option Explicit
Dim THandle As Long
Private m_lParentWHandle As Long

Private Declare Function BringWindowToTop Lib "user32" (ByVal hwnd As Long) As Long
Private Declare Function SetParent Lib "user32" (ByVal hWndChild As Long, ByVal hWndNewParent As Long) As Long
Private Declare Function FindWindow Lib "user32" Alias "FindWindowA" (ByVal lpClassName As Any, ByVal lpWindowName As Any) As Long

Event TriggerByCCM(ByVal sMessage As String)

Public Sub Comunication_initial()
    
    Call gOpenLog
    'MsgBox "Finish open log file"
    Call gReadConfigFile
    'MsgBox "Finish reading configure file"
    If blankfrm.Winsock1.State = sckClosed Then
        Debug.Print "Connecting to CCM......"
        Call gWinsockConnect
    Else
        blankfrm.Winsock1.Close
        Call gWinsockConnect
    End If
End Sub
Public Sub Comunication_reconnect()
    If blankfrm.Winsock1.State = sckClosed Then
        Debug.Print "Connecting to CCM......"
        Call gWinsockConnect
        
    Else
        blankfrm.Winsock1.Close
        Call gWinsockConnect
    End If
    reconnect_flag = True
    'If blankfrm.Winsock1.State = sckConnected Then
    '    Debug.Print "ReConnecting is sucessful."
    'Else
    '    MsgBox "The Server cann't be connected."
    'End If
End Sub
Public Sub Comunication_Terminate()
    blankfrm.Winsock1.Close
End Sub

Public Sub sending_message(SendingData As String)
    Call sent_message(SendingData)
       
End Sub
Public Sub sending_Trigger(inData As String)
    
       
End Sub
Public Sub load_charts()
    Dim xarray As Variant
    Dim yarray As Variant
    Dim iret As Long
      
    frmean.Picture1.Visible = False
    'frmean.Picture1.Left = 200
    'frmean.Picture1.Top = Screen.Height - frmean.Picture1.Height - 1000
    'frmean.Picture1.Width = 2935
    'frmean.Picture1.BackColor = RGB(222, 232, 250)
    iret = SetParent(frmean.Picture1.hwnd, m_lParentWHandle)
    frmean.Picture1.Visible = True
    
    frmean.Picture2.Visible = False
    iret = SetParent(frmean.Picture2.hwnd, m_lParentWHandle)
    frmean.Picture2.Visible = True
    
    frmean.Picture3.Visible = False
    iret = SetParent(frmean.Picture3.hwnd, m_lParentWHandle)
    frmean.Picture3.Visible = True
    
    frmean.Picture4.Visible = False
    iret = SetParent(frmean.Picture4.hwnd, m_lParentWHandle)
    frmean.Picture4.Visible = True
    
    frmean.Picture5.Visible = False
    iret = SetParent(frmean.Picture5.hwnd, m_lParentWHandle)
    frmean.Picture5.Visible = True
    
    frmean.Picture6.Visible = False
    iret = SetParent(frmean.Picture6.hwnd, m_lParentWHandle)
    frmean.Picture6.Visible = True
    
    frmean.Picture7.Visible = False
    iret = SetParent(frmean.Picture7.hwnd, m_lParentWHandle)
    frmean.Picture7.Visible = True
    
    frmean.Picture8.Visible = False
    iret = SetParent(frmean.Picture8.hwnd, m_lParentWHandle)
    frmean.Picture8.Visible = True
    
End Sub
Public Sub unload_charts()
    frmean.Visible = False
    frmean.Timer1.Interval = 0
    Unload frmean
    
End Sub
Public Sub load_Aircharts()
    Dim xarray As Variant
    Dim yarray As Variant
    Dim iret As Long
      
    frmair.Picture1.Visible = False
    iret = SetParent(frmair.Picture1.hwnd, m_lParentWHandle)
    frmair.Picture1.Visible = True
   
    frmair.Picture2.Visible = False
    iret = SetParent(frmair.Picture2.hwnd, m_lParentWHandle)
    frmair.Picture2.Visible = True
   
    frmair.Picture3.Visible = False
    iret = SetParent(frmair.Picture3.hwnd, m_lParentWHandle)
    frmair.Picture3.Visible = True
    
    frmair.Picture4.Visible = False
    iret = SetParent(frmair.Picture4.hwnd, m_lParentWHandle)
    frmair.Picture4.Visible = True
    
    'frmair.Picture5.Visible = False
    'iret = SetParent(frmair.Picture5.hwnd, m_lParentWHandle)
    'frmair.Picture5.Visible = True
    'frmair.Picture5.ZOrder 0
End Sub
Public Sub unload_Aircharts()
    frmair.Visible = False
    frmair.Timer1.Interval = 0
    Unload frmair
    
End Sub
Public Sub SetParentHWnd(handle As Long)
  m_lParentWHandle = handle
End Sub
