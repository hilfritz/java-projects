VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Communication"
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
Private THandle As Long
Private m_mflag As Boolean
Dim m_lParentWHandle As Long

Private Declare Function BringWindowToTop Lib "user32" (ByVal hwnd As Long) As Long
Private Declare Function SetParent Lib "user32" (ByVal hWndChild As Long, ByVal hWndNewParent As Long) As Long
Private Declare Function FindWindow Lib "user32" Alias "FindWindowA" (ByVal lpClassName As Any, ByVal lpWindowName As Any) As Long
Public Property Let GISWorkMode(ByVal modeflag As Boolean)
  m_mflag = modeflag
  Call gInitWorkMode(m_mflag)
End Property

Public Sub Communication_initial()
On Error GoTo EH
    'Call gCheckLog
    gPCname = ""
    gPCname = LCase(gParam_GetStationID())
    'MsgBox "pcname=" & gPCname
    
    Call gOpenLog
    'MsgBox "Finish open log file"
    Call gReadConfigFile
    'MsgBox "Start to connect to CCM"
    If blankfrm.Winsock1.State = sckClosed Then
        'Debug.Print "Connecting to CCM......"
        Call gWinsockConnect
    Else
        blankfrm.Winsock1.Close
        Call gWinsockConnect
    End If
   
    Call Start_iniTimer
    
    gSimStop_flag = False
    Exit Sub
    
EH: MsgBox "Communication_initial is error!!!----" & Err.Description
        
End Sub
Public Sub Communication_reconnect()
On Error Resume Next
    If blankfrm.Winsock1.State = sckClosed Then
        'Debug.Print "Connecting to CCM......"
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
Public Sub Communication_Terminate()
    blankfrm.Winsock1.Close
End Sub

Public Sub sending_message(SendingData As String)
    Call sent_message(SendingData)
       
End Sub
Public Sub load_charts()
On Error Resume Next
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
On Error Resume Next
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
Public Sub load_Powercharts(pts As IPointCollection)
On Error Resume Next
    Dim iret As Long
    Dim i As Integer
    For i = 0 To pts.PointCount - 1
        Select Case (i)
            Case 0
                Call load_Powerchart(frmpower.pu51_a, pts.Point(i).X, pts.Point(i).Y)
            Case 1
                Call load_Powerchart(frmpower.pu51_kv, pts.Point(i).X, pts.Point(i).Y)
            Case 2
                Call load_Powerchart(frmpower.pu51_kwh, pts.Point(i).X, pts.Point(i).Y)
            Case 3
                Call load_Powerchart(frmpower.pu52_a, pts.Point(i).X, pts.Point(i).Y)
            Case 4
                Call load_Powerchart(frmpower.pu52_kv, pts.Point(i).X, pts.Point(i).Y)
            Case 5
                Call load_Powerchart(frmpower.pu52_kwh, pts.Point(i).X, pts.Point(i).Y)
            Case 6
                Call load_Powerchart(frmpower.tf51, pts.Point(i).X, pts.Point(i).Y)
            Case 7
                Call load_Powerchart(frmpower.tf52, pts.Point(i).X, pts.Point(i).Y)
            Case 8
                Call load_Powerchart(frmpower.pu11_a, pts.Point(i).X, pts.Point(i).Y)
            Case 9
                Call load_Powerchart(frmpower.pu11_kv, pts.Point(i).X, pts.Point(i).Y)
            Case 10
                Call load_Powerchart(frmpower.pu11_kwh, pts.Point(i).X, pts.Point(i).Y)
            Case 11
                Call load_Powerchart(frmpower.pu12_a, pts.Point(i).X, pts.Point(i).Y)
            Case 12
                Call load_Powerchart(frmpower.pu12_kv, pts.Point(i).X, pts.Point(i).Y)
            Case 13
                Call load_Powerchart(frmpower.pu12_kwh, pts.Point(i).X, pts.Point(i).Y)
            Case 14
                Call load_Powerchart(frmpower.tf11, pts.Point(i).X, pts.Point(i).Y)
            Case 15
                Call load_Powerchart(frmpower.tf12, pts.Point(i).X, pts.Point(i).Y)
            Case 16
                Call load_Powerchart(frmpower.tf21, pts.Point(i).X, pts.Point(i).Y)
            Case 17
                Call load_Powerchart(frmpower.tf22, pts.Point(i).X, pts.Point(i).Y)
            Case 18
                Call load_Powerchart(frmpower.tf31, pts.Point(i).X, pts.Point(i).Y)
            Case 19
                Call load_Powerchart(frmpower.tf32, pts.Point(i).X, pts.Point(i).Y)
            Case 20
                Call load_Powerchart(frmpower.tf41, pts.Point(i).X, pts.Point(i).Y)
            Case 21
                Call load_Powerchart(frmpower.tf42, pts.Point(i).X, pts.Point(i).Y)
            '---Added for TT172---
            Case 22
                Call load_Powerchart(frmpower.tf13, pts.Point(i).X, pts.Point(i).Y)
            Case 23
                Call load_Powerchart(frmpower.tf14, pts.Point(i).X, pts.Point(i).Y)
            Case 24
                Call load_Powerchart(frmpower.tf23, pts.Point(i).X, pts.Point(i).Y)
            Case 25
                Call load_Powerchart(frmpower.tf43, pts.Point(i).X, pts.Point(i).Y)
            Case 26
                Call load_Powerchart(frmpower.tf53, pts.Point(i).X, pts.Point(i).Y)
            '---------------------
        End Select
    Next
