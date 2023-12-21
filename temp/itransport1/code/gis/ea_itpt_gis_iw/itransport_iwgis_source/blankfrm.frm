VERSION 5.00
Object = "{248DD890-BB45-11CF-9ABC-0080C7E7B78D}#1.0#0"; "MSWINSCK.OCX"
Begin VB.Form blankfrm 
   BorderStyle     =   1  'Fixed Single
   Caption         =   "Blankfrm"
   ClientHeight    =   480
   ClientLeft      =   45
   ClientTop       =   330
   ClientWidth     =   3510
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   480
   ScaleWidth      =   3510
   StartUpPosition =   3  'Windows Default
   Visible         =   0   'False
   Begin VB.Timer FshdlyTimer 
      Enabled         =   0   'False
      Left            =   3000
      Top             =   0
   End
   Begin VB.Timer iniTimer 
      Left            =   2520
      Top             =   0
   End
   Begin VB.Timer simTimer 
      Left            =   2040
      Top             =   0
   End
   Begin VB.Timer RefreshTimer 
      Left            =   1560
      Top             =   0
   End
   Begin VB.Timer DispTimer 
      Left            =   1080
      Top             =   0
   End
   Begin MSWinsockLib.Winsock Winsock1 
      Left            =   600
      Top             =   0
      _ExtentX        =   741
      _ExtentY        =   741
      _Version        =   393216
   End
   Begin VB.Timer MoveTimer 
      Left            =   120
      Top             =   0
   End
End
Attribute VB_Name = "blankfrm"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 08/08/2003
'--------------------------------------------------------------
Option Explicit
Dim THandle As Long

Private Declare Function BringWindowToTop Lib "user32" (ByVal hwnd As Long) As Long

Private Declare Function FindWindow Lib "user32" Alias "FindWindowA" (ByVal lpClassName As Any, ByVal lpWindowName As Any) As Long
Private Declare Function PutFocus Lib "user32" Alias "SetFocus" (ByVal hwnd As Long) As Long

Private Sub FshdlyTimer_Timer()
    'MsgBox "Time out"
    DoEvents
    If gm_phase = (esriViewGeography + esriViewGraphics) Then
    'If gm_phase >= 101011 Then
        'blankfrm.FshdlyTimer.Enabled = False
        blankfrm.FshdlyTimer.Interval = 0
        grefshing_flag = False
        DoEvents
        gm_phase = 0
        'MsgBox "Finished Refreshing"
        DoEvents
        Call Process_RefreshBuffer
    End If
    DoEvents
End Sub
Private Function Process_RefreshBuffer()
    Dim fshmsg As String
    grefshing_flag = False
    'MsgBox "Finished Refreshing"
    'MsgBox gRefresh_cmds.Count = " & gRefresh_cmds.Count"
    'MsgBox "Count=" & gRefresh_cmds.Count & "flag=" & gremovemsg_flag
    'MsgBox "Count=" & gRefresh_cmds.Count & "flag=" & grefshing_flag
     Call gLogMsgHandler("Count=" & gRefresh_cmds.Count & "flag=" & gremovemsg_flag)
    If gRefresh_cmds.Count = 0 Then Exit Function
    DoEvents
   
    If gremovemsg_flag Then
        fshmsg = gRefresh_cmds.item(1)
        gRefresh_cmds.remove 1
        gremovemsg_flag = False
    End If
    DoEvents
    'MsgBox "Next Count=" & gRefresh_cmds.Count
    'to process next refresh message in buffer
    Dim rtn As Boolean
    fshmsg = gRefresh_cmds.item(1)
    'MsgBox "Next Msg=" & fshmsg
    rtn = intepret_receivedmsg(fshmsg, True)

End Function
Private Sub iniTimer_Timer()
    Dim firstchk As Boolean
    
    firstchk = ChkConnection_ToCCM()
    If firstchk Then
        blankfrm.iniTimer.Enabled = False
        blankfrm.iniTimer.Interval = 0
        'MsgBox "GIS Connection to CCM is successful."
        Call Start_refreshTimer
    End If
    
End Sub

