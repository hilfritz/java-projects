Attribute VB_Name = "Utilities"
'-----------------------GIS Wall Map Projection Utilities Module -------------------------
'Company Name: STEE InfoComm
'Author Name : Zhang Li
'Last Date of Update: 7/02/2007
'--------------------------------------------------------------
Option Explicit
'---------------------Constant variables-----------------------------
Public Const gconstStrAppTitle As String = "WallMapProjection"
Public Const gconstStrAppPath = "c:\tt0103\WallMapProjection\Conf\"
Public Const gconstStrConfigFile = "gisconfig.ini"
Public Const gconstIntCfgFile = "interval_config.ini"
Public Const gconstStrInterval = "INTERVAL"

Public Const gconstStrSvrIPAdd = "CCMSRV IP ADDRESS"
Public Const gconstStrSvrPort = "CCMSRV PORT"
Public Const gconstStrDBUser = "IWGIS_OPERATION_DB_USER"
Public Const gconstStrDBPassword = "IWGIS_OPERATION_DB_PASSWORD"
'----------------------Global variables---------------------------------------
Public gPCname As String
Global gstrInterval As String
Global gTimerOutCount As Integer
Global gstrLogDate As String

Public gstrSvrIPAdd As String
Public gstrSvrPort As String
Global gisdbopr_user As String
Global gisdbopr_password As String

Global g_mApp As IApplication
'---------------------------------------------------------------------
Public Type RECT
  Left As Long
  Top As Long
  Right As Long
  Bottom As Long
End Type

Public Type IPOINTAPI
        X As Long
        Y As Long
End Type

Declare Function GetComputerName Lib "kernel32" Alias "GetComputerNameA" (ByVal sBuffer As String, lSize As Long) As Long
  
Public Declare Function GetCursorPos Lib "user32" (lpPoint As IPOINTAPI) As Long
Declare Sub Sleep Lib "kernel32" (ByVal dwMilliseconds As Long)
Public Declare Function GetClientRect Lib "user32" (ByVal hwnd As Long, lpRect As RECT) As Long

Declare Function DeleteMenu Lib "user32.dll" (ByVal hMenu As Long, ByVal nPosition As Long, ByVal wFlags As Long) As Long
Declare Function GetSystemMenu Lib "user32.dll" (ByVal hwnd As Long, ByVal bRevert As Long) As Long
Declare Function RemoveMenu Lib "user32.dll" (ByVal hMenu As Long, ByVal nPosition As Long, ByVal wFlags As Long) As Long

Declare Function SetParent Lib "user32" (ByVal hWndChild As Long, ByVal hWndNewParent As Long) As Long
Declare Function BringWindowToTop Lib "user32" (ByVal hwnd As Long) As Long
Declare Function PutFocus Lib "user32" Alias "SetFocus" (ByVal hwnd As Long) As Long
Declare Function SetWindowPos Lib "user32" ( _
  ByVal hwnd As Long, ByVal hWndInsertAfter As Long, _
  ByVal X As Long, ByVal Y As Long, ByVal cx As Long, _
  ByVal cy As Long, ByVal wFlags As Long) As Long

Public Const SW_SHOW = 5
Public Const SW_HIDE = 0

Public Const GWL_HWNDPARENT = -8
Public Const SWP_NOSIZE = &H1
Public Const SWP_NOMOVE = &H2
Public Const FLAGS As Long = SWP_NOMOVE Or SWP_NOSIZE
Public Const HWND_TOPMOST = -1
Public Const HWND_NOTOPMOST = -2