End Sub
Private Sub load_Powerchart(obj As PictureBox, X As Long, Y As Long)
On Error Resume Next
    Dim iret As Long

    obj.Visible = False
    obj.Left = (X * Screen.TwipsPerPixelX) + (obj.Width / 3)
    obj.Top = (Y * Screen.TwipsPerPixelY) - (obj.Height / 2)
    iret = SetParent(obj.hwnd, m_lParentWHandle)
    obj.Visible = True
End Sub
Public Sub unload_Powercharts()
    frmpower.Visible = False
    frmpower.Timer1.Interval = 0
    Unload frmpower
End Sub
Public Sub SetParentHWnd(handle As Long)
    m_lParentWHandle = handle
End Sub
Public Sub mock_up(action As Integer)
    Dim conn As ADODB.Connection
'    If gfallback_flag Then
'        Set conn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
'    Else
        Set conn = OpenDBOConn
'    End If
    Dim sql As String
    Select Case action
        Case 0
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set GRAPHIC_CODE = 39, LINE1 = 'FOR HELP', LINE1A = ' ', LINE2 = '1800-CALL-LTA', LINE2A = ' ' " & _
                    "WHERE EQT_ID IN ('amvms_v3195', 'amvms_v3199', 'amvms_v3197')"
            conn.Execute sql
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set LINE1 = ' ', LINE1A = ' ', LINE1B = ' ' " & _
                    "WHERE EQT_ID IN ('aattd_v3389', 'aattd_v3387', 'aattd_v3385', 'aattd_v3383', 'aattd_v3381')"
            conn.Execute sql
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set GRAPHIC_CODE = 39, LINE1 = 'FOR HELP', LINE1A = ' ', LINE2 = '1800-CALL-LTA', LINE2A = ' ' " & _
                    "WHERE EQT_ID IN ('amvms_v3195', 'amvms_v3199', 'amvms_v3197')"
            conn.Execute sql
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set LINE1 = ' ', LINE1A = ' ', LINE1B = ' ' " & _
                    "WHERE EQT_ID IN ('aattd_v3389', 'aattd_v3387', 'aattd_v3385', 'aattd_v3383', 'aattd_v3381')"
            conn.Execute sql
        Case 1
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set GRAPHIC_CODE = 23, LINE1 = 'ACCIDENT', LINE1A = ' ', LINE2 = 'AVOID LN 4', LINE2A = ' ' " & _
                    "WHERE EQT_ID = 'amvms_v3195'"
            conn.Execute sql
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set GRAPHIC_CODE = 4, LINE1 = 'ACCIDENT', LINE1A = 'JAM AFT', LINE2 = 'AFT FORT RD', LINE2A = 'ROCHOR RD' " & _
                    "WHERE EQT_ID = 'amvms_v3199' OR EQT_ID = 'amvms_v3197'"
            conn.Execute sql
            sql = "UPDATE " & gisdbpath & "GIS_VMS_ATTR set LINE1 = 'JAM UP TO', LINE1A = 'FORT RD', LINE1B = ' ' " & _
                    "WHERE EQT_ID IN ('aattd_v3389', 'aattd_v3387', 'aattd_v3385', 'aattd_v3383', 'aattd_v3381')"
            conn.Execute sql
        Case 2
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t523', 'allus_t522', 'allus_t521', 'allus_t532'," & _
                    "'allus_t543', 'allus_t541', 'allus_t552', 'allus_t563', 'allus_t152'," & _
                    "'allus_t182', 'allus_t183', 'allus_t171', 'allus_t172', 'allus_t173'," & _
                    "'allus_t161', 'allus_t162', 'allus_t163', 'allus_t151')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t295', 'allus_t294', 'allus_t285', 'allus_t284', 'allus_t275', 'allus_t274', 'allus_t683', 'allus_t682', 'allus_t681')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t121'," & _
                    "'allus_t122', 'allus_t123', 'allus_t111', 'allus_t112', 'allus_t113'," & _
                    "'allus_t114', 'allus_t101', 'allus_t102')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t491', 'allus_t483', 'allus_t482', 'allus_t481', 'allus_t473', 'allus_t472', 'allus_t471', 'allus_t463', 'allus_t462'," & _
                    "'allus_t051', 'allus_t043', 'allus_t042', 'allus_t041', 'allus_t033', 'allus_t032', 'allus_t031', 'allus_t014', 'allus_t023', 'allus_t022', 'allus_t021'," & _
                    "'allus_t012', 'allus_t011', 'allus_t002', 'allus_t001'," & _
                    "'allus_t643', 'allus_t642', 'allus_t641', 'allus_t633', 'allus_t632', 'allus_t631', 'allus_t623', 'allus_t622', 'allus_t621', 'allus_t431', 'allus_t423', 'allus_t422', 'allus_t421', 'allus_t063', 'allus_t062', 'allus_t061'," & _
                    "'allus_t053', 'allus_t052', 'allus_t452', 'allus_t451', 'allus_t443', 'allus_t442', 'allus_t441', 'allus_t433', 'allus_t432', 'allus_t672', 'allus_t671', 'allus_t663', 'allus_t662', 'allus_t661', 'allus_t653', 'allus_t652', 'allus_t651', 'allus_t613', 'allus_t612', 'allus_t611'," & _
                    "'allus_t603', 'allus_t602', 'allus_t601', 'allus_t493', 'allus_t492', 'allus_t461', 'allus_t453')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t141', 'allus_t142'," & _
                    "'allus_t143', 'allus_t131', 'allus_t132', 'allus_t133', 'allus_t103', 'allus_t104')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t444', 'allus_t434', 'allus_t424', 'allus_t414', 'allus_t405', 'allus_t404', 'allus_t673')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t301', 'allus_t302'," & _
                    "'allus_t303', 'allus_t191', 'allus_t192', 'allus_t193', 'allus_t181', 'allus_t153', 'allus_t551', 'allus_t553'," & _
                    "'allus_t542', 'allus_t531', 'allus_t533')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t174', 'allus_t144', 'allus_t134', 'allus_t124', 'allus_t594', 'allus_t584'," & _
                    "'allus_t574', 'allus_t154', 'allus_t184', 'allus_t164', 'allus_t944', 'allus_t954', 'allus_t964', 'allus_t974', 'allus_t984', 'allus_t982', 'allus_t993', 'allus_t991', 'allus_t934', 'allus_t511', 'allus_t512', 'allus_t513', 'allus_t501', 'allus_t502', 'allus_t503', 'allus_t962'," & _
                    "'allus_t963', 'allus_t924', 'allus_t541', 'allus_t542', 'allus_t543', 'allus_t531', 'allus_t532', 'allus_t533', 'allus_t521', 'allus_t522', 'allus_t523', 'allus_t571', 'allus_t572', 'allus_t573', 'allus_t561', 'allus_t562', 'allus_t563', 'allus_t551', 'allus_t552', 'allus_t553'," & _
                    "'allus_t312', 'allus_t313', 'allus_t884', 'allus_t883', 'allus_t882', 'allus_t881', 'allus_t301', 'allus_t302', 'allus_t303', 'allus_t351'," & _
                    "'allus_t352', 'allus_t353', 'allus_t341', 'allus_t342', 'allus_t343', 'allus_t331', 'allus_t332', 'allus_t333', 'allus_t854', 'allus_t853'," & _
                    "'allus_t852', 'allus_t851', 'allus_t171', 'allus_t172', 'allus_t173', 'allus_t844', 'allus_t843', 'allus_t142', 'allus_t143', 'allus_t813'," & _
                    "'allus_t812', 'allus_t811', 'allus_t131', 'allus_t132', 'allus_t191', 'allus_t192')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t713', 'allus_t701', 'allus_t702', 'allus_t703', 'allus_t591'," & _
                    "'allus_t592', 'allus_t593', 'allus_t581', 'allus_t582', 'allus_t583', 'allus_t571', 'allus_t833', 'allus_t832'," & _
                    "'allus_t831', 'allus_t823', 'allus_t861', 'allus_t854', 'allus_t853', 'allus_t852', 'allus_t851', 'allus_t844'," & _
                    "'allus_t842', 'allus_t843', 'allus_t841', 'allus_t834', 'allus_t825', 'allus_t824', 'allus_t815', 'allus_t814')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t133', 'allus_t803', 'allus_t802', 'allus_t801'," & _
                    "'allus_t121', 'allus_t122', 'allus_t123', 'allus_t693', 'allus_t692', 'allus_t691', 'allus_t111', 'allus_t112', 'allus_t113', 'allus_t114'," & _
                    "'allus_t685', 'allus_t684', 'allus_t101', 'allus_t102', 'allus_t103', 'allus_t104')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t894', 'allus_t893', 'allus_t892', 'allus_t891', 'allus_t884', 'allus_t883', 'allus_t882', 'allus_t881'," & _
                    "'allus_t874', 'allus_t873', 'allus_t872', 'allus_t871', 'allus_t864', 'allus_t863', 'allus_t862')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t162', 'allus_t163', 'allus_t834', 'allus_t833'," & _
                    "'allus_t832', 'allus_t831', 'allus_t151', 'allus_t152', 'allus_t153')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '2' " & _
                    "where EQT_ID in ('allus_t511'," & _
                    "'allus_t512', 'allus_t513', 'allus_t501', 'allus_t502', 'allus_t503', 'allus_t391', 'allus_t392', 'allus_t393'," & _
                    "'allus_t381', 'allus_t382', 'allus_t383', 'allus_t371', 'allus_t372', 'allus_t373', 'allus_t361', 'allus_t362'," & _
                    "'allus_t363', 'allus_t351', 'allus_t352', 'allus_t353', 'allus_t341', 'allus_t342', 'allus_t343', 'allus_t331'," & _
                    "'allus_t332', 'allus_t333', 'allus_t321', 'allus_t322', 'allus_t323', 'allus_t311', 'allus_t312', 'allus_t313'," & _
                    "'allus_t572', 'allus_t573', 'allus_t561', 'allus_t562', 'allus_t822', 'allus_t821', 'allus_t813', 'allus_t812'," & _
                    "'allus_t811', 'allus_t803', 'allus_t802', 'allus_t801', 'allus_t693', 'allus_t692', 'allus_t691', 'allus_t685'," & _
                    "'allus_t684', 'allus_t914', 'allus_t924', 'allus_t934', 'allus_t944', 'allus_t954', 'allus_t964', 'allus_t974'," & _
                    "'allus_t984', 'allus_t993', 'allus_t992', 'allus_t991', 'allus_t981', 'allus_t982', 'allus_t983', 'allus_t971'," & _
                    "'allus_t972', 'allus_t973', 'allus_t961', 'allus_t962', 'allus_t963', 'allus_t711', 'allus_t712')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '1' " & _
                    "where EQT_ID in ('allus_t825', 'allus_t824', 'allus_t815', 'allus_t814', 'allus_t823'," & _
                    "'allus_t822', 'allus_t821', 'allus_t141', 'allus_t193', 'allus_t864', 'allus_t863', 'allus_t862', 'allus_t861', 'allus_t181', 'allus_t182'," & _
                    "'allus_t183', 'allus_t842', 'allus_t841', 'allus_t161', 'allus_t372', 'allus_t373', 'allus_t361', 'allus_t362', 'allus_t363', 'allus_t321'," & _
                    "'allus_t322', 'allus_t323', 'allus_t894', 'allus_t893', 'allus_t892', 'allus_t322', 'allus_t323', 'allus_t894', 'allus_t893', 'allus_t892'," & _
                    "'allus_t891', 'allus_t311', 'allus_t874', 'allus_t873', 'allus_t872', 'allus_t871', 'allus_t391', 'allus_t392', 'allus_t393', 'allus_t381', 'allus_t382', 'allus_t383'," & _
                    "'allus_t371', 'allus_t711', 'allus_t712', 'allus_t713', 'allus_t914', 'allus_t701', 'allus_t702', 'allus_t703', 'allus_t591', 'allus_t592', 'allus_t593', 'allus_t581'," & _
                    "'allus_t582', 'allus_t583', 'allus_t961', 'allus_t992', 'allus_t981', 'allus_t983', 'allus_t971', 'allus_t972', 'allus_t973')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set LINE1 = 'FIRE', LINE2 = 'NO', LINE3 = 'ENTRY' " & _
                    "where EQT_ID in ('abted_vs33', 'abted_vs40', 'abted_vs90', 'abted_vs21', 'abted_vs22'," & _
                    "'abted_vs23', 'abted_vs24', 'abted_vs31', 'abted_vs32')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set LINE1 = 'FIRE', LINE2 = 'AHEAD', LINE3 = 'STOP' " & _
                    "where EQT_ID in ('abted_vs75', 'abted_vs70', 'abted_vs61', 'abted_vs62', 'abted_vs63', 'abted_vs60')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set GRAPHIC_CODE = '0', LINE1 = 'TUNNEL FIRE', LINE2 = 'USE EXIT 6' " & _
                    "where EQT_ID in ('antmd_vs10')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set GRAPHIC_CODE = '0', LINE1 = 'TUNNEL FIRE', LINE2 = 'STOP STOP STOP' " & _
                    "where EQT_ID in ('antmd_vs15', 'antmd_vs30', 'antmd_vs55')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set GRAPHIC_CODE = '0', LINE1 = 'TUNNEL FIRE', LINE2 = 'USE EXIT 4' " & _
                    "where EQT_ID in ('antmd_vs25')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set GRAPHIC_CODE = '0', LINE1 = 'TUNNEL FIRE', LINE2 = 'USE EXIT 1B' " & _
                    "where EQT_ID in ('antmd_vs50')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_DOOR_STAIRCASE set EAST_EXIT_LIGHT = 0 " & _
                "where EQT_ID in ('axpdo_px17', 'axpdo_px20', 'axpdo_px19', 'axpdo_px18'," & _
                "'axpdo_px14', 'axpdo_px13', 'axpdo_px12', 'axpdo_px11', 'axpdo_px10'," & _
                "'axpdo_px09', 'axpdo_px08', 'axpdo_px07', 'axpdo_px16', 'axpdo_px15')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_DOOR_STAIRCASE set WEST_EXIT_LIGHT = 1 " & _
                "where EQT_ID in ('axpdo_px07', 'axpdo_px08', 'axpdo_px10', 'axpdo_px19'," & _
                "'axpdo_px18', 'axpdo_px17', 'axpdo_px16', 'axpdo_px15', 'axpdo_px14'," & _
                "'axpdo_px13', 'axpdo_px12', 'axpdo_px11', 'axpdo_px20', 'axpdo_px09')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_VENT_FAN set EQT_ON = 3 " & _
                "where EQT_ID in ('axjfa_f421', 'axjfa_f414', 'axjfa_f413', 'axjfa_f412'," & _
                "'axjfa_f411', 'axjfa_f404', 'axjfa_f403', 'axjfa_f402', 'axjfa_f401', 'axjfa_f511'," & _
                "'axjfa_f503', 'axjfa_f502', 'axjfa_f501', 'axjfa_f424', 'axjfa_f423', 'axjfa_f422'," & _
                "'axjfa_f433', 'axjfa_f432', 'axjfa_f431', 'axjfa_f444', 'axjfa_f443', 'axjfa_f442'," & _
                "'axjfa_f441', 'axjfa_f454', 'axjfa_f453', 'axjfa_f452', 'axjfa_f451', 'axjfa_f483') "
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_DOOR_STAIRCASE set TUN_DOOR_OPEN = 0 " & _
                "where EQT_ID in ('axvdo_vx03', 'axvdo_vx02', 'axvdo_vx04')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_STAIRCASE_FAN set RUNNING = 1 " & _
                "where EQT_ID in ('axpfa_es05', 'axpfa_es04', 'axpfa_es08')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_VENT_FAN set EQT_ON = 4 " & _
                "where EQT_ID in ('axjfa_f351', 'axjfa_f343', 'axjfa_f342', 'axjfa_f341'," & _
                "'axjfa_f333', 'axjfa_f332', 'axjfa_f331', 'axjfa_f312', 'axjfa_f311', 'axjfa_f302'," & _
                "'axjfa_f301', 'axjfa_f372', 'axjfa_f371', 'axjfa_f353', 'axjfa_f352', 'axjfa_f482'," & _
                "'axjfa_f481', 'axjfa_f604', 'axjfa_f603', 'axjfa_f602', 'axjfa_f601', 'axjfa_f385'," & _
                "'axjfa_f384', 'axjfa_f383', 'axjfa_f382', 'axjfa_f381', 'axjfa_f375', 'axjfa_f374'," & _
                "'axjfa_f373', 'axjfa_f602') "
            conn.Execute sql
        Case 3
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '0' " & _
                    "where EQT_ID in ('allus_t523', 'allus_t522', 'allus_t521', 'allus_t532'," & _
                    "'allus_t543', 'allus_t541', 'allus_t552', 'allus_t563', 'allus_t152'," & _
                    "'allus_t182', 'allus_t183', 'allus_t171', 'allus_t172', 'allus_t173'," & _
                    "'allus_t161', 'allus_t162', 'allus_t163', 'allus_t151', 'allus_t295', 'allus_t294'," & _
                    "'allus_t285', 'allus_t284', 'allus_t275', 'allus_t274', 'allus_t683', 'allus_t682', 'allus_t681'," & _
                    "'allus_t121', 'allus_t122', 'allus_t123', 'allus_t111', 'allus_t112', 'allus_t113'," & _
                    "'allus_t114', 'allus_t101', 'allus_t102', 'allus_t491', 'allus_t483', 'allus_t482'," & _
                    "'allus_t481', 'allus_t473', 'allus_t472', 'allus_t471', 'allus_t463', 'allus_t462'," & _
                    "'allus_t051', 'allus_t043', 'allus_t042', 'allus_t041', 'allus_t033', 'allus_t032'," & _
                    "'allus_t031', 'allus_t014', 'allus_t023', 'allus_t022', 'allus_t021', 'allus_t012'," & _
                    "'allus_t011', 'allus_t002', 'allus_t001', 'allus_t643', 'allus_t642', 'allus_t641'," & _
                    "'allus_t633', 'allus_t632', 'allus_t631', 'allus_t623', 'allus_t622', 'allus_t621'," & _
                    "'allus_t431', 'allus_t423', 'allus_t422', 'allus_t421', 'allus_t063', 'allus_t062'," & _
                    "'allus_t061', 'allus_t053', 'allus_t052', 'allus_t452', 'allus_t451', 'allus_t443'," & _
                    "'allus_t442', 'allus_t441', 'allus_t433', 'allus_t432', 'allus_t672', 'allus_t671'," & _
                    "'allus_t663', 'allus_t662', 'allus_t661', 'allus_t653', 'allus_t652', 'allus_t651'," & _
                    "'allus_t613', 'allus_t612', 'allus_t611', 'allus_t603', 'allus_t602', 'allus_t601'," & _
                    "'allus_t493', 'allus_t492', 'allus_t461', 'allus_t453')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '0' " & _
                    "where EQT_ID in ('allus_t141', 'allus_t142', 'allus_t143', 'allus_t131', 'allus_t132'," & _
                    "'allus_t133', 'allus_t103', 'allus_t104', 'allus_t444', 'allus_t434', 'allus_t424'," & _
                    "'allus_t414', 'allus_t405', 'allus_t404', 'allus_t673', 'allus_t301', 'allus_t302'," & _
                    "'allus_t303', 'allus_t191', 'allus_t192', 'allus_t193', 'allus_t181', 'allus_t153'," & _
                    "'allus_t551', 'allus_t553', 'allus_t542', 'allus_t531', 'allus_t533', 'allus_t174'," & _
                    "'allus_t144', 'allus_t134', 'allus_t124', 'allus_t594', 'allus_t584', 'allus_t574'," & _
                    "'allus_t154', 'allus_t184', 'allus_t164', 'allus_t944', 'allus_t954', 'allus_t964'," & _
                    "'allus_t974', 'allus_t984', 'allus_t982', 'allus_t993', 'allus_t991', 'allus_t934'," & _
                    "'allus_t511', 'allus_t512', 'allus_t513', 'allus_t501', 'allus_t502', 'allus_t503'," & _
                    "'allus_t962', 'allus_t963', 'allus_t924', 'allus_t541', 'allus_t542', 'allus_t543'," & _
                    "'allus_t531', 'allus_t532', 'allus_t533', 'allus_t521', 'allus_t522', 'allus_t523'," & _
                    "'allus_t571', 'allus_t572', 'allus_t573', 'allus_t561', 'allus_t562', 'allus_t563'," & _
                    "'allus_t551', 'allus_t552', 'allus_t553', 'allus_t312', 'allus_t313', 'allus_t884'," & _
                    "'allus_t883', 'allus_t882', 'allus_t881', 'allus_t301', 'allus_t302', 'allus_t303'," & _
                    "'allus_t351', 'allus_t352', 'allus_t353', 'allus_t341', 'allus_t342', 'allus_t343'," & _
                    "'allus_t331', 'allus_t332', 'allus_t333', 'allus_t854', 'allus_t853', 'allus_t852'," & _
                    "'allus_t851', 'allus_t171', 'allus_t172', 'allus_t173', 'allus_t844', 'allus_t843'," & _
                    "'allus_t142', 'allus_t143', 'allus_t813', 'allus_t812', 'allus_t811', 'allus_t131'," & _
                    "'allus_t132', 'allus_t191', 'allus_t192')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '0' " & _
                    "where EQT_ID in ('allus_t713', 'allus_t701', 'allus_t702', 'allus_t703', 'allus_t591'," & _
                    "'allus_t592', 'allus_t593', 'allus_t581', 'allus_t582', 'allus_t583', 'allus_t571', 'allus_t833', 'allus_t832'," & _
                    "'allus_t831', 'allus_t823', 'allus_t861', 'allus_t854', 'allus_t853', 'allus_t852', 'allus_t851', 'allus_t844'," & _
                    "'allus_t842', 'allus_t843', 'allus_t841', 'allus_t834', 'allus_t825', 'allus_t824', 'allus_t815', 'allus_t814'," & _
                    "'allus_t133', 'allus_t803', 'allus_t802', 'allus_t801'," & _
                    "'allus_t121', 'allus_t122', 'allus_t123', 'allus_t693', 'allus_t692', 'allus_t691', 'allus_t111', 'allus_t112', 'allus_t113', 'allus_t114'," & _
                    "'allus_t685', 'allus_t684', 'allus_t101', 'allus_t102', 'allus_t103', 'allus_t104'," & _
                    "'allus_t894', 'allus_t893', 'allus_t892', 'allus_t891', 'allus_t884', 'allus_t883', 'allus_t882', 'allus_t881'," & _
                    "'allus_t874', 'allus_t873', 'allus_t872', 'allus_t871', 'allus_t864', 'allus_t863', 'allus_t862'," & _
                    "'allus_t162', 'allus_t163', 'allus_t834', 'allus_t833'," & _
                    "'allus_t832', 'allus_t831', 'allus_t151', 'allus_t152', 'allus_t153'," & _
                    "'allus_t511', 'allus_t512', 'allus_t513', 'allus_t501', 'allus_t502', 'allus_t503', 'allus_t391', 'allus_t392', 'allus_t393'," & _
                    "'allus_t381', 'allus_t382', 'allus_t383', 'allus_t371', 'allus_t372', 'allus_t373', 'allus_t361', 'allus_t362'," & _
                    "'allus_t363', 'allus_t351', 'allus_t352', 'allus_t353', 'allus_t341', 'allus_t342', 'allus_t343', 'allus_t331'," & _
                    "'allus_t332', 'allus_t333', 'allus_t321', 'allus_t322', 'allus_t323', 'allus_t311', 'allus_t312', 'allus_t313'," & _
                    "'allus_t572', 'allus_t573', 'allus_t561', 'allus_t562', 'allus_t822', 'allus_t821', 'allus_t813', 'allus_t812'," & _
                    "'allus_t811', 'allus_t803', 'allus_t802', 'allus_t801', 'allus_t693', 'allus_t692', 'allus_t691', 'allus_t685'," & _
                    "'allus_t684', 'allus_t914', 'allus_t924', 'allus_t934', 'allus_t944', 'allus_t954', 'allus_t964', 'allus_t974'," & _
                    "'allus_t984', 'allus_t993', 'allus_t992', 'allus_t991', 'allus_t981', 'allus_t982', 'allus_t983', 'allus_t971'," & _
                    "'allus_t972', 'allus_t973', 'allus_t961', 'allus_t962', 'allus_t963', 'allus_t711', 'allus_t712')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_LUS_ATTR set GRAPHIC_CODE = '0' " & _
                    "where EQT_ID in ('allus_t825', 'allus_t824', 'allus_t815', 'allus_t814', 'allus_t823'," & _
                    "'allus_t822', 'allus_t821', 'allus_t141', 'allus_t193', 'allus_t864', 'allus_t863', 'allus_t862', 'allus_t861', 'allus_t181', 'allus_t182'," & _
                    "'allus_t183', 'allus_t842', 'allus_t841', 'allus_t161', 'allus_t372', 'allus_t373', 'allus_t361', 'allus_t362', 'allus_t363', 'allus_t321'," & _
                    "'allus_t322', 'allus_t323', 'allus_t894', 'allus_t893', 'allus_t892', 'allus_t322', 'allus_t323', 'allus_t894', 'allus_t893', 'allus_t892'," & _
                    "'allus_t891', 'allus_t311', 'allus_t874', 'allus_t873', 'allus_t872', 'allus_t871', 'allus_t391', 'allus_t392', 'allus_t393', 'allus_t381', 'allus_t382', 'allus_t383'," & _
                    "'allus_t371', 'allus_t711', 'allus_t712', 'allus_t713', 'allus_t914', 'allus_t701', 'allus_t702', 'allus_t703', 'allus_t591', 'allus_t592', 'allus_t593', 'allus_t581'," & _
                    "'allus_t582', 'allus_t583', 'allus_t961', 'allus_t992', 'allus_t981', 'allus_t983', 'allus_t971', 'allus_t972', 'allus_t973')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set LINE1 = 'KEEP', LINE2 = 'IN', LINE3 = 'LANE', " & _
                    "LINE1A = 'SPEED', LINE2A = 'LIMIT', LINE3A = '80 KPH' " & _
                    "where EQT_ID in ('abted_vs33', 'abted_vs40', 'abted_vs90', 'abted_vs21', 'abted_vs22'," & _
                    "'abted_vs23', 'abted_vs24', 'abted_vs31', 'abted_vs32'," & _
                    "'abted_vs75', 'abted_vs70', 'abted_vs61', 'abted_vs62', 'abted_vs63', 'abted_vs60')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_TUN_VMS_ATTR set GRAPHIC_CODE = 39, LINE1 = 'FOR HELP', LINE1A = ' ', LINE2 = '1800-CALL-LTA', LINE2A = ' ' " & _
                    "where EQT_ID in ('antmd_vs10', " & _
                    "'antmd_vs15', 'antmd_vs30', 'antmd_vs55', " & _
                    "'antmd_vs25', 'antmd_vs50')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_STAIRCASE_FAN set RUNNING = 0 " & _
                "where EQT_ID in ('axpfa_es05', 'axpfa_es04', 'axpfa_es08')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_DOOR_STAIRCASE set WEST_EXIT_LIGHT = 0 " & _
                "where EQT_ID in ('axpdo_px17', 'axpdo_px20', 'axpdo_px19', 'axpdo_px18'," & _
                "'axpdo_px14', 'axpdo_px13', 'axpdo_px12', 'axpdo_px11', 'axpdo_px10'," & _
                "'axpdo_px09', 'axpdo_px08', 'axpdo_px07', 'axpdo_px16', 'axpdo_px15')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_FIRE_DOOR_STAIRCASE set TUN_DOOR_OPEN = 1 " & _
                "where EQT_ID in ('axvdo_vx03', 'axvdo_vx02', 'axvdo_vx04')"
            conn.Execute sql
            sql = "Update " & gisdbpath & "GIS_PMCS_VENT_FAN set EQT_ON = 0 " & _
                "where EQT_ID in ('axjfa_f421', 'axjfa_f414', 'axjfa_f413', 'axjfa_f412'," & _
                "'axjfa_f411', 'axjfa_f404', 'axjfa_f403', 'axjfa_f402', 'axjfa_f401', 'axjfa_f511'," & _
                "'axjfa_f503', 'axjfa_f502', 'axjfa_f501', 'axjfa_f424', 'axjfa_f423', 'axjfa_f422'," & _
                "'axjfa_f433', 'axjfa_f432', 'axjfa_f431', 'axjfa_f444', 'axjfa_f443', 'axjfa_f442'," & _
                "'axjfa_f441', 'axjfa_f454', 'axjfa_f453', 'axjfa_f452', 'axjfa_f451', 'axjfa_f483'," & _
                "'axjfa_f351', 'axjfa_f343', 'axjfa_f342', 'axjfa_f341'," & _
                "'axjfa_f333', 'axjfa_f332', 'axjfa_f331', 'axjfa_f312', 'axjfa_f311', 'axjfa_f302'," & _
                "'axjfa_f301', 'axjfa_f372', 'axjfa_f371', 'axjfa_f353', 'axjfa_f352', 'axjfa_f482'," & _
                "'axjfa_f481', 'axjfa_f604', 'axjfa_f603', 'axjfa_f602', 'axjfa_f601', 'axjfa_f385'," & _
                "'axjfa_f384', 'axjfa_f383', 'axjfa_f382', 'axjfa_f381', 'axjfa_f375', 'axjfa_f374'," & _
                "'axjfa_f373', 'axjfa_f802')"
            conn.Execute sql
    End Select
    conn.Close
    Set conn = Nothing
