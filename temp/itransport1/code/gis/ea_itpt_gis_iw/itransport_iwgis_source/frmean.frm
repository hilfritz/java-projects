VERSION 5.00
Begin VB.Form frmean 
   Appearance      =   0  'Flat
   BackColor       =   &H80000005&
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "Graph"
   ClientHeight    =   3840
   ClientLeft      =   48
   ClientTop       =   348
   ClientWidth     =   9600
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   3840
   ScaleWidth      =   9600
   ShowInTaskbar   =   0   'False
   Begin VB.PictureBox Picture8 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   7200
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   7
      ToolTipText     =   "Double click to print..."
      Top             =   1920
      Width           =   2292
   End
   Begin VB.PictureBox Picture7 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   4800
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   6
      ToolTipText     =   "Double click to print..."
      Top             =   1920
      Width           =   2292
   End
   Begin VB.PictureBox Picture6 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   2400
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   5
      ToolTipText     =   "Double click to print..."
      Top             =   1920
      Width           =   2292
   End
   Begin VB.PictureBox Picture5 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   0
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   4
      ToolTipText     =   "Double click to print..."
      Top             =   1920
      Width           =   2292
   End
   Begin VB.PictureBox Picture4 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   7200
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   3
      ToolTipText     =   "Double click to print..."
      Top             =   0
      Width           =   2292
   End
   Begin VB.PictureBox Picture3 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   4800
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   2
      ToolTipText     =   "Double click to print..."
      Top             =   0
      Width           =   2292
   End
   Begin VB.PictureBox Picture2 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   2400
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   1
      ToolTipText     =   "Double click to print..."
      Top             =   0
      Width           =   2292
   End
   Begin VB.PictureBox Picture1 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1815
      Left            =   0
      ScaleHeight     =   1812
      ScaleWidth      =   2292
      TabIndex        =   0
      ToolTipText     =   "Double click to print..."
      Top             =   0
      Width           =   2292
      Begin VB.Timer Timer1 
         Left            =   1680
         Top             =   3000
      End
   End
End
Attribute VB_Name = "frmean"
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

'Const wan1_eqtid As String = "axane_an02"
'Const wan2_eqtid As String = "axane_an04"
'Const wan3_eqtid As String = "axane_an06"
'Const wan4_eqtid As String = "axane_an08"
'Const wan5_eqtid As String = "axane_an10"
Dim wan1(1 To 60) As Double   'Picture1---for west anenometer
Dim wan2(1 To 60) As Double
Dim wan3(1 To 60) As Double
Dim wan4(1 To 60) As Double
Dim wan5(1 To 60) As Double
Public lsizeflag1 As Boolean

'Const wvi1_eqtid As String = "axvis_vi02"
'Const wvi2_eqtid As String = "axvis_vi04"
'Const wvi3_eqtid As String = "axvis_vi06"
'Const wvi4_eqtid As String = "axvis_vi08"
'Const wvi5_eqtid As String = "axvis_vi10"
Dim wvi1(1 To 60) As Double   'Picture2---for west visibility
Dim wvi2(1 To 60) As Double
Dim wvi3(1 To 60) As Double
Dim wvi4(1 To 60) As Double
Dim wvi5(1 To 60) As Double
Public lsizeflag2 As Boolean

'Const winco1_eqtid As String = "axcot_co04"
'Const winco2_eqtid As String = "axcot_co06"
'Const winco3_eqtid As String = "axcot_co12"
'Const winco4_eqtid As String = "axcot_co14"
'Const winco5_eqtid As String = "axcot_co16"
Dim winco1(1 To 60) As Double   'Picture3---for west internal CO
Dim winco2(1 To 60) As Double
Dim winco3(1 To 60) As Double
Dim winco4(1 To 60) As Double
Dim winco5(1 To 60) As Double
Public lsizeflag3 As Boolean

'Const wexco1_eqtid As String = "axcoe_co02"
'Const wexco2_eqtid As String = "axcoe_co08"
'Const wexco3_eqtid As String = "axcoe_co10"
'Const wexco4_eqtid As String = "axcoe_co18"
Dim wexco1(1 To 60) As Double   'Picture4---for west external CO
Dim wexco2(1 To 60) As Double
Dim wexco3(1 To 60) As Double
Dim wexco4(1 To 60) As Double
Public lsizeflag4 As Boolean

'Const ean1_eqtid As String = "axane_an01"
'Const ean2_eqtid As String = "axane_an03"
'Const ean3_eqtid As String = "axane_an05"
'Const ean4_eqtid As String = "axane_an07"
Const ean5_eqtid As String = "axane_an09"
Dim ean1(1 To 60) As Double   'Picture5---for east anenometer
Dim ean2(1 To 60) As Double
Dim ean3(1 To 60) As Double
Dim ean4(1 To 60) As Double
Dim ean5(1 To 60) As Double
Public lsizeflag5 As Boolean

'Const evi1_eqtid As String = "axvis_vi01"
'Const evi2_eqtid As String = "axvis_vi03"
'Const evi3_eqtid As String = "axvis_vi05"
'Const evi4_eqtid As String = "axvis_vi07"
'Const evi5_eqtid As String = "axvis_vi09"
Dim evi1(1 To 60) As Double   'Picture6---for east visibility
Dim evi2(1 To 60) As Double
Dim evi3(1 To 60) As Double
Dim evi4(1 To 60) As Double
Dim evi5(1 To 60) As Double
Public lsizeflag6 As Boolean

'Const einco1_eqtid As String = "axcot_co03"
'Const einco2_eqtid As String = "axcot_co05"
'Const einco3_eqtid As String = "axcot_co11"
'Const einco4_eqtid As String = "axcot_co13"
'Const einco5_eqtid As String = "axcot_co15"
Dim einco1(1 To 60) As Double   'Picture7---for east internal CO
Dim einco2(1 To 60) As Double
Dim einco3(1 To 60) As Double
Dim einco4(1 To 60) As Double
Dim einco5(1 To 60) As Double
Public lsizeflag7 As Boolean

'Const eexco1_eqtid As String = "axcoe_co01"
'Const eexco2_eqtid As String = "axcoe_co07"
'Const eexco3_eqtid As String = "axcoe_co09"
'Const eexco4_eqtid As String = "axcoe_co17"
Dim eexco1(1 To 60) As Double   'Picture8---for east external CO
Dim eexco2(1 To 60) As Double
Dim eexco3(1 To 60) As Double
Dim eexco4(1 To 60) As Double
Public lsizeflag8 As Boolean

Public tolsec As Long

'Dim ventqTable As ITable
'Public Property Set pApplication(inApplication As IApplication)
'  Set m_pApp = inApplication
'End Property
Private Sub Form_Load()
On Error GoTo ErrorHandler
    Dim icount As Integer
    
    tolsec = 1
'    If gfallback_flag Then
'        Set ventqTable = OpenGEOTable(gfbackDBfileDir, "GIS_PMCS_VENT_AIRQUALITY")
'    Else
        Set ventqTable = OpenSDETable("GISDBO.GIS_PMCS_VENT_AIRQUALITY")
