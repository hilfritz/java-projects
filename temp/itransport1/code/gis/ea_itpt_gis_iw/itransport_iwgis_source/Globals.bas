Attribute VB_Name = "Globals"
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 10/05/2007
'--------------------------------------------------------------
Option Explicit
Public Const gconstStrAppTitle As String = "IW_GIS"
Public Const gconstStrAppPath = "c:\tt0103\GIS\Conf\"
Public Const gconstStrConfigFile = "gisconfig.ini"
Public Const gconstIntCfgFile = "interval_config.ini"
Public Const gconstStrInterval = "INTERVAL"
Public Const gconstStrSvrIPAdd = "CCMSRV IP ADDRESS"
Public Const gconstStrSvrPort = "CCMSRV PORT"
Public Const gconstStrDBUser = "IWGIS_OPERATION_DB_USER"
Public Const gconstStrDBPassword = "IWGIS_OPERATION_DB_PASSWORD"
'Public Const glayerfilesDir As String = "c:\tt0103\GIS\Lyr\glayer"
Public Const ghelpfilesDir As String = "c:\tt0103\GIS\help\"
Public Const gresfilesDir As String = "c:\tt0103\GIS\Res\"
Public Const graphicfilesDir As String = "c:\tt0103\CCM\"
Public Const gsimDBfileDir As String = "c:\tt0103\GIS\Lib\Tunnel_LUSVMS_Simulation.mdb"
Public Const gstsim_DBfileDir As String = "c:\tt0103\GIS\Lib\ST_LUSVMS_Simulation.mdb"
'Public Const gfbackDBfileDir As String = "c:\tt0103\GIS\Lib\iwgis_fallback_geodb.mdb"

Public Const STX = &H2
Public Const JUNCTION_SEARCH_DIST As Double = 20#

'----------GIS Working Mode ---------------------------------------
Public gPCname As String
Public gfallback_flag As Boolean
Public gdbpath As String
Public gisdbpath As String
Global gisdbopr_user As String
Global gisdbopr_password As String

'----------------------------------------------------------------
'-----------For Login Multiuser's ID-----------------
Public guser_id1 As String
Public guser_id2 As String
Public guser_id3 As String
Public guser_id4 As String
Public guser_id5 As String
Public guser_id6 As String
Public guser_id7 As String

Public gtotal_users As Integer
Global gCoveredZones As New Collection
Global gzoneok_flag As Boolean
Global girblk_flag As Boolean
'----For Refresh cmd process-------------------
'Public grefreshctl As clsRefreshEvent
Global grefreshctl As New clsRefreshEvent
Global gRefresh_cmds As New Collection
Global grefshing_flag As Boolean
Global gstrInterval As String
Global gTimerOutCount As Integer
Global gm_phase
Global gremovemsg_flag As Boolean
Global gfshcancel_flag As Boolean
Global gGblfsh_flag As Boolean
'----For log out or Exit GIS----------------------
Global glogout_flag As Boolean
Global gexit_flag As Boolean
'-------------------------------------------------
Public gstrLogDate As String

Public gstrSvrIPAdd As String
Public gstrSvrPort As String
Public reconnect_flag As Boolean
Public gReceivedData As String
Public SendingData As String
Public unsent_messageData As String
Public gstrLen As String

Global gDelay_flag As Boolean       'For Simulation Delay (Seconds)
Public gStrSimulation As String
Global gSimStop_flag As Boolean
Public simConn As ADODB.Connection     'For Simulation Local Geo_database connection
Public gST_simConn As ADODB.Connection     'For Simulation Local Geo_database connection - for FCT and WVT

Public conn As ADODB.Connection 'for connection to DBO database
'------------------------------------------------------------
Public girstr As String
Public gJIRStr As String    'for Create EAC Junction IR - osh
Public siteid_str As String
Public m_sApp As IApplication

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

Private Declare Function ClipCursor Lib "user32" (lpRect As Any) As Long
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
Public Declare Function SetWindowLong Lib "user32" Alias "SetWindowLongA" (ByVal hwnd As Long, _
ByVal nIndex As Long, ByVal dwNewLong As Long) As Long
Public Declare Function GetWindowLong Lib "user32.dll" Alias "GetWindowLongA" (ByVal hwnd As Long, ByVal nIndex As Long) As Long
Public Declare Function ShowWindow Lib "user32" (ByVal hwnd As Long, ByVal nCmdShow As Long) As Long
Public Declare Function GetWindowRect Lib "user32.dll" (ByVal hwnd As Long, lpRect As RECT) As Long
Public Declare Function SetActiveWindow Lib "user32" (ByVal hwnd As Long) As Long
Public Declare Function FindWindow Lib "user32" Alias "FindWindowA" (ByVal lpClassName As Any, ByVal lpWindowName As Any) As Long
Public Declare Function SetCursorPos Lib "user32" (ByVal X As Long, ByVal Y As Long) As Long
Public Declare Sub mouse_event Lib "user32" _
( _
ByVal dwFlags As Long, _
ByVal dx As Long, _
ByVal dy As Long, _
ByVal cButtons As Long, _
ByVal dwExtraInfo As Long _
)
Public Const MOUSEEVENTF_MOVE = &H1 ' mouse move
Public Const MOUSEEVENTF_LEFTDOWN = &H2 ' left button down
Public Const MOUSEEVENTF_LEFTUP = &H4 ' left button up
Public Const MOUSEEVENTF_ABSOLUTE = &H8000 ' absolute move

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
Public Function gInitWorkMode(gmode As Boolean)
    gfallback_flag = gmode
    gdbpath = "DBO."
    gisdbpath = "GISDBO."
        
    If gfallback_flag Then
       'gdbpath = ""
       'gisdbpath = ""
        gdbpath = "DBO."
        gisdbpath = "GISDBO."
        'MsgBox "IW_GIS is in fallback Mode: gfallback_flag=" & gfallback_flag
    Else
       'MsgBox "Start to Compact Local Fallback Personal GeoDatabase."
       'CompactDB gfbackDBfileDir
       'MsgBox "Start To Compact Local Simulation Personal GeoDatabase."
       'CompactDB gsimDBfileDir
    End If
    
End Function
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
                     gisdbopr_password = Decrypt_gisdb_password(hexpword)
                
            End Select
        End If
    Loop
   
    Close #2
    'MsgBox "Finish reading and close config file"
        
    guser_id1 = ""
    guser_id2 = ""
    guser_id3 = ""
    guser_id4 = ""
    guser_id5 = ""
    guser_id6 = ""
    guser_id7 = ""
    gtotal_users = 0
    
    grefshing_flag = False
    gremovemsg_flag = False
    gfshcancel_flag = False
    gm_phase = 0
    
    gzoneok_flag = False
    girblk_flag = False
    glogout_flag = False
    gexit_flag = False
    
    gGblfsh_flag = False
    Exit Function
    
Err_ReadFile:
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error - Read Config File: " & Err.Description
'    Close #1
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
Public Function gOpenLog()

On Error GoTo Err_OpenLog

'    If Dir(gconstStrAppPath & "Log\") = "" Then
'
'        MkDir (gconstStrAppPath & "Log\")
'
'    End If
    
    Dim strdate As String
    'Dim pcname As String
    
    'gstrLogDate = "Log" & Format(Date, "dd") & ".txt"
    'pcname = Param_GetStationID()
  
    'gstrLogDate = LCase(pcname) & "_gis_" & Format(Date, "dd") & ".log"
    If gPCname = "" Or IsEmpty(gPCname) Then
        gPCname = gParam_GetStationID()
    End If
    
    gstrLogDate = gPCname & "_gis_" & Format(Date, "yyyymmdd") & ".log"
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
    
    'Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Connection - " & gadoDBConn.ConnectionString
    
    'Close #1
          
    Exit Function
    
Err_OpenLog:
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error - Connection: " & Err.Description
'    Close #1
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
            If cdays > 15 Then f.Delete True       'Keep 14 days Log files
        Next
      End If
End Function
Public Function GetInterval()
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
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error - GetInterval: " & Err.Description
'    Close #1
    Call gLogMsgHandler("Error - GetInterval: " & Err.Description)
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle
    Resume Next
End Function
Public Function Start_refreshTimer()
On Error Resume Next
    gstrInterval = "2"      'Set default value for map refresh interval
    gTimerOutCount = 0
    
    Call GetInterval       'Read Interval from Configure File
    Call gLogMsgHandler("RefreshInterval= " & gstrInterval)
        
    'MsgBox "Get Interval already"
    blankfrm.RefreshTimer.Enabled = True
    'blankfrm.RefreshTimer.Interval = 60000      'Set Timer Intervalis 1 min
    blankfrm.RefreshTimer.Interval = 30000       'Set Timer Intervalis 30 Sec.
    'MsgBox "start refresh timer already"
End Function
Public Function Start_iniTimer()
On Error Resume Next
    blankfrm.iniTimer.Enabled = True
    blankfrm.iniTimer.Interval = 1000       'Set Timer Intervalis 1 Sec.
    'MsgBox "start refresh timer already"
End Function
Public Sub AutoRefresh_GISMap()
On Error GoTo Err_IN
    Dim mapp As IApplication
    Dim pDoc As IMxDocument
    Dim speedlayer As ILayer, loslayer As ILayer, syslayer As ILayer, emaslayer As ILayer
    Dim pmcslayer As ILayer
    Dim pActiveView As IActiveView
    Set mapp = Get_IwGisApp
    Set pDoc = mapp.Document
    Set pActiveView = pDoc.FocusMap
        
    'MsgBox "Waiting for current refreshing finished"
    'If grefshing_flag Then Call WaitingFor_Refresh
    'MsgBox "Ok Finished"
    'Set speedlayer = Check_MapGLayers(mapp.Document, "speed")     'for auto refresh speed
    'If Not speedlayer Is Nothing Then
    '    pActiveView.PartialRefresh esriViewGeography, speedlayer, Nothing
    'End If
    'Set loslayer = Check_MapGLayers(mapp.Document, "los")       'for auto refresh los
    'If Not loslayer Is Nothing Then
    '    pActiveView.PartialRefresh esriViewGeography, loslayer, Nothing
    'End If
    Set syslayer = Check_MapGLayers(mapp.Document, "jeye_health_status")       'for junction eyes health status auto update
    If Not syslayer Is Nothing Then
        'pActiveView.PartialRefresh esriViewGeography, syslayer, Nothing
        'pActiveView.PartialRefresh esriDPGeography, syslayer, Nothing
        RefreshActView mapp
        Exit Sub
    End If
    Set syslayer = Check_MapGLayers(mapp.Document, "syshealth_status")       'for system health status auto update
    If Not syslayer Is Nothing Then
        'pActiveView.PartialRefresh esriViewGeography, syslayer, Nothing
        'pActiveView.PartialRefresh esriDPGeography, syslayer, Nothing
        RefreshActView mapp
        Exit Sub
    End If
    Set syslayer = Check_MapGLayers(mapp.Document, "emas_network_status")       'for EMAS health status auto update
    If Not syslayer Is Nothing Then
        'pActiveView.PartialRefresh esriViewGeography, emaslayer, Nothing
        'pActiveView.PartialRefresh esriDPGeography, emaslayer, Nothing
        RefreshActView mapp
        Exit Sub
    End If
    Set syslayer = Check_MapGLayers(mapp.Document, "lus")       'for TUN View auto update
    If Not syslayer Is Nothing Then
        'pActiveView.PartialRefresh esriViewGeography, emaslayer, Nothing
        'pActiveView.PartialRefresh esriDPGeography, emaslayer, Nothing
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "fire")       'for fire auto update
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "nms")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "ventilation_fan")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "ventilation_quality")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "drainage_sump1")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "drainage_sump2")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "drainage_sump3")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "drainage_sump4")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "drainage_sump5")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "lighting")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "aircon")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_cb")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_fb1")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_fb2")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_fb3")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_fb4")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_measures")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    Set pmcslayer = Check_MapGLayers(mapp.Document, "power_hv")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    '-------------For FCT Health Status Auto refresh----------------------------------
    Set syslayer = Check_MapGLayers(mapp.Document, "fct_health_status")
    If Not syslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    '-------------For FCT Power view Auto refresh----------------------------------
    Set pmcslayer = Check_MapGLayers(mapp.Document, "fct_pmcs_power")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    '-------------For FCT  PlantRoom view Auto refresh----------------------------------
    Set pmcslayer = Check_MapGLayers(mapp.Document, "fct_plantroom")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    '-------------For FCT  Tunnel view Auto refresh----------------------------------
    Set pmcslayer = Check_MapGLayers(mapp.Document, "fct_tunnel_view")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    '-------------For FCT  ITSC view Auto refresh----------------------------------
    Set pmcslayer = Check_MapGLayers(mapp.Document, "fct_itsc_room")
    If Not pmcslayer Is Nothing Then
        RefreshActView mapp
        Exit Sub
    End If
    
    Exit Sub
    
Err_IN:
    Call gLogMsgHandler("Error - AutoRefresh_GISMap: " & Err.Description)
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle
    Resume Next
End Sub
Public Function Get_IwGisApp() As IApplication
On Error Resume Next
    Dim m_monitor As Monitor
    Set m_monitor = New Monitor
    Set Get_IwGisApp = m_monitor.CurrentApp
    
    Set m_monitor = Nothing
End Function
Public Function Check_FallbackMode(curApp As IApplication) As Boolean
On Error Resume Next
    Dim LocDoc As IDocument
    Set LocDoc = curApp.Document
    Dim doctitle As String
    doctitle = LocDoc.Title
    Check_FallbackMode = False
    If doctitle = "fallback_map.mxd" Then
        Check_FallbackMode = True
    End If
End Function
Public Function Get_ExpNoLane() As Integer
On Error Resume Next
    Dim inputstr As String
    Dim m_monitor As Monitor
    Dim gintPos As Integer
    Set m_monitor = New Monitor
    inputstr = m_monitor.GetPosstr
    
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    inputstr = Mid(inputstr, gintPos + 1)
    gintPos = InStr(inputstr, "|")
    Get_ExpNoLane = CInt(Trim(Mid(inputstr, 1, gintPos - 1)))
    inputstr = Mid(inputstr, gintPos + 1)
       
    Set m_monitor = Nothing
End Function

Public Function Check_MapGLayers(pMxDoc As IMxDocument, groupname As String) As ILayer
On Error GoTo EH:
    Dim pMap As IMap, lLoop As Long
    Set pMap = pMxDoc.FocusMap
    
    Set Check_MapGLayers = Nothing
    For lLoop = 0 To pMap.LayerCount - 1
        'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
        If UCase(pMap.Layer(lLoop).name) = UCase(groupname) Then
            Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            'If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            
            If Player.Visible Then
                Set Check_MapGLayers = Player
            Else
                Set Check_MapGLayers = Nothing
            End If
            Exit For
        End If
    Next lLoop
    
    Exit Function
EH:
  'MsgBox "Globals---Check_MapGLayers: " & Err.Description
  Resume Next
End Function
Public Function Check_SubLayers(pMxDoc As IMxDocument, groupname As String, sublyr As String) As ILayer
On Error GoTo EH:
    Dim pMap As IMap, lLoop As Long
    Set pMap = pMxDoc.FocusMap
    
    Set Check_SubLayers = Nothing
    For lLoop = 0 To pMap.LayerCount - 1
        'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
        If UCase(pMap.Layer(lLoop).name) = UCase(groupname) Then
            Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            'MsgBox "gLayer Name=" & Player.Name
            If Not Player.Visible Then Exit Function
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            
            Dim pcsGpLayer As esriCore.ICompositeLayer
            Set pcsGpLayer = pMap.Layer(lLoop)
            Dim dCount As Long
            For dCount = 0 To pcsGpLayer.Count - 1
                'MsgBox "Target layer_Name=" & UCase(pcsGpLayer.Layer(dCount).Name)
                If UCase(pcsGpLayer.Layer(dCount).name) = UCase(sublyr) Then
                    If Not pcsGpLayer.Layer(dCount).Visible Then Exit Function
                    Set Check_SubLayers = pcsGpLayer.Layer(dCount)
                    Exit Function
                End If
            Next dCount
        End If
    Next lLoop
    
    Exit Function
EH:
  'MsgBox "Globals---Check_SubLayers: " & Err.Description
  Resume Next
End Function
Public Function gWinsockConnect()
    
    On Error GoTo Err_Connect
    
    blankfrm.Winsock1.Protocol = sckTCPProtocol
    blankfrm.Winsock1.RemoteHost = gstrSvrIPAdd
    blankfrm.Winsock1.RemotePort = gstrSvrPort
    
    blankfrm.Winsock1.Connect
    
    gReceivedData = ""
    'gstrHostName = blankfrm.Winsock1.LocalHostName
'    MsgBox gstrHostName
    Exit Function

Err_Connect:
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error - Socket Connection: " & Err.Description
'    Close #1
    Call gLogMsgHandler("Error - Socket Connection: " & Err.Description)
    'MsgBox Err.Description, vbCritical, gconstStrAppTitle

End Function
Public Function Get_pfeatureLayer(pMxDoc As IMxDocument, groupname As String, layername As String) As esriCore.IFeatureLayer
On Error GoTo EH:
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Set pMap = pMxDoc.FocusMap
  Set pFeatureLayer = Nothing
  Dim lNum As Long
  lNum = 0
  For lLoop = 0 To pMap.LayerCount - 1
    'DoEvents
    'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
    If UCase(pMap.Layer(lLoop).name) = UCase(groupname) Then
        Dim Player As ILayer
        Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                'MsgBox "gLayer Name=" & Player.name
                'MsgBox "in_subLayer Name=" & layername
                Dim pcsGpLayer As esriCore.ICompositeLayer
                Set pcsGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pcsGpLayer.Count - 1
                   'DoEvents
                   If UCase(pcsGpLayer.Layer(dCount).name) = UCase(layername) Then
                        'MsgBox "subLayer Name=" & pcsGpLayer.Layer(dCount).name
                        If Not TypeOf pcsGpLayer.Layer(dCount) Is IFeatureLayer Then Exit Function
                        If pcsGpLayer.Layer(dCount).Visible Then
                            Set pFeatureLayer = pcsGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Target layer_Name=" & UCase(pcsGpLayer.Layer(dCount).name)
                            Exit For
                        End If
                   End If
                Next dCount
           End If
    End If
    
    'If lNum = 1 Then
    '    Exit For
    'End If
  Next lLoop
  Set Get_pfeatureLayer = pFeatureLayer
  'If pFeatureLayer Is Nothing Then
  '  MsgBox "Don't Find feature you wanted"
  '  Exit Function
  'End If
  Exit Function
EH:
  'MsgBox "Globals---Get_pfeatureLayer: " & Err.Description
  Resume Next
End Function
Public Function Get_pfeatureLayer1(pMxDoc As IMxDocument, groupname As String, layername As String) As esriCore.IFeatureLayer
On Error GoTo EH:
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Set pMap = pMxDoc.FocusMap
  Set pFeatureLayer = Nothing
  Dim lNum As Long
  lNum = 0
  For lLoop = 0 To pMap.LayerCount - 1
    'DoEvents
    'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
    If UCase(pMap.Layer(lLoop).name) = UCase(groupname) Then
        Dim Player As ILayer
        Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            
            'MsgBox "SubpLayer Name=" & player.Name
            Dim pcsGpLayer As esriCore.ICompositeLayer
            Set pcsGpLayer = pMap.Layer(lLoop)
            Dim dCount As Long
            For dCount = 0 To pcsGpLayer.Count - 1
               'DoEvents
               If UCase(pcsGpLayer.Layer(dCount).name) = UCase(layername) Then
                    If Not TypeOf pcsGpLayer.Layer(dCount) Is IFeatureLayer Then Exit Function
                    
                    Set pFeatureLayer = pcsGpLayer.Layer(dCount)
                    lNum = lNum + 1
                    'MsgBox "Target layer_Name=" & UCase(pcsGpLayer.Layer(dCount).Name)
                    Exit For
                   
               End If
            Next dCount
           
    End If
  Next lLoop
  Set Get_pfeatureLayer1 = pFeatureLayer
  
  Exit Function
EH:
  'MsgBox "Globals---Get_pfeatureLayer1: " & Err.Description
  Resume Next
End Function
Private Function Find_MinZoneID() As String
On Error Resume Next
    Dim user1 As Integer, user2 As Integer, user3 As Integer
    Dim user4 As Integer, user5 As Integer, user6 As Integer, user7 As Integer
    Dim minid As Integer
    Find_MinZoneID = guser_id1
    Select Case gtotal_users
        Case 1:
            'MsgBox "users:" & guser_id1
            Find_MinZoneID = guser_id1
        Case 2:
            'MsgBox "users:" & guser_id1 & "," & guser_id2
            If CInt(Find_MinZoneID) > CInt(guser_id2) Then Find_MinZoneID = guser_id2
        Case 3:
            'MsgBox "users:" & guser_id1 & "," & guser_id2 & "," & guser_id3
            If CInt(Find_MinZoneID) > CInt(guser_id2) Then Find_MinZoneID = guser_id2
            If CInt(Find_MinZoneID) > CInt(guser_id3) Then Find_MinZoneID = guser_id3
        Case 4:
             'MsgBox "users:" & guser_id1 & "," & guser_id2 & "," & guser_id3& "," & guser_id4
            If CInt(Find_MinZoneID) > CInt(guser_id2) Then Find_MinZoneID = guser_id2
            If CInt(Find_MinZoneID) > CInt(guser_id3) Then Find_MinZoneID = guser_id3
            If CInt(Find_MinZoneID) > CInt(guser_id4) Then Find_MinZoneID = guser_id4
        Case 5:
            'MsgBox "users:" & guser_id1 & "," & guser_id2 & "," & guser_id3& "," & guser_id4 & "," & guser_id5
            If CInt(Find_MinZoneID) > CInt(guser_id2) Then Find_MinZoneID = guser_id2
            If CInt(Find_MinZoneID) > CInt(guser_id3) Then Find_MinZoneID = guser_id3
            If CInt(Find_MinZoneID) > CInt(guser_id4) Then Find_MinZoneID = guser_id4
            If CInt(Find_MinZoneID) > CInt(guser_id5) Then Find_MinZoneID = guser_id5
        Case 6:
            'MsgBox "users:" & guser_id1 & "," & guser_id2 & "," & guser_id3& "," & guser_id4 & "," & guser_id5 & "," & guser_id6
            If CInt(Find_MinZoneID) > CInt(guser_id2) Then Find_MinZoneID = guser_id2
            If CInt(Find_MinZoneID) > CInt(guser_id3) Then Find_MinZoneID = guser_id3
            If CInt(Find_MinZoneID) > CInt(guser_id4) Then Find_MinZoneID = guser_id4
            If CInt(Find_MinZoneID) > CInt(guser_id5) Then Find_MinZoneID = guser_id5
            If CInt(Find_MinZoneID) > CInt(guser_id6) Then Find_MinZoneID = guser_id6
        Case 7:
            'MsgBox "users:" & guser_id1 & "," & guser_id2 & "," & guser_id3& "," & guser_id4 & "," & guser_id5 & "," & guser_id6 & "," & guser_id7
            If CInt(Find_MinZoneID) > CInt(guser_id2) Then Find_MinZoneID = guser_id2
            If CInt(Find_MinZoneID) > CInt(guser_id3) Then Find_MinZoneID = guser_id3
            If CInt(Find_MinZoneID) > CInt(guser_id4) Then Find_MinZoneID = guser_id4
            If CInt(Find_MinZoneID) > CInt(guser_id5) Then Find_MinZoneID = guser_id5
            If CInt(Find_MinZoneID) > CInt(guser_id6) Then Find_MinZoneID = guser_id6
            If CInt(Find_MinZoneID) > CInt(guser_id7) Then Find_MinZoneID = guser_id7
    End Select
    
End Function
Private Function Check_MultZoneID() As String
On Error Resume Next
    Check_MultZoneID = guser_id1
    
    If gtotal_users = 1 Then
        Check_MultZoneID = guser_id1
    Else
        Check_MultZoneID = "-1"
    End If
 
End Function

Public Function Identify_User(zoneID As String, struser As String) As Boolean
On Error Resume Next
    Identify_User = False
    
    If zoneID = struser Then
        Identify_User = True
        Exit Function
    End If
    Dim icount As Integer
    For icount = 1 To gCoveredZones.Count
        If zoneID = gCoveredZones.item(icount) Then
            Identify_User = True
            Exit Function
        End If
    Next icount
 
End Function
Public Function ChkLink_ZoneID(zoneID As String) As Boolean
On Error Resume Next
     ChkLink_ZoneID = False
     Select Case gtotal_users
        Case 1:
            ChkLink_ZoneID = Identify_User(zoneID, guser_id1)
            
        Case 2:
            ChkLink_ZoneID = Identify_User(zoneID, guser_id1)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id2)
        Case 3:
            ChkLink_ZoneID = Identify_User(zoneID, guser_id1)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id2)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id3)
        Case 4:
            ChkLink_ZoneID = Identify_User(zoneID, guser_id1)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id2)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id3)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id4)
        Case 5:
            ChkLink_ZoneID = Identify_User(zoneID, guser_id1)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id2)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id3)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id4)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id5)
        Case 6:
            ChkLink_ZoneID = Identify_User(zoneID, guser_id1)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id2)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id3)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id4)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id5)
            If ChkLink_ZoneID Then Exit Function
            ChkLink_ZoneID = Identify_User(zoneID, guser_id6)
            ChkLink_ZoneID = True
        Case 7:
            ChkLink_ZoneID = True
     End Select
End Function
Public Function GetOne_SimCommand() As String
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    
    GetOne_SimCommand = ""
    gintPos = InStr(gStrSimulation, "^")
    If gintPos <= 0 Then
         GetOne_SimCommand = gStrSimulation
         gStrSimulation = ""
         'MsgBox "strsim=" & onestr
    Else
        GetOne_SimCommand = Left(gStrSimulation, gintPos - 1)
        gStrSimulation = Mid(gStrSimulation, gintPos + 1)
    End If
    Exit Function
ErrorHandler:
    'MsgBox "GetOne_SimCommand: " & Err.Description
    Resume Next
End Function
Public Function Process_Simulation(mapp As IApplication) 'Only for EMAS CTE Tunnel Sim
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    Dim onestr As String
'    Dim mconn As ADODB.Connection
'    Set mconn = OpenGeoDB(gsimDBfileDir)
       
    'MsgBox "Start clear LUS and VMS"
    'Call UpdateDB_ClearLUS(mconn)               'Clear all status
    'MsgBox "Finish clear LUS"
    'Call UpdateDB_ClearVMS_msg(mconn)           'Clear all VMS Message
    'MsgBox "Finish clear"
    'pDoc.ActiveView.Refresh
    'Sleep 20000
    'MsgBox "OK sleep 1 sec."
    Dim Eqtid As String, newvalue As String
    Dim delay_time As Long
    
    Dim delay_flag As Boolean
    Dim fresh_flag As Boolean, rtn_flag As Boolean
    delay_flag = False
    fresh_flag = False
       
    Do While (1)
        onestr = GetOne_SimCommand()
        'MsgBox "onestr=" & onestr
        If onestr = "" Then Exit Function
        'MsgBox "Process_simulation-current sim_cmd=" & gStrSimulation
        gintPos = InStr(onestr, "|")
        If gintPos > 0 Then
            Eqtid = Left(onestr, gintPos - 1)
            newvalue = Mid(onestr, gintPos + 1)
            'MsgBox "newvalue=" & newvalue
            'MsgBox "eqtid=" & Eqtid
            'MsgBox "fresh_flag = " & fresh_flag
            
            If Eqtid = "" Or newvalue = "" Then
                Call gLogMsgHandler("In Process_Simulation: bad simulation command!!")
            Else
                If UCase(Eqtid) = "DELAY" Then
                    delay_flag = True
                    delay_time = CLng(newvalue) * 1000
                    If CLng(delay_time) < 3000 Then
                        delay_time = 3000
                    End If
                    'MsgBox "fresh_flag = " & fresh_flag
                    If fresh_flag Then
                        'Call gLogMsgHandler("In Process_Simulation: Start to fresh......")
                        RefreshActView mapp
                        fresh_flag = False
                    End If
                    Call WaitingFor_Refresh
                    
                    Call Start_SimTimer(delay_time)
                    mapp.StatusBar.Message(0) = "Delaying " & newvalue & " Seconds......"
                    Call gLogMsgHandler("In Process_Simulation: Start to delaying......" & delay_time / 1000# & " Seconds")
                Else
                    rtn_flag = Process_OneEqt(simConn, Eqtid, newvalue)
                    If Not fresh_flag Then fresh_flag = rtn_flag
                End If
            End If
        End If
        
        If gStrSimulation = "" Then
            simConn.Close
            Set simConn = Nothing
            gSimStop_flag = True
            'MsgBox "fresh_flag =" & fresh_flag
            If fresh_flag Then
                RefreshActView mapp
                fresh_flag = False
            End If
            If Not delay_flag Then Call Start_SimTimer(5000)
            Exit Do
        Else
            If delay_flag Then
                'MsgBox "Got a Delay cmd,gStrSimulation=" & gStrSimulation
'                mapp.StatusBar.Message(0) = "Delaying......"
'                If fresh_flag Then RefreshActView mapp
                'mapp.StatusBar.Message(0) = "Delaying......"
                delay_flag = False
                'Call gLogMsgHandler("In Process_Simulation: Go out by delaying.")
                Exit Do
            End If
        End If
    Loop
    
    Exit Function
ErrorHandler:
    simConn.Close
    Set simConn = Nothing
    'MsgBox "Process_Simulation: " & Err.Description
    Resume Next
    
 End Function
 
Public Function Process_STSimulation(mapp As IApplication, strTun As String)
'for FCT and WVT simulate PP function - osh
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    Dim onestr As String
    Dim Eqtid As String, newvalue As String
    Dim delay_time As Long
    Dim delay_flag As Boolean
    Dim fresh_flag As Boolean, rtn_flag As Boolean
    delay_flag = False
    fresh_flag = False
       
    Do While (1)
        onestr = GetOne_SimCommand()
        'MsgBox "onestr=" & onestr
        If onestr = "" Then Exit Function
        'MsgBox "Process_simulation-current sim_cmd=" & gStrSimulation
        gintPos = InStr(onestr, "|")
        If gintPos > 0 Then
            Eqtid = Left(onestr, gintPos - 1)
            newvalue = Mid(onestr, gintPos + 1)
            'MsgBox "newvalue=" & newvalue
            'MsgBox "eqtid=" & Eqtid
            'MsgBox "fresh_flag = " & fresh_flag
            
            If Eqtid = "" Or newvalue = "" Then
                Call gLogMsgHandler("In Process_STSimulation(" & strTun & "): bad simulation command!!")
            Else
                If UCase(Eqtid) = "DELAY" Then
                    delay_flag = True
                    delay_time = CLng(newvalue) * 1000
                    If CLng(delay_time) < 3000 Then
                        delay_time = 3000
                    End If
                    'MsgBox "fresh_flag = " & fresh_flag
                    If fresh_flag Then
                        'Call gLogMsgHandler("In Process_FCTSimulation: Start to fresh......")
                        'MsgBox "In Process_FCTSimulation: Start to fresh......"
                        'mapp.StatusBar.Message(0) = "Do freshing............."
                        gST_simConn.Close
                        Set gST_simConn = Nothing
                        RefreshActView mapp
                        fresh_flag = False
                    End If
                    Call WaitingFor_Refresh
                    'MsgBox "Finish Refreshing!"
                    Call Start_SimTimer(delay_time)
                    mapp.StatusBar.Message(0) = "Delaying " & newvalue & " Seconds......"
                    Call gLogMsgHandler("In Process_STSimulation(" & strTun & "): Start to delaying......" & delay_time / 1000# & " Seconds")
                Else
                    If gST_simConn Is Nothing Then Set gST_simConn = OpenGeoDB(gstsim_DBfileDir)
                    
                    'rtn_flag = Process_OneFCTEqt(gST_simConn, Eqtid, newvalue)
                    rtn_flag = Process_OneSTEqt(gST_simConn, Eqtid, newvalue, strTun)
                    If Not fresh_flag Then fresh_flag = rtn_flag
                    
                End If
            End If
        End If
        
        If gStrSimulation = "" Then
            gST_simConn.Close
            Set gST_simConn = Nothing
            gSimStop_flag = True
            'MsgBox "fresh_flag =" & fresh_flag
            If fresh_flag Then
                RefreshActView mapp
                fresh_flag = False
                Call WaitingFor_Refresh
                'MsgBox "Finish Refreshing!"
            End If
            If Not delay_flag Then Call Start_SimTimer(5000)
            Exit Do
        Else
            If delay_flag Then
                delay_flag = False
                'Call gLogMsgHandler("In Process_FCTSimulation: Go out by delaying.")
                Exit Do
            End If
        End If
    Loop
    
    Exit Function
ErrorHandler:
    gST_simConn.Close
    Set gST_simConn = Nothing
    'MsgBox "Process_STSimulation: " & Err.Description
    Resume Next
    
 End Function

 Public Function Start_SimTimer(sintval As Long)           'Set Timer for LUS/VMS Simulation
    
    blankfrm.simTimer.Enabled = True
    blankfrm.simTimer.Interval = sintval
    
 End Function
Public Function Process_OneEqt_old(mconn As ADODB.Connection, onestr As String) As Boolean
On Error GoTo ErrorHandler
    Dim mapp As IApplication
    Set mapp = Get_IwGisApp
    
    Dim strSQL As String
    Dim gintPos As Integer
    Dim Eqtid As String, strtype As String, newvalue As String, eqttype As String
    Dim delay_time As Long
    'MsgBox "onestr=" & onestr
    Process_OneEqt_old = False
    
    gintPos = InStr(onestr, "|")
    If gintPos > 0 Then
        Eqtid = Left(onestr, gintPos - 1)
        newvalue = Mid(onestr, gintPos + 1)
        
        If Eqtid = "" Or newvalue = "" Then Exit Function
        'MsgBox "newvalue=" & newvalue
        'MsgBox "eqtid=" & Eqtid
        If UCase(Eqtid) = "DELAY" Then
            delay_time = CLng(newvalue) * 1000
            'MsgBox "tdelay=" & delay_time
            'Call DelaySec(mapp, delay_time)
            'mapp.StatusBar.Message(0) = "Delaying " & newvalue & " Sec......"
            mapp.StatusBar.Message(0) = "Delaying......"
            'Sleep delay_time - 2000
            'Call Start_SimTimer(5000)
            
            'RefreshActView mapp
            If CLng(delay_time) < 3000 Then
                delay_time = 3000
            End If
            Call Start_SimTimer(delay_time)
            Process_OneEqt_old = True
            Call gLogMsgHandler("In Process_OneEqt_old: Start to delaying......" & delay_time & " Seconds")
           
        Else
            strtype = Right(Left(Eqtid, 5), 3)
            Select Case UCase(strtype)
                Case "LUS"
                    mapp.StatusBar.Message(0) = "Updating LUS status......"
                    strSQL = "Select * from GIS_SIM_TUN_LUS_ATTR Where EQT_ID = '" & Eqtid & "'"
                    Call UpdateDB_lusColumn(mconn, strSQL, newvalue)
                    'MsgBox "Finish update value"
                    
'                    strSQL = "EQT_ID = '" & Eqtid & "'"
'                    RefreshOneObj mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_LUS_ATTR", strSQL
'                    'MsgBox "Finish Refresh LUS"
'                    Call Start_SimTimer(5000)
                Case "TED"
                    strSQL = "Select * from GIS_SIM_TUN_VMS_ATTR Where EQT_ID = '" & Eqtid & "'"
                    Call UpdateDB_tedColumns(mconn, strSQL, newvalue)
                    
'                    strSQL = "GIS_SIM_TUN_VMS_MSG.EQT_ID = '" & Eqtid & "'"
'                    RefreshOneObj1 mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_MSG", strSQL, 50
'                    Call Start_SimTimer(5000)
                Case "TMD"
                    strSQL = "Select * from GIS_SIM_TUN_VMS_ATTR Where EQT_ID = '" & Eqtid & "'"
                    'MsgBox strSQL
                    Call UpdateDB_tmdColumns(mconn, strSQL, newvalue)
                    
'                    strSQL = "GIS_SIM_TUN_VMS_MSG.EQT_ID = '" & Eqtid & "'"
'                    RefreshOneObj1 mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_MSG", strSQL, 100
'                    Call Start_SimTimer(5000)
                Case "TTD"
                    strSQL = "Select * from GIS_SIM_TUN_VMS_ATTR Where EQT_ID = '" & Eqtid & "'"
                    Call UpdateDB_ttdColumns(mconn, strSQL, newvalue)
                    
'                    strSQL = "GIS_SIM_TUN_VMS_MSG.EQT_ID = '" & Eqtid & "'"
'                    RefreshOneObj1 mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_MSG", strSQL, 80
'                    Call Start_SimTimer(5000)
            End Select
        End If
    End If
    Exit Function
ErrorHandler:
    'MsgBox "Process_OneEqt_old: " & Err.Description
    Resume Next
End Function
Public Function Process_OneEqt(mconn As ADODB.Connection, Eqtid As String, newvalue As String) As Boolean
On Error GoTo ErrorHandler
    Dim mapp As IApplication
    Set mapp = Get_IwGisApp
    
    Dim strSQL As String
    
    Dim strtype As String, eqttype As String
    'Dim Eqtid As String, newvalue As String
    'Dim delay_time As Long
    'Dim gintPos As Integer
    'MsgBox "onestr=" & onestr
    Process_OneEqt = False
    
    strtype = Right(Left(Eqtid, 5), 3)
    Select Case UCase(strtype)
        Case "LUS"
            mapp.StatusBar.Message(0) = "Updating LUS status......"
            strSQL = "Select * from GIS_SIM_TUN_LUS_ATTR Where EQT_ID = '" & Eqtid & "'"
            Call UpdateDB_lusColumn(mconn, strSQL, newvalue)
            Process_OneEqt = True
            
        Case "TED"
            strSQL = "Select * from GIS_SIM_TUN_VMS_ATTR Where EQT_ID = '" & Eqtid & "'"
            Call UpdateDB_tedColumns(mconn, strSQL, newvalue)
            Process_OneEqt = True
            
        Case "TMD"
            strSQL = "Select * from GIS_SIM_TUN_VMS_ATTR Where EQT_ID = '" & Eqtid & "'"
            'MsgBox strSQL
            Call UpdateDB_tmdColumns(mconn, strSQL, newvalue)
            Process_OneEqt = True

        Case "TTD"
            strSQL = "Select * from GIS_SIM_TUN_VMS_ATTR Where EQT_ID = '" & Eqtid & "'"
            Call UpdateDB_ttdColumns(mconn, strSQL, newvalue)
            Process_OneEqt = True
        Case Else
            'assume to be "TTP", "TIP", "TEP" which starts with 'tX' then followed by 3 char EQT Type
            Dim strEqtType As String
            strEqtType = UCase(Mid(Eqtid, 3, 3))
'            MsgBox "EqtID : " & Eqtid & " EqtType: " & strEqtType
            'Full graphic message, refresh image
            'Refresh_LayerSym_Extent mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_ATTR", False, "EMASPP"
            'Refresh_LayerSym_Extent mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_MSG", False, "EMASPP"
'            MsgBox "newvalue " & newvalue
            Refresh_LayerSym_Extent mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_MSG", False, "EMASPP", newvalue
            'newvalue for EMAS Full graphic image will be the img filename
            Process_OneEqt = True
    End Select
    
    Exit Function
ErrorHandler:
    'MsgBox "Process_OneEqt: " & Err.Description
    Resume Next
End Function

Public Function Process_OneSTEqt(mconn As ADODB.Connection, Eqtid As String, newvalue As String, strTun As String) As Boolean
' for FCT and WVT simulate PP function
On Error GoTo ErrorHandler
    Dim mapp As IApplication
    Set mapp = Get_IwGisApp
    
    Dim strSQL As String
    Dim strtype As String, eqttype As String
    Dim gintPos As Integer
    
    Process_OneSTEqt = False
    gintPos = InStr(Eqtid, "_")
    If gintPos <= 0 Then Exit Function
    strtype = Left(Eqtid, gintPos - 1)
    Select Case UCase(strtype)
        Case "LUS"
            mapp.StatusBar.Message(0) = "Updating " & strTun & " LUS status......"
            strSQL = "Select * from GIS_ST_TUN_LUS Where EQT_ID = '" & Eqtid & "'"
            Call UpdateDB_ST_LUSColumn(mconn, strSQL, newvalue)
            Process_OneSTEqt = True
            
        Case "AVMS", "TMD", "EVMS"
            strSQL = "Select * from GIS_ST_TUN_VMS Where EQT_ID = '" & Eqtid & "'"
            Call UpdateDB_ST_VMSColumn(mconn, strSQL, newvalue)
            
            Process_OneSTEqt = True
            
        Case "NLTS", "NES", "TS"
            strSQL = "Select * from GIS_ST_TUN_VMS Where EQT_ID = '" & Eqtid & "'"
            'MsgBox strSQL
            Call UpdateDB_ST_NonVMSColumn(mconn, strSQL, newvalue)
            Process_OneSTEqt = True
       
    End Select
    
    Exit Function
ErrorHandler:
    'MsgBox "Process_OneSTEqt: " & Err.Description
    Resume Next
End Function

Public Function ChkMultUsers(userid As String) As Boolean
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    Dim userstr As String
    userstr = userid
    ChkMultUsers = False
    
    gtotal_users = 0
    guser_id1 = ""
    guser_id2 = ""
    guser_id3 = ""
    guser_id4 = ""
    guser_id5 = ""
    guser_id6 = ""
    guser_id7 = ""
    
    If userid = "" Then Exit Function
    If userid = "-1" Then Exit Function
    
    ChkMultUsers = True
    gintPos = InStr(userstr, "|")               'Check for user2 ID
    If gintPos <= 0 Then
        guser_id1 = userstr
        gtotal_users = 1
        Exit Function
    End If
    guser_id1 = Left(userstr, gintPos - 1)
    userstr = Mid(userstr, gintPos + 1)
    
    gintPos = InStr(userstr, "|")               'Check for user3 ID
    If gintPos <= 0 Then
        guser_id2 = userstr
        gtotal_users = 2
        Exit Function
    End If
    guser_id2 = Left(userstr, gintPos - 1)
    userstr = Mid(userstr, gintPos + 1)
    
    gintPos = InStr(userstr, "|")               'Check for user4 ID
    If gintPos <= 0 Then
        guser_id3 = userstr
        gtotal_users = 3
        Exit Function
    End If
    guser_id3 = Left(userstr, gintPos - 1)
    userstr = Mid(userstr, gintPos + 1)
    
    gintPos = InStr(userstr, "|")               'Check for user5 ID
    If gintPos <= 0 Then
        guser_id4 = userstr
        gtotal_users = 4
        Exit Function
    End If
    guser_id4 = Left(userstr, gintPos - 1)
    userstr = Mid(userstr, gintPos + 1)
    
    gintPos = InStr(userstr, "|")               'Check for user6 ID
    If gintPos <= 0 Then
        guser_id5 = userstr
        gtotal_users = 5
        Exit Function
    End If
    guser_id5 = Left(userstr, gintPos - 1)
    userstr = Mid(userstr, gintPos + 1)
        
    gintPos = InStr(userstr, "|")               'Check for user7 ID
    If gintPos <= 0 Then
        guser_id6 = userstr
        gtotal_users = 6
        Exit Function
    End If
    guser_id6 = Left(userstr, gintPos - 1)
    guser_id7 = Mid(userstr, gintPos + 1)
    gtotal_users = 7
    
    Exit Function
    
ErrorHandler:
    'MsgBox "Globals_ChkMultUsers: " & Err.Description
    Resume Next
End Function
Public Function PrintAllUsers() As String
On Error Resume Next
    PrintAllUsers = "No Zone Selection"
    Select Case gtotal_users
        Case 1:
            PrintAllUsers = guser_id1
        Case 2:
            PrintAllUsers = guser_id1 & "," & guser_id2
        Case 3:
            PrintAllUsers = guser_id1 & "," & guser_id2 & "," & guser_id3
        Case 4:
            PrintAllUsers = guser_id1 & "," & guser_id2 & "," & guser_id3 & "," & guser_id4
        Case 5:
            PrintAllUsers = guser_id1 & "," & guser_id2 & "," & guser_id3 & "," & guser_id4 & "," & guser_id5
        Case 6:
            PrintAllUsers = guser_id1 & "," & guser_id2 & "," & guser_id3 & "," & guser_id4 & "," & guser_id5 & "," & guser_id6
        Case 7:
            PrintAllUsers = guser_id1 & "," & guser_id2 & "," & guser_id3 & "," & guser_id4 & "," & guser_id5 & "," & guser_id6 & "," & guser_id7
    
    End Select
End Function
Public Function intepret_receivedmsg(strmsg As String, msgstatus As Boolean) As Boolean
On Error GoTo ErrHandler
    Dim pVbaApp As IVbaApplication
    Dim varMyArgs As Variant
    Dim iret As Long
    Dim mapp As IApplication
    Set mapp = Get_IwGisApp
    Set pVbaApp = Get_IwGisApp
        
    Dim strSQL As String
    Dim pFeatureLayer As IFeatureLayer, pFeatLayer As IFeatureLayer
    Dim pFeature As IFeature, pFeat As IFeature
    Dim strdir As String
    'If Not mapp Is Nothing Then
    '    MsgBox "Application Name=" & mapp.Caption
    'Else
    '    MsgBox "Application is Nothing"
    'End If
    Dim pMouseCursor As IMouseCursor
    Set pMouseCursor = New MouseCursor
    
    Dim gintPos As Integer
    Dim msgtype, msgsubtype, tstamp As String
    Dim msglen
       
    '------------------------------------------
    Dim keep_onemsg As String
    keep_onemsg = strmsg
    '-----------------------------------------
    'MsgBox "GIS WorkMode=" & gfallback_flag
    'MsgBox "onemsg=" & strmsg
    intepret_receivedmsg = False
    msglen = Val(Trim(Mid(strmsg, 17, 4)))
    'Debug.Print "msglen=" & msglen, "onemsg_len=" & (Len(strmsg) + 2)
    'MsgBox "msglen=" & msglen & "onemsg_len=" & (Len(strmsg) + 2)
    If msgstatus = False Then
        If msglen <> (Len(strmsg) + 2) Then
            intepret_receivedmsg = False
            'MsgBox "Received One Massage format is wrong."
            'Debug.Print "Received One Massage format is wrong."
            Exit Function
        End If
    End If
    'Debug.Print "Received One Massage format is right."
    'Check Parameters for different types
    Dim params As Integer
    params = CalculateParams(strmsg)
    'MsgBox "Received Params=" & params
    
    msgtype = Trim(Mid(strmsg, 1, 2))
    msgsubtype = Trim(Mid(strmsg, 22, 3))
    tstamp = Trim(Mid(strmsg, 4, 12))
    'Debug.Print "msgtype=" & msgtype, "msgsubtype=" & msgsubtype & "Time_stamp=" & tstamp
    'MsgBox "msgtype=" & msgtype & ",msgsubtype=" & msgsubtype & ",Time_stamp=" & tstamp
    'Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
    'Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "ReceivedData Intepret - " & "msgtype=" & msgtype, "msgsubtype=" & msgsubtype, "Time_stamp=" & tstamp
    'Close #1
    Dim eca As String
    Dim etp As String
    Dim eid As String
    
    'DoEvents
    
    If glogout_flag = True Then
        If msgtype <> "IN" And msgtype <> "OT" And msgtype <> "EX" And msgtype <> "UP" Then
            intepret_receivedmsg = True
            Exit Function
        End If
    End If
    Select Case msgtype
        Case "PG"
            intepret_receivedmsg = True
        Case "IN"
            Call ClearFshBuffer(gRefresh_cmds)
            
            Select Case msgsubtype
                Case "ZON"
                    glogout_flag = False
                    ShowWindow mapp.hwnd, SW_SHOW
                    Call GISWin_Reposition(mapp)            'Re-locate GIS window position at every Login
                    
                    Dim zone_id As String
                    'If params > 7 Then
                    'If params > 10 Then 'osh after adding 3 new zones
                    'If params > 11 Then 'osh after adding WSV zone
                    If params > 12 Then 'osh after adding SGT zone
                        intepret_receivedmsg = False
                        'MsgBox "Prameters Problem for IN!"
                        Exit Function
                    End If
                    intepret_receivedmsg = True
                    
                    gintPos = InStr(strmsg, "|")
                    If gintPos <= 0 Then            'For no login any zone
                        zone_id = -1
                    Else
                        strmsg = Mid(strmsg, gintPos + 1)
                        strmsg = Trim(strmsg)
                        'MsgBox "strmsg=" & strmsg
                        '-------------------------------------------
                        Dim zidflag As Boolean
                        zidflag = ChkMultUsers(strmsg)
                        'MsgBox "gtotal_users=" & gtotal_users
                        'zone_id = Find_MinZoneID()
                        '--------------------------------------------
                        Call OracleDB.Init_CoveredZones
                        '---------------------------------------------
                        zone_id = Check_MultZoneID
                    End If
'                    MsgBox "Log In zone_id=" & zone_id
                                        
                    strSQL = "ZONE_ID= '" + zone_id + "'"
                    Select Case zone_id
                        Case "-1"                           'For Multi Zones
                            varMyArgs = Array("MLT")
                            'varMyArgs = Array("1")
                            'MsgBox "start to call Mecro"
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_OverView", varMyArgs
                            'pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_Tunnel", Nothing
                        Case "0"
                            varMyArgs = Array("TUN")
                            'varMyArgs = Array("1")
                            'MsgBox "start to call Mecro"
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Tunnel", varMyArgs
                            'pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_Tunnel", Nothing
                        Case "1"
                            varMyArgs = Array("1")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                            'ZoomToOneObj mapp.Document, "openexp_overview", "zonet5", strsql, 1#, 1#
                        Case "2"
                            varMyArgs = Array("2")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                            'ZoomToOneObj mapp.Document, "openexp_overview", "zonet5", strsql, 1#, 1#
                        Case "3"
                            varMyArgs = Array("3")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                            'ZoomToOneObj mapp.Document, "openexp_overview", "zonet5", strsql, 1#, 1#
                        Case "4"
                            'Call gLogMsgHandler("Login Before")
                            varMyArgs = Array("4")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                            'ZoomToOneObj mapp.Document, "openexp_overview", "zonet5", strsql, 1#, 1#
                            'Call gLogMsgHandler("Login After")
                        Case "5"
                            varMyArgs = Array("5")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                            'ZoomToOneObj mapp.Document, "openexp_overview", "zonet5", strsql, 1#, 1#
                        
                        '*** osh 3 more zone
                        Case "6"
                            varMyArgs = Array("6")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                        Case "7"
                            varMyArgs = Array("7")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                        Case "8"
                            varMyArgs = Array("8")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_Zone", varMyArgs
                            
                        Case "9"    'osh   - used to be zone 6
                            varMyArgs = Array("FCT")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_FCTunnel", varMyArgs
                        
                        '*** osh add zone for WSV
                        Case "10"    'osh
                            varMyArgs = Array("WSV")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_WSVTunnel", varMyArgs
                        '*** osh add zone for SGT
                        Case "11"    'osh
                            varMyArgs = Array("SGT")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "LoginTo_SGTunnel", varMyArgs
                    End Select
                   
            End Select
        Case "OT"
            Call ClearFshBuffer(gRefresh_cmds)
            glogout_flag = True
            gexit_flag = False
            intepret_receivedmsg = True
            ShowWindow mapp.hwnd, SW_HIDE       'When CCM Logout GIS hide itselfn
        Case "EX"
            Call ClearFshBuffer(gRefresh_cmds)
            'Set grefreshctl = Nothing
            
            intepret_receivedmsg = True
            gexit_flag = True
            glogout_flag = False
            If grefshing_flag = False Then
'                varMyArgs = Array("EX")
'                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ForGisExit", varMyArgs
                Call Exit_IWGIS
            End If
            
        Case "IR"
            ClearSelection mapp.Document
            Select Case msgsubtype
                Dim ircat As String
                Dim irtype As String
                Dim spx As String
                Dim spy As String
                Dim epx As String
                Dim epy As String
                Dim cpx As String
                Dim cpy As String
                Dim opx As String
                Dim opy As String
                Dim npx As String
                Dim npy As String
                Dim spk As String
                Dim irid As String
                Dim oirx As String
                Dim oiry As String
                Dim oir_tx As String
                Dim oir_ty As String
                Dim tsx As String
                Dim tsy As String
                Dim pPoint As esriCore.IPoint
                Dim px As Double, py As Double
                
                Case "SAV"
                    If params <> 15 Then                 '9
                        intepret_receivedmsg = False
                        'MsgBox "IR type Prameters Problem!!"
                        Exit Function
                    End If
                    intepret_receivedmsg = True
                
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    ircat = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    irtype = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    spx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                                
                    gintPos = InStr(strmsg, "|")
                    spy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "spy=" & spy
                    
                    gintPos = InStr(strmsg, "|")
                    epx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "epx=" & epx
                    
                    gintPos = InStr(strmsg, "|")
                    epy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "epy=" & epy
                    
                    gintPos = InStr(strmsg, "|")
                    cpx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "cpx=" & cpx
                    
                    gintPos = InStr(strmsg, "|")
                    cpy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "cpy=" & cpy
                    
                    gintPos = InStr(strmsg, "|")
                    irid = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "irid=" & irid
                    
                    gintPos = InStr(strmsg, "|")
                    oirx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "orix=" & orix
                    gintPos = InStr(strmsg, "|")
                    oiry = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    tsx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "tsx=" & tsx
                    gintPos = InStr(strmsg, "|")
                    tsy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "tsy=" & tsy
                    gintPos = InStr(strmsg, "|")
                    oir_tx = Trim(Mid(strmsg, 1, gintPos - 1))
                    'MsgBox "oir_tx=" & oir_tx
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    oir_ty = Trim(strmsg)
                    'MsgBox "oir_ty=" & oir_ty
                    '---------First delete old IR Icon------------------------------------
                    If Not (oirx = "" Or IsEmpty(oirx)) Then
                        If Not (oiry = "" Or IsEmpty(oiry)) Then
                            px = CDbl(oirx)
                            py = CDbl(oiry)
                            'MsgBox "oirx=" & px & ",oiry=" & py
                            Set pPoint = New esriCore.Point
                            pPoint.PutCoords px, py
                            'IR_Display mapp.Document, pPoint, irtype, irid
                            IR_Display mapp.Document, pPoint, irid
                        End If
                    End If
                    If Not (oir_tx = "" Or IsEmpty(oir_tx) Or oir_tx = "0") Then
                        If Not (oir_ty = "" Or IsEmpty(oir_ty) Or oir_ty = "0") Then
                            px = CDbl(oir_tx)
                            py = CDbl(oir_ty)
                            'MsgBox "oir_tx=" & px & ",oir_ty=" & py
                            Set pPoint = New esriCore.Point
                            pPoint.PutCoords px, py
                            'IR_Display mapp.Document, pPoint, irtype, irid
                            TUN_IR_Display mapp.Document, pPoint, irid
                            FCTUN_IR_Display mapp.Document, pPoint, irid
                        End If
                    End If
                    '---------Then delete start point, end point, cend point-------------
                    'Call DeleteFeats(mapp.Document, spx, spy, epx, epy, cpx, cpy)
                    Call DeletePoints(mapp.Document, spx, spy, epx, epy, cpx, cpy)
                    '------------------Display New IR at Start Point in Open View----------------------
                    If Not (spx = "" Or IsEmpty(spx)) Then
                        If Not (spy = "" Or IsEmpty(spy)) Then
                            px = CDbl(spx)
                            py = CDbl(spy)
                            'MsgBox "px=" & px & "py" & py
                            Set pPoint = New esriCore.Point
                            pPoint.PutCoords px, py
                            'MsgBox "Save: " & pPoint.x & "," & pPoint.y
                            'IRCreation mapp.Document, pPoint, irtype, irid
                            'IR_Display mapp.Document, pPoint, irtype, irid
                            IR_Display mapp.Document, pPoint, irid
                        End If
                    End If
                     '------------------Display New IR at Start Point in Tunnel View----------------------
                    If Not (tsx = "" Or IsEmpty(tsx) Or tsx = "0") Then
                        If Not (tsy = "" Or IsEmpty(tsy) Or tsy = "0") Then
                            px = CDbl(tsx)
                            py = CDbl(tsy)
                            'MsgBox "tsx=" & px & "tsy=" & py
                            Set pPoint = New esriCore.Point
                            pPoint.PutCoords px, py
                            'MsgBox "Save: " & pPoint.x & "," & pPoint.y
                            'IRCreation mapp.Document, pPoint, irtype, irid
                            'IR_Display mapp.Document, pPoint, irtype, irid
                            TUN_IR_Display mapp.Document, pPoint, irid
                            FCTUN_IR_Display mapp.Document, pPoint, irid
                        End If
                    End If
                    
               Case "CAL"
                    If params <> 8 Then
                    intepret_receivedmsg = False
                    'MsgBox "IR type Prameters Problem!!"
                    Exit Function
                    End If
                    intepret_receivedmsg = True
                
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    ircat = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    irtype = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    spx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                                
                    gintPos = InStr(strmsg, "|")
                    spy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "spy=" & spy
                    
                    gintPos = InStr(strmsg, "|")
                    epx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "epx=" & epx
                    
                    gintPos = InStr(strmsg, "|")
                    epy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "epy=" & epy
                    
                    gintPos = InStr(strmsg, "|")
                    cpx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'Debug.Print "cpx=" & cpx
                    
                    cpy = Trim(strmsg)
                    'spk = Trim(strmsg)
                    
                    'Debug.Print "ircat=" & ircat & ",irtype=" & irtype & ",spx=" & spx & ",spy=" & spy
                         
                    'Call DeleteFeats(mapp.Document, spx, spy, epx, epy, cpx, cpy)
                    Call DeletePoints(mapp.Document, spx, spy, epx, epy, cpx, cpy)
                    
               Case "ACK"
                    If params <> 5 Then
                    intepret_receivedmsg = False
                    'MsgBox "IR type Prameters Problem!!"
                    Exit Function
                    End If
                    intepret_receivedmsg = True
                    'MsgBox "ACKmsg=" & strmsg
                    'MsgBox "After=" & gReceivedData
                    mapp.StatusBar.Message(0) = "Get ACK for IR point creation ......"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    irtype = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    opx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                                
                    gintPos = InStr(strmsg, "|")
                    opy = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "opx=" & opx & ",opy=" & opy
                    
                    gintPos = InStr(strmsg, "|")
                    npx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    npy = Trim(strmsg)
                    'MsgBox "npx1=" & npx & ",npy=" & npy
                    If irtype = "CRE" Or irtype = "STP" Or irtype = "ENP" Or irtype = "COP" Then           'to avoid invalid point
                        If opx = "0" And opy = "0" Then
                            'PointCreation mapp.Document, npx, npy, irtype
                            'MsgBox "x=" & npx & "y=" & npy
                            DoEvents
                            IR_TempDisp mapp.Document, npx, npy, irtype
                            DoEvents
                            'MsgBox "New Point"
                        ElseIf opx = "-1" And opy = "-1" Then
                            Dim str_ptype As String
                            Select Case irtype
                                Case "CRE"
                                    str_ptype = "Start Point"
                                Case "STP"
                                    str_ptype = "Start Point"
                                Case "ENP"
                                    str_ptype = "End Point"
                                Case "COP"
                                    str_ptype = "Congestion End Point"
                            End Select
                            MsgBox "Please Select " & str_ptype & " Data Entrance!"
                        Else
                            'Call DeleteFeats(mapp.Document, opx, opy)
                            'PointCreation mapp.Document, npx, npy, irtype
                            DoEvents
                            Call DeletePoints(mapp.Document, opx, opy)
                            IR_TempDisp mapp.Document, npx, npy, irtype
                            DoEvents
                        End If
                    End If
                    'MsgBox "npx=" & npx & ",npy=" & npy
                    mapp.StatusBar.Message(4) = "after IR pnt creation"
                    
               Case "POS"
                    If params <> 1 Then
                    intepret_receivedmsg = False
                    'MsgBox "IR type Prameters Problem!!"
                    Exit Function
                    End If
                    intepret_receivedmsg = True
                    Call WaitingFor_Refresh
                    
                    'pMouseCursor.SetCursor 2
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    irid = Trim(strmsg)
                    'MsgBox "irid=" & irid
                    varMyArgs = Array("IR")
                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_OpenView", varMyArgs
                    
                    strSQL = "IR_ID = '" + irid + "'"
                    ZoomToOneObj mapp.Document, "ir_display", "ir Events", strSQL, 1#, 1#, 2866 'Zoom to Level3 for IR
                    'PanToOneObj mapp.Document, "ir_display", "ir Events", strSQL, 2866
               Case "FSH"
                    If params <> 5 Then
                    intepret_receivedmsg = False
                    'MsgBox "IR type Prameters Problem!!"
                    Exit Function
                    End If
                    intepret_receivedmsg = True
                                
                    'pMouseCursor.SetCursor 2
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    irid = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "irid=" & irid
                    gintPos = InStr(strmsg, "|")
                    oirx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "orix=" & orix
                    gintPos = InStr(strmsg, "|")
                    oiry = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    'MsgBox "oriy=" & oriy
                    gintPos = InStr(strmsg, "|")
                    oir_tx = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    oir_ty = Trim(strmsg)
                    'MsgBox "ori_ty=" & ori_ty
                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "ir_display", "IR Events") Then
                        If Not (oirx = "" Or IsEmpty(oirx)) Then            'For open view
                            If Not (oiry = "" Or IsEmpty(oiry)) Then
                                px = CDbl(oirx)
                                py = CDbl(oiry)
                                'MsgBox "oirx=" & px & ",oiry=" & py
                                Set pPoint = New esriCore.Point
                                pPoint.PutCoords px, py
                                DoEvents
                                'IR_Refresh mapp.Document, pPoint, irid
                                IR_Refresh_All mapp.Document, pPoint, irid, "ir_display", "IR Events"
                            End If
                        End If
                        Exit Function
                    End If
                    '--------------For IR refresh in the CTE tunnel view---------------------
                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "TUN_IR Events") Then
                        If Not (oir_tx = "" Or IsEmpty(oir_tx) Or oir_tx = "0") Then
                            If Not (oir_ty = "" Or IsEmpty(oir_ty) Or oir_ty = "0") Then
                                px = CDbl(oir_tx)
                                py = CDbl(oir_ty)
                                'MsgBox "oirx=" & px & ",oiry=" & py
                                Set pPoint = New esriCore.Point
                                pPoint.PutCoords px, py
                                DoEvents
                                'TUN_IR_Refresh mapp.Document, pPoint, irid
                                IR_Refresh_All mapp.Document, pPoint, irid, "lus", "TUN_IR Events"
                            End If
                        End If
                        Exit Function
                    End If
                    '--------------For IR refresh in the FCT tunnel view---------------------
                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_view", "FCTUN_IR Events") Then
                        If Not (oir_tx = "" Or IsEmpty(oir_tx) Or oir_tx = "0") Then
                            If Not (oir_ty = "" Or IsEmpty(oir_ty) Or oir_ty = "0") Then
                                px = CDbl(oir_tx)
                                py = CDbl(oir_ty)
                                'MsgBox "oirx=" & px & ",oiry=" & py
                                Set pPoint = New esriCore.Point
                                pPoint.PutCoords px, py
                                DoEvents
                                'TUN_IR_Refresh_FCT mapp.Document, pPoint, irid
                                IR_Refresh_All mapp.Document, pPoint, irid, "fct_tunnel_view", "FCTUN_IR Events"
                            End If
                        End If
                        Exit Function
                    End If
            End Select
        Case "EQ", "TE" 'Equipment or Technical alarm
            If params <> 3 Then
                intepret_receivedmsg = False
                Exit Function
            End If
            intepret_receivedmsg = True
            Select Case msgsubtype
                Case "POS"
                    'pMouseCursor.SetCursor 2
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    eca = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    eid = Trim(strmsg)
                    'MsgBox "eca=" & eca & "etp=" & etp & ",eid=" & eid
                    Call WaitingFor_Refresh
                    
                    Select Case eca
                        Case "CAM"
                            strSQL = "EQT_ID = '" + eid + "'"
                            Dim EWayCode As Long
                            
                            Select Case etp
                                Case "DET", "VTR", "DTT"
                                    EWayCode = Check_CAMLoc("GIS_FELS_TRAFFIC_ATTR", strSQL)
                                    'MsgBox "ewcode=" & ewaycode
                                    If EWayCode = 0 Then
                                        varMyArgs = Array("DCM")
                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TUNCAM", varMyArgs
                                        'ZoomToOneObj mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", strSQL, 1#, 1#
                                        Set pFeature = Nothing
                                        SelectOneObj mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", strSQL, True, pFeatureLayer, pFeature
                                        If pFeature Is Nothing Then
                                            MsgBox "There is no Equipment: id=" & eid
                                        End If
                                    ElseIf EWayCode <> -1 Then          'For open expressway Cameras
                                        varMyArgs = Array("DCM")
                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_DCAM", varMyArgs
                                        ZoomToOneObj mapp.Document, "detection_camera", "GIS_FELS_TRAFFIC_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    End If
                                Case "PTZ", "PSC"
                                    EWayCode = Check_CAMLoc("GIS_PTZ_ATTR", strSQL)
                                    'MsgBox "ewcode=" & ewaycode
                                    If EWayCode = 0 Then
                                        varMyArgs = Array("SCM")
                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TUNCAM", varMyArgs
                                        'ZoomToOneObj mapp.Document, "lus", "GIS_TUN_PTZ_ATTR", strSQL, 1#, 1#
                                        Set pFeature = Nothing
                                        SelectOneObj mapp.Document, "lus", "GIS_TUN_PTZ_ATTR", strSQL, True, pFeatureLayer, pFeature
                                        If pFeature Is Nothing Then
                                            MsgBox "There is no Equipment: id=" & eid
                                        End If
                                    ElseIf EWayCode <> -1 Then
                                        varMyArgs = Array("SCM")
                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_SCAM", varMyArgs
                                        ZoomToOneObj mapp.Document, "surveillance_camera", "GIS_PTZ_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    End If
                                Case "JCM"
                                    varMyArgs = Array("JCM")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_JCAM", varMyArgs
                                    strSQL = "CAMERA_ID= '" & eid & "'"
                                    'strSQL = "CAMERA_ID= 'JE_CAM_" & Mid(eid, 8) & "'"
                                    'MsgBox strSQL
                                    ZoomToOneObj1 mapp.Document, "jeye_camera", "GIS_JE_PTZ_ATTR", strSQL, 1#, 1#
                                    'ZoomToScale mapp.Document, 8000
                                '----------------KPE Camera-----------------------------
                                Case "AIDC"
                                    varMyArgs = Array("AIDC")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_AIDC", varMyArgs
                                    strSQL = "EQT_ID= '" & eid & "'"
                                    ZoomToOneObj1 mapp.Document, "kpe_open_aidc", "GIS_KPE_OPEN_AIDC", strSQL, 1#, 1#
                                    
                                Case "CCTC"
                                    varMyArgs = Array("CCTC")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_CCTC", varMyArgs
                                    strSQL = "EQT_ID= '" & eid & "'"
                                    ZoomToOneObj1 mapp.Document, "kpe_open_cctc", "GIS_KPE_OPEN_CCTC", strSQL, 1#, 1#
                                '--------------------FCT Cameras-------------------------------------------
                                Case "FCTDET"   'osh - this will not be called since there's no selection of DET in CCM??
                                    varMyArgs = Array("FCTDET")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_DCAM", varMyArgs
                                    strSQL = "EQT_ID= '" & eid & "'"
                                    ZoomToOneObj mapp.Document, "detection_camera", "GIS_ST_FCT_CAMERA", strSQL, 1#, 1#
                                        
                                Case "FCTPTZ"
                                    varMyArgs = Array("FCTPTZ")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_SCAM", varMyArgs
                                    strSQL = "EQT_ID= '" & eid & "'"
                                    ZoomToOneObj mapp.Document, "surveillance_camera", "GIS_ST_FCT_PTZ", strSQL, 1#, 1#
                                '--------------------WSV Cameras added by osh------------------------------------------
'                                Case "WSVPTZ"  'only add surv since det is not available frm CCM eqt list
'                                    varMyArgs = Array("WSVPTZ")
'                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_SCAM", varMyArgs
'                                    strSQL = "EQT_ID= '" & eid & "'"
'                                    ZoomToOneObj mapp.Document, "surveillance_camera", "GIS_ST_WSV_PTZ", strSQL, 1#, 1#
                                    
                                '**** osh EA DCAM and SURV
                                Case "EADCAM"
                                    varMyArgs = Array("EADCAM")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_DCAM", varMyArgs
                                    strSQL = "EQT_ID= '" & eid & "'"
                                    ZoomToOneObj mapp.Document, "detection_camera", "GIS_EA_DCAM", strSQL, 1#, 1#
                                Case "EASURV"
                                    varMyArgs = Array("EASURV")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_SCAM", varMyArgs
                                    strSQL = "EQT_ID= '" & eid & "'"
                                    ZoomToOneObj mapp.Document, "surveillance_camera", "GIS_EA_SURV", strSQL, 1#, 1#
                                '****
                            End Select
                        Case "SOS"
                            Select Case etp
                                Case "FCTETS"
                                    varMyArgs = Array("FCTETS")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                    Set pFeature = Nothing
                                    strSQL = "EQT_ID= '" + eid + "'"
                                    SelectOneObj mapp.Document, "fct_tunnel_sos", "GIS_ST_FCTUN_PHONE", strSQL, True, pFeatureLayer, pFeature
                                    If pFeature Is Nothing Then
                                        MsgBox "There is no Equipment: id=" & eid
                                    End If
                                                                '-------Added for TT172-----------
                                                                Case "SOS"
                                                                        varMyArgs = Array("SOS")
                                                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TunSOS", varMyArgs
                                                                        strSQL = "EQT_ID= '" + eid + "'"
                                                                        Set pFeature = Nothing
                                                                        SelectOneObj mapp.Document, "lus", "GIS_TUN_SOS_ATTR_OPE", strSQL, True, pFeatureLayer, pFeature
                                                                        If pFeature Is Nothing Then
                                                                                MsgBox "There is no Equipment: id=" & eid
                                                                        End If
                                                                Case "ESP"
                                                                        varMyArgs = Array("ESP")
                                                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TunSOS", varMyArgs
                                                                        strSQL = "EQT_ID= '" + eid + "'"
                                                                        Set pFeature = Nothing
                                                                        SelectOneObj mapp.Document, "lus", "GIS_TUN_ESP_ATTR_OPE", strSQL, True, pFeatureLayer, pFeature
                                                                        If pFeature Is Nothing Then
                                                                                MsgBox "There is no Equipment: id=" & eid
                                                                        End If
                            End Select
                        Case "VMS"
                           Select Case etp
                              Case "VMS", "TTD", "ASI", "TED", "TMD", "TIP", "TEP", "TTP", "TSP", "TIC"
                                strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID= '" + eid + "'"
                                'MsgBox strSQL
                                varMyArgs = Array("VMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VMS", varMyArgs
                                Select Case etp
                                    'Case "TID"
                                    Case "VMS"
                                        'MsgBox "Start To zoom to TID"
                                        strSQL = "EQT_ID= '" + eid + "'"
                                        ZoomToOneObj mapp.Document, "vms", "GIS_VMS_TID_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    Case "TTD"
                                        ZoomToOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    'Case "TSD"
                                    Case "ASI"
                                        ZoomToOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    Case "TED"
                                        ZoomToOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    Case "TMD"
                                        ZoomToOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL, 1#, 1#
                                        'ZoomToScale mapp.Document, 8000
                                    Case "TIP", "TEP", "TTP", "TSP", "TIC"
                                        ZoomToOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL, 1#, 1#
                                End Select
                            Case "AVMS", "EVMS", "TVMS", "TLED", "VSL", "TID"
                                strSQL = "EQT_ID= '" + eid + "'"
                                'MsgBox strSQL
                                varMyArgs = Array("KPEVMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_KPEVMS", varMyArgs
                                Select Case etp
                                    Case "AVMS"
                                        ZoomToOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_AVMS", strSQL, 1#, 1#
                                    Case "EVMS"
                                        ZoomToOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_EVMS", strSQL, 1#, 1#
                                    Case "TVMS"
                                        ZoomToOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TVMS", strSQL, 1#, 1#
                                    Case "TLED"
                                        ZoomToOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TLED", strSQL, 1#, 1#
                                    Case "VSL"
                                        ZoomToOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_VSL", strSQL, 1#, 1#
                                    Case "TID"
                                        ZoomToOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TID", strSQL, 1#, 1#
                                End Select
                                
                              Case "BARRIER", "TFS" 'KPE
                                strSQL = "EQT_ID= '" + eid + "'"
                                'MsgBox strSQL
                                varMyArgs = Array("BARRIER")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_BARRIER", varMyArgs
                                If etp = "BARRIER" Then
                                    ZoomToOneObj mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_BARRIER", strSQL, 1#, 1#
                                ElseIf etp = "TFS" Then
                                    ZoomToOneObj mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_TFS", strSQL, 1#, 1#
                                End If

                                'shouldn't need these...
'                              Case "BARR", "TFSM"   'MCE
'                                strSQL = "EQT_ID= '" + eid + "'"
'                                'MsgBox strSQL
'                                varMyArgs = Array("BARR")
'                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_BARRIER", varMyArgs
'                                If etp = "BARR" Then
'                                    ZoomToOneObj mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER", strSQL, 1#, 1#
'                                ElseIf etp = "TFSM" Then
'                                    ZoomToOneObj mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_TFS", strSQL, 1#, 1#
'                                End If
                              '------------------For FCT VMS---------------------------------------
                              Case "FCTTMD", "FCTAVMS"
                                varMyArgs = Array("VMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VMS", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "vms", "GIS_ST_FCT_BSVMS", strSQL, 1#, 1#
                              Case "FCTNES", "FCTNLTS"
                                varMyArgs = Array("VMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VMS", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "vms", "GIS_ST_FCT_NLTNES", strSQL, 1#, 1#
                            '------------------For WSV VMS - added by osh---------------------------------------
                            Case "WSVEVMS", "WSVAVMS"
                                varMyArgs = Array("VMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VMS", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "vms", "GIS_ST_WSV_VMS", strSQL, 1#, 1#
                            Case "WSVTS"
                                varMyArgs = Array("VMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VMS", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "vms", "GIS_ST_WSV_TS", strSQL, 1#, 1#
                            '-----------------For ERS-------------------------------------------------
                            Case "ERS"
                                varMyArgs = Array("VMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VMS", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "vms", "GIS_ERS_ATTR", strSQL, 1#, 1#
                                                          
                           End Select
                           
                    '*** osh EA VMS -- eca
                    Case "EAVMS"
                        Select Case etp
                            Case "RVMS", "CVMS" 'EA VMS
                                varMyArgs = Array("EAVMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_EAVMS", varMyArgs
                                
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "ea_vms", "GIS_EA_VMS", strSQL, 1#, 1#
                                
                            Case "VMS1", "VMS2" 'PGS VMS
                                varMyArgs = Array("PGSVMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_PGSVMS", varMyArgs
                                
                                strSQL = "EQT_ID= '" + eid + "'"
                                ZoomToOneObj mapp.Document, "pgs_vms", "GIS_PGS_VMS", strSQL, 1#, 1#
                        End Select
                    '***
                    
                     Case "GLIDE"
                        Select Case etp
                            Case "JUN"
                                pMouseCursor.SetCursor 2
                                mapp.StatusBar.Message(0) = "Locating GLIDE Junction ......"
                                
                                varMyArgs = Array("JUN")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_JUN", varMyArgs
                                
                                strSQL = "SITE_ID= " & CLng(eid)
                                ZoomToOneObj mapp.Document, "junctions", "GIS_GLIDE_SITE", strSQL, 1#, 1#
                                
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "Enable_Static", varMyArgs
                                'ZoomToScale mapp.Document, 8000
                                
                        End Select
                     Case "EMAS"
                        Select Case etp
                            Case "MAT", "FLS"
                                varMyArgs = Array("EMAS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_EMAS_HEALTH", varMyArgs
                                strSQL = "CONN_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_CONN", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "PCC" '---Added fot TT172---
                                varMyArgs = Array("EMAS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_EMAS_HEALTH", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "emas_network_status", "GIS_PMCS_PCC", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                         End Select
                    Case "LUS"
                        Select Case etp
                            Case "LUS"
                                varMyArgs = Array("LUS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_LUS", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "lus", "GIS_TUN_LUS_ATTR", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "KPELUS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                Dim viewflag As Boolean
                                viewflag = Check_InKPETUN_View1("GIS_KPE_LUS", strSQL)
                                If viewflag Then
                                    varMyArgs = Array("1")
                                Else
                                    varMyArgs = Array("2")
                                End If
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_KPELUS", varMyArgs
                                
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "kpe_tun_lus", "GIS_KPE_LUS", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTLUS"
                                varMyArgs = Array("FCTLUS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_tunnel_lus", "GIS_ST_FCTUN_LUS", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVLUS"   'added by osh
                                varMyArgs = Array("WSVLUS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "wsv_tunnel_lus", "GIS_ST_WSVTUN_LUS", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                        End Select
                    Case "PMCS"
                        Select Case etp
                            '---for FCT Tunnel-------------------
                            Case "FCTJFN"
                                varMyArgs = Array("VENT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_tunnel_ventilation", "GIS_ST_FCPMCS_VENT_FAN", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTAMS", "FCTTLS"
                                varMyArgs = Array("LIGHT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "FCTAMS" Then
                                    strSQL = gisdbpath & "GIS_ST_PMCS_AMS.EQT_ID= '" + eid + "'"
                                    SelectOneObj mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_AMS_GROUP", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "FCTTLS" Then
                                    SelectOneObj mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_LIGHT", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTBEA", "FCTRBBI"
                                varMyArgs = Array("COMMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "FCTBEA" Then
                                    SelectOneObj mapp.Document, "fct_tunnel_comms", "GIS_ST_FCTUN_COMM", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "FCTRBBI" Then
                                    SelectOneObj mapp.Document, "fct_tunnel_comms", "GIS_ST_FCTUN_RBBI", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTNDOR"
                                varMyArgs = Array("SECURITY")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_tunnel_security", "GIS_ST_FCPMCS_SECURITY_DOOR", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTFAS", "FCTFAST"
                                varMyArgs = Array("FIRE")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_tunnel_fire", "GIS_ST_FCPMCS_FIRE_AREA", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTUPS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If Check_FCT_EQTID(eid) = "1" Then
                                    varMyArgs = Array("FCTPOWER")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCITSCView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_UPS", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    varMyArgs = Array("FCTPOWER")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPowerView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_UPS", strSQL, True, pFeatureLayer, pFeature
                                End If
                            Case "FCTSBD"
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If Check_FCT_EQTID(eid) = "1" Then
                                    varMyArgs = Array("FCTPOWER")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCITSCView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    varMyArgs = Array("FCTPOWER")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPowerView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_STATE", strSQL, True, pFeatureLayer, pFeature
                                End If
                                
                            Case "FCTGEN", "FCTUPS", "FCTCB", "FCTDIPR", "FCTISO", "FCTSBD", "FCTMSD", "FCTEMSB"
                                varMyArgs = Array("FCTPOWER")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPowerView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "FCTCB" Or etp = "FCTGEN" Or etp = "FCTISO" Then
                                    SelectOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_STATE", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "FCTDIPR" Or etp = "FCTEMSB" Or etp = "FCTMSB" Then
                                    SelectOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_OTHERS", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            '---for WSV Tunnel -  added by osh -------------------
                            Case "WSVJFN", "WSVJFNG", "WSVLSC"
                                varMyArgs = Array("VENT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVMeasureView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "WSVJFNG" Then
                                    SelectOneObj mapp.Document, "wsv_tunnel_measure", "GIS_ST_WSVPMCS_VENT_FAN_GROUP", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "WSVLSC" Then
                                    SelectOneObj mapp.Document, "wsv_tunnel_measure", "GIS_ST_WSVPMCS_VENT_FAN_LSC", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    SelectOneObj mapp.Document, "wsv_tunnel_measure", "GIS_ST_WSVPMCS_VENT_FAN", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVTLC"
                                varMyArgs = Array("LIGHT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVMeasureView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing

                                SelectOneObj mapp.Document, "wsv_tunnel_measure", "GIS_ST_WSVPMCS_LIGHT_CONTROL", strSQL, True, pFeatureLayer, pFeature

                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVBEA", "WSVRBIW"
                                varMyArgs = Array("COMMS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "WSVBEA" Then
                                    SelectOneObj mapp.Document, "wsv_tunnel_comms", "GIS_ST_WSVTUN_COMM", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "WSVRBIW" Then
                                    SelectOneObj mapp.Document, "wsv_tunnel_comms", "GIS_ST_WSVTUN_RBBI", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVFEDR", "WSVITDR", "WSVELDR"
                                varMyArgs = Array("SECU")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVTunView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                
                                SelectOneObj mapp.Document, "wsv_tunnel_security", "GIS_ST_WSVPMCS_SECURITY_DOOR", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                             Case "WSVDSV"    'Deluge Valve in Tun
                                varMyArgs = Array("DELUGE")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVTUNView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "wsv_tunnel_fire", "GIS_ST_WSVPMCS_DELUGE", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVWWFL"    'Drainage
                                varMyArgs = Array("ELEC")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVDRAINAGEView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "wsv_pmcs_drainage", "GIS_ST_PMCS_DRAINAGE_PITNCTRL", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVDCT"    'Deluge Counter Timer in FPS
                                varMyArgs = Array("FPS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVFPSView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "wsv_pmcs_fire_protection", "GIS_ST_PMCS_DELUGE_DCT", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVCB"    'Generator is in FB L1 "WSVGEN",
                                varMyArgs = Array("ELEC")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVELECView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "wsv_pmcs_electrical", "GIS_ST_PMCS_POWER_EQUIP", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            '---for FCT Plant Room-------------------
                            Case "FCTDOR"
                                varMyArgs = Array("FCTPLANT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_DOOR", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTIAS"
                                varMyArgs = Array("FCTPLANT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_IAS", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTFOP"
                                varMyArgs = Array("FCTPLANT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_PUMP", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTACM"
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If Check_FCT_EQTID(eid) = "1" Then
                                    varMyArgs = Array("FCTITSC")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCITSCView", varMyArgs
                                    'MsgBox strSQL
                                    SelectOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_FANS", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    varMyArgs = Array("FCTPLANT")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_AIRCON", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTACME"
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If Check_FCT_EQTID(eid) = "1" Then
                                    varMyArgs = Array("FCTITSC")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCITSCView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    varMyArgs = Array("FCTPLANT")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_AIRCON", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTMVF", "FCTFAF"
                                varMyArgs = Array("FCTPLANT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHERFAN", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTACP", "FCTFCP", "FCTFMR", "FCTFOT", "FCTMAP", _
                                "FCTMRK", "FCTOMR", "FCTPLC", "FCTRCK", "FCTTMP", "FCTTRP", "FCTWDT"
                                
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If Check_FCT_EQTID(eid) = "1" Then
                                    varMyArgs = Array("FCTITSC")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCITSCView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_OTHEREQT", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    varMyArgs = Array("FCTPLANT")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCPlantView", varMyArgs
                                    SelectOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHEREQT", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "FCTWKS", "FCTVRS", "FCTVAR", "FCTPRN", "FCTDEVS", "FCTSMS", "FCTFAX", "FCTITPM", "FCTPABX", _
                                "FCTMGW", "FCTPRTS", "FCTCIS", "FCTMPX", "FCTDVR", "FCTFELS", "FCTFDC", "FCTIBMS", "FCTAIDC"
                                
                                strSQL = "SYS_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                varMyArgs = Array("FCTHEALTH")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTHealthView", varMyArgs
                                SelectOneObj mapp.Document, "fct_health_status", "GIS_ST_FCTHEALTH_NODE", strSQL, True, pFeatureLayer, pFeature
                                
                            '---for WSV Plant Room - added by osh-------------------
                            Case "WSVACM", "WSVFAF", "WSVMVF"
                                Dim strLayerName As String
                                If etp = "WSVACM" Then
                                    strLayerName = "GIS_ST_PLANT_AIRCON"
                                'ElseIf etp = "WSVFAF" Then
                                Else    'FAF and MVF
                                    strLayerName = "GIS_ST_PLANT_FANS"
                                End If
                                
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                Dim strLvl As String
                                strLvl = Check_WSV_EQT_LOC("GIS_ST_PLANT_FANS", strSQL)
                                If strLvl = "1" Then
                                    varMyArgs = Array("WSVFBL1")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVPlantroomView", varMyArgs
                                    'MsgBox strSQL
                                    SelectOneObj mapp.Document, "wsv_plantroom_level1", strLayerName, strSQL, True, pFeatureLayer, pFeature
                                ElseIf strLvl = "2" Then
                                    varMyArgs = Array("WSVFBL2")
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVPlantroomView", varMyArgs
                                    SelectOneObj mapp.Document, "wsv_plantroom_level2", strLayerName, strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Or strLvl = "-1" Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "WSVGEN", "WSVFOP", "WSVDOR", "WSVIASC", "WSVDRTM"   'in FB L1
                                varMyArgs = Array("WSVFBL1")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WSVPlantroomView", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "WSVGEN" Then
                                    SelectOneObj mapp.Document, "wsv_plantroom_level1", "GIS_ST_PLANT_OTHEREQT", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "WSVFOP" Then
                                    SelectOneObj mapp.Document, "wsv_plantroom_level1", "GIS_ST_PLANT_PUMP", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "WSVDOR" Then
                                    SelectOneObj mapp.Document, "wsv_plantroom_level1", "GIS_ST_PLANT_DOOR", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "WSVIASC" Then
                                    SelectOneObj mapp.Document, "wsv_plantroom_level1", "GIS_ST_PLANT_IAS", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "WSVDRTM" Then
                                    SelectOneObj mapp.Document, "wsv_plantroom_level1", "GIS_ST_PLANT_DRTM", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                                                        Case "FCT" '------------For TT172----------------
                                                                varMyArgs = Array("FCT")
                                                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TunFCT", varMyArgs
                                                                strSQL = gisdbpath & "GIS_PMCS_FCT_MARK.EQT_ID= '" + eid + "'"
                                                                Set pFeature = Nothing
                                                                SelectOneObj mapp.Document, "lus", "GIS_PMCS_FCT_MARK", strSQL, True, pFeatureLayer, pFeature
                                                                If pFeature Is Nothing Then
                                                                        MsgBox "There is no Equipment: id=" & eid
                                                                End If
                                                        Case "TIO" '------------For TT172----------------
                                                                varMyArgs = Array("TIO")
                                                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TunTIO", varMyArgs
                                                                strSQL = "EQT_ID= '" + eid + "'"
                                                                Set pFeature = Nothing
                                                                SelectOneObj mapp.Document, "lus", "GIS_PMCS_TIO", strSQL, True, pFeatureLayer, pFeature
                                                                If pFeature Is Nothing Then
                                                                        MsgBox "There is no Equipment: id=" & eid
                                                                End If
                                                        Case "LA2" '------------For TT172----------------
                                                                Dim la2pos As String
                                                                la2pos = Left(Right(eid, 3), 2)
                                                                Set pFeature = Nothing
                                                                If la2pos = "F1" Or la2pos = "F2" Or la2pos = "F3" Or la2pos = "F4" Or la2pos = "CB" Then
                                                                        la2pos = Right(la2pos, 1)
                                                                        If la2pos = "B" Then
                                                                                la2pos = "5"
                                                                        End If
                                                                        varMyArgs = Array(la2pos)
                                                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_NMS", varMyArgs
                                                                        strSQL = "EQT_ID_N= '" + eid + "'"
                                                                        Select Case la2pos
                                                                                Case "1"
                                                                                        SelectOneObj mapp.Document, "nms", "GIS_NMS_FB1_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                                Case "2"
                                                                                        SelectOneObj mapp.Document, "nms", "GIS_NMS_FB2_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                                Case "3"
                                                                                        SelectOneObj mapp.Document, "nms", "GIS_NMS_FB3_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                                Case "4"
                                                                                        SelectOneObj mapp.Document, "nms", "GIS_NMS_FB4_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                                Case "5"
                                                                                        SelectOneObj mapp.Document, "nms", "GIS_NMS_ITSC_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                        End Select
                                                                Else
                                                                        varMyArgs = Array("LA2")
                                                                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TunLA2", varMyArgs
                                                                        strSQL = "EQT_ID_N= '" + eid + "'"
                                                                        SelectOneObj mapp.Document, "lus", "GIS_NMS_LA2", strSQL, True, pFeatureLayer, pFeature
                                                                End If
                                                                If pFeature Is Nothing Then
                                                                        MsgBox "There is no Equipment: id=" & eid
                                                                End If
                                                        Case "LA3", "LSC" '---Added for TT172---
                                                                Set pFeature = Nothing
                                                                varMyArgs = Array("6")
                                                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_NMS", varMyArgs
                                                                strSQL = "EQT_ID_N= '" + eid + "' OR EQT_ID_P= '" + eid + "'"
                                                                SelectOneObj mapp.Document, "nms", "GIS_NMS_RING_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                If pFeature Is Nothing Then
                                                                        MsgBox "There is no Equipment: id=" & eid
                                                                End If
                                                        Case "NAV", "NES", "NEW", "NWS", "CUP", "PAV", "PET", "PEW", "PNW", "BIO", "NIO" '---Added for TT172---
                                                                Dim eqtpos As String
                                                                If etp = "BIO" Or etp = "NIO" Or etp = "CUP" Then
                                                                        eqtpos = Left(Right(eid, 2), 1)
                                                                ElseIf eid = "axpnw_nms02" Or eid = "nmnws_nms02" Or eid = "axpet_ets03" Or eid = "nmnes_ets03" Or eid = "axpet_ets04" Or eid = "nmnes_ets04" Then
                                                                        eqtpos = "2"
                                                                Else
                                                                        eqtpos = "5"
                                                                End If
                                                                Set pFeature = Nothing
                                                                varMyArgs = Array(eqtpos)
                                                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_NMS", varMyArgs
                                                                strSQL = "EQT_ID_N= '" + eid + "' OR EQT_ID_P= '" + eid + "'"
                                                                Select Case eqtpos
                                                                        Case "1"
                                                                                SelectOneObj mapp.Document, "nms", "GIS_NMS_FB1_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                        Case "2"
                                                                                SelectOneObj mapp.Document, "nms", "GIS_NMS_FB2_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                        Case "3"
                                                                                SelectOneObj mapp.Document, "nms", "GIS_NMS_FB3_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                        Case "4"
                                                                                SelectOneObj mapp.Document, "nms", "GIS_NMS_FB4_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                        Case "5"
                                                                                SelectOneObj mapp.Document, "nms", "GIS_NMS_ITSC_EQT", strSQL, True, pFeatureLayer, pFeature
                                                                End Select
                                                                If pFeature Is Nothing Then
                                                                        MsgBox "There is no Equipment: id=" & eid
                                                                End If
                                                '------------For CTE Tunnel Ventilation-------------------------------------
                            Case "JFA", "TSF"
                                varMyArgs = Array("VENT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_VENT", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "JFA" Then
                                    SelectOneObj mapp.Document, "ventilation_fan", "GIS_PMCS_VENT_FAN_OVERVIEW", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    SelectOneObj mapp.Document, "ventilation_fan", "GIS_PMCS_VENT_SECTION", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            Case "VIS", "ANE", "COT", "COE"            'For Vent AirQuality
                                varMyArgs = Array("AIRQUALITY")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_AirQuality", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                SelectOneObj mapp.Document, "ventilation_quality", "GIS_PMCS_VENT_AIRQUALITY", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            'For Tunnel Air Condition
                            Case "AIR", "RTP"
                                varMyArgs = Array("AIR")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_AIR", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "AIR" Then
                                    SelectOneObj mapp.Document, "aircon", "GIS_PMCS_AIRCON_FAN", strSQL, True, pFeatureLayer, pFeature
                                Else
                                    SelectOneObj mapp.Document, "aircon", "GIS_PMCS_AIRCON_TEMP", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            'For Tunnel Lighting
                            Case "PHO", "BSW", "LLN", "LLS", "LSW", "BLG"
                                varMyArgs = Array("LIGHT")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_LIGHT", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                If etp = "PHO" Then
                                    SelectOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_CONTROL", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "BSW" Then
                                    SelectOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHING", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "BLG" Then
                                    SelectOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHUNIT", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "LSW" Then
                                    'SelectOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEDIMLVL", strSQL, True, pFeatureLayer, pFeature
                                    strSQL = "DIM_EQT_ID= '" + eid + "'"
                                    SelectOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR", strSQL, True, pFeatureLayer, pFeature
                                ElseIf etp = "LLN" Or etp = "LLS" Then
                                    SelectOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR", strSQL, True, pFeatureLayer, pFeature
                                End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            'For Tunnel Drainage, Added GSM for TT172
                            Case "TMP", "TMS", "DWP", "DWS", "CLP", "CLS", "GSM"
                                Dim sumpno As String
                                sumpno = Left(Right(eid, 2), 1)
                                If etp = "GSM" Then
                                    sumpno = Right(eid, 1)
                                End If
                                varMyArgs = Array("DRAINAGE", sumpno)
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_DRAINAGE", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                'MsgBox "strSQL: " & strSQL
                                Set pFeature = Nothing
                                Select Case sumpno
                                    Case "1"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            SelectOneObj1 mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_SUMPBAR_1", strSQL, True, pFeatureLayer, pFeature
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            SelectOneObj mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_PUMP_1", strSQL, True, pFeatureLayer, pFeature
                                                                                ElseIf etp = "GSM" Then
                                                                                        SelectOneObj mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_GSM_1", strSQL, True, pFeatureLayer, pFeature
                                        End If
                                    Case "2"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            SelectOneObj1 mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_SUMPBAR_2", strSQL, True, pFeatureLayer, pFeature
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            SelectOneObj mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_PUMP_2", strSQL, True, pFeatureLayer, pFeature
                                                                                ElseIf etp = "GSM" Then
                                                                                        SelectOneObj mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_GSM_2", strSQL, True, pFeatureLayer, pFeature
                                        End If
                                    Case "3"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            SelectOneObj1 mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_SUMPBAR_3", strSQL, True, pFeatureLayer, pFeature
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            SelectOneObj mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_PUMP_3", strSQL, True, pFeatureLayer, pFeature
                                                                                ElseIf etp = "GSM" Then
                                                                                        SelectOneObj mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_GSM_3", strSQL, True, pFeatureLayer, pFeature
                                        End If
                                    Case "4"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            SelectOneObj1 mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_SUMPBAR_4", strSQL, True, pFeatureLayer, pFeature
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            SelectOneObj mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_PUMP_4", strSQL, True, pFeatureLayer, pFeature
                                                                                ElseIf etp = "GSM" Then
                                                                                        SelectOneObj mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_GSM_4", strSQL, True, pFeatureLayer, pFeature
                                        End If
                                    Case "5"
                                        If etp = "CLS" Then
                                            strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            SelectOneObj1 mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_SUMPBAR_5", strSQL, True, pFeatureLayer, pFeature
                                        ElseIf etp = "CLP" Then
                                            SelectOneObj mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_PUMP_5", strSQL, True, pFeatureLayer, pFeature
                                        End If
                                End Select
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            'For Tunnel Fire, Added map, sap for TT172
                            Case "VDO", "PDO", "PFA", "NFA", "FIR", "BRE", "STA", "MAP", "SAP", "MAPN"
                                varMyArgs = Array("FIRE")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FIRE", varMyArgs
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                Select Case etp
                                    Case "VDO"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (VDO)", strSQL, True, pFeatureLayer, pFeature
                                    Case "PDO"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (PDO)", strSQL, True, pFeatureLayer, pFeature
                                    Case "PFA"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_STAIRCASE_FAN (PFA)", strSQL, True, pFeatureLayer, pFeature
                                    Case "NFA"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_STAIRCASE_FAN (NFA)", strSQL, True, pFeatureLayer, pFeature
                                    Case "FIR"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_AREA", strSQL, True, pFeatureLayer, pFeature
                                    Case "BRE"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (BRE)", strSQL, True, pFeatureLayer, pFeature
                                     Case "STA"
                                        SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (STA)", strSQL, True, pFeatureLayer, pFeature
                                                                        Case "MAP", "SAP", "MAPN"
                                                                                SelectOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_PANEL_OPE", strSQL, True, pFeatureLayer, pFeature
                                End Select
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                            'For Tunnel Power
                            Case "HVP", "DCP", "ANN", "CAS", "NMN", "NMA" '---Added cas, nmn, nma for TT172---
                                MsgBox "The Equipment does not display on GIS!"
                                
                            Case "LMO", "GEN", "HIP", "HVB", "HVO", "HVF", "LMI", "UVR", "HVM", "ATS", "MTS", "EPO", _
                                    "UPS", "UNB", "UMB", "UPV", "EPU", "BCP", "HIO", "HIV", "HIC", "FPE", "FPP", "LPA", "EPI", "ILF"

                                Dim pwno As String
                                pwno = gFindDigit(eid)
                                If pwno = "" Then
                                    'MsgBox "Power EQT_ID is wrong."
                                    Exit Function
                                End If
                                'MsgBox "PW No=" & pwno1
                                strSQL = "EQT_ID= '" + eid + "'"
                                Set pFeature = Nothing
                                'If etp = "HIC" Or etp = "HIV" Then
                                '    varMyArgs = Array("POWERM")
                                '    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_POWERMeasure", varMyArgs
                                '    strSQL = gisdbpath & "GIS_PMCS_POWER_MEASURES.EQT_ID= '" + eid + "'"
                                '    SelectOneObj1 mapp.Document, "power_measures", "GIS_PMCS_POWER_MEASURES", strSQL, True, pFeatureLayer, pFeature
                                'Else
                                
                                    varMyArgs = Array("POWER", pwno)
                                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_POWER", varMyArgs
                                    'MsgBox "eid=" & eid
                                    Select Case etp
                                                                                'Added EPI for TT172
                                       Case "GEN", "LMO", "BCP", "EPO", "HIC", "HIV", "HIP", "HVF", "HVO", "LMI", "ATS", "MTS", "UMB", "HIO", "UNB", "EPI", "ILF"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                       Case "HVB"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR2)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR2)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR2)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR2)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR2)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                       Case "UVR", "EPU", "UPV"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (RELAY)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (RELAY)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (RELAY)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (RELAY)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (RELAY)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                        Case "HVM"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (Transformer)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (Transformer)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (Transformer)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (Transformer)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (Transformer)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                       Case "UPS"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (ups)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2(ups)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (ups)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (ups)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (ups)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                       Case "FPE"
                                            strSQL = gisdbpath & "GIS_PMCS_POWER_PANEL.EQT_ID= '" + eid + "'"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (emergency_fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (emergency_fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (emergency_fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (emergency_fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (emergency_fan)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                       Case "FPP"
                                            strSQL = gisdbpath & "GIS_PMCS_POWER_PANEL.EQT_ID= '" + eid + "'"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (fan)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (fan)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                       Case "LPA"
                                            strSQL = gisdbpath & "GIS_PMCS_POWER_PANEL.EQT_ID= '" + eid + "'"
                                            Select Case pwno
                                                Case "1"
                                                    SelectOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (light)", strSQL, True, pFeatureLayer, pFeature
                                                Case "2"
                                                    SelectOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2(light)", strSQL, True, pFeatureLayer, pFeature
                                                Case "3"
                                                    SelectOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (light)", strSQL, True, pFeatureLayer, pFeature
                                                Case "4"
                                                    SelectOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (light)", strSQL, True, pFeatureLayer, pFeature
                                                Case "5"
                                                   SelectOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (light)", strSQL, True, pFeatureLayer, pFeature
                                            End Select
                                    End Select
                                'End If
                                If pFeature Is Nothing Then
                                    MsgBox "There is no Equipment: id=" & eid
                                End If
                        End Select
                    End Select
                Case "FSH"              'For Equipment reflash
                    'pMouseCursor.SetCursor 2
                    
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    eca = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    eid = Trim(strmsg)
                    'MsgBox "eca=" & eca & "etp=" & etp & ",eid=" & eid
                    Select Case eca
                        Case "SOS"
                            Select Case etp
                                Case "SOS" '---Changed sos layer name for TT172---
                                  strSQL = "EQT_ID = '" + eid + "'"
'                                  If Check_LayerScale(mapp.Document, "others", "GIS_SOS_ATTR") Then
'                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "others", "GIS_SOS_ATTR") Then
'                                        RefreshOneObj mapp.Document, "others", "GIS_SOS_ATTR", strSQL
'                                    End If
'                                  End If

                                  If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_SOS_ATTR_OPE") Then
                                    'RefreshOneObj mapp.Document, "lus", "GIS_TUN_SOS_ATTR", strSQL, 10
                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_SOS_ATTR_OPE", "sos", strSQL
                                  End If
                                Case "FCTETS"
                                  strSQL = "EQT_ID = '" + eid + "'"
                                  If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_sos", "GIS_ST_FCTUN_PHONE") Then
                                    Refresh_FCTunView mapp.Document, "fct_tunnel_sos", "GIS_ST_FCTUN_PHONE", "fctets", strSQL
                                  End If
                                Case "ESP" '---Added for TT172---
                                  strSQL = "EQT_ID = '" + eid + "'"
                                  If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_ESP_ATTR_OPE") Then
                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_ESP_ATTR_OPE", "esp", strSQL
                                  End If
                            End Select
                        Case "CAM"
                            strSQL = "EQT_ID = '" + eid + "'"
                            Select Case etp
                                Case "DET", "VTR", "DTT"
                                    If Check_LayerScale(mapp.Document, "detection_camera", "GIS_FELS_TRAFFIC_ATTR") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "detection_camera", "GIS_FELS_TRAFFIC_ATTR") Then
                                            RefreshOneObj mapp.Document, "detection_camera", "GIS_FELS_TRAFFIC_ATTR", strSQL    'For Open View
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR") Then
                                        'RefreshOneObj mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", strSQL, 20                      'For tunnel View
                                        Refresh_TunView mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", "det", strSQL
                                    End If
                                Case "PTZ", "PSC"
                                    If Check_LayerScale(mapp.Document, "surveillance_camera", "GIS_PTZ_ATTR") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "surveillance_camera", "GIS_PTZ_ATTR") Then
                                            RefreshOneObj mapp.Document, "surveillance_camera", "GIS_PTZ_ATTR", strSQL
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PTZ_ATTR") Then
                                        'RefreshOneObj mapp.Document, "lus", "GIS_TUN_PTZ_ATTR", strSQL, 20
                                        Refresh_TunView mapp.Document, "lus", "GIS_TUN_PTZ_ATTR", "ptz", strSQL
                                    End If
                                Case "JCM"
                                    strSQL = "CAMERA_ID= '" & eid & "'"
                                    'strSQL = "CAMERA_ID= 'JE_CAM_" & Mid(eid, 8) & "'"
                                    If Check_LayerScale(mapp.Document, "jeye_camera", "GIS_JE_PTZ_ATTR") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "jeye_camera", "GIS_JE_PTZ_ATTR") Then
                                            RefreshOneObj mapp.Document, "jeye_camera", "GIS_JE_PTZ_ATTR", strSQL
                                        End If
                                    End If
                                Case "AIDC" 'KPE
                                    If Check_LayerScale(mapp.Document, "kpe_open_aidc", "GIS_KPE_OPEN_AIDC") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_aidc", "GIS_KPE_OPEN_AIDC") Then
                                            RefreshOneObj mapp.Document, "kpe_open_aidc", "GIS_KPE_OPEN_AIDC", strSQL
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_aidc", "GIS_KPE_AIDC") Then
                                        'Refresh_KPETunView mapp.Document, "kpe_tun_aidc", "GIS_KPE_AIDC", "AIDC", strSQL
                                        Refresh_KPEMCETunView mapp.Document, "kpe_tun_aidc", "GIS_KPE_AIDC", "AIDC", strSQL
                                    End If
                                Case "MIDC" 'MCE
                                    If Check_LayerScale(mapp.Document, "mce_open_aidc", "GIS_MCE_OPEN_AIDC") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_aidc", "GIS_MCE_OPEN_AIDC") Then
                                            RefreshOneObj mapp.Document, "mce_open_aidc", "GIS_MCE_OPEN_AIDC", strSQL
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_aidc", "GIS_MCE_AIDC") Then
                                        Refresh_KPEMCETunView mapp.Document, "mce_tun_aidc", "GIS_MCE_AIDC", "MIDC", strSQL
                                    End If
                                Case "CCTC" 'KPE / MCE
                                    If Check_LayerScale(mapp.Document, "kpe_open_cctc", "GIS_KPE_OPEN_CCTC") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_cctc", "GIS_KPE_OPEN_CCTC") Then
                                            RefreshOneObj mapp.Document, "kpe_open_cctc", "GIS_KPE_OPEN_CCTC", strSQL
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_cctc", "GIS_KPE_CCTC") Then
                                        Refresh_KPEMCETunView mapp.Document, "kpe_tun_cctc", "GIS_KPE_CCTC", "CCTC", strSQL
                                    End If
                                    If Check_LayerScale(mapp.Document, "mce_open_cctc", "GIS_MCE_OPEN_CCTC") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_cctc", "GIS_MCE_OPEN_CCTC") Then
                                            RefreshOneObj mapp.Document, "mce_open_cctc", "GIS_MCE_OPEN_CCTC", strSQL
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_cctc", "GIS_MCE_CCTC") Then
                                        Refresh_KPEMCETunView mapp.Document, "mce_tun_cctc", "GIS_MCE_CCTC", "CCTC", strSQL
                                    End If
'                                Case "CCTC" 'MCE
'
                                '--------------------For FCT Cameras-----------------------------------------------------
                                Case "FCTPTZ"
                                    If Check_LayerScale(mapp.Document, "surveillance_camera", "GIS_ST_FCT_PTZ") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "surveillance_camera", "GIS_ST_FCT_PTZ") Then
                                            RefreshOneObj mapp.Document, "surveillance_camera", "GIS_ST_FCT_PTZ", strSQL
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_cameras", "GIS_ST_FCTUN_PTZ") Then
                                        Refresh_FCTunView mapp.Document, "fct_tunnel_cameras", "GIS_ST_FCTUN_PTZ", "fctptz", strSQL
                                    End If
                                Case "FCTDET"
                                    If Check_LayerScale(mapp.Document, "detection_camera", "GIS_ST_FCT_CAMERA") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "detection_camera", "GIS_ST_FCT_CAMERA") Then
                                            RefreshOneObj mapp.Document, "detection_camera", "GIS_ST_FCT_CAMERA", strSQL    'For Open View
                                        End If
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_cameras", "GIS_ST_FCTUN_CAMERA") Then
                                        Refresh_FCTunView mapp.Document, "fct_tunnel_cameras", "GIS_ST_FCTUN_CAMERA", "fctdet", strSQL
                                    End If
                                
                                '*** osh - for refresh of EA detector and survelliance camera
                                Case "EADCAM"
                                    If Check_LayerScale(mapp.Document, "detection_camera", "GIS_EA_DCAM") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "detection_camera", "GIS_EA_DCAM") Then
                                            RefreshOneObj mapp.Document, "detection_camera", "GIS_EA_DCAM", strSQL    'For Open View
                                        End If
                                    End If
'                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR") Then
'                                        'RefreshOneObj mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", strSQL, 20                      'For tunnel View
'                                        Refresh_TunView mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", "det", strSQL
'                                    End If
                                Case "EASURV"
                                    If Check_LayerScale(mapp.Document, "surveillance_camera", "GIS_EA_SURV") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "surveillance_camera", "GIS_EA_SURV") Then
                                            RefreshOneObj mapp.Document, "surveillance_camera", "GIS_EA_SURV", strSQL
                                        End If
                                    End If
'                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PTZ_ATTR") Then
'                                        'RefreshOneObj mapp.Document, "lus", "GIS_TUN_PTZ_ATTR", strSQL, 20
'                                        Refresh_TunView mapp.Document, "lus", "GIS_TUN_PTZ_ATTR", "ptz", strSQL
'                                    End If
                                '***
                            End Select
                        Case "VMS"
                            
                            '----------------First check VMSMsg Display-------------------
                            Dim msgLayer As ILayer
                            If etp = "FCTNES" Or etp = "FCTNLTS" Then
                                Set msgLayer = Nothing
                            ElseIf etp = "ERS" Then
                                Set msgLayer = Nothing
                            Else
                                Set msgLayer = Check_MapGLayers(mapp.Document, "vmsmsg_display")
                            End If
                            If Not msgLayer Is Nothing Then
                                '-----------------------Refresh VMS msg one in local area----------
                                strSQL = "EQT_ID= '" + eid + "'"
                                If etp = "FCTTMD" Or etp = "FCTAVMS" Then
                                    strdir = "1"
                                Else
                                    strdir = Check_VMSDir("GIS_VMS_ATTR", strSQL)
                                End If
                                'MsgBox "dir=" & strdir
                                Select Case etp
                                    Case "VMS"
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD1_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD1_ATTR_MSG", "tid1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD2_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD2_ATTR_MSG", "tid2", eid, strSQL
                                            End If
                                        End If
                                   Case "TTD"
                                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID= '" + eid + "'"
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TTD_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TTD_ATTR_MSG", "ttd1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TTD_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TTD_ATTR_MSG", "ttd2", eid, strSQL
                                            End If
                                        End If
                                    Case "ASI"
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TSD1_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TSD1_ATTR_MSG", "tsd1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TSD2_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TSD2_ATTR_MSG", "tsd2", eid, strSQL
                                            End If
                                        End If
                                    Case "TED"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TED_ATTR_MSG") Then
                                            Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TED_ATTR_MSG", "ted", eid, strSQL
                                        End If
                                    Case "TMD"
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD1_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD1_ATTR_MSG", "tmd1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD2_ATTR_MSG") Then
                                                Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_VMS_TIDTMD2_ATTR_MSG", "tmd2", eid, strSQL
                                            End If
                                        End If
                                    Case "TIP", "TEP", "TTP", "TSP", "TIC"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_VMS_ATTR_MSG") Then
                                            'Refresh_FullGraphicVMS mapp.Document, "vmsmsg_display", "GIS_VMS_ATTR_MSG", "TXP", eid, strSQL
                                            Refresh_FullGraphicVMS mapp.Document, "vmsmsg_display", "GIS_VMS_ATTR_MSG", etp, eid, strSQL, "EMAS"
                                        End If
                                        '-----------For FCT  BVMS and SVMS Message refresh------------------------------------
                                    Case "FCTTMD"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_ST_FCT_BVMS_MSG1") Then
                                            Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_ST_FCT_BVMS_MSG1", "fcttmd", eid, strSQL
                                        End If
                                    Case "FCTAVMS"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vmsmsg_display", "GIS_ST_FCT_SVMS_MSG1") Then
                                            Refresh_OpenVMSMSG mapp.Document, "vmsmsg_display", "GIS_ST_FCT_SVMS_MSG1", "fctavms", eid, strSQL
                                        End If
                                End Select
                                '--------------------End msg refresh-----------------------
                            Else
                                '------------------Refresh VMS for open view----------------------------------
                                strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID= '" + eid + "'"
                                Select Case etp
                                    Case "VMS"
                                        'MsgBox "Start To zoom to TID"
                                        strSQL = "EQT_ID= '" + eid + "'"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_VMS_TID_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_VMS_TID_ATTR") Then
                                                RefreshOneObj mapp.Document, "vms", "GIS_VMS_TID_ATTR", strSQL
                                            End If
                                        End If
                                    Case "TTD"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL
                                            End If
                                        End If
                                    Case "ASI"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL
                                            End If
                                        End If
                                    Case "TED"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL
                                            End If
                                        End If
                                    Case "TMD"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL
                                            End If
                                        End If
                                    Case "TIP", "TEP", "TTP", "TSP", "TIC"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_VMS_ATTR") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_VMS_ATTR", strSQL
                                            End If
                                        End If
                                    Case "FCTTMD", "FCTAVMS"
                                        strSQL = "EQT_ID= '" + eid + "'"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_ST_FCT_BSVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_ST_FCT_BSVMS") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_ST_FCT_BSVMS", strSQL
                                            End If
                                        End If
                                    Case "FCTNES", "FCTNLTS"
                                        strSQL = "EQT_ID= '" + eid + "'"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_ST_FCT_NLTNES") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_ST_FCT_NLTNES") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_ST_FCT_NLTNES", strSQL
                                            End If
                                        End If
                                    Case "ERS"
                                        strSQL = "EQT_ID= '" + eid + "'"
                                        If Check_LayerScale(mapp.Document, "vms", "GIS_ERS_ATTR") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "vms", "GIS_ERS_ATTR") Then
                                                RefreshOneObj1 mapp.Document, "vms", "GIS_ERS_ATTR", strSQL
                                            End If
                                        End If
                                End Select
                                 
                            End If
                           
                            '--------------------Refresh VMS for Tunnel View----------------------------------------
                            'If Not Get_pfeatureLayer(mapp.Document, "lus", "GIS_TUN_VMS_ATTR") Is Nothing Then
                                '-----------------Refresh NES and NLTS in FCT Tunnel view-----------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_NLTNES") Then
                                    strSQL = "EQT_ID= '" + eid + "'"
                                    Select Case etp
                                        Case "FCTNES", "FCTNLTS"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_FCTunView mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_NLTNES", "FCTNES_NLTS", strSQL
                                    End Select
                                End If
                                '-----------------Refresh TMD and AVMS in FCT Tunnel view-----------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_BSVMS") Then
                                    strSQL = "EQT_ID= '" + eid + "'"
                                    Select Case etp
                                        Case "FCTTMD"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_FCTunView mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_BSVMS", "fcttmd", strSQL
                                            Call WaitingFor_Refresh
                                            'strSQL = gisdbpath & "GIS_ST_FCTUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            strSQL = gisdbpath & "GIS_ST_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_FCTunView mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_BVMS_PAGE1", "fcttmd", strSQL
                                        Case "FCTAVMS"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_FCTunView mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_BSVMS", "fctavms", strSQL
                                            Call WaitingFor_Refresh
                                            'strSQL = gisdbpath & "GIS_ST_FCTUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            strSQL = gisdbpath & "GIS_ST_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_FCTunView mapp.Document, "fct_tunnel_vms", "GIS_ST_FCTUN_SVMS_PAGE1", "fctavms", strSQL
                                    End Select
                                End If
                                '-----------------Refresh VMS in CTE Tunnel view-----------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_VMS_ATTR") Then
                                    'RefreshActView mapp
                                    strSQL = "EQT_ID= '" + eid + "'"
                                    Select Case etp
                                        Case "TTD"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_ATTR", "ttd", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_MSG", "ttd", strSQL
                                            
                                        Case "TED"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_ATTR", "ted", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_MSG", "ted", strSQL
                                            
                                        Case "TMD"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_ATTR", "tmd", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_MSG", "tmd", strSQL
                                            
                                        Case "TTP"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_ATTR", "ttp", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            'Refresh_TunView mapp.Document, "lus", "GIS_TUN_FG_VMS_MSG", "ttp", strSQL
                                            Refresh_FullGraphicVMS mapp.Document, "lus", "GIS_TUN_FG_VMS_MSG", "TTP", eid, strSQL, "EMAS"
                                            
                                        Case "TEP"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_ATTR", "tep", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            'Refresh_TunView mapp.Document, "lus", "GIS_TUN_FG_VMS_MSG", "tep", strSQL
                                            Refresh_FullGraphicVMS mapp.Document, "lus", "GIS_TUN_FG_VMS_MSG", "TEP", eid, strSQL, "EMAS"
                                            
                                        Case "TIP"
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_VMS_ATTR", "tip", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_TUN_VMS_MSG.EQT_ID= '" + eid + "'"
                                            'Refresh_TunView mapp.Document, "lus", "GIS_TUN_FG_VMS_MSG", "tip", strSQL
                                            Refresh_FullGraphicVMS mapp.Document, "lus", "GIS_TUN_FG_VMS_MSG", "TIP", eid, strSQL, "EMAS"
                                            
                                    End Select
                                End If
                            '------------------Refresh KPE TDS & Message for KPE-----------------------------------------------
                            '------------------First check KPE TDS & Msg Display in OPEn view----------------------------
                            Dim kmsgLayer As ILayer
                            Set kmsgLayer = Check_MapGLayers(mapp.Document, "kpe_open_vms_msg")
                            If Not kmsgLayer Is Nothing Then
                                'If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                '    RefreshActView mapp, "vmsmsg"
                                'End If
                                '-----------------------Refresh KPE TDS msg one in local area----------
                                strSQL = "EQT_ID= '" + eid + "'"
                                Select Case etp
                                    Case "AVMS"
                                        strdir = Check_VMSDir("GIS_KPE_OPEN_AVMS", strSQL)
                                        'MsgBox "dir=" & strdir
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_AVMS_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_AVMS_MSG", "AVMS1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_AVMS_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_AVMS_MSG", "AVMS2", eid, strSQL
                                            End If
                                        End If
                                   Case "EVMS"
                                        strdir = Check_VMSDir("GIS_KPE_OPEN_EVMS", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_EVMS_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_EVMS_MSG", "EVMS1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_EVMS_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_EVMS_MSG", "EVMS2", eid, strSQL
                                            End If
                                        End If
                                    Case "TVMS"
                                        strdir = Check_VMSDir("GIS_KPE_OPEN_TVMS", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TVMS_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TVMS_MSG1", "TVMS1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TVMS_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TVMS_MSG1", "TVMS2", eid, strSQL
                                            End If
                                        End If
                                    Case "TLED"
                                        strdir = Check_VMSDir("GIS_KPE_OPEN_TLED", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TLED_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TLED_MSG", "TLED1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TLED_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TLED_MSG", "TLED2", eid, strSQL
                                            End If
                                        End If
                                    Case "VSL"
                                        strdir = Check_VMSDir("GIS_KPE_OPEN_VSL", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_VSL_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_VSL_MSG1", "VSL1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_VSL_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_VSL_MSG1", "VSL2", eid, strSQL
                                            End If
                                        End If
                                    Case "TID"
                                        strdir = Check_VMSDir("GIS_KPE_OPEN_TID", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TID_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TID_MSG1", "TID1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TID_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "kpe_open_vms_msg", "GIS_KPE_OPEN_TID_MSG1", "TID2", eid, strSQL
                                            End If
                                        End If
                                    
                                End Select
                                '--------------------End KPE TDS msg refresh--------------------------------------
                            Else
                                '------------------Refresh KPE TDS status for open view----------------------------------
                                strSQL = "EQT_ID= '" + eid + "'"
                                Select Case etp
                                    Case "AVMS"
                                        'MsgBox "Start To zoom to AVMS"
                                        If Check_LayerScale(mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_AVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_AVMS") Then
                                                RefreshOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_AVMS", strSQL
                                            End If
                                        End If
                                    Case "EVMS"
                                        If Check_LayerScale(mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_EVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_EVMS") Then
                                                RefreshOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_EVMS", strSQL
                                            End If
                                        End If
                                    Case "TVMS"
                                        If Check_LayerScale(mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TVMS") Then
                                                RefreshOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TVMS", strSQL
                                            End If
                                        End If
                                    Case "TLED"
                                        If Check_LayerScale(mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TLED") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TLED") Then
                                                RefreshOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TLED", strSQL
                                            End If
                                        End If
                                    Case "VSL"
                                        If Check_LayerScale(mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_VSL") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_VSL") Then
                                                RefreshOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_VSL", strSQL
                                            End If
                                        End If
                                    Case "TID"
                                        If Check_LayerScale(mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TID") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TID") Then
                                                RefreshOneObj mapp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TID", strSQL
                                            End If
                                        End If
                                    Case "BARRIER"
                                        'For KPE
                                        If Check_LayerScale(mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_BARRIER") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_BARRIER") Then
                                                RefreshOneObj mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_BARRIER", strSQL
                                            End If
                                        End If
                                        'For MCE, the socket message is the same
                                        If Check_LayerScale(mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER") Then
                                                RefreshOneObj mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER", strSQL
                                            End If
                                        End If
                                    Case "TFS"
                                        If Check_LayerScale(mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_TFS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_TFS") Then
                                                RefreshOneObj mapp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_TFS", strSQL
                                            End If
                                        End If
                                End Select
                                 
                            End If
                            
                            '--------- -----Refresh VMS and msg for KPE Tunnel View----------------------
                                Select Case etp
                                    Case "AVMS"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_AVMS") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_AVMS", "AVMS", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_AVMS_MSG", "AVMS", strSQL
                                        End If
                                    Case "EVMS"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_EVMS") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_EVMS", "EVMS", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_EVMS_MSG_PAGE1", "EVMS", strSQL
                                        End If
                                    Case "TVMS"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_vms", "GIS_KPE_TVMS") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TVMS", "TVMS", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TVMS_MSG_PAGE1", "TVMS", strSQL
                                        End If
                                    Case "TLED"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_tled", "GIS_KPE_TLED") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_tled", "GIS_KPE_TLED", "TLED", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"
                                            'MsgBox strSQL
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_tled", "GIS_KPE_TLED_MSG", "TLED", strSQL
                                        End If
                                    Case "TID"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_TID") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_TID", "TID", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_TUN_TID_MSG_PAGE1", "TID", strSQL
                                        End If
                                    Case "VSL"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_vms", "GIS_KPE_VSL") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_VSL", "VSL", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_vms", "GIS_KPE_VSL_MSG_PAGE1", "VSL", strSQL
                                        End If
                                    Case "BARRIER"
                                        'FOr KPE
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_barrier_tfs", "GIS_KPE_BARRIER") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_barrier_tfs", "GIS_KPE_BARRIER", "BARRIER", strSQL
                                        End If
                                        'For MCE, same socket message as KPE
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_barrier_tfs", "GIS_MCE_BARRIER") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_barrier_tfs", "GIS_MCE_BARRIER", "BARR", strSQL
                                        End If
                                    Case "TFS"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_barrier_tfs", "GIS_KPE_TUN_TFS") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "kpe_tun_barrier_tfs", "GIS_KPE_TUN_TFS", "TFS", strSQL
                                        End If
                                        
                                End Select
                                
                                
                
'------------------Refresh MCE TDS & Message for MCE-----------------------------------------------
                            '------------------First check MCE TDS & Msg Display in OPEN view----------------------------
                            Dim mceMsgLayer As ILayer
                            Set mceMsgLayer = Check_MapGLayers(mapp.Document, "mce_open_vms_msg")
                            If Not mceMsgLayer Is Nothing Then
                                '-----------------------Refresh MCE TDS msg one in local area----------
                                strSQL = "EQT_ID= '" + eid + "'"
                                Select Case etp
                                    Case "AVMM"
                                        strSQL = gisdbpath & "GIS_MCE_OPEN_AVMM_MSG.EQT_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_AVMM_MSG") Then
'                                        Refresh_LayerSym_Extent pMxDoc, "mce_open_vms_msg", "GIS_MCE_OPEN_AVMM_MSG"
                                        Refresh_FullGraphicVMS mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_AVMM_MSG", "AVMM", eid, strSQL, "KPE/MCE"
                                    End If
                                    Case "EVMM"
                                        strSQL = gisdbpath & "GIS_MCE_OPEN_EVMM_MSG.EQT_ID= '" + eid + "'"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_EVMM_MSG") Then
                                            Refresh_FullGraphicVMS mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_EVMM_MSG", "EVMM", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "TIDM"
                                        strSQL = gisdbpath & "GIS_MCE_OPEN_TIDM_MSG.EQT_ID= '" + eid + "'"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_TIDM_MSG") Then
                                            Refresh_FullGraphicVMS mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_TIDM_MSG", "AVMM", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "MVMS"
                                        strSQL = gisdbpath & "GIS_MCE_OPEN_MVMS_MSG.EQT_ID= '" + eid + "'"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_MVMS_MSG") Then
                                            Refresh_FullGraphicVMS mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_MVMS_MSG", "MVMS", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "TCLM" 'assume same as TLED
                                        strdir = Check_VMSDir("GIS_MCE_OPEN_TCL", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_TCL_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_TCL_MSG", "TLED1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_TCL_MSG") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_TCL_MSG", "TLED2", eid, strSQL
                                            End If
                                        End If
                                    Case "VSLM" 'assume same as VSL
                                        strdir = Check_VMSDir("GIS_MCE_OPEN_VSL", strSQL)
                                        If strdir = "1" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_VSL_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_VSL_MSG1", "VSL1", eid, strSQL
                                            End If
                                        ElseIf strdir = "2" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_VSL_MSG1") Then
                                                Refresh_KPEOpenTDSMSG mapp.Document, "mce_open_vms_msg", "GIS_MCE_OPEN_VSL_MSG1", "VSL2", eid, strSQL
                                            End If
                                        End If
                                End Select
                                '--------------------End MCE TDS msg refresh--------------------------------------
                            Else
                                '------------------Refresh MCE TDS status for open view----------------------------------
                                strSQL = "EQT_ID= '" + eid + "'"
                                Select Case etp
                                    Case "AVMM"
                                        'MsgBox "Start To zoom to AVMM"
                                        If Check_LayerScale(mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_AVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_AVMS") Then
                                                RefreshOneObj mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_AVMS", strSQL
                                            End If
                                        End If
                                    Case "EVMM"
                                        If Check_LayerScale(mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_EVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_EVMS") Then
                                                RefreshOneObj mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_EVMS", strSQL
                                            End If
                                        End If
                                    Case "MVMS"
                                        If Check_LayerScale(mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_MVMS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_MVMS") Then
                                                RefreshOneObj mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_MVMS", strSQL
                                            End If
                                        End If
                                    Case "TCLM"
                                        If Check_LayerScale(mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_TCL") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_TCL") Then
                                                RefreshOneObj mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_TCL", strSQL
                                            End If
                                        End If
                                    Case "VSLM"
                                        If Check_LayerScale(mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_VSL") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_VSL") Then
                                                RefreshOneObj mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_VSL", strSQL
                                            End If
                                        End If
                                    Case "TIDM"
                                        If Check_LayerScale(mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_TID") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_TID") Then
                                                RefreshOneObj mapp.Document, "mce_open_vms", "GIS_MCE_OPEN_TID", strSQL
                                            End If
                                        End If
'                                    Case "BARR"    'MCE change to BARRIER refer to KPE
'                                        If Check_LayerScale(mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER") Then
'                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER") Then
'                                                RefreshOneObj mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER", strSQL
'                                            End If
'                                        End If
                                    Case "TFSM"
                                        If Check_LayerScale(mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_TFS") Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_TFS") Then
                                                RefreshOneObj mapp.Document, "mce_open_barrier", "GIS_MCE_OPEN_TFS", strSQL
                                            End If
                                        End If
                                End Select
                                 
                            End If
                            
                            '--------- -----Refresh VMS and msg for MCE Tunnel View----------------------
                                Select Case etp
                                    Case "AVMM"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_AVMM") Then
                                            strSQL = gisdbpath & "GIS_MCE_TUN_TDS.EQT_ID= '" + eid + "'"    'for status
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_AVMM", "AVMM", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = "EQT_ID= '" + eid + "'"    'for msg
                                            Refresh_FullGraphicVMS mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_AVMM_MSG", "AVMM", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "EVMM"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_EVMM") Then
                                            strSQL = gisdbpath & "GIS_MCE_TUN_TDS.EQT_ID= '" + eid + "'"    'for status
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_EVMM", "EVMM", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = "EQT_ID= '" + eid + "'"    'for msg
                                            Refresh_FullGraphicVMS mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_EVMM_MSG", "EVMM", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "MVMS"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_MVMS") Then
                                            strSQL = gisdbpath & "GIS_MCE_TUN_TDS.EQT_ID= '" + eid + "'"    'for status
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_MVMS", "MVMS", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = "EQT_ID= '" + eid + "'"    'for msg
                                            Refresh_FullGraphicVMS mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_MVMS_MSG", "MVMS", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "TCLM"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_tcl", "GIS_MCE_TCL") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_tcl", "GIS_MCE_TCL", "TCLM", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"    'TCLM in the KPE table
                                            'MsgBox strSQL
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_tcl", "GIS_MCE_TCL_MSG", "TCLM", strSQL
                                        End If
                                    Case "TIDM"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_TIDM") Then
                                            strSQL = gisdbpath & "GIS_MCE_TUN_TDS.EQT_ID= '" + eid + "'"    'for status
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_TIDM", "TIDM", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = "EQT_ID= '" + eid + "'"    'for msg
                                            Refresh_FullGraphicVMS mapp.Document, "mce_tun_vms", "GIS_MCE_TUN_TIDM_MSG", "TIDM", eid, strSQL, "KPE/MCE"
                                        End If
                                    Case "VSLM"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_vms", "GIS_MCE_VSLM") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_vms", "GIS_MCE_VSLM", "VSLM", strSQL
                                            Call WaitingFor_Refresh
                                            strSQL = gisdbpath & "GIS_KPE_TUN_TDS_MSG.EQT_ID= '" + eid + "'"    'VSLM is in the KPE table
'                                            MsgBox "Here"
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_vms", "GIS_MCE_VSLM_MSG_PAGE1", "VSLM", strSQL
                                        End If
'                                    Case "BARR"    'same socket message as KPE
'                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_barrier_tfs", "GIS_MCE_BARRIER") Then
'                                            strSQL = "EQT_ID= '" + eid + "'"
'                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_barrier_tfs", "GIS_MCE_BARRIER", "BARR", strSQL
'                                        End If
                                    Case "TFSM"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_barrier_tfs", "GIS_MCE_TUN_TFS") Then
                                            strSQL = "EQT_ID= '" + eid + "'"
                                            Refresh_KPEMCETunView mapp.Document, "mce_tun_barrier_tfs", "GIS_MCE_TUN_TFS", "TFSM", strSQL
                                        End If
                                        
                                End Select


                    Case "EAVMS" '*** osh - refresh of EA & PGS VMS equipment & message? Will this be called??
                        Dim eamsgLayer As ILayer
                        
                        Select Case etp
                            Case "RVMS", "CVMS" 'for EA VMS
                                Set eamsgLayer = Check_MapGLayers(mapp.Document, "ea_vmsmsg_display")
                                If Not eamsgLayer Is Nothing Then
                                    strSQL = gisdbpath & "GIS_EA_VMS_MSG.EQT_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "ea_vmsmsg_display", "GIS_EA_VMS_MSG") Then
                                        'RefreshOneObj1 mapp.Document, "ea_vmsmsg_display", "GIS_EA_VMS_MSG", strSQL
                                        'Refresh_FullGraphicVMS mapp.Document, "ea_vmsmsg_display", "GIS_EA_VMS_MSG", "EA", eid, strSQL
                                        Refresh_FullGraphicVMS mapp.Document, "ea_vmsmsg_display", "GIS_EA_VMS_MSG", etp, eid, strSQL, "EA"
                                    End If
                                Else
                                    strSQL = gisdbpath & "GIS_EA_VMS.EQT_ID= '" + eid + "'"
                                    If Check_LayerScale(mapp.Document, "ea_vms", "GIS_EA_VMS") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "ea_vms", "GIS_EA_VMS") Then
                                            RefreshOneObj1 mapp.Document, "ea_vms", "GIS_EA_VMS", strSQL
                                        End If
                                    End If
                                End If
                            Case "VMS1", "VMS2" 'for PGS VMS
                                Set eamsgLayer = Check_MapGLayers(mapp.Document, "pgs_vmsmsg_display")
                                If Not eamsgLayer Is Nothing Then
                                    strSQL = gisdbpath & "GIS_PGS_VMS_MSG.EQT_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "pgs_vmsmsg_display", "GIS_PGS_VMS_MSG") Then
                                        'RefreshOneObj1 mapp.Document, "pgs_vmsmsg_display", "GIS_PGS_VMS_MSG", strSQL
                                        'Refresh_FullGraphicVMS mapp.Document, "pgsvmsmsg_display", "GIS_PGS_VMS_MSG", "PGS", eid, strSQL
                                        Refresh_FullGraphicVMS mapp.Document, "pgsvmsmsg_display", "GIS_PGS_VMS_MSG", etp, eid, strSQL, "PGS"
                                    End If
                                Else
                                    strSQL = gisdbpath & "GIS_PGS_VMS.EQT_ID= '" + eid + "'"
                                    If Check_LayerScale(mapp.Document, "pgs_vms", "GIS_PGS_VMS") Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "pgs_vms", "GIS_PGS_VMS") Then
                                            RefreshOneObj1 mapp.Document, "pgs_vms", "GIS_PGS_VMS", strSQL
                                        End If
                                    End If
                                End If
                        End Select
                    '***
                     Case "GLIDE"
                        Select Case etp
                            Case "JUN"
                                'mapp.StatusBar.Message(0) = "Refreshing GLIDE Junction ......"
                                'No need to refresh GLIDE Junction
'                                strSQL = "SITE_ID= " & CLng(eid)
'                                If Check_LayerScale(mapp.Document, "junctions", "GIS_GLIDE_SITE") Then
'                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "junctions", "GIS_GLIDE_SITE") Then
'                                        RefreshOneObj1 mapp.Document, "junctions", "GIS_GLIDE_SITE", strSQL
'                                    End If
'                                End If
                                
                        End Select
                     Case "EMAS"
                        Select Case etp
                            Case "MAT", "FLS"
                                strSQL = "CONN_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_CONN") Then
                                    RefreshOneObj mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_CONN", strSQL, 10, True
                                End If
                            Case "PCC" '---Added fot TT172---
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "emas_network_status", "GIS_PMCS_PCC") Then
                                    RefreshOneObj mapp.Document, "emas_network_status", "GIS_PMCS_PCC", strSQL, 80, True
                                End If
                        End Select
                    Case "LUS"
                        Select Case etp
                            Case "LUS"
                                'MsgBox "receive FSH LUS: " & eid
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_LUS_ATTR") Then
                                    'RefreshOneObj mapp.Document, "lus", "GIS_TUN_LUS_ATTR", strSQL, 10
                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_LUS_ATTR", "lus", strSQL
                                End If
                            Case "KPELUS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "kpe_tun_lus", "GIS_KPE_LUS") Then
                                    'RefreshOneObj mapp.Document, "lus", "GIS_TUN_LUS_ATTR", strSQL, 10
                                    Refresh_KPEMCETunView mapp.Document, "kpe_tun_lus", "GIS_KPE_LUS", "KPELUS", strSQL
                                End If
                            Case "MCELUS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "mce_tun_lus", "GIS_MCE_LUS") Then
                                    'RefreshOneObj mapp.Document, "lus", "GIS_TUN_LUS_ATTR", strSQL, 10
                                    Refresh_KPEMCETunView mapp.Document, "mce_tun_lus", "GIS_MCE_LUS", "MCELUS", strSQL
                                End If
                            Case "FCTLUS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                'MsgBox strSQL
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_lus", "GIS_ST_FCTUN_LUS") Then
                                    Refresh_FCTunView mapp.Document, "fct_tunnel_lus", "GIS_ST_FCTUN_LUS", "FCTLUS", strSQL
                                End If
                            
                        End Select
                    Case "PMCS"
                         Select Case etp
                            '----------------------For FCT Tunnel PMCS Refreshing--------------------------
                            Case "FCTJFN"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_ventilation", "GIS_ST_FCPMCS_VENT_FAN") Then
                                    RefreshOneObj mapp.Document, "fct_tunnel_ventilation", "GIS_ST_FCPMCS_VENT_FAN", strSQL, 60
                                End If
                            Case "FCTAMS"
                                'strSQL = "NAME= '" + eid + "'"
                                strSQL = gisdbpath & "GIS_ST_PMCS_AMS_GROUP.NAME= '" + eid + "'"
                                If Not Get_pfeatureLayer(mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_AMS_GROUP") Is Nothing Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                        Refresh_FCTunView mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_AMS_GROUP", "FCTAMS", strSQL
                                    End If
                                End If
                            Case "FCTBEA"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_comms", "GIS_ST_FCTUN_COMM") Then
                                    RefreshOneObj mapp.Document, "fct_tunnel_comms", "GIS_ST_FCTUN_COMM", strSQL, 40
                                End If
                            Case "FCTRBBI"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_comms", "GIS_ST_FCTUN_RBBI") Then
                                    RefreshOneObj mapp.Document, "fct_tunnel_comms", "GIS_ST_FCTUN_RBBI", strSQL, 40
                                End If
                            Case "FCTNDOR"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_security", "GIS_ST_FCPMCS_SECURITY_DOOR") Then
                                    RefreshOneObj mapp.Document, "fct_tunnel_security", "GIS_ST_FCPMCS_SECURITY_DOOR", strSQL, 15
                                End If
                            Case "FCTFAS", "FCTFAST"
                                strSQL = "EQT_ID= '" + eid + "'"
                                'First refresh tunnel view
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_fire", "GIS_ST_FCPMCS_FIRE_AREA") Then
                                    RefreshOneObj mapp.Document, "fct_tunnel_fire", "GIS_ST_FCPMCS_FIRE_AREA", strSQL
                                End If
                                'Then refresh plantroom view
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_FIRE") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_FIRE", strSQL
                                End If
                            Case "FCTTLS"
                                'strSQL = "NAME= '" + eid + "'"
                                strSQL = gisdbpath & "GIS_ST_PMCS_AMS_GROUP.NAME= '" + eid + "'"
                                If Not Get_pfeatureLayer(mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_AMS_GROUP") Is Nothing Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                        Refresh_FCTunView mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_AMS_GROUP", "FCTTLS", strSQL
                                    End If
                                End If
                                Call WaitingFor_Refresh
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_LIGHT") Then
                                    RefreshOneObj mapp.Document, "fct_tunnel_amslight", "GIS_ST_FCPMCS_LIGHT", strSQL, 40
                                End If
                            Case "FCTGEN", "FCTCB", "FCTSBD", "FCTISO"            'For FCT Power EQT
                                strSQL = "EQT_ID= '" + eid + "'"
                                '-----------------For ITSC--------------------------------
                                If etp = "FCTSBD" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT", strSQL, 20
                                    End If
                                    Call WaitingFor_Refresh
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_UPSSUB") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_UPSSUB", strSQL, 20
                                    End If
                                End If
                                '---------------------For FC Building------------------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_STATE") Then
                                    Select Case etp
                                        Case "FCTCB"
                                            RefreshOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_STATE", strSQL, 10
                                        Case "FCTSBD", "FCTISO"
                                            RefreshOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_STATE", strSQL, 20
                                        Case "FCTGEN"
                                            RefreshOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_STATE", strSQL, 50
                                    End Select
                                End If
                                If etp = "FCTGEN" Then
                                    strSQL = "EQT_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_GENUPS") Then
                                        RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_GENUPS", strSQL, 40
                                    End If
                                End If
                            Case "FCTUPS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                '------------For ITSC---------------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_UPS") Then
                                    RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_UPS", strSQL, 15
                                End If
                                Call WaitingFor_Refresh
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_UPSSUB") Then
                                    RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_UPSSUB", strSQL, 15
                                End If
                                '------------------For FC Building------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_UPS") Then
                                    RefreshOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_UPS", strSQL, 40
                                End If
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_GENUPS") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_GENUPS", strSQL, 15
                                End If
                            Case "FCTDIPR"
                                strSQL = "NAME= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_MGROUP") Then
                                    RefreshOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_MGROUP", strSQL, 2
                                End If
                            Case "FCTMSB", "FCTEMSB"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_OTHERS") Then
                                    RefreshOneObj mapp.Document, "fct_pmcs_power", "GIS_ST_FCPMCS_POWER_OTHERS", strSQL
                                End If
                            Case "FCTDOR"           'For Plantroom Door
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_DOOR") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_DOOR", strSQL
                                End If
                            Case "FCTFOP"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_PUMP") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_PUMP", strSQL
                                End If
                             Case "FCTMPX", "FCTPABX", "FCTACP", "FCTCIS", "FCTDVR", "FCTFCP", "FCTFMR", "FCTFOT", "FCTIBMS", "FCTMAP", "FCTMGW", _
                                "FCTMRK", "FCTOMR", "FCTPLC", "FCTRCK", "FCTTMP", "FCTTRP", "FCTVAR", "FCTACME", "FCTWDT"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHEREQT") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHEREQT", strSQL, 20
                                End If
                                '-------------For ITSC--------------------
                                If etp = "FCTACP" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT", strSQL, 20
                                    End If
                                    Call WaitingFor_Refresh
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_OTHEREQT") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_OTHEREQT", strSQL, 20
                                    End If
                                ElseIf etp = "FCTACME" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPMCS_ITSC_EQT", strSQL, 20
                                    End If
                                    Call WaitingFor_Refresh
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_UPSSUB") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_UPSSUB", strSQL, 20
                                    End If
                                Else
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_OTHEREQT") Then
                                        RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_OTHEREQT", strSQL, 20
                                    End If
                                End If
                                
                            Case "FCTFIRE"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_FIRE") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_FIRE", strSQL
                                End If
                            Case "FCTIAS"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_IAS") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_IAS", strSQL
                                End If
                            Case "FCTACM"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_AIRCON") Then
                                    RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_AIRCON", strSQL, 50
                                End If
                                '--------------For ITSC ---------------------
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_FANS") Then
                                    RefreshOneObj mapp.Document, "fct_itsc_room", "GIS_ST_FCPLANT_ITSC_FANS", strSQL, 50
                                End If
                            Case "FCTMVF", "FCTFAF"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHERFAN") Then
                                    If etp = "FCTMVF" Then
                                        RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHERFAN", strSQL, 40
                                    Else
                                        RefreshOneObj mapp.Document, "fct_plantroom", "GIS_ST_FCPLANT_OTHERFAN", strSQL, 50
                                    End If
                                End If
                            '----------------------For CTE Tunnel Ventilation---------------------------
                                                        Case "FCT" '---Added for TT172---
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_PMCS_FCT") Then
                                    Refresh_TunView mapp.Document, "lus", "GIS_PMCS_FCT", "fct", strSQL
                                End If
                                                                strSQL = gisdbpath & "GIS_PMCS_FCT_MARK.EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_PMCS_FCT_MARK") Then
                                    Refresh_TunView mapp.Document, "lus", "GIS_PMCS_FCT_MARK", "fctmark", strSQL
                                End If
                                strSQL = gisdbpath & "GIS_PMCS_FCT_MARK.NAME= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_PMCS_FCT_LINE") Then
                                    Refresh_TunView mapp.Document, "lus", "GIS_PMCS_FCT_LINE", "fctline", strSQL
                                End If
                                                        Case "TIO" '---Added fot TT172---
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_PMCS_TIO") Then
                                    Refresh_TunView mapp.Document, "lus", "GIS_PMCS_TIO", "tio", strSQL
                                End If
                                                        Case "LA2" '---Added for TT172---
                                                                'Dim la2pos As String
                                                                la2pos = Left(Right(eid, 3), 2)
                                strSQL = "EQT_ID_N= '" + eid + "'"
                                                                Select Case la2pos
                                                                        Case "F1"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB1_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB1_EQT", strSQL, 100
                                                                                End If
                                                                        Case "F2"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB2_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB2_EQT", strSQL, 100
                                                                                End If
                                                                        Case "F3"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB3_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB3_EQT", strSQL, 100
                                                                                End If
                                                                        Case "F4"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB4_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB4_EQT", strSQL, 100
                                                                                End If
                                                                        Case "CB"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_ITSC_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_ITSC_EQT", strSQL, 100
                                                                                End If
                                                                        Case Else
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_NMS_LA2") Then
                                                                                        Refresh_TunView mapp.Document, "lus", "GIS_NMS_LA2", "la2", strSQL
                                                                                End If
                                                                End Select
                                                        Case "LA3", "LSC" '---Added for TT172---
                                                                Dim iid As String
                                                                iid = Right(eid, 5)
                                strSQL = "EQT_ID_N= '" + eid + "'"
                                                                ' Refresh switch icon
                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_RING_EQT") Then
                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_RING_EQT", strSQL, 100
                                                                End If
                                strSQL = "CONN_ID like 'con_" + eid + "_%'"
                                                                ' Refresh half ring connection
                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_RING_LAYOUT") Then
                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_RING_LAYOUT", strSQL, 100
                                                                End If
                                strSQL = "CONN_ID like 'con_%_" + eid + "'"
                                                                ' Refresh half ring connection
                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_RING_LAYOUT") Then
                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_RING_LAYOUT", strSQL, 100
                                                                End If
                                                        Case "NAV", "NES", "NEW", "NWS", "CUP", "PAV", "PET", "PEW", "PNW", "BIO", "NIO" '---Added for TT172---
                                                                'Dim eqtpos As String
                                                                If etp = "BIO" Or etp = "NIO" Or etp = "CUP" Then
                                                                        eqtpos = Left(Right(eid, 2), 1)
                                                                ElseIf eid = "axpnw_nms02" Or eid = "nmnws_nms02" Or eid = "axpet_ets03" Or eid = "nmnes_ets03" Or eid = "axpet_ets04" Or eid = "nmnes_ets04" Then
                                                                        eqtpos = "2"
                                                                Else
                                                                        eqtpos = "5"
                                                                End If
                                                                gLogMsgHandler ("eqtpos: " + eqtpos)
                                                                strSQL = "EQT_ID_N= '" + eid + "' OR EQT_ID_P= '" + eid + "'"
                                                                Select Case eqtpos
                                                                        Case "1"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB1_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB1_EQT", strSQL, 100
                                                                                End If
                                                                        Case "2"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB2_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB2_EQT", strSQL, 100
                                                                                End If
                                                                        Case "3"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB3_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB3_EQT", strSQL, 100
                                                                                End If
                                                                        Case "4"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_FB4_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_FB4_EQT", strSQL, 100
                                                                                End If
                                                                        Case "5"
                                                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "nms", "GIS_NMS_ITSC_EQT") Then
                                                                                        RefreshOneObj mapp.Document, "nms", "GIS_NMS_ITSC_EQT", strSQL, 100
                                                                                End If
                                                                End Select
                            Case "JFA", "TSF", "TBF"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If etp = "JFA" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "ventilation_fan", "GIS_PMCS_VENT_FAN_OVERVIEW") Then
                                        RefreshOneObj mapp.Document, "ventilation_fan", "GIS_PMCS_VENT_FAN_OVERVIEW", strSQL
                                    End If
                                ElseIf etp = "TBF" Then
'                                    If Not Get_pfeatureLayer(mApp.Document, "ventilation_fan", "GIS_PMCS_VENT_LEVELBAR") Is Nothing Then
'                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mApp.Document, "", "") Then
'                                            'RefreshActView mapp
'                                            RefreshOneObj mApp.Document, "ventilation_fan", "GIS_PMCS_VENT_LEVELBAR", strSQL, 120, True
'                                            'RefreshRouteEventLayer mapp.Document, "ventilation_fan", gisdbpath & "GIS_PMCS_VENT_LEVEL", "GIS_PMCS_VENT_LEVEL Events", "GIS_PMCS_VENT_LEVELBAR", _
'                                                "EQT_ID", "EQT_ID", "VSTART", "VLEVEL", "OFFSET"
'                                        End If
'                                    ElseIf Not Get_pfeatureLayer(mApp.Document, "lus", "GIS_PMCS_VENT_LEVELBAR") Is Nothing Then
'                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mApp.Document, "", "") Then
'                                            'RefreshActView mapp
'                                            'RefreshOneObj mapp.Document, "lus", "GIS_PMCS_VENT_LEVELBAR", strSQL, 130, True
'                                            Refresh_TunView mApp.Document, "lus", "GIS_PMCS_VENT_LEVELBAR", "tbf", strSQL
'                                            'RefreshRouteEventLayer mapp.Document, "lus", gisdbpath & "GIS_PMCS_VENT_LEVEL", "GIS_PMCS_VENT_LEVEL Events", "GIS_PMCS_VENT_LEVELBAR", _
'                                                "EQT_ID", "EQT_ID", "VSTART", "VLEVEL", "OFFSET"
'                                        End If
'                                    End If
                                ElseIf etp = "TSF" Then
'                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mApp.Document, "ventilation_fan", "GIS_PMCS_VENT_SECTION") Then
'                                        RefreshOneObj mApp.Document, "ventilation_fan", "GIS_PMCS_VENT_SECTION", strSQL, 20, True
'                                    End If
                                    '-----Transfer to tbf eqt refresh for vent level------------
                                    Select Case eid
                                        Case "axtsf_ts02"
                                            eid = "axtbf_tb01"
                                        Case "axtsf_ts05"
                                            eid = "axtbf_tb02"
                                        Case "axtsf_ts09"
                                            eid = "axtbf_tb03"
                                        Case "axtsf_ts13"
                                            eid = "axtbf_tb04"
                                    End Select
                                    If eid = "axtbf_tb01" Or eid = "axtbf_tb02" Or eid = "axtbf_tb03" Or eid = "axtbf_tb04" Then
                                       
                                        strSQL = "EQT_ID= '" + eid + "'"
                                        If Not Get_pfeatureLayer(mapp.Document, "ventilation_fan", "GIS_PMCS_VENT_LEVELBAR") Is Nothing Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                RefreshOneObj mapp.Document, "ventilation_fan", "GIS_PMCS_VENT_LEVELBAR", strSQL, 120, True
                                            End If
                                        ElseIf Not Get_pfeatureLayer(mapp.Document, "lus", "GIS_PMCS_VENT_LEVELBAR") Is Nothing Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                Refresh_TunView mapp.Document, "lus", "GIS_PMCS_VENT_LEVELBAR", "tbf", strSQL
                                            End If
                                        End If
                                    End If
                                End If
                                
                            Case "VIS", "ANE", "COT", "COE":            'For Vent AirQuality
                                strSQL = "EQT_ID= '" + eid + "'"
                                If Not Check_MapGLayers(mapp.Document, "ventilation_quality") Is Nothing Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                        Call Set_WAN_Value(eid)
                                        Call Set_WVI_Value(eid)
                                        Call Set_WINCO_Value(eid)
                                        Call Set_WEXCO_Value(eid)
                                        Call Set_EAN_Value(eid)
                                        Call Set_EVI_Value(eid)
                                        Call Set_EINCO_Value(eid)
                                        Call Set_EEXCO_Value(eid)
                                    
                                        RefreshOneObj mapp.Document, "ventilation_quality", "GIS_PMCS_VENT_AIRQUALITY", strSQL, 50
                                    End If
                                End If
                            'For Tunnel Air Condition
                            Case "AIR", "RTP":
                                If Not Check_MapGLayers(mapp.Document, "aircon") Is Nothing Then
                                    strSQL = "EQT_ID= '" + eid + "'"
                                    If etp = "AIR" Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                            RefreshOneObj mapp.Document, "aircon", "GIS_PMCS_AIRCON_FAN", strSQL, 100
                                        End If
                                    Else
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                            Call Set_AirCon_TMValue(eid)
                                            RefreshOneObj mapp.Document, "aircon", "GIS_PMCS_AIRCON_TEMP", strSQL, 60
                                        End If
                                    End If
                                End If
                            'For Tunnel Lighting
                            Case "PHO", "BSW", "LLN", "LLS", "LSW", "BLG"
                                strSQL = "EQT_ID= '" + eid + "'"
                                If etp = "PHO" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lighting", "GIS_PMCS_LIGHTING_CONTROL") Then
                                        'RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_CONTROL", strSQL
                                        Refresh_Lighting mapp.Document, "lighting", "GIS_PMCS_LIGHTING_CONTROL", "PHO", strSQL
                                    End If
                                ElseIf etp = "BLG" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHUNIT") Then
                                        'RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHUNIT", strSQL, 60
                                        Refresh_Lighting mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHUNIT", "BLG", strSQL
                                    End If
                                ElseIf etp = "BSW" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHING") Then
                                        'RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHING", strSQL
                                        Refresh_Lighting mapp.Document, "lighting", "GIS_PMCS_LIGHTING_SWITCHING", "BSW", strSQL
                                    End If
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_PMCS_LIGHTING_LOC") Then
                                        'RefreshOneObj mapp.Document, "lus", "GIS_PMCS_LIGHTING_LOC", strSQL, 40, True
                                        Refresh_TunView mapp.Document, "lus", "GIS_PMCS_LIGHTING_LOC", "bsw", strSQL
                                    End If
                                ElseIf etp = "LSW" Then
                                    'RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEDIMLVL", strSQL
                                    'strSQL = "DIM_EQT_ID= '" + eid + "'"
                                    'RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR", strSQL
                                    If Not Get_pfeatureLayer(mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR") Is Nothing Then
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                            'RefreshActView mapp
                                            strSQL = "DIM_EQT_ID= '" + eid + "'"
                                            RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR", strSQL, 60, True
                                        'RefreshRouteEventLayer mapp.Document, "lighting", gisdbpath & "GIS_PMCS_LIGHTING_LINEDIMLVL", "GIS_PMCS_LIGHTING_LINEDIMLVL", "GIS_PMCS_LIGHTING_LINEBAR", _
                                            "DIM_EQT_ID", "EQT_ID", "START_LEVEL", "DIM_LEVEL", "OFFSET"
                                        End If
                                    End If
                                ElseIf etp = "LLN" Or etp = "LLS" Then
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR") Then
                                        RefreshOneObj mapp.Document, "lighting", "GIS_PMCS_LIGHTING_LINEBAR", strSQL, 50, True
                                    End If
                                End If
                            'For Tunnel Drainage
                            Case "TMP", "TMS", "DWP", "DWS", "CLP", "CLS", "GSM" '---Added gsm for TT172---
                                Dim sumpno1 As String
                                sumpno1 = Left(Right(eid, 2), 1)
                                If etp = "GSM" Then
                                    sumpno1 = Right(eid, 1)
                                End If
                                strSQL = "EQT_ID= '" + eid + "'"
                                Select Case sumpno1
                                    Case "1"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            'strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            'RefreshOneObj1 mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_SUMPBAR_1", strSQL, 100
                                            If Not Get_pfeatureLayer(mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_SUMPBAR_1") Is Nothing Then
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                    'RefreshActView mapp
                                                    strSQL = "GISDBO.GIS_PMCS_DRAINAGE_SUMP.EQT_ID= '" + eid + "'"
                                                    RefreshOneObj mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_SUMPBAR_1", strSQL, 2020, True
                                                    'RefreshRouteEventLayer mapp.Document, "drainage_sump1", gisdbpath & "GIS_PMCS_DRAINAGE_SUMP", "GIS_PMCS_DRAINAGE_SUMP_WLEVEL_1", "GIS_PMCS_DRAINAGE_SUMPBAR_1", _
                                                    "EQT_ID", "EQT_ID", "WSTART", "WLEVEL", "OFFSET"
                                                End If
                                            End If
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_PUMP_1") Then
                                                'MsgBox "Refresh: " & eid & "," & etp
                                                RefreshOneObj mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_PUMP_1", strSQL, 100
                                            End If
                                            If etp = "TMP" Then
                                                strSQL = gisdbpath & "GIS_TUN_PUMP_LOC.EQT_ID= '" + eid + "'"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PUMP_LOC") Then
                                                    'RefreshOneObj1 mapp.Document, "lus", "GIS_TUN_PUMP_LOC", strSQL, 100
                                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_PUMP_LOC", "tmp", strSQL
                                                End If
                                            End If
                                                                                ElseIf etp = "GSM" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_GSM_1") Then
                                                'MsgBox "Refresh: " & eid & "," & etp
                                                RefreshOneObj mapp.Document, "drainage_sump1", "GIS_PMCS_DRAINAGE_GSM_1", strSQL, 100
                                            End If
                                        End If
                                    Case "2"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            'strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            'RefreshOneObj1 mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_SUMPBAR_2", strSQL, 100
                                            'MsgBox "Start to refresh sump2"
                                            If Not Get_pfeatureLayer(mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_SUMPBAR_2") Is Nothing Then
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                    'RefreshActView mapp
                                                    strSQL = "GISDBO.GIS_PMCS_DRAINAGE_SUMP.EQT_ID= '" + eid + "'"
                                                    RefreshOneObj mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_SUMPBAR_2", strSQL, 2020, True
                                                    'RefreshRouteEventLayer mapp.Document, "drainage_sump2", gisdbpath & "GIS_PMCS_DRAINAGE_SUMP", "GIS_PMCS_DRAINAGE_SUMP_WLEVEL_2", "GIS_PMCS_DRAINAGE_SUMPBAR_2", _
                                                        "EQT_ID", "EQT_ID", "WSTART", "WLEVEL", "OFFSET1"        '"OFFSET"
                                                End If
                                            End If
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_PUMP_2") Then
                                                RefreshOneObj mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_PUMP_2", strSQL, 100
                                            End If
                                            If etp = "TMP" Then
                                                strSQL = gisdbpath & "GIS_TUN_PUMP_LOC.EQT_ID= '" + eid + "'"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PUMP_LOC") Then
                                                    'RefreshOneObj1 mapp.Document, "lus", "GIS_TUN_PUMP_LOC", strSQL, 100
                                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_PUMP_LOC", "tmp", strSQL
                                                End If
                                            End If
                                                                                ElseIf etp = "GSM" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_GSM_2") Then
                                                'MsgBox "Refresh: " & eid & "," & etp
                                                RefreshOneObj mapp.Document, "drainage_sump2", "GIS_PMCS_DRAINAGE_GSM_2", strSQL, 100
                                            End If
                                        End If
                                    Case "3"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            'strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            'RefreshOneObj1 mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_SUMPBAR_3", strSQL, 100
                                            If Not Get_pfeatureLayer(mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_SUMPBAR_3") Is Nothing Then
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                    'RefreshActView mapp
                                                    strSQL = "GISDBO.GIS_PMCS_DRAINAGE_SUMP.EQT_ID= '" + eid + "'"
                                                    RefreshOneObj mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_SUMPBAR_3", strSQL, 2020, True
                                                    'RefreshRouteEventLayer mapp.Document, "drainage_sump3", gisdbpath & "GIS_PMCS_DRAINAGE_SUMP", "GIS_PMCS_DRAINAGE_SUMP_WLEVEL_3", "GIS_PMCS_DRAINAGE_SUMPBAR_3", _
                                                        "EQT_ID", "EQT_ID", "WSTART", "WLEVEL", "OFFSET2"
                                                End If
                                            End If
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_PUMP_3") Then
                                                RefreshOneObj mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_PUMP_3", strSQL, 100
                                            End If
                                            If etp = "TMP" Then
                                                strSQL = gisdbpath & "GIS_TUN_PUMP_LOC.EQT_ID= '" + eid + "'"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PUMP_LOC") Then
                                                    'RefreshOneObj1 mapp.Document, "lus", "GIS_TUN_PUMP_LOC", strSQL, 100
                                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_PUMP_LOC", "tmp", strSQL
                                                End If
                                            End If
                                                                                ElseIf etp = "GSM" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_GSM_3") Then
                                                'MsgBox "Refresh: " & eid & "," & etp
                                                RefreshOneObj mapp.Document, "drainage_sump3", "GIS_PMCS_DRAINAGE_GSM_3", strSQL, 100
                                            End If
                                        End If
                                    Case "4"
                                        If etp = "TMS" Or etp = "DWS" Or etp = "CLS" Then
                                            'strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            'RefreshOneObj1 mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_SUMPBAR_4", strSQL, 100
                                            If Not Get_pfeatureLayer(mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_SUMPBAR_4") Is Nothing Then
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                    'RefreshActView mapp
                                                    strSQL = "GISDBO.GIS_PMCS_DRAINAGE_SUMP.EQT_ID= '" + eid + "'"
                                                    RefreshOneObj mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_SUMPBAR_4", strSQL, 2020, True
                                                    'RefreshRouteEventLayer mapp.Document, "drainage_sump4", gisdbpath & "GIS_PMCS_DRAINAGE_SUMP", "GIS_PMCS_DRAINAGE_SUMP_WLEVEL_4", "GIS_PMCS_DRAINAGE_SUMPBAR_4", _
                                                        "EQT_ID", "EQT_ID", "WSTART", "WLEVEL", "OFFSET3"
                                                End If
                                            End If
                                        ElseIf etp = "TMP" Or etp = "DWP" Or etp = "CLP" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_PUMP_4") Then
                                                RefreshOneObj mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_PUMP_4", strSQL, 100
                                            End If
                                            If etp = "TMP" Then
                                                strSQL = gisdbpath & "GIS_TUN_PUMP_LOC.EQT_ID= '" + eid + "'"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PUMP_LOC") Then
                                                    'RefreshOneObj1 mapp.Document, "lus", "GIS_TUN_PUMP_LOC", strSQL, 100
                                                    Refresh_TunView mapp.Document, "lus", "GIS_TUN_PUMP_LOC", "tmp", strSQL
                                                End If
                                            End If
                                                                                ElseIf etp = "GSM" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_GSM_4") Then
                                                'MsgBox "Refresh: " & eid & "," & etp
                                                RefreshOneObj mapp.Document, "drainage_sump4", "GIS_PMCS_DRAINAGE_GSM_4", strSQL, 100
                                            End If
                                        End If
                                    Case "5"
                                        If etp = "CLS" Then
                                            'strSQL = gisdbpath & "GIS_PMCS_DRAINAGE_SUMPBAR.EQT_ID= '" + eid + "'"
                                            'RefreshOneObj1 mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_SUMPBAR_5", strSQL, 100
                                            If Not Get_pfeatureLayer(mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_SUMPBAR_5") Is Nothing Then
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                    'RefreshActView mapp
                                                    strSQL = "GISDBO.GIS_PMCS_DRAINAGE_SUMP.EQT_ID= '" + eid + "'"
                                                    RefreshOneObj mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_SUMPBAR_5", strSQL, 2020, True
                                                    'RefreshRouteEventLayer mapp.Document, "drainage_sump5", gisdbpath & "GIS_PMCS_DRAINAGE_SUMP", "GIS_PMCS_DRAINAGE_SUMP_WLEVEL_5", "GIS_PMCS_DRAINAGE_SUMPBAR_5", _
                                                        "EQT_ID", "EQT_ID", "WSTART", "WLEVEL", "OFFSET4"
                                                End If
                                            End If
                                        ElseIf etp = "CLP" Then
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_PUMP_5") Then
                                                RefreshOneObj mapp.Document, "drainage_sump5", "GIS_PMCS_DRAINAGE_PUMP_5", strSQL, 100
                                            End If
                                            strSQL = gisdbpath & "GIS_TUN_PUMP_LOC.EQT_ID= '" + eid + "'"
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_PUMP_LOC") Then
                                                'RefreshOneObj1 mapp.Document, "lus", "GIS_TUN_PUMP_LOC", strSQL, 100
                                                Refresh_TunView mapp.Document, "lus", "GIS_TUN_PUMP_LOC", "clp", strSQL
                                            End If
                                        End If
                                End Select
                            'For Tunnel Fire
                            Case "VDO", "PDO", "PFA", "NFA", "FIR", "BRE", "STA", "MAP", "SAP", "MAPN" '---Added for TT172---
                                strSQL = "EQT_ID= '" + eid + "'"
                                Select Case etp
                                    Case "VDO"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (VDO)") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (VDO)", strSQL, 40
                                        End If
                                    Case "PDO"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (PDO)") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (PDO)", strSQL, 40
                                        End If
                                    Case "PFA"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_STAIRCASE_FAN (PFA)") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_STAIRCASE_FAN (PFA)", strSQL, 50
                                        End If
                                    Case "NFA"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_STAIRCASE_FAN (NFA)") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_STAIRCASE_FAN (NFA)", strSQL, 50
                                        End If
                                    Case "FIR"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_AREA") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_AREA", strSQL
                                        End If
                                    Case "BRE"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (BRE)") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (BRE)", strSQL, 40
                                        End If
                                    Case "STA"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (STA)") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_DOOR_STAIRCASE (STA)", strSQL, 40
                                        End If
                                                                        Case "MAP", "SAP", "MAPN"
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_PANEL_OPE") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_PANEL_OPE", strSQL, 40
                                        End If
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fire", "GIS_PMCS_FIRE_PANEL_FA") Then
                                            RefreshOneObj mapp.Document, "fire", "GIS_PMCS_FIRE_PANEL_FA", strSQL, 40
                                        End If
                                End Select
                            'For Tunnel Power
                            Case "HVP", "DCP", "ANN", "CAS", "NMN", "NMA" '---Added cas, nmn, nma for TT172---
                                'MsgBox "The Equipment does not display on GIS!"
                                
                            Case "LMO", "GEN", "HIP", "HVB", "HVO", "HVF", "LMI", "UVR", "HVM", "ATS", "MTS", "EPO", _
                                    "UPS", "UNB", "UMB", "UPV", "EPU", "BCP", "HIO", "HIV", "HIC", "FPE", "FPP", "LPA", "EPI", "ILF" '---Added epi, ilf for TT172---
                                Dim pw_idtype1 As String, pwno1 As String
                                pwno1 = gFindDigit(eid)
                                If pwno1 = "" Then
                                    'MsgBox "Power EQT_ID is wrong."
                                    Exit Function
                                End If
                                If Not Check_MapGLayers(mapp.Document, "power_measures") Is Nothing Then
                                    Select Case etp
                                        Case "GEN", "HIC", "HIP", "HIV", "HVF"    'For power measures
                                            Set_PowerMeasures (eid)
                                        
                                            strSQL = gisdbpath & "GIS_PMCS_POWER_MEASURES.EQT_ID= '" + eid + "'"
                                            If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                                                RefreshOneObj1 mapp.Document, "power_measures", "GIS_PMCS_POWER_MEASURES", strSQL, 50
                                            End If
                                    End Select
                                Else
                                
                                strSQL = "EQT_ID= '" + eid + "'"
                                'MsgBox "PW No=" & pwno1 & "strSQL:" & strSQL
                                Select Case etp
                                    Case "GEN"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR)", strSQL, 40
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR)", strSQL, 40
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR)", strSQL, 40
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR)", strSQL, 40
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR)", strSQL, 40
                                                End If
                                        End Select
                                        'For Tunnel view refresh
                                        'strSQL = gisdbpath & "GIS_TUN_POWER_LOC.EQT_ID= '" + eid + "' AND " & gisdbpath & "GIS_PMCS_POWER_EQUIP.TYPE='gen'"
                                        strSQL = gisdbpath & "GIS_TUN_POWER_LOC.EQT_ID= '" + eid + "' "
                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_POWER_LOC") Then
                                            'RefreshOneObj1 mapp.Document, "lus", "GIS_TUN_POWER_LOC", strSQL, 100
                                            Refresh_TunView mapp.Document, "lus", "GIS_TUN_POWER_LOC", "gen", strSQL
                                        End If
                                        
                                    Case "LMO", "BCP", "EPO", "HIC", "HIV", "HIP", "HVF", "HVO", "LMI", "ATS", "MTS", "UMB", "HIO", "UNB", "EPI", "ILF"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR)", strSQL, 40
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR)", strSQL, 40
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR)", strSQL, 40
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR)", strSQL, 40
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR)", strSQL, 40
                                                End If
                                        End Select
                                                                                If etp = "HIC" Or etp = "HIV" Or etp = "HIP" Or etp = "HVO" Or etp = "HVF" Or etp = "HIO" Or etp = "ILF" Or etp = "EPI" Then
                                                                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_hv", "GIS_PMCS_POWER_EQUIP_HV (CIR)") Then
                                                                                                RefreshOneObj mapp.Document, "power_hv", "GIS_PMCS_POWER_EQUIP_HV (CIR)", strSQL, 40
                                                                                        End If
                                                                                End If
                                                                                If etp = "ILF" Then
                                                                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_hv", "GIS_PMCS_POWER_LINE_HV") Then
                                                                                                strSQL = "NAME= 'con_of22_if34'"
                                                                                                RefreshOneObj mapp.Document, "power_hv", "GIS_PMCS_POWER_LINE_HV", strSQL, 10
                                                                                                strSQL = "NAME= 'con_of21_if33'"
                                                                                                RefreshOneObj mapp.Document, "power_hv", "GIS_PMCS_POWER_LINE_HV", strSQL, 10
                                                                                        End If
                                                                                End If
                                    Case "HVB"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR2)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (CIR2)", strSQL, 40
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR2)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (CIR2)", strSQL, 40
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR2)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (CIR2)", strSQL, 40
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR2)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (CIR2)", strSQL, 40
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR2)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (CIR2)", strSQL, 40
                                                End If
                                        End Select
                                                                                If etp = "HVB" Then
                                                                                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_hv", "GIS_PMCS_POWER_EQUIP_HV (CIR2)") Then
                                                                                                RefreshOneObj mapp.Document, "power_hv", "GIS_PMCS_POWER_EQUIP_HV (CIR2)", strSQL, 40
                                                                                        End If
                                                                                End If
                                    Case "UVR", "EPU", "UPV"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (RELAY)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (RELAY)", strSQL, 40
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (RELAY)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (RELAY)", strSQL, 40
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (RELAY)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (RELAY)", strSQL, 40
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (RELAY)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (RELAY)", strSQL, 40
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (RELAY)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (RELAY)", strSQL, 40
                                                End If
                                        End Select
                                    Case "HVM"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (Transformer)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (Transformer)", strSQL, 40
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (Transformer)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (Transformer)", strSQL, 40
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (Transformer)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (Transformer)", strSQL, 40
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (Transformer)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (Transformer)", strSQL, 40
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (Transformer)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (Transformer)", strSQL, 40
                                                End If
                                        End Select
                                     Case "UPS"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (ups)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_EQUIP_FB1 (ups)", strSQL, 50
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (ups)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_EQUIP_FB2 (ups)", strSQL, 50
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (ups)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_EQUIP_FB3 (ups)", strSQL, 50
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (ups)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_EQUIP_FB4 (ups)", strSQL, 50
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (ups)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_EQUIP_CB (ups)", strSQL, 50
                                                End If
                                        End Select
                                     Case "FPE"
                                        strSQL = gisdbpath & "GIS_PMCS_POWER_PANEL.EQT_ID= '" + eid + "'"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (emergency_fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (emergency_fan)", strSQL, 35
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (emergency_fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (emergency_fan)", strSQL, 35
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (emergency_fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (emergency_fan)", strSQL, 35
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (emergency_fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (emergency_fan)", strSQL, 35
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (emergency_fan)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (emergency_fan)", strSQL, 35
                                                End If
                                        End Select
                                     Case "FPP"
                                        strSQL = gisdbpath & "GIS_PMCS_POWER_PANEL.EQT_ID= '" + eid + "'"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (fan)", strSQL, 35
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (fan)", strSQL, 35
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (fan)", strSQL, 35
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (fan)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (fan)", strSQL, 35
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (fan)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (fan)", strSQL, 35
                                                End If
                                        End Select
                                     Case "LPA"
                                        strSQL = gisdbpath & "GIS_PMCS_POWER_PANEL.EQT_ID= '" + eid + "'"
                                        Select Case pwno1
                                            Case "1"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (light)") Then
                                                    RefreshOneObj mapp.Document, "power_fb1", "GIS_PMCS_POWER_PANEL_FB1 (light)", strSQL, 35
                                                End If
                                            Case "2"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (light)") Then
                                                    RefreshOneObj mapp.Document, "power_fb2", "GIS_PMCS_POWER_PANEL_FB2 (light)", strSQL, 35
                                                End If
                                            Case "3"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (light)") Then
                                                    RefreshOneObj mapp.Document, "power_fb3", "GIS_PMCS_POWER_PANEL_FB3 (light)", strSQL, 35
                                                End If
                                            Case "4"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (light)") Then
                                                    RefreshOneObj mapp.Document, "power_fb4", "GIS_PMCS_POWER_PANEL_FB4 (light)", strSQL, 35
                                                End If
                                            Case "5"
                                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (light)") Then
                                                    RefreshOneObj mapp.Document, "power_cb", "GIS_PMCS_POWER_PANEL_CB (light)", strSQL, 35
                                                End If
                                        End Select
                                End Select
                                End If
                         End Select
                    End Select
                    
            End Select
        'Case "TE"
        
        Case "TR"
            If params <> 2 Then
                intepret_receivedmsg = False
                Exit Function
            End If
            intepret_receivedmsg = True
            'pMouseCursor.SetCursor 2
           
            Select Case msgsubtype
                Case "POS"
                    'Dim etp As String
                    'Dim eid As String
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    eid = Trim(strmsg)
                    'MsgBox "etp=" & etp & ",eid=" & eid
                    'Debug.Print "etp=" & etp & ",eid=" & eid
                    Call WaitingFor_Refresh
                    
                    Select Case etp
                        Case "WCS"
                            varMyArgs = Array("DETWCS")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                            strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                            ZoomToOneObj1 mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS", strSQL, 1#, 1#
                            'ZoomToScale mapp.Document, 8000
                        Case "FCTDET"                   'For locate FCT DET camera only at open view
                            varMyArgs = Array("FCTDET")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                            strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                            ZoomToOneObj1 mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_FCTDET", strSQL, 1#, 1#, 2866
                        
                        Case "DET", "DTT"
                            strSQL = gisdbpath & "GIS_FELS_TRAFFIC_ATTR.EQT_ID = '" + eid + "'"
                            Dim tEWayCode As Long
                            tEWayCode = Check_CAMLoc("GIS_FELS_TRAFFIC_ATTR", strSQL)
                            'MsgBox "ewcode=" & tewaycode
                            If tEWayCode = 0 Then               'For Tunnel DET TAlert
                                varMyArgs = Array("DCM")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TUNCAM", varMyArgs
                                'ZoomToOneObj mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", strSQL, 1#, 1#
                                Set pFeature = Nothing
                                strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                                SelectOneObj1 mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_DET", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "This Traffic Alert doesn't exist!"
                                End If
                            ElseIf tEWayCode <> -1 Then          'For open expressway DET TAlert
                                varMyArgs = Array("DETWCS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                                strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                                ZoomToOneObj1 mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS", strSQL, 1#, 1#
                                'ZoomToScale mapp.Document, 8000
                            End If
                        Case "SOS"
                            Dim sEWayCode As Long
                            strSQL = gisdbpath & "GIS_SOS_ATTR.EQT_ID = '" + eid + "'"
                            sEWayCode = Check_CAMLoc("GIS_SOS_ATTR", strSQL)
                            'MsgBox "ewcode=" & sewaycode
                            If sEWayCode = 0 Then               'For Tunnel SOS TAlert
                                varMyArgs = Array("SOS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TUNSOS", varMyArgs
                                'ZoomToOneObj mapp.Document, "lus", "GIS_TUN_FELS_TRAFFIC_ATTR", strSQL, 1#, 1#
                                Set pFeature = Nothing
                                strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                                SelectOneObj1 mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_SOS", strSQL, True, pFeatureLayer, pFeature
                                If pFeature Is Nothing Then
                                    MsgBox "This Traffic Alert doesn't exist!"
                                End If
                            ElseIf sEWayCode <> -1 Then          'For open expressway DET TAlert
                                varMyArgs = Array("OTHERS")
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                                strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                                ZoomToOneObj1 mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_SOS", strSQL, 1#, 1#
                                'ZoomToScale mapp.Document, 8000
                            End If
                        Case "UCD"
                            varMyArgs = Array("UCD")
                            strSQL = gdbpath & "TRAFFIC_ALERT.LINK_ID = '" + eid + "'"
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                            
                            PanToOneObj mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_UCD", strSQL, 2866 'Goto level3
                            'ZoomToOneObj1 mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_UCD", strSQL, 1#, 1#
                            'ZoomToScale mapp.Document, 8000
                        Case "AID"
                            varMyArgs = Array("AID")
                            Dim All_AIDLinks As Collection
                            Dim i As Long, oneid As String
                            Set All_AIDLinks = Get_AIDLinks(keep_onemsg)
                            'MsgBox "segmentID=" & eid
                            'MsgBox "All_AIDLinks.count=" & All_AIDLinks.Count
                            If All_AIDLinks.Count > 0 Then
                                pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                                
                                eid = CStr(All_AIDLinks.item(1))
                                'MsgBox "Fisrt.LinkID=" & eid
                                'strSQL = gdbpath & "TRAFFIC_ALERT.SEGMENT_ID = '" + eid + "'"
                                strSQL = gisdbpath & "GIS_CARRIAGEWAY.LINK_ID = " + eid
                                If All_AIDLinks.Count > 1 Then
                                    For i = 2 To All_AIDLinks.Count
                                       oneid = CStr(All_AIDLinks.item(i))
                                       'MsgBox "oneid=" & oneid
                                       strSQL = strSQL & " OR " & gisdbpath & "GIS_CARRIAGEWAY.LINK_ID = " & oneid
                                    Next i
                                End If
                                PanToMultObjs mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_AID", strSQL, 2866
                                
                            Else
                                Call gLogMsgHandler("AID traffic alert location: There are no this segmentID in AID_LINK table for AID traffic alert.")
                            End If
                        Case "EADET" 'For EA DET CAM Traffic Alert - osh
                            strSQL = gisdbpath & "GIS_EA_FELS_ATTR.EQT_ID = '" + eid + "'"
                            varMyArgs = Array("EADET")
                            pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_TALERT", varMyArgs
                            strSQL = gdbpath & "TRAFFIC_ALERT.EQUIP_ID = '" + eid + "'"
                            'strSQL = gdbpath & ".EQT_ID = '" + eid + "'"
                            ZoomToOneObj1 mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_EADET", strSQL, 1#, 1#
                    End Select
                Case "FSH"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    eid = Trim(strmsg)
                    'MsgBox "etp=" & etp & ",eid=" & eid
                    'Dim alertLayer As ILayer
                    Dim alertLayer As IFeatureLayer
                    Dim alertFeature As IFeature
                    Select Case etp
                         Case "WCS"
                            'Set alertLayer = Check_SubLayers(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS") Then
                                    'RefreshOneLayer mapp, alertLayer
                                    strSQL = gisdbpath & "GIS_FELS_TRAFFIC_ATTR.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 30
                                    End If
                                End If
                            End If
                        Case "FCTDET"
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_FCTDET")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_FCTDET") Then
                                    'strSQL = gisdbpath & "GIS_ST_FCT_CAMERA.EQT_ID = '" + eid + "'"
                                    strSQL = gisdbpath & "GIS_ST_CAMERA.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 30
                                    End If
                                End If
                            End If
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "fct_tunnel_cameras", "GIS_FCTUN_TRAFFIC_ALERT_DET")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_tunnel_cameras", "GIS_FCTUN_TRAFFIC_ALERT_DET") Then
                                    'strSQL = gisdbpath & "GIS_ST_FCTUN_CAMERA.EQT_ID = '" + eid + "'"
                                    strSQL = gisdbpath & "GIS_ST_TUN_CAMERA.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 20
                                    End If
                                End If
                            End If
                            
                        Case "DET", "DTT"
                            'Set alertLayer = Check_SubLayers(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_DETWCS") Then
                                    'RefreshOneLayer mapp, alertLayer
                                    strSQL = gisdbpath & "GIS_FELS_TRAFFIC_ATTR.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 30
                                    End If
                                End If
                            End If
                            'Set alertLayer = Check_SubLayers(mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_DET")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_DET")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_DET") Then
                                    'RefreshOneLayer mapp, alertLayer
                                    strSQL = gisdbpath & "GIS_FELS_TRAFFIC_ATTR.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 20
                                    End If
                                End If
                            End If
                            
                        Case "SOS"
                            'Set alertLayer = Check_SubLayers(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_SOS")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_SOS")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_SOS") Then
                                    'RefreshOneLayer mapp, alertLayer
                                    strSQL = gisdbpath & "GIS_SOS_ATTR.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 30
                                    End If
                                End If
                            End If
                            'Set alertLayer = Check_SubLayers(mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_SOS")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_SOS")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "lus", "GIS_TUN_TRAFFIC_ALERT_SOS") Then
                                    'RefreshOneLayer mapp, alertLayer
                                    strSQL = gisdbpath & "GIS_SOS_ATTR.EQT_ID = '" + eid + "'"
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 20
                                    End If
                                End If
                            End If
                        Case "UCD"
                            'Set alertLayer = Check_SubLayers(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_UCD")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_UCD")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_UCD") Then
                                    'RefreshOneLayer mapp, alertLayer
                                    strSQL = gisdbpath & "GIS_CARRIAGEWAY.LINK_ID = " + eid
                                    Set alertFeature = FindFeat_ByAttr(alertLayer, strSQL)
                                    If Not alertFeature Is Nothing Then
                                        grefreshctl.RefreshObj_byBuff mapp.Document, alertLayer, alertFeature, 60
                                    End If
                                End If
                            End If
                        Case "AID"
                            'Set alertLayer = Check_SubLayers(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_AID")
                            Set alertLayer = Get_pfeatureLayer(mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_AID")
                            If Not alertLayer Is Nothing Then
                                If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "traffic_alert", "GIS_TRAFFIC_ALERT_AID") Then
                                    Dim All_AIDLinks1 As Collection
                                    Dim ii As Long, oneid1 As String
                                    Dim pCur As IFeatureCursor, aidEnv As IEnvelope
                                    Set All_AIDLinks1 = Get_AIDLinks(keep_onemsg)
                                    
                                    If All_AIDLinks1.Count > 0 Then
                                        eid = CStr(All_AIDLinks1.item(1))
                                        strSQL = gisdbpath & "GIS_CARRIAGEWAY.LINK_ID = " + eid
                                        'set up strSQL for all AID links
                                        If All_AIDLinks1.Count > 1 Then
                                           For ii = 2 To All_AIDLinks1.Count
                                              oneid1 = CStr(All_AIDLinks1.item(ii))
                                              'MsgBox "oneid1=" & oneid1
                                              strSQL = strSQL & " OR " & gisdbpath & "GIS_CARRIAGEWAY.LINK_ID = " & oneid1
                                           Next ii
                                        End If
                                        'MsgBox strSQL
                                        'Look for envelope of all AID links
                                        Set pCur = Get_FeatCurr(alertLayer, strSQL)
                                        Set aidEnv = Get_EnvByCurr(pCur)
                                        aidEnv.Expand 1.2, 1.2, True
                                        If Not aidEnv Is Nothing Then
                                            grefreshctl.RefreshObj_byExtent mapp.Document, alertLayer, aidEnv
                                        End If
                                    Else
                                        Call gLogMsgHandler("AID traffic alert refresh: There are no this segmentID in AID_LINK table for AID traffic alert.")
                                    End If
                                    'AID traffic alert refresh
                                End If
                            End If
                    End Select
            End Select
        Case "LS"
            'If params <> 2 Then
            '    intepret_receivedmsg = False
            '    Exit Function
            'End If
            intepret_receivedmsg = True
            Select Case msgsubtype
                Case "RGE", "SEL"
                    varMyArgs = Array("SEL")
                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_LUS", varMyArgs
                Case "CLR"
                    Call ClearMapSelection(mapp)
            End Select
        Case "FH"
            intepret_receivedmsg = True
            Select Case msgsubtype
                Case "SCN"
                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                        RefreshActView mapp
                    End If
                Case "FSL"
                    'gintPos = InStr(strmsg, "|")
                    'strmsg = Mid(strmsg, gintPos + 1)
                    'etp = Trim(strmsg)
                    'MsgBox "etp=" & etp
                    Dim fshLayer As ILayer

                    Set fshLayer = Check_MapGLayers(mapp.Document, "speed")     'for refresh Speed
                    If Not fshLayer Is Nothing Then
                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                            'RefreshOneLayer mapp, fshLayer
                            RefreshActView mapp
                        End If
                    End If
                    Set fshLayer = Check_MapGLayers(mapp.Document, "esti_speed")     'for refresh esti Speed
                    If Not fshLayer Is Nothing Then
                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                            'RefreshOneLayer mapp, fshLayer
                            RefreshActView mapp
                        End If
                    End If
                    Set fshLayer = Check_MapGLayers(mapp.Document, "los")     'for refresh LOS
                    If Not fshLayer Is Nothing Then
                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                            'RefreshOneLayer mapp, fshLayer
                            RefreshActView mapp
                        End If
                    End If
                    Set fshLayer = Check_MapGLayers(mapp.Document, "volume")     'for refresh predict volume
                    If Not fshLayer Is Nothing Then
                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                            'RefreshOneLayer mapp, fshLayer
                            RefreshActView mapp
                        End If
                    End If
                    Set fshLayer = Check_MapGLayers(mapp.Document, "predic_speed")     'for refresh predict Speed
                    If Not fshLayer Is Nothing Then
                        If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "", "") Then
                            'RefreshOneLayer mapp, fshLayer
                            RefreshActView mapp
                        End If
                    End If

                Case "FHE"
                    If params <> 3 Then
                        intepret_receivedmsg = False
                        Exit Function
                    End If
                    
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)

                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)

                    Dim sty As String
                    gintPos = InStr(strmsg, "|")
                    sty = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)

                    eid = LCase(Trim(strmsg))
                   
                    'MsgBox "etp=" & etp
                    Select Case etp
                        Case "SYS"
                            Select Case sty
                                Case "0"
                                    strSQL = "SYS_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "syshealth_status", "GIS_SYS_HEALTH_NODE") Then
                                        RefreshOneObj mapp.Document, "syshealth_status", "GIS_SYS_HEALTH_NODE", strSQL, 50
                                    End If
                                Case "1"
                                    strSQL = "CONN_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "syshealth_status", "GIS_SYS_HEALTH_CONN") Then
                                        RefreshOneObj mapp.Document, "syshealth_status", "GIS_SYS_HEALTH_CONN", strSQL, 10, True
                                        'RefreshOneObj mapp.Document, "syshealth_status", "GIS_SYS_HEALTH_CONN", strSQL, 50
                                    End If
                            End Select
                        Case "EMS"
                            Select Case sty
                                Case "0"
                                    strSQL = "SYS_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_NODE") Then
                                        RefreshOneObj mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_NODE", strSQL, 50
                                    End If
                                Case "1"
                                    strSQL = "CONN_ID= '" + eid + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_CONN") Then
                                        RefreshOneObj mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_CONN", strSQL, 10, True
                                        'RefreshOneObj mapp.Document, "emas_network_status", "GIS_EMAS_NETWORK_CONN", strSQL, 50
                                    End If
                            End Select
                        Case "JEYE"
                            Select Case sty
                                Case "0"
                                    strSQL = "SYS_ID= '" + UCase(eid) + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "jeye_health_status", "GIS_JEYE_HEALTH_NODE") Then
                                        RefreshOneObj mapp.Document, "jeye_health_status", "GIS_JEYE_HEALTH_NODE", strSQL, 80
                                    End If
                                Case "1"
                                    strSQL = "CONN_ID= '" + UCase(eid) + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "jeye_health_status", "GIS_JEYE_HEALTH_CONN") Then
                                        'MsgBox strSQL
                                        RefreshOneObj mapp.Document, "jeye_health_status", "GIS_JEYE_HEALTH_CONN", strSQL, 13, True
                                    End If
                            End Select
                        Case "FCT"              '-------For FCT Health Status refresh-----------------
                            Select Case sty
                                Case "0"
                                    strSQL = "SYS_ID= '" + UCase(eid) + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_health_status", "GIS_ST_FCTHEALTH_NODE") Then
                                        RefreshOneObj mapp.Document, "fct_health_status", "GIS_ST_FCTHEALTH_NODE", strSQL
                                    End If
                                Case "1"
                                    strSQL = "CONN_ID= '" + UCase(eid) + "'"
                                    If Check_RefreshConditions(msgstatus, keep_onemsg, mapp.Document, "fct_health_status", "GIS_ST_FCTHEALTH_CONN") Then
                                        'MsgBox strSQL
                                        RefreshOneObj mapp.Document, "fct_health_status", "GIS_ST_FCTHEALTH_CONN", strSQL, 13, True
                                    End If
                            End Select
                    End Select
            End Select
        Case "SM"
            'If params <> 2 Then
            '    intepret_receivedmsg = False
            '    Exit Function
            'End If
            intepret_receivedmsg = True
            'pMouseCursor.SetCursor 2
            Select Case msgsubtype
                Case "SIM"
                    Set simConn = OpenGeoDB(gsimDBfileDir)
                    'MsgBox "Start clear LUS and VMS"
                    Call UpdateDB_ClearLUS(simConn)               'Clear all status
                    'MsgBox "Finish clear LUS"
                    'Call UpdateDB_ClearVMS_msg(simConn)           'Clear all VMS Message, no need for Full Graphic
                    'Call Clear all Full Graphic image
                    Refresh_LayerSym_Extent mapp.Document, "tunnel_simulation", "GIS_SIM_TUN_VMS_MSG", False, "EMASPP", "clear.emf"
                    
                    'CCM will delete all images in folder C:\tt0103\GIS\Res\AVMS\PPSIM folder before each SIM
                    'MsgBox "Finish clear"
                    'simConn.Close
                    'Set simConn = Nothing
                    
                    varMyArgs = Array("SIM")
                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_SimulationLUS", varMyArgs
                    mapp.StatusBar.Message(0) = "Opening Simulation View......"
                    'pDoc.ActiveView.Refresh
                    'MsgBox "Start to update LUS"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    gStrSimulation = strmsg
                    
                    If gStrSimulation = "" Then
                        simConn.Close
                        Set simConn = Nothing
                        
                        gSimStop_flag = True
                        Call Start_SimTimer(1000)
                     Else
                        gSimStop_flag = False
                        Call WaitingFor_Refresh
                        'Call Start_SimTimer(1000)
                        Call Process_Simulation(mapp)
                     End If
                Case "FCT"                      '-------For FCT Tunnel Simulation----
                    Set gST_simConn = OpenGeoDB(gstsim_DBfileDir)
                    'MsgBox "Start clear LUS and VMS"
                    Call UpdateDB_ClearFCTLUS(gST_simConn)               'Clear all status
                    'MsgBox "Finish clear LUS"
                    Call UpdateDB_ClearFCTVMS_msg(gST_simConn)           'Clear all VMS Message
                    varMyArgs = Array("SIM")
                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_FCTSimulation", varMyArgs
                    mapp.StatusBar.Message(0) = "Opening FCT Simulation View......"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    gStrSimulation = strmsg
                    
                    If gStrSimulation = "" Then
                        gST_simConn.Close
                        Set gST_simConn = Nothing
                        gSimStop_flag = True
                        Call Start_SimTimer(1000)
                     Else
                        gSimStop_flag = False
                        Call WaitingFor_Refresh
                        'Call Process_FCTSimulation(mapp)
                        Call Process_STSimulation(mapp, "FCT")
                     End If
                 Case "WVT"                      '-------For WVT Tunnel Simulation----
                    Set gST_simConn = OpenGeoDB(gstsim_DBfileDir)
                    'MsgBox "Start clear LUS and VMS"
                    Call UpdateDB_ClearSTLUS(gST_simConn)               'Clear all status
                    'MsgBox "Finish clear LUS"
                    Call UpdateDB_ClearSTVMS_msg(gST_simConn)           'Clear all VMS Message
                    varMyArgs = Array("SIM")
                    pVbaApp.RunVBAMacro "Normal", "ThisDocument", "ZoomTo_WVTSimulation", varMyArgs
                    mapp.StatusBar.Message(0) = "Opening WVT Simulation View......"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    gStrSimulation = strmsg
                    
                    If gStrSimulation = "" Then
                        gST_simConn.Close
                        Set gST_simConn = Nothing
                        gSimStop_flag = True
                        Call Start_SimTimer(1000)
                     Else
                        gSimStop_flag = False
                        Call WaitingFor_Refresh
                        Call Process_STSimulation(mapp, "WVT")
                     End If
            End Select
        Case "UP"
            If params <> 1 Then
                intepret_receivedmsg = False
                'MsgBox "parameter problems for UP"
                Exit Function
            End If
            intepret_receivedmsg = True
            gintPos = InStr(strmsg, "|")
            strmsg = Mid(strmsg, gintPos + 1)
            etp = Trim(strmsg)
            
            Select Case msgsubtype
                Case "TOC"
                    If etp = "0" Then               'Disable TOC button
                        varMyArgs = Array("0")
                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "Toggle_TOCButton", varMyArgs
                    Else                            'Enable TOC button
                        varMyArgs = Array("1")
                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "Toggle_TOCButton", varMyArgs
                    End If
                            
                Case "HIS"
                    If etp = "0" Then               'Disable to view history data
                        
                    Else                            'Enable to view history data
                        
                    End If
                Case "PRE"
                    'MsgBox "PRE: etp=" & etp
                    If etp = "0" Then               'Disable predict speed and volume buttons
                        varMyArgs = Array("0")
                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "Toggle_PredictButtons", varMyArgs
                    Else                            'Enable predict speed and volume buttons
                        varMyArgs = Array("1")
                        pVbaApp.RunVBAMacro "Normal", "ThisDocument", "Toggle_PredictButtons", varMyArgs
                    End If
                
            End Select
            
    End Select
    'Call gLogMsgHandler("Exit intepret Func.")
    Set pVbaApp = Nothing
    Set mapp = Nothing
    Exit Function
    
ErrHandler:
    intepret_receivedmsg = False
    'MsgBox "intepret_receivedmsg-" & Err.Description
    
    Call gErrorHandler("intepret_receivedmsg-", Err.Description)
    Resume Next
End Function
Public Function CalculateParams(rcvstr As String) As Integer
On Error Resume Next
    Dim tmpstr As String
    Dim gintP As Integer
    Dim pnum As Integer
    tmpstr = rcvstr
    pnum = 0
    gintP = InStr(tmpstr, "|")
    Do While (gintP > 0)
        tmpstr = Mid(tmpstr, gintP + 1)
        pnum = pnum + 1
        gintP = InStr(tmpstr, "|")
    Loop
    CalculateParams = pnum
End Function
Public Function ChkConnection_ToCCM() As Boolean
On Error GoTo ErrHandler
    If blankfrm.Winsock1.State = sckConnected Then
        'MsgBox The connection is still ok."
        ChkConnection_ToCCM = True
    Else
        'MsgBox "The sockect is not connected."
        ChkConnection_ToCCM = False
        If blankfrm.Winsock1.State = sckClosed Then
            'Debug.Print "Connecting to CCM......"
            Call gWinsockConnect
        Else
            blankfrm.Winsock1.Close
            Call gWinsockConnect
        End If
    End If
    Exit Function
    
ErrHandler:
    Call gErrorHandler("Reconnection_ToCCM- ", Err.Description)
    Resume Next
End Function
Public Function sent_message(SendingData As String)
On Error GoTo ErrHandler
    If blankfrm.Winsock1.State = sckConnected Then
        'MsgBox "The sockect is OK."
        blankfrm.Winsock1.SendData SendingData
    Else
        'MsgBox "The sockect is not connected."
        If blankfrm.Winsock1.State = sckClosed Then
            'Debug.Print "Connecting to CCM......"
            Call gWinsockConnect
        Else
            blankfrm.Winsock1.Close
            Call gWinsockConnect
        End If
        
        'If blankfrm.Winsock1.State = sckConnected Then
            'blankfrm.Winsock1.SendData SendingData
        'Else
        '    MsgBox "The Server cann't be connected."
        'End If
        unsent_messageData = SendingData
        reconnect_flag = True
    End If
    'MsgBox "The Data sent to CCM."
'    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
'    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Data sent_message - " & SendingData
'    'MsgBox "The Data sent to CCM."
'    Close #1
    Call gLogMsgHandler("Data sent_message - " & SendingData)
    Exit Function
    
ErrHandler:
    Call gErrorHandler("sent_message-", Err.Description)
    Resume Next
End Function

Public Function Send_messageEQ_CTL(ect As String, etp As String, eid As String)
On Error GoTo ErrHandler
    Dim SendingData As String
    SendingData = Trim(ect) & "|" & Trim(etp) & "|" & Trim(eid) & vbCr
    
    gstrLen = gGetStrLen(SendingData)
    SendingData = Chr(STX) & "EQ" & ":" & Format(Now, "ddmmyyhhmmss") & ":" & gstrLen & ":" & "CTL" & "|" & SendingData
    Call sent_message(SendingData)
'    Debug.Print SendingData
    Exit Function
    
ErrHandler:
    Call gErrorHandler("Send_messageEQ_CTL-", Err.Description)
End Function
Public Function Send_messagePP_SIM()
On Error GoTo ErrHandler
    Dim SendingData As String
    Dim lusstr As String, wtyp As String
        
    wtyp = "SIM"
    lusstr = ""
    SendingData = Trim(lusstr) & vbCr
    gstrLen = gGetStrLen(SendingData) - 1
    'MsgBox "Len=" & gstrLen
    SendingData = Chr(&H2) & "PP" & ":" & Format(Now, "ddmmyyhhmmss") & ":" & gstrLen & ":" & wtyp & SendingData
       
    Call sent_message(SendingData)
    'Debug.Print SendingData
    Exit Function
    
ErrHandler:
    Call gErrorHandler("Send_messageEQ_CTL-", Err.Description)
End Function
Public Function gGetStrLen(strText As String) As String

    On Error GoTo ErrHandler
    
    Dim strLen As String
    Dim intLen As Integer
    
    intLen = Len(Trim(strText)) + 26
    strLen = String(4 - Len(Trim(Str(intLen))), "0") & Trim(Str(intLen))
    gGetStrLen = strLen
    
'    MsgBox gGetStrLen

    Exit Function
    
ErrHandler:
    Call gErrorHandler("gGetStrLen-" & strText, Err.Description)

End Function
Public Function gFindDigit(strText As String) As String
On Error GoTo ErrHandler
    Dim strdig As String
    Dim intLen As Integer, i As Integer
    
    gFindDigit = ""
    intLen = Len(Trim(strText))
    'MsgBox "idstr=" & strText & ",len=" & intLen
    For i = 1 To intLen - 1
        strdig = Mid(strText, i, 1)
        'MsgBox "strdig=" & strdig
        If IsNumeric(strdig) Then
            'MsgBox "strdig is a Digit."
            gFindDigit = strdig
            Exit For
        End If
    Next i
    Exit Function
    
ErrHandler:
    Call gErrorHandler("Globals.gFindDigit-" & strText, Err.Description)

End Function
Public Function gErrorHandler(strErrMsg As String, ByVal strErrDesc As String)
On Error Resume Next

    Call gOpenLog
    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error(1) - " & strErrMsg & ": "
    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error(2) - " & strErrDesc
    Close #1

    'Dim msgResult As Variant
    'msgResult = MsgBox(strErrDesc, vbCritical, gconstStrAppTitle)
    Resume Next

End Function
Public Function gLogMsgHandler(strLogMsg As String)
On Error Resume Next
    Call gOpenLog
    Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
    Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), strLogMsg
    Close #1
    
End Function

Public Sub SelectOneObj(pMxDoc As IMxDocument, groupname As String, layername As String, wclause As String, hlight_flag As Boolean, _
        ByRef pFeatureLayer As esriCore.IFeatureLayer, ByRef pFeature As esriCore.IFeature)
On Error GoTo ErrorHandler
    Dim pActiveView As IActiveView
    Dim pMap As IMap, lLoop As Long
    Dim pFeatureSelection As IFeatureSelection
    Dim pQueryFilter As IQueryFilter
    
    Set pMap = pMxDoc.FocusMap
    Set pActiveView = pMap
    Set pFeatureLayer = Nothing
    Set pFeature = Nothing
    
        gLogMsgHandler ("Finding layer [" + groupname + "][" + layername + "]")
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    If pFeatureLayer Is Nothing Then
      gLogMsgHandler ("Don't Find feature Layer you wanted")
      Exit Sub
    End If
    Set pFeatureSelection = pFeatureLayer
    Set pQueryFilter = New QueryFilter
    pQueryFilter.whereClause = wclause
    gLogMsgHandler (pQueryFilter.whereClause)
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'MsgBox "step1"
    pFeatureSelection.SelectFeatures pQueryFilter, esriSelectionResultNew, False
    'MsgBox "step2"
    If hlight_flag Then
        pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    End If
    
    Dim pEnumFeat As IEnumFeature
    Dim pEnvelope As IEnvelope
    Dim pArea As IArea
    Set pEnumFeat = pMap.FeatureSelection
    
    pEnumFeat.Reset
    Set pFeature = pEnumFeat.Next
    
'    If pFeature Is Nothing Then
'        MsgBox "No this Feature!"
'    Else
'         MsgBox "Got this Feature!"
'    End If
    Exit Sub
  
ErrorHandler:
    'MsgBox "Globals: SelectOneObj: " & Err.Description
    Resume Next
End Sub
Public Sub ZoomToOneObj(pMxDoc As IMxDocument, groupname As String, layername As String, wclause As String, _
    dx As Double, dy As Double, Optional ratio As Double = 8000)       '90700
On Error GoTo ErrorHandler
  Dim pActiveView As IActiveView
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Dim pFeature As IFeature
  Dim pFeatureSelection As IFeatureSelection
  Dim pQueryFilter As IQueryFilter
  Dim pEnvelope As IEnvelope
  Dim pArea As IArea
  'First hightlight the selected Feature
  Set pMap = pMxDoc.FocusMap
  Set pActiveView = pMap
    
  SelectOneObj pMxDoc, groupname, layername, wclause, False, pFeatureLayer, pFeature
  'pMap.ClearSelection
  'SelectOneObj pMxDoc, groupname, layername, wclause, True, pFeatureLayer, pFeature
    
  If pFeature Is Nothing Then
        If groupname = "traffic_alert" Then
            MsgBox "This Traffic Alert doesn't exist!"
        ElseIf groupname = "ir_display" Then
            MsgBox "This IR doesn't exist!"
        Else
            MsgBox "This Equipment doesn't exist!"
        End If
        Exit Sub
  End If
  
  pMap.MapScale = ratio         ' First zoom to a scale
  
  Set pEnvelope = pFeature.Shape.Envelope.Envelope
  If pEnvelope.Width = 0 Or pEnvelope.Height = 0 Then
    ' If we have a point, use the current extent and simply pan over to the point
    Set pEnvelope = pActiveView.Extent
    Set pArea = pFeature.Shape.Envelope
    pEnvelope.CenterAt pArea.Centroid
    'MsgBox "It is point"
  Else
    'MsgBox "It is not point"
    pEnvelope.Expand dx, dy, True
  End If

  'Set new extent and refresh the display
  pActiveView.Extent = pEnvelope
 
  'Call ClearFshBuffer(gRefresh_cmds)
  'pActiveView.Refresh
  
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'Set pMxDoc.ActiveView = pActiveView
  grefreshctl.Map_GlobalRefresh pMxDoc
    
  'pMap.ClearSelection
  Exit Sub
ErrorHandler:
  'MsgBox "Globals: ZoomToOneObj: " & Err.Description
  Resume Next
End Sub

Public Sub SelectOneObj1(pDoc As IMxDocument, groupname As String, layername As String, wclause As String, hlight_flag As Boolean, _
        ByRef m_pFLayer As esriCore.IFeatureLayer, ByRef pFeature As esriCore.IFeature)
On Error GoTo ErrorHandler
     Dim pMap As IMap, lLoop As Long, lNum As Long
     Dim pdGpLayer As esriCore.ICompositeLayer
     Dim pActiveView As IActiveView
     Dim Player As ILayer
     Dim dCount As Long
     Set pMap = pDoc.FocusMap
     Set pActiveView = pMap
     Set m_pFLayer = Nothing
     Set pFeature = Nothing
    
     Set m_pFLayer = Get_pfeatureLayer(pDoc, groupname, layername)
     If m_pFLayer Is Nothing Then
      'MsgBox "Don't Find feature Layer you wanted"
        Exit Sub
     End If
          
     Dim pDisTable As IDisplayTable
     Dim pTable As ITable
     Dim pFeatureClass As IFeatureClass
     Dim pSelectionSet As ISelectionSet
    
     Set pDisTable = m_pFLayer
     Set pFeatureClass = pDisTable.DisplayTable
     Set pTable = pFeatureClass
     If pTable Is Nothing Then
         MsgBox "The Layer is not joined"
     End If
     Dim pScratchWorkspace As IWorkspace
     Dim pScratchWorkspaceFactory As IScratchWorkspaceFactory
     Set pScratchWorkspaceFactory = New ScratchWorkspaceFactory
     Set pScratchWorkspace = pScratchWorkspaceFactory.DefaultScratchWorkspace
     Dim pQueryFilter As IQueryFilter
     Set pQueryFilter = New QueryFilter
     'pQueryFilter.WhereClause = gisdbpath & "GIS_VMS_ATTR.EQT_ID='amvms_v104'"
     pQueryFilter.whereClause = wclause
     Set pSelectionSet = pFeatureClass.Select(pQueryFilter, esriSelectionTypeHybrid, esriSelectionOptionNormal, pScratchWorkspace)
     'MsgBox "Count=" & pSelectionSet.Count
     
     'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
     pMap.ClearSelection
     
     Dim pFeatureSelection As IFeatureSelection
     Set pFeatureSelection = m_pFLayer
     Set pFeatureSelection.SelectionSet = pSelectionSet
     
     If hlight_flag Then
       pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
     End If
     'MsgBox "pCount=" & pFeatureSelection.SelectionSet.Count
     'Pan to oblect
     Dim pEnumFeat As IEnumFeature
     Set pEnumFeat = pMap.FeatureSelection
     pEnumFeat.Reset
     Set pFeature = pEnumFeat.Next
        
     Set pEnumFeat = Nothing
     
     Set pMap = Nothing
     Set pdGpLayer = Nothing
     Set pActiveView = Nothing
     Set Player = Nothing
  
     Set pDisTable = Nothing
     Set pTable = Nothing
     Set pFeatureClass = Nothing
     Set pSelectionSet = Nothing
     
     Set pScratchWorkspace = Nothing
     Set pScratchWorkspaceFactory = Nothing
     Set pQueryFilter = Nothing
     Set pFeatureSelection = Nothing
  Exit Sub
  
ErrorHandler:
  'MsgBox "Globals: SelectOneObj1: " & Err.Description
  Resume Next
End Sub
Public Sub FindOneObj_FromFC(fcalssname As String, wclause As String, ByRef pFeature As esriCore.IFeature)
On Error GoTo ErrorHandler
     Dim pCur As IFeatureCursor
     Dim pQueryFilter As IQueryFilter
     Set pQueryFilter = New QueryFilter
     Set pFeature = Nothing
     
     pQueryFilter.whereClause = wclause
     Dim pExpFC As IFeatureClass
'     If gfallback_flag Then
'         Set pExpFC = OpenGEOFeatureClass(gfbackDBfileDir, fcalssname)
'     Else
         Set pExpFC = OpenSDEFeatureClass("GISDBO." & fcalssname, gisdbopr_user, gisdbopr_password)
         
'     End If
    
     Set pCur = pExpFC.Search(pQueryFilter, False)
     Set pFeature = pCur.NextFeature
          
     Set pQueryFilter = Nothing
     Set pExpFC = Nothing
     Set pCur = Nothing
  Exit Sub
  
ErrorHandler:
  'MsgBox "Globals: FindOneObj_FromFC: " & Err.Description
  Resume Next
End Sub
Public Function Check_CAMLoc(fcname As String, wclause As String) As Long
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    
    Check_CAMLoc = -1
    
    FindOneObj_FromFC fcname, wclause, pFeature
    If pFeature Is Nothing Then Exit Function
    Check_CAMLoc = pFeature.Value(pFeature.Fields.FindField("EWAY_CODE"))
    
    Exit Function
ErrorHandler:
    'MsgBox "Globals---Check_CAMLoc: " & Err.Description
    Resume Next
End Function
Public Function Check_VMSDir(fcname As String, wclause As String) As Long
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    
    Check_VMSDir = -1
    
    FindOneObj_FromFC fcname, wclause, pFeature
    If pFeature Is Nothing Then Exit Function
    Check_VMSDir = pFeature.Value(pFeature.Fields.FindField("DIR"))
    
    Exit Function
ErrorHandler:
    'MsgBox "Globals---Check_VMSDir: " & Err.Description
    Resume Next
End Function
Public Sub ZoomToOneObj1(pDoc As IMxDocument, groupname As String, layername As String, wclause As String, _
    dx As Double, dy As Double, Optional ratio As Double = 8000)       '90700
On Error GoTo ErrorHandler
    Dim pMap As IMap
    Dim pActiveView As IActiveView
    Dim pEnvelope As IEnvelope
    Dim pArea As IArea
    Dim m_pFLayer As IFeatureLayer
    Dim pFeature As IFeature
     
    Set pMap = pDoc.FocusMap
    Set pActiveView = pMap
    
    SelectOneObj1 pDoc, groupname, layername, wclause, False, m_pFLayer, pFeature
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    'SelectOneObj1 pDoc, groupname, layername, wclause, True, m_pFLayer, pFeature
    
    If pFeature Is Nothing Then
      'MsgBox "Don't find any feature"
      If groupname = "traffic_alert" Then
            MsgBox "This Traffic Alert doesn't exist!"
      Else
            MsgBox "This Equipment doesn't exist!"
      End If
      Exit Sub
    Else
      'MsgBox "Find this feature"
    End If
    
    pMap.MapScale = ratio           'First Zoom To a Scale
    
    Set pEnvelope = pFeature.Shape.Envelope.Envelope
    If pEnvelope.Width = 0 Or pEnvelope.Height = 0 Then
      Set pEnvelope = pActiveView.Extent
      Set pArea = pFeature.Shape.Envelope
      pEnvelope.CenterAt pArea.Centroid
      'MsgBox "It is point"
    Else
      'MsgBox "It is not point"
      pEnvelope.Expand dx, dy, True
    End If
    
    'Set new extent and refresh the display
    pActiveView.Extent = pEnvelope
    
    'Call ClearFshBuffer(gRefresh_cmds)
    'pActiveView.Refresh
    
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'Set pDoc.ActiveView = pActiveView
    grefreshctl.Map_GlobalRefresh pDoc
      
    
    Exit Sub
ErrorHandler:
    'MsgBox "Globals: ZoomToOneObj1: " & Err.Description
    Resume Next
End Sub

Public Sub RefreshOneLayer(pApp As IApplication, Player As ILayer, Optional remove As String)
On Error Resume Next
  If (TypeOf pApp Is IMxApplication) Then
    Dim pMxDoc As IMxDocument
    Set pMxDoc = pApp.Document
    'Dim Player As ILayer
    'Set Player = pFeatLayer
    
    'pMxDoc.ActiveView.FocusMap.ClearSelection
    'pMxDoc.ActiveView.PartialRefresh esriDPGeography, Player, Nothing
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    If IsMissing(remove) Or remove = "" Or IsEmpty(remove) Then gremovemsg_flag = False
    grefreshctl.Map_LayerRefresh pMxDoc, Player
    'Set refreshctl = Nothing
    If IsMissing(remove) Or remove = "" Or IsEmpty(remove) Then gremovemsg_flag = False
    
    Set pMxDoc = Nothing
  End If
End Sub
Public Sub RefreshActView(pApp As IApplication)
On Error Resume Next
  'If (TypeOf pApp Is IMxApplication) Then
    'Dim refreshctl As clsRefreshEvent
    Dim pMxDoc As IMxDocument
    Set pMxDoc = pApp.Document
    'Dim Player As ILayer
    'Set Player = pFeatLayer
    'pMxDoc.ActiveView.PartialRefresh esriDPGeography, Player, Nothing
    'pMxDoc.ActiveView.FocusMap.ClearSelection
    'pMxDoc.ActiveView.Refresh
    'Set refreshctl = New clsRefreshEvent
    grefreshctl.Map_GlobalRefresh pMxDoc
    'Set refreshctl = Nothing
    'Set pMxDoc = Nothing
  'End If
End Sub
Public Sub RefreshSelect(pMxDoc As IMxDocument)
On Error Resume Next
    If grefshing_flag Then Call WaitingFor_Refresh
    'grefreshctl.Map_GlobalRefresh pMxDoc
    grefreshctl.Map_SelectRefresh pMxDoc
End Sub
Public Sub RefreshSelectObj(pApp As IApplication)
On Error Resume Next
    Dim pMxDoc As IMxDocument
    Set pMxDoc = pApp.Document
    If grefshing_flag Then Call WaitingFor_Refresh
    grefreshctl.Map_GlobalRefresh pMxDoc
    
End Sub

Public Sub RefreshActViewByDoc(pMxDoc As IMxDocument) ' applicable when PAN/ZOOM in open view
    '*** refresh EA VMS Msg and PGS VMS Msg image symbol - osh
    Refresh_LayerSym_Extent pMxDoc, "ea_vmsmsg_display", "GIS_EA_VMS_MSG", False, "EA"
    Refresh_LayerSym_Extent pMxDoc, "pgs_vmsmsg_display", "GIS_PGS_VMS_MSG", False, "PGS"
    '***
    '*** refresh MCE VMS Msg image symbol in open view - osh
    Refresh_LayerSym_Extent pMxDoc, "mce_open_vms_msg", "GIS_MCE_OPEN_AVMM_MSG", False, "KPE/MCE"
    Refresh_LayerSym_Extent pMxDoc, "mce_open_vms_msg", "GIS_MCE_OPEN_EVMM_MSG", False, "KPE/MCE"
    Refresh_LayerSym_Extent pMxDoc, "mce_open_vms_msg", "GIS_MCE_OPEN_TIDM_MSG", False, "KPE/MCE"
    Refresh_LayerSym_Extent pMxDoc, "mce_open_vms_msg", "GIS_MCE_OPEN_MVMS_MSG", False, "KPE/MCE"
    '***
    '*** refresh EMAS VMS Msg image symbol - zy
    Refresh_LayerSym_Extent pMxDoc, "vmsmsg_display", "GIS_VMS_ATTR_MSG", False, "EMAS"
    '***
     grefreshctl.Map_GlobalRefresh pMxDoc
End Sub

'Public Sub RefreshActViewByDocMCETun(pMxDoc As IMxDocument) ' not called??
'On Error GoTo ErrorHandler
'    '*** refresh MCE VMS Msg in TUN image symbol - to trigger thus refresh when socket msg received for msg update
'    '*** to refresh MCE TUN eqt status
'    Refresh_LayerSym_Extent pMxDoc, "mce_tun_vms", "GIS_MCE_TUN_AVMM_MSG", , "KPE/MCE"
'    Refresh_LayerSym_Extent pMxDoc, "mce_tun_vms", "GIS_MCE_TUN_EVMM_MSG", , "KPE/MCE"
'    Refresh_LayerSym_Extent pMxDoc, "mce_tun_vms", "GIS_MCE_TUN_TIDM_MSG", , "KPE/MCE"
'    Refresh_LayerSym_Extent pMxDoc, "mce_tun_vms", "GIS_MCE_MVMS_MSG", , "KPE/MCE"
'    '***
'     grefreshctl.Map_GlobalRefresh pMxDoc
'Exit Sub
'ErrorHandler:
'    'MsgBox "Globals---RefreshActViewByDocMCETun: " & Err.Description
'    Resume Next
'End Sub

Public Sub Refresh_KPEMCETunView(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, wclause As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
    'MsgBox wclause
    If pFeature Is Nothing Then
        'MsgBox "Don't find Feat refreshed."
        Exit Sub
    End If
    Set tmpvent = New Envelope
'    MsgBox "..." & etype & "..."
    Select Case UCase(etype)
        Case "AIDC" Or "MIDC" 'KPE or MCE
             'MsgBox "Start refresh AIDC in Tunnel"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "CCTC" 'KPE or MCE
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "BARRIER"  'KPE or MCE
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 30
        Case "TFS"  'KPE or MCE
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "KPELUS" Or "MCELUS"   'KPE or MCE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
                        
            tmpvent.XMin = cPoint.X - 60
            tmpvent.XMax = cPoint.X + 60
            tmpvent.YMin = cPoint.Y - 60
            tmpvent.YMax = cPoint.Y + 60
            'MsgBox "Ready to refresh a LUS"
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "AVMS" 'KPE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TUN_AVMS" Then
                tmpvent.XMin = cPoint.X - 120
                tmpvent.XMax = cPoint.X + 120
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 940
                tmpvent.YMin = cPoint.Y - 750
                tmpvent.YMax = cPoint.Y + 100
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                       
        Case "EVMS" 'KPE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TUN_EVMS" Then
                tmpvent.XMin = cPoint.X - 120
                tmpvent.XMax = cPoint.X + 120
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 940
                tmpvent.YMin = cPoint.Y - 750
                tmpvent.YMax = cPoint.Y + 100
            End If
            'MsgBox "Start to refresh EVMS in KPE Tunnel view"
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
       
       Case "TVMS"  'KPE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TVMS" Then
                tmpvent.XMin = cPoint.X - 170
                tmpvent.XMax = cPoint.X + 170
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 70
                tmpvent.XMax = cPoint.X + 1300
                tmpvent.YMin = cPoint.Y - 480
                tmpvent.YMax = cPoint.Y + 100
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
       
       Case "TLED" 'KPE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TLED" Then
                tmpvent.XMin = cPoint.X - 200
                tmpvent.XMax = cPoint.X + 200
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 20
                tmpvent.XMax = cPoint.X + 1100
                tmpvent.YMin = cPoint.Y - 150
                tmpvent.YMax = cPoint.Y + 130
                'MsgBox "Refersh TLED Message..."
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        
        Case "TCLM" 'MCE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_MCE_TCL" Then
                tmpvent.XMin = cPoint.X - 200
                tmpvent.XMax = cPoint.X + 200
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 20
                tmpvent.XMax = cPoint.X + 1100
                tmpvent.YMin = cPoint.Y - 150
                tmpvent.YMax = cPoint.Y + 130
                'MsgBox "Refersh TLED Message..."
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "VSL"    'KPE
'            MsgBox "VSL, " & layername
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_VSL" Then
                tmpvent.XMin = cPoint.X - 60
                tmpvent.XMax = cPoint.X + 60
                tmpvent.YMin = cPoint.Y - 60
                tmpvent.YMax = cPoint.Y + 60
            Else
                tmpvent.XMin = cPoint.X - 70
                tmpvent.XMax = cPoint.X + 300
                tmpvent.YMin = cPoint.Y - 510
                tmpvent.YMax = cPoint.Y + 100
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        
        Case "VSLM"    'MCE
'            MsgBox "VSLM, " & layername
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_MCE_VSLM" Then
                tmpvent.XMin = cPoint.X - 60
                tmpvent.XMax = cPoint.X + 60
                tmpvent.YMin = cPoint.Y - 60
                tmpvent.YMax = cPoint.Y + 60
            Else
                MsgBox "Pt X: " & cPoint.X & " Y: " & cPoint.Y
                tmpvent.XMin = cPoint.X - 70 ' 1000 '70
                tmpvent.XMax = cPoint.X + 300 ' 1000  '300
                tmpvent.YMin = cPoint.Y - 510 '1500  '510
                tmpvent.YMax = cPoint.Y + 100 ' 1000  '100
                MsgBox "Env XMin: " & tmpvent.XMin & " XMax: " & tmpvent.XMax & " YMin: " & tmpvent.YMin & " YMax: " & tmpvent.YMax
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "TID"  'KPE
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TUN_TID" Then
                tmpvent.XMin = cPoint.X - 120
                tmpvent.XMax = cPoint.X + 120
                tmpvent.YMin = cPoint.Y - 80
                tmpvent.YMax = cPoint.Y + 80
                'MsgBox "Start to refresh TID in KPE Tunnel view"
            Else
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 1000
                tmpvent.YMin = cPoint.Y - 650
                tmpvent.YMax = cPoint.Y + 120
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "AVMM" Or "EVMM" Or "MVMS" Or "TIDM"   'MCE full graphic VMS msg
            Refresh_LayerSym_Extent pMxDoc, groupname, layername, False, "KPE/MCE"
            grefreshctl.Map_GlobalRefresh pMxDoc
    End Select
    'Set refreshctl = Nothing
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_KPEMCETunView: " & Err.Description
    Resume Next
End Sub

Public Sub Refresh_KPETunView(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, wclause As String)
On Error GoTo ErrorHandler 'to remove??
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
    'MsgBox wclause
    If pFeature Is Nothing Then
        'MsgBox "Don't find Feat refreshed."
        Exit Sub
    End If
    Set tmpvent = New Envelope
    Select Case UCase(etype)
        Case "AIDC"
             'MsgBox "Start refresh AIDC in Tunnel"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "CCTC"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "BARRIER"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 30
        Case "TFS"
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 15
        Case "KPELUS"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
                        
            tmpvent.XMin = cPoint.X - 60
            tmpvent.XMax = cPoint.X + 60
            tmpvent.YMin = cPoint.Y - 60
            tmpvent.YMax = cPoint.Y + 60
            'MsgBox "Ready to refresh a LUS"
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "AVMS"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TUN_AVMS" Then
                tmpvent.XMin = cPoint.X - 120
                tmpvent.XMax = cPoint.X + 120
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 940
                tmpvent.YMin = cPoint.Y - 750
                tmpvent.YMax = cPoint.Y + 100
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                       
        Case "EVMS"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TUN_EVMS" Then
                tmpvent.XMin = cPoint.X - 120
                tmpvent.XMax = cPoint.X + 120
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 940
                tmpvent.YMin = cPoint.Y - 750
                tmpvent.YMax = cPoint.Y + 100
            End If
            'MsgBox "Start to refresh EVMS in KPE Tunnel view"
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
       
       Case "TVMS"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TVMS" Then
                tmpvent.XMin = cPoint.X - 170
                tmpvent.XMax = cPoint.X + 170
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 70
                tmpvent.XMax = cPoint.X + 1300
                tmpvent.YMin = cPoint.Y - 480
                tmpvent.YMax = cPoint.Y + 100
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
       
       Case "TLED"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TLED" Then
                tmpvent.XMin = cPoint.X - 200
                tmpvent.XMax = cPoint.X + 200
                tmpvent.YMin = cPoint.Y - 70
                tmpvent.YMax = cPoint.Y + 70
            Else
                tmpvent.XMin = cPoint.X - 20
                tmpvent.XMax = cPoint.X + 1100
                tmpvent.YMin = cPoint.Y - 150
                tmpvent.YMax = cPoint.Y + 130
                'MsgBox "Refersh TLED Message..."
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "VSL"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_VSL" Then
                tmpvent.XMin = cPoint.X - 60
                tmpvent.XMax = cPoint.X + 60
                tmpvent.YMin = cPoint.Y - 60
                tmpvent.YMax = cPoint.Y + 60
            Else
                tmpvent.XMin = cPoint.X - 70
                tmpvent.XMax = cPoint.X + 300
                tmpvent.YMin = cPoint.Y - 510
                tmpvent.YMax = cPoint.Y + 100
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "TID"
            
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_KPE_TUN_TID" Then
                tmpvent.XMin = cPoint.X - 120
                tmpvent.XMax = cPoint.X + 120
                tmpvent.YMin = cPoint.Y - 80
                tmpvent.YMax = cPoint.Y + 80
                'MsgBox "Start to refresh TID in KPE Tunnel view"
            Else
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 1000
                tmpvent.YMin = cPoint.Y - 650
                tmpvent.YMax = cPoint.Y + 120
            End If
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
    End Select
    'Set refreshctl = Nothing
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_TunView: " & Err.Description
    Resume Next
End Sub
Public Sub Refresh_TunView(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, wclause As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    'SelectOneObj pMxDoc, groupname, layername, wclause, False, pFeatureLayer, pFeature
    'MsgBox wclause
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
    
    If pFeature Is Nothing Then Exit Sub
    
    Set tmpvent = New Envelope
    Select Case UCase(etype)
        Case "DET"
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 10
             grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 10
        Case "SOS" '---Changed buffer size from 5 to 10
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 5
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 10
                Case "ESP" '---Added for TT172---
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 50
        Case "PTZ"
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 10
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 10
        Case "TMP", "CLP"
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
        Case "GEN"
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
        Case "BSW"
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 50
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 50
        Case "TBF"
            'RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 130
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 130
                Case "FCTMARK"
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
                Case "FCTLINE"
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 10
                Case "FCT"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
                        
            tmpvent.XMin = cPoint.X - 30
            tmpvent.XMax = cPoint.X + 30
            tmpvent.YMin = cPoint.Y - 15
            tmpvent.YMax = cPoint.Y + 15
            'MsgBox "Ready to refresh a LUS"
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            'Set refreshctl = Nothing
                Case "TIO"
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 30
                Case "LA2"
            grefreshctl.RefreshObj_byBuff pMxDoc, pFeatureLayer, pFeature, 20
        Case "LUS"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
                        
            tmpvent.XMin = cPoint.X - 60
            tmpvent.XMax = cPoint.X + 60
            tmpvent.YMin = cPoint.Y - 60
            tmpvent.YMax = cPoint.Y + 60
            'MsgBox "Ready to refresh a LUS"
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            'Set refreshctl = Nothing
        Case "TED", "TEP"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_TUN_VMS_ATTR" Then
                tmpvent.XMin = cPoint.X - 100
                tmpvent.XMax = cPoint.X + 100
                tmpvent.YMin = cPoint.Y - 30
                tmpvent.YMax = cPoint.Y + 30
            Else
                tmpvent.XMin = cPoint.X
                tmpvent.XMax = cPoint.X + 310
                tmpvent.YMin = cPoint.Y - 500
                tmpvent.YMax = cPoint.Y + 120
            End If
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                       
        Case "TTD", "TTP"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_TUN_VMS_ATTR" Then
                tmpvent.XMin = cPoint.X - 50
                tmpvent.XMax = cPoint.X + 50
                tmpvent.YMin = cPoint.Y - 30
                tmpvent.YMax = cPoint.Y + 30
            Else
                tmpvent.XMin = cPoint.X
                tmpvent.XMax = cPoint.X + 720
                tmpvent.YMin = cPoint.Y - 800
                tmpvent.YMax = cPoint.Y + 150
            End If
            'MsgBox "Start to refresh TTD in Tunnel view"
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            'MsgBox "Finish refresh TTD in Tunnel view"
            
        Case "TMD", "TIP"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            If layername = "GIS_TUN_VMS_ATTR" Then
                tmpvent.XMin = cPoint.X - 200
                tmpvent.XMax = cPoint.X + 200
                tmpvent.YMin = cPoint.Y - 30
                tmpvent.YMax = cPoint.Y + 30
            Else
                tmpvent.XMin = cPoint.X
                tmpvent.XMax = cPoint.X + 1100
                tmpvent.YMin = cPoint.Y - 400
                tmpvent.YMax = cPoint.Y + 110
            End If
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
    End Select
    'Set refreshctl = Nothing
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_TunView: " & Err.Description
    'Set refreshctl = Nothing
'    Set pFeature = Nothing
'    Set cline = Nothing
'    Set cpoint = Nothing
'    Set tmpvent = Nothing
'    Set pFeatureLayer = Nothing
    Resume Next
End Sub
Public Sub Refresh_Lighting(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, wclause As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    
    'SelectOneObj pMxDoc, groupname, layername, wclause, False, pFeatureLayer, pFeature
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
    
    If pFeature Is Nothing Then Exit Sub
        
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
        
    Set tmpvent = New Envelope
    Select Case UCase(etype)
        Case "PHO"
            If pFeature.Shape.GeometryType <> esriGeometryPolyline Then Exit Sub
            Set cline = pFeature.ShapeCopy
            strdir = pFeature.Value(pFeature.Fields.FindField("TRAFFIC_DIR"))
            If strdir = "SLE" Then
                tmpvent.XMin = cline.FromPoint.X - 450
                tmpvent.XMax = tmpvent.XMin + 630
                tmpvent.YMin = cline.FromPoint.Y + 110
                tmpvent.YMax = tmpvent.YMin + 350
            Else
                tmpvent.XMin = cline.FromPoint.X - 280
                tmpvent.XMax = tmpvent.XMin + 630
                tmpvent.YMax = cline.FromPoint.Y - 90
                tmpvent.YMin = tmpvent.YMax - 300
            End If
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "BSW"
            If pFeature.Shape.GeometryType <> esriGeometryPolyline Then Exit Sub
            Set cline = pFeature.ShapeCopy
            strdir = pFeature.Value(pFeature.Fields.FindField("TRAFFIC_DIR"))
            If strdir = "SLE" Then
                tmpvent.XMin = cline.FromPoint.X - 30
                tmpvent.XMax = cline.ToPoint.X + 30
                tmpvent.YMin = cline.FromPoint.Y - 30
                tmpvent.YMax = cline.FromPoint.Y + 250
            Else
                tmpvent.XMin = cline.FromPoint.X - 30
                tmpvent.XMax = cline.ToPoint.X + 30
                tmpvent.YMax = cline.FromPoint.Y + 30
                tmpvent.YMin = cline.FromPoint.Y - 250
            End If
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "BLG"
            If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
            Set cPoint = pFeature.ShapeCopy
            strdir = pFeature.Value(pFeature.Fields.FindField("TRAFFIC_DIR"))
            
            tmpvent.XMin = cPoint.X - 390
            tmpvent.XMax = cPoint.X + 60
            tmpvent.YMin = cPoint.Y + 90
            tmpvent.YMax = cPoint.Y - 90
            
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
    End Select
    'Set refreshctl = Nothing
    Set tmpvent = Nothing
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_Lighting: " & Err.Description
'    Set tmpvent = Nothing
'    Set pFeature = Nothing
'    Set cline = Nothing
'    Set cpoint = Nothing
'    Set pFeatureLayer = Nothing
    Resume Next
End Sub
Public Sub Refresh_OpenVMSMSG(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, eqid As String, wclause As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    'SelectOneObj pMxDoc, groupname, layername, wclause, False, pFeatureLayer, pFeature
    'MsgBox wclause
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
   
    If pFeature Is Nothing Then Exit Sub
    
    Set tmpvent = New Envelope
    If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
    Set cPoint = pFeature.ShapeCopy
    
    Select Case UCase(etype)
        Case "TID1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 189) '320
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
            tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 107) '180
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
         Case "TID2"
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.XMax = tmpvent.XMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 189) '320
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
            tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 118) '200
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "TSD1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
            tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 142) '240
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
            tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 95) '160
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
         Case "TSD2"
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.XMax = tmpvent.XMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 177) '300
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.YMin = tmpvent.YMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 89) '150
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "TED"
            Select Case eqid
                Case "abted_vs60", "abted_vs61", "abted_vs70"
                    'MsgBox "TED=" & eqid
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 112) '190
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 118) '200
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs62"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 219) '370
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 118) '200
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs63"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 325) '550
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 118) '200
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs81"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 160) '270
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 112) '190
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs82"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 236) '400
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 112) '190
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs83"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 325) '550
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 112) '190
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs90"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 166) '280
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 207) '350
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs24"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 89) '150
                    tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMin = tmpvent.YMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 118) '200
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs23"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 142) '240
                    tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '[40
                    tmpvent.YMin = tmpvent.YMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 145) '245
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs22"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 189) '320
                    tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMin = tmpvent.YMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 171) '290
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs21"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 236) '400
                    tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMin = tmpvent.YMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 201) '340
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                Case "abted_vs31"
                    tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMax = tmpvent.XMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 216) '365
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 213) '360
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                 Case "abted_vs32"
                    tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMax = tmpvent.XMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 275) '465
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 236) '400
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                 Case "abted_vs33"
                    tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMax = tmpvent.XMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 313) '530
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 272) '460
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                 Case "abted_vs40"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 130) '220
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 124) '210
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                 Case "abted_vs75"
                    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 18) '30
                    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 130) '220
                    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 130) '220
                    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                    
            End Select
                       
        Case "TTD1"
                tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 148) '250
                tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
                tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 195) '330
                'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                
        Case "TTD2"
                tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
                tmpvent.XMax = tmpvent.XMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 148) '250
                tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
                tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 195) '330
                'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
                grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
        Case "TMD1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 189) '320
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 106) '180
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
         Case "TMD2"
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 195) '330
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 118) '200
            'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
         Case "FCTTMD"
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 26) '40
            tmpvent.XMax = tmpvent.XMax + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 205) '320
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 26) '40
            tmpvent.YMin = tmpvent.YMin - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 135) '180
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "FCTAVMS"
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.XMax = tmpvent.XMax + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 140) '320
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
            tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 150) '180
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
            
    End Select
    'Set refreshctl = Nothing
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_OpenVMSMSG: " & Err.Description
    'Set refreshctl = Nothing
'    Set pFeature = Nothing
'    Set cline = Nothing
'    Set cpoint = Nothing
'    Set tmpvent = Nothing
'    Set pFeatureLayer = Nothing
    Resume Next
End Sub
Public Sub Refresh_KPEOpenTDSMSG(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, eqid As String, wclause As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    Dim pxmin As Double, pymin As Double, pxmax As Double, pymax As Double
    'MsgBox wclause
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
   
    If pFeature Is Nothing Then Exit Sub
    
    Set tmpvent = New Envelope
    If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
    Set cPoint = pFeature.ShapeCopy
    
    Select Case UCase(etype)
        Case "AVMS1"
            'MsgBox "Refresh AVMS1"
            pxmax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 17) '10
            pxmin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 141) '85
            pymin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 83) '50
            pymax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 33) '20
            tmpvent.PutCoords pxmin, pymin, pxmax, pymax
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "AVMS2"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 141) '85
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 91) '55
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "EVMS1"
            pxmax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 17) '10
            pxmin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 141) '85
            pymin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 83) '50
            pymax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 33) '20
            tmpvent.PutCoords pxmin, pymin, pxmax, pymax
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "EVMS2"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 141) '85
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 91) '55
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "TVMS1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 17) '10
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 182) '110
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 58) '35
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 33) '20
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "TVMS2"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 182) '110
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 66) '40
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "TLED1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 17) '10
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 157) '95
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 33) '20
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 17) '10
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "TLED2"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 157) '95
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 33) '20
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 17) '10
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "VSL1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 107) '65
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 66) '40
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "VSL2"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 99) '60
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 66) '40
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "TID1"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 157) '95
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 83) '50
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
        Case "TID2"
            tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 157) '95
            tmpvent.XMin = cPoint.X - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) ' 15
            tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 83) '50
            tmpvent.YMax = cPoint.Y + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 25) '15
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
              
    End Select
    'Set refreshctl = Nothing
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals---Refresh_OpenVMSMSG: " & Err.Description
    Resume Next
End Sub
Public Sub RefreshObj_byExtent(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, fsh_extent As IEnvelope)
On Error GoTo ErrorHandler
  Dim pActiveView As IActiveView
  Dim pMap As IMap, lLoop As Long
  Dim pFeature As IFeature
  Set pMap = pMxDoc.FocusMap
  Set pActiveView = pMap
  
  DoEvents
  
  pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, fsh_extent
  
  DoEvents
 Exit Sub
ErrorHandler:
  'MsgBox "Globals: RefreshObj_byExtent: " & Err.Description
  Resume Next
End Sub
Public Sub RefreshObj_byBuff(pMxDoc As IMxDocument, pFeatureLayer As IFeatureLayer, pFeature As IFeature, pbuff As Double)
On Error GoTo ErrorHandler
  Dim pActiveView As IActiveView
  Dim pMap As IMap, lLoop As Long
  'Dim pFeature As IFeature
  Set pMap = pMxDoc.FocusMap
  Set pActiveView = pMap
  
  DoEvents
  
  Dim pTopo As ITopologicalOperator
  Dim pBuffer As IGeometry
  Dim pPoint As IPoint
  Dim pGeom As esriCore.IGeometry
  Set pGeom = pFeature.Shape
  
  If pFeature.Shape.GeometryType = esriGeometryPoint Then
        Set pPoint = pFeature.Shape
        PointFlash pMxDoc, pFeatureLayer, pPoint, pbuff
  ElseIf pFeature.Shape.GeometryType = esriGeometryPolygon Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
  ElseIf pFeature.Shape.GeometryType = esriGeometryPolyline Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
        
  End If
  DoEvents
  
 Exit Sub
ErrorHandler:
  'MsgBox "Globals: RefreshObj_byBuff: " & Err.Description
  Resume Next
End Sub
Public Sub RefreshOneObj(pMxDoc As IMxDocument, groupname As String, layername As String, wclause As String, Optional pbuff As Double = 30, Optional fshline As Boolean = False)
On Error GoTo ErrorHandler
  Dim pActiveView As IActiveView
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Dim pFeature As IFeature
  
  Set pMap = pMxDoc.FocusMap
  Set pActiveView = pMap
  
  'DoEvents         'changed by Shao Jun on 16/10/2006 for avoiding duplicate refresh
     
  SelectOneObj pMxDoc, groupname, layername, wclause, False, pFeatureLayer, pFeature
  If pFeature Is Nothing Then
    'MsgBox "can't find Feat in RefreshOneObj."
    Exit Sub
  End If
  pMap.ClearSelection
  
  Dim pTopo As ITopologicalOperator
  Dim pBuffer As IGeometry
  Dim pPoint As IPoint
  Dim pGeom As esriCore.IGeometry
  Set pGeom = pFeature.Shape
  
   'Dim refreshctl As clsRefreshEvent
   'Set refreshctl = New clsRefreshEvent
  
   If pFeature.Shape.GeometryType = esriGeometryPoint Then
        'MsgBox "Start to refresh a point: pbuff=" & pbuff
        Set pPoint = pFeature.Shape
        'PointFlash pMxDoc, pFeatureLayer, pPoint, 30
        'PointFlash pMxDoc, pFeatureLayer, pPoint, pbuff
        grefreshctl.PointFlash_bybuff pMxDoc, pFeatureLayer, pPoint, pbuff
        
  ElseIf pFeature.Shape.GeometryType = esriGeometryPolygon Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
        grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, pBuffer.Envelope
        
  Else
        'MsgBox "fshline=" & fshline
        If fshline Then
            Set pTopo = pFeature.Shape
            Set pBuffer = pTopo.Buffer(pbuff)
            'pActiveView.PartialRefresh esriDPGeography, pFeatureLayer, pGeom.Envelope
            'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, pBuffer.Envelope
            grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, pBuffer.Envelope
            
        Else
            'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, pFeatureLayer, Nothing
            grefreshctl.Map_LayerRefresh pMxDoc, pFeatureLayer
        End If
  End If
  'Set refreshctl = Nothing
  
  DoEvents
  
 Set pActiveView = Nothing
 Set pMap = Nothing
 Set pFeatureLayer = Nothing
 Set pFeature = Nothing
 
 Set pTopo = Nothing
 Set pBuffer = Nothing
 Set pPoint = Nothing
 Set pGeom = Nothing
 Exit Sub
ErrorHandler:
  'MsgBox "Globals: RefreshOneObj: " & Err.Description
  Resume Next
End Sub
Public Sub RefreshOneObj1(pDoc As IMxDocument, groupname As String, layername As String, _
        wclause As String, Optional pbuff As Double = 30, Optional fshline As Boolean = False)
On Error GoTo ErrorHandler
    Dim pMap As IMap
    Dim m_pFLayer As IFeatureLayer
    Dim pActiveView As IActiveView
    Dim pFeature As IFeature
    Dim Player As ILayer
       
    Set pMap = pDoc.FocusMap
    Set pActiveView = pMap
    Set m_pFLayer = Nothing
    Set pFeature = Nothing
           
    'DoEvents       'changed by Shao Jun on 16/10/2006 for avoiding duplicate refresh
           
    SelectOneObj1 pDoc, groupname, layername, wclause, False, m_pFLayer, pFeature
    If pFeature Is Nothing Then
      'MsgBox "Don't find any feature"
      Exit Sub
    Else
      'MsgBox "Find this feature"
    End If
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    
    Dim pPoint As IPoint
    Dim pGeom As esriCore.IGeometry
    Set pGeom = pFeature.Shape
    Dim pTopo As ITopologicalOperator
    Dim pBuffer As IGeometry
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    
    If pFeature.Shape.GeometryType = esriGeometryPoint Then
          'MsgBox "Start to refresh1 a point: pbuff=" & pbuff
          Set pPoint = pFeature.Shape
          'PointFlash pDoc, m_pFLayer, pPoint, pbuff
          grefreshctl.PointFlash_bybuff pDoc, m_pFLayer, pPoint, pbuff
          
    ElseIf pFeature.Shape.GeometryType = esriGeometryPolygon Then
        Set pTopo = pFeature.Shape
        Set pBuffer = pTopo.Buffer(pbuff)
        'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, m_pFLayer, pBuffer.Envelope
        grefreshctl.RefreshObj_byExtent pDoc, m_pFLayer, pBuffer.Envelope
          
    Else
        'MsgBox "fshline=" & fshline
        If fshline Then
            Set pTopo = pFeature.Shape
            Set pBuffer = pTopo.Buffer(pbuff)
            'pActiveView.PartialRefresh esriDPGeography, pFeatureLayer, pGeom.Envelope
            'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, m_pFLayer, pBuffer.Envelope
            grefreshctl.RefreshObj_byExtent pDoc, m_pFLayer, pBuffer.Envelope
        Else
            'pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, m_pFLayer, Nothing
            grefreshctl.Map_LayerRefresh pDoc, m_pFLayer
        End If
    End If
    'Set refreshctl = Nothing
    
    DoEvents
    
    Set pMap = Nothing
    Set m_pFLayer = Nothing
    Set pActiveView = Nothing
    Set pFeature = Nothing
    Set Player = Nothing
    
    Set pPoint = Nothing
    Set pGeom = Nothing
    
    Set pTopo = Nothing
    Set pBuffer = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Globals: RefreshOneObj1: " & Err.Description
    Resume Next
End Sub
Public Sub ZoomToScale(pMxDocument As IMxDocument, ratio As Double)
On Error GoTo EH
  Dim pActiveView As IActiveView
  Dim pDisplayTransform As IDisplayTransformation
  
  Set pActiveView = pMxDocument.FocusMap
  Set pDisplayTransform = pActiveView.ScreenDisplay.DisplayTransformation
  pDisplayTransform.ScaleRatio = ratio
  
  'Dim pExtent As IEnvelope
  'Set pExtent = pActiveView.Extent
  'Dim pToPoint As IPoint
  'Set pToPoint = CenterOfEnvelope(pExtent)
  'pExtent.CenterAt pToPoint
  'pActiveView.Extent = pExtent
  
  'pActiveView.Refresh
  grefreshctl.Map_GlobalRefresh pMxDocument
  
  Set pActiveView = Nothing
  Set pDisplayTransform = Nothing
EH:
    'gstrLogDate = "Log" & Format(Date, "dd") & ".txt"
    'Open gconstStrAppPath & "Log\" & gstrLogDate For Append As #1
    'Write #1, Format(Now, "dd/mm/yyyy hh:mm:ss"), "Error(VBA) - ZoomToScale: " & Err.Description
    'Close #1
    Resume Next
    'MsgBox Err.Number & ":" & Err.Description
End Sub
Public Function ClearMapSelection(mapp)
On Error Resume Next
    Dim pDoc As IMxDocument
    Dim pActiveView As IActiveView
    Dim pMap As IMap
    Set pDoc = mapp.Document
    Set pMap = pDoc.FocusMap
    Set pActiveView = pDoc.FocusMap
    
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    
    Set pDoc = Nothing
    Set pActiveView = Nothing
    Set pMap = Nothing
    
End Function
Public Sub PanToOneObj(pMxDoc As IMxDocument, groupname As String, layername As String, wclause As String, _
    Optional ratio As Double = 8000)       '90700
On Error GoTo ErrorHandler
  'Dim pMxDoc As IMxDocument
  'Set pMxDoc = Application.Document
  '
  Dim pActiveView As IActiveView
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Dim pFeatureSelection As IFeatureSelection
  Dim pQueryFilter As IQueryFilter
  'First hightlight the selected Feature
  Set pMap = pMxDoc.FocusMap
  Set pActiveView = pMap
  Set pFeatureLayer = Nothing
  Dim lNum As Long
  lNum = 0
  For lLoop = 0 To pMap.LayerCount - 1
    'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
    If UCase(pMap.Layer(lLoop).name) = UCase(groupname) Then   '<----- CHANGE THIS VALUE
        Dim Player As ILayer
        Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
'                MsgBox "SubpLayer Name=" & Player.name
                Dim pcsGpLayer As esriCore.ICompositeLayer
                Set pcsGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pcsGpLayer.Count - 1
                   If UCase(pcsGpLayer.Layer(dCount).name) = UCase(layername) Then
                        If Not TypeOf pcsGpLayer.Layer(dCount) Is IFeatureLayer Then Exit Sub
                        If pcsGpLayer.Layer(dCount).Visible Then
                            Set pFeatureLayer = pcsGpLayer.Layer(dCount)
                            Set pFeatureSelection = pFeatureLayer
                            lNum = lNum + 1
'                            MsgBox "Target layer_Name=" & UCase(pcsGpLayer.Layer(dCount).name)
                            Exit For
                        Else
                            MsgBox "layername is not enabled."
                            Exit Sub
                        End If
                   End If
                Next dCount
            Else
                MsgBox "groupname is not enabled."
                Exit Sub
           End If
    End If
    
    'If lNum = 1 Then
    '    Exit For
    'End If
  Next lLoop
  
  If pFeatureLayer Is Nothing Then
'    MsgBox "Don't Find feature you wanted"
    Exit Sub
  End If
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  pMap.ClearSelection
  Set pQueryFilter = New QueryFilter
  'pQueryFilter.WhereClause = "EQ_ID = '" + text + "'"
  pQueryFilter.whereClause = wclause
'  MsgBox pQueryFilter.whereClause
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  
  pFeatureSelection.SelectFeatures pQueryFilter, esriSelectionResultNew, False
'  MsgBox "Selected Number=" & pFeatureSelection.SelectionSet.Count
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  
  '-----------------Then pan to the selected Feature--------------------------------
  Dim pEnumFeat As IEnumFeature
  Dim pFeature As IFeature
  Dim pEnvelope As IEnvelope
  Dim pArea As IArea
  Set pEnumFeat = pMap.FeatureSelection
  
  pEnumFeat.Reset
  Set pFeature = pEnumFeat.Next
  'pMap.ClearSelection
  ''Zoom to selected feature
  If pFeature Is Nothing Then
    If groupname = "traffic_alert" Then
        MsgBox "This Traffic Alert doesn't exist!"
    End If
    Exit Sub
  End If
  pMap.MapScale = ratio         ' First zoom to a scale
  
  Set pArea = pFeature.Shape.Envelope
  Set pEnvelope = pActiveView.Extent
  pEnvelope.CenterAt pArea.Centroid
  'Set new extent and refresh the display
  pActiveView.Extent = pEnvelope
  
  'Call ClearFshBuffer(gRefresh_cmds)
  'pActiveView.Refresh
'  MsgBox "scount1 = " & pMap.SelectionCount
  
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'Set pMxDoc.ActiveView = pActiveView
  grefreshctl.Map_GlobalRefresh pMxDoc
  
'  MsgBox "scount2 = " & pMap.SelectionCount
  'pMap.ClearSelection
  
  Set pActiveView = Nothing
  Set pMap = Nothing
  Set pFeatureLayer = Nothing
  Set pFeatureSelection = Nothing
  Set pQueryFilter = Nothing
  Set pEnumFeat = Nothing
  Set pFeature = Nothing
  Set pEnvelope = Nothing
  Set pArea = Nothing
  
  Exit Sub
ErrorHandler:
  MsgBox "PanToOneObj: " & Err.Description
  Resume Next
End Sub
Public Sub PanToMultObjs(pMxDoc As IMxDocument, groupname As String, layername As String, wclause As String, _
    Optional ratio As Double = 8000)       '90700
On Error GoTo ErrorHandler
  'Dim pMxDoc As IMxDocument
  'Set pMxDoc = Application.Document
  '
  Dim pActiveView As IActiveView
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Dim pFeatureSelection As IFeatureSelection
  Dim pQueryFilter As IQueryFilter
  'First hightlight the selected Feature
  Set pMap = pMxDoc.FocusMap
  Set pActiveView = pMap
  Set pFeatureLayer = Nothing
  Dim lNum As Long
  lNum = 0
  For lLoop = 0 To pMap.LayerCount - 1
    'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
    If UCase(pMap.Layer(lLoop).name) = UCase(groupname) Then   '<----- CHANGE THIS VALUE
        Dim Player As ILayer
        Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Dim pcsGpLayer As esriCore.ICompositeLayer
                Set pcsGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pcsGpLayer.Count - 1
                   If UCase(pcsGpLayer.Layer(dCount).name) = UCase(layername) Then
                        If Not TypeOf pcsGpLayer.Layer(dCount) Is IFeatureLayer Then Exit Sub
                        If pcsGpLayer.Layer(dCount).Visible Then
                            Set pFeatureLayer = pcsGpLayer.Layer(dCount)
                            Set pFeatureSelection = pFeatureLayer
                            lNum = lNum + 1
                            'MsgBox "Target layer_Name=" & UCase(pcsGpLayer.Layer(dCount).Name)
                            Exit For
                        Else
                            'MsgBox "layername is not enabled."
                            Exit Sub
                        End If
                   End If
                Next dCount
            Else
                MsgBox "groupname is not enabled."
                Exit Sub
           End If
    End If
    
    'If lNum = 1 Then
    '    Exit For
    'End If
  Next lLoop
  
  If pFeatureLayer Is Nothing Then
    'MsgBox "Don't Find feature you wanted"
    Exit Sub
  End If
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  pMap.ClearSelection
  Set pQueryFilter = New QueryFilter
  'pQueryFilter.WhereClause = "EQ_ID = '" + text + "'"
  pQueryFilter.whereClause = wclause
  'MsgBox pQueryFilter.whereClause
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  
  pFeatureSelection.SelectFeatures pQueryFilter, esriSelectionResultNew, False
  'MsgBox "Selected Number=" & pFeatureSelection.SelectionSet.Count
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  
  '-----------------Then pan to the selected Feature--------------------------------
  Dim pEnumFeat As IEnumFeature
  Dim pFeature As IFeature
  Dim pEnvelope As IEnvelope, newEnv As IEnvelope
  Dim pArea As IArea
  Set pEnumFeat = pMap.FeatureSelection
  
  pEnumFeat.Reset
  Set pFeature = pEnumFeat.Next
  'pMap.ClearSelection
  ''Zoom to selected feature
  If pFeature Is Nothing Then
    If groupname = "traffic_alert" Then
        MsgBox "This Traffic Alert doesn't exist!"
    End If
    Exit Sub
  End If
  
  Set newEnv = pFeature.Shape.Envelope
  Do While (Not pFeature Is Nothing)
    Set pFeature = pEnumFeat.Next
    newEnv.Union pFeature.Shape.Envelope
  Loop
  
  pMap.MapScale = ratio         ' First zoom to a scale
  
  Set pArea = newEnv
  Set pEnvelope = pActiveView.Extent
  pEnvelope.CenterAt pArea.Centroid
  'Adjust current map envelope to display all AID LinkIDs
  newEnv.Expand 1.2, 1.2, True
  If newEnv.XMin < pEnvelope.XMin Then pEnvelope.XMin = newEnv.XMin
  If newEnv.XMax > pEnvelope.XMax Then pEnvelope.XMax = newEnv.XMax
  If newEnv.YMin < pEnvelope.YMin Then pEnvelope.YMin = newEnv.YMin
  If newEnv.YMax > pEnvelope.YMax Then pEnvelope.YMax = newEnv.YMax
  
  pActiveView.Extent = pEnvelope
  
  'Call ClearFshBuffer(gRefresh_cmds)
  'pActiveView.Refresh
  'MsgBox "scount1 = " & pMap.SelectionCount
  
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'Set pMxDoc.ActiveView = pActiveView
  grefreshctl.Map_GlobalRefresh pMxDoc
  
  'MsgBox "scount2 = " & pMap.SelectionCount
  'pMap.ClearSelection
  
  Set pActiveView = Nothing
  Set pMap = Nothing
  Set pFeatureLayer = Nothing
  Set pFeatureSelection = Nothing
  Set pQueryFilter = Nothing
  Set pEnumFeat = Nothing
  Set pFeature = Nothing
  Set pEnvelope = Nothing
  Set pArea = Nothing
  
  Exit Sub
ErrorHandler:
  'MsgBox "PanToOneObj: " & Err.Description
  Resume Next
End Sub

Public Sub IRCreation(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irtype As String, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pFeatcls As IFeatureClass
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
    Dim Player As ILayer
    Set pFeatLayer = Nothing
    
    'Dim loadflag As Boolean
    'loadflag = layer_Checked("ir_display")
    'If loadflag = False Then
    '     AddLayerFromFile (glayerfilesDir + "\ir_display.lyr")
    'Else
    '     EnableLayer "ir_display"
    'End If
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & Player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "Map_ref=" & pMap.MapScale
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("ir_objlist") Then
                        Set pFeatLayer = pdGpLayer.Layer(dCount)
                        Set pFeatcls = pFeatLayer.FeatureClass
                        lNum = lNum + 1
                        'MsgBox "Find ir_objlist layer."
                        Exit For
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
      
    If pFeatLayer Is Nothing Then
        MsgBox "Don't find wanted layer"
        Exit Sub
    End If
    Dim pFeat As IFeature
    Dim pFeatCur As IFeatureCursor
    Dim pFeatBuf As IFeatureBuffer
 
    ' +++ open the feature cursor and feature buffer
    Set pFeatCur = pFeatcls.Insert(True)
    Set pFeatBuf = pFeatcls.CreateFeatureBuffer
 
    ' +++ get the list of fields
    Dim pFlds As IFields
    Dim pFld As IField
    Dim i As Long
    ' +++ find the geometry field, based on the shape type,
 ' +++ set the value for the field to the appropriate object
    Set pFlds = pFeatcls.Fields
    For i = 1 To pFlds.FieldCount - 1
        Set pFld = pFlds.Field(i)
 
        If (pFld.Type = esriFieldTypeGeometry) Then
            Dim pGeom As IGeometry
            Select Case pFeatcls.ShapeType
                'Case esriGeometryPolygon
                '    Set pGeom = pPolygon
                'Case esriGeometryPolyline
                '    Set pGeom = pPolyline
                Case esriGeometryPoint
                    Set pGeom = pPoint
                    'MsgBox "In creation:" & pPoint.x & "," & pPoint.y
            End Select
     
     ' +++ set the value in the feature buffer
            pFeatBuf.Value(i) = pGeom
     
     ' +++ if it is not a geometry column, determine what kind of
     ' +++ field it is, and insert the equivalent of a null value
     ' +++ for that field type
     Else
        If pFld.Type = esriFieldTypeInteger Then
            pFeatBuf.Value(i) = CLng(0)
        ElseIf pFld.Type = esriFieldTypeDouble Then
            pFeatBuf.Value(i) = CDbl(0)
        ElseIf pFld.Type = esriFieldTypeSmallInteger Then
            pFeatBuf.Value(i) = CInt(0)
        ElseIf pFld.Type = esriFieldTypeString Then
            If pFld.name = "IR_TYPE" Then
                pFeatBuf.Value(i) = str_irtype
            ElseIf pFld.name = "IR_ID" Then
                pFeatBuf.Value(i) = str_irid
            ElseIf pFld.name = "IR_STATUS" Then
                pFeatBuf.Value(i) = "created"
            Else
                pFeatBuf.Value(i) = ""
            End If
        Else
            'MsgBox "Need to handle this field type"
        End If
    End If
 Next i
 
 ' +++ insert the feature from the buffer into the database
 'Set pFeat = pFeatBuf
 
 pFeatCur.InsertFeature pFeatBuf
 pFeatCur.Flush
 
 Dim pActiveView As IActiveView
 Set Player = pFeatLayer
 Dim length As Double
 Set pActiveView = pDoc.FocusMap
 length = ConvertPixelsToMapUnits(pActiveView, 20)
            
 Dim pTopo As ITopologicalOperator
 Set pTopo = pGeom
    
 Dim pBuffer As IGeometry
 Set pBuffer = pTopo.Buffer(length)
        
 pActiveView.PartialRefresh esriDPGeography, Player, pBuffer.Envelope
 Exit Sub
    
ErrHandler:
    Call gErrorHandler("IRCreation-", Err.Description)
End Sub
'Public Sub PointCreation(pDoc As IMxDocument, mx As String, my As String, str_irtype As String, str_irid As String)
Public Sub PointCreation(pDoc As IMxDocument, mx As String, my As String, str_irtype As String)
On Error GoTo EH
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pDoc.FocusMap
    Dim pFeatcls As IFeatureClass
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
    Dim Player As ILayer
    Dim loadflag As Boolean
    Set pFeatLayer = Nothing
    
    Dim pPoint As esriCore.IPoint
    Dim px As Double, py As Double
    px = CDbl(mx)
    py = CDbl(my)
    'MsgBox "px=" & px & "py" & py
    Set pPoint = New esriCore.Point
    pPoint.PutCoords px, py
    
    'loadflag = layer_Checked("ir_display")
    'If loadflag = False Then
    '     AddLayerFromFile (glayerfilesDir + "\ir_display.lyr")
    'Else
         'EnableLayer "ir_display"
    'End If
    
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "Map_ref=" & pMap.MapScale
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("ir_creation") Then
                    'If UCase(pdGpLayer.Layer(dCount).Name) = UCase("ir_objlist") Then
                        Set pFeatLayer = pdGpLayer.Layer(dCount)
                        Set pFeatcls = pFeatLayer.FeatureClass
                        lNum = lNum + 1
                        'MsgBox "Find ir_creation layer."
                        Exit For
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    Dim pFeat As IFeature
    Dim pFeatCur As IFeatureCursor
    Dim pFeatBuf As IFeatureBuffer
 
    ' +++ open the feature cursor and feature buffer
    Set pFeatCur = pFeatcls.Insert(True)
    Set pFeatBuf = pFeatcls.CreateFeatureBuffer
 
    ' +++ get the list of fields
    Dim pFlds As IFields
    Dim pFld As IField
    Dim i As Long
    ' +++ find the geometry field, based on the shape type,
 ' +++ set the value for the field to the appropriate object
    Set pFlds = pFeatcls.Fields
    For i = 1 To pFlds.FieldCount - 1
        Set pFld = pFlds.Field(i)
 
        If (pFld.Type = esriFieldTypeGeometry) Then
            Dim pGeom As IGeometry
            Select Case pFeatcls.ShapeType
                'Case esriGeometryPolygon
                '    Set pGeom = pPolygon
                'Case esriGeometryPolyline
                '    Set pGeom = pPolyline
                Case esriGeometryPoint
                    Set pGeom = pPoint
                    'MsgBox "In creation:" & pPoint.x & "," & pPoint.y
            End Select
     
     ' +++ set the value in the feature buffer
            pFeatBuf.Value(i) = pGeom
     
     ' +++ if it is not a geometry column, determine what kind of
     ' +++ field it is, and insert the equivalent of a null value
     ' +++ for that field type
     Else
        If pFld.Type = esriFieldTypeInteger Then
            pFeatBuf.Value(i) = CLng(0)
        ElseIf pFld.Type = esriFieldTypeDouble Then
            pFeatBuf.Value(i) = CDbl(0)
        ElseIf pFld.Type = esriFieldTypeSmallInteger Then
            pFeatBuf.Value(i) = CInt(0)
        ElseIf pFld.Type = esriFieldTypeString Then
            If pFld.name = "IR_TYPE" Then
                pFeatBuf.Value(i) = str_irtype
            'ElseIf pFld.Name = "IR_ID" Then
            '    pFeatBuf.Value(i) = str_irid
            ElseIf pFld.name = "IR_STATUS" Then
                pFeatBuf.Value(i) = "created"
            ElseIf pFld.name = "PX" Then
                pFeatBuf.Value(i) = mx
                
            ElseIf pFld.name = "PY" Then
                pFeatBuf.Value(i) = my
            Else
                pFeatBuf.Value(i) = ""
            End If
        Else
            'MsgBox "Need to handle this field type"
        End If
    End If
 Next i
 
 ' +++ insert the feature from the buffer into the database
 'Set pFeat = pFeatBuf
 
 pFeatCur.InsertFeature pFeatBuf
 pFeatCur.Flush
 
 Set Player = pFeatLayer
 Dim length As Double
 length = ConvertPixelsToMapUnits(pActiveView, 20)
            
 Dim pTopo As ITopologicalOperator
 Set pTopo = pGeom
    
 Dim pBuffer As IGeometry
 Set pBuffer = pTopo.Buffer(length)
        
 pActiveView.PartialRefresh esriDPGeography, Player, pBuffer.Envelope
 
 Set pPoint = Nothing
 Set pBuffer = Nothing
 Set pTopo = Nothing
 Exit Sub
EH:
    Call gErrorHandler("PointCreation-", Err.Description)
    Resume Next
End Sub
Public Function ConvertPixelsToMapUnits(pActiveView As esriCore.IActiveView, pixelUnits As Double) As Double
  On Error GoTo ErrorHandler

  Dim realWorldDisplayExtent As Double
  Dim pixelExtent As Integer
  Dim sizeOfOnePixel As Double
  
  pixelExtent = pActiveView.ScreenDisplay.DisplayTransformation.DeviceFrame.Right - pActiveView.ScreenDisplay.DisplayTransformation.DeviceFrame.Left
  realWorldDisplayExtent = pActiveView.ScreenDisplay.DisplayTransformation.VisibleBounds.Width
  sizeOfOnePixel = realWorldDisplayExtent / pixelExtent
  ConvertPixelsToMapUnits = pixelUnits * sizeOfOnePixel

  Exit Function
ErrorHandler:
  'MsgBox "ConvertPixelsToMapUnits: " & Err.Description
End Function

'Public Function DeleteFeats(pDoc As IMxDocument)
Public Function DeleteFeats(pDoc As IMxDocument, p1x As String, p1y As String, _
    Optional p2x As String, Optional p2y As String, Optional p3x As String, Optional p3y As String)
On Error GoTo ErrorHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pFeatcls As IFeatureClass
    Dim pFeatLayer As IFeatureLayer
    Dim Player As ILayer
    Dim pFLayer As ILayer
    Dim loadflag As Boolean
    Dim pdGpLayer As esriCore.ICompositeLayer
    Dim pQFilt As IQueryFilter
    'Dim pFeatureSelection As IFeatureSelection
    'Dim pSelectionSet As ISelectionSet
    'Set pSelectionSet = pFeatureSelection.SelectionSet
    
    Set pFeatLayer = Nothing
    'loadflag = layer_Checked("ir_creation")
    'If loadflag = False Then
    '     AddLayerFromFile (glayerfilesDir + "\ir_creation.lyr")
    'Else
    '     EnableLayer "ir_creation"
    'End If
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & Player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "Map_ref=" & pMap.MapScale
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("ir_creation") Then
                    'If UCase(pdGpLayer.Layer(dCount).Name) = UCase("ir_objlist") Then
                        Set pFeatLayer = pdGpLayer.Layer(dCount)
                        Set pFLayer = pdGpLayer.Layer(dCount)
                        Set pFeatcls = pFeatLayer.FeatureClass
                        lNum = lNum + 1
                        'MsgBox "Find ir_creation layer."
                        Exit For
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
        
    If pFeatLayer Is Nothing Then
        'MsgBox "Don't find destination layer in DeleteFeats Function."
        Exit Function
    End If
    'Set pFeatureSelection = pFeatLayer
    'pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pFeatureSelection.SelectFeatures Nothing, esriSelectionResultNew, False
    'pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    Set Player = pFeatLayer
    Dim pWorkspaceEdit As esriCore.IWorkspaceEdit
    Dim pDataSet As esriCore.IDataset
    Dim pDeleteSet As ISet
    Dim pFeatureEdit As IFeatureEdit
    Set pDeleteSet = New esriCore.Set
    Set pDataSet = pFeatLayer.FeatureClass
    Set pWorkspaceEdit = pDataSet.Workspace
    
    pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    
    Dim pFeatCur As IFeatureCursor
    Dim pFeat As IFeature
    Set pQFilt = New QueryFilter
    'For point 1
    pQFilt.whereClause = "PX= '" + p1x + "' AND PY= '" + p1y + "'"
    'MsgBox "SQL:" & pQFilt.WhereClause
    Set pFeatCur = pFeatcls.Search(pQFilt, False)
    'Set pFeatCur = pFeatcls.Search(Nothing, False)  'Search all
    Set pFeat = pFeatCur.NextFeature
    Do While Not pFeat Is Nothing
        pMap.SelectFeature Player, pFeat
        Set pFeat = pFeatCur.NextFeature
    Loop
    'For point 2
    If (Not IsMissing(p2x)) And (Not IsMissing(p2y)) Then
        pQFilt.whereClause = "PX= '" + p2x + "' AND PY= '" + p2y + "'"
        'MsgBox "SQL:" & pQFilt.WhereClause
        Set pFeatCur = pFeatcls.Search(pQFilt, False)
        Set pFeat = pFeatCur.NextFeature
        Do While Not pFeat Is Nothing
            pMap.SelectFeature Player, pFeat
            Set pFeat = pFeatCur.NextFeature
        Loop
    End If
    'For point 3
    If (Not IsMissing(p3x)) And (Not IsMissing(p3y)) Then
        pQFilt.whereClause = "PX= '" + p3x + "' AND PY= '" + p3y + "'"
        'MsgBox "SQL:" & pQFilt.WhereClause
        Set pFeatCur = pFeatcls.Search(pQFilt, False)
        Set pFeat = pFeatCur.NextFeature
        Do While Not pFeat Is Nothing
            pMap.SelectFeature Player, pFeat
            Set pFeat = pFeatCur.NextFeature
        Loop
    End If
    
    'pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'MsgBox "Count=" & pMap.SelectionCount
    If pMap.SelectionCount = 0 Then
        'MsgBox "There is no feature."
        Exit Function
    End If
    
    Dim pSelected As esriCore.IEnumFeature
    Dim pFeature As esriCore.IFeature
    Dim needsRefresh As Boolean
    Set pSelected = pMap.FeatureSelection
    pSelected.Reset
    Set pFeature = pSelected.Next
    Do While (Not pFeature Is Nothing)
        pWorkspaceEdit.StartEditing False
        pWorkspaceEdit.StartEditOperation
        pFeature.Delete
        pFeature.Store
        pWorkspaceEdit.StopEditOperation
        pWorkspaceEdit.StopEditing True
        
        If pFeature.Shape.GeometryType = esriGeometryPoint Then
            Dim length As Double
            length = ConvertPixelsToMapUnits(pDoc.ActiveView, 20)
            Dim pTopo As ITopologicalOperator
            Set pTopo = pFeature.Shape
            Dim pBuffer As IGeometry
            Set pBuffer = pTopo.Buffer(length)
            'pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, pFeature.Shape.Envelope
            pDoc.ActiveView.PartialRefresh esriDPGeography, Player, pBuffer.Envelope
        Else
            pDoc.ActiveView.PartialRefresh esriDPGeography, Player, pFeature.Shape.Envelope
        End If
        Set pFeature = pSelected.Next
    Loop
    'pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
    'pDoc.ActiveView.Refresh
        
    'pDeleteSet.Reset
    'Set pFeatureEdit = pDeleteSet.Next
    'pWorkspaceEdit.StartEditing False
    'pWorkspaceEdit.StartEditOperation
    'Do While Not pFeatureEdit Is Nothing
    '     pFeatureEdit.DeleteSet pDeleteSet
    '     Set pFeatureEdit = pDeleteSet.Next
    'Loop
    'pWorkspaceEdit.StopEditOperation
    'pWorkspaceEdit.StopEditing True
    
    'pMap.ClearSelection
    'pDoc.UpdateContents
    'pDoc.ActiveView.Refresh
    
    'pDoc.ActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    Set pSelected = Nothing
    Set pFeature = Nothing
    
    Set pFeatCur = Nothing
    Set pFeat = Nothing
    
    Set pWorkspaceEdit = Nothing
    Set pDataSet = Nothing
    Set pDeleteSet = Nothing
    Set pFeatureEdit = Nothing
    Exit Function
ErrorHandler:
  'MsgBox "DeleteFeats: " & Err.Description
  Resume Next
End Function
Public Sub IR_TempDisp(pDoc As IMxDocument, mx As String, my As String, str_irtype As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
    
    Dim pPoint As esriCore.IPoint
    Dim px As Double, py As Double
    'MsgBox "Step1"
    If mx = "" Or IsEmpty(mx) Then Exit Sub
    If my = "" Or IsEmpty(my) Then Exit Sub
    'MsgBox "Step2"
    px = CDbl(mx)
    py = CDbl(my)
    'MsgBox "px=" & px & ",py=" & py
    Set pPoint = New esriCore.Point
    pPoint.PutCoords px, py
    
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            'If Player.Visible Then
                'MsgBox "SubpLayer Name=" & Player.name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("IR_TEMP Events") Then
                        'If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        'End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            'End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
    If pFeatLayer Is Nothing Then Exit Sub
'    If gfallback_flag Then
'        Set conn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
'    Else
        Set conn = OpenDBOConn          'Connect to DBO
'    End If
    If conn Is Nothing Then Exit Sub 'Connection to db failure
    '-----------------Open DBO.IR_TEMP table---------------------
    Dim strSQL As String
    strSQL = "INSERT INTO " & gdbpath & "IR_TEMP (USER_ID, TYPE, X, Y) VALUES ('"
    strSQL = strSQL & guser_id1 & "', "
    strSQL = strSQL & Val(str_irtype) & ", "
    strSQL = strSQL & pPoint.X & ", "
    strSQL = strSQL & pPoint.Y & ")"
    'MsgBox strSQL
    conn.Execute strSQL, , adCmdText + adExecuteNoRecords
    conn.Execute "commit"
    PointFlash pDoc, pFeatLayer, pPoint, 30
    
    conn.Close
    Set conn = Nothing
    
    Exit Sub
ErrHandler:
    'MsgBox "In IR_TempDisp - " & Err.Description
    conn.Close
    Set conn = Nothing
    Resume Next
End Sub
Public Sub PointFlash(pDoc As IMxDocument, pFeatLayer As IFeatureLayer, pPoint As esriCore.IPoint, pbuff As Double)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    
    Set pActiveView = pDoc.FocusMap
    Set Player = pFeatLayer
    Dim length As Double
    'length = ConvertPixelsToMapUnits(pActiveView, 20)
    length = ConvertPixelsToMapUnits(pActiveView, pbuff)
    
    Dim pGeom As IGeometry
    Set pGeom = pPoint
    Dim pTopo As ITopologicalOperator
    Set pTopo = pGeom
    
    Dim pBuffer As IGeometry
    Set pBuffer = pTopo.Buffer(length)
        
    'pActiveView.PartialRefresh esriDPGeography, pLayer, pBuffer.Envelope
    pActiveView.PartialRefresh esriDPGeography + esriViewGraphics, Player, pBuffer.Envelope
    'MsgBox "Refresh a point already."
    Exit Sub
ErrHandler:
     Resume Next
End Sub
Public Function DeleteOnePoint(pDoc As IMxDocument, pFeatLayer As IFeatureLayer, px As Double, py As Double, Optional pbuff As Double = 30)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    
    Set pActiveView = pDoc.FocusMap
    Dim pPoint As esriCore.IPoint
    Set pPoint = New esriCore.Point
    
    If pFeatLayer Is Nothing Then
        Call gLogMsgHandler("In DeleteOnePoint-IR_Display layer doesn't exsit.")
        Exit Function
    End If
    
'    If gfallback_flag Then
'        Set conn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
'    Else
        Set conn = OpenDBOConn                      'Connect to DBO
'    End If
    If conn Is Nothing Then
        'MsgBox "DB can't be connected"
        Call gLogMsgHandler("In DeleteOnePoint- DB can't be connected")
    End If
    '-----------------Open DBO.IR_TEMP table---------------------
    'For first point
    Dim strSQL As String
    Dim rstIR As ADODB.Recordset
    '-------------Fisrt check this point--------------------
    Set rstIR = New ADODB.Recordset
    strSQL = "Select * from " & gdbpath & "IR_TEMP WHERE X="
    strSQL = strSQL & px & " AND Y="
    strSQL = strSQL & py
    rstIR.Open strSQL, _
                conn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    If Not rstIR.EOF Then
        rstIR.MoveFirst
        '------------Then delete this point--------------------------'
        strSQL = "DELETE FROM " & gdbpath & "IR_TEMP WHERE X="
        strSQL = strSQL & px & " AND Y="
        strSQL = strSQL & py
        'MsgBox strsql
        conn.Execute strSQL, , adCmdText + adExecuteNoRecords
        conn.Execute "commit"
        
        Sleep 200
        Call gLogMsgHandler("In DeleteOnePoint- Finish deleting one point: x=" & px & ",y=" & py)
        
        pPoint.PutCoords px, py
        PointFlash pDoc, pFeatLayer, pPoint, pbuff
    End If
    rstIR.Close
    Set rstIR = Nothing
        
    conn.Close
    Set conn = Nothing
    
    Set pPoint = Nothing
    Set pMap = Nothing
    Set pActiveView = Nothing
    
    Exit Function
ErrHandler:
    rstIR.Close
    Set rstIR = Nothing
    conn.Close
    Set conn = Nothing
    'MsgBox "Globals.DeleteOnePoint:" & Err.Description
    Call gErrorHandler("Error in DeleteOnePoint-", Err.Description)
    Resume Next
End Function
Public Function DeletePoints(pDoc As IMxDocument, p1x As String, p1y As String, _
    Optional p2x As String, Optional p2y As String, Optional p3x As String, Optional p3y As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
    
    Dim pPoint As esriCore.IPoint
    Dim px As Double, py As Double
    Set pPoint = New esriCore.Point
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            'If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("IR_TEMP Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            'End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Function
        
    'For first point
    If p1x = "" Or IsEmpty(p1x) Then GoTo Point2
    If p1y = "" Or IsEmpty(p1y) Then GoTo Point2
    
        px = CDbl(p1x)
        py = CDbl(p1y)
        'MsgBox "px=" & px & "py" & py
        Call DeleteOnePoint(pDoc, pFeatLayer, px, py, 50)
        
'For second point
Point2:
    If (Not IsMissing(p2x)) And (Not IsMissing(p2y)) Then
        If p2x = "" Or IsEmpty(p2x) Then GoTo Point3
        If p2y = "" Or IsEmpty(p2y) Then GoTo Point3
        
            px = CDbl(p2x)
            py = CDbl(p2y)
            'MsgBox "px=" & px & "py" & py
            Call DeleteOnePoint(pDoc, pFeatLayer, px, py, 50)
            
     End If
    
    'For third point
Point3:
    If (Not IsMissing(p3x)) And (Not IsMissing(p3y)) Then
        If p3x = "" Or IsEmpty(p3x) Then Exit Function
        If p3y = "" Or IsEmpty(p3y) Then Exit Function
        
            px = CDbl(p3x)
            py = CDbl(p3y)
            'MsgBox "px=" & px & "py" & py
            Call DeleteOnePoint(pDoc, pFeatLayer, px, py, 50)
    End If
        
    Exit Function
ErrHandler:
    'MsgBox "Globals.DeletePoints:" & Err.Description
    Resume Next
End Function
'Public Sub IR_Display(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irtype As String, str_irid As String)
Public Sub IR_Display(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
       
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("IR Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    '-----------------Open DBO.IR table---------------------
    'If gfallback_flag Then
    '    Set conn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
    'Else
    '   Set conn = OpenDBOConn
    'End If
    'Dim irid As Integer, irtype As Integer
    'irid = Val(str_irid) + 1
    'irtype = Val(str_irtype)
    
    'Dim strSQL As String
    'Dim rstIR As ADODB.Recordset
    'Dim intIrCount As Integer
    'Set rstIR = New ADODB.Recordset
    
    'strSQL = "Select * from " & gdbpath & "IR WHERE START_X_COOR IS NOT NULL"
    'rstIR.Open strSQL, _
    '            conn, _
    '            ADODB.adOpenDynamic, _
    '            ADODB.adLockOptimistic
    'If Not rstIR.EOF Then
    '    rstIR.MoveLast
    '    irid = rstIR!IR_ID
    '    'MsgBox "Last IR_ID=" & irid
    '    Dim oldPoint As esriCore.IPoint
    '    Set oldPoint = New esriCore.Point
    '    oldPoint.PutCoords rstIR!START_X_COOR, rstIR!START_Y_COOR
    '    'MsgBox oldPoint.x & "," & oldPoint.y
    'End If
    'rstIR.Close
    'Set rstIR = Nothing
    'strSQL = "UPDATE " & gdbpath & "IR SET START_X_COOR="
    'strSQL = strSQL & pPoint.x & ", START_Y_COOR="
    'strSQL = strSQL & pPoint.y & ", START_TIME=SYSDATE WHERE IR_ID=" & irid
    'conn.Execute strSQL, , adCmdText + adExecuteNoRecords
    'conn.Execute "commit"
    'conn.Close
    'Set conn = Nothing
    'PointFlash pDoc, pFeatLayer, oldPoint, 30
    '------------------------------------------------------------------------
    PointFlash pDoc, pFeatLayer, pPoint, 30
   
    Exit Sub
ErrHandler:
    'conn.Close
    'Set conn = Nothing
    Resume Next
End Sub
Public Sub TUN_IR_Display(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
       
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("lus") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("TUN_IR Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
  Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    PointFlash pDoc, pFeatLayer, pPoint, 20
   
    Exit Sub
ErrHandler:
    'MsgBox "Globals.TUN_IR_Display:" & Err.Description
    Resume Next
End Sub
Public Sub IR_Refresh_All(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String, grouplyr As String, sublyr As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase(grouplyr) Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase(sublyr) Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    grefreshctl.PointFlash_bybuff pDoc, pFeatLayer, pPoint, 30
    'Set refreshctl = Nothing
    
    Exit Sub
ErrHandler:
    'conn.Close
    'Set conn = Nothing
    Resume Next
End Sub
Public Sub IR_Refresh(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
       
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("ir_display") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("IR Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
        'If lNum = 1 Then
        '    Exit For
        'End If
    Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    '-----------------Open DBO.IR table---------------------
    'If gfallback_flag Then
    '    Set conn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
    'Else
    '   Set conn = OpenDBOConn
    'End If
    'Dim irid As Integer, irtype As Integer
    'irid = Val(str_irid) + 1
    'irtype = Val(str_irtype)
    
    'Dim strSQL As String
    'Dim rstIR As ADODB.Recordset
    'Dim intIrCount As Integer
    'Set rstIR = New ADODB.Recordset
    
    'strSQL = "Select * from " & gdbpath & "IR WHERE START_X_COOR IS NOT NULL"
    'rstIR.Open strSQL, _
    '            conn, _
    '            ADODB.adOpenDynamic, _
    '            ADODB.adLockOptimistic
    'If Not rstIR.EOF Then
    '    rstIR.MoveLast
    '    irid = rstIR!IR_ID
    '    'MsgBox "Last IR_ID=" & irid
    '    Dim oldPoint As esriCore.IPoint
    '    Set oldPoint = New esriCore.Point
    '    oldPoint.PutCoords rstIR!START_X_COOR, rstIR!START_Y_COOR
    '    'MsgBox oldPoint.x & "," & oldPoint.y
    'End If
    'rstIR.Close
    'Set rstIR = Nothing
    'strSQL = "UPDATE " & gdbpath & "IR SET START_X_COOR="
    'strSQL = strSQL & pPoint.x & ", START_Y_COOR="
    'strSQL = strSQL & pPoint.y & ", START_TIME=SYSDATE WHERE IR_ID=" & irid
    'conn.Execute strSQL, , adCmdText + adExecuteNoRecords
    'conn.Execute "commit"
    'conn.Close
    'Set conn = Nothing
    'PointFlash pDoc, pFeatLayer, oldPoint, 30
    '------------------------------------------------------------------------
    'PointFlash pDoc, pFeatLayer, pPoint, 30
    
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    grefreshctl.PointFlash_bybuff pDoc, pFeatLayer, pPoint, 30
    'Set refreshctl = Nothing
    
    Exit Sub
ErrHandler:
    'conn.Close
    'Set conn = Nothing
    Resume Next
End Sub
Public Sub TUN_IR_Refresh(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
       
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("lus") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("TUN_IR Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
  Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    'PointFlash pDoc, pFeatLayer, pPoint, 20
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    grefreshctl.PointFlash_bybuff pDoc, pFeatLayer, pPoint, 30
    'Set refreshctl = Nothing
    
    Exit Sub
ErrHandler:
    'MsgBox "Globals.TUN_IR_Refresh:" & Err.Description
    Resume Next
End Sub
Public Sub TUN_IR_Refresh_FCT(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
       
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        'If UCase(pMap.Layer(lLoop).name) = UCase("lus") Then
        If UCase(pMap.Layer(lLoop).name) = UCase("fct_tunnel_view") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("FCTUN_IR Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
  Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    'PointFlash pDoc, pFeatLayer, pPoint, 20
    'Dim refreshctl As clsRefreshEvent
    'Set refreshctl = New clsRefreshEvent
    grefreshctl.PointFlash_bybuff pDoc, pFeatLayer, pPoint, 30
    'Set refreshctl = Nothing
    
    Exit Sub
ErrHandler:
    'MsgBox "Globals.TUN_IR_Refresh:" & Err.Description
    Resume Next
End Sub
Public Sub FCTUN_IR_Display(pDoc As IMxDocument, pPoint As esriCore.IPoint, str_irid As String)
On Error GoTo ErrHandler
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Dim Player As ILayer
    Dim pFeatLayer As IFeatureLayer
    Dim pdGpLayer As esriCore.ICompositeLayer
        
    Set pActiveView = pDoc.FocusMap
    Set pFeatLayer = Nothing
    Dim lLoop As Long, lNum As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = UCase("fct_tunnel_view") Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Set pdGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = UCase("FCTUN_IR Events") Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pFeatLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Find ir_temp layer."
                            Exit For
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            End If
        End If
  Next lLoop
      
    If pFeatLayer Is Nothing Then Exit Sub
    
    PointFlash pDoc, pFeatLayer, pPoint, 20
   
    Exit Sub
ErrHandler:
    'MsgBox "Globals.FCTUN_IR_Display:" & Err.Description
    Resume Next
End Sub

Public Sub ClearSelection(pDoc As IMxDocument)
On Error Resume Next
    Dim pMap As IMap
    Set pMap = pDoc.ActiveView.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pDoc.FocusMap
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
End Sub

Public Function FindPointRouteLocation(pRouteFc As IFeatureClass, pRouteField As String, strid As String, whereClause As String, dblM As Double, offset As Double) As IPoint
On Error GoTo EH
  '+++ Create a route locator. This is the object that knows how to find
  '+++ locations along a route.
  Dim pName As IName
  Dim pDS As IDataset
  Dim pRtLocName As IRouteLocatorName
  Dim pRtLoc As IRouteLocator
  
  Set pDS = pRouteFc '+++ A PolyLineM feature class
  Set pName = pDS.FullName
  Set pRtLocName = New RouteMeasureLocatorName
  With pRtLocName
    Set .RouteFeatureClassName = pName
    .RouteIDFieldName = pRouteField             'For CTE is "ROADNAME"
    .RouteIDIsUnique = True
    .RouteMeasureUnit = esriMeters
    .RouteWhereClause = whereClause
  End With
  Set pName = pRtLocName
  Set pRtLoc = pName.Open
  
  '+++ Create a route location
  Dim pRouteLoc As IRouteLocation
  Dim pRMPointLoc As IRouteMeasurePointLocation
  Set pRouteLoc = New RouteMeasurePointLocation
  With pRouteLoc
    .MeasureUnit = esriMeters
    .RouteID = strid  '+++ the route key
    .LateralOffset = offset
  End With
  Set pRMPointLoc = pRouteLoc
  pRMPointLoc.Measure = dblM
  
  '+++ Locate the point (it's actually a MultiPoint)
  Dim pGeom As IGeometry
  Dim LocError As esriLocatingError
  pRtLoc.Locate pRMPointLoc, pGeom, LocError
  
  '+++ Draw the Multipoint as a graphic on the screen
  If Not pGeom Is Nothing And Not pGeom.IsEmpty Then
    Dim pPC As IPointCollection
    Dim pPt As IPoint
    Set pPC = pGeom
    'MsgBox "Point_Num=" & pPC.PointCount
    Set pPt = pPC.Point(0)
    'MsgBox "x=" & pPt.x & ",y=" & pPt.y
    'MsgBox "Point M=" & pPt.M
    Set FindPointRouteLocation = pPt
  Else
    'MsgBox "Point not found", vbExclamation, "FindPointRouteLocation"
    'Call gLogMsgHandler("In Globals.FindPointRouteLocation-Wclase:" & whereClause & ",KM=" & dblM)
    Call gLogMsgHandler("In Globals.FindPointRouteLocation-located Error:" & LocError & ",MValue=" & dblM)
    Set FindPointRouteLocation = Nothing
    Exit Function
  End If
  Set pRtLocName = Nothing
  Set pGeom = Nothing
  Set pRouteLoc = Nothing
Exit Function
  
EH:
  'MsgBox "Globals.FindPointRouteLocation:" & Err.Description
  Resume Next
End Function
Public Sub FindFeatureByPoint(m_pApp As IApplication, pPt As esriCore.IPoint, pFLayer As esriCore.IFeatureLayer, strSQL As String, ByRef pFeat As esriCore.IFeature)
On Error GoTo EH
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry, pApp As IMxApplication
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim pDoc As IMxDocument, pMap As IMap
    Set pDoc = m_pApp.Document
    Set pMap = pDoc.FocusMap
    Set pFeatureClass = pFLayer.FeatureClass
    Set pTopo = pPt
    Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    pFilter.whereClause = strSQL
    strShapeFieldName = pFeatureClass.ShapeFieldName
    Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
    pFilter.GeometryField = pFeatureClass.ShapeFieldName
    Set pFeatCursor = pFeatureClass.Search(pFilter, False)
    Set pFeat = pFeatCursor.NextFeature
    Dim num As Long
    num = 0
    While Not pFeat Is Nothing
       num = num + 1
       Set pFeat = pFeatCursor.NextFeature
    Wend
    'MsgBox "num=" & num
    
    Set pFilter = Nothing
    Set pFeatCursor = Nothing
    Set pTopo = Nothing
    Set pBufGeom = Nothing
    Set pApp = Nothing
    Set pFeatureClass = Nothing
    Set pDoc = Nothing
    Set pMap = Nothing
    Exit Sub
EH:
  'MsgBox "Globals.FindPointRouteLocation:" & Err.Description
  Resume Next
End Sub

Public Function SpatialQuery(pFeatureClassIN As esriCore.IFeatureClass, _
                             searchGeometry As esriCore.IGeometry, _
                             spatialRelation As esriCore.esriSpatialRelEnum, _
                             Optional whereClause As String = "" _
                             ) As esriCore.IFeatureCursor
On Error Resume Next
  Dim pSpatialFilter As esriCore.ISpatialFilter
  Dim strShpFld As String
  Dim pFeatCursor As esriCore.IFeatureCursor
  Dim pQueryFilter As esriCore.IQueryFilter

  ' create a spatial query filter
  Set pSpatialFilter = New esriCore.SpatialFilter

  ' specify the geometry to query with
  Set pSpatialFilter.Geometry = searchGeometry

  ' specify what the geometry file is called on the Feature Class that we will be querying against
  strShpFld = pFeatureClassIN.ShapeFieldName
  pSpatialFilter.GeometryField = strShpFld

  ' specify the type of spatial operation to use
  pSpatialFilter.SpatialRel = spatialRelation

  ' create the where statement
  pSpatialFilter.whereClause = whereClause

  ' perform the query and use a cursor to hold the results
  Set pQueryFilter = pSpatialFilter
  Set pFeatCursor = pFeatureClassIN.Search(pQueryFilter, False)

  Set SpatialQuery = pFeatCursor

End Function

Public Function SetMousePoint(m_pApp As IApplication, mpx As Long, mpy As Long)
On Error Resume Next
    Dim mTHandle As Double, iret As Double
    mTHandle = FindWindow(vbEmpty, "Itransport_GIS")
    If mTHandle <> 0 Then
        iret = SetActiveWindow(mTHandle)
        iret = BringWindowToTop(mTHandle)
        iret = PutFocus(mTHandle)
        
        Dim pMxDoc As IMxDocument
        Set pMxDoc = m_pApp.Document
        Dim udtRect As RECT, lresult  As Long
        lresult = GetWindowRect(mTHandle, udtRect)
        Dim cx As Long, cy As Long
        cx = CLng((udtRect.Right + udtRect.Left) \ 2)
        cy = CLng(udtRect.Top + 20)
        SetCursorPos cx, cy
        mouse_event MOUSEEVENTF_ABSOLUTE Or _
            MOUSEEVENTF_LEFTDOWN, cx, cy, 0, 0
        mouse_event MOUSEEVENTF_ABSOLUTE Or _
            MOUSEEVENTF_LEFTUP, cx, cy, 0, 0
    
        SetCursorPos mpx, mpy
    Else
        'MsgBox "Can't find This application"
    End If
End Function

Public Function ClipMPointApp(m_pApp As IApplication, cx As Long, cy As Long)
On Error Resume Next
   Dim pT As IPOINTAPI, lresult As Long
   lresult = GetCursorPos(pT)
   If pT.X < 1280 Then
        'MsgBox "MousePointer is GIS APP. outside"
        'SetMousePoint m_pApp, cx, cy
        SetCursorPos cx, cy
   End If
End Function
Public Function ClipMPointer(m_pApp As IApplication)
On Error Resume Next
    Dim udtRect As RECT, lresult  As Long
    Dim pMxDoc As IMxDocument
    Set pMxDoc = m_pApp.Document
    lresult = GetWindowRect(pMxDoc.ActiveView.ScreenDisplay.hwnd, udtRect)
    ClipCursor udtRect
End Function
Public Function ReleaseMPointer()
On Error Resume Next
    ClipCursor ByVal 0&
End Function
Public Function FindFeatures_ByAttrs(pFeatLayer As IFeatureLayer, wclause As String) As IFeatureCursor
On Error GoTo EH
    Dim pQFilt As IQueryFilter
    Dim pFeatCur As IFeatureCursor
    Dim pFeatcls As IFeatureClass
    
    Set FindFeatures_ByAttrs = Nothing
    
    Set pFeatcls = pFeatLayer.FeatureClass
    Set pQFilt = New QueryFilter
    pQFilt.whereClause = wclause
    Set pFeatCur = pFeatcls.Search(pQFilt, False)
    Set FindFeatures_ByAttrs = pFeatCur
    
    Set pQFilt = Nothing
    Set pFeatCur = Nothing
    Set pFeatcls = Nothing
    Exit Function
EH:
  'MsgBox "Globals.FindFeatures_ByAttrs:" & Err.Description
  Resume Next
End Function
Public Function FindFeat_ByAttr(pFeatLayer As IFeatureLayer, wclause As String) As IFeature
On Error GoTo EH
    Dim pQFilt As IQueryFilter
    Dim pFeatCur As IFeatureCursor
    Dim pFeatcls As IFeatureClass
    
    Set FindFeat_ByAttr = Nothing
    
    Set pFeatcls = pFeatLayer.FeatureClass
    'MsgBox "FeatClass=" & pFeatcls.AliasName
    Set pQFilt = New QueryFilter
    pQFilt.whereClause = wclause
    Set pFeatCur = pFeatcls.Search(pQFilt, False)
    Set FindFeat_ByAttr = pFeatCur.NextFeature
    
    Set pQFilt = Nothing
    Set pFeatCur = Nothing
    Set pFeatcls = Nothing
    Exit Function
EH:
  'MsgBox "Globals.FindFeat_ByAttr:" & Err.Description
  Resume Next
End Function

Public Function Check_RefreshConditions(msgstatus As Boolean, fshmsg As String, pMxDoc As IMxDocument, groupname As String, layername As String) As Boolean
On Error GoTo EH:
    Dim mkey As String
    Dim strmsg As String
    
    DoEvents
    Check_RefreshConditions = False
    
    'MsgBox "groupname=" & groupname & ",layername=" & layername
    If Not (groupname = "" Or IsEmpty(groupname)) Then
        If Not (layername = "" Or IsEmpty(layername)) Then
            If Get_pfeatureLayer(pMxDoc, groupname, layername) Is Nothing Then
                Check_RefreshConditions = False
                'MsgBox "Now is not in current view"
                If msgstatus Then Call ClearFshBuffer(gRefresh_cmds)
                
                Exit Function
            End If
        End If
    End If
    
   DoEvents
    '-----------------'Now is in current view so check flash flag---------------------------------
    'MsgBox "msgstatus=" & msgstatus
    'MsgBox "count=" & gRefresh_cmds.Count
    If msgstatus Then                       'For old msg from Buffer
        'MsgBox "grefshing_flag=" & grefshing_flag
       
        If grefshing_flag Then
            Check_RefreshConditions = False
        Else
            Check_RefreshConditions = True
            gremovemsg_flag = True
            
        End If
    Else                                    'For new msg from Socket
        If gGblfsh_flag = True Then
            Check_RefreshConditions = False
            Exit Function
        End If
        strmsg = fshmsg
        mkey = Get_MsgKey(strmsg)
        'gRefresh_cmds.Add fshmsg
        'MsgBox "mkey=" & mkey
        If mkey = "SPEED_LOS" Or mkey = "CURRENT_SCREEN" Then      'If receive global refresh cmd then clear refresh buffer
            Call ClearFshBuffer(gRefresh_cmds)
            gremovemsg_flag = False
            'Call gLogMsgHandler("Current mkey=" & mkey)
        End If
        
'        If UCase(groupname) = "TRAFFIC_ALERT" And UCase(layername) = "GIS_TRAFFIC_ALERT_AID" Then             'for new TR AID incoming message
'            Dim All_AIDLinks As Collection
'            Dim oneid As String, newmsg As String
'            Dim i As Long
'            Set All_AIDLinks = Get_AIDLinks(fshmsg)
'            'MsgBox "All_AIDLinks.count=" & All_AIDLinks.Count
'            If All_AIDLinks.Count <> 0 Then
'                For i = 1 To All_AIDLinks.Count
'                    oneid = CStr(All_AIDLinks.item(i))
'                    newmsg = Make_AIDNewMsg(fshmsg, oneid)
'                    fshmsg = newmsg
'                    'MsgBox "newmsg=" & newmsg
'                    If newmsg <> "" Then
'                        mkey = Get_MsgKey(newmsg)
'                        'MsgBox "mkey=" & mkey
'                        gRefresh_cmds.Add fshmsg, mkey
'                        Call gLogMsgHandler("gRefresh_cmds.count=" & CStr(gRefresh_cmds.Count) & "," & mkey)
'                    End If
'                Next i
'            End If
'        Else
            gRefresh_cmds.Add fshmsg, mkey
            Call gLogMsgHandler("gRefresh_cmds.count=" & CStr(gRefresh_cmds.Count) & "," & fshmsg)
'        End If
        'If CheckMsgKey(mkey) = False Then gRefresh_cmds.Add fshmsg, mkey
        'MsgBox "count=" & gRefresh_cmds.Count
        'Call gLogMsgHandler("gRefresh_cmds.count=" & CStr(gRefresh_cmds.Count) & "," & mkey)
        
        If grefshing_flag Then
            Check_RefreshConditions = False
            ' to check if same eqtID for refresh
        Else
            Check_RefreshConditions = True
             gremovemsg_flag = True
        End If
    End If
    'DoEvents           'changed by Shao Jun on 16/10/2006 for avoiding duplicate refresh
    'MsgBox "msgstatus=" & msgstatus & ",grefshing_flag=" & grefshing_flag
    'MsgBox "gremovemsg_flag=" & gremovemsg_flag & ",Check_RefreshConditions=" & Check_RefreshConditions
    Exit Function
EH:
  'MsgBox "Globals.Check_RefreshConditions:" & Err.Description
  Resume Next
End Function
Public Function Check_LayerScale(pMxDoc As IMxDocument, groupname As String, layername As String) As Boolean
On Error GoTo EH:
    Dim pMap As IMap
    Dim mFeatureLayer As IFeatureLayer
    Set pMap = pMxDoc.FocusMap
    Check_LayerScale = False
    
    Set mFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    If mFeatureLayer Is Nothing Then Exit Function
    
    If pMap.MapScale < mFeatureLayer.MinimumScale Or mFeatureLayer.MinimumScale = 0 Then
        Check_LayerScale = True
    End If
    Exit Function
EH:
  'MsgBox "Globals.Check_LayerScale:" & Err.Description
  Resume Next
End Function
Public Function Start_FshdlyTimer()
    blankfrm.FshdlyTimer.Enabled = True
    blankfrm.FshdlyTimer.Interval = 20      'Set Timer Intervalis 20 ms
    'MsgBox "start Fshdly timer already"
End Function
Public Function Get_MsgKey(inmsg As String) As String
On Error GoTo EH:
    Dim strmsg As String
    Dim gintPos As Integer
    Dim msgtype, msgsubtype
    
    strmsg = inmsg
    msgtype = Trim(Mid(strmsg, 1, 2))
    msgsubtype = Trim(Mid(strmsg, 22, 3))
    Dim eca As String
    Dim etp As String
    Dim eid As String
    Dim irid As String
    Dim sty As String
    
    Get_MsgKey = ""
    'DoEvents
    Select Case msgtype
         Case "IR"
            Select Case msgsubtype
                Case "FSH"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    irid = Trim(Mid(strmsg, 1, gintPos - 1))
                    Get_MsgKey = "IR_" & irid
                    
            End Select
         Case "EQ", "TE"
            Select Case msgsubtype
                Case "FSH"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    eca = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    eid = Trim(strmsg)
                   Get_MsgKey = "EQTE_" & eca & "_" & etp & "_" & eid
                    
            End Select
        Case "TR"
           Select Case msgsubtype
                Case "FSH"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)
                    
                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)
                    eid = Trim(strmsg)
                   Get_MsgKey = "TR_" & etp & "_" & eid
                    
            End Select
        Case "FH"
             Select Case msgsubtype
                Case "SCN"
                   Get_MsgKey = "CURRENT_SCREEN"
                Case "FSL"
                   Get_MsgKey = "SPEED_LOS"
                   
                Case "FHE"
                    gintPos = InStr(strmsg, "|")
                    strmsg = Mid(strmsg, gintPos + 1)

                    gintPos = InStr(strmsg, "|")
                    etp = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)

                    gintPos = InStr(strmsg, "|")
                    sty = Trim(Mid(strmsg, 1, gintPos - 1))
                    strmsg = Mid(strmsg, gintPos + 1)

                    eid = Trim(strmsg)
                   
                    Get_MsgKey = "FHE_" & etp & "_" & sty & "_" & eid
                    
            End Select
        
    End Select
    
    Exit Function
EH:
  'MsgBox "Globals.Check_LayerScale:" & Err.Description
  Resume Next
End Function
Public Function CheckMsgKey(strkey As String) As Boolean
On Error GoTo EH:
    Dim fshmsg As String
    CheckMsgKey = False
    fshmsg = ""
    If gRefresh_cmds.Count = 0 Then Exit Function
    
    fshmsg = gRefresh_cmds.item(strkey)
    If fshmsg = "" Or IsEmpty(fshmsg) Then Exit Function
    
    CheckMsgKey = True
    Exit Function
EH:
  'MsgBox "Globals.Check_LayerScale:" & Err.Description
  Resume Next
End Function
Public Function ClearFshBuffer(cmds_buffer As Collection)
On Error Resume Next
    'Call gLogMsgHandler("Call ClearFshBuffer")
    If cmds_buffer.Count = 0 Then Exit Function
    
    Do While (1)
      cmds_buffer.remove 1
      
      If cmds_buffer.Count = 0 Then Exit Do
    Loop
    Call gLogMsgHandler("Clear refresh queue buffer")
End Function
Public Function WaitingFor_Refresh()
On Error Resume Next
    Dim maxsecs As Integer
    maxsecs = 0
    Do While (1)
        If gexit_flag Then
            Call Exit_IWGIS
            Exit Function
        End If
        If grefshing_flag = False Then Exit Do
        If maxsecs >= 20 Then Exit Do
        DoEvents
        Sleep (10)
        maxsecs = maxsecs + 1
    Loop
    'Call gLogMsgHandler("It is time to do next refresh")
    'Call gLogMsgHandler("maxsecs=" & maxsecs)
End Function
Public Function Exit_IWGIS()
On Err GoTo EH
  Dim pDocDirty As IDocumentDirty2
  
  gexit_flag = False
  
  Call gLogMsgHandler("------------------IW GIS application shutdown!!!-----------------------")
  
  Set pDocDirty = m_sApp.Document
  pDocDirty.SetClean
  m_sApp.Shutdown
  Exit Function
  
EH:
  Resume Next
End Function
Public Function Check_InKPETUN_View1(eqtfclass As String, eqtsql As String) As Boolean
On Error Resume Next
    Dim strSQL As String
    Dim pFeature As IFeature, eqtFeat As IFeature
    Dim pEnv As IEnvelope, eqtEnv As IEnvelope
        
    Check_InKPETUN_View1 = False
    
    strSQL = "NAME='View1'"
    FindOneObj_FromFC "GIS_KPE_TUN_OUTLINE", strSQL, pFeature
    If pFeature Is Nothing Then Exit Function
    Set pEnv = pFeature.Shape.Envelope
    
    FindOneObj_FromFC eqtfclass, eqtsql, eqtFeat
    If eqtFeat Is Nothing Then Exit Function
    Set eqtEnv = eqtFeat.Shape.Envelope
    pEnv.Intersect eqtEnv
    If pEnv.IsEmpty Then
        Check_InKPETUN_View1 = False
    Else
        Check_InKPETUN_View1 = True
    End If
    
End Function
Public Function Get_FeatCurr(pFeatLayer As IFeatureLayer, strSQL As String) As IFeatureCursor
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    'Dim pFeatCur As IFeatureCursor
    Dim pFeatcls As IFeatureClass
    Set pFeatcls = pFeatLayer.FeatureClass
    Set pQFilt = New QueryFilter
    pQFilt.whereClause = strSQL
    'MsgBox pQFilt.WhereClause
    Set Get_FeatCurr = pFeatcls.Search(pQFilt, False)
    
    Set pQFilt = Nothing
    Exit Function
ErrorHandler:
  'MsgBox "Globals: Get_FeatCurr: " & Err.Description
  Resume Next
End Function
Public Function Get_EnvByCurr(pFeatCur As IFeatureCursor) As IEnvelope
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim pEnv As IEnvelope
    'Dim i As Long
    
    Set Get_EnvByCurr = Nothing
    Set pFeature = pFeatCur.NextFeature
    If pFeature Is Nothing Then Exit Function
    'i = 0
    Set pEnv = pFeature.Shape.Envelope
    Do While Not pFeature Is Nothing
      pEnv.Union pFeature.Shape.Envelope
      Set pFeature = pFeatCur.NextFeature
      'i = i + 1
    Loop
    Set Get_EnvByCurr = pEnv
    'MsgBox "FeatureCount=" & i
    Exit Function
ErrorHandler:
  'MsgBox "Globals: Get_EnvByCurr: " & Err.Description
  Resume Next
End Function
Public Function Get_AIDLinks(onemsg As String) As Collection
On Error GoTo ErrorHandler
    Dim exp_conn As ADODB.Connection
    Dim strSQL As String
    Dim rstlink As ADODB.Recordset
    Dim linkid As Long
    Dim strmsg As String
    Dim gintPos As Integer
    Dim etp As String, aidid As String
    
    Set Get_AIDLinks = New Collection
    strmsg = onemsg
    
    Set exp_conn = OpenDBOConn
    If exp_conn Is Nothing Then
            'MsgBox "Can't open DB"
            Call gLogMsgHandler("Can't open DB for accessing table AID_LINK")
            Exit Function
    End If
    
    gintPos = InStr(strmsg, "|")
    strmsg = Mid(strmsg, gintPos + 1)
    
    gintPos = InStr(strmsg, "|")
    etp = Trim(Mid(strmsg, 1, gintPos - 1))
    strmsg = Mid(strmsg, gintPos + 1)
    aidid = Trim(strmsg)
    
    Set rstlink = New ADODB.Recordset
    strSQL = "Select * from " & gdbpath & "AID_LINK WHERE SEGMENT_ID = " & CLng(aidid)
    'MsgBox strSQL
    rstlink.Open strSQL, _
                exp_conn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    'MsgBox "Open Table OK"
    
    If Not rstlink.EOF Then
        rstlink.MoveFirst
        While Not rstlink.EOF
            If Not IsNull(rstlink!LINK_ID) Then
                linkid = rstlink!LINK_ID
                Get_AIDLinks.Add linkid
            End If
            rstlink.MoveNext
        Wend
    Else
        'MsgBox "There is no this ZONE Info."
    End If

    rstlink.Close
    Set rstlink = Nothing
    exp_conn.Close
    Set exp_conn = Nothing
    Exit Function
ErrorHandler:
    rstlink.Close
    Set rstlink = Nothing
    exp_conn.Close
    Set exp_conn = Nothing
    'MsgBox "Globals: process_AIDLinks: " & Err.Description
    Resume Next
End Function
Public Function Make_AIDNewMsg(fshmsg As String, linkid As String) As String
On Error GoTo ErrorHandler
  Dim tmpmsg As String, strmsg As String, etp As String
  Dim gintPos As Integer
  
  Make_AIDNewMsg = ""
  strmsg = fshmsg
  gintPos = InStr(strmsg, "|")
  tmpmsg = Trim(Mid(strmsg, 1, gintPos - 1))
  
  strmsg = Mid(strmsg, gintPos + 1)
  gintPos = InStr(strmsg, "|")
  etp = Trim(Mid(strmsg, 1, gintPos - 1))
    
  Make_AIDNewMsg = tmpmsg & "|" & etp & "|" & linkid
  
  Exit Function
ErrorHandler:
    'MsgBox "Globals: Make_AIDNewMsg: " & Err.Description
    Resume Next
End Function
Public Function Get_AIDNewLinkID(inmsg As String) As String
On Error GoTo ErrorHandler
  Dim strmsg As String, etp As String
  Dim gintPos As Integer
  
  Get_AIDNewLinkID = ""
  strmsg = inmsg
  gintPos = InStr(strmsg, "|")
  strmsg = Mid(strmsg, gintPos + 1)
  
  gintPos = InStr(strmsg, "|")
  etp = Trim(Mid(strmsg, 1, gintPos - 1))
  strmsg = Mid(strmsg, gintPos + 1)
  Get_AIDNewLinkID = Trim(strmsg)
  
  Exit Function
ErrorHandler:
    'MsgBox "Globals: Get_AIDNewLinkID: " & Err.Description
    Resume Next
End Function
'-------------For GISDB password En/De crypt-------------------
Public Function Decrypt_gisdb_password(hexstr As String) As String
On Error GoTo Herr
    Dim pword_str As String, asiistr As String
       
    'MsgBox "Hex_password_str=" & hexstr
    'Call gLogMsgHandler("Hex_password_str=" & hexstr)
    asiistr = convert2Ascii(hexstr)
    pword_str = Decrypt(asiistr)
    'MsgBox "decryt_str=" & pword_str
    'Call gLogMsgHandler("decryt_pword_str=" & pword_str)
    
    Decrypt_gisdb_password = pword_str
    Exit Function
Herr:
     Decrypt_gisdb_password = ""
    'MsgBox "VAB-Encrypt_gisdb_password: " & Err.Description
    Call gErrorHandler("Decrypt_gisdb_password- ", Err.Description)
End Function
Public Function Decrypt(ByVal icText As String) As String
On Error Resume Next
Dim icLen As Integer
Dim icNewText As String
Dim icChar
Dim i As Long

icChar = ""
icLen = Len(icText)
For i = 1 To icLen
icChar = Mid(icText, i, 1)
Select Case Asc(icChar)
Case 192 To 217
icChar = Chr(Asc(icChar) - 127)
Case 218 To 243
icChar = Chr(Asc(icChar) - 121)
Case 244 To 253
icChar = Chr(Asc(icChar) - 196)
Case 32
icChar = Chr(32)
End Select
icNewText = icNewText + icChar
Next
Decrypt = icNewText
End Function

Private Function Convert2Hex(ByVal sAsciiData As String) As String
On Error Resume Next
Dim lDataLen As Long, icounter As Long
Dim sHexData As String, sReturnData As String
lDataLen = Len(sAsciiData)
For icounter = 1 To lDataLen
    sHexData = Hex(Asc(Mid$(sAsciiData, icounter, 1)))
    If Len(sHexData) < 2 Then sHexData = "0" & sHexData
    sReturnData = sReturnData & sHexData
    sHexData = ""
Next
Convert2Hex = sReturnData
End Function
Private Function convert2Ascii(ByVal sHexData As String) As String
On Error Resume Next
Dim lDataLen As Long, icounter As Long
Dim sAsciiData As String, sReturnData As String
lDataLen = Len(sHexData)
For icounter = 1 To lDataLen Step 2
    sAsciiData = Chr$(CLng("&H" & (Mid$(sHexData, icounter, 2))))
    sReturnData = sReturnData & sAsciiData
    sAsciiData = ""
Next
convert2Ascii = sReturnData
End Function

Public Function Release_grefreshctl()
    grefreshctl = Nothing
End Function
Public Function GISWin_Reposition(xapp As IApplication)
On Error Resume Next
    Dim pWindPos As IWindowPosition
    Set pWindPos = xapp
    pWindPos.State = esriWSNormal
       
    pWindPos.Move 1280, 0, 1280, 1024
    'pWindPos.Move 0, 0, 1280, 1024

End Function

Public Function Check_FCT_EQTID(eid As String) As String
On Error Resume Next
    Dim gintPos As Integer
    Dim tmpstr As String
    Check_FCT_EQTID = " "
    gintPos = InStr(eid, "_")
    If gintPos <= 0 Then Exit Function
    
    tmpstr = Mid(eid, gintPos + 1)
    gintPos = InStr(tmpstr, "_")
    If gintPos <= 0 Then Exit Function
    tmpstr = Mid(tmpstr, gintPos + 1)
    Check_FCT_EQTID = Mid(tmpstr, 1, 1)
    
End Function

Public Sub Refresh_EAVMS(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, eqid As String, wclause As String)
On Error GoTo ErrorHandler 'replace by next function... to remove??
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
   
    If pFeature Is Nothing Then Exit Sub
    
    Set tmpvent = New Envelope
    If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
    Set cPoint = pFeature.ShapeCopy
    
    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 148) '250
    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 195) '330
    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
    
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing

Exit Sub
ErrorHandler:
    MsgBox ("Refresh_EAVMS ERR: " & Err.Description)
End Sub

Public Sub Refresh_FullGraphicVMS(pMxDoc As IMxDocument, groupname As String, layername As String, etype As String, _
            eqid As String, wclause As String, strSystem As String)
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    Dim cline As IPolyline, cPoint As IPoint
    Dim tmpvent As IEnvelope
    Dim strdir As String
    Dim pFeatureLayer As IFeatureLayer
    
    Set pFeatureLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    Set pFeature = FindFeat_ByAttr(pFeatureLayer, wclause)
   
    If pFeature Is Nothing Then Exit Sub
    
    Set tmpvent = New Envelope
    If pFeature.Shape.GeometryType <> esriGeometryPoint Then Exit Sub
    Set cPoint = pFeature.ShapeCopy
    
    tmpvent.XMax = cPoint.X + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 24) '40
    tmpvent.XMin = tmpvent.XMax - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 148) '250
    tmpvent.YMin = cPoint.Y - ConvertPixelsToMapUnits(pMxDoc.ActiveView, 30) '50
    tmpvent.YMax = tmpvent.YMin + ConvertPixelsToMapUnits(pMxDoc.ActiveView, 195) '330
    'RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent
    'Refresh_LayerSym_Extent pMxDoc, groupname, layername    'refresh the message
    Refresh_LayerSym_Extent pMxDoc, groupname, layername, False, strSystem   'refresh the message
    grefreshctl.RefreshObj_byExtent pMxDoc, pFeatureLayer, tmpvent  'refresh status
    
    Set pFeature = Nothing
    Set cline = Nothing
    Set cPoint = Nothing
    Set tmpvent = Nothing
    Set pFeatureLayer = Nothing

Exit Sub
ErrorHandler:
    MsgBox ("Refresh_FullGraphicVMS ERR: " & Err.Description)
End Sub

Public Sub Refresh_LayerSym_Extent(pMxDoc As IMxDocument, groupname As String, layername As String, _
    bZoomIn As Boolean, strSystem As String, Optional strImgID As String = "")
    '
On Error GoTo ErrHandler

'    MsgBox ("groupname: " & groupname & " layername: " & layername & " bZoomIn: " & bZoomIn & " strSystem: " & strSystem & " strImgID: " & strImgID)
    Dim pFeatLayer As IFeatureLayer
    Set pFeatLayer = Get_pfeatureLayer(pMxDoc, groupname, layername)
    
    If pFeatLayer Is Nothing Then
        Exit Sub
    Else
        If pFeatLayer.Visible = False Then
            Exit Sub
        End If
    End If
    
    Dim pGeoFeatureLayer As IGeoFeatureLayer
    Set pGeoFeatureLayer = pFeatLayer

    Dim pFeature As IFeature
    Dim pFtrSel As IFeatureSelection
    Dim pSpFltr As ISpatialFilter

    Set pFtrSel = pFeatLayer
    
    Set pSpFltr = New SpatialFilter
    pSpFltr.SpatialRel = esriSpatialRelIntersects
    Set pSpFltr.Geometry = pMxDoc.ActiveView.Extent
    
    pFtrSel.Clear
    pFtrSel.SelectFeatures pSpFltr, esriSelectionResultNew, False
    
    Dim pUVRenderer As IUniqueValueRenderer
    Set pUVRenderer = pGeoFeatureLayer.Renderer
    
    Dim strFilePath As String
    Dim strEqt_id As String
    
    Dim pEnumFeat As IEnumFeature
    Set pEnumFeat = pMxDoc.FocusMap.FeatureSelection
    
    Dim pEnumFeatureSetup As IEnumFeatureSetup
    Set pEnumFeatureSetup = pEnumFeat 'QI
    pEnumFeatureSetup.AllFields = True

    Set pFeature = pEnumFeat.Next

    Dim strEqtType As String
    Dim strFelsType As String
    Dim bgColor As IColor
    
    'Create a null color for the transparenct color of the picture symbol
    Set bgColor = New RgbColor
    bgColor.RGB = RGB(1, 35, 99)
    
    Do While (Not pFeature Is Nothing)
            If strSystem = "KPE/MCE" Then
                strEqt_id = pFeature.Value(pFeature.Fields.FindField("EQT_ID"))
                Dim iPos1 As Integer
                iPos1 = InStr(strEqt_id, "_")
                If iPos1 > 0 Then
                    strEqtType = UCase(Left(strEqt_id, iPos1 - 1))
                End If
'                MsgBox "2 strEqtType: " & strEqtType & " strEqt_id: " & strEqt_id
                strFilePath = gresfilesDir & "AVMS\" & strEqt_id & ".bmp"
            ElseIf strSystem = "EMASPP" Then
'                MsgBox "3 strEqtType: " & strEquipType & " strEqt_id: " & strEquipID
                strEqt_id = pFeature.Value(pFeature.Fields.FindField("EQT_ID"))
                strEqtType = UCase(Mid(strEqt_id, 3, 3))
                'to clear all the image before start
                If strImgID = "clear.emf" Then
                    Select Case (strEqtType)
                        Case "TEP"
                            strFilePath = gresfilesDir & "AVMS\clear_tep.emf"
                        Case "TIP"
                            strFilePath = gresfilesDir & "AVMS\clear_tip.emf"
                        Case "TTP"
                            strFilePath = gresfilesDir & "AVMS\clear_ttp.emf"
                    End Select
                Else
                    Dim ipos As Integer
'                   MsgBox "strEqtType " & strEqtType
                    ipos = InStr(strImgID, strEqt_id)
'                   MsgBox "iPOs " & iPos
                    If ipos > 0 Then    'for the current eqt, there's a img with a seq num, use for EMAS SIM
                        strFilePath = gresfilesDir & "AVMS\PPSIM\" & strImgID 'strImgID includes.emf
    '                    MsgBox "strFilePath " & strFilePath
                    Else
                        strFilePath = gresfilesDir & "AVMS\PPSIM\" & strEqt_id & ".emf"
                    End If
                End If
'                MsgBox "strImgID " & strImgID & " strEqt_id " & strEqt_id & " strFilePath " & strFilePath
            ElseIf strSystem = "EMAS" Then
                strEqt_id = pFeature.Value(pFeature.Fields.FindField("EQT_ID"))
                strEqtType = UCase(Mid(strEqt_id, 3, 3))
                strFilePath = gresfilesDir & "AVMS\" & strEqt_id & ".emf"
            Else    'applies to EA, PGS
                strEqt_id = pFeature.Value(pFeature.Fields.FindField("EQT_ID"))
                strEqtType = UCase(Left(strEqt_id, 4))
'                MsgBox "4 strEqtType: " & strEqtType & " strEqt_id: " & strEqt_id
                strFilePath = gresfilesDir & "AVMS\" & strEqt_id & ".emf"
            End If
        'MsgBox strEQT_ID
        'strFilePath = "c:\tt0103\GIS\Res\AVMS\" & strEQT_ID & ".bmp"
        If FileExist(strFilePath) = True Then
            Dim pPMSym As IPictureMarkerSymbol
            Set pPMSym = New PictureMarkerSymbol
'            Set pPMSym = pUVRenderer.Symbol(strEQT_ID)
            Set pPMSym.Picture = LoadPicture(strFilePath)
            If (strEqtType = "RVMS") Or (strEqtType = "VMS1") Then
                pPMSym.Size = 120
            ElseIf (strEqtType = "CVMS") Or (strEqtType = "VMS2") Then    'CVMS or VMS2
                pPMSym.Size = 80
            ElseIf (strEqtType = "MVMS") Then   ' is 2 pg
                pPMSym.Size = 28
            ElseIf (strEqtType = "AVMM") Then 'is 2 page
                pPMSym.Size = 80
            ElseIf (strEqtType = "TIP") Then
                If bZoomIn = True Then
                    pPMSym.Size = 130
                Else
                    pPMSym.Size = 76
                End If
                pPMSym.BitmapTransparencyColor = bgColor
            ElseIf (strEqtType = "TEP") Then
                If bZoomIn = True Then
                    pPMSym.Size = 140
                Else
                    pPMSym.Size = 81
                End If
                pPMSym.BitmapTransparencyColor = bgColor
            ElseIf (strEqtType = "TTP") Then
                If bZoomIn = True Then
                    pPMSym.Size = 190
                Else
                    pPMSym.Size = 118
                End If
                pPMSym.BitmapTransparencyColor = bgColor
            ElseIf (strEqtType = "TSP") Then
                If bZoomIn = True Then
                    pPMSym.Size = 260
                Else
                    pPMSym.Size = 150
                End If
                pPMSym.BitmapTransparencyColor = bgColor
            ElseIf (strEqtType = "TIC") Then
                If bZoomIn = True Then
                    pPMSym.Size = 260
                Else
                    pPMSym.Size = 150
                End If
                pPMSym.BitmapTransparencyColor = bgColor
            Else 'EVMM, TIDM is 2 pg
                pPMSym.Size = 50
            End If
            pUVRenderer.Symbol(strEqt_id) = pPMSym
        Else
'            MsgBox strFilePath & " is not found."
        End If
        Set pFeature = pEnumFeat.Next
    Loop
    pFtrSel.Clear
     
    Set pGeoFeatureLayer.Renderer = pUVRenderer

    pMxDoc.ActiveView.Refresh
    pMxDoc.UpdateContents
Exit Sub
ErrHandler:
    pFtrSel.Clear
    MsgBox ("clsRefreshEvent.Refresh_LayerSym_Extent: " & Err.Description)
End Sub

Public Function FileExist(strFilePath As String) As Boolean
    Dim fso As Object

    Set fso = CreateObject("Scripting.FileSystemObject")

    If fso.fileExists(strFilePath) Then
        FileExist = True
    Else
        FileExist = False
    End If
End Function

Public Function DeleteFilesInFolder(strFilePath As String) As Boolean
'Delete all files in strFilePath folder
'C:\tt0103\GIS\Res\AVMS\PPSIM
On Error GoTo ErrHandler
    Dim fso As Object

    Set fso = CreateObject("Scripting.FileSystemObject")

    If fso.fileExists(strFilePath) Then
        'Delete files
        fso.deletefile strFilePath & "\*.*", True
        DeleteFilesInFolder = True
    Else
        DeleteFilesInFolder = False
    End If
Exit Function
ErrHandler:
    MsgBox ("ERROR (DeleteFilesInFolder): " & Err.Description)
    DeleteFilesInFolder = False
End Function

Private Function Check_WSV_EQT_LOC(fcname As String, wclause As String) As String
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    
    Check_WSV_EQT_LOC = -1
    
    FindOneObj_FromFC fcname, wclause, pFeature
    If pFeature Is Nothing Then Exit Function
    Check_WSV_EQT_LOC = pFeature.Value(pFeature.Fields.FindField("PLANT_LEVEL"))
    
    Exit Function
ErrorHandler:
    'MsgBox "Globals---Check_WSV_EQT_LOC: " & Err.Description
    Resume Next
End Function

Public Function GetEqtTypeFromEqtID(strEquipID As String, strSystem As String) As String
On Error GoTo ErrorHandler
    Dim strtype As String
    Dim ipos As Integer
    strtype = ""
    Select Case (strSystem)
        Case "EA", "PGS"    ' RVMS, CVMS, VMS1, VMS2
            strtype = UCase(Left(strEquipID, 4))
        Case "EMAS_FG"  'EMAS Full Graphic  TEP, TIP, TTP, TIC
            strtype = UCase(Mid(strEquipID, 3, 3))
        Case "KPE/MCE"  'current only MCE is full graphic MVMS, TIDM, EVMM, AVMM,
            ipos = InStr(0, strEquipID, "_")
            If ipos > 0 Then
                strtype = UCase(Left(strEquipID, ipos - 1))
            End If
    End Select
    GetEqtTypeFromEqtID = strtype
    Exit Function
ErrorHandler:
    'MsgBox "Globals---GetEqtTypeFromEqtID: " & Err.Description
    GetEqtTypeFromEqtID = ""
    Resume Next
End Function