Public Const GWL_STYLE As Long = (-16)           'The offset of a window's style
Public Const GWL_EXSTYLE As Long = (-20)         'The offset of a window's extended style
Public Const MF_BYCOMMAND = &H0
Public Const MF_BYPOSITION = &H400
Public Const MF_GRAYED = &H1
Public Const SC_CLOSE = &HF060
Public Const SC_SIZE = &HF000
Public Const SC_MOVE = &HF010
Public Const SC_MINIMIZE = &HF020
Public Const SC_MAXIMIZE = &HF030
Public Const WS_CAPTION As Long = &HC00000       'Style to add a titlebar
Public Const WS_SYSMENU As Long = &H80000        'Style to add a system menu
Public Const WS_THICKFRAME As Long = &H40000     'Style to add a sizable frame
Public Const WS_MINIMIZEBOX As Long = &H20000    'Style to add a Minimize box on the title bar
Public Const WS_MAXIMIZEBOX As Long = &H10000    'Style to add a Maximize box to the title bar
Public Const WS_POPUP As Long = &H80000000       'Standard option, cleared when showing a task bar icon
Public Const WS_VISIBLE As Long = &H10000000     'Standard option, cleared when showing a task bar icon
'-----------------------------Subs & Functions---------------------------------------------
Public Function gReadConfigFile()
    On Error GoTo Err_ReadFile
    
    Dim strtmp, strTmpBuffer As String
    Dim gintPos As Integer
    Dim hexpword As String
    Open gconstStrAppPath & gconstStrConfigFile For Input As #2
    'MsgBox "Start Open Config file"
    Do While Not EOF(2)
        Input #2, strtmp
        'MsgBox strtmp
        gintPos = InStr(strtmp, ":")
        'MsgBox Str(gintPos)
        If gintPos > 0 Then
            strTmpBuffer = Trim(Mid(strtmp, 1, gintPos - 1))
            'MsgBox strTmpBuffer
            Select Case strTmpBuffer
                 Case gconstStrSvrIPAdd:
                    gstrSvrIPAdd = Trim(Mid(strtmp, gintPos + 1))
                    'MsgBox "CCM Server IP:" & gstrSvrIPAdd
    '                MsgBox Len(gstrSvrIPAdd)
    
    '            Case gconstStrAltSvrIPAdd:
    '                gstrAltSvrIPAdd = Trim(Mid(strTmp, gintPos + 1))
    ''                MsgBox gstrAltSvrIPAdd
    ''                MsgBox Len(gstrAltSvrIPAdd)
                
                Case gconstStrSvrPort:
                    gstrSvrPort = Trim(Mid(strtmp, gintPos + 1))
                    'MsgBox "CCM Server Port:" & gstrSvrPort
    '                MsgBox Len(gstrSvrPort)
                        
                Case gconstStrDBUser:
                     gisdbopr_user = Trim(Mid(strtmp, gintPos + 1))
                
                Case gconstStrDBPassword:
                     hexpword = Trim(Mid(strtmp, gintPos + 1))
                     'gisdbopr_password = Decrypt_gisdb_password(hexpword)
                    gisdbopr_password = hexpword
            End Select
        End If
    Loop
   
    Close #2
    'MsgBox "Finish reading and close config file"
    Exit Function
    
Err_ReadFile:
    Call gLogMsgHandler("Error - Read Config File: " & Err.Description)
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle

End Function

Public Function gParam_GetStationID() As String
On Error Resume Next
    Dim pcname As String
    Dim X, NameSize As Long
    
    pcname = Space$(16)
    NameSize = Len(pcname)
    X = GetComputerName(pcname, NameSize)
    
    Dim i As Long
    i = InStr(1, pcname, vbNullChar, vbTextCompare)
    If i > 0 Then
        gParam_GetStationID = Mid(pcname, 1, i - 1)
    Else
        gParam_GetStationID = pcname
    End If

End Function

Public Function gGetInterval()
On Error GoTo Err_IN
    Dim strtmp, strTmpBuffer As String
    Dim gintPos As Integer
        
    'MsgBox "Start Open IntervalConfig file"
    Open gconstStrAppPath & gconstIntCfgFile For Input As #3
    Do While Not EOF(3)
        Input #3, strtmp
        'MsgBox strTmp
        gintPos = InStr(strtmp, ":")
        'MsgBox Str(gintPos)
        If gintPos > 0 Then
            strTmpBuffer = Trim(Mid(strtmp, 1, gintPos - 1))
            If strTmpBuffer = gconstStrInterval Then
                gstrInterval = Trim(Mid(strtmp, gintPos + 1))
            End If
        End If
    Loop
    Close #3
    'MsgBox "str=" & strTmpBuffer & ",Int=" & gstrInterval
    
    Exit Function
