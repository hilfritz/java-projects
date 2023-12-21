VERSION 5.00
Begin VB.Form frmpower 
   Appearance      =   0  'Flat
   BackColor       =   &H80000005&
   BorderStyle     =   0  'None
   Caption         =   "Form1"
   ClientHeight    =   9720
   ClientLeft      =   0
   ClientTop       =   90
   ClientWidth     =   9285
   ControlBox      =   0   'False
   FontTransparent =   0   'False
   LinkTopic       =   "Form1"
   Moveable        =   0   'False
   ScaleHeight     =   9720
   ScaleWidth      =   9285
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox tf43 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   1680
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   26
      Top             =   7800
      Width           =   1572
   End
   Begin VB.PictureBox tf23 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   1680
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   25
      Top             =   6960
      Width           =   1572
   End
   Begin VB.PictureBox tf14 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   1680
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   24
      Top             =   6120
      Width           =   1572
   End
   Begin VB.PictureBox tf13 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   1680
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   23
      Top             =   5280
      Width           =   1572
   End
   Begin VB.PictureBox tf53 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   1680
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   22
      Top             =   4440
      Width           =   1572
   End
   Begin VB.PictureBox pu51_a 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   4200
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   21
      Top             =   2640
      Width           =   1572
      Begin VB.Timer Timer1 
         Left            =   600
         Top             =   120
      End
   End
   Begin VB.PictureBox tf22 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   7800
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   20
      Top             =   8160
      Width           =   1572
   End
   Begin VB.PictureBox tf21 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   4200
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   19
      Top             =   8160
      Width           =   1572
   End
   Begin VB.PictureBox tf12 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   7800
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   18
      Top             =   7200
      Width           =   1572
   End
   Begin VB.PictureBox tf11 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   4200
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   17
      Top             =   7200
      Width           =   1572
   End
   Begin VB.PictureBox pu12_kwh 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   11520
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   16
      Top             =   6300
      Width           =   1572
   End
   Begin VB.PictureBox pu12_kv 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   7800
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   15
      Top             =   6300
      Width           =   1572
   End
   Begin VB.PictureBox pu11_a 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   4200
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   14
      Top             =   5400
      Width           =   1572
   End
   Begin VB.PictureBox pu11_kv 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   7800
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   13
      Top             =   5400
      Width           =   1572
   End
   Begin VB.PictureBox pu11_kwh 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   11520
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   12
      Top             =   5400
      Width           =   1572
   End
   Begin VB.PictureBox pu12_a 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   4200
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   11
      Top             =   6300
      Width           =   1572
   End
   Begin VB.PictureBox tf42 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   7800
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   10
      Top             =   9960
      Width           =   1572
   End
   Begin VB.PictureBox tf41 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   4200
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   9
      Top             =   9960
      Width           =   1572
   End
   Begin VB.PictureBox tf32 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   7800
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   8
      Top             =   9000
      Width           =   1572
   End
   Begin VB.PictureBox tf31 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   4200
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   7
      Top             =   9000
      Width           =   1572
   End
   Begin VB.PictureBox tf52 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   7800
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   6
      Top             =   4440
      Width           =   1572
   End
   Begin VB.PictureBox tf51 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   4200
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   5
      Top             =   4440
      Width           =   1572
   End
   Begin VB.PictureBox pu52_kwh 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   11520
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   4
      Top             =   3540
      Width           =   1572
   End
   Begin VB.PictureBox pu52_kv 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   7800
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   3
      Top             =   3540
      Width           =   1572
   End
   Begin VB.PictureBox pu52_a 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   612
      Left            =   4200
      ScaleHeight     =   615
      ScaleWidth      =   1575
      TabIndex        =   2
      Top             =   3540
      Width           =   1572
   End
   Begin VB.PictureBox pu51_kwh 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   11520
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   1
      Top             =   2640
      Width           =   1572
   End
   Begin VB.PictureBox pu51_kv 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   624
      Left            =   7800
      ScaleHeight     =   630
      ScaleWidth      =   1575
      TabIndex        =   0
      Top             =   2640
      Width           =   1572
   End
End
Attribute VB_Name = "frmpower"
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
Const numSec As Integer = 60