End Sub

Public Function Clear_RefreshBufferQ()
    
    Call ClearFshBuffer(gRefresh_cmds)      'Clear refresh queue buffer
     
End Function
Public Function Check_inKPEBoundary(pMxDoc As IMxDocument, spoint As esriCore.IPoint) As Boolean
On Error Resume Next
    Check_inKPEBoundary = basIRCreation.Check_IsInKPEBnd(pMxDoc, spoint)    ' check start point is in KPE Boundary
End Function
Public Function Check_IRBlockingKPE() As Boolean
    Check_IRBlockingKPE = girblk_flag
    girblk_flag = False     'Clear girblk_flag
End Function
Public Function Check_LoginZoneID(str_zoneid As String) As Boolean
    'Check_LoginZoneID = ChkLink_ZoneID(str_zoneid)    'Check zoneID
     Check_LoginZoneID = gzoneok_flag
End Function
Public Function Clear_Zoneokflag(str_zoneid As String)
   gzoneok_flag = False             'Clear gzoneok_flag
End Function
Public Function Doing_GlobalRefresh(mgApp As IApplication)
'    Dim pMxDoc As IMxDocument
'    Set pMxDoc = mgApp.Document
'    Dim pActiveView As IActiveView
'    Set pActiveView = pMxDoc.FocusMap
'    'Set pActiveView = pMxDoc.ActiveView
'    'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, Nothing, Nothing
'    pActiveView.Refresh
    
    'RefreshActView mgApp                                        'refresh the whole view by clsRefreshEvent
    Globals.RefreshActView mgApp