Err_IN:
    Call gLogMsgHandler("Error - GetInterval: " & Err.Description)
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle
    Resume Next
End Function
Public Function Start_refreshTimer()
On Error Resume Next
    gstrInterval = "2"      'Set default value for map refresh interval
    gTimerOutCount = 0
    
    Call gGetInterval       'Read Interval from Configure File
    Call gLogMsgHandler("MAP RefreshInterval= " & gstrInterval)
      
    'MsgBox "Get Interval already"
    blank.RefreshTimer.Enabled = True
    blank.RefreshTimer.Interval = 60000      'Set Timer Intervalis 1 min
    'blank.RefreshTimer.Interval = 30000       'Set Timer Intervalis 30 Sec.
    'MsgBox "start refresh timer already"
    Call gLogMsgHandler("start refresh timer already......")
    'Call gLogMsgHandler("g_mApp.Document.Title=" & g_mApp.Document.Title)
    
End Function
Public Function Stop_refreshTimer()
    blank.RefreshTimer.Enabled = False
    blank.RefreshTimer.Interval = 0
    
End Function
Public Sub AutoRefresh_GISMap(mapp As IApplication)
On Error Resume Next
    'Dim mapp As IApplication
    Dim pDoc As IMxDocument
    Dim pActiveView As IActiveView
    'Set mapp = Get_GisCurApplication
    Set pDoc = mapp.Document
    'Call gLogMsgHandler("pDoc.FocusMap.Name=" & mapp.Document.Title)
    Set pActiveView = pDoc.FocusMap
    
    'pActiveView.FocusMap.ClearSelection
    pActiveView.Refresh
    
End Sub

Public Function gLogMsgHandler(strLogMsg As String)
On Error Resume Next
    Call gOpenLog
    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), strLogMsg
    Close #1
    
End Function
Public Function gOpenLog()
On Error GoTo Err_OpenLog
    Dim strdate As String
    Dim strtitle As String
    
    If gPCname = "" Or IsEmpty(gPCname) Then
        gPCname = gParam_GetStationID()
    End If
    strtitle = SimplyTitle()
    gstrLogDate = gPCname & "_"
    gstrLogDate = gstrLogDate & strtitle & "_"
    gstrLogDate = gstrLogDate & Format(Date, "yyyymmdd") & ".log"
    'MsgBox "logfile_name=" & gstrLogDate
    If Dir(gconstStrAppPath & "Log\" & gstrLogDate) = "" Then
    
        Open gconstStrAppPath & "Log\" & gstrLogDate For Output As #1
        Write #1, Format(Now, "dd/mm/yyyy")
        Close #1
    Else
    
        Open gconstStrAppPath & "Log\" & gstrLogDate For Input As #1
        Input #1, strdate
        'MsgBox strDate
        Close #1
        
        If strdate = Format(Date, "dd/mm/yyyy") Then
        
            'Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
            Exit Function
        Else
            Open gconstStrAppPath & "Log\" & gstrLogDate For Output As #1
            Write #1, Format(Now, "dd/mm/yyyy")
            Close #1
        End If
    
    End If
            
    Exit Function
    
Err_OpenLog:
    Resume Next
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle

End Function
Public Function gCheckLog()
On Error Resume Next

      Dim fso As Object
      Dim fol
      Dim f
      Dim cdays As Long
      Set fso = CreateObject("Scripting.FileSystemObject")

      If fso.FolderExists(gconstStrAppPath & "Log\") Then
        Set fol = fso.GetFolder(gconstStrAppPath & "Log\")
        For Each f In fol.Files
            cdays = DateDiff("d", f.DateLastModified, Now)
            'MsgBox f.name & " created Days from today:" & cdays
            If cdays > 30 Then f.Delete True       'Keep 14 days Log files
        Next
      End If
End Function
Public Function SimplyTitle() As String
On Error Resume Next
    Dim gintPos As Integer
    Dim strtle As String
    
    strtle = g_mApp.Document.Title
    gintPos = InStr(strtle, ".")
    SimplyTitle = Mid(strtle, 1, gintPos - 1)
    
End Function