'Const pu51_a_eqtid As String = "axhic_pu51"
'Const pu51_kv_eqtid As String = "axhiv_pu51"
'Const pu51_kwh_eqtid As String = "axhip_pu51"
'Const pu52_a_eqtid As String = "axhic_pu52"
'Const pu52_kv_eqtid As String = "axhiv_pu52"
'Const pu52_kwh_eqtid As String = "axhip_pu52"
'Const tf51_eqtid As String = "axhvf_tf51"
'Const tf52_eqtid As String = "axhvf_tf52"
'Const pu11_a_eqtid As String = "axhic_pu11"
'Const pu11_kv_eqtid As String = "axhiv_pu11"
'Const pu11_kwh_eqtid As String = "axhip_pu11"
'Const pu12_a_eqtid As String = "axhic_pu12"
'Const pu12_kv_eqtid As String = "axhiv_pu12"
'Const pu12_kwh_eqtid As String = "axhip_pu12"
'Const tf11_eqtid As String = "axhvf_tf11"
'Const tf12_eqtid As String = "axhvf_tf12"
'Const tf21_eqtid As String = "axhvf_tf21"
'Const tf22_eqtid As String = "axhvf_tf22"
'Const tf31_eqtid As String = "axhvf_tf31"
'Const tf32_eqtid As String = "axhvf_tf32"
'Const tf41_eqtid As String = "axhvf_tf41"
'Const tf42_eqtid As String = "axhvf_tf42"

Dim pu51_a_m(1 To numSec) As Double
Dim pu51_kv_m(1 To numSec) As Double
Dim pu51_kwh_m(1 To numSec) As Double
Dim pu52_a_m(1 To numSec) As Double
Dim pu52_kv_m(1 To numSec) As Double
Dim pu52_kwh_m(1 To numSec) As Double
Dim tf51_m(1 To numSec) As Double
Dim tf52_m(1 To numSec) As Double
Dim pu11_a_m(1 To numSec) As Double
Dim pu11_kv_m(1 To numSec) As Double
Dim pu11_kwh_m(1 To numSec) As Double
Dim pu12_a_m(1 To numSec) As Double
Dim pu12_kv_m(1 To numSec) As Double
Dim pu12_kwh_m(1 To numSec) As Double
Dim tf11_m(1 To numSec) As Double
Dim tf12_m(1 To numSec) As Double
Dim tf21_m(1 To numSec) As Double
Dim tf22_m(1 To numSec) As Double
Dim tf31_m(1 To numSec) As Double
Dim tf32_m(1 To numSec) As Double
Dim tf41_m(1 To numSec) As Double
Dim tf42_m(1 To numSec) As Double
'---Added for TT172---
Dim tf13_m(1 To numSec) As Double
Dim tf14_m(1 To numSec) As Double
Dim tf23_m(1 To numSec) As Double
Dim tf43_m(1 To numSec) As Double
Dim tf53_m(1 To numSec) As Double
'---------------------

Public tolsec As Long
'Dim m_pApp As IApplication
'Dim m_mxDoc As IMxDocument
'Public Property Set pApplication(inApplication As IApplication)
'  Set m_pApp = inApplication
'  Set m_mxDoc = m_pApp.Document
'End Property

'Dim powTable As ITable
Private Sub Form_Load()
On Error GoTo ErrorHandler
    Dim icount As Integer
    Timer1.Enabled = True
    Timer1.Interval = 1000
    tolsec = 1
    
'    If gfallback_flag Then
'        Set powTable = OpenGEOTable(gfbackDBfileDir, "GIS_PMCS_POWER_EQUIP")
'    Else
        Set powTable = OpenSDETable("GISDBO.GIS_PMCS_POWER_EQUIP")