'    End If
    
    Call InitAirQualityEQ
    
    Picture1.AutoRedraw = True
    Picture1.FontSize = 6
    lsizeflag1 = False
    Picture1_Resize
    'wan1(tolsec) = (tolsec Mod 6) + 1#
    'wan2(tolsec) = (tolsec Mod 6) + 8#
    'wan3(tolsec) = (tolsec Mod 6) + 14#
    'wan4(tolsec) = (tolsec Mod 6) + 20#
    'wan5(tolsec) = (tolsec Mod 6) + 30#
    wan1(tolsec) = 0
    wan2(tolsec) = 0
    wan3(tolsec) = 0
    wan4(tolsec) = 0
    wan5(tolsec) = 0
    Call Set_WAN_Value(wan1_eqtid)
    Call Set_WAN_Value(wan2_eqtid)
    Call Set_WAN_Value(wan3_eqtid)
    Call Set_WAN_Value(wan4_eqtid)
    Call Set_WAN_Value(wan5_eqtid)
    
    Call Get_WAN_Value(tolsec)
    'MsgBox "wan: " & wan1(1) & "," & wan2(1) & "," & wan3(1) & "," & wan4(1) & "," & wan5(1)
    Call render_wan(Picture1)
    
    Picture2.AutoRedraw = True
    lsizeflag2 = False
    Picture2_Resize
    'wvi1(tolsec) = ((tolsec Mod 2) + 1#) * 0.001
    'wvi2(tolsec) = ((tolsec Mod 2) + 4#) * 0.001
    'wvi3(tolsec) = ((tolsec Mod 2) + 6#) * 0.001
    'wvi4(tolsec) = ((tolsec Mod 2) + 8#) * 0.001
    'wvi5(tolsec) = ((tolsec Mod 2) + 10#) * 0.001
    wvi1(tolsec) = 0
    wvi2(tolsec) = 0
    wvi3(tolsec) = 0
    wvi4(tolsec) = 0
    wvi5(tolsec) = 0
    Call Set_WVI_Value(wvi1_eqtid)
    Call Set_WVI_Value(wvi2_eqtid)
    Call Set_WVI_Value(wvi3_eqtid)
    Call Set_WVI_Value(wvi4_eqtid)
    Call Set_WVI_Value(wvi5_eqtid)
    
    Call Get_WVI_Value(tolsec)
    'MsgBox "wvi: " & wvi1(1) & "," & wvi2(1) & "," & wvi3(1) & "," & wvi4(1) & "," & wvi5(1)
    Call render_wvi(Picture2)
    
    Picture3.AutoRedraw = True
    lsizeflag3 = False
    Picture3_Resize
    'winco1(tolsec) = ((tolsec Mod 5) + 1#) * 10
    'winco2(tolsec) = ((tolsec Mod 5) + 10#) * 10
    'winco3(tolsec) = ((tolsec Mod 5) + 20#) * 10
    'winco4(tolsec) = ((tolsec Mod 5) + 30#) * 10
    'winco5(tolsec) = ((tolsec Mod 5) + 40#) * 10
    winco1(tolsec) = 0
    winco2(tolsec) = 0
    winco3(tolsec) = 0
    winco4(tolsec) = 0
    winco5(tolsec) = 0
    Call Set_WINCO_Value(winco1_eqtid)
    Call Set_WINCO_Value(winco2_eqtid)
    Call Set_WINCO_Value(winco3_eqtid)
    Call Set_WINCO_Value(winco4_eqtid)
    Call Set_WINCO_Value(winco5_eqtid)
    
    Call Get_WINCO_Value(tolsec)
    'MsgBox "winco: " & winco1(1) & "," & winco2(1) & "," & winco3(1) & "," & winco4(1) & "," & winco5(1)
    Call render_winco(Picture3)
    
    Picture4.AutoRedraw = True
    Picture4.FontSize = 8
    lsizeflag4 = False
    Picture4_Resize
    'wexco1(tolsec) = ((tolsec Mod 5) + 1#) * 10
    'wexco2(tolsec) = ((tolsec Mod 5) + 10#) * 10
    'wexco3(tolsec) = ((tolsec Mod 5) + 20#) * 10
    'wexco4(tolsec) = ((tolsec Mod 5) + 30#) * 10
    wexco1(tolsec) = 0
    wexco2(tolsec) = 0
    wexco3(tolsec) = 0
    wexco4(tolsec) = 0
    Call Set_WEXCO_Value(wexco1_eqtid)
    Call Set_WEXCO_Value(wexco2_eqtid)
    Call Set_WEXCO_Value(wexco3_eqtid)
    Call Set_WEXCO_Value(wexco4_eqtid)
    
    Call Get_WEXCO_Value(tolsec)
    'MsgBox "wexco: " & wexco1(1) & "," & wexco2(1) & "," & wexco3(1) & "," & wexco4(1)
    Call render_wexco(Picture4)
    
    Picture5.AutoRedraw = True
    lsizeflag5 = False
    Picture5_Resize
    'ean1(tolsec) = (tolsec Mod 6) + 1#
    'ean2(tolsec) = (tolsec Mod 6) + 8#
    'ean3(tolsec) = (tolsec Mod 6) + 14#
    'ean4(tolsec) = (tolsec Mod 6) + 20#
    'ean5(tolsec) = (tolsec Mod 6) + 30#
    ean1(tolsec) = 0
    ean2(tolsec) = 0
    ean3(tolsec) = 0
    ean4(tolsec) = 0
    ean5(tolsec) = 0
    Call Set_EAN_Value(ean1_eqtid)
    Call Set_EAN_Value(ean2_eqtid)
    Call Set_EAN_Value(ean3_eqtid)
    Call Set_EAN_Value(ean4_eqtid)
    Call Set_EAN_Value(ean5_eqtid)
    
    Call Get_EAN_Value(tolsec)
    'MsgBox "ean: " & ean1(1) & "," & ean2(1) & "," & ean3(1) & "," & ean4(1) & "," & ean5(1)
    Call render_ean(Picture5)
    
    Picture6.AutoRedraw = True
    lsizeflag6 = False
    Picture6_Resize
    'evi1(tolsec) = ((tolsec Mod 2) + 1#) * 0.001
    'evi2(tolsec) = ((tolsec Mod 2) + 4#) * 0.001
    'evi3(tolsec) = ((tolsec Mod 2) + 6#) * 0.001
    'evi4(tolsec) = ((tolsec Mod 2) + 8#) * 0.001
    'evi5(tolsec) = ((tolsec Mod 2) + 10#) * 0.001
    evi1(tolsec) = 0
    evi2(tolsec) = 0
    evi3(tolsec) = 0
    evi4(tolsec) = 0
    evi5(tolsec) = 0
    Call Set_EVI_Value(evi1_eqtid)
    Call Set_EVI_Value(evi2_eqtid)
    Call Set_EVI_Value(evi3_eqtid)
    Call Set_EVI_Value(evi4_eqtid)
    Call Set_EVI_Value(evi5_eqtid)
    
    Call Get_EVI_Value(tolsec)
    'MsgBox "evi: " & evi1(1) & "," & evi2(1) & "," & evi3(1) & "," & evi4(1) & "," & evi5(1)
    Call render_evi(Picture6)
    
    Picture7.AutoRedraw = True
    lsizeflag7 = False
    Picture7_Resize
    'einco1(tolsec) = ((tolsec Mod 5) + 1#) * 10#
    'einco2(tolsec) = ((tolsec Mod 5) + 10#) * 10#
    'einco3(tolsec) = ((tolsec Mod 5) + 20#) * 10#
    'einco4(tolsec) = ((tolsec Mod 5) + 30#) * 10#
    'einco5(tolsec) = ((tolsec Mod 5) + 40#) * 10#
    einco1(tolsec) = 0
    einco2(tolsec) = 0
    einco3(tolsec) = 0
    einco4(tolsec) = 0
    einco5(tolsec) = 0
    Call Set_EINCO_Value(einco1_eqtid)
    Call Set_EINCO_Value(einco2_eqtid)
    Call Set_EINCO_Value(einco3_eqtid)
    Call Set_EINCO_Value(einco4_eqtid)
    Call Set_EINCO_Value(einco5_eqtid)
    
    Call Get_EINCO_Value(tolsec)
    'MsgBox "einco: " & einco1(1) & "," & einco2(1) & "," & einco3(1) & "," & einco4(1) & "," & einco5(1)
    Call render_einco(Picture7)
    
    Picture8.AutoRedraw = True
    lsizeflag8 = False
    Picture8_Resize
    'eexco1(tolsec) = ((tolsec Mod 5) + 1#) * 10#
    'eexco2(tolsec) = ((tolsec Mod 5) + 10#) * 10#
    'eexco3(tolsec) = ((tolsec Mod 5) + 20#) * 10#
    'eexco4(tolsec) = ((tolsec Mod 5) + 30#) * 10#
    eexco1(tolsec) = 0
    eexco2(tolsec) = 0
    eexco3(tolsec) = 0
    eexco4(tolsec) = 0
    Call Set_EEXCO_Value(eexco1_eqtid)
    Call Set_EEXCO_Value(eexco2_eqtid)
    Call Set_EEXCO_Value(eexco3_eqtid)
    Call Set_EEXCO_Value(eexco4_eqtid)
    
    Call Get_EEXCO_Value(tolsec)
    'MsgBox "eexco: " & eexco1(1) & "," & eexco2(1) & "," & eexco3(1) & "," & eexco4(1)
    Call render_eexco(Picture8)
    
    Timer1.Enabled = True
    Timer1.Interval = 1000              'Start 1 sec timer
    
    Exit Sub