Private Sub RefreshTimer_Timer()
    Dim intval As Integer
    Dim connchk As Boolean
    'MsgBox "To check and do reconnection to CCM"
    connchk = ChkConnection_ToCCM()  'Now check the connection to CCM and do reconnection
    
    intval = CInt(gstrInterval)
    'MsgBox "Interval=" & intvaln
    gTimerOutCount = gTimerOutCount + 1
    'MsgBox "TCount=" & gTimerOutCount
    If gTimerOutCount >= (intval * 2) Then
        'MsgBox "To refresh GIS map"
       Call AutoRefresh_GISMap     'It's time to refresh Map
       gTimerOutCount = 0
    End If
   
End Sub

Private Sub simTimer_Timer()
    Dim ctesimlayer As ILayer, fctsimlayer As ILayer, wvtsimlayer As ILayer
    Dim onestr As String
    blankfrm.simTimer.Interval = 0
    Dim mapp As IApplication
    Set mapp = Get_IwGisApp
'    If gStrSimulation <> "" Then
'        'MsgBox "Start to process one command"
'        onestr = GeOne_SimCommand()
'        Call Process_OneEqt(simConn, onestr)
'    Else
'        simConn.Close
'        Set simConn = Nothing
'        'MsgBox "Close DB Connection"
'    End If
     'MsgBox "gStrSimulation=" & gStrSimulation
     If gSimStop_flag Then
        gSimStop_flag = False
        Call gLogMsgHandler("simTimer-Finish all simulation commands and inform CCM.")
        Call Send_messagePP_SIM
     Else
        Call gLogMsgHandler("simTimer-Stop delaying.")
        'MsgBox "simTimer-current sim_cmd=" & gStrSimulation
        Set ctesimlayer = Check_MapGLayers(mapp.Document, "tunnel_simulation")       'for CTE Tunnel Simulation
        If Not ctesimlayer Is Nothing Then
            If gStrSimulation <> "" Then Call Process_Simulation(mapp)
        End If
        Set fctsimlayer = Check_MapGLayers(mapp.Document, "fct_simulation")         'for FCT Tunnel Simulation
        If Not fctsimlayer Is Nothing Then
            If gStrSimulation <> "" Then Call Process_STSimulation(mapp, "FCT")
        End If
        Set wvtsimlayer = Check_MapGLayers(mapp.Document, "wvt_simulation")         'for FCT Tunnel Simulation
        If Not wvtsimlayer Is Nothing Then
            If gStrSimulation <> "" Then Call Process_STSimulation(mapp, "WVT")
        End If
     End If
     
End Sub

Private Sub Winsock1_Close()
    '    If Winsock1.State <> sckClosed Then Winsock1.Close
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "The Socket is closed."
'    Close #1
    Call gLogMsgHandler("The Socket is closed.")
    '    Call gWinsockConnect
End Sub

Private Sub Winsock1_Connect()
On Error Resume Next
    'Debug.Print "GIS connection to CCM (IP:" & Winsock1.RemoteHost & ",Port:" & Winsock1.RemotePort & ") is successful."
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "GIS connection to CCM (IP:" & Winsock1.RemoteHost & ",Port:" & Winsock1.RemotePort & ") is successful."
'    Close #1
    Call gLogMsgHandler("GIS connection to CCM (IP:" & Winsock1.RemoteHost & ",Port:" & Winsock1.RemotePort & ") is successful.")
    If reconnect_flag Then
        If Len(unsent_messageData) Then
            blankfrm.Winsock1.SendData unsent_messageData
        End If
        
        reconnect_flag = False
    End If
    'MsgBox "Reconnection to CCM is successful."
End Sub
Private Sub Winsock1_DataArrival(ByVal bytesTotal As Long)
    'Dim iret As Long
    
    'THandle = FindWindow(vbEmpty, "Itransport_GIS")
    'If THandle <> 0 Then
    '    iret = BringWindowToTop(THandle)
     
    'Else
    '    MsgBox "This Application is not running."
    'End If
    
    Beep
    
    Dim lngDataBytes As Long
    lngDataBytes = bytesTotal
    
'    MsgBox gstrSvrIPAdd
'
''    frmMDI.Winsock1.RemoteHost = gstrSvrIPAdd
'
'    MsgBox frmMDI.Winsock1.RemoteHost

    On Error GoTo Err_DataArrival
    
    Dim retVal As Integer
    Dim strData As String
    Dim gintPos1, gintPos2 As Integer
    Dim strOnemsg As String
    Winsock1.GetData strData
    'MsgBox "Socket Event Received: " & strData
    gReceivedData = gReceivedData + strData
    
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Data Received - " & strData, blankfrm.Winsock1.BytesReceived, lngDataBytes
'    Close #1
     Call gLogMsgHandler("Data Received - " & strData)
     Call gLogMsgHandler("Current gReceivedData.length=" & Len(gReceivedData))