'    End If
    Call InitPowerMeasures
    
    pu51_a_m(tolsec) = 0
    pu51_kv_m(tolsec) = 0
    pu51_kwh_m(tolsec) = 0
    pu52_a_m(tolsec) = 0
    pu52_kv_m(tolsec) = 0
    pu52_kwh_m(tolsec) = 0
    tf51_m(tolsec) = 0
    tf52_m(tolsec) = 0
    pu11_a_m(tolsec) = 0
    pu11_kv_m(tolsec) = 0
    pu11_kwh_m(tolsec) = 0
    pu12_a_m(tolsec) = 0
    pu12_kv_m(tolsec) = 0
    pu12_kwh_m(tolsec) = 0
    tf11_m(tolsec) = 0
    tf12_m(tolsec) = 0
    tf21_m(tolsec) = 0
    tf22_m(tolsec) = 0
    tf31_m(tolsec) = 0
    tf32_m(tolsec) = 0
    tf41_m(tolsec) = 0
    tf42_m(tolsec) = 0
    '---Added for TT172---
    tf13_m(tolsec) = 0
    tf14_m(tolsec) = 0
    tf23_m(tolsec) = 0
    tf43_m(tolsec) = 0
    tf53_m(tolsec) = 0
    '---------------------

    Call Set_PowerMeasures(pu51_a_eqtid)
    Call Set_PowerMeasures(pu51_kv_eqtid)
    Call Set_PowerMeasures(pu51_kwh_eqtid)
    Call Set_PowerMeasures(pu52_a_eqtid)
    Call Set_PowerMeasures(pu52_kv_eqtid)
    Call Set_PowerMeasures(pu52_kwh_eqtid)
    
    Call Set_PowerMeasures(tf51_eqtid)
    Call Set_PowerMeasures(tf52_eqtid)
    
    Call Set_PowerMeasures(pu11_a_eqtid)
    Call Set_PowerMeasures(pu11_kv_eqtid)
    Call Set_PowerMeasures(pu11_kwh_eqtid)
    Call Set_PowerMeasures(pu12_a_eqtid)
    Call Set_PowerMeasures(pu12_kv_eqtid)
    Call Set_PowerMeasures(pu12_kwh_eqtid)
    
    Call Set_PowerMeasures(tf11_eqtid)
    Call Set_PowerMeasures(tf12_eqtid)
    Call Set_PowerMeasures(tf21_eqtid)
    Call Set_PowerMeasures(tf22_eqtid)
    
    Call Set_PowerMeasures(tf31_eqtid)
    Call Set_PowerMeasures(tf32_eqtid)
    Call Set_PowerMeasures(tf41_eqtid)
    Call Set_PowerMeasures(tf42_eqtid)
    
    '---Added for TT172---
    Call Set_PowerMeasures(tf13_eqtid)
    Call Set_PowerMeasures(tf14_eqtid)
    Call Set_PowerMeasures(tf23_eqtid)
    Call Set_PowerMeasures(tf43_eqtid)
    Call Set_PowerMeasures(tf53_eqtid)
    '---------------------
    
    Call Get_Latest_Measure(tolsec)
    
    pu51_a.AutoRedraw = True
    pu51_a_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(pu51_a)
    
    pu51_kv.AutoRedraw = True
    'lsizeflag2 = False
    pu51_kv_Resize
    'cb_kv(tolsec) = (tolsec Mod 5) + 20#
    Call render_kv(pu51_kv)
    
    pu51_kwh.AutoRedraw = True
    'lsizeflag3 = False
    pu51_kwh_Resize
    'cb_kwh(tolsec) = (tolsec Mod 5) + 20#
    Call render_kwh(pu51_kwh)
    
    pu52_a.AutoRedraw = True
    'lsizeflag4 = False
    pu52_a_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(pu52_a)
    
    pu52_kv.AutoRedraw = True
    'lsizeflag4 = False
    pu52_kv_Resize
    'cb_kv(tolsec) = (tolsec Mod 5) + 20#
    Call render_kv(pu52_kv)
    
    pu52_kwh.AutoRedraw = True
    'lsizeflag4 = False
    pu52_kwh_Resize
    'cb_kwh(tolsec) = (tolsec Mod 5) + 20#
    Call render_kwh(pu52_kwh)
    
    tf51.AutoRedraw = True
    'lsizeflag4 = False
    tf51_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf51)
    
    tf52.AutoRedraw = True
    'lsizeflag4 = False
    tf52_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf52)
    
    pu11_a.AutoRedraw = True
    'lsizeflag4 = False
    pu11_a_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(pu11_a)
    
    pu11_kv.AutoRedraw = True
    'lsizeflag4 = False
    pu11_kv_Resize
    'cb_kv(tolsec) = (tolsec Mod 5) + 20#
    Call render_kv(pu11_kv)
    
    pu11_kwh.AutoRedraw = True
    'lsizeflag4 = False
    pu11_kwh_Resize
    'cb_kwh(tolsec) = (tolsec Mod 5) + 20#
    Call render_kwh(pu11_kwh)
    
    pu12_a.AutoRedraw = True
    'lsizeflag4 = False
    pu12_a_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(pu12_a)
    
    pu12_kv.AutoRedraw = True
    'lsizeflag4 = False
    pu12_kv_Resize
    'cb_kv(tolsec) = (tolsec Mod 5) + 20#
    Call render_kv(pu12_kv)
    
    pu12_kwh.AutoRedraw = True
    'lsizeflag14 = False
    pu12_kwh_Resize
    'cb_kwh(tolsec) = (tolsec Mod 5) + 20#
    Call render_kwh(pu12_kwh)
    
    tf11.AutoRedraw = True
    'lsizeflag15 = False
    tf11_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf11)
    
    tf12.AutoRedraw = True
    'lsizeflag16 = False
    tf12_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf12)
    
    tf21.AutoRedraw = True
    'lsizeflag17 = False
    tf21_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf21)
    
    tf22.AutoRedraw = True
    'lsizeflag18 = False
    tf22_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf22)
    
    tf31.AutoRedraw = True
    'lsizeflag19 = False
    tf31_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf31)
    
    tf32.AutoRedraw = True
    'lsizeflag20 = False
    tf32_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 20#
    Call render_a(tf32)
    
    tf41.AutoRedraw = True
    'lsizeflag21 = False
    tf41_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 21#
    Call render_a(tf41)
    
    tf42.AutoRedraw = True
    'lsizeflag22 = False
    tf42_Resize
    'cb_a(tolsec) = (tolsec Mod 5) + 22#
    Call render_a(tf42)
    
    '---Added for TT172---
    tf13.AutoRedraw = True
    tf13_Resize
    Call render_a(tf13)
    
    tf14.AutoRedraw = True
    tf14_Resize
    Call render_a(tf14)
    
    tf23.AutoRedraw = True
    tf23_Resize
    Call render_a(tf23)
    
    tf43.AutoRedraw = True
    tf43_Resize
    Call render_a(tf43)
    
    tf53.AutoRedraw = True
    tf53_Resize
    Call render_a(tf53)
    '---------------------
    
    Exit Sub