ErrorHandler:
    'MsgBox "Form_Load: " & Err.Description
    Resume Next
End Sub
Private Function Get_WAN_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan1_eqtid)
'    If tempstr <> "" Then wan1(mtolsec) = CDbl(tempstr)
'    'MsgBox "wan1=" & wan1_eqtid & "," & wan1(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan2_eqtid)
'    If tempstr <> "" Then wan2(mtolsec) = CDbl(tempstr)
'    'MsgBox "wan=" & wan2_eqtid & "," & wan2(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan3_eqtid)
'    If tempstr <> "" Then wan3(mtolsec) = CDbl(tempstr)
'    'MsgBox "wan3=" & wan3_eqtid & "," & wan3(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan4_eqtid)
'    If tempstr <> "" Then wan4(mtolsec) = CDbl(tempstr)
'    'MsgBox "wan4=" & wan4_eqtid & "," & wan4(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan5_eqtid)
'    If tempstr <> "" Then wan5(mtolsec) = CDbl(tempstr)
'    'MsgBox "wan5=" & wan5_eqtid & "," & wan5(mtolsec)
    wan1(mtolsec) = gWan1
    wan2(mtolsec) = gWan2
    wan3(mtolsec) = gWan3
    wan4(mtolsec) = gWan4
    wan5(mtolsec) = gWan5
    
End Function
Private Function Get_WVI_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi1_eqtid)
'    If tempstr <> "" Then wvi1(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi2_eqtid)
'    If tempstr <> "" Then wvi2(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi3_eqtid)
'    If tempstr <> "" Then wvi3(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi4_eqtid)
'    If tempstr <> "" Then wvi4(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi5_eqtid)
'    If tempstr <> "" Then wvi5(mtolsec) = CDbl(tempstr)
    wvi1(mtolsec) = gWvi1
    wvi2(mtolsec) = gWvi2
    wvi3(mtolsec) = gWvi3
    wvi4(mtolsec) = gWvi4
    wvi5(mtolsec) = gWvi5
End Function
Private Function Get_WINCO_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco1_eqtid)
'    If tempstr <> "" Then winco1(mtolsec) = CDbl(tempstr)
'    'MsgBox "winco1=" & winco1_eqtid & "," & winco1(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco2_eqtid)
'    If tempstr <> "" Then winco2(mtolsec) = CDbl(tempstr)
'     'MsgBox "winco2=" & winco2_eqtid & "," & winco2(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco3_eqtid)
'    If tempstr <> "" Then winco3(mtolsec) = CDbl(tempstr)
'     'MsgBox "winco3=" & winco3_eqtid & "," & winco3(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco4_eqtid)
'     'MsgBox "winco4=" & winco4_eqtid & "," & winco4(mtolsec)
'    If tempstr <> "" Then winco4(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco5_eqtid)
'    If tempstr <> "" Then winco5(mtolsec) = CDbl(tempstr)
'     'MsgBox "winco5=" & winco5_eqtid & "," & winco5(mtolsec)
    winco1(mtolsec) = gWinco1
    winco2(mtolsec) = gWinco2
    winco3(mtolsec) = gWinco3
    winco4(mtolsec) = gWinco4
    winco5(mtolsec) = gWinco5
End Function
Private Function Get_WEXCO_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco1_eqtid)
'    If tempstr <> "" Then wexco1(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco2_eqtid)
'    If tempstr <> "" Then wexco2(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco3_eqtid)
'    If tempstr <> "" Then wexco3(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco4_eqtid)
'    If tempstr <> "" Then wexco4(mtolsec) = CDbl(tempstr)
    wexco1(mtolsec) = gWexco1
    wexco2(mtolsec) = gWexco2
    wexco3(mtolsec) = gWexco3
    wexco4(mtolsec) = gWexco4
       
End Function
Private Function Get_EAN_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean1_eqtid)
'    If tempstr <> "" Then ean1(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean2_eqtid)
'    If tempstr <> "" Then ean2(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean3_eqtid)
'    If tempstr <> "" Then ean3(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean4_eqtid)
'    If tempstr <> "" Then ean4(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean5_eqtid)
'    If tempstr <> "" Then ean5(mtolsec) = CDbl(tempstr)
    ean1(mtolsec) = gEan1
    ean2(mtolsec) = gEan2
    ean3(mtolsec) = gEan3
    ean4(mtolsec) = gEan4
    ean5(mtolsec) = gEan5