End Function
Public Function Doing_GlobalRefresh1(pMxDoc As IMxDocument)
'    Dim pMxDoc As IMxDocument
'    Set pMxDoc = mgApp.Document
'    Dim pActiveView As IActiveView
'    Set pActiveView = pMxDoc.FocusMap
'    'Set pActiveView = pMxDoc.ActiveView
'    'pActiveView.PartialRefresh esriViewGeography + esriViewGraphics, Nothing, Nothing
'    pActiveView.Refresh
    
    'RefreshActView mgApp                                        'refresh the whole view by clsRefreshEvent
     'Call gLogMsgHandler("Called 1")
     grefreshctl.Map_GlobalRefresh pMxDoc
     'Call Release_grefreshctl
End Function

Public Function Doing_SelectRefresh(pMxDoc As IMxDocument)
     Globals.RefreshSelect pMxDoc
End Function

'refresh VMS message that are taken from bmp. Above EAVMSMsg can be removed
'apply to EA, PGS and MCE full graphic vms msg... MCE Tunnel also
Public Function Doing_VMSMsg_Refresh(pMxDoc As IMxDocument, groupname As String, layername As String, _
                                bZoomIn As Boolean, strSystem As String)
    Globals.Refresh_LayerSym_Extent pMxDoc, groupname, layername, bZoomIn, strSystem
End Function