ErrorHandler:
    'MsgBox "Form_Load: " & Err.Description
    Resume Next
End Sub

Private Function Get_Latest_Measure(mtolsec As Long)
On Error Resume Next
'    Dim tempstr As String
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu51_a_eqtid)
'    If tempstr <> "" Then pu51_a_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu51_kv_eqtid)
'    If tempstr <> "" Then pu51_kv_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu51_kwh_eqtid)
'    If tempstr <> "" Then pu51_kwh_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu52_a_eqtid)
'    If tempstr <> "" Then pu52_a_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu52_kv_eqtid)
'    If tempstr <> "" Then pu52_kv_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu52_kwh_eqtid)
'    If tempstr <> "" Then pu52_kwh_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf51_eqtid)
'    If tempstr <> "" Then tf51_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf52_eqtid)
'    If tempstr <> "" Then tf52_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu11_a_eqtid)
'    If tempstr <> "" Then pu11_a_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu11_kv_eqtid)
'    If tempstr <> "" Then pu11_kv_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu11_kwh_eqtid)
'    If tempstr <> "" Then pu11_kwh_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu12_a_eqtid)
'    If tempstr <> "" Then pu12_a_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu12_kv_eqtid)
'    If tempstr <> "" Then pu12_kv_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu12_kwh_eqtid)
'    If tempstr <> "" Then pu12_kwh_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf11_eqtid)
'    If tempstr <> "" Then tf11_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf12_eqtid)
'    If tempstr <> "" Then tf12_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf21_eqtid)
'    If tempstr <> "" Then tf21_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf22_eqtid)
'    If tempstr <> "" Then tf22_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf31_eqtid)
'    If tempstr <> "" Then tf31_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf32_eqtid)
'    If tempstr <> "" Then tf32_m(mtolsec) = CDbl(tempstr)
'
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf41_eqtid)
'    If tempstr <> "" Then tf41_m(mtolsec) = CDbl(tempstr)
'    tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf42_eqtid)
'    If tempstr <> "" Then tf42_m(mtolsec) = CDbl(tempstr)
'--------------------------------------------------------------------------'
    pu51_a_m(mtolsec) = gpu51_a_m
    pu51_kv_m(mtolsec) = gpu51_kv_m
    pu51_kwh_m(mtolsec) = gpu51_kwh_m

    pu52_a_m(mtolsec) = gpu52_a_m
    pu52_kv_m(mtolsec) = gpu52_kv_m
    pu52_kwh_m(mtolsec) = gpu52_kwh_m

    tf51_m(mtolsec) = gtf51_m
    tf52_m(mtolsec) = gtf52_m

    pu11_a_m(mtolsec) = gpu11_a_m
    pu11_kv_m(mtolsec) = gpu11_kv_m
    pu11_kwh_m(mtolsec) = gpu11_kwh_m
    pu12_a_m(mtolsec) = gpu12_a_m
    pu12_kv_m(mtolsec) = gpu12_kv_m
    pu12_kwh_m(mtolsec) = gpu12_kwh_m

    tf11_m(mtolsec) = gtf11_m
    tf12_m(mtolsec) = gtf12_m

    tf21_m(mtolsec) = gtf21_m
    tf22_m(mtolsec) = gtf22_m

    tf31_m(mtolsec) = gtf31_m
    tf32_m(mtolsec) = gtf32_m

    tf41_m(mtolsec) = gtf41_m
    tf42_m(mtolsec) = gtf42_m
    
    '---Added for TT172---
    tf13_m(mtolsec) = gtf13_m
    tf14_m(mtolsec) = gtf14_m
    tf23_m(mtolsec) = gtf23_m
    tf43_m(mtolsec) = gtf43_m
    tf53_m(mtolsec) = gtf53_m
    '---------------------