End Function
Private Function Get_EVI_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi1_eqtid)
'    If tempstr <> "" Then evi1(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi2_eqtid)
'    If tempstr <> "" Then evi2(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi3_eqtid)
'    If tempstr <> "" Then evi3(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi4_eqtid)
'    If tempstr <> "" Then evi4(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi5_eqtid)
'    If tempstr <> "" Then evi5(mtolsec) = CDbl(tempstr)
     evi1(mtolsec) = gEvi1
     evi2(mtolsec) = gEvi2
     evi3(mtolsec) = gEvi3
     evi4(mtolsec) = gEvi4
     evi5(mtolsec) = gEvi5
     
End Function
Private Function Get_EINCO_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco1_eqtid)
'    If tempstr <> "" Then einco1(mtolsec) = CDbl(tempstr)
'    'MsgBox "einco1=" & einco1_eqtid & "," & einco1(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco2_eqtid)
'    If tempstr <> "" Then einco2(mtolsec) = CDbl(tempstr)
'    'MsgBox "einco2=" & einco2_eqtid & "," & einco2(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco3_eqtid)
'    If tempstr <> "" Then einco3(mtolsec) = CDbl(tempstr)
'    'MsgBox "einco3=" & einco3_eqtid & "," & einco3(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco4_eqtid)
'    If tempstr <> "" Then einco4(mtolsec) = CDbl(tempstr)
'    'MsgBox "einco4=" & einco4_eqtid & "," & einco4(mtolsec)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco5_eqtid)
'    If tempstr <> "" Then einco5(mtolsec) = CDbl(tempstr)
'    'MsgBox "einco5=" & einco5_eqtid & "," & einco5(mtolsec)
    einco1(mtolsec) = gEinco1
    einco2(mtolsec) = gEinco2
    einco3(mtolsec) = gEinco3
    einco4(mtolsec) = gEinco4
    einco5(mtolsec) = gEinco5
    
End Function
Private Function Get_EEXCO_Value(mtolsec As Long)
    Dim tempstr As String
    
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco1_eqtid)
'    If tempstr <> "" Then eexco1(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco2_eqtid)
'    If tempstr <> "" Then eexco2(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco3_eqtid)
'    If tempstr <> "" Then eexco3(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco4_eqtid)
'    If tempstr <> "" Then eexco4(mtolsec) = CDbl(tempstr)
    eexco1(mtolsec) = gEexco1
    eexco2(mtolsec) = gEexco2
    eexco3(mtolsec) = gEexco3
    eexco4(mtolsec) = gEexco4
    
End Function

Private Sub render_wvi(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 0.012            ' Set to find range of data
    Minima = 0#
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
    
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 6
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 12
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag2 Then
        For Ndx = YMin To YMax Step YDelta / 6
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = ((Format(Ndx, "0.000")))
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 6) * 2
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = ((Format(Ndx, "0.000")))
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("vi02", "vi04", "vi06", "vi08", "vi10")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255), RGB(128, 0, 128))
    Dim iy As Integer
    iy = 0
    For Ndt = XMin To XMax Step XDelta / 5
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = wvi1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wvi1(icount)), myColor(0)
        OldY = wvi1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = wvi2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wvi2(icount)), myColor(1)
        OldY = wvi2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = wvi3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wvi3(icount)), myColor(2)
        OldY = wvi3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = wvi4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wvi4(icount)), myColor(3)
        OldY = wvi4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    OldY = wvi5(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wvi5(icount)), myColor(4)
        OldY = wvi5(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "West visibility"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_wvi: " & Err.Description
    Resume Next
End Sub
Private Sub render_wan(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 35              ' Set to find range of data
    Minima = 0
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 7
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 35
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag1 Then
        For Ndx = YMin To YMax Step (YDelta / 7)
            txt = Trim(Str(Int(Ndx)))                       'Generate legend
            obj.CurrentX = 0 - obj.TextWidth(txt & "    ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 7) * 2
            txt = Trim(Str(Int(Ndx)))                       'Generate legend
            obj.CurrentX = 0 - obj.TextWidth(txt & "    ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
        Next Ndx
    End If
    
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("an02", "an04", "an06", "an08", "an10")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255), RGB(128, 0, 128))
    
    Dim iy As Integer
    iy = 0
    For Ndt = XMin To XMax Step XDelta / 5
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = wan1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wan1(icount)), myColor(0)
        OldY = wan1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = wan2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wan2(icount)), myColor(1)
        OldY = wan2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = wan3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wan3(icount)), myColor(2)
        OldY = wan3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = wan4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wan4(icount)), myColor(3)
        OldY = wan4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    OldY = wan5(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wan5(icount)), myColor(4)
        OldY = wan5(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "West anenometer"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_wan: " & Err.Description
    Resume Next
End Sub
Private Sub render_winco(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 500           ' Set to find range of data
    Minima = 0
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 50
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag3 Then
        For Ndx = YMin To YMax Step YDelta / 10
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 10) * 2
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("co04", "co06", "co12", "co14", "co16")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255), RGB(128, 0, 128))
    Dim iy As Integer
    iy = 0
    
    For Ndt = XMin To XMax Step XDelta / 5
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = winco1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, winco1(icount)), myColor(0)
        OldY = winco1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = winco2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, winco2(icount)), myColor(1)
        OldY = winco2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = winco3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, winco3(icount)), myColor(2)
        OldY = winco3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = winco4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, winco4(icount)), myColor(3)
        OldY = winco4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    OldY = winco5(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, winco5(icount)), myColor(4)
        OldY = winco5(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "West internal CO"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_winco: " & Err.Description
    Resume Next
End Sub
Private Sub render_wexco(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 500           ' Set to find range of data
    Minima = 0
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 50
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 7
    obj.ForeColor = vbWhite
    If lsizeflag4 Then
        For Ndx = YMin To YMax Step YDelta / 10
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 10) * 2
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("co02", "co08", "co10", "co18")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255))
    Dim iy As Integer
    iy = 0
    
    For Ndt = XMin To XMax Step XDelta / 4
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 7
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = wexco1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wexco1(icount)), myColor(0)
        OldY = wexco1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = wexco2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wexco2(icount)), myColor(1)
        OldY = wexco2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = wexco3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wexco3(icount)), myColor(2)
        OldY = wexco3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = wexco4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, wexco4(icount)), myColor(3)
        OldY = wexco4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    'Print Title
    txt = "West external CO"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_wexco: " & Err.Description
    Resume Next