'     If Len(gReceivedData) >= 16384 Then    'Limit gReceivedData's length less than 16K bytes
'        Call gLogMsgHandler("gReceivedData.lenth>=16384  !!!!!!!")
'        gReceivedData = ""
'        Exit Sub
'     End If
    'check end of message
'    If Asc(Mid(strData, Len(strData))) <> Asc(vbCr) Then
'
'        MsgBox "Error in message", vbExclamation, gconstStrAppTitle
'        Exit Sub
'
'    End If
    'Debug.Print "Received Message from CCM:" & gReceivedData
    
    'Debug.Print "Received msg_len=" & Len(gReceivedData)
    Do While (1)
        If Len(gReceivedData) = 0 Then Exit Do
        'Call gLogMsgHandler("------In Incoming DataProcess Loop----------")
        gintPos1 = InStr(gReceivedData, Chr(STX))
        gintPos2 = InStr(gReceivedData, Chr(13))
        'Debug.Print "First Message: STX_pos=" & gintPos1, "CR_pos=" & gintPos2
        'MsgBox "First Message: STX_pos=" & gintPos1 & "CR_pos=" & gintPos2
        If gintPos1 > 0 Then
            If gintPos2 > 0 Then
                If gintPos1 < gintPos2 Then
                    strOnemsg = Mid(gReceivedData, gintPos1 + 1, gintPos2 - 2)
                    gReceivedData = Mid(gReceivedData, gintPos2 + 1)
                    'Debug.Print "strOnemsg_len=" & Len(strOnemsg), strOnemsg
                    'MsgBox "strOnemsg_len=" & Len(strOnemsg) & "," & strOnemsg
                    Dim rtn As Boolean
                    rtn = intepret_receivedmsg(strOnemsg, False)
                    If rtn = False Then
                       'MsgBox "Message Format is wrong."
                       'Debug.Print "Message Format is wrong."
                       'Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
                       'Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Received Message Format is wrong."
                       'Close #1
                       Call gLogMsgHandler("Received Message Format is wrong.")
                    End If
                    
                    'Call gLogMsgHandler("ProcessOneMsg -> " & strOnemsg)
                Else
                    gReceivedData = Mid(gReceivedData, gintPos1)
                End If
                
                'MsgBox "After gReceivedData:" & gReceivedData
            Else
                Call gLogMsgHandler("DataArrival - Don't find chr(13)in received Sata")
                Exit Sub
            End If
        Else
                Call gLogMsgHandler("DataArrival - Don't find STX in received Sata")
            Exit Sub
        End If
            
    Loop
    'MsgBox "Finish receiving data."
    'blankfrm.Winsock1.RemotePort = gstrSvrPort
    'blankfrm.Winsock1.RemoteHost = gstrSvrIPAdd
    
    Exit Sub
    
Err_DataArrival:
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error - DataArrival: " & Err.Description
'    Close #1
     Call gLogMsgHandler("Error - DataArrival: " & Err.Description)
'    MsgBox Err.Number
'    MsgBox Err.Description, vbCritical, gconstStrAppTitle
    
    'If Err.Number = 10054 Then
    
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle
    'End If

End Sub

Private Sub Winsock1_Error(ByVal Number As Integer, Description As String, ByVal Scode As Long, ByVal Source As String, ByVal HelpFile As String, ByVal HelpContext As Long, CancelDisplay As Boolean)
On Error Resume Next
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Socket Error - Number " & Number, Description, Scode & " - " & Source
'    Close #1
    'Call gLogMsgHandler("Socket Error - Number " & Number & Description & Scode & " - " & Source)
    reconnect_flag = False
End Sub

Private Sub Winsock1_SendComplete()
    'Debug.Print "Sending Message is successful."
    'MsgBox "Sending Message is successful."
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "--->Sending Message is successful."
'    Close #1
    Call gLogMsgHandler("--->Sending Message is successful.")
End Sub