End Function

Private Sub render_a(obj As Object)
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
    Dim mArr()      As Double
    mArr = getValueArray(obj.name)
    
    Maxima = 400          ' Set to find range of data
    ' TT172 change maximum measure from 400A to 500A
    If obj.name = "pu11_a" Or obj.name = "pu12_a" Or obj.name = "pu51_a" Or obj.name = "pu52_a" Then
        Maxima = 500
    End If
    Minima = 0#
    Points = numSec             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.35)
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
    For Ndx = YMin To YMax Step YDelta / 2
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 2
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite

    For Ndx = YMin To YMax Step YDelta / 2
        'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
        txt = Str(Ndx)
        'MsgBox "Txt=" & Txt
        obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
        obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
        obj.Print txt                                   'Print legend
        'obj.Print Format(Ndx, "0.000")
    Next Ndx

    OldY = mArr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, mArr(icount)), vbGreen
        OldY = mArr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render_a: " & Err.Description
    Resume Next
End Sub
Private Sub render_kv(obj As Object)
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
    Dim mArr()      As Double
    mArr = getValueArray(obj.name)

    Maxima = 30          ' Set to find range of data
    Minima = 0#
    Points = numSec             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.35)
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
    For Ndx = YMin To YMax Step YDelta / 3
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 3
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite

    For Ndx = YMin To YMax Step YDelta / 3
        'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
        txt = Str(Ndx)
        'MsgBox "Txt=" & Txt
        obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
        obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
        obj.Print txt                                   'Print legend
        'obj.Print Format(Ndx, "0.000")
    Next Ndx
    
    OldY = mArr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, mArr(icount)), vbGreen
        OldY = mArr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render_kv: " & Err.Description
    Resume Next
End Sub
Private Sub render_kwh(obj As Object)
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
    Dim mArr()      As Double
    mArr = getValueArray(obj.name)

    Maxima = 999          ' Set to find range of data
    Minima = 0#
    Points = numSec             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.35)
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
    For Ndx = YMin To YMax Step YDelta
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite

    For Ndx = YMin To YMax Step YDelta
        'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
        txt = Str(Ndx)
        'MsgBox "Txt=" & Txt
        obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
        obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
        obj.Print txt                                   'Print legend
        'obj.Print Format(Ndx, "0.000")
    Next Ndx
    
    OldY = mArr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, mArr(icount)), vbGreen
        OldY = mArr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render_kwh: " & Err.Description
    Resume Next
End Sub

Private Sub pu51_a_Resize()
    frmpower.pu51_a.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu51_kv_Resize()
    frmpower.pu51_kv.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu51_kwh_Resize()
    frmpower.pu51_kwh.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu52_a_Resize()
    frmpower.pu52_a.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu52_kv_Resize()
    frmpower.pu52_kv.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu52_kwh_Resize()
    frmpower.pu52_kwh.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf51_Resize()
    frmpower.tf51.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf52_Resize()
    frmpower.tf52.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu11_a_Resize()
    frmpower.pu11_a.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu11_kv_Resize()
    frmpower.pu11_kv.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu11_kwh_Resize()
    frmpower.pu11_kwh.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu12_a_Resize()
    frmpower.pu12_a.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu12_kv_Resize()
    frmpower.pu12_kv.BackColor = RGB(0, 38, 99)