End Sub
Private Sub render_ean(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 35              ' Set to find range of data
    Minima = 0
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
    
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 7
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 35
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag5 Then
        For Ndx = YMin To YMax Step YDelta / 7
            txt = Trim(Str(Int(Ndx)))                       'Generate legend
            obj.CurrentX = 0 - obj.TextWidth(txt & "    ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 7) * 2
            txt = Trim(Str(Int(Ndx)))                       'Generate legend
            obj.CurrentX = 0 - obj.TextWidth(txt & "    ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("an01", "an03", "an05", "an07", "an09")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255), RGB(128, 0, 128))
    Dim iy As Integer
    iy = 0
    For Ndt = XMin To XMax Step XDelta / 5
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = ean1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, ean1(icount)), myColor(0)
        OldY = ean1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = ean2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, ean2(icount)), myColor(1)
        OldY = ean2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = ean3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, ean3(icount)), myColor(2)
        OldY = ean3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = ean4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, ean4(icount)), myColor(3)
        OldY = ean4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    OldY = ean5(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, ean5(icount)), myColor(4)
        OldY = ean5(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "East anenometer"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_ean: " & Err.Description
    Resume Next
End Sub
Private Sub render_evi(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 0.012            ' Set to find range of data
    Minima = 0#
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 6
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 12
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag6 Then
        For Ndx = YMin To YMax Step YDelta / 6
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = ((Format(Ndx, "0.000")))
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 6) * 2
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = ((Format(Ndx, "0.000")))
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("vi01", "vi03", "vi05", "vi07", "vi09")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255), RGB(128, 0, 128))
    Dim iy As Integer
    iy = 0
    For Ndt = XMin To XMax Step XDelta / 5
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = evi1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, evi1(icount)), myColor(0)
        OldY = evi1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = evi2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, evi2(icount)), myColor(1)
        OldY = evi2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = evi3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, evi3(icount)), myColor(2)
        OldY = evi3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = evi4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, evi4(icount)), myColor(3)
        OldY = evi4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    OldY = evi5(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, evi5(icount)), myColor(4)
        OldY = evi5(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "East Visibility"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_evi: " & Err.Description
    Resume Next
End Sub
Private Sub render_einco(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 500           ' Set to find range of data
    Minima = 0
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
    
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 50
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag7 Then
        For Ndx = YMin To YMax Step YDelta / 10
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 10) * 2
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("co03", "co05", "co11", "co13", "co15")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255), RGB(128, 0, 128))
    Dim iy As Integer
    iy = 0
    
    For Ndt = XMin To XMax Step XDelta / 5
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = einco1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, einco1(icount)), myColor(0)
        OldY = einco1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = einco2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, einco2(icount)), myColor(1)
        OldY = einco2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = einco3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, einco3(icount)), myColor(2)
        OldY = einco3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = einco4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, einco4(icount)), myColor(3)
        OldY = einco4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 6"
    OldY = einco5(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, einco5(icount)), myColor(4)
        OldY = einco5(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "East internal CO"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    Exit Sub
ErrorHandler:
    'MsgBox "render_einco: " & Err.Description
    Resume Next
End Sub
Private Sub render_eexco(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 500           ' Set to find range of data
    Minima = 0
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.2)
    BorderXmax = Points * 1.05
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.2
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 50
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag8 Then
        For Ndx = YMin To YMax Step YDelta / 10
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 10) * 2
            'Txt = Str$((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & "   ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    'MsgBox "Step 1"
    Dim myArray As Variant
    Dim myColor As Variant
    myArray = Array("co01", "co07", "co09", "co17")
    myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'myColor = Array(RGB(0, 0, 160), RGB(0, 128, 0), RGB(255, 0, 0), RGB(0, 197, 255))
    Dim iy As Integer
    iy = 0
    
    For Ndt = XMin To XMax Step XDelta / 4
        txt = Trim(myArray(iy))
        obj.ForeColor = myColor(iy)
        obj.FontSize = 8
        iy = iy + 1
        obj.CurrentX = Ndt
        obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(txt)) / 3
        obj.Print txt
    Next Ndt
    obj.ForeColor = vbWhite
    obj.FontSize = 8
    'MsgBox "Ndt=" & Ndt
    'MsgBox "iy=" & iy
    'MsgBox "Step 2"
    OldY = eexco1(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, eexco1(icount)), myColor(0)
        OldY = eexco1(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 3"
    OldY = eexco2(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, eexco2(icount)), myColor(1)
        OldY = eexco2(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 4"
    OldY = eexco3(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, eexco3(icount)), myColor(2)
        OldY = eexco3(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    'MsgBox "Step 5"
    OldY = eexco4(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, eexco4(icount)), myColor(3)
        OldY = eexco4(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
    txt = "East external CO"
    obj.CurrentX = XMin
    obj.CurrentY = Minima + (obj.TextHeight(txt)) / 6
    obj.Print txt
    
    Exit Sub
ErrorHandler:
    MsgBox "render_eexco: " & Err.Description
End Sub

Private Sub Form_Unload(Cancel As Integer)
    Set ventqTable = Nothing
End Sub

Private Sub Picture1_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag4 Or lsizeflag5 Or lsizeflag6 Or lsizeflag7 Or lsizeflag8 Then Exit Sub
    
    lsizeflag1 = Not lsizeflag1
    frmean.Picture1.Visible = False
    Picture1_Resize
    frmean.Picture1.Visible = True
End Sub

Private Sub Picture1_Resize()
On Error Resume Next
    If lsizeflag1 Then
        If Screen.Width < 30720 Then
            frmean.Picture1.Left = (Screen.Width - frmean.Picture1.Width) / 2
        Else
            frmean.Picture1.Left = (Screen.Width / 2 - frmean.Picture1.Width) / 2
        End If
        frmean.Picture1.Top = (Screen.Height - frmean.Picture1.Height) / 2
        'frmean.Picture1.Left = 200
        frmean.Picture1.Height = 2815
        'frmean.Picture1.Top = Screen.Height - frmean.Picture1.Height - 2000
        frmean.Picture1.Width = 4935
        'frmean.Picture1.BorderStyle = 1
        'frmean.Picture1.BackColor = RGB(222, 232, 250)
        'frmean.Picture1.BackColor = RGB(255, 255, 213)
        frmean.Picture1.BackColor = RGB(0, 0, 64)
        'frmean.Picture1.Refresh
    Else
        frmean.Picture1.Width = 2800
        frmean.Picture1.Height = 1815
        frmean.Picture1.Top = Screen.Height - frmean.Picture1.Height - 2000
        frmean.Picture1.Left = 200
        'frmean.Picture1.BackColor = RGB(0, 38, 99)
        frmean.Picture1.BackColor = vbBlack
        'frmean.Picture1.BorderStyle = 0
        'frmean.Picture1.Refresh
    End If
End Sub
Private Sub Picture2_DblClick()
    If lsizeflag1 Or lsizeflag3 Or lsizeflag4 Or lsizeflag5 Or lsizeflag6 Or lsizeflag7 Or lsizeflag8 Then Exit Sub
    lsizeflag2 = Not lsizeflag2
    frmean.Picture2.Visible = False
    Picture2_Resize
    frmean.Picture2.Visible = True
End Sub
Private Sub Picture2_Resize()
On Error Resume Next
    If lsizeflag2 Then
        'frmean.Picture2.Left = (Screen.Width - frmean.Picture2.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture2.Left = (Screen.Width - frmean.Picture2.Width) / 2
        Else
            frmean.Picture2.Left = (Screen.Width / 2 - frmean.Picture2.Width) / 2
        End If
        frmean.Picture2.Top = (Screen.Height - frmean.Picture2.Height) / 2
        'frmean.Picture2.Left = 200
        frmean.Picture2.Height = 2815
        'frmean.Picture2.Top = frmean.Picture1.Top - frmean.Picture2.Height - 100
        frmean.Picture2.Width = 4935
        'frmean.Picture2.BackColor = RGB(255, 255, 213)
        'frmean.Picture2.BackColor = RGB(222, 232, 250)
        frmean.Picture2.BackColor = RGB(0, 0, 64)
    Else
        frmean.Picture2.Width = 2800
        frmean.Picture2.Height = 1815
        frmean.Picture2.Top = frmean.Picture1.Top - frmean.Picture2.Height - 100
        frmean.Picture2.Left = 200
        'frmean.Picture2.BackColor = RGB(0, 38, 99)
        frmean.Picture2.BackColor = vbBlack
    End If
End Sub

Private Sub Picture3_DblClick()
    If lsizeflag2 Or lsizeflag1 Or lsizeflag4 Or lsizeflag5 Or lsizeflag6 Or lsizeflag7 Or lsizeflag8 Then Exit Sub
    
    lsizeflag3 = Not lsizeflag3
    frmean.Picture3.Visible = False
    Picture3_Resize
    frmean.Picture3.Visible = True
End Sub

Private Sub Picture3_Resize()
    If lsizeflag3 Then
        'frmean.Picture3.Left = (Screen.Width - frmean.Picture3.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture3.Left = (Screen.Width - frmean.Picture3.Width) / 2
        Else
            frmean.Picture3.Left = (Screen.Width / 2 - frmean.Picture3.Width) / 2
        End If
        frmean.Picture3.Top = (Screen.Height - frmean.Picture3.Height) / 2
        'frmean.Picture3.Left = 200
        frmean.Picture3.Height = 2815
        'frmean.Picture3.Top = frmean.Picture2.Top - frmean.Picture3.Height - 100
        frmean.Picture3.Width = 4935
        'frmean.Picture3.BackColor = RGB(255, 255, 213)
        'frmean.Picture3.BackColor = RGB(222, 232, 250)
        frmean.Picture3.BackColor = RGB(0, 0, 64)
    Else
        
        frmean.Picture3.Height = 1815
        frmean.Picture3.Width = 2800
        frmean.Picture3.Top = frmean.Picture2.Top - frmean.Picture3.Height - 100
        frmean.Picture3.Left = 200
        'frmean.Picture3.BackColor = RGB(0, 38, 99)
        frmean.Picture3.BackColor = vbBlack
        
    End If
End Sub

Private Sub Picture4_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag1 Or lsizeflag5 Or lsizeflag6 Or lsizeflag7 Or lsizeflag8 Then Exit Sub
    
    lsizeflag4 = Not lsizeflag4
    frmean.Picture4.Visible = False
    Picture4_Resize
    frmean.Picture4.Visible = True
End Sub

Private Sub Picture4_Resize()
    If lsizeflag4 Then
        'frmean.Picture4.Left = (Screen.Width - frmean.Picture4.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture4.Left = (Screen.Width - frmean.Picture4.Width) / 2
        Else
            frmean.Picture4.Left = (Screen.Width / 2 - frmean.Picture4.Width) / 2
        End If
        frmean.Picture4.Top = (Screen.Height - frmean.Picture4.Height) / 2
        'frmean.Picture4.Left = 200
        frmean.Picture4.Height = 2815
        'frmean.Picture4.Top = frmean.Picture3.Top - frmean.Picture4.Height - 100
        frmean.Picture4.Width = 4935
        'frmean.Picture4.BackColor = RGB(255, 255, 213)
        'frmean.Picture4.BackColor = RGB(222, 232, 250)
        frmean.Picture4.BackColor = RGB(0, 0, 64)
    Else
        
        frmean.Picture4.Height = 1815
        frmean.Picture4.Width = 2800
        frmean.Picture4.Top = frmean.Picture3.Top - frmean.Picture4.Height - 100
        frmean.Picture4.Left = 200
        'frmean.Picture4.BackColor = RGB(0, 38, 99)
        frmean.Picture4.BackColor = vbBlack
    End If
End Sub

Private Sub Picture5_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag4 Or lsizeflag1 Or lsizeflag6 Or lsizeflag7 Or lsizeflag8 Then Exit Sub
    
    lsizeflag5 = Not lsizeflag5
    frmean.Picture5.Visible = False
    Picture5_Resize
    frmean.Picture5.Visible = True
End Sub

Private Sub Picture5_Resize()
    If lsizeflag5 Then
        'frmean.Picture5.Left = (Screen.Width - frmean.Picture5.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture5.Left = (Screen.Width - frmean.Picture5.Width) / 2
        Else
            frmean.Picture5.Left = (Screen.Width / 2 - frmean.Picture5.Width) / 2
        End If
        frmean.Picture5.Top = (Screen.Height - frmean.Picture5.Height) / 2
        'frmean.Picture5.Left = 200
        frmean.Picture5.Height = 2815
        'frmean.Picture5.Top = frmean.Picture4.Top - frmean.Picture5.Height - 100
        frmean.Picture5.Width = 4935
        'frmean.Picture5.BackColor = RGB(255, 255, 213)
        'frmean.Picture5.BackColor = RGB(222, 232, 250)
        frmean.Picture5.BackColor = RGB(0, 0, 64)
    Else
        
        frmean.Picture5.Height = 1815
        frmean.Picture5.Width = 2800
        frmean.Picture5.Top = Screen.Height - frmean.Picture5.Height - 2000
        If Screen.Width < 30720 Then
            frmean.Picture5.Left = Screen.Width - frmean.Picture5.Width - 1000
        Else
            frmean.Picture5.Left = Screen.Width / 2 - frmean.Picture5.Width - 1000
        End If
        'frmean.Picture5.BackColor = RGB(0, 38, 99)
        frmean.Picture5.BackColor = vbBlack
        
    End If
End Sub

Private Sub Picture6_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag4 Or lsizeflag5 Or lsizeflag1 Or lsizeflag7 Or lsizeflag8 Then Exit Sub
    
    lsizeflag6 = Not lsizeflag6
    frmean.Picture6.Visible = False
    Picture6_Resize
    frmean.Picture6.Visible = True
End Sub

Private Sub Picture6_Resize()
    If lsizeflag6 Then
        'frmean.Picture6.Left = (Screen.Width - frmean.Picture6.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture6.Left = (Screen.Width - frmean.Picture6.Width) / 2
        Else
            frmean.Picture6.Left = (Screen.Width / 2 - frmean.Picture6.Width) / 2
        End If
        frmean.Picture6.Top = (Screen.Height - frmean.Picture6.Height) / 2
        'frmean.Picture6.Left = 200
        frmean.Picture6.Height = 2815
        'frmean.Picture6.Top = frmean.Picture5.Top - frmean.Picture6.Height - 100
        frmean.Picture6.Width = 4935
        'frmean.Picture6.BackColor = RGB(255, 255, 213)
        'frmean.Picture6.BackColor = RGB(222, 232, 250)
        frmean.Picture6.BackColor = RGB(0, 0, 64)
    Else
        
        frmean.Picture6.Height = 1815
        frmean.Picture6.Width = 2800
        frmean.Picture6.Top = frmean.Picture5.Top - frmean.Picture6.Height - 100
        'frmean.Picture6.Left = Screen.Width - frmean.Picture6.Width - 1000
        If Screen.Width < 30720 Then
            frmean.Picture6.Left = Screen.Width - frmean.Picture6.Width - 1000
        Else
            frmean.Picture6.Left = Screen.Width / 2 - frmean.Picture6.Width - 1000
        End If
        'frmean.Picture6.BackColor = RGB(0, 38, 99)
        frmean.Picture6.BackColor = vbBlack
        
    End If
End Sub

Private Sub Picture7_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag4 Or lsizeflag5 Or lsizeflag6 Or lsizeflag1 Or lsizeflag8 Then Exit Sub
    
    lsizeflag7 = Not lsizeflag7
    frmean.Picture7.Visible = False
    Picture7_Resize
    frmean.Picture7.Visible = True
End Sub

Private Sub Picture7_Resize()
    If lsizeflag7 Then
        'frmean.Picture7.Left = (Screen.Width - frmean.Picture7.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture7.Left = (Screen.Width - frmean.Picture7.Width) / 2
        Else
            frmean.Picture7.Left = (Screen.Width / 2 - frmean.Picture7.Width) / 2
        End If
        frmean.Picture7.Top = (Screen.Height - frmean.Picture7.Height) / 2
        'frmean.Picture7.Left = 200
        frmean.Picture7.Height = 2815
        'frmean.Picture7.Top = frmean.Picture6.Top - frmean.Picture7.Height - 100
        frmean.Picture7.Width = 4935
        'frmean.Picture7.BackColor = RGB(255, 255, 213)
        'frmean.Picture7.BackColor = RGB(222, 232, 250)
        frmean.Picture7.BackColor = RGB(0, 0, 64)
    Else
        
        frmean.Picture7.Height = 1815
        frmean.Picture7.Width = 2800
        frmean.Picture7.Top = frmean.Picture6.Top - frmean.Picture7.Height - 100
        'frmean.Picture7.Left = Screen.Width - frmean.Picture7.Width - 1000
        If Screen.Width < 30720 Then
            frmean.Picture7.Left = Screen.Width - frmean.Picture7.Width - 1000
        Else
            frmean.Picture7.Left = Screen.Width / 2 - frmean.Picture7.Width - 1000
        End If
        'frmean.Picture7.BackColor = RGB(0, 38, 99)
        frmean.Picture7.BackColor = vbBlack
        
    End If
End Sub

Private Sub Picture8_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag4 Or lsizeflag5 Or lsizeflag6 Or lsizeflag7 Or lsizeflag1 Then Exit Sub
    
    lsizeflag8 = Not lsizeflag8
    frmean.Picture8.Visible = False
    Picture8_Resize
    frmean.Picture8.Visible = True
End Sub

Private Sub Picture8_Resize()
    If lsizeflag8 Then
        'frmean.Picture8.Left = (Screen.Width - frmean.Picture8.Width) / 2
        If Screen.Width < 30720 Then
            frmean.Picture8.Left = (Screen.Width - frmean.Picture8.Width) / 2
        Else
            frmean.Picture8.Left = (Screen.Width / 2 - frmean.Picture8.Width) / 2
        End If
        frmean.Picture8.Top = (Screen.Height - frmean.Picture8.Height) / 2
        'frmean.Picture8.Left = 200
        frmean.Picture8.Height = 2815
        'frmean.Picture8.Top = frmean.Picture7.Top - frmean.Picture8.Height - 100
        frmean.Picture8.Width = 4935
        'frmean.Picture8.BackColor = RGB(255, 255, 213)
        'frmean.Picture8.BackColor = RGB(222, 232, 250)
        frmean.Picture8.BackColor = RGB(0, 0, 64)
    Else
        
        frmean.Picture8.Height = 1815
        frmean.Picture8.Width = 2800
        frmean.Picture8.Top = frmean.Picture7.Top - frmean.Picture8.Height - 100
        'frmean.Picture8.Left = Screen.Width - frmean.Picture8.Width - 1000
        If Screen.Width < 30720 Then
            frmean.Picture8.Left = Screen.Width - frmean.Picture8.Width - 1000
        Else
            frmean.Picture8.Left = Screen.Width / 2 - frmean.Picture8.Width - 1000
        End If
        'frmean.Picture8.BackColor = RGB(0, 38, 99)
        frmean.Picture8.BackColor = vbBlack
        
    End If
End Sub

Private Sub Timer1_Timer()       'Redraw Dynamic Charts
On Error GoTo ErrorHandler
    Dim icount As Integer
    Dim ii As Integer
    'Debug.Print tolsec
    If tolsec >= 60 Then
        'wan1(60) = wan1(1)      'Input New Value
        'wan2(60) = wan2(1)
        'wan3(60) = wan3(1)
        'wan4(60) = wan4(1)
        'wan5(60) = wan5(1)
        Call Get_WAN_Value(60)
        
        'wvi1(60) = wvi1(1)      'Input New Value
        'wvi2(60) = wvi2(1)
        'wvi3(60) = wvi3(1)
        'wvi4(60) = wvi4(1)
        'wvi5(60) = wvi5(1)
        Call Get_WVI_Value(60)
        
        'winco1(60) = winco1(1)      'Input New Value
        'winco2(60) = winco2(1)
        'winco3(60) = winco3(1)
        'winco4(60) = winco4(1)
        'winco5(60) = winco5(1)
        Call Get_WINCO_Value(60)
        
        'wexco1(60) = wexco1(1)      'Input New Value
        'wexco2(60) = wexco2(1)
        'wexco3(60) = wexco3(1)
        'wexco4(60) = wexco4(1)
        Call Get_WEXCO_Value(60)
                
        'ean1(60) = ean1(1)      'Input New ean
        'ean2(60) = ean2(1)
        'ean3(60) = ean3(1)
        'ean4(60) = ean4(1)
        'ean5(60) = ean5(1)
        Call Get_EAN_Value(60)
                
        'evi1(60) = evi1(1)      'Input New Value
        'evi2(60) = evi2(1)
        'evi3(60) = evi3(1)
        'evi4(60) = evi4(1)
        'evi5(60) = evi5(1)
        Call Get_EVI_Value(60)
                
        'einco1(60) = einco1(1)      'Input New Value
        'einco2(60) = einco2(1)
        'einco3(60) = einco3(1)
        'einco4(60) = einco4(1)
        'einco5(60) = einco5(1)
        Call Get_EINCO_Value(60)
                
        'eexco1(60) = eexco1(1)      'Input New Value
        'eexco2(60) = eexco2(1)
        'eexco3(60) = eexco3(1)
        'eexco4(60) = eexco4(1)
        Call Get_EEXCO_Value(60)
        
        For ii = 1 To 59
            wan1(ii) = wan1(ii + 1)
            wan2(ii) = wan2(ii + 1)
            wan3(ii) = wan3(ii + 1)
            wan4(ii) = wan4(ii + 1)
            wan5(ii) = wan5(ii + 1)
            
            winco1(ii) = winco1(ii + 1)
            winco2(ii) = winco2(ii + 1)
            winco3(ii) = winco3(ii + 1)
            winco4(ii) = winco4(ii + 1)
            winco5(ii) = winco5(ii + 1)
            
            wvi1(ii) = wvi1(ii + 1)
            wvi2(ii) = wvi2(ii + 1)
            wvi3(ii) = wvi3(ii + 1)
            wvi4(ii) = wvi4(ii + 1)
            wvi5(ii) = wvi5(ii + 1)
            
            wexco1(ii) = wexco1(ii + 1)
            wexco2(ii) = wexco2(ii + 1)
            wexco3(ii) = wexco3(ii + 1)
            wexco4(ii) = wexco4(ii + 1)
            
            ean1(ii) = ean1(ii + 1)
            ean2(ii) = ean2(ii + 1)
            ean3(ii) = ean3(ii + 1)
            ean4(ii) = ean4(ii + 1)
            ean5(ii) = ean5(ii + 1)
            
            evi1(ii) = evi1(ii + 1)
            evi2(ii) = evi2(ii + 1)
            evi3(ii) = evi3(ii + 1)
            evi4(ii) = evi4(ii + 1)
            evi5(ii) = evi5(ii + 1)
            
            einco1(ii) = einco1(ii + 1)
            einco2(ii) = einco2(ii + 1)
            einco3(ii) = einco3(ii + 1)
            einco4(ii) = einco4(ii + 1)
            einco5(ii) = einco5(ii + 1)
            
            eexco1(ii) = eexco1(ii + 1)
            eexco2(ii) = eexco2(ii + 1)
            eexco3(ii) = eexco3(ii + 1)
            eexco4(ii) = eexco4(ii + 1)
        Next
        
        Picture1.AutoRedraw = True
        Picture1.Cls
        Call render_wan(Picture1)
        
        Picture2.AutoRedraw = True
        Picture2.Cls
        Call render_wvi(Picture2)
        
        Picture3.AutoRedraw = True
        Picture3.Cls
        Call render_winco(Picture3)
        
        Picture4.AutoRedraw = True
        Picture4.Cls
        Call render_wexco(Picture4)
        
        Picture5.AutoRedraw = True
        Picture5.Cls
        Call render_ean(Picture5)
        
        Picture6.AutoRedraw = True
        Picture6.Cls
        Call render_evi(Picture6)
        
        Picture7.AutoRedraw = True
        Picture7.Cls
        Call render_einco(Picture7)
        
        Picture8.AutoRedraw = True
        Picture8.Cls
        Call render_eexco(Picture8)
    Else
        tolsec = tolsec + 1
        'wan1(tolsec) = (tolsec Mod 6) + 1#
        'wan2(tolsec) = (tolsec Mod 6) + 8#
        'wan3(tolsec) = (tolsec Mod 6) + 14#
        'wan4(tolsec) = (tolsec Mod 6) + 20#
        'wan5(tolsec) = (tolsec Mod 6) + 30#
        Call Get_WAN_Value(tolsec)
               
        'wvi1(tolsec) = ((tolsec Mod 2) + 1#) * 0.001
        'wvi2(tolsec) = ((tolsec Mod 2) + 4#) * 0.001
        'wvi3(tolsec) = ((tolsec Mod 2) + 6#) * 0.001
        'wvi4(tolsec) = ((tolsec Mod 2) + 8#) * 0.001
        'wvi5(tolsec) = ((tolsec Mod 2) + 10#) * 0.001
        Call Get_WVI_Value(tolsec)
        
        'winco1(tolsec) = ((tolsec Mod 5) + 1#) * 10#
        'winco2(tolsec) = ((tolsec Mod 5) + 10#) * 10#
        'winco3(tolsec) = ((tolsec Mod 5) + 20#) * 10#
        'winco4(tolsec) = ((tolsec Mod 5) + 30#) * 10#
        'winco5(tolsec) = ((tolsec Mod 5) + 40#) * 10#
        Call Get_WINCO_Value(tolsec)
        
        'wexco1(tolsec) = ((tolsec Mod 5) + 1#) * 10#
        'wexco2(tolsec) = ((tolsec Mod 5) + 10#) * 10#
        'wexco3(tolsec) = ((tolsec Mod 5) + 20#) * 10#
        'wexco4(tolsec) = ((tolsec Mod 5) + 30#) * 10#
        Call Get_WEXCO_Value(tolsec)
                
        'ean1(tolsec) = (tolsec Mod 6) + 1#
        'ean2(tolsec) = (tolsec Mod 6) + 8#
        'ean3(tolsec) = (tolsec Mod 6) + 14#
        'ean4(tolsec) = (tolsec Mod 6) + 20#
        'ean5(tolsec) = (tolsec Mod 6) + 30#
        Call Get_EAN_Value(tolsec)
                
        'evi1(tolsec) = ((tolsec Mod 2) + 1#) * 0.001
        'evi2(tolsec) = ((tolsec Mod 2) + 4#) * 0.001
        'evi3(tolsec) = ((tolsec Mod 2) + 6#) * 0.001
        'evi4(tolsec) = ((tolsec Mod 2) + 8#) * 0.001
        'evi5(tolsec) = ((tolsec Mod 2) + 10#) * 0.001
        Call Get_EVI_Value(tolsec)
                
        'einco1(tolsec) = ((tolsec Mod 5) + 1#) * 10#
        'einco2(tolsec) = ((tolsec Mod 5) + 10#) * 10#
        'einco3(tolsec) = ((tolsec Mod 5) + 20#) * 10#
        'einco4(tolsec) = ((tolsec Mod 5) + 30#) * 10#
        'einco5(tolsec) = ((tolsec Mod 5) + 40#) * 10#
        Call Get_EINCO_Value(tolsec)
                
        'eexco1(tolsec) = ((tolsec Mod 5) + 1#) * 10#
        'eexco2(tolsec) = ((tolsec Mod 5) + 10#) * 10#
        'eexco3(tolsec) = ((tolsec Mod 5) + 20#) * 10#
        'eexco4(tolsec) = ((tolsec Mod 5) + 30#) * 10#
        Call Get_EEXCO_Value(tolsec)
        
        Picture1.AutoRedraw = True
        Picture1.Cls
        Call render_wan(Picture1)
        
        Picture2.AutoRedraw = True
        Picture2.Cls
        Call render_wvi(Picture2)
        
        Picture3.AutoRedraw = True
        Picture3.Cls
        Call render_winco(Picture3)
        
        Picture4.AutoRedraw = True
        Picture4.Cls
        Call render_wexco(Picture4)
        
        Picture5.AutoRedraw = True
        Picture5.Cls
        Call render_ean(Picture5)
        
        Picture6.AutoRedraw = True
        Picture6.Cls
        Call render_evi(Picture6)
        
        Picture7.AutoRedraw = True
        Picture7.Cls
        Call render_einco(Picture7)
        
        Picture8.AutoRedraw = True
        Picture8.Cls
        Call render_eexco(Picture8)
    End If
    Exit Sub
ErrorHandler:
    'MsgBox "Timer1_Timer: " & Err.Description
    Resume
End Sub