End Sub

Private Sub pu12_kwh_Resize()
    frmpower.pu12_kwh.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf11_Resize()
    frmpower.tf11.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf12_Resize()
    frmpower.tf12.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf21_Resize()
    frmpower.tf21.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf22_Resize()
    frmpower.tf22.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf31_Resize()
    frmpower.tf31.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf32_Resize()
    frmpower.tf32.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf41_Resize()
    frmpower.tf41.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf42_Resize()
    frmpower.tf42.BackColor = RGB(0, 38, 99)
End Sub

'---Added for TT172---
Private Sub tf13_Resize()
    frmpower.tf13.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf14_Resize()
    frmpower.tf14.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf23_Resize()
    frmpower.tf23.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf43_Resize()
    frmpower.tf43.BackColor = RGB(0, 38, 99)
End Sub

Private Sub tf53_Resize()
    frmpower.tf53.BackColor = RGB(0, 38, 99)
End Sub
'---------------------

Private Sub Timer1_Timer()
On Error GoTo ErrorHandler
    Dim icount As Integer
    Dim ii As Integer
    'Debug.Print tolsec
    If tolsec >= numSec Then
        Call Get_Latest_Measure(numSec)
               
        For ii = 1 To numSec - 1
            pu51_a_m(ii) = pu51_a_m(ii + 1)
            pu51_kv_m(ii) = pu51_kv_m(ii + 1)
            pu51_kwh_m(ii) = pu51_kwh_m(ii + 1)
            pu52_a_m(ii) = pu52_a_m(ii + 1)
            pu52_kv_m(ii) = pu52_kv_m(ii + 1)
            pu52_kwh_m(ii) = pu52_kwh_m(ii + 1)
            tf51_m(ii) = tf51_m(ii + 1)
            tf52_m(ii) = tf52_m(ii + 1)
            pu11_a_m(ii) = pu11_a_m(ii + 1)
            pu11_kv_m(ii) = pu11_kv_m(ii + 1)
            pu11_kwh_m(ii) = pu11_kwh_m(ii + 1)
            pu12_a_m(ii) = pu12_a_m(ii + 1)
            pu12_kv_m(ii) = pu12_kv_m(ii + 1)
            pu12_kwh_m(ii) = pu12_kwh_m(ii + 1)
            tf11_m(ii) = tf11_m(ii + 1)
            tf12_m(ii) = tf12_m(ii + 1)
            tf21_m(ii) = tf21_m(ii + 1)
            tf22_m(ii) = tf22_m(ii + 1)
            tf31_m(ii) = tf31_m(ii + 1)
            tf32_m(ii) = tf32_m(ii + 1)
            tf41_m(ii) = tf41_m(ii + 1)
            tf42_m(ii) = tf42_m(ii + 1)
            '---Added for TT172---
            tf13_m(ii) = tf13_m(ii + 1)
            tf14_m(ii) = tf14_m(ii + 1)
            tf23_m(ii) = tf23_m(ii + 1)
            tf43_m(ii) = tf43_m(ii + 1)
            tf53_m(ii) = tf53_m(ii + 1)
            '---------------------
        Next
    Else
        tolsec = tolsec + 1
        Call Get_Latest_Measure(tolsec)
    End If
    
    pu51_a.AutoRedraw = True
    pu51_a.Cls
    Call render_a(pu51_a)
    
    pu51_kv.AutoRedraw = True
    pu51_kv.Cls
    Call render_kv(pu51_kv)
    
    pu51_kwh.AutoRedraw = True
    pu51_kwh.Cls
    Call render_kwh(pu51_kwh)
    
    pu52_a.AutoRedraw = True
    pu52_a.Cls
    Call render_a(pu52_a)
    
    pu52_kv.AutoRedraw = True
    pu52_kv.Cls
    Call render_kv(pu52_kv)
    
    pu52_kwh.AutoRedraw = True
    pu52_kwh.Cls
    Call render_kwh(pu52_kwh)
    
    tf51.AutoRedraw = True
    tf51.Cls
    Call render_a(tf51)
    
    tf52.AutoRedraw = True
    tf52.Cls
    Call render_a(tf52)
    
    pu11_a.AutoRedraw = True
    pu11_a.Cls
    Call render_a(pu11_a)
    
    pu11_kv.AutoRedraw = True
    pu11_kv.Cls
    Call render_kv(pu11_kv)
    
    pu11_kwh.AutoRedraw = True
    pu11_kwh.Cls
    Call render_kwh(pu11_kwh)
    
    pu12_a.AutoRedraw = True
    pu12_a.Cls
    Call render_a(pu12_a)
    
    pu12_kv.AutoRedraw = True
    pu12_kv.Cls
    Call render_kv(pu12_kv)
    
    pu12_kwh.AutoRedraw = True
    pu12_kwh.Cls
    Call render_kwh(pu12_kwh)
    
    tf11.AutoRedraw = True
    tf11.Cls
    Call render_a(tf11)
    
    tf12.AutoRedraw = True
    tf12.Cls
    Call render_a(tf12)
        
    tf21.AutoRedraw = True
    tf21.Cls
    Call render_a(tf21)
    
    tf22.AutoRedraw = True
    tf22.Cls
    Call render_a(tf22)
    
    tf31.AutoRedraw = True
    tf31.Cls
    Call render_a(tf31)
    
    tf32.AutoRedraw = True
    tf32.Cls
    Call render_a(tf32)
    
    tf41.AutoRedraw = True
    tf41.Cls
    Call render_a(tf41)
    
    tf42.AutoRedraw = True
    tf42.Cls
    Call render_a(tf42)
    
    '---Added for TT172---
    tf13.AutoRedraw = True
    tf13.Cls
    Call render_a(tf13)
    
    tf14.AutoRedraw = True
    tf14.Cls
    Call render_a(tf14)
    
    tf23.AutoRedraw = True
    tf23.Cls
    Call render_a(tf23)
    
    tf43.AutoRedraw = True
    tf43.Cls
    Call render_a(tf43)
    
    tf53.AutoRedraw = True
    tf53.Cls
    Call render_a(tf53)
    '---------------------
    
    Exit Sub
ErrorHandler:
    'MsgBox "Timer1_Timer: " & Err.Description
    Resume
End Sub

Private Function getValueArray(name As String) As Double()
On Error Resume Next
    If name = "pu51_a" Then
        getValueArray = pu51_a_m
    ElseIf name = "pu51_kv" Then
        getValueArray = pu51_kv_m
    ElseIf name = "pu51_kwh" Then
        getValueArray = pu51_kwh_m
    ElseIf name = "pu52_a" Then
        getValueArray = pu52_a_m
    ElseIf name = "pu52_kv" Then
        getValueArray = pu52_kv_m
    ElseIf name = "pu52_kwh" Then
        getValueArray = pu52_kwh_m
    ElseIf name = "tf51" Then
        getValueArray = tf51_m
    ElseIf name = "tf52" Then
        getValueArray = tf52_m
    ElseIf name = "pu11_a" Then
        getValueArray = pu11_a_m
    ElseIf name = "pu11_kv" Then
        getValueArray = pu11_kv_m
    ElseIf name = "pu11_kwh" Then
        getValueArray = pu11_kwh_m
    ElseIf name = "pu12_a" Then
        getValueArray = pu12_a_m
    ElseIf name = "pu12_kv" Then
        getValueArray = pu12_kv_m
    ElseIf name = "pu12_kwh" Then
        getValueArray = pu12_kwh_m
    ElseIf name = "tf11" Then
        getValueArray = tf11_m
    ElseIf name = "tf12" Then
        getValueArray = tf12_m
    ElseIf name = "tf21" Then
        getValueArray = tf21_m
    ElseIf name = "tf22" Then
        getValueArray = tf22_m
    ElseIf name = "tf31" Then
        getValueArray = tf31_m
    ElseIf name = "tf32" Then
        getValueArray = tf32_m
    ElseIf name = "tf41" Then
        getValueArray = tf41_m
    ElseIf name = "tf42" Then
        getValueArray = tf42_m
    '---Added for TT172---
    ElseIf name = "tf13" Then
        getValueArray = tf13_m
    ElseIf name = "tf14" Then
        getValueArray = tf14_m
    ElseIf name = "tf23" Then
        getValueArray = tf23_m
    ElseIf name = "tf43" Then
        getValueArray = tf43_m
    ElseIf name = "tf53" Then
        getValueArray = tf53_m
    '---------------------
    End If
End Function
