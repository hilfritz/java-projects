VERSION 5.00
Object = "{831FDD16-0C5C-11D2-A9FC-0000F8754DA1}#2.0#0"; "mscomctl.ocx"
Object = "{BDC217C8-ED16-11CD-956C-0000C04E4C0A}#1.1#0"; "TabCtl32.ocx"
Begin VB.Form dlgSearch 
   BackColor       =   &H8000000A&
   BorderStyle     =   1  'Fixed Single
   Caption         =   "Search"
   ClientHeight    =   5190
   ClientLeft      =   45
   ClientTop       =   330
   ClientWidth     =   7200
   Icon            =   "dlgSearch.frx":0000
   LinkTopic       =   "Form4"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   5190
   ScaleWidth      =   7200
   StartUpPosition =   3  'Windows Default
   Begin VB.CommandButton searchCmd 
      Caption         =   "Search"
      Height          =   375
      Left            =   5880
      TabIndex        =   34
      Top             =   360
      Width           =   1092
   End
   Begin VB.CommandButton researchCmd 
      Caption         =   "New Search"
      Height          =   375
      Left            =   5880
      TabIndex        =   33
      Top             =   1080
      Width           =   1092
   End
   Begin VB.CommandButton cancelCmd 
      Caption         =   "Cancel"
      Height          =   375
      Left            =   5880
      TabIndex        =   32
      Top             =   1800
      Width           =   1092
   End
   Begin VB.CommandButton dispCmd 
      Caption         =   "Map Display"
      Height          =   375
      Left            =   5880
      TabIndex        =   31
      Top             =   3480
      Width           =   1092
   End
   Begin MSComctlLib.ListView ListView1 
      Height          =   2175
      Left            =   120
      TabIndex        =   22
      Top             =   2640
      Width           =   5535
      _ExtentX        =   9763
      _ExtentY        =   3836
      View            =   3
      LabelEdit       =   1
      SortOrder       =   -1  'True
      Sorted          =   -1  'True
      LabelWrap       =   -1  'True
      HideSelection   =   0   'False
      FullRowSelect   =   -1  'True
      _Version        =   393217
      ForeColor       =   -2147483640
      BackColor       =   -2147483643
      BorderStyle     =   1
      Appearance      =   1
      NumItems        =   0
   End
   Begin TabDlg.SSTab SSTab1 
      Height          =   2415
      Left            =   120
      TabIndex        =   1
      Top             =   0
      Width           =   5535
      _ExtentX        =   9763
      _ExtentY        =   4260
      _Version        =   393216
      Tabs            =   4
      Tab             =   2
      TabsPerRow      =   4
      TabHeight       =   520
      TabCaption(0)   =   "Road"
      TabPicture(0)   =   "dlgSearch.frx":0442
      Tab(0).ControlEnabled=   0   'False
      Tab(0).Control(0)=   "nameLabel"
      Tab(0).Control(0).Enabled=   0   'False
      Tab(0).Control(1)=   "kmLabel"
      Tab(0).Control(1).Enabled=   0   'False
      Tab(0).Control(2)=   "expOption"
      Tab(0).Control(2).Enabled=   0   'False
      Tab(0).Control(3)=   "artOption"
      Tab(0).Control(3).Enabled=   0   'False
      Tab(0).Control(4)=   "nameText"
      Tab(0).Control(4).Enabled=   0   'False
      Tab(0).Control(5)=   "kmText"
      Tab(0).Control(5).Enabled=   0   'False
      Tab(0).Control(6)=   "nameCombo"
      Tab(0).Control(6).Enabled=   0   'False
      Tab(0).Control(7)=   "corOption"
      Tab(0).Control(7).Enabled=   0   'False
      Tab(0).ControlCount=   8
      TabCaption(1)   =   "Junction"
      TabPicture(1)   =   "dlgSearch.frx":045E
      Tab(1).ControlEnabled=   0   'False
      Tab(1).Control(0)=   "idLabel"
      Tab(1).Control(1)=   "idText"
      Tab(1).Control(2)=   "cbOption"
      Tab(1).Control(3)=   "junOption"
      Tab(1).Control(4)=   "jcamOption"
      Tab(1).ControlCount=   5
      TabCaption(2)   =   "Equipment"
      TabPicture(2)   =   "dlgSearch.frx":047A
      Tab(2).ControlEnabled=   -1  'True
      Tab(2).Control(0)=   "deviceLabel"
      Tab(2).Control(0).Enabled=   0   'False
      Tab(2).Control(1)=   "TypeLabel"
      Tab(2).Control(1).Enabled=   0   'False
      Tab(2).Control(2)=   "rnameLabel"
      Tab(2).Control(2).Enabled=   0   'False
      Tab(2).Control(3)=   "typeCombo"
      Tab(2).Control(3).Enabled=   0   'False
      Tab(2).Control(4)=   "deviceText"
      Tab(2).Control(4).Enabled=   0   'False
      Tab(2).Control(5)=   "rnameCmb"
      Tab(2).Control(5).Enabled=   0   'False
      Tab(2).ControlCount=   6
      TabCaption(3)   =   "Incident"
      TabPicture(3)   =   "dlgSearch.frx":0496
      Tab(3).ControlEnabled=   0   'False
      Tab(3).Control(0)=   "etypeLabel"
      Tab(3).Control(1)=   "elsLabel"
      Tab(3).Control(2)=   "stimeLabel"
      Tab(3).Control(3)=   "etimeLabel"
      Tab(3).Control(4)=   "stimeLabel1"
      Tab(3).Control(5)=   "etimeLabel1"
      Tab(3).Control(6)=   "etypeCombo"
      Tab(3).Control(7)=   "elsText"
      Tab(3).Control(8)=   "irPicture1"
      Tab(3).Control(9)=   "irPicture2"
      Tab(3).ControlCount=   10
      Begin VB.OptionButton corOption 
         Caption         =   "EA Corridor"
         Height          =   495
         Left            =   -72720
         TabIndex        =   35
         Top             =   720
         Width           =   1455
      End
      Begin VB.PictureBox irPicture2 
         Appearance      =   0  'Flat
         BorderStyle     =   0  'None
         ForeColor       =   &H80000008&
         Height          =   372
         Left            =   -70320
         Picture         =   "dlgSearch.frx":04B2
         ScaleHeight     =   375
         ScaleWidth      =   375
         TabIndex        =   30
         Top             =   1920
         Width           =   372
      End
      Begin VB.PictureBox irPicture1 
         Appearance      =   0  'Flat
         BorderStyle     =   0  'None
         ForeColor       =   &H80000008&
         Height          =   372
         Left            =   -70320
         Picture         =   "dlgSearch.frx":06F4
         ScaleHeight     =   375
         ScaleWidth      =   375
         TabIndex        =   29
         Top             =   1440
         Width           =   372
      End
      Begin VB.ComboBox nameCombo 
         Height          =   315
         Left            =   -73800
         Style           =   2  'Dropdown List
         TabIndex        =   26
         Top             =   1320
         Width           =   3255
      End
      Begin VB.OptionButton jcamOption 
         Caption         =   "Junction Camera ID"
         Height          =   255
         Left            =   -71520
         TabIndex        =   25
         Top             =   720
         Width           =   1815
      End
      Begin VB.ComboBox rnameCmb 
         Height          =   315
         ItemData        =   "dlgSearch.frx":0936
         Left            =   1440
         List            =   "dlgSearch.frx":0938
         Style           =   2  'Dropdown List
         TabIndex        =   24
         Top             =   720
         Width           =   3855
      End
      Begin VB.TextBox deviceText 
         Height          =   315
         Left            =   1440
         TabIndex        =   23
         Top             =   1800
         Width           =   1935
      End
      Begin VB.TextBox kmText 
         Height          =   285
         Left            =   -73800
         TabIndex        =   19
         Top             =   1920
         Width           =   1215
      End
      Begin VB.OptionButton junOption 
         Caption         =   "Site ID"
         Height          =   255
         Left            =   -74760
         TabIndex        =   16
         Top             =   720
         Width           =   1215
      End
      Begin VB.OptionButton cbOption 
         Caption         =   "Control Box ID"
         Height          =   255
         Left            =   -73440
         TabIndex        =   15
         Top             =   720
         Width           =   1455
      End
      Begin VB.TextBox nameText 
         Height          =   285
         Left            =   -73800
         TabIndex        =   14
         Top             =   1320
         Visible         =   0   'False
         Width           =   3975
      End
      Begin VB.OptionButton artOption 
         Caption         =   "Arterial Road"
         Height          =   495
         Left            =   -71160
         TabIndex        =   12
         Top             =   720
         Width           =   1455
      End
      Begin VB.OptionButton expOption 
         Caption         =   "Expressway"
         Height          =   495
         Left            =   -74640
         TabIndex        =   11
         Top             =   720
         Value           =   -1  'True
         Width           =   1455
      End
      Begin VB.TextBox idText 
         Height          =   285
         Left            =   -73440
         TabIndex        =   5
         Top             =   1440
         Width           =   1815
      End
      Begin VB.ComboBox typeCombo 
         Height          =   315
         ItemData        =   "dlgSearch.frx":093A
         Left            =   1440
         List            =   "dlgSearch.frx":094A
         Style           =   2  'Dropdown List
         TabIndex        =   4
         Top             =   1200
         Width           =   1935
      End
      Begin VB.TextBox elsText 
         Height          =   300
         Left            =   -73680
         TabIndex        =   3
         Top             =   960
         Width           =   2412
      End
      Begin VB.ComboBox etypeCombo 
         Height          =   315
         Left            =   -73680
         Style           =   2  'Dropdown List
         TabIndex        =   2
         Top             =   480
         Width           =   2892
      End
      Begin VB.Label etimeLabel1 
         BorderStyle     =   1  'Fixed Single
         Height          =   288
         Left            =   -72840
         TabIndex        =   28
         Top             =   1920
         Width           =   2412
      End
      Begin VB.Label stimeLabel1 
         BorderStyle     =   1  'Fixed Single
         Height          =   300
         Left            =   -72840
         TabIndex        =   27
         Top             =   1476
         Width           =   2412
      End
      Begin VB.Label etimeLabel 
         Caption         =   "Search End Time:"
         Height          =   252
         Left            =   -74400
         TabIndex        =   21
         Top             =   1920
         Width           =   1332
      End
      Begin VB.Label stimeLabel 
         Caption         =   "Search Start Time:"
         Height          =   252
         Left            =   -74400
         TabIndex        =   20
         Top             =   1560
         Width           =   1332
      End
      Begin VB.Label kmLabel 
         Caption         =   "KM:"
         Height          =   255
         Left            =   -74520
         TabIndex        =   18
         Top             =   2040
         Width           =   375
      End
      Begin VB.Label rnameLabel 
         Caption         =   "Road Name:"
         Height          =   255
         Left            =   360
         TabIndex        =   17
         Top             =   720
         Width           =   975
      End
      Begin VB.Label nameLabel 
         Caption         =   "Name:"
         Height          =   255
         Left            =   -74520
         TabIndex        =   13
         Top             =   1440
         Width           =   615
      End
      Begin VB.Label idLabel 
         Caption         =   "ID No:"
         Height          =   255
         Left            =   -74160
         TabIndex        =   10
         Top             =   1560
         Width           =   615
      End
      Begin VB.Label TypeLabel 
         Caption         =   "Type:"
         Height          =   255
         Left            =   360
         TabIndex        =   9
         Top             =   1320
         Width           =   975
      End
      Begin VB.Label deviceLabel 
         Caption         =   "Equipment ID:"
         Height          =   255
         Left            =   360
         TabIndex        =   8
         Top             =   1920
         Width           =   1095
      End
      Begin VB.Label elsLabel 
         Caption         =   "IR ID:"
         Height          =   252
         Left            =   -74400
         TabIndex        =   7
         Top             =   960
         Width           =   492
      End
      Begin VB.Label etypeLabel 
         Caption         =   "Type:"
         Height          =   252
         Left            =   -74400
         TabIndex        =   6
         Top             =   480
         Width           =   492
      End
   End
   Begin VB.Label resultLabel 
      Caption         =   "Result"
      Height          =   255
      Left            =   120
      TabIndex        =   0
      Top             =   4920
      Width           =   3975
   End
End
Attribute VB_Name = "dlgSearch"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 15/11/2006
'--------------------------------------------------------------
Option Explicit

Const cAYEname As String = "AYER RAJAH EXPRESSWAY"
Const cBKEname As String = "BUKIT TIMAH EXPRESSWAY"
Const cCTEname As String = "CENTRAL EXPRESSWAY"
Const cECPname As String = "EAST COAST PARKWAY"
Const cKJEname As String = "KRANJI EXPRESSWAY"
Const cPIEname As String = "PAN ISLAND EXPRESSWAY"
Const cSLEname As String = "SELETAR EXPRESSWAY"
Const cTPEname As String = "TAMPINES EXPRESSWAY"
Const cKPEname As String = "KALLANG PAYA LEBAR EXPRESSWAY"
Const cMCEname As String = "MARINA COASTAL EXPRESSWAY"

Const cCorr50name As String = "Woodlands/Bt Timah"
Const cCorr51name As String = "Outer Ring Road"
Const cCorr52name As String = "Serangoon Corridor"
Const cCorr53name As String = "Thomson Corridor"
Const cCorr54name As String = "Orchard Corridor"
Const cCorr55name As String = "Nicoll Highway Corridor"
Const cCorr56name As String = "Keppel/Pioneer"
Const cCorr57name As String = "C'Wealth/Upp Jurong"
Const cCorr58name As String = "Upp Changi/Sims Ave"
Const cCorr59name As String = "Bedok/Mountbatten"

Const cEAAVMS As String = "AVMS (EA)"
Const cPGAVMS As String = "AVMS (PGS)"
Const cEADCAM As String = "DET CAM (EA)"
Const cEASCAM As String = "SURV CAM (EA)"

Const cWSVTUN As String = "WSV TUNNEL"
Const cWSVEVMS As String = "EVMS (WSV)"
Const cWSVAVMS As String = "AVMS (WSV)"
Const cWSVPTZ As String = "PTZ Camera (WSV)"
Const cWSVDET As String = "DET Camera (WSV)"
Const cWSVTS As String = "TS (WSV)"

'** For MCE
Const cMCEAVMS As String = "AVMS (MCE)"
Const cMCEEVMS As String = "EVMS (MCE)"
Const cMCEMVMS As String = "MVMS (MCE)"
Const cMCETCL As String = "TCL (MCE)"
Const cMCEVSL As String = "VSL (MCE)"
Const cMCETID As String = "TID (MCE)"
Const cMCEBarrier As String = "BARRIER (MCE)"
Const cMCETFS As String = "TFS (MCE)"
Const cMCEAIDC As String = "AIDC (MCE)"
Const cMCECCTC As String = "CCTC (MCE)"

Private Type POINTAPI
        X As Long
        Y As Long
End Type
Private Declare Function GetCursorPos Lib "user32" (lpPoint As POINTAPI) As Long

Private m_pApp As IApplication

Public Property Set pApplication(inApplication As IApplication)
  Set m_pApp = inApplication
End Property
Private Sub artOption_Click()
On Error Resume Next
    dlgSearch.expOption.Value = False
    dlgSearch.corOption.Value = False
    dlgSearch.artOption.Value = True
    dlgSearch.kmLabel.Visible = False
    dlgSearch.kmText.Visible = False
    dlgSearch.nameCombo.Visible = False
    
    With dlgSearch.nameCombo
        .Clear
        .AddItem cAYEname
        .AddItem cBKEname
        .AddItem cCTEname
        .AddItem cECPname
        .AddItem cKJEname
        .AddItem cPIEname
        .AddItem cSLEname
        .AddItem cTPEname
        .AddItem cKPEname
        .AddItem cMCEname
    End With
    dlgSearch.nameText.Visible = True
    dlgSearch.nameText.text = ""
    Call initial_tab0
End Sub
Private Function Newname(roadname As String) As String
On Error Resume Next
If roadname = cPIEname Then
    Newname = "PIE"
  ElseIf roadname = cBKEname Then
    Newname = "BKE"
  ElseIf roadname = cCTEname Then
    Newname = "CTE"
  ElseIf roadname = cKJEname Then
    Newname = "KJE"
  ElseIf roadname = cSLEname Then
    Newname = "SLE"
  ElseIf roadname = cTPEname Then
    Newname = "TPE"
  ElseIf roadname = cAYEname Then
    Newname = "AYE"
  ElseIf roadname = cECPname Then
    Newname = "ECP"
  ElseIf roadname = cKPEname Then
    Newname = "KPE"
  ElseIf roadname = cMCEname Then
    Newname = "MCE"
  Else
    Newname = roadname
  End If
End Function
Private Function RoadCode(roadname As String) As String 'this is no longer used?
On Error Resume Next
  If roadname = "PAN ISLAND EXPRESSWAY" Then
    RoadCode = "PAE02K"
  ElseIf roadname = "BUKIT TIMAH EXPRESSWAY" Then
    RoadCode = "BUE01Q"
  ElseIf roadname = "CENTRAL EXPRESSWAY" Then
    RoadCode = "CEE00K"
  ElseIf roadname = "KRANJI EXPRESSWAY" Then
    RoadCode = "KRE01W"
  ElseIf roadname = "SELETAR EXPRESSWAY" Then
    RoadCode = "SEE04Z"
  ElseIf roadname = "TAMPINES EXPRESSWAY" Then
    RoadCode = "TAE00D"
  ElseIf roadname = "AYER RAJAH EXPRESSWAY" Then
    RoadCode = "AYE00N"
  ElseIf roadname = "EAST COAST PARKWAY" Then
    RoadCode = "EAP01R"
  Else
    RoadCode = roadname
  End If
End Function
Private Function EWayCode(roadname As String) As String
On Error Resume Next
  If roadname = cPIEname Then
    EWayCode = "2"
  ElseIf roadname = cBKEname Then
   EWayCode = "5"
  ElseIf roadname = cCTEname Then
    EWayCode = "1"
  ElseIf roadname = cKJEname Then
    EWayCode = "6"
  ElseIf roadname = cSLEname Then
    EWayCode = "8"
  ElseIf roadname = cTPEname Then
    EWayCode = "7"
  ElseIf roadname = cAYEname Then
    EWayCode = "4"
  ElseIf roadname = cECPname Then
    EWayCode = "3"
  ElseIf roadname = "CTE TUNNEL" Then
    EWayCode = "0"
  ElseIf roadname = cKPEname Then
    'EWayCode = "KPE"
    EWayCode = "9"
  ElseIf roadname = "FCT TUNNEL" Then
    EWayCode = "10"
  ElseIf roadname = cWSVTUN Then
    EWayCode = "11"
  ElseIf roadname = cMCEname Then
    EWayCode = "12"
  Else
    EWayCode = "13" 'means any other roads
  End If
End Function
Private Function EWayName(ewcode As String) As String 'this is not used?
On Error Resume Next
If ewcode = "2" Then
    EWayName = cPIEname
  ElseIf ewcode = "5" Then
   EWayName = cBKEname
  ElseIf ewcode = "1" Then
    EWayName = cCTEname
  ElseIf ewcode = "6" Then
    EWayName = cKJEname
  ElseIf ewcode = "8" Then
    EWayName = cSLEname
  ElseIf ewcode = "7" Then
    EWayName = cTPEname
  ElseIf ewcode = "4" Then
    EWayName = cAYEname
  ElseIf ewcode = "3" Then
    EWayName = cECPname
  ElseIf ewcode = "10" Then
    EWayName = "FCT TUNNEL"
  ElseIf ewcode = "11" Then
    EWayName = cWSVTUN
  ElseIf ewcode = "0" Then
    EWayName = "CTE TUNNEL"
  ElseIf IsNumeric(ewcode) Then
    If CInt(ewcode) > 8 Then
        EWayName = "CTE TUNNEL"
    Else
        EWayName = ewcode
    End If
  Else
    EWayName = ewcode   'means any other roads
  End If
End Function
Private Function IrTCode(irtype As String) As String
On Error Resume Next
  If irtype = "ACCIDENT" Then
    IrTCode = "0"
  ElseIf irtype = "ROAD WORKS" Then
   IrTCode = "1"
  ElseIf irtype = "UNATTENDED VEHICLE" Then
    IrTCode = "14"
  ElseIf irtype = "VEHICLE BREAKDOWN" Then
    IrTCode = "3"
  ElseIf irtype = "OBSTACLE" Then
    IrTCode = "5"
  ElseIf irtype = "HEAVY TRAFFIC" Then
    IrTCode = "8"
  ElseIf irtype = "ROAD BLOCK" Then
   IrTCode = "7"
  ElseIf irtype = "DIVERSION" Then
    IrTCode = "11"
  ElseIf irtype = "MISC" Then
    IrTCode = "9"
  ElseIf irtype = "WEATHER" Then
    IrTCode = "4"
  ElseIf irtype = "FIRE" Then
    IrTCode = "15"
  ElseIf irtype = "PLANT FAILURE" Then
    IrTCode = "16"
  ElseIf irtype = "REVERSE FLOW" Then
    IrTCode = "17"
  Else
    IrTCode = irtype     'means any other Types
  End If
End Function
Private Function IrCode_To_String(irtype As String) As String
On Error Resume Next
  If irtype = "0" Then
    IrCode_To_String = "ACCIDENT"
  ElseIf irtype = "1" Then
   IrCode_To_String = "ROAD WORKS"
  ElseIf irtype = "14" Then
    IrCode_To_String = "UNATTENDED VEHICLE"
  ElseIf irtype = "3" Then
    IrCode_To_String = "VEHICLE BREAKDOWN"
  ElseIf irtype = "5" Then
    IrCode_To_String = "OBSTACLE"
  ElseIf irtype = "8" Then
    IrCode_To_String = "HEAVY TRAFFIC"
  ElseIf irtype = "7" Then
   IrCode_To_String = "ROAD BLOCK"
  ElseIf irtype = "11" Then
    IrCode_To_String = "DIVERSION"
  ElseIf irtype = "9" Then
    IrCode_To_String = "MISC"
  ElseIf irtype = "4" Then
    IrCode_To_String = "WEATHER"
  ElseIf irtype = "15" Then
    IrCode_To_String = "FIRE"
  ElseIf irtype = "16" Then
    IrCode_To_String = "PLANT FAILURE"
  ElseIf irtype = "17" Then
    IrCode_To_String = "REVERSE FLOW"
  Else
    IrCode_To_String = irtype     'means any other Types
  End If
End Function

Private Function GetCorridorCode(strCorName As String) As String
On Error Resume Next
    Select Case strCorName
        Case cCorr50name
            GetCorridorCode = "50"
        Case cCorr51name
            GetCorridorCode = "51"
        Case cCorr52name
            GetCorridorCode = "52"
        Case cCorr53name
            GetCorridorCode = "53"
        Case cCorr54name
            GetCorridorCode = "54"
        Case cCorr55name
            GetCorridorCode = "55"
        Case cCorr56name
            GetCorridorCode = "56"
        Case cCorr57name
            GetCorridorCode = "57"
        Case cCorr58name
            GetCorridorCode = "58"
        Case cCorr59name
            GetCorridorCode = "59"
        Case ""
            GetCorridorCode = "-1"
    End Select
End Function

Private Function GetCorridorName(strCorCode As String) As String
On Error Resume Next
    Select Case strCorCode
        Case "50"
            GetCorridorName = cCorr50name
        Case "51"
            GetCorridorName = cCorr51name
        Case "52"
            GetCorridorName = cCorr52name
        Case "53"
            GetCorridorName = cCorr53name
        Case "54"
            GetCorridorName = cCorr54name
        Case "55"
            GetCorridorName = cCorr55name
        Case "56"
            GetCorridorName = cCorr56name
        Case "57"
            GetCorridorName = cCorr57name
        Case "58"
            GetCorridorName = cCorr58name
        Case "59"
            GetCorridorName = cCorr59name
        Case "-1"
            GetCorridorName = ""
    End Select
End Function

Private Function GetEAEquipType(strEqtType As String) As String
On Error Resume Next
    Select Case strEqtType
        Case cEAAVMS
            'GetEAEquipType = "RVMS,CVMS"
            GetEAEquipType = "%VMS"
        Case cPGAVMS
            'GetEAEquipType = "VMS1,VMS2"
            GetEAEquipType = "VMS%"
        Case cEADCAM
            GetEAEquipType = "dcam"
        Case cEASCAM
            GetEAEquipType = "surv"
    End Select
End Function

Private Sub CancelCmd_Click()
On Error Resume Next
    Unload Me
End Sub

Private Sub cbOption_Click()
On Error Resume Next
    dlgSearch.junOption.Value = False
    dlgSearch.cbOption.Value = True
    dlgSearch.jcamOption.Value = False
    dlgSearch.idText.text = ""
    Call initial_tab1
End Sub
Public Function Check_ExpFeatCat(fcname As String, wclause As String) As String
On Error GoTo ErrorHandler
    Dim pFeature As IFeature
    
    Check_ExpFeatCat = ""
    
    FindOneObj_FromFC fcname, wclause, pFeature
    If pFeature Is Nothing Then Exit Function
    Check_ExpFeatCat = pFeature.Value(pFeature.Fields.FindField("CAT"))
    
    Exit Function
ErrorHandler:
    'MsgBox "Globals---Check_VMSDir: " & Err.Description
    Resume Next
End Function

Private Sub corOption_Click()
On Error Resume Next
    dlgSearch.expOption.Value = False
    dlgSearch.corOption.Value = True
    dlgSearch.artOption.Value = False
    dlgSearch.kmLabel.Visible = True
    dlgSearch.kmText.Visible = True
    dlgSearch.nameCombo.Visible = True
    
    With dlgSearch.nameCombo
        .Clear
        .AddItem cCorr50name
        .AddItem cCorr51name
        .AddItem cCorr52name
        .AddItem cCorr53name
        .AddItem cCorr54name
        .AddItem cCorr55name
        .AddItem cCorr56name
        .AddItem cCorr57name
        .AddItem cCorr58name
        .AddItem cCorr59name
        .ListIndex = 0
    End With
    dlgSearch.nameText.Visible = False
    dlgSearch.nameText.text = ""
    dlgSearch.kmText.text = ""
    Call initial_tab01
End Sub

Private Sub dispCmd_Click()
On Error GoTo ErrorHandler
    Call gLogMsgHandler("Start to run DisplayMap Command in searcg Dlg......")
    Dim itmX As ListItem
    Dim strname As String, strname1 As String, strname2 As String
    Dim strSQL As String, strcat As String
    Dim pMxDoc As IMxDocument
    Dim pActiveView As IActiveView
    Set pMxDoc = m_pApp.Document
    Dim pMap As IMap
    Dim disLayer As ILayer
    Set pMap = pMxDoc.FocusMap
    Set pActiveView = pMap
    Select Case dlgSearch.SSTab1.Tab
        Case 0  'Road Tab
            If (dlgSearch.expOption.Value = True) Or (dlgSearch.corOption.Value = True) Then
                'Search by Expressway or Corridor
                Set itmX = ListView1.SelectedItem
                If itmX Is Nothing Then Exit Sub
                
                Screen.MousePointer = vbHourglass
                'ZoomToScale m_pApp.Document, 8000
                'strname = itmX.SubItems(ListView1.ColumnHeaders(1).SubItemIndex)
                strname = itmX.text
                'MsgBox "RoadName=" & strname
                'pMap.MapScale = 8000
                'strsql = "ROADNAME = '" + strname + "'"
                strSQL = "LINK_ID = " & Val(strname)
                Set disLayer = Check_MapGLayers(m_pApp.Document, "basic_layers")
                If Not disLayer Is Nothing Then
                    strcat = Check_ExpFeatCat("GIS_CARRIAGEWAY", strSQL)
                    'MsgBox "CAT=" & strcat
                    If strcat = "CATA" Then
                        PanToOneObj m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_CATA", strSQL
                    ElseIf strcat = "CATB" Then
                        PanToOneObj m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_CATB", strSQL
                    End If
                Else
                    Set disLayer = Check_MapGLayers(m_pApp.Document, "static")
                    If Not disLayer Is Nothing Then
                        PanToOneObj m_pApp.Document, "static", "GIS_CARRIAGEWAY", strSQL, 2866
                    Else
                        MsgBox "Expressway Center line layer doesn't enable."
                    End If
                End If
                'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
                'pMap.ClearSelection
                'pActiveView.Refresh
                'Globals.RefreshActViewByDoc pMxDoc
                
                Screen.MousePointer = vbNormal
            
            ElseIf dlgSearch.artOption.Value = True Then
                Set itmX = ListView1.SelectedItem
                If itmX Is Nothing Then Exit Sub
                
                Screen.MousePointer = vbHourglass
                'ZoomToScale m_pApp.Document, 8000
                strname = itmX.text
                'Dim strcat As String
                'strcat = UCase(itmX.SubItems(1))
                'MsgBox "RoadName=" & strname
                'strSQL = "ROADNAME = '" + strname + "'" & " AND CAT= '" & strcat & "'"
                strname = Replace(strname, "'", "''") 'to solve the problem with map display for road name with the "'" sign
                
                strSQL = "ROADNAME = '" + strname + "'"
                'strsql = "LINK_ID = " & Val(strname)
'                If strcat = "CATB" Then
'                    'pMap.MapScale = 8000
'                    PanToOneObj m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_CATB", strSQL, 8000
'                Else
'                    'pMap.MapScale = 2866
'                    PanToOneObj m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_OTHERS", strSQL, 2866
'                End If
                Set disLayer = Check_MapGLayers(m_pApp.Document, "basic_layers")
                If Not disLayer Is Nothing Then
                    PanToOneObj m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_CATB", strSQL, 2866
                Else
                    Set disLayer = Check_MapGLayers(m_pApp.Document, "static")
                    If Not disLayer Is Nothing Then
                        PanToOneObj m_pApp.Document, "static", "GIS_CARRIAGEWAY", strSQL, 2866
                    Else
                        MsgBox "Aterial Road Center line layer doesn't enable."
                    End If
                End If
                'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
                'pMap.ClearSelection
                'pActiveView.Refresh
                'Globals.RefreshActViewByDoc pMxDoc
                
                Screen.MousePointer = vbNormal
            End If
        Case 1
            If dlgSearch.junOption.Value = True Then
                Set itmX = ListView1.SelectedItem
                If itmX Is Nothing Then Exit Sub
                
                Screen.MousePointer = vbHourglass
                'ZoomToScale m_pApp.Document, 8000
                'strname = itmX.SubItems(ListView1.ColumnHeaders(1).SubItemIndex)
                strname = itmX.text
                'MsgBox "RoadName=" & strname
                'pMap.MapScale = 8000
                'strsql = "ROADNAME = '" + strname + "'"
                strSQL = "SITE_ID = " & CLng(strname)
                PanToOneObj m_pApp.Document, "junctions", "GIS_GLIDE_SITE", strSQL
                'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
                'pMap.ClearSelection
                'pActiveView.Refresh
                'Globals.RefreshActViewByDoc pMxDoc
                
                Screen.MousePointer = vbNormal
            ElseIf dlgSearch.cbOption.Value = True Then
                Set itmX = ListView1.SelectedItem
                If itmX Is Nothing Then Exit Sub
                
                Screen.MousePointer = vbHourglass
                'ZoomToScale m_pApp.Document, 8000
                'strname = itmX.text
                'strname = itmX.SubItems(ListView1.ColumnHeaders(1).SubItemIndex)
                strname = itmX.SubItems(1)
                'MsgBox "CtrBox=" & strname
                'pMap.MapScale = 8000
                strSQL = "CTRLBOX_ID = " & CLng(strname)
                'strsql = "LINK_ID = " & Val(strname)
                PanToOneObj m_pApp.Document, "junctions", "GIS_GLIDE_SITE", strSQL
                'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
                'pMap.ClearSelection
                'pActiveView.Refresh
                'Globals.RefreshActViewByDoc pMxDoc
                
                Screen.MousePointer = vbNormal
            ElseIf dlgSearch.jcamOption.Value = True Then
                Set itmX = ListView1.SelectedItem
                If itmX Is Nothing Then Exit Sub
                
                Screen.MousePointer = vbHourglass
                'ZoomToScale m_pApp.Document, 8000
                strname = itmX.text
                'strname = itmX.SubItems(2)
                'MsgBox "CtrBox=" & strname
                'pMap.MapScale = 8000
                strSQL = "CAMERA_ID = '" & strname & "'"
                'strsql = "LINK_ID = " & Val(strname)
                PanToOneObj m_pApp.Document, "jeye_camera", "GIS_JE_PTZ_ATTR", strSQL
                'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
                'pMap.ClearSelection
                'pActiveView.Refresh
                'Globals.RefreshActViewByDoc pMxDoc
                
                Screen.MousePointer = vbNormal
            End If
        Case 2  'equipment tab
            Set itmX = ListView1.SelectedItem
            If itmX Is Nothing Then Exit Sub
            
            Screen.MousePointer = vbHourglass
            'ZoomToScale m_pApp.Document, 8000
            strname = itmX.text                 'eqt id?
            strname1 = UCase(itmX.SubItems(1))  'type?
            strname2 = UCase(itmX.SubItems(2))  'road name?
            'MsgBox "RoadName=" & strname2
            'pMap.MapScale = 8000
            If strname2 = "FCT TUNNEL" Then
                strSQL = "EQT_ID = '" + strname + "'"
                Select Case strname1
                    Case "AVMS", "TMD"
                        PanToOneObj m_pApp.Document, "vms", "GIS_ST_FCT_BSVMS", strSQL, 2866
                    Case "NLTS", "NES"
                        PanToOneObj m_pApp.Document, "vms", "GIS_ST_FCT_NLTNES", strSQL, 2866
                    Case "PTZ"
                        PanToOneObj m_pApp.Document, "surveillance_camera", "GIS_ST_FCT_PTZ", strSQL, 2866
                    Case "DET"
                        PanToOneObj m_pApp.Document, "detection_camera", "GIS_ST_FCT_CAMERA", strSQL, 2866
                End Select
            ElseIf strname2 = cWSVTUN Then
                strSQL = "EQT_ID = '" + strname + "'"
                Select Case strname1
                    Case "AVMS", "EVMS"
                        PanToOneObj m_pApp.Document, "vms", "GIS_ST_WSV_VMS", strSQL, 2866
                    Case "TS"
                        PanToOneObj m_pApp.Document, "vms", "GIS_ST_WSV_TS", strSQL, 2866
                    Case "PTZ"
                        PanToOneObj m_pApp.Document, "surveillance_camera", "GIS_ST_WSV_PTZ", strSQL, 2866
                    Case "DET"
                        PanToOneObj m_pApp.Document, "detection_camera", "GIS_ST_WSV_CAMERA", strSQL, 2866
                End Select
            ElseIf strname2 = "KPE" Then
                strSQL = "EQT_ID = '" + strname + "'"
                Select Case strname1
                    Case "AVMS"
                        PanToOneObj m_pApp.Document, "kpe_open_vms", "GIS_KPE_OPEN_AVMS", strSQL, 2866
                    Case "EVMS"
                        PanToOneObj m_pApp.Document, "kpe_open_vms", "GIS_KPE_OPEN_EVMS", strSQL, 2866
                    Case "TVMS"
                        PanToOneObj m_pApp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TVMS", strSQL, 2866
                    Case "TLED"
                        PanToOneObj m_pApp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TLED", strSQL, 2866
                    Case "VSL"
                        PanToOneObj m_pApp.Document, "kpe_open_vms", "GIS_KPE_OPEN_VSL", strSQL, 2866
                    Case "TID"
                        PanToOneObj m_pApp.Document, "kpe_open_vms", "GIS_KPE_OPEN_TID", strSQL, 2866
                    Case "BARRIER"
                        PanToOneObj m_pApp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_BARRIER", strSQL, 2866
                    Case "TFS"
                        PanToOneObj m_pApp.Document, "kpe_open_barrier", "GIS_KPE_OPEN_TFS", strSQL, 2866
                    Case "AIDC"
                        PanToOneObj m_pApp.Document, "kpe_open_aidc", "GIS_KPE_OPEN_AIDC", strSQL, 2866
                    Case "CCTC"
                        PanToOneObj m_pApp.Document, "kpe_open_cctc", "GIS_KPE_OPEN_CCTC", strSQL, 2866
                End Select
            ElseIf strname2 = "MCE" Then
                strSQL = "EQT_ID = '" + strname + "'"
                Select Case strname1
                    Case "AVMS"
                        strSQL = gisdbpath & "GIS_MCE_OPEN_TDS.EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "mce_open_vms", "GIS_MCE_OPEN_AVMS", strSQL, 2866
                    Case "EVMS"
                        strSQL = gisdbpath & "GIS_MCE_OPEN_TDS.EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "mce_open_vms", "GIS_MCE_OPEN_EVMS", strSQL, 2866
                    Case "MVMS"
                        strSQL = gisdbpath & "GIS_MCE_OPEN_TDS.EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "mce_open_vms", "GIS_MCE_OPEN_MVMS", strSQL, 2866
                    Case "TCL"
                        PanToOneObj m_pApp.Document, "mce_open_vms", "GIS_MCE_OPEN_TCL", strSQL, 2866
                    Case "VSL"
                        PanToOneObj m_pApp.Document, "mce_open_vms", "GIS_MCE_OPEN_VSL", strSQL, 2866
                    Case "TID"
                        strSQL = gisdbpath & "GIS_MCE_OPEN_TDS.EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "mce_open_vms", "GIS_MCE_OPEN_TID", strSQL, 2866
                    Case "BARRIER"
                        PanToOneObj m_pApp.Document, "mce_open_barrier", "GIS_MCE_OPEN_BARRIER", strSQL, 2866
                    Case "TFS"
                        PanToOneObj m_pApp.Document, "mce_open_barrier", "GIS_MCE_OPEN_TFS", strSQL, 2866
                    Case "AIDC"
                        PanToOneObj m_pApp.Document, "mce_open_aidc", "GIS_MCE_OPEN_AIDC", strSQL, 2866
                    Case "CCTC"
                        PanToOneObj m_pApp.Document, "mce_open_cctc", "GIS_MCE_OPEN_CCTC", strSQL, 2866
                End Select
            Else
                Select Case strname1
                    Case "TID"
                        'strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID = '" + strname + "'" & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE='TID'"
                        strSQL = "EQT_ID = '" + strname + "'" & " AND TYPE='TID'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_VMS_TID_ATTR", strSQL
                    Case "TTD"
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID = '" + strname + "'" & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE='TTD'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_VMS_ATTR", strSQL
                        'ZoomToOneObj m_pApp.Document, "vms", "GIS_VMS_ATTR", strSQL, 1#, 1#
                    Case "TSD"
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID = '" + strname + "'" & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE='TSD'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_VMS_ATTR", strSQL
                    Case "TED"
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID = '" + strname + "'" & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE='TED'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_VMS_ATTR", strSQL
                    Case "TMD"
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID = '" + strname + "'" & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE='TMD'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_VMS_ATTR", strSQL
                    Case "TIP", "TEP", "TTP", "TSP", "TIC"
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID = '" + strname + "'" & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE='" + strname1 + "'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_VMS_ATTR", strSQL
                    Case "DET", "VTR", "DTT"
                        strSQL = "EQT_ID = '" + strname + "'"  '& " AND EQT_TYPE='det'"
                        PanToOneObj m_pApp.Document, "detection_camera", "GIS_FELS_TRAFFIC_ATTR", strSQL
                    Case "PTZ", "PSC"
                        strSQL = "EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "surveillance_camera", "GIS_PTZ_ATTR", strSQL
                    Case "SOS"
                        'strSQL = "EQT_ID = '" + strname + "'"
                        'PanToOneObj m_pApp.Document, "others", "GIS_SOS_ATTR", strSQL
                    Case "ERS"
                        strSQL = "EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "vms", "GIS_ERS_ATTR", strSQL, 2866
                    Case "DCAM"
                        strSQL = "EQT_ID = '" + strname + "'"
                        'strSQL = gisdbpath & "GIS_EA_FELS_ATTR.EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "detection_camera", "GIS_EA_DCAM", strSQL
                    Case "SURV"
                        strSQL = "EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "surveillance_camera", "GIS_EA_SURV", strSQL
                    Case "RVMS", "CVMS"
                        strSQL = "EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "ea_vms", "GIS_EA_VMS", strSQL
                    Case "VMS1", "VMS2"
                        strSQL = "EQT_ID = '" + strname + "'"
                        PanToOneObj m_pApp.Document, "pgs_vms", "GIS_PGS_VMS", strSQL
                End Select
                
            End If
            'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
            'pMap.ClearSelection
            'pActiveView.Refresh
            'Globals.RefreshActViewByDoc pMxDoc
            
            Screen.MousePointer = vbNormal
        Case 3
            Set itmX = ListView1.SelectedItem
            If itmX Is Nothing Then Exit Sub
            
            Screen.MousePointer = vbHourglass
            'ZoomToScale m_pApp.Document, 8000
            strname = itmX.text
            'MsgBox "RoadName=" & strname
            'pMap.MapScale = 8000
            strSQL = "IR_ID = " & CLng(strname)
            'strsql = "LINK_ID = " & Val(strname)
            PanToOneObj m_pApp.Document, "ir_display", "IR Events", strSQL, 2866
            
            'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
            'pMap.ClearSelection
            'pActiveView.Refresh
            'Globals.RefreshActViewByDoc pMxDoc
            
            Screen.MousePointer = vbNormal
    End Select
    
    Call gLogMsgHandler("Finish Running DisplayMap Command in searcg Dlg.")
    Exit Sub
ErrorHandler:
  'MsgBox "frmdlgSearch: dispCmd_Click- " & Err.Description
  Call gErrorHandler("Search.DispCmd - ", Err.Description)
  Resume Next
End Sub

Private Sub etimeLabel1_Click()
On Error Resume Next
    Dim pT As POINTAPI, lresult As Long
    lresult = GetCursorPos(pT)
    frmtimeset.Left = pT.X * Screen.TwipsPerPixelX + 50
    frmtimeset.Top = pT.Y * Screen.TwipsPerPixelY + 50
    frmtimeset.Ctrflag = True
    frmtimeset.Show vbModal
End Sub

Private Sub expOption_Click()
On Error Resume Next
    dlgSearch.expOption.Value = True
    dlgSearch.corOption.Value = False
    dlgSearch.artOption.Value = False
    dlgSearch.kmLabel.Visible = True
    dlgSearch.kmText.Visible = True
    dlgSearch.nameCombo.Visible = True
    
    With dlgSearch.nameCombo
        .Clear
        .AddItem cAYEname
        .AddItem cBKEname
        .AddItem cCTEname
        .AddItem cECPname
        .AddItem cKJEname
        .AddItem cPIEname
        .AddItem cSLEname
        .AddItem cTPEname
        .AddItem cKPEname
        .AddItem cMCEname
        .ListIndex = 0
    End With
    dlgSearch.nameText.Visible = False
    dlgSearch.nameText.text = ""
    dlgSearch.kmText.text = ""
    Call initial_tab01
End Sub
Private Sub Form_Load()
On Error GoTo ErrorHandler
    Dim pMxDoc As IMxDocument
    Set pMxDoc = m_pApp.Document
    Dim pMap As IMap
    Set pMap = pMxDoc.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pMxDoc.FocusMap
    
    dlgSearch.Height = 3000
    dlgSearch.Width = 7290
    If Screen.Width < 30720 Then
        Me.Move (Screen.Width - Me.Width) \ 2, (Screen.Height - Me.Height) \ 2
        'Me.Move (Screen.Width - Me.Width) - 200, (Screen.Height - Me.Height) \ 2
    Else
        Me.Move (Screen.Width / 2) + (Screen.Width / 2 - Me.Width) \ 2, (Screen.Height - Me.Height) \ 2
        'Me.Move (Screen.Width - Me.Width) - 200, (Screen.Height - Me.Height) \ 2
    End If
    
    dlgSearch.SSTab1.Tab = 0
    'Call initial_tab0
    dlgSearch.expOption.Value = True
    dlgSearch.corOption.Value = False
    dlgSearch.artOption.Value = False
    dlgSearch.kmLabel.Visible = True
    dlgSearch.kmText.Visible = True
    dlgSearch.nameCombo.Visible = True
   
    With dlgSearch.nameCombo
        .Clear
        .AddItem cAYEname
        .AddItem cBKEname
        .AddItem cCTEname
        .AddItem cECPname
        .AddItem cKJEname
        .AddItem cPIEname
        .AddItem cSLEname
        .AddItem cTPEname
        .AddItem cKPEname
        .AddItem cMCEname
        .ListIndex = 0
    End With
    dlgSearch.nameText.Visible = False
    dlgSearch.nameText.text = ""
    dlgSearch.kmText.text = ""
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, pActiveView.Extent
    'pMap.ClearSelection
    'Globals.RefreshSelect pMxDoc
    Exit Sub
    
ErrorHandler:
  'MsgBox "frmdlgSearch: searchCmd_Click- " & Err.Description
   Call gErrorHandler("dlgSearch.form load - ", Err.Description)
  Resume Next
End Sub
Private Sub Form_Unload(Cancel As Integer)
     'Dim r As ADOR.Recordset
     'Set r = DataGrid1.DataSource
     'If r.State = adStateOpen Then r.Close
     'Set r = Nothing
End Sub


Private Sub irPicture1_Click()
     'dlgSearch.stimeLabel1.Caption = Format(Now, "dd/mm/yyyy Hh:Nn")
     dlgSearch.stimeLabel1.Caption = Format(Now, "dd/mm/yyyy hh:mm:ss AM/PM")
End Sub

Private Sub irPicture1_LostFocus()
    irPicture1.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\b.bmp")
End Sub

Private Sub irPicture1_MouseDown(Button As Integer, Shift As Integer, X As Single, Y As Single)
    irPicture1.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\bt_timeu.bmp")
End Sub

Private Sub irPicture1_MouseUp(Button As Integer, Shift As Integer, X As Single, Y As Single)
    irPicture1.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\bmp00016.bmp")
End Sub

Private Sub irPicture2_Click()
     'dlgSearch.etimeLabel1.Caption = Format(Now, "dd/mm/yyyy Hh:Nn")
     dlgSearch.etimeLabel1.Caption = Format(Now, "dd/mm/yyyy hh:mm:ss AM/PM")
End Sub
Private Sub irPicture2_LostFocus()
    irPicture2.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\b.bmp")
End Sub

Private Sub irPicture2_MouseDown(Button As Integer, Shift As Integer, X As Single, Y As Single)
    irPicture2.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\bt_timeu.bmp")
End Sub

Private Sub irPicture2_MouseUp(Button As Integer, Shift As Integer, X As Single, Y As Single)
    irPicture2.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\bmp00016.bmp")
End Sub

Private Sub jcamOption_Click()
On Error Resume Next
    dlgSearch.junOption.Value = False
    dlgSearch.cbOption.Value = False
    dlgSearch.jcamOption.Value = True
    dlgSearch.idText.text = ""
    Call initial_tab11
End Sub

Private Sub junOption_Click()
On Error Resume Next
    dlgSearch.junOption.Value = True
    dlgSearch.cbOption.Value = False
    dlgSearch.jcamOption.Value = False
    dlgSearch.idText.text = ""
    Call initial_tab1
End Sub

Private Sub ListView1_ColumnClick(ByVal ColumnHeader As MSComctlLib.ColumnHeader)
On Error Resume Next
    'MsgBox "SubItemIndex=" & ColumnHeader.SubItemIndex
    'MsgBox "text=" & ColumnHeader.text
    Dim item As MSComctlLib.ListItem
    Dim strtxt As String, strtxt1 As String
    Dim smallDate
    Dim ipos As Integer
    
    Dim l As Long
    Dim strFormat As String
    Dim strData() As String
    Dim lngIndex As Long
        
    If ListView1.SortOrder = lvwAscending Then       'toggle SortOrder
        ListView1.SortOrder = lvwDescending
    Else
        ListView1.SortOrder = lvwAscending
    End If
    ListView1.SortKey = ColumnHeader.SubItemIndex
    'ListView1.Sorted = True
        
    If ColumnHeader.text = "FromPoint KM" Or ColumnHeader.text = "ToPoint KM" Or ColumnHeader.text = "IR ID" Then
        lngIndex = ColumnHeader.Index - 1
        strFormat = String(30, "0") & "." & String(30, "0")
        With ListView1.ListItems
            If (lngIndex > 0) Then
                For l = 1 To .Count
                    With .item(l).ListSubItems(lngIndex)
                        .Tag = .text & Chr$(0) & .Tag
                        If IsNumeric(.text) Then
                            If CDbl(.text) >= 0 Then
                                .text = Format(CDbl(.text), _
                                    strFormat)
                            Else
                                .text = "&" & InvNumber( _
                                    Format(0 - CDbl(.text), _
                                    strFormat))
                            End If
                        Else
                            .text = ""
                        End If
                    End With
                Next l
            Else
                For l = 1 To .Count
                    With .item(l)
                        .Tag = .text & Chr$(0) & .Tag
                        If IsNumeric(.text) Then
                            If CDbl(.text) >= 0 Then
                                .text = Format(CDbl(.text), _
                                    strFormat)
                            Else
                                .text = "&" & InvNumber( _
                                    Format(0 - CDbl(.text), _
                                    strFormat))
                            End If
                        Else
                            .text = ""
                        End If
                    End With
                Next l
            End If
        End With
        ListView1.Sorted = True
        
        With ListView1.ListItems
                If (lngIndex > 0) Then
                    For l = 1 To .Count
                        With .item(l).ListSubItems(lngIndex)
                            strData = Split(.Tag, Chr$(0))
                            .text = strData(0)
                            .Tag = strData(1)
                        End With
                    Next l
                Else
                    For l = 1 To .Count
                        With .item(l)
                            strData = Split(.Tag, Chr$(0))
                            .text = strData(0)
                            .Tag = strData(1)
                        End With
                    Next l
                End If
            End With
        
'        For Each item In ListView1.ListItems
'            strtxt = item.SubItems(2)
'            ipos = InStr(strtxt, ".")
'            'MsgBox "Digit=" & strtxt & ", ipos=" & ipos
'            If ipos = 2 Then
'               item.SubItems(2) = Format(CDbl(strtxt), "00.00")
'            End If
'        Next item
'        ListView1.Sorted = True
'        For Each item In ListView1.ListItems
'            strtxt = item.SubItems(2)
'            If Left(strtxt, 1) = "0" Then
'                item.SubItems(2) = Mid(strtxt, 2)
'            End If
'        Next item
        
'    ElseIf ColumnHeader.text = "ToPoint KM" Then
'        For Each item In ListView1.ListItems
'            strtxt = item.SubItems(3)
'            ipos = InStr(strtxt, ".")
'            'MsgBox "Digit=" & strtxt & ", ipos=" & ipos
'            If ipos = 2 Then
'                item.SubItems(3) = Format(CDbl(strtxt), "00.00")
'            End If
'        Next item
'        ListView1.Sorted = True
'        For Each item In ListView1.ListItems
'            strtxt = item.SubItems(3)
'            If Left(strtxt, 1) = "0" Then
'                item.SubItems(3) = Mid(strtxt, 2)
'            End If
'        Next item
        
    ElseIf ColumnHeader.text = "Start Time" Or ColumnHeader.text = "End Time" Then
        lngIndex = ColumnHeader.Index - 1
        strFormat = "YYYYMMDDHhNnSs"
        With ListView1.ListItems
            If (lngIndex > 0) Then
                For l = 1 To .Count
                    With .item(l).ListSubItems(lngIndex)
                        .Tag = .text & Chr$(0) & .Tag
                        If IsDate(.text) Then
                            .text = Format(CDate(.text), _
                                                strFormat)
                        Else
                            .text = ""
                        End If
                    End With
                Next l
            Else
                For l = 1 To .Count
                    With .item(l)
                        .Tag = .text & Chr$(0) & .Tag
                        If IsDate(.text) Then
                            .text = Format(CDate(.text), _
                                                strFormat)
                        Else
                            .text = ""
                        End If
                    End With
                Next l
            End If
        End With
        
        ListView1.Sorted = True
     
        With ListView1.ListItems
            If (lngIndex > 0) Then
                For l = 1 To .Count
                    With .item(l).ListSubItems(lngIndex)
                        strData = Split(.Tag, Chr$(0))
                        .text = strData(0)
                        .Tag = strData(1)
                    End With
                Next l
            Else
                For l = 1 To .Count
                    With .item(l)
                        strData = Split(.Tag, Chr$(0))
                        .text = strData(0)
                        .Tag = strData(1)
                    End With
                Next l
            End If
        End With
            
    Else
        ListView1.Sorted = True
    End If
    HighLightGridRow 1
    
End Sub
' Function used to enable negative numbers to be sorted
Private Function InvNumber(ByVal Number As String) As String
On Error Resume Next
    Static i As Integer
    For i = 1 To Len(Number)
        Select Case Mid$(Number, i, 1)
        Case "-": Mid$(Number, i, 1) = " "
        Case "0": Mid$(Number, i, 1) = "9"
        Case "1": Mid$(Number, i, 1) = "8"
        Case "2": Mid$(Number, i, 1) = "7"
        Case "3": Mid$(Number, i, 1) = "6"
        Case "4": Mid$(Number, i, 1) = "5"
        Case "5": Mid$(Number, i, 1) = "4"
        Case "6": Mid$(Number, i, 1) = "3"
        Case "7": Mid$(Number, i, 1) = "2"
        Case "8": Mid$(Number, i, 1) = "1"
        Case "9": Mid$(Number, i, 1) = "0"
        End Select
    Next
    InvNumber = Number
End Function
Private Sub Picture1_Click()

End Sub

Private Sub researchCmd_Click()
On Error GoTo ErrorHandler
    dlgSearch.Height = 3000
    dlgSearch.Refresh
    'Dim rold As ADOR.Recordset
    'Set rold = DataGrid1.DataSource
    'If rold.State = adStateOpen Then rold.Close
    'Set rold = Nothing
    
    Select Case dlgSearch.SSTab1.Tab
        Case 0
            'Call initial_tab0
            dlgSearch.expOption.Value = True
            dlgSearch.corOption.Value = False
            dlgSearch.artOption.Value = False
            dlgSearch.kmLabel.Visible = True
            dlgSearch.kmText.Visible = True
            dlgSearch.nameCombo.Visible = True
           
            With dlgSearch.nameCombo
                .Clear
                .AddItem cAYEname
                .AddItem cBKEname
                .AddItem cCTEname
                .AddItem cECPname
                .AddItem cKJEname
                .AddItem cPIEname
                .AddItem cSLEname
                .AddItem cTPEname
                .AddItem cKPEname
                .AddItem cMCEname
                .ListIndex = 0
            End With
            dlgSearch.nameText.Visible = False
            dlgSearch.nameText.text = ""
            dlgSearch.kmText.text = ""
        Case 1
            'Call initial_tab1
            dlgSearch.junOption.Value = True
            dlgSearch.cbOption.Value = False
            dlgSearch.jcamOption.Value = False
            dlgSearch.idText.text = ""
        Case 2
            'Call initial_tab2
            With dlgSearch.rnameCmb
                .Clear
                .AddItem cAYEname                   '0
                .AddItem cBKEname
                .AddItem cCTEname
                .AddItem cECPname
                .AddItem cKJEname
                .AddItem cPIEname
                .AddItem cSLEname
                .AddItem cTPEname
                .AddItem cKPEname
                .AddItem cMCEname                   '9
                .AddItem "CTE TUNNEL"
                .AddItem "FCT TUNNEL"               '11
                .AddItem cWSVTUN                    'WSV TUNNEL 12
                .AddItem "Others..."                '13
                .AddItem cCorr50name                '14
                .AddItem cCorr51name
                .AddItem cCorr52name
                .AddItem cCorr53name
                .AddItem cCorr54name
                .AddItem cCorr55name
                .AddItem cCorr56name                '20
                .AddItem cCorr57name
                .AddItem cCorr58name
                .AddItem cCorr59name                '23
                '.ListIndex = 0
            End With
            With dlgSearch.typeCombo
                .Clear
                .AddItem "TID"
                .AddItem "TTD"
                .AddItem "TSD"
                .AddItem "TED"
                .AddItem "TMD (CTE)"
                .AddItem "TMD (FCT)"
                .AddItem "Surveillance Camera"
                .AddItem "Detection Camera"
                .AddItem "PTZ Camera (FCT)"
                .AddItem "DET Camera (FCT)"
                .AddItem "AVMS (FCT)"
                .AddItem "TIP"
                .AddItem "TEP"
                .AddItem "TTP"
                .AddItem "TSP"
                .AddItem "TIC"
                '**KPE
                .AddItem "AVMS (KPE)"
                .AddItem "EVMS"
                .AddItem "TVMS"
                .AddItem "TLED"
                .AddItem "VSL"
                .AddItem "TID (KPE)"
                .AddItem "BARRIER"
                .AddItem "TFS"
                .AddItem "AIDC"
                .AddItem "CCTC"
                '** For MCE
                .AddItem cMCEAVMS
                .AddItem cMCEEVMS
                .AddItem cMCEMVMS
                .AddItem cMCETCL
                .AddItem cMCEVSL
                .AddItem cMCETID
                .AddItem cMCEBarrier
                .AddItem cMCETFS
                .AddItem cMCEAIDC
                .AddItem cMCECCTC
                '**
                .AddItem "NLTS"
                .AddItem "NES"
                .AddItem "ERS"
                '.AddItem "SOS"
                .AddItem cEAAVMS
                .AddItem cPGAVMS
                .AddItem cEADCAM
                .AddItem cEASCAM
                .AddItem cWSVEVMS
                .AddItem cWSVAVMS
                .AddItem cWSVPTZ
                .AddItem cWSVDET
                .AddItem cWSVTS
                .ListIndex = 0
            End With
            dlgSearch.deviceText.text = ""
            
        Case 3
            'Call initial_tab3
            With dlgSearch.etypeCombo
                .Clear
                .AddItem "ACCIDENT"
                .AddItem "ROAD WORKS"
                .AddItem "VEHICLE BREAKDOWN"
                .AddItem "UNATTENDED VEHICLE"
                .AddItem "OBSTACLE"
                .AddItem "HEAVY TRAFFIC"
                .AddItem "ROAD BLOCK"
                .AddItem "DIVERSION"
                .AddItem "MISC"
                .AddItem "WEATHER"
                .AddItem "FIRE"
                .AddItem "PLANT FAILURE"
                .AddItem "REVERSE FLOW"
                .AddItem "ALL"
                '.ListIndex = 0
            End With
            'dlgSearch.stimeLabel1.Caption = Format(Now, "dd/mm/yyyy Hh:Nn")
            'dlgSearch.stimeLabel1.Caption = Format(Now, "dd/mm/yyyy hh:mm:ss AM/PM")
            dlgSearch.stimeLabel1.Caption = ""
            dlgSearch.etimeLabel1.Caption = ""
            irPicture1.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\b.bmp")
            irPicture2.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\b.bmp")
            dlgSearch.elsText.text = ""
            
    End Select
    Exit Sub
ErrorHandler:
  'MsgBox "frmdlgSearch: researchCmd_Click- " & Err.Description
  Resume Next
End Sub
Private Sub rnameCmb_Click()
On Error Resume Next
    Dim iIndex As Integer
    iIndex = rnameCmb.ListIndex
    
    If iIndex >= 14 And iIndex <= 23 Then 'EA corr 50 to 59
        'MsgBox "EA Corridor selected"
        With dlgSearch.typeCombo
          .Clear
          .AddItem cEAAVMS
          .AddItem cEADCAM
          .AddItem cEASCAM
          .ListIndex = 0
        End With
    ElseIf iIndex = 13 Then
        'MsgBox "Others is selected"
        With dlgSearch.typeCombo
          .Clear
          .AddItem "ERS"
          .AddItem cPGAVMS
          .ListIndex = 0
        End With
    ElseIf iIndex = 12 Then
        'MsgBox "WSV Tunnel is selected"
        With dlgSearch.typeCombo
          .Clear
          .AddItem cWSVEVMS
          .AddItem cWSVAVMS
          .AddItem cWSVPTZ
          .AddItem cWSVDET
          .AddItem cWSVTS
          .ListIndex = 0
        End With
    ElseIf iIndex = 11 Then
        'MsgBox "FCT Tunnel is selected"
        With dlgSearch.typeCombo
          .Clear
          .AddItem "TMD (FCT)"
          .AddItem "AVMS (FCT)"
          .AddItem "PTZ Camera (FCT)"
          .AddItem "DET Camera (FCT)"
          .AddItem "NLTS"
          .AddItem "NES"
          .ListIndex = 0
        End With
    ElseIf iIndex = 10 Then
        'MsgBox "CTE Tunnel is selected"
        With dlgSearch.typeCombo
          .Clear
          .AddItem "TTD"
          .AddItem "TED"
          .AddItem "TMD (CTE)"
          .AddItem "TTP"
          .AddItem "TEP"
          .AddItem "TIP"
          '.AddItem "Surveillance Camera"
          '.AddItem "Detection Camera"
          '.AddItem "SOS"
          .ListIndex = 0
        End With
    
     ElseIf iIndex = 8 Then
        'MsgBox "KPE Tunnel is selected"
        With dlgSearch.typeCombo
            .Clear
            .AddItem "AVMS (KPE)"
            .AddItem "EVMS"
            .AddItem "TVMS"
            .AddItem "TLED"
            .AddItem "VSL"
            .AddItem "TID (KPE)"
            .AddItem "BARRIER"
            .AddItem "TFS"
            .AddItem "AIDC"
            .AddItem "CCTC"
            .ListIndex = 0
        End With
     ElseIf iIndex = 9 Then
        'MsgBox "MCE Tunnel is selected"
        With dlgSearch.typeCombo
            .Clear
            .AddItem cMCEAVMS
            .AddItem cMCEEVMS
            .AddItem cMCEMVMS
            .AddItem cMCETCL
            .AddItem cMCEVSL
            .AddItem cMCETID
            .AddItem cMCEBarrier
            .AddItem cMCETFS
            .AddItem cMCEAIDC
            .AddItem cMCECCTC
            .ListIndex = 0
        End With
    Else
        With dlgSearch.typeCombo
                .Clear
                .AddItem "TID"
                .AddItem "TTD"
                .AddItem "TSD"
                .AddItem "Surveillance Camera"
                .AddItem "Detection Camera"
                .AddItem "TIP"
                .AddItem "TTP"
                .AddItem "TSP"
                .AddItem "TIC"
                '.AddItem "SOS"
                .ListIndex = 0
        End With
    End If
End Sub
Private Function Get_OneTabRow(pISTable As ITable, wclause As String) As iRow
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
        
    Set Get_OneTabRow = Nothing
        
    Set pQFilt = New QueryFilter
    'pQfilt.SubFields = "*.*"
    pQFilt.whereClause = wclause
    Set pCursor = pISTable.Search(pQFilt, False)
    
    Set pRow = pCursor.NextRow
'    fieldNumber = pISTable.FindField("SITE_ID")
'    If Not pRow Is Nothing Then
'        fieldNumber = pRow.Fields.FindField("SITE_ID")
'        If fieldNumber = -1 Then Exit Function
'        If Not IsNull(pRow.Value(fieldNumber)) Then Get_NodeSiteID = pRow.Value(fieldNumber)
'    Else
'        'MsgBox "No SiteID for this UpNode"
'    End If
    Set Get_OneTabRow = pRow
    
    Set pQFilt = Nothing
    Set pCursor = Nothing
    Set pRow = Nothing
    Exit Function
ErrorHandler:
    'MsgBox "djgSearch_Get_OneTabRow: " & Err.Description
    Resume Next
End Function
Private Sub searchCmd_Click()
On Error GoTo ErrorHandler
    Call gLogMsgHandler("Start to run Search Command in search Dlg......")
    'dlgSearch.Height = 5595
    Dim pQFilt As IQueryFilter
    Dim pFeatCur As IFeatureCursor
    Dim pFeatcls As IFeatureClass
    Dim pFeatLayer As IFeatureLayer, pFeatLayer1 As IFeatureLayer
    Dim Player As ILayer
    Dim pTableSort As ITableSort
    Dim pTable As ITable
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim pDisTable As IDisplayTable
    
    Dim pFeat As IFeature, pFeat1 As IFeature, pFeatmax As IFeature
    Dim pFlds As IFields
    Dim lAIndex0 As Long, lAIndex1 As Long, lAIndex2 As Long, lAIndex3 As Long
    Dim fldstr0 As String, fldstr1 As String, fldstr2 As String, fldstr3 As String, fldstr4 As String
    Dim lresult As Boolean
    Dim strSQL As String
    
    Dim r As ADOR.Recordset
    Dim itmX As ListItem
      
    dlgSearch.Height = 5595
    dlgSearch.Visible = True
    dlgSearch.resultLabel.Caption = "Searching......"
    dlgSearch.Refresh
    
    Select Case dlgSearch.SSTab1.Tab
        Case 0  'Road tab
            Dim strname As String, strname1 As String
            Dim strkm As String
            Dim pPt As IPoint
            Dim pRefline As IPolyline, pRefline1 As IPolyline
            Dim MaxLength As Double
            Dim expFeats As Collection
            Dim i As Long
            Dim fromkm As Double, tokm As Double
            Dim str_direction As String
                
            'For expressway searching
            If dlgSearch.expOption.Value = True Then
                strname = dlgSearch.nameCombo.text
                strkm = Trim(dlgSearch.kmText.text)
                Call initial_tab01
                If Not IsNumeric(strkm) And strkm <> "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                
                If strname = "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                'MsgBox "strname=" & strname
                Screen.MousePointer = vbHourglass
                'dlgSearch.MousePointer= vbHourglass
                Set pFeatLayer = Get_pfeatureLayer1(m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_CATA")
                Set pFeatLayer1 = Get_pfeatureLayer1(m_pApp.Document, "basic_layers", "GIS_EXPRESSWAY")
                If (pFeatLayer Is Nothing) Or (pFeatLayer1 Is Nothing) Then
                      MsgBox "Don't Find featureLayers"
                      dlgSearch.resultLabel.Caption = "No results found."
                      Screen.MousePointer = vbNormal
                      Exit Sub
                End If
                'MsgBox "Two featureLayers are searsched"
                '---------------Get MaxLength-----------------------------
                Set pFeatcls = pFeatLayer1.FeatureClass
                Set pQFilt = New QueryFilter
                strname1 = Newname(strname)
                'MsgBox "newname=" & strname1
                'pQFilt.whereClause = "ROADCODE='main'" & "AND ROADNAME= '" & strname1 & "' AND CAT IS NULL"
                pQFilt.whereClause = "ROADNAME= '" & strname1 & "' AND CAT IS NULL"
                'DoEvents
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                'DoEvents
                
                Set pFeat1 = pFeatCur.NextFeature
                Set expFeats = New Collection
                If Not pFeat1 Is Nothing Then
                    Do While Not pFeat1 Is Nothing
                        'DoEvents
                        expFeats.Add pFeat1
                        Set pFeat1 = pFeatCur.NextFeature
                    Loop
                End If
                'MsgBox "expFeats.Count=" & expFeats.Count
                If expFeats.Count = 0 Then
                    'MsgBox "No pFeat1."
                    dlgSearch.resultLabel.Caption = "No results found."
                    Screen.MousePointer = vbNormal
                    Exit Sub
                End If
'                Set pRefline1 = pFeat1.Shape
'                MaxLength = pRefline1.length
                 'Highlight pFeat1, pFeatLayer1, m_pApp.Document
                '--------Get all features in "GIS_CARRIAGEWAY_CATA"--------------------------
'                Set pFeatcls = pFeatLayer.FeatureClass
'                Set pQFilt = New QueryFilter
'                Dim rcode As String
'                rcode = RoadCode(strname)
'                pQFilt.whereClause = "ROADCODE= '" & rcode & "' AND CAT='CATA'"
'                Set pFeatCur = Nothing
'                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                '--------------Initinalize table format------------------
                Set r = New ADOR.Recordset
                r.Fields.Append "LinkID", adVarChar, 50
                r.Fields.Append "RoadName", adVarChar, 200
                r.Fields.Append "FKM", adVarChar, 20
                r.Fields.Append "TKM", adVarChar, 20
                r.Fields.Append "DIR", adVarChar, 100
                r.CursorType = adOpenDynamic
                r.Open
                '--------------------------------------------------------------
                Dim strclause As String
                'strclause = "CAT='CATA'"
                strclause = "CAT='CATA'Or CAT='CATB'"
                For i = 1 To expFeats.Count
                    'DoEvents
                    Set pFeat1 = expFeats.item(i)
                    Set pFeatCur = Nothing
                    Set pFeatCur = Get_ContainFeatsByExp(m_pApp.Document, pFeat1, pFeatLayer, strclause)
               
                    Set pFeat = pFeatCur.NextFeature
                    If pFeat Is Nothing Then
                         'MsgBox "No features."
                         'dlgSearch.resultLabel.Caption = "No results found."
                         'Screen.MousePointer = vbNormal
                         'Exit Sub
                         GoTo EXP_SrchNext
                    Else
                         'MsgBox "Search Finish."
                    End If
                    fldstr0 = ""
                    fldstr1 = ""
                    fldstr2 = ""
                    fldstr3 = ""
                    fldstr4 = ""
                    '-----------------to check KM parameter--------------------------
                    If strkm = "" Or IsEmpty(strkm) Then
'                        Set r = New ADOR.Recordset
'                        r.Fields.Append "LinkID", adVarChar, 50
'                        r.Fields.Append "RoadName", adVarChar, 200
'                        r.Fields.Append "FKM", adVarChar, 20
'                        r.Fields.Append "TKM", adVarChar, 20
'                        r.CursorType = adOpenDynamic
'                        r.Open
                        Do While Not pFeat Is Nothing
                            'DoEvents
                            lAIndex0 = pFeat.Fields.FindField("LINK_ID")
                            If lAIndex0 = -1 Then
                                MsgBox "Can't find LINK_ID field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                r.Close
                                Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                            'MsgBox "fldstr0=" & fldstr0
                            lAIndex1 = pFeat.Fields.FindField("ROADNAME")
                            If lAIndex1 = -1 Then
                                MsgBox "Can't find ROADNAME field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                 r.Close
                                 Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                            
                            If pFeat.Shape.GeometryType = esriGeometryPolyline Then
                                Set pRefline = pFeat.Shape
                                Set pPt = pRefline.FromPoint
                                'fldstr2 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                fromkm = LocatePntKM(pPt, pFeat1)
                                fldstr2 = CStr(Format(Round(fromkm, 2), "#0.00"))
                                'MsgBox LocatePntKM(pPt, pFeat1)
                                
                                Set pPt = pRefline.ToPoint
                                'fldstr3 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                tokm = LocatePntKM(pPt, pFeat1)
                                fldstr3 = CStr(Format(Round(tokm, 2), "#0.00"))
                                'MsgBox LocatePntKM(pPt, pFeat1)
                               '------changed on 21/12/2007 for link dir ------------
                                'MsgBox "link_id=" & CLng(fldstr0)
                                'MsgBox "link_id mod 4=" & CInt(fldstr0) Mod 4
                                Select Case (CLng(fldstr0) Mod 4)
                                    Case 1
                                        If fromkm < tokm Then
                                            str_direction = "2"
                                        Else
                                            str_direction = "1"
                                        End If
                                    Case 0, 2, 3
                                        If fromkm < tokm Then
                                            str_direction = "1"
                                        Else
                                            str_direction = "2"
                                        End If
                                End Select
                                '-----Changed end on 21/12/2007---------------------
                                'fldstr4 = Get_ExpDirDesc(strname1, str_direction)
                                fldstr4 = str_direction
                            End If
                                                    
                        '------------------------Start to write record--------------------
                            If fldstr0 <> "" And fldstr1 <> "" And fldstr2 <> "" And fldstr3 <> "" Then
                                r.AddNew
                                r.Fields("LinkID").Value = fldstr0
                                r.Fields("RoadName").Value = fldstr1
                                r.Fields("FKM").Value = fldstr2
                                r.Fields("TKM").Value = fldstr3
                                r.Fields("DIR").Value = fldstr4
                            End If
                            Set pFeat = pFeatCur.NextFeature
                        Loop
                    Else         'Search by KM at exp
                        Dim min As Double, max As Double
                        Dim find_flag As Boolean
                        find_flag = False
                        min = 0
                        max = 0
                        'If CDbl(strkm) * 1000 > MaxLength Then      'Check KM Value
                        '    dlgSearch.resultLabel.Caption = "No results found."
                        '    Screen.MousePointer = vbNormal
                        '    Exit Sub
                        'End If
                        
'                        Set r = New ADOR.Recordset
'                        r.Fields.Append "LinkID", adVarChar, 50
'                        r.Fields.Append "RoadName", adVarChar, 200
'                        r.Fields.Append "FKM", adVarChar, 20
'                        r.Fields.Append "TKM", adVarChar, 20
'                        r.CursorType = adOpenDynamic
'                        r.Open
                        
                        Do While Not pFeat Is Nothing
                            'DoEvents
                            lAIndex0 = pFeat.Fields.FindField("LINK_ID")
                            If lAIndex0 = -1 Then
                                'MsgBox "Can't find LINK_ID field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                            lAIndex1 = pFeat.Fields.FindField("ROADNAME")
                            If lAIndex1 = -1 Then
                                'MsgBox "Can't find ROADNAME field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                               
                            If pFeat.Shape.GeometryType = esriGeometryPolyline Then
                                Set pRefline = pFeat.Shape
                                Set pPt = pRefline.FromPoint
                                fldstr2 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                Set pPt = pRefline.ToPoint
                                fldstr3 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                                            
                                'If CDbl(strkm) * 1000 <= MaxLength Then
                                    If (CDbl(fldstr2) < CDbl(fldstr3)) Then
                                        str_direction = "1"
                                        If (CLng(fldstr0) Mod 4) = 1 Then str_direction = "2"   'Changed on 2007/12/21
                                        
                                        min = CDbl(fldstr2)
                                        max = CDbl(fldstr3)
                                        If min < CDbl(strkm) And max > CDbl(strkm) Then
                                            'MsgBox "Find a good Feat"
                                            find_flag = True
                                            'Exit Do
                                        ElseIf min = CDbl(strkm) Or max = CDbl(strkm) Then
                                            find_flag = True
                                            'Exit Do
                                        End If
                                    Else
                                        str_direction = "2"
                                        If (CLng(fldstr0) Mod 4) = 1 Then str_direction = "1"   'Changed on 2007/12/21
                                        
                                        min = CDbl(fldstr3)
                                        max = CDbl(fldstr2)
                                        If min < CDbl(strkm) And max > CDbl(strkm) Then
                                            'MsgBox "Find a good Feat"
                                            find_flag = True
                                            'Exit Do
                                        ElseIf min = CDbl(strkm) Or max = CDbl(strkm) Then
                                            find_flag = True
                                            'Exit Do
                                        End If
                                    End If
                                If find_flag Then
                                    find_flag = False
                                    'fldstr4 = Get_ExpDirDesc(strname1, str_direction)
                                    fldstr4 = str_direction
                                    If fldstr0 <> "" And fldstr1 <> "" And fldstr2 <> "" And fldstr3 <> "" Then
                                        r.AddNew
                                        r.Fields("LinkID").Value = fldstr0
                                        r.Fields("RoadName").Value = fldstr1
                                        r.Fields("FKM").Value = fldstr2
                                        r.Fields("TKM").Value = fldstr3
                                        r.Fields("DIR").Value = fldstr4
                                    End If
                                End If
                            End If
                            Set pFeat = pFeatCur.NextFeature
                            'DoEvents
                        Loop
                        
                    End If
EXP_SrchNext:
                    'DoEvents
                Next i
                
                If r.RecordCount = 0 Then
                    resultLabel.Caption = "No results found."
                    r.Close
                    Set r = Nothing
                    Screen.MousePointer = vbNormal
                    Exit Sub
                Else
                   resultLabel.Caption = "Total " & r.RecordCount & " results found."
                End If
                'MsgBox "step 1"
                Dim strdesc As String
                Dim exp_conn As ADODB.Connection
                Set exp_conn = OpenDBOConn
                
                r.MoveFirst
                While Not r.EOF
                    'DoEvents
                    If Not IsNull(r!roadname) Then
                        Set itmX = ListView1.ListItems.Add(, , r!linkid)
                        itmX.SubItems(1) = r!roadname
                        itmX.SubItems(2) = r!FKM
                        itmX.SubItems(3) = r!TKM
                        'itmX.SubItems(4) = r!Dir
                        'strdesc = Get_ExpDirDesc(exp_conn, Newname(r!roadname), r!Dir)
                        strdesc = Get_ExpDirDesc(exp_conn, strname1, r!Dir)
                        
                        'MsgBox "DESC=" & strdesc
                        If strdesc = "" Or IsEmpty(strdesc) Then
                            itmX.SubItems(4) = " "
                        Else
                            itmX.SubItems(4) = strdesc
                        End If
                    End If
                    r.MoveNext
                Wend
                exp_conn.Close
                
                Sorting ListView1.ColumnHeaders.item(1)
                HighLightGridRow 1
                ListView1.Refresh
                r.Close
                Set r = Nothing
                Screen.MousePointer = vbNormal
                
            '-----------------------------For corridor road searching ----------------------------------
            ElseIf dlgSearch.corOption.Value = True Then
'                MsgBox "Search by Corridor"
                Dim iLinkCorrID As Integer, iLinkCorrType As Integer
                
                strname = dlgSearch.nameCombo.text
                strkm = Trim(dlgSearch.kmText.text)
                Call initial_tab01
                If Not IsNumeric(strkm) And strkm <> "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                
                If strname = "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                'MsgBox "strname=" & strname
                Screen.MousePointer = vbHourglass
                'dlgSearch.MousePointer= vbHourglass
                Set pFeatLayer = Get_pfeatureLayer1(m_pApp.Document, "basic_layers", "GIS_CARRIAGEWAY_CORR")
                Set pFeatLayer1 = Get_pfeatureLayer1(m_pApp.Document, "basic_layers", "GIS_CORRIDOR")
                If (pFeatLayer Is Nothing) Or (pFeatLayer1 Is Nothing) Then
                      MsgBox "Don't Find featureLayers"
                      dlgSearch.resultLabel.Caption = "No results found."
                      Screen.MousePointer = vbNormal
                      Exit Sub
                End If
                'MsgBox "Two featureLayers are searsched"
                '---------------Get MaxLength-----------------------------
                Set pFeatcls = pFeatLayer1.FeatureClass
                Set pQFilt = New QueryFilter
                strname1 = GetCorridorCode(strname) 'get the loc_detail of the corridor id
'                MsgBox "newname=" & strname1
                pQFilt.whereClause = "ROADNAME= '" & strname1 & "'" ' AND CAT IS NULL"
                'pQFilt.whereClause = "LOC_DETAIL= 'eac_" & strname1
                'DoEvents
                
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                'DoEvents
                
                Set pFeat1 = pFeatCur.NextFeature
                Set expFeats = New Collection
                If Not pFeat1 Is Nothing Then
                    Do While Not pFeat1 Is Nothing
                        'DoEvents
                        expFeats.Add pFeat1
                        Set pFeat1 = pFeatCur.NextFeature
                    Loop
                End If
'                MsgBox "expFeats.Count=" & expFeats.Count
                If expFeats.Count = 0 Then
'                    MsgBox "No pFeat1."
                    dlgSearch.resultLabel.Caption = "No results found."
                    Screen.MousePointer = vbNormal
                    Exit Sub
                End If
                '--------------Initialize table format------------------
                Set r = New ADOR.Recordset
                r.Fields.Append "LinkID", adVarChar, 50
                r.Fields.Append "RoadName", adVarChar, 200
                r.Fields.Append "FKM", adVarChar, 20
                r.Fields.Append "TKM", adVarChar, 20
                r.Fields.Append "DIR", adVarChar, 100
                r.CursorType = adOpenDynamic
                r.Open
                '--------------------------------------------------------------
'                Dim strclause As String
                'strclause = "CAT='CATA'"
                strclause = "CAT='CATA'Or CAT='CATB'"
                For i = 1 To expFeats.Count
                    'DoEvents
                    Set pFeat1 = expFeats.item(i)
                    Set pFeatCur = Nothing
                    Set pFeatCur = Get_ContainFeatsByExp(m_pApp.Document, pFeat1, pFeatLayer, strclause)
               
                    Set pFeat = pFeatCur.NextFeature
                    If pFeat Is Nothing Then
                         GoTo CORR_SrchNext
                    Else
                         'MsgBox "Search Finish."
                    End If
                    fldstr0 = ""
                    fldstr1 = ""
                    fldstr2 = ""
                    fldstr3 = ""
                    fldstr4 = ""
                    '-----------------to check KM parameter--------------------------
                    If strkm = "" Or IsEmpty(strkm) Then
                        Do While Not pFeat Is Nothing
                            'DoEvents
                            lAIndex0 = pFeat.Fields.FindField("LINK_ID")
                            If lAIndex0 = -1 Then
                                MsgBox "Can't find LINK_ID field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                r.Close
                                Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                            'MsgBox "fldstr0=" & fldstr0
                            lAIndex1 = pFeat.Fields.FindField("ROADNAME")
                            If lAIndex1 = -1 Then
                                MsgBox "Can't find ROADNAME field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                 r.Close
                                 Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                                                        
                            lAIndex2 = pFeat.Fields.FindField("CORR_ID")
                            If lAIndex2 = -1 Then
                                MsgBox "Can't find CORR_ID field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                 r.Close
                                 Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex2)) Then iLinkCorrID = pFeat.Value(lAIndex2)
                            
                            lAIndex3 = pFeat.Fields.FindField("TYPE")
                            If lAIndex3 = -1 Then
                                MsgBox "Can't find TYPE field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                 r.Close
                                 Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex3)) Then iLinkCorrType = pFeat.Value(lAIndex3)
                            
                            If pFeat.Shape.GeometryType = esriGeometryPolyline Then
                                Set pRefline = pFeat.Shape
                                Set pPt = pRefline.FromPoint
                                'fldstr2 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                fromkm = LocatePntKM(pPt, pFeat1)
                                fldstr2 = CStr(Format(Round(fromkm, 2), "#0.00"))
                                'MsgBox LocatePntKM(pPt, pFeat1)
                                
                                Set pPt = pRefline.ToPoint
                                'fldstr3 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                tokm = LocatePntKM(pPt, pFeat1)
                                fldstr3 = CStr(Format(Round(tokm, 2), "#0.00"))
                                'MsgBox LocatePntKM(pPt, pFeat1)
                               '------changed on 21/12/2007 for link dir ------------
'                                MsgBox "link_id=" & CLng(fldstr0)
'                                MsgBox "link_id mod 4=" & CInt(fldstr0) Mod 4
                                Select Case (CLng(fldstr0) Mod 4)
                                    Case 1
                                        If fromkm < tokm Then
                                            str_direction = "2"
                                        Else
                                            str_direction = "1"
                                        End If
                                    Case 0, 2, 3
                                        If fromkm < tokm Then
                                            str_direction = "1"
                                        Else
                                            str_direction = "2"
                                        End If
                                End Select
                                '-----Changed end on 21/12/2007---------------------
                                'fldstr4 = Get_ExpDirDesc(strname1, str_direction)
                                fldstr4 = str_direction
                            End If
                                                    
                        '------------------------Start to write record--------------------
                            If fldstr0 <> "" And fldstr1 <> "" And fldstr2 <> "" And fldstr3 <> "" Then
                                r.AddNew
                                r.Fields("LinkID").Value = fldstr0
                                r.Fields("RoadName").Value = fldstr1
                                r.Fields("FKM").Value = fldstr2
                                r.Fields("TKM").Value = fldstr3
                                r.Fields("DIR").Value = fldstr4
                            End If
                            Set pFeat = pFeatCur.NextFeature
                        Loop
                    Else         'Search by KM at exp
'                        Dim min As Double, max As Double
'                        Dim find_flag As Boolean
                        find_flag = False
                        min = 0
                        max = 0
                        
                        Do While Not pFeat Is Nothing
                            'DoEvents
                            lAIndex0 = pFeat.Fields.FindField("LINK_ID")
                            If lAIndex0 = -1 Then
                                'MsgBox "Can't find LINK_ID field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                            lAIndex1 = pFeat.Fields.FindField("ROADNAME")
                            If lAIndex1 = -1 Then
                                'MsgBox "Can't find ROADNAME field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                                                        
                            lAIndex2 = pFeat.Fields.FindField("CORR_ID")
                            If lAIndex2 = -1 Then
                                MsgBox "Can't find CORR_ID field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                 r.Close
                                 Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex2)) Then iLinkCorrID = pFeat.Value(lAIndex2)
                            
                            lAIndex3 = pFeat.Fields.FindField("TYPE")
                            If lAIndex3 = -1 Then
                                MsgBox "Can't find TYPE field"
                                dlgSearch.resultLabel.Caption = "No results found."
                                Screen.MousePointer = vbNormal
                                 r.Close
                                 Set r = Nothing
                                Exit Sub
                            End If
                            If Not IsNull(pFeat.Value(lAIndex3)) Then iLinkCorrType = pFeat.Value(lAIndex3)
                            
                            If pFeat.Shape.GeometryType = esriGeometryPolyline Then
                                Set pRefline = pFeat.Shape
                                Set pPt = pRefline.FromPoint
                                fldstr2 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                Set pPt = pRefline.ToPoint
                                fldstr3 = CStr(Round(LocatePntKM(pPt, pFeat1), 2))
                                                            
                                'If CDbl(strkm) * 1000 <= MaxLength Then
                                    If (CDbl(fldstr2) < CDbl(fldstr3)) Then
                                        str_direction = "1"
                                        If (CLng(fldstr0) Mod 4) = 1 Then str_direction = "2"   'Changed on 2007/12/21
                                        
                                        min = CDbl(fldstr2)
                                        max = CDbl(fldstr3)
                                        If min < CDbl(strkm) And max > CDbl(strkm) Then
                                            'MsgBox "Find a good Feat"
                                            find_flag = True
                                            'Exit Do
                                        ElseIf min = CDbl(strkm) Or max = CDbl(strkm) Then
                                            find_flag = True
                                            'Exit Do
                                        End If
                                    Else
                                        str_direction = "2"
                                        If (CLng(fldstr0) Mod 4) = 1 Then str_direction = "1"   'Changed on 2007/12/21
                                        
                                        min = CDbl(fldstr3)
                                        max = CDbl(fldstr2)
                                        If min < CDbl(strkm) And max > CDbl(strkm) Then
                                            'MsgBox "Find a good Feat"
                                            find_flag = True
                                            'Exit Do
                                        ElseIf min = CDbl(strkm) Or max = CDbl(strkm) Then
                                            find_flag = True
                                            'Exit Do
                                        End If
                                    End If
                                If find_flag Then
                                    find_flag = False
                                    'fldstr4 = Get_ExpDirDesc(strname1, str_direction)
                                    fldstr4 = str_direction
                                    If fldstr0 <> "" And fldstr1 <> "" And fldstr2 <> "" And fldstr3 <> "" Then
                                        r.AddNew
                                        r.Fields("LinkID").Value = fldstr0
                                        r.Fields("RoadName").Value = fldstr1
                                        r.Fields("FKM").Value = fldstr2
                                        r.Fields("TKM").Value = fldstr3
                                        r.Fields("DIR").Value = fldstr4
                                    End If
                                End If
                            End If
                            Set pFeat = pFeatCur.NextFeature
                            'DoEvents
                        Loop
                        
                    End If
CORR_SrchNext:
                    'DoEvents
                Next i
                
                If r.RecordCount = 0 Then
                    resultLabel.Caption = "No results found."
                    r.Close
                    Set r = Nothing
                    Screen.MousePointer = vbNormal
                    Exit Sub
                Else
                   resultLabel.Caption = "Total " & r.RecordCount & " results found."
                End If
                'MsgBox "step 1"
'                Dim strdesc As String
'                Dim exp_conn As ADODB.Connection
                Set exp_conn = OpenDBOConn
                
                r.MoveFirst
                While Not r.EOF
                    'DoEvents
                    If Not IsNull(r!roadname) Then
                        Set itmX = ListView1.ListItems.Add(, , r!linkid)
                        itmX.SubItems(1) = r!roadname
                        itmX.SubItems(2) = r!FKM
                        itmX.SubItems(3) = r!TKM
                        'itmX.SubItems(4) = r!Dir
                        'strdesc = Get_ExpDirDesc(exp_conn, Newname(r!roadname), r!Dir)
                        'strdesc = Get_ExpDirDesc(exp_conn, strname1, r!Dir)
'                        strdesc = Get_ExpDirDesc(exp_conn, fldstr1, r!Dir)
                        strdesc = Get_CorrDirDesc(exp_conn, r!roadname, r!Dir, iLinkCorrID, iLinkCorrType)
                        
                        'MsgBox "DESC=" & strdesc
                        If strdesc = "" Or IsEmpty(strdesc) Then
                            itmX.SubItems(4) = " "
                        Else
                            itmX.SubItems(4) = strdesc
                        End If
                    End If
                    r.MoveNext
                Wend
                exp_conn.Close
                
                Sorting ListView1.ColumnHeaders.item(1)
                HighLightGridRow 1
                ListView1.Refresh
                r.Close
                Set r = Nothing
                Screen.MousePointer = vbNormal
            
            '-----------------------------For aterial road searching-----------------------------------
            ElseIf dlgSearch.artOption.Value = True Then
                
                strname = Trim(dlgSearch.nameText.text)
                Call initial_tab0
                                
                If strname = "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                Screen.MousePointer = vbHourglass
                Set r = New ADOR.Recordset
                r.Fields.Append "RoadName", adVarChar, 200
                'r.Fields.Append "CAT", adVarChar, 50
                r.CursorType = adOpenDynamic
                r.Open
                
                Set pFeatLayer = Get_pfeatureLayer1(m_pApp.Document, "Basic_layers", "GIS_CARRIAGEWAY_CATB")
                If pFeatLayer Is Nothing Then
                      'MsgBox "Don't Find featureLayer you searsched"
                      dlgSearch.resultLabel.Caption = "No results found."
                      Screen.MousePointer = vbNormal
                      Exit Sub
                End If
                
                Set pFeatcls = pFeatLayer.FeatureClass
                Set pQFilt = New QueryFilter
                'MsgBox "Search for:" & UCase(strname)
                'pQFilt.WhereClause = "ROADNAME Like '*" & strname & "*' AND CAT = 'CATB'"
'                If gfallback_flag Then
'                    pQFilt.whereClause = "ROADNAME Like '*" & UCase(strname) & "*' AND CAT = 'CATB'"
'                Else
                    pQFilt.whereClause = "ROADNAME Like '%" & UCase(strname) & "%' AND CAT = 'CATB'"
'                End If
                'pQFilt.whereClause = "ROADNAME Like '%_%" & UCase(strname) & "%_%' AND CAT = 'CATB'"
                'pQFilt.WhereClause = "ROADNAME= '" + strname + "'"
                'MsgBox "SQL:" & pQFilt.WhereClause
                'DoEvents
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                'DoEvents
                
                Set pFeat = pFeatCur.NextFeature
                If pFeat Is Nothing Then
                    'MsgBox "There are no roads you search."
                    'dlgSearch.resultLabel.Caption = "No results found."
                    'Screen.MousePointer = vbNormal
                    'Exit Sub
                    GoTo ArtNextSrh
                End If
                 'MsgBox "Search Finish."
                Do While Not pFeat Is Nothing
                    'DoEvents
                    fldstr1 = ""
                    lAIndex1 = pFeat.Fields.FindField("ROADNAME")
                    If lAIndex1 = -1 Then
                        MsgBox "Can't find ROADNAME field"
                        dlgSearch.resultLabel.Caption = "No results found."
                        Screen.MousePointer = vbNormal
                        r.Close
                        Set r = Nothing
                        Exit Sub
                    End If
                    If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                   
                    'MsgBox "r.RecordCount=" & r.RecordCount
                    If r.RecordCount = 0 Then
                        lresult = False
                    Else
                        lresult = cmp_roadname(r, fldstr1)
                        r.MoveLast
                    End If
                     'MsgBox "Value=" & fldstr1 & ",lresult=" & lresult
                    If Not lresult Then
                        If fldstr1 <> "" Then
                            r.AddNew
                            r.Fields("RoadName").Value = fldstr1
                            'r.Fields("CAT").Value = "CATB"
                            'MsgBox "r.fileds(0).Value=" & r.Fields(0).Value
                        End If
                    End If
                    Set pFeat = pFeatCur.NextFeature
                Loop
                '--------------------Search for Carriageway_Others--------------------
ArtNextSrh:
                Set pFeatLayer = Get_pfeatureLayer1(m_pApp.Document, "Basic_layers", "GIS_CARRIAGEWAY_OTHERS")
                If pFeatLayer Is Nothing Then
                      'MsgBox "Don't Find featureLayer you searsched"
                      dlgSearch.resultLabel.Caption = "No results found."
                      Screen.MousePointer = vbNormal
                      Exit Sub
                End If
                
                Set pFeatcls = pFeatLayer.FeatureClass
                Set pQFilt = New QueryFilter
                'MsgBox "Search for:" & strname
                'pQFilt.WhereClause = "ROADNAME Like '*" & strname & "*' AND CAT = 'CATB'"
                'MsgBox "roadName=" & strname
'                If gfallback_flag Then
'                    pQFilt.whereClause = "ROADNAME Like '*" & UCase(strname) & "*' AND CAT <> 'CATB' AND CAT <> 'CATA'"
'                Else
                    pQFilt.whereClause = "ROADNAME Like '%" & UCase(strname) & "%' AND CAT <> 'CATB' AND CAT <> 'CATA'"
'                End If
                'pQFilt.WhereClause = "ROADNAME= '" + strname + "'"
                'MsgBox "SQL:" & pQFilt.WhereClause
                'DoEvents
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                'DoEvents
                
                Set pFeat = pFeatCur.NextFeature
                If pFeat Is Nothing Then
                    'MsgBox "There are no roads you search."
                    dlgSearch.resultLabel.Caption = "No results found."
                    Screen.MousePointer = vbNormal
                    Exit Sub
                End If
                'MsgBox "Search Finish."
                Do While Not pFeat Is Nothing
                    'DoEvents
                    fldstr1 = ""
                    lAIndex1 = pFeat.Fields.FindField("ROADNAME")
                    If lAIndex1 = -1 Then
                        MsgBox "Can't find ROADNAME field"
                        dlgSearch.resultLabel.Caption = "No results found."
                        Screen.MousePointer = vbNormal
                        r.Close
                        Set r = Nothing
                        Exit Sub
                    End If
                    If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                    
'                    fldstr2 = ""
'                    lAIndex1 = pFeat.Fields.FindField("CAT")
'                    If lAIndex1 = -1 Then
'                        MsgBox "Can't find CAT field"
'                        dlgSearch.resultLabel.Caption = "No results found."
'                        Screen.MousePointer = vbNormal
'                        r.Close
'                        Set r = Nothing
'                        Exit Sub
'                    End If
'                    If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr2 = pFeat.Value(lAIndex1)
                    'MsgBox "r.RecordCount=" & r.RecordCount
                    If r.RecordCount = 0 Then
                        lresult = False
                    Else
                        lresult = cmp_roadname(r, fldstr1)
                        r.MoveLast
                    End If
                     'MsgBox "Value=" & fldstr1 & ",lresult=" & lresult
                    If Not lresult Then
                        If fldstr1 <> "" Then
                            r.AddNew
                            r.Fields("RoadName").Value = fldstr1
                            'r.Fields("CAT").Value = fldstr2
                            'MsgBox "r.fileds(0).Value=" & r.Fields(0).Value
                        End If
                    End If
                    Set pFeat = pFeatCur.NextFeature
                Loop
                '---------------------------------Add to ListView-----------------------
                If r.RecordCount = 0 Then
                    resultLabel.Caption = "No results found."
                    r.Close
                    Set r = Nothing
                    Screen.MousePointer = vbNormal
                    Exit Sub
                Else
                   resultLabel.Caption = "Total " & r.RecordCount & " results found."
                End If
                r.MoveFirst
                
                While Not r.EOF
                    'DoEvents
                    If Not IsNull(r!roadname) Then
                        Set itmX = ListView1.ListItems.Add(, , r!roadname)
                        'itmX.SubItems(1) = CStr(r!CAT)
                    End If
                    r.MoveNext
                Wend
                Sorting ListView1.ColumnHeaders.item(1)
                HighLightGridRow 1
                ListView1.Refresh
                r.Close
                Set r = Nothing
                Screen.MousePointer = vbNormal
                          
            End If
        Case 1 'Junction Tab
            Dim strsite As String
            Dim strsql1 As String
            'For Junction site ID searching
            If dlgSearch.junOption.Value = True Or dlgSearch.cbOption.Value = True Then
                Call initial_tab1
            
                strsite = Trim(dlgSearch.idText.text)
                If strsite = "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                'MsgBox "strsite=" & strsite
                If Not IsNumeric(strsite) And strsite <> "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                Screen.MousePointer = vbHourglass
                '---------------------------------------------------
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "junctions", "GIS_GLIDE_SITE")
                If (pFeatLayer Is Nothing) Then
                     MsgBox "Please enable Junctions"
                     dlgSearch.resultLabel.Caption = "No results found."
                     Screen.MousePointer = vbNormal
                     Exit Sub
                End If
                'MsgBox "featureLayer is searsched"
                '-----------------------------------------------------
'                If gfallback_flag Then
'                    Set pTable = OpenGEOTable(gfbackDBfileDir, "GIS_GLIDE_SITE")
'                Else
                    Set pTable = OpenSDETable("GISDBO.GIS_GLIDE_SITE")
'                End If
                '------------------------------------------------------
                If pTable Is Nothing Then
                    MsgBox "Can't open GIS_GLIDE_SITE table."
                    dlgSearch.resultLabel.Caption = "No results found."
                    Screen.MousePointer = vbNormal
                    Exit Sub
                End If
                Set pQFilt = New QueryFilter
                If dlgSearch.junOption.Value = True Then
                    pQFilt.whereClause = "SITE_ID = " & CLng(strsite)
                ElseIf dlgSearch.cbOption.Value = True Then
                    pQFilt.whereClause = "CTRLBOX_ID = " & CLng(strsite)
                End If
                'DoEvents
                Set pCursor = pTable.Search(pQFilt, False)
                'DoEvents
                Set pRow = pCursor.NextRow
                If pRow Is Nothing Then
                    'MsgBox "No pFeat."
                    dlgSearch.resultLabel.Caption = "No results found."
                    Screen.MousePointer = vbNormal
                    Exit Sub
                End If
                'MsgBox "Find pFeat."
                Set r = New ADOR.Recordset
                r.Fields.Append "SiteID", adVarChar, 50
                r.Fields.Append "CbID", adVarChar, 50
                r.CursorType = adOpenDynamic
                r.Open
                Do While Not pRow Is Nothing
                   'DoEvents
                   fldstr0 = ""
                   fldstr1 = ""
                   If dlgSearch.cbOption.Value = True Then
                        lAIndex0 = pRow.Fields.FindField("SITE_ID")
                        If lAIndex0 = -1 Then
                            MsgBox "Can't find SITE_ID field"
                            dlgSearch.resultLabel.Caption = "No results found."
                            Screen.MousePointer = vbNormal
                            r.Close
                            Set r = Nothing
                            Exit Sub
                        End If
                        If Not IsNull(pRow.Value(lAIndex0)) Then fldstr0 = CStr(pRow.Value(lAIndex0))
                        fldstr1 = strsite
                   ElseIf dlgSearch.junOption.Value = True Then
                        fldstr0 = strsite
                        lAIndex1 = pRow.Fields.FindField("CTRLBOX_ID")
                        If lAIndex1 = -1 Then
                            MsgBox "Can't find GIS_GLIDE_SITE.CTRBOX_ID field"
                            dlgSearch.resultLabel.Caption = "No results found."
                            Screen.MousePointer = vbNormal
                            r.Close
                            Set r = Nothing
                            Exit Sub
                        End If
                        If Not IsNull(pRow.Value(lAIndex1)) Then fldstr1 = pRow.Value(lAIndex1)
                   End If
                   If fldstr0 <> "" Or fldstr1 <> "" Then
                        r.AddNew
                        If fldstr0 <> "" Then r.Fields("SiteID").Value = fldstr0
                        If fldstr1 <> "" Then r.Fields("CbID").Value = fldstr1
                   End If
                   Set pRow = pCursor.NextRow
                Loop

                '-----------------------------------------------------------------------------------
                'MsgBox "siteID=" & fldstr0
                'MsgBox "siteID=" & fldstr1
                If r.RecordCount = 0 Then
                   resultLabel.Caption = "No results found."
                   r.Close
                   Set r = Nothing
                   Screen.MousePointer = vbNormal
                   Exit Sub
                Else
                   resultLabel.Caption = "Total " & r.RecordCount & " results found."
                End If
                'MsgBox "Step1"
                r.MoveFirst
                While Not r.EOF
                    'DoEvents
                    If Not IsNull(r!SiteID) Then
                        Set itmX = ListView1.ListItems.Add(, , r!SiteID)
                        If Not IsNull(r!CbID) Then itmX.SubItems(1) = CStr(r!CbID)
                    End If
                    r.MoveNext
                Wend
                'MsgBox "Step2"
                Sorting ListView1.ColumnHeaders.item(1)
                HighLightGridRow 1
                ListView1.Refresh
                r.Close
                Set r = Nothing
                Screen.MousePointer = vbNormal
                
            '-------------------For searching Jeye Camera-----------------------------
            ElseIf dlgSearch.jcamOption.Value = True Then
                Call initial_tab11
                strsite = Trim(dlgSearch.idText.text)
                If strsite = "" Then
                    dlgSearch.resultLabel.Caption = "No results found."
                    Exit Sub
                End If
                'MsgBox "strsite=" & strsite
                Screen.MousePointer = vbHourglass
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "jeye_camera", "GIS_JE_PTZ_ATTR")
                If (pFeatLayer Is Nothing) Then
                     MsgBox "Please enable jeye_camera"
                     dlgSearch.resultLabel.Caption = "No results found."
                     Screen.MousePointer = vbNormal
                     Exit Sub
                End If
                'MsgBox "featureLayer is searsched"
                'Set pDisTable = pFeatLayer
                'Set pFeatcls = pDisTable.DisplayTable
                Set pFeatcls = pFeatLayer.FeatureClass
                Set pQFilt = New QueryFilter
                'pQFilt.whereClause = "CAMERA_ID = '" & strsite & "'"
'                If gfallback_flag Then
'                    pQFilt.whereClause = "CAMERA_ID Like '*" & LCase(strsite) & "*'"
'                Else
                    pQFilt.whereClause = "CAMERA_ID Like '%" & UCase(strsite) & "%'"
'                End If
                'MsgBox pQFilt.whereClause
                'DoEvents
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                'DoEvents
                Set pFeat = pFeatCur.NextFeature
                If pFeat Is Nothing Then
                    'MsgBox "No pFeat."
                    dlgSearch.resultLabel.Caption = "No results found."
                    Screen.MousePointer = vbNormal
                    Exit Sub
                End If
                'MsgBox "Find pFeat."
                Set r = New ADOR.Recordset
                r.Fields.Append "CameraID", adVarChar, 50
                r.Fields.Append "ZoneID", adVarChar, 10
                r.CursorType = adOpenDynamic
                r.Open
                Do While Not pFeat Is Nothing
                   'DoEvents
                   fldstr0 = ""
                   fldstr1 = ""
                   lAIndex0 = pFeat.Fields.FindField("CAMERA_ID")
                   If lAIndex0 = -1 Then
                     'MsgBox "Can't find ZONE_ID field"
                      dlgSearch.resultLabel.Caption = "No results found."
                      Screen.MousePointer = vbNormal
                      r.Close
                      Set r = Nothing
                      Exit Sub
                   End If
                   If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                   
                   lAIndex0 = pFeat.Fields.FindField("ZONE_ID")
                   If lAIndex0 = -1 Then
                     'MsgBox "Can't find ZONE_ID field"
                      dlgSearch.resultLabel.Caption = "No results found."
                      Screen.MousePointer = vbNormal
                      r.Close
                      Set r = Nothing
                      Exit Sub
                   End If
                   If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr1 = CStr(pFeat.Value(lAIndex0))
                   'MsgBox "fldstr1=" & fldstr1
                '------------------------Start to write record--------------------
                   If fldstr0 <> "" Then
                        r.AddNew
                        r.Fields("CameraID").Value = fldstr0
                        If fldstr1 <> "" Then r.Fields("ZoneID").Value = fldstr1
                   End If
                   Set pFeat = pFeatCur.NextFeature
                Loop
                'MsgBox "CameraID=" & fldstr0
                'MsgBox "ZoneID=" & fldstr1
                If r.RecordCount = 0 Then
                   resultLabel.Caption = "No results found."
                   r.Close
                   Set r = Nothing
                   Screen.MousePointer = vbNormal
                   Exit Sub
                Else
                   resultLabel.Caption = "Total " & r.RecordCount & " results found."
                End If
                'MsgBox "Step1"
                r.MoveFirst
                While Not r.EOF
                    'DoEvents
                    If Not IsNull(r!CameraID) Then
                        Set itmX = ListView1.ListItems.Add(, , r!CameraID)
                        If Not IsNull(r!zoneID) Then itmX.SubItems(1) = CStr(r!zoneID)
                    End If
                    r.MoveNext
                Wend
                'MsgBox "Step2"
                Sorting ListView1.ColumnHeaders.item(1)
                HighLightGridRow 1
                ListView1.Refresh
                r.Close
                Set r = Nothing
                Screen.MousePointer = vbNormal
            End If
        Case 2  'Equipment Tab
            Dim strtype As String
            Dim expname As String
            Dim ewcode As String
            Dim Eqtid As String
            Call initial_tab2
            
            strtype = Trim(dlgSearch.typeCombo.text)    ' eqt type
            'MsgBox "Type=" & strtype
            expname = Trim(dlgSearch.rnameCmb.text) 'road name
            'MsgBox "roadName=" & expname
            Eqtid = Trim(dlgSearch.deviceText.text) 'eqt id
            'MsgBox "EqtId=" & eqtid
            '--------------Start to check searcg string-------------
            If expname = "" And strtype = "" And Eqtid = "" Then
                dlgSearch.resultLabel.Caption = "No results found."
                Exit Sub
            End If
            Set r = New ADOR.Recordset
            r.Fields.Append "EqtID", adVarChar, 50
            r.Fields.Append "TYPE", adVarChar, 50
            r.Fields.Append "RNAME", adVarChar, 50
            r.CursorType = adOpenDynamic
            r.Open
            
            '------------------------------- WSV Equipment Search ---------------------
            '----------------------Search for WSV VMS --------------------------------------------
            If strtype = cWSVEVMS Or strtype = cWSVAVMS Or strtype = cWSVTS Then
                Screen.MousePointer = vbHourglass
                If strtype = cWSVTS Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_ST_WSV_TS")
                Else
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_ST_WSV_VMS")
                End If
                
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable VMS"
                Else
                    'MsgBox "featureLayer is searched"
                    If strtype = cWSVEVMS Then strtype = "EVMS"
                    If strtype = cWSVAVMS Then strtype = "AVMS"
                    If strtype = cWSVTS Then strtype = "TS"
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                    strSQL = ""
                    If expname = "" And Eqtid = "" Then
                        strSQL = "TYPE = '" & strtype & "'"
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = "TYPE = '" & strtype & "'" & "AND EQT_ID Like '%" & UCase(Eqtid) & "%'"
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        'strSQL = "EWAY_CODE = " & Val(ewcode) & " AND " & "TYPE = '" & strtype & "'"
                        strSQL = "EWAY_CODE = '" & ewcode & "'" & "AND TYPE = '" & strtype & "'"
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "TYPE = '" & strtype & "'" & "AND EWAY_CODE = '" & ewcode & "' AND " & "EQT_ID Like '%" & UCase(Eqtid) & "%'"
                    End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.whereClause
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                       Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find GIS_VMS_ATTR.EQT_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                            fldstr1 = strtype
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("EWAY_CODE")
                           If lAIndex2 = -1 Then
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           'MsgBox "ROADCODE=" & CStr(pFeat.Value(lAIndex2))
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                           If fldstr0 <> "" Then
                                r.AddNew
                                r.Fields("EqtID").Value = fldstr0
                                If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                           End If
                           Set pFeat = pFeatCur.NextFeature
                        Loop
                    End If
                End If
                If strtype = "EVMS" Then strtype = cWSVEVMS ' set this back otherwise KPE EVMS check will pop err
            End If
            
            '------------------------------- EA PGS Equipment Search ---------------------
            If (strtype = cEAAVMS) Or (strtype = cPGAVMS) Then  'for EA AVMS - RVMS, CVMS : PGS AVMS - VMS1, VMS2
                Screen.MousePointer = vbHourglass
                
                If strtype = cEAAVMS Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "ea_vms", "GIS_EA_VMS")
                    If pFeatLayer Is Nothing Then
                        MsgBox "Please enable EA VMS"
                    End If
                ElseIf strtype = cPGAVMS Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "pgs_vms", "GIS_PGS_VMS")
                    If pFeatLayer Is Nothing Then
                        MsgBox "Please enable PGS VMS"
                    End If
                End If
                
                If Not pFeatLayer Is Nothing Then
                    strtype = GetEAEquipType(strtype)
                    
                    'For PGS VMS
                    If expname = "Others..." Then
                        expname = ""
                    End If
                    
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                
                    If expname = "" And Eqtid = "" Then
                        'strSQL = gisdbpath & "GIS_EA_VMS.TYPE = 'RVMS' or " & gisdbpath & "GIS_EA_VMS.TYPE = 'CVMS'"
                        strSQL = gisdbpath & "GIS_EA_VMS.TYPE LIKE '" & strtype & "'"
                        
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = gisdbpath & "GIS_EA_VMS.TYPE LIKE '" & strtype & "'" _
                            & " AND " & gisdbpath & "GIS_EA_VMS.EQT_ID Like '%" & LCase(Eqtid) & "%'"
                            
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = GetCorridorCode(expname)
'                        MsgBox expname & " : " & ewcode
                        strSQL = gisdbpath & "GIS_EA_VMS.EAC_CODE = " & Val(ewcode) _
                            & " AND " & gisdbpath & "GIS_EA_VMS.TYPE LIKE '" & strtype & "'"
                            
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = GetCorridorCode(expname)
                        strSQL = gisdbpath & "GIS_EA_VMS.EAC_CODE = " & Val(ewcode) _
                           & " AND " & gisdbpath & "GIS_EA_VMS.TYPE LIKE '" & strtype & "'" _
                           & " AND " & gisdbpath & "GIS_EA_VMS.EQT_ID Like '%" & LCase(Eqtid) & "%'"
                    End If
                End If
                
                pQFilt.whereClause = strSQL
'               MsgBox pQFilt.whereClause
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                Set pFeat = pFeatCur.NextFeature
                If Not pFeat Is Nothing Then
'                       MsgBox "Find pFeat."
                    Do While Not pFeat Is Nothing
                       'DoEvents
                       fldstr0 = ""
                       fldstr1 = ""
                       fldstr2 = ""
                         
                       'lAIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_EA_VMS.EQT_ID")
                       lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                       If lAIndex0 = -1 Then
                           MsgBox "Can't find GIS_EA_VMS.EQT_ID field"
                           dlgSearch.resultLabel.Caption = "No results found."
                           Screen.MousePointer = vbNormal
                           r.Close
                           Set r = Nothing
                           Exit Sub
                       End If
                       If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
'                           MsgBox "fldstr0=" & fldstr0
                       'lAIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_EA_VMS.TYPE")
                       lAIndex1 = pFeat.Fields.FindField("TYPE")
                       If lAIndex1 = -1 Then
                          MsgBox "Can't find GIS_EA_VMS.TYPE field"
                          dlgSearch.resultLabel.Caption = "No results found."
                          Screen.MousePointer = vbNormal
                          r.Close
                          Set r = Nothing
                          Exit Sub
                       End If
                       If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = UCase(CStr(pFeat.Value(lAIndex1)))
'                           MsgBox "fldstr1=" & fldstr1
                       'lAIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_EA_VMS.EAC_CODE")
                       lAIndex2 = pFeat.Fields.FindField("EAC_CODE")
                       If lAIndex2 = -1 Then
                          MsgBox "Can't find GIS_EA_VMS.EAC_CODE field"
                          dlgSearch.resultLabel.Caption = "No results found."
                          Screen.MousePointer = vbNormal
                          r.Close
                          Set r = Nothing
                          Exit Sub
                       End If
                        If Not IsNull(pFeat.Value(lAIndex2)) Then
                            fldstr2 = CStr(pFeat.Value(lAIndex2))
'                            MsgBox fldstr2
                            If fldstr2 = "-1" Then  'PGS not in corridor
                                'get road name from LOC_DESC
                                lAIndex2 = pFeat.Fields.FindField("LOC_DESC")
                                If lAIndex2 = -1 Then
                                    MsgBox "Can't find GIS_EA_VMS.LOC_DESC field"
                                    dlgSearch.resultLabel.Caption = "No results found."
                                    Screen.MousePointer = vbNormal
                                    r.Close
                                    Set r = Nothing
                                    Exit Sub
                                End If
                                fldstr2 = CStr(pFeat.Value(lAIndex2))
                            Else
                                fldstr2 = GetCorridorName(CStr(pFeat.Value(lAIndex2)))
                            End If
                        End If
                       
'                           MsgBox "fldstr2=" & fldstr2
                       '------------------------Start to write record--------------------
                       If fldstr0 <> "" Then
                            r.AddNew
                            r.Fields("EqtID").Value = fldstr0
                            If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                            If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                       End If
                       Set pFeat = pFeatCur.NextFeature
                       'DoEvents
                    Loop
                End If
            
            ElseIf (strtype = cEASCAM) Or (strtype = cEADCAM) Then ' for EA Surveillance Camera
                Screen.MousePointer = vbHourglass
                If strtype = cEASCAM Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "surveillance_camera", "GIS_EA_SURV")
                    If pFeatLayer Is Nothing Then
                        MsgBox "Please enable survelliance camera"
                    End If
                ElseIf strtype = cEADCAM Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "detection_camera", "GIS_EA_DCAM")
                    If pFeatLayer Is Nothing Then
                        MsgBox "Please enable detection camera"
                    End If
                End If
                If Not pFeatLayer Is Nothing Then
                    strtype = GetEAEquipType(strtype)
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                
                    If expname = "" And Eqtid = "" Then
                        strSQL = gisdbpath & "GIS_EA_FELS_ATTR.EQT_TYPE = '" & strtype & "'"
                        
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = gisdbpath & "GIS_EA_FELS_ATTR.EQT_TYPE = '" & strtype & "'" _
                            & " AND " & gisdbpath & "GIS_EA_FELS_ATTR.EQT_ID Like '%" & LCase(Eqtid) & "%'"
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = GetCorridorCode(expname)
                        strSQL = gisdbpath & "GIS_EA_FELS_ATTR.EAC_CODE = " & Val(ewcode) _
                            & " AND " & gisdbpath & "GIS_EA_FELS_ATTR.EQT_TYPE = '" & strtype & "'"
                            
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = GetCorridorCode(expname)
                        strSQL = gisdbpath & "GIS_EA_FELS_ATTR.EAC_CODE = " & Val(ewcode) _
                           & " AND " & gisdbpath & "GIS_EA_FELS_ATTR.EQT_TYPE = '" & strtype & "'" _
                           & " AND " & gisdbpath & "GIS_EA_FELS_ATTR.EQT_ID Like '%" & LCase(Eqtid) & "%'"
                    End If
                    
                    pQFilt.whereClause = strSQL
'                    MsgBox pQFilt.whereClause
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
'                       MsgBox "Find pFeat."
                        Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           'lAIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_EA_FELS_ATTR.EQT_ID")
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               MsgBox "Can't find GIS_EA_FELS_ATTR.EQT_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
'                           MsgBox "fldstr0=" & fldstr0
                           'lAIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_EA_FELS_ATTR.TYPE")
                           lAIndex1 = pFeat.Fields.FindField("EQT_TYPE")
                           If lAIndex1 = -1 Then
                              MsgBox "Can't find GIS_EA_FELS_ATTR.EQT_TYPE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = UCase(CStr(pFeat.Value(lAIndex1)))
'                           MsgBox "fldstr1=" & fldstr1
                           'lAIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_EA_FELS_ATTR.EAC_CODE")
                           lAIndex2 = pFeat.Fields.FindField("EAC_CODE")
                           If lAIndex2 = -1 Then
                              MsgBox "Can't find GIS_EA_FELS_ATTR.EAC_CODE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = GetCorridorName(CStr(pFeat.Value(lAIndex2)))
'                           MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                           If fldstr0 <> "" Then
                                r.AddNew
                                r.Fields("EqtID").Value = fldstr0
                                If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                           End If
                           Set pFeat = pFeatCur.NextFeature
                           'DoEvents
                        Loop
                    End If
                
                End If
            ElseIf strtype = "TID" Or strtype = "TTD" Or strtype = "TSD" Or strtype = "TED" Or strtype = "TMD (CTE)" Or strtype = "TIP" Or strtype = "TTP" Or strtype = "TSP" Or strtype = "TEP" Or strtype = "TIC" Then
                Screen.MousePointer = vbHourglass
                If strtype = "TMD (CTE)" Then strtype = "TMD"
                
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_VMS_ATTR")
                Set pFeatLayer1 = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_VMS_TID_ATTR")
                If (pFeatLayer Is Nothing) And (pFeatLayer1 Is Nothing) Then
                    MsgBox "Please enable VMS"
                Else
                    'MsgBox "featureLayer is searsched"
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                        
'                    If expname = "" And strtype = "" And Eqtid <> "" Then
'                        strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID Like '%" & LCase(Eqtid) & "%'"
'                        'If gfallback_flag Then strSQL = gisdbpath & "GIS_VMS_ATTR.EQT_ID Like '*" & LCase(Eqtid) & "*'"
'
                    If expname = "" And Eqtid = "" Then
                        strSQL = gisdbpath & "GIS_VMS_ATTR.TYPE = '" & strtype & "'"
                        
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = gisdbpath & "GIS_VMS_ATTR.TYPE = '" & strtype & "'" _
                            & " AND " & gisdbpath & "GIS_VMS_ATTR.EQT_ID Like '%" & LCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = gisdbpath & "GIS_VMS_ATTR.TYPE = '" & strtype & "'" _
                                    & " AND " & gisdbpath & "GIS_VMS_ATTR.EQT_ID Like '*" & LCase(Eqtid) & "*'"
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EWAY_CODE = " & Val(ewcode) _
                            & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE = '" & strtype & "'"
                            
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = gisdbpath & "GIS_VMS_ATTR.EWAY_CODE = " & Val(ewcode) _
                           & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE = '" & strtype & "'" _
                           & " AND " & gisdbpath & "GIS_VMS_ATTR.EQT_ID Like '%" & LCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = gisdbpath & "GIS_VMS_ATTR.EWAY_CODE = " & Val(ewcode) _
                           & " AND " & gisdbpath & "GIS_VMS_ATTR.TYPE = '" & strtype & "'" _
                           & " AND " & gisdbpath & "GIS_VMS_ATTR.EQT_ID Like '*" & LCase(Eqtid) & "*'"
                           
                    End If
                    'If strSQL <> "" Then
                    '    strSQL = gisdbpath & "GIS_VMS_ATTR.X IS NOT NULL OR " & gisdbpath & "GIS_VMS_ATTR.Y IS NOT NULL AND " & strSQL
                    'Else
                    '    strSQL = gisdbpath & "GIS_VMS_ATTR.X IS NOT NULL OR " & gisdbpath & "GIS_VMS_ATTR.Y IS NOT NULL"
                    'End If
                    
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.whereClause
                    'DoEvents
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    'DoEvents
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                       
                        Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find GIS_VMS_ATTR.EQT_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                           lAIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TYPE")
                           If lAIndex1 = -1 Then
                              'MsgBox "Can't find GIS_VMS_ATTR.TYPE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = pFeat.Value(lAIndex1)
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EWAY_CODE")
                           If lAIndex2 = -1 Then
                              'MsgBox "Can't find GIS_VMS_ATTR.EWAY_CODE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                           If fldstr0 <> "" Then
                                r.AddNew
                                r.Fields("EqtID").Value = fldstr0
                                If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                           End If
                           Set pFeat = pFeatCur.NextFeature
                           'DoEvents
                        Loop
                    End If
                End If
            End If

            '----------------------Search for FCT VMS --------------------------------------------
            If strtype = "AVMS (FCT)" Or strtype = "TMD (FCT)" Then
                Screen.MousePointer = vbHourglass
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_ST_FCT_BSVMS")
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable VMS"
                Else
                    'MsgBox "featureLayer is searsched"
                    If strtype = "AVMS (FCT)" Then strtype = "AVMS"
                    If strtype = "TMD (FCT)" Then strtype = "TMD"
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                    strSQL = ""
                    If expname = "" And Eqtid = "" Then
                        strSQL = "TYPE = '" & strtype & "'"
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = "TYPE = '" & strtype & "'" & "AND EQT_ID Like '%" & UCase(Eqtid) & "%'"
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        'strSQL = "EWAY_CODE = " & Val(ewcode) & " AND " & "TYPE = '" & strtype & "'"
                        strSQL = "EWAY_CODE = '" & ewcode & "'" & "AND TYPE = '" & strtype & "'"
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "TYPE = '" & strtype & "'" & "AND EWAY_CODE = '" & ewcode & "' AND " & "EQT_ID Like '%" & UCase(Eqtid) & "%'"
                    End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.whereClause
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                       Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find GIS_VMS_ATTR.EQT_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                           'fldstr1 = strtype
                           If strtype = "SVMS" Then
                               fldstr1 = "AVMS"
                           ElseIf strtype = "BVMS" Then
                               fldstr1 = "TMD"
                           End If
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("EWAY_CODE")
                           If lAIndex2 = -1 Then
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           'MsgBox "ROADCODE=" & CStr(pFeat.Value(lAIndex2))
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                           If fldstr0 <> "" Then
                                r.AddNew
                                r.Fields("EqtID").Value = fldstr0
                                If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                           End If
                           Set pFeat = pFeatCur.NextFeature
                        Loop
                    End If
                End If
            End If
            '-----------------------------Search for FCT NLTS & NES------------------------------------------
            If strtype = "NLTS" Or strtype = "NES" Then
               Screen.MousePointer = vbHourglass
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_ST_FCT_NLTNES")
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable VMS"
                Else
                    'MsgBox "featureLayer is searsched"
                    If strtype = "NLTS" Then strtype = "NLT"
                    'If strtype = "NES" Then strtype = "NES"
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                    strSQL = ""
                    If expname = "" And Eqtid = "" Then
                        strSQL = "TYPE = '" & strtype & "'"
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = "TYPE = '" & strtype & "'" & "AND EQT_ID Like '%" & UCase(Eqtid) & "%'"
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        'strSQL = "EWAY_CODE = " & Val(ewcode) & " AND " & "TYPE = '" & strtype & "'"
                        strSQL = "TYPE = '" & strtype & "'" & "AND EWAY_CODE = '" & ewcode & "'"
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "TYPE = '" & strtype & "'" & "AND EWAY_CODE = '" & ewcode & "' AND " & "EQT_ID Like '%" & UCase(Eqtid) & "%'"
                    End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.whereClause
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                       Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find GIS_VMS_ATTR.EQT_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                           If strtype = "NLT" Then
                              fldstr1 = "NLTS"
                           ElseIf strtype = "NES" Then
                              fldstr1 = "NES"
                           End If
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("EWAY_CODE")
                           If lAIndex2 = -1 Then
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                           If fldstr0 <> "" Then
                                r.AddNew
                                r.Fields("EqtID").Value = fldstr0
                                If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                           End If
                           Set pFeat = pFeatCur.NextFeature
                        Loop
                    End If
                End If
            End If
            '-----------------------------Search for New ERS------------------------------------
            If strtype = "ERS" Then
               Screen.MousePointer = vbHourglass
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "vms", "GIS_ERS_ATTR")
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable VMS"
                Else
                    'MsgBox "featureLayer is searsched"
                    Set pDisTable = pFeatLayer
                    Set pFeatcls = pDisTable.DisplayTable
                    Set pQFilt = New QueryFilter
                    strSQL = ""
                    
                    If Eqtid = "" Then
                        strSQL = "EQT_TYPE = '" & strtype & "'"
                    ElseIf Eqtid <> "" Then
                        strSQL = "EQT_TYPE = '" & strtype & "'" & "AND EQT_ID Like '%" & LCase(Eqtid) & "%'"
                    End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.whereClause
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                       Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find GIS_VMS_ATTR.EQT_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                           fldstr1 = "ERS"
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("LOC_DESC")
                           If lAIndex2 = -1 Then
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = pFeat.Value(lAIndex2)
                           'MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                           If fldstr0 <> "" Then
                                r.AddNew
                                r.Fields("EqtID").Value = fldstr0
                                If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                           End If
                           Set pFeat = pFeatCur.NextFeature
                        Loop
                    End If
                End If
            End If
                        
            '----------------------------------Search KPE EQUIP -------------------------
            '----------------------------------Search KPE AVMS-------------------------
            If strtype = "AVMS (KPE)" Then
                SearchByType "AVMS", "kpe_open_vms", "GIS_KPE_OPEN_AVMS", "9", expname, Eqtid, "KPE_TDS", r, ""
            End If
            '-----------------------------Search for KPE EVMS------------------------------------------
            If strtype = "EVMS" Then
                SearchByType "EVMS", "kpe_open_vms", "GIS_KPE_OPEN_EVMS", "9", expname, Eqtid, "KPE_TDS", r, ""
            End If
            '-----------------------------Search for KPE TVMS------------------------------------------
            If strtype = "TVMS" Then
                SearchByType "TVMS", "kpe_open_vms", "GIS_KPE_OPEN_TVMS", "9", expname, Eqtid, "KPE_TDS", r, ""
            End If
            '-----------------------------Search for KPE TLED------------------------------------------
            If strtype = "TLED" Then
                SearchByType "TLED", "kpe_open_vms", "GIS_KPE_OPEN_TLED", "9", expname, Eqtid, "KPE_TDS", r, ""
            End If
            '-----------------------------Search for KPE VSL------------------------------------------
            If strtype = "VSL" Then
                SearchByType "VSL", "kpe_open_vms", "GIS_KPE_OPEN_VSL", "9", expname, Eqtid, "KPE_TDS", r, ""
            End If
            '-----------------------------Search for KPE TID------------------------------------------
            If strtype = "TID (KPE)" Then
                SearchByType "TID", "kpe_open_vms", "GIS_KPE_OPEN_TID", "9", expname, Eqtid, "KPE_TDS", r, ""
            End If
            '-----------------------------Search for KPE BARRIER-----------------------------------------
            If strtype = "BARRIER" Then
                SearchByType "BARRIER", "kpe_open_barrier", "GIS_KPE_OPEN_BARRIER", "9", expname, Eqtid, "KPE_BARRIER_TFS", r, ""
            End If
            '-----------------------------Search for KPE TFS-----------------------------------------
            If strtype = "TFS" Then
                SearchByType "TFS", "kpe_open_barrier", "GIS_KPE_OPEN_TFS", "9", expname, Eqtid, "KPE_BARRIER_TFS", r, ""
            End If
             '-----------------------------Search for KPE AIDC------------------------------------------
            If strtype = "AIDC" Then
                SearchByType "AIDC", "kpe_open_aidc", "GIS_KPE_OPEN_AIDC", "9", expname, Eqtid, "KPE_AIDC", r, ""
            End If
            '-----------------------------Search for KPE CCTC------------------------------------------
            If strtype = "CCTC" Then
                SearchByType "CCTC", "kpe_open_cctc", "GIS_KPE_OPEN_CCTC", "9", expname, Eqtid, "KPE_CCTC", r, ""
            End If
            '-----------------------------Search for MCE EQT------------------------------------------
            '-----------------------------Search for MCE AVMS-----------------------------------------
            Dim strDBSearch As String
            strDBSearch = gisdbpath & "GIS_MCE_OPEN_TDS."
            If strtype = cMCEAVMS Then
                SearchByType "AVMS", "mce_open_vms", "GIS_MCE_OPEN_AVMS", "12", expname, Eqtid, "MCE TDS", r, strDBSearch
            End If
            '-----------------------------Search for MCE EVMS-----------------------------------------
            If strtype = cMCEEVMS Then
                SearchByType "EVMS", "mce_open_vms", "GIS_MCE_OPEN_EVMS", "12", expname, Eqtid, "MCE TDS", r, strDBSearch
            End If
            '-----------------------------Search for MCE MVMS-----------------------------------------
            If strtype = cMCEMVMS Then
                SearchByType "MVMS", "mce_open_vms", "GIS_MCE_OPEN_MVMS", "12", expname, Eqtid, "MCE TDS", r, strDBSearch
            End If
            '-----------------------------Search for MCE TCL-----------------------------------------
            If strtype = cMCETCL Then
                SearchByType "TCL", "mce_open_vms", "GIS_MCE_OPEN_TCL", "12", expname, Eqtid, "MCE TDS", r, ""
            End If
            '-----------------------------Search for MCE VSL-----------------------------------------
            If strtype = cMCEVSL Then
                SearchByType "VSL", "mce_open_vms", "GIS_MCE_OPEN_VSL", "12", expname, Eqtid, "MCE TDS", r, ""
            End If
            '-----------------------------Search for MCE TID-----------------------------------------
            If strtype = cMCETID Then
                SearchByType "TID", "mce_open_vms", "GIS_MCE_OPEN_TID", "12", expname, Eqtid, "MCE TDS", r, strDBSearch
            End If
            '-----------------------------Search for MCE BARRIER-----------------------------------------
            If strtype = cMCEBarrier Then
                SearchByType "BARRIER", "mce_open_barrier", "GIS_MCE_OPEN_BARRIER", "12", expname, Eqtid, "MCE BARRIER TFS", r, ""
            End If
            '-----------------------------Search for MCE TFS-----------------------------------------
            If strtype = cMCETFS Then
                SearchByType "TFS", "mce_open_barrier", "GIS_MCE_OPEN_TFS", "12", expname, Eqtid, "MCE BARRIER TFS", r, ""
            End If
            '-----------------------------Search for MCE AIDC-----------------------------------------
            If strtype = cMCEAIDC Then
                SearchByType "AIDC", "mce_open_aidc", "GIS_MCE_OPEN_AIDC", "12", expname, Eqtid, "MCE AIDC", r, ""
            End If
            '-----------------------------Search for MCE CCTC-----------------------------------------
            If strtype = cMCECCTC Then
                SearchByType "CCTC", "mce_open_cctc", "GIS_MCE_OPEN_CCTC", "12", expname, Eqtid, "MCE CCTC", r, ""
            End If
            
            '--------------------------------End Search KPE/MCE Eqt-------------------------
            
            If strtype = "" Or strtype = "Surveillance Camera" Or strtype = "PTZ Camera (FCT)" Or strtype = cWSVPTZ Then
                Screen.MousePointer = vbHourglass
                If strtype = "Surveillance Camera" Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "surveillance_camera", "GIS_PTZ_ATTR")
                ElseIf strtype = "PTZ Camera (FCT)" Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "surveillance_camera", "GIS_ST_FCT_PTZ")
                ElseIf strtype = cWSVPTZ Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "surveillance_camera", "GIS_ST_WSV_PTZ")
                End If
                
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable Surveillance Camera"
                Else
                     'MsgBox "featureLayer is searsched"
                    'Set pDisTable = pFeatLayer
                    Set pFeatcls = pFeatLayer.FeatureClass
                    Set pQFilt = New QueryFilter
                        
                   If expname = "" And Eqtid = "" Then
                        strSQL = ""
                        
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = "EQT_ID Like '%" & LCase(Eqtid) & "%'"
                        
                        If (strtype = "PTZ Camera (FCT)" Or strtype = cWSVPTZ) Then strSQL = "EQT_ID Like '%" & UCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = "EQT_ID Like '*" & LCase(Eqtid) & "*'"
                        
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "EWAY_CODE = " & Val(ewcode)
                        
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & "AND EQT_ID Like '%" & LCase(Eqtid) & "%'"
                           
                        If (strtype = "PTZ Camera (FCT)" Or strtype = cWSVPTZ) Then strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & "AND EQT_ID Like '%" & UCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & "AND EQT_ID Like '*" & LCase(Eqtid) & "*'"
                        
                    End If
                    'If strSQL <> "" Then
                    '    strSQL = "X IS NOT NULL OR Y IS NOT NULL AND " & strSQL
                    'Else
                    '    strSQL = "X IS NOT NULL OR Y IS NOT NULL"
                    'End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.whereClause
                    'DoEvents
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    'DoEvents
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                        'MsgBox "Find pFeat."
                        Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               MsgBox "Can't find SITE_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                           fldstr1 = "PTZ"
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("EWAY_CODE")
                           If lAIndex2 = -1 Then
                              'MsgBox "Can't find GIS_PTZ_ATTR.EWAY_CODE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '-----------------Check searched Eqt-----------------------------
                           If fldstr2 <> "CTE TUNNEL" Then
                                '------------------------Start to write record--------------------
                                If fldstr0 <> "" Then
                                     r.AddNew
                                     r.Fields("EqtID").Value = fldstr0
                                     If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                     If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                                End If
                           End If
                           Set pFeat = pFeatCur.NextFeature
                           'DoEvents
                        Loop
                    End If
                End If
            End If
            'MsgBox "After PTZ, records=" & r.RecordCount
            '-----------------------For det/vtr Camera----------------------------------------
            If strtype = "Detection Camera" Or strtype = "DET Camera (FCT)" Or strtype = cWSVDET Then
                Screen.MousePointer = vbHourglass
                If strtype = "Detection Camera" Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "detection_camera", "GIS_FELS_TRAFFIC_ATTR")
                ElseIf strtype = "DET Camera (FCT)" Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "detection_camera", "GIS_ST_FCT_CAMERA")
                ElseIf strtype = cWSVDET Then
                    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "detection_camera", "GIS_ST_WSV_CAMERA")
                End If
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable Detection Camera"
                Else
                    'MsgBox "featureLayer is searsched"
                    'Set pDisTable = pFeatLayer
                    Set pFeatcls = pFeatLayer.FeatureClass
                    Set pQFilt = New QueryFilter
                        
                    If expname = "" And Eqtid = "" Then
                        strSQL = ""
                        
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = "EQT_ID Like '%" & LCase(Eqtid) & "%'"
                        If (strtype = "DET Camera (FCT)" Or strtype = cWSVDET) Then strSQL = "EQT_ID Like '%" & UCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = "EQT_ID Like '*" & LCase(Eqtid) & "*'"
                    ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "EWAY_CODE = " & Val(ewcode)
                        
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & " AND EQT_ID Like '%" & LCase(Eqtid) & "%'"
                           
                        If (strtype = "DET Camera (FCT)" Or strtype = cWSVDET) Then strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & " AND EQT_ID Like '%" & UCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & " AND EQT_ID Like '*" & LCase(Eqtid) & "*'"
                    End If
                    'If strSQL <> "" Then
                    '    strSQL = "(EQT_TYPE = 'det' OR EQT_TYPE = 'vtr')  AND ZONE_ID <> 0 AND ( EQT_ID NOT LIKE '%b')" & strSQL
                    'Else
                    '    strSQL = "(EQT_TYPE = 'det' OR EQT_TYPE = 'vtr')  AND ZONE_ID <> 0 AND ( EQT_ID NOT LIKE '%b')"
                    'End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.WhereClause
                    'DoEvents
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    'DoEvents
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                        'MsgBox "Find pFeat."
                        Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find SITE_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           
                           lAIndex1 = pFeat.Fields.FindField("EQT_TYPE")
                           If lAIndex1 = -1 Then
                               'MsgBox "Can't find EQT_TYPE field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = CStr(pFeat.Value(lAIndex1))
                           'MsgBox "fldstr0=" & fldstr0
                           'MsgBox "fldstr0=" & fldstr0
                           'fldstr1 = "DET"
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("EWAY_CODE")
                           If lAIndex2 = -1 Then
                              'MsgBox "Can't find GIS_PTZ_ATTR.EWAY_CODE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '----------------------Check Eqt in this layer---------------------
                           If fldstr2 <> "CTE TUNNEL" And Right(fldstr0, 1) <> "b" Then
                                If (LCase(fldstr1) = "det" Or LCase(fldstr1) = "vtr" Or LCase(fldstr1) = "dtt") Then
                                    '---------------Start to write record---------------'
                                    If fldstr0 <> "" Then
                                         r.AddNew
                                         r.Fields("EqtID").Value = fldstr0
                                         r.Fields("TYPE").Value = fldstr1
                                         If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                                    End If
                                End If
                           End If
                                                    
                           Set pFeat = pFeatCur.NextFeature
                           'DoEvents
                        Loop
                    End If
                End If
            End If
            'MsgBox "After Det, records=" & r.RecordCount
            '---------------Search for SOS--------------------------------------------
            If strtype = "SOS" Then
                Screen.MousePointer = vbHourglass
                Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "others", "GIS_SOS_ATTR")
                If (pFeatLayer Is Nothing) Then
                    MsgBox "Please enable OTHERS: SOS"
                Else
                    'MsgBox "SOS featureLayer is searsched"
                    'Set pDisTable = pFeatLayer
                    Set pFeatcls = pFeatLayer.FeatureClass
                    Set pQFilt = New QueryFilter
                        
                    If expname = "" And Eqtid = "" Then
                        strSQL = ""
                    ElseIf expname = "" And Eqtid <> "" Then
                        strSQL = "EQT_ID Like '%" & LCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = "EQT_ID Like '*" & LCase(Eqtid) & "*'"
                   ElseIf expname <> "" And Eqtid = "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "EWAY_CODE = " & Val(ewcode)
                        
                    ElseIf expname <> "" And Eqtid <> "" Then
                        ewcode = EWayCode(expname)
                        strSQL = "EWAY_CODE = " & Val(ewcode) _
                           & " AND EQT_ID Like '%" & LCase(Eqtid) & "%'"
                        'If gfallback_flag Then strSQL = "EWAY_CODE = " & Val(ewcode) _
                            & " AND EQT_ID Like '*" & LCase(Eqtid) & "*'"
                    End If
                    'If strSQL <> "" Then
                    '    strSQL = "X IS NOT NULL OR Y IS NOT NULL AND " & strSQL
                    'Else
                    '    strSQL = "X IS NOT NULL OR Y IS NOT NULL"
                    'End If
                    pQFilt.whereClause = strSQL
                    'MsgBox pQFilt.WhereClause
                    'DoEvents
                    Set pFeatCur = Nothing
                    Set pFeatCur = pFeatcls.Search(pQFilt, False)
                    'DoEvents
                    Set pFeat = pFeatCur.NextFeature
                    If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                       Do While Not pFeat Is Nothing
                           'DoEvents
                           fldstr0 = ""
                           fldstr1 = ""
                           fldstr2 = ""
                             
                           lAIndex0 = pFeat.Fields.FindField("EQT_ID")
                           If lAIndex0 = -1 Then
                               'MsgBox "Can't find SITE_ID field"
                               dlgSearch.resultLabel.Caption = "No results found."
                               Screen.MousePointer = vbNormal
                               r.Close
                               Set r = Nothing
                               Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                           'MsgBox "fldstr0=" & fldstr0
                           fldstr1 = "SOS"
                           'MsgBox "fldstr1=" & fldstr1
                           lAIndex2 = pFeat.Fields.FindField("EWAY_CODE")
                           If lAIndex2 = -1 Then
                              'MsgBox "Can't find GIS_PTZ_ATTR.EWAY_CODE field"
                              dlgSearch.resultLabel.Caption = "No results found."
                              Screen.MousePointer = vbNormal
                              r.Close
                              Set r = Nothing
                              Exit Sub
                           End If
                           If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
                           'MsgBox "fldstr2=" & fldstr2
                           '------------------------Start to write record--------------------
                            If fldstr2 <> "CTE TUNNEL" Then
                                If fldstr0 <> "" Then
                                     r.AddNew
                                     r.Fields("EqtID").Value = fldstr0
                                     If fldstr1 <> "" Then r.Fields("TYPE").Value = fldstr1
                                     If fldstr2 <> "" Then r.Fields("RNAME").Value = fldstr2
                                End If
                            End If
                            
                           Set pFeat = pFeatCur.NextFeature
                           'DoEvents
                        Loop
                    End If
                End If
            End If
            'MsgBox "After SOS, records=" & r.RecordCount
            If r.RecordCount = 0 Then
               resultLabel.Caption = "No results found."
               r.Close
               Set r = Nothing
               Screen.MousePointer = vbNormal
               Exit Sub
            Else
               resultLabel.Caption = "Total " & r.RecordCount & " results found."
            End If
            'MsgBox "Step1"
            r.MoveFirst
            While Not r.EOF
                'DoEvents
                If Not IsNull(r!Eqtid) Then
                    Set itmX = ListView1.ListItems.Add(, , r!Eqtid)
                    itmX.SubItems(1) = CStr(r!Type)
                    itmX.SubItems(2) = CStr(r!rname)
                End If
                r.MoveNext
            Wend
            'MsgBox "Step2"
            Sorting ListView1.ColumnHeaders.item(1)
            HighLightGridRow 1
            ListView1.Refresh
            r.Close
            Set r = Nothing
            Screen.MousePointer = vbNormal
                        
        Case 3
            Dim irid As String
            Dim irtype As String
            Dim stime As String
            Dim etime As String
            Call initial_tab3
            
            irid = Trim(dlgSearch.elsText.text)
            'MsgBox "irid=" & irid
            If Not IsNumeric(irid) And irid <> "" Then
               dlgSearch.resultLabel.Caption = "No results found."
               Exit Sub
            End If
            
            If (Trim(dlgSearch.etypeCombo.text)) <> "" Then
                irtype = IrTCode(Trim(dlgSearch.etypeCombo.text))
            Else
                irtype = ""
            End If
            'MsgBox "irtype=" & irtype
            stime = Trim(dlgSearch.stimeLabel1.Caption)
            'MsgBox "stime=" & stime
            etime = Trim(dlgSearch.etimeLabel1.Caption)
            'MsgBox "etime=" & etime
            
            If irtype = "" And irid = "" And stime = "" And etime = "" Then
                dlgSearch.resultLabel.Caption = "No results found."
                Exit Sub
            End If
            Set r = New ADOR.Recordset
            r.Fields.Append "IRID", adVarChar, 50
            r.Fields.Append "IR_TYPE", adVarChar, 50
            r.Fields.Append "STIME", adVarChar, 50
            r.Fields.Append "ETIME", adVarChar, 50
            r.CursorType = adOpenDynamic
            r.Open
            
            Screen.MousePointer = vbHourglass
            Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, "ir_display", "IR Events")
            If (pFeatLayer Is Nothing) Then
                MsgBox "Please enable IR"
            Else
                'MsgBox "featureLayer is searsched"
                'Set pDisTable = pFeatLayer
                'Set pFeatcls = pDisTable.DisplayTable
                Set pFeatcls = pFeatLayer.FeatureClass
                Set pQFilt = New QueryFilter
                If irid = "" Then
                    If irtype = "" And stime = "" And etime <> "" Then
                        strSQL = "END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                    ElseIf irtype = "" And stime <> "" And etime = "" Then
                        strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))"
                    ElseIf irtype = "" And stime <> "" And etime <> "" Then
                        strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))" _
                            & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                    ElseIf irtype <> "" And stime = "" And etime = "" Then
                        If irtype = "ALL" Then
                            strSQL = ""
                        Else
                            strSQL = "TYPE = " & CInt((irtype))
                        End If
                    ElseIf irtype <> "" And stime = "" And etime <> "" Then
                        If irtype = "ALL" Then
                            strSQL = "END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        Else
                            strSQL = "TYPE = " & CInt((irtype)) _
                                & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        End If
                    ElseIf irtype <> "" And stime <> "" And etime = "" Then
                        If irtype = "ALL" Then
                            strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        Else
                            strSQL = "TYPE = " & CInt((irtype)) _
                                & " AND START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        End If
                    ElseIf irtype <> "" And stime <> "" And etime <> "" Then
                        If irtype = "ALL" Then
                            strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))" _
                            & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        Else
                        strSQL = "TYPE = " & CInt((irtype)) _
                            & "AND START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))" _
                            & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        End If
                    End If
                Else
                    If irtype = "" And stime = "" And etime = "" Then
                        strSQL = ""
                    ElseIf irtype = "" And stime = "" And etime <> "" Then
                        strSQL = "END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                    ElseIf irtype = "" And stime <> "" And etime = "" Then
                        strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))"
                    ElseIf irtype = "" And stime <> "" And etime <> "" Then
                        strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))" _
                            & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                    ElseIf irtype <> "" And stime = "" And etime = "" Then
                        If irtype = "ALL" Then
                            strSQL = ""
                        Else
                            strSQL = "TYPE = " & CInt((irtype))
                        End If
                    ElseIf irtype <> "" And stime = "" And etime <> "" Then
                        If irtype = "ALL" Then
                            strSQL = "END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        Else
                            strSQL = "TYPE = " & CInt((irtype)) _
                                & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        End If
                    ElseIf irtype <> "" And stime <> "" And etime = "" Then
                        If irtype = "ALL" Then
                            strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        Else
                            strSQL = "TYPE = " & CInt((irtype)) _
                                & " AND START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        End If
                    ElseIf irtype <> "" And stime <> "" And etime <> "" Then
                        If irtype = "ALL" Then
                            strSQL = "START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))" _
                                & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        Else
                            strSQL = "TYPE = " & CInt((irtype)) _
                                & " AND START_TIME > " & "(TO_DATE('" & stime & "','DD/MM/YYYY HH:MI:SS AM'))" _
                                & " AND END_TIME < " & "(TO_DATE('" & etime & "','DD/MM/YYYY HH:MI:SS AM'))"
                        End If
                    End If
                    If strSQL <> "" Then
                        strSQL = "IR_ID = " & CLng(irid) & " AND " & strSQL
                    Else
                        strSQL = "IR_ID = " & CLng(irid)
                    End If
                End If
                
                pQFilt.whereClause = strSQL
                'MsgBox "WhereClause: " & pQFilt.whereClause
                'DoEvents
                Set pFeatCur = Nothing
                Set pFeatCur = pFeatcls.Search(pQFilt, False)
                'DoEvents
                Set pFeat = pFeatCur.NextFeature
                If Not pFeat Is Nothing Then
                       'MsgBox "Find pFeat."
                    Do While Not pFeat Is Nothing
                       'DoEvents
                       fldstr0 = ""
                       fldstr1 = ""
                       fldstr2 = ""
                            
                       lAIndex0 = pFeat.Fields.FindField("IR_ID")
                       If lAIndex0 = -1 Then
                           'MsgBox "Can't find IR Events: IR_ID field"
                           dlgSearch.resultLabel.Caption = "No results found."
                           Screen.MousePointer = vbNormal
                           r.Close
                           Set r = Nothing
                           Exit Sub
                        End If
                        If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
                        'MsgBox "fldstr0=" & fldstr0
                        lAIndex1 = pFeat.Fields.FindField("TYPE")
                        If lAIndex1 = -1 Then
                           'MsgBox "Can't find IR Events: TYPE field"
                           dlgSearch.resultLabel.Caption = "No results found."
                           Screen.MousePointer = vbNormal
                           r.Close
                           Set r = Nothing
                           Exit Sub
                        End If
                        If Not IsNull(pFeat.Value(lAIndex1)) Then fldstr1 = CStr(pFeat.Value(lAIndex1))
                        fldstr1 = IrCode_To_String(fldstr1)
                        'MsgBox "fldstr1=" & fldstr1
                        
                        lAIndex2 = pFeat.Fields.FindField("START_TIME")
                        If lAIndex2 = -1 Then
                           'MsgBox "Can't find IR Events: START_TIME field"
                           dlgSearch.resultLabel.Caption = "No results found."
                           Screen.MousePointer = vbNormal
                           r.Close
                           Set r = Nothing
                           Exit Sub
                        End If
                        If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = CStr(pFeat.Value(lAIndex2))
                        'MsgBox "fldstr2=" & fldstr2
                        lAIndex3 = pFeat.Fields.FindField("END_TIME")
                        If lAIndex3 = -1 Then
                           'MsgBox "Can't find IR Events: END_TIME field"
                           dlgSearch.resultLabel.Caption = "No results found."
                           Screen.MousePointer = vbNormal
                           r.Close
                           Set r = Nothing
                           Exit Sub
                        End If
                        If Not IsNull(pFeat.Value(lAIndex3)) Then fldstr3 = CStr(pFeat.Value(lAIndex3))
                        'MsgBox "fldstr3=" & fldstr3
                        'MsgBox "fldstr3=" & DateValue(fldstr3)
                        'MsgBox "Default=" & DateValue("1970/ 1/ 1")
                        If (DateValue(fldstr2) <= DateValue("1970/ 1/ 1")) Then
                            fldstr2 = " "
                        End If
                        If (DateValue(fldstr3) <= DateValue("1970/ 1/ 1")) Then
                            fldstr3 = " "
                        End If
                        '------------------------Start to write record--------------------
                        If fldstr0 <> "" Then
                           r.AddNew
                           r.Fields("IRID").Value = fldstr0
                           If fldstr1 <> "" Then r.Fields("IR_TYPE").Value = fldstr1
                           If fldstr2 <> "" Then r.Fields("STIME").Value = fldstr2
                           If fldstr3 <> "" Then r.Fields("ETIME").Value = fldstr3
                        End If
                        Set pFeat = pFeatCur.NextFeature
                    Loop
                End If
            End If
            
            If r.RecordCount = 0 Then
               resultLabel.Caption = "No results found."
               r.Close
               Set r = Nothing
               Screen.MousePointer = vbNormal
               Exit Sub
            Else
               resultLabel.Caption = "Total " & r.RecordCount & " results found."
            End If
            'MsgBox "Step1"
            r.MoveFirst
            
            While Not r.EOF
                'DoEvents
                If Not IsNull(r!irid) Then
                    Set itmX = ListView1.ListItems.Add(, , r!irid)
                    itmX.SubItems(1) = CStr(r!IR_TYPE)
                    itmX.SubItems(2) = CStr(r!stime)
                    itmX.SubItems(3) = CStr(r!etime)
                End If
                r.MoveNext
            Wend
            'MsgBox "Step2"
            Sorting ListView1.ColumnHeaders.item(1)
            HighLightGridRow 1
            ListView1.Refresh
            r.Close
            Set r = Nothing
            Screen.MousePointer = vbNormal
     
    End Select
    
     Call gLogMsgHandler("Finish Running Search Command in searcg Dlg.")
    Exit Sub
ErrorHandler:
  'MsgBox "frmdlgSearch: searchCmd_Click- " & Err.Description
   Call gErrorHandler("Search.SearchCmd - ", Err.Description)
  Resume Next
End Sub

Private Sub SSTab1_Click(PreviousTab As Integer)
On Error GoTo ErrorHandler
    Select Case dlgSearch.SSTab1.Tab
        Case 0
            Call initial_tab01
            dlgSearch.expOption.Value = True
            dlgSearch.artOption.Value = False
            dlgSearch.kmLabel.Visible = True
            dlgSearch.kmText.Visible = True
            dlgSearch.nameCombo.Visible = True
           
            With dlgSearch.nameCombo
                .Clear
                .AddItem cAYEname                  '0
                .AddItem cBKEname
                .AddItem cCTEname
                .AddItem cECPname
                .AddItem cKJEname
                .AddItem cPIEname
                .AddItem cSLEname
                .AddItem cTPEname
                .AddItem cKPEname
                .AddItem cMCEname                   '9
                .ListIndex = 0
            End With
            dlgSearch.nameText.Visible = False
            dlgSearch.nameText.text = ""
           
        Case 1
            Call initial_tab1
            dlgSearch.junOption.Value = True
            dlgSearch.cbOption.Value = False
            dlgSearch.jcamOption.Value = False
            dlgSearch.idText.text = ""
        Case 2
            Call initial_tab2
            With dlgSearch.rnameCmb
                .Clear
'                .AddItem "AYER RAJAH EXPRESSWAY"    '0
'                .AddItem "BUKIT TIMAH EXPRESSWAY"   '1
'                .AddItem "CENTRAL EXPRESSWAY"       '2
'                .AddItem "EAST COAST PARKWAY"       '3
'                .AddItem "KRANJI EXPRESSWAY"        '4
'                .AddItem "PAN ISLAND EXPRESSWAY"    '5
'                .AddItem "SELETAR EXPRESSWAY"       '6
'                .AddItem "TAMPINES EXPRESSWAY"      '7
'                .AddItem "KPE EXPRESSWAY"           '8
                .AddItem cAYEname                   '0
                .AddItem cBKEname                   '1
                .AddItem cCTEname                   '2
                .AddItem cECPname                   '3
                .AddItem cKJEname                   '4
                .AddItem cPIEname                   '5
                .AddItem cSLEname                   '6
                .AddItem cTPEname                   '7
                .AddItem cKPEname                   '8
                .AddItem cMCEname                   '9
                .AddItem "CTE TUNNEL"               '10
                .AddItem "FCT TUNNEL"               '11
                .AddItem cWSVTUN                    '12
                .AddItem "Others..."                '13
                .AddItem cCorr50name                '14
                .AddItem cCorr51name                '15
                .AddItem cCorr52name                '16
                .AddItem cCorr53name                '17
                .AddItem cCorr54name                '18
                .AddItem cCorr55name                '19
                .AddItem cCorr56name                '20
                .AddItem cCorr57name                '21
                .AddItem cCorr58name                '22
                .AddItem cCorr59name                '23
                '.ListIndex = 0
            End With
            With dlgSearch.typeCombo
                .Clear
                .AddItem "TID"
                .AddItem "TTD"
                .AddItem "TSD"
                .AddItem "TED"
                .AddItem "TMD (CTE)"
                .AddItem "TMD (FCT)"
                .AddItem "Surveillance Camera"
                .AddItem "Detection Camera"
                .AddItem "PTZ Camera (FCT)"
                .AddItem "DET Camera (FCT)"
                .AddItem "AVMS (FCT)"
                .AddItem "TIP"
                .AddItem "TTP"
                .AddItem "TSP"
                .AddItem "TEP"
                .AddItem "TIC"
                '**KPE
                .AddItem "AVMS (KPE)"
                .AddItem "EVMS"
                .AddItem "TVMS"
                .AddItem "TLED"
                .AddItem "VSL"
                .AddItem "TID (KPE)"
                .AddItem "BARRIER"
                .AddItem "TFS"
                .AddItem "AIDC"
                .AddItem "CCTC"
                '**MCE
                .AddItem cMCEAVMS
                .AddItem cMCEEVMS
                .AddItem cMCEMVMS
                .AddItem cMCETCL
                .AddItem cMCEVSL
                .AddItem cMCETID
                .AddItem cMCEBarrier
                .AddItem cMCETFS
                .AddItem cMCEAIDC
                .AddItem cMCECCTC
                '**
                .AddItem "NLTS"
                .AddItem "NES"
                .AddItem "ERS"
                .AddItem cEAAVMS
                .AddItem cPGAVMS
                .AddItem cEADCAM
                .AddItem cEASCAM
                .ListIndex = 0
            End With
            dlgSearch.deviceText.text = ""
            
        Case 3
            Call initial_tab3
            With dlgSearch.etypeCombo
                .Clear
                .AddItem "ACCIDENT"
                .AddItem "ROAD WORKS"
                .AddItem "VEHICLE BREAKDOWN"
                .AddItem "UNATTENDED VEHICLE"
                .AddItem "OBSTACLE"
                .AddItem "HEAVY TRAFFIC"
                .AddItem "ROAD BLOCK"
                .AddItem "DIVERSION"
                .AddItem "MISC"
                .AddItem "WEATHER"
                .AddItem "FIRE"
                .AddItem "PLANT FAILURE"
                .AddItem "REVERSE FLOW"
                .AddItem "ALL"
                '.ListIndex = 0
            End With
            'dlgSearch.stimeLabel1.Caption = Format(Now, "dd/mm/yyyy Hh:Nn")
            'dlgSearch.stimeLabel1.Caption = Format(Now, "dd/mm/yyyy hh:mm:ss AM/PM")
            dlgSearch.stimeLabel1.Caption = ""
            dlgSearch.etimeLabel1.Caption = ""
            irPicture1.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\b.bmp")
            irPicture2.Picture = LoadPicture("C:\tt0103\GIS\Res\CmdIcon\b.bmp")
            dlgSearch.elsText.text = ""
    End Select
    Exit Sub
ErrorHandler:
    Screen.MousePointer = vbNormal
    'MsgBox "frmdlgSearch: SSTab1_Click- " & Err.Description
    Resume Next
End Sub
Private Function initial_tab0()
On Error Resume Next
    Dim myArray As Variant
    'myArray = Array("Road Name", "Category")
    myArray = Array("Road Name")
    
    With ListView1.ColumnHeaders
        .Clear
        .Add , , myArray(0), ListView1.Width - 500
        '.Add , , myArray(1), ListView1.Width / 2 - 500
    End With
    With ListView1
        .View = lvwReport
        .FullRowSelect = True
        .HideSelection = False
        .ListItems.Clear
        .Refresh
    End With
End Function
Private Function initial_tab01()
On Error Resume Next
    Dim myArray As Variant
   
    'DoEvents
    myArray = Array("Link ID", "Road Name", "FromPoint KM", "ToPoint KM", "Direction")
    
    With ListView1.ColumnHeaders
        .Clear
        .Add , , myArray(0), ListView1.Width \ 5 - 300
        .Add , , myArray(1), ListView1.Width \ 5
        .Add , , myArray(2), ListView1.Width \ 5 + 150
        .Add , , myArray(3), ListView1.Width \ 5
        .Add , , myArray(4), ListView1.Width \ 5 - 50
    End With
    With ListView1
        .View = lvwReport
        .FullRowSelect = True
        .HideSelection = False
        .ListItems.Clear
        .Refresh
    End With
    'DoEvents
End Function
Private Function initial_tab1()
On Error Resume Next
    Dim myArray As Variant
   
    myArray = Array("Site ID", "Control Box No.")
    
    With ListView1.ColumnHeaders
        .Clear
        .Add , , myArray(0), ListView1.Width / 2
        .Add , , myArray(1), ListView1.Width / 2 - 500
    End With
    With ListView1
        .View = lvwReport
        .FullRowSelect = True
        .HideSelection = False
        .ListItems.Clear
        .Refresh
    End With
        
End Function
Private Function initial_tab11()
On Error Resume Next
    Dim myArray As Variant
   
    'DoEvents
    myArray = Array("Camera ID", "Zone ID")
    
    With ListView1.ColumnHeaders
        .Clear
        .Add , , myArray(0), ListView1.Width / 2
        .Add , , myArray(1), ListView1.Width / 2 - 500
    End With
    With ListView1
        .View = lvwReport
        .FullRowSelect = True
        .HideSelection = False
        .ListItems.Clear
        .Refresh
    End With
    'DoEvents
End Function
Private Function initial_tab2()
On Error Resume Next
    Dim myArray As Variant
   
    myArray = Array("Equipment ID", "Type", "Road Name")
    With ListView1.ColumnHeaders
        .Clear
        .Add , , myArray(0), ListView1.Width / 3
        .Add , , myArray(1), ListView1.Width / 6
        .Add , , myArray(2), ListView1.Width / 2 - 500
    End With
    With ListView1
        .View = lvwReport
        .FullRowSelect = True
        .HideSelection = False
        .ListItems.Clear
        .Refresh
    End With
    
End Function
Private Function initial_tab3()
On Error Resume Next
    Dim myArray As Variant
   
    myArray = Array("IR ID", "IR Type", "Start Time", "End Time")
    With ListView1.ColumnHeaders
        .Clear
        .Add , , myArray(0), ListView1.Width / 6
        .Add , , myArray(1), ListView1.Width / 6
        .Add , , myArray(2), ListView1.Width / 3 - 200
        .Add , , myArray(3), ListView1.Width / 3 - 200
    End With
    With ListView1
        .View = lvwReport
        .FullRowSelect = True
        .HideSelection = False
        .ListItems.Clear
        .Refresh
    End With
    
End Function
Private Sub HighLightGridRow(iRow As Integer)
On Error Resume Next
   'DoEvents
   ListView1.SelectedItem = ListView1.ListItems(iRow)
   ListView1.SetFocus
   'DoEvents
End Sub
Private Sub Sorting(ByVal ColumnHeader As MSComctlLib.ColumnHeader)
On Error Resume Next
   Dim l As Long
   Dim strFormat As String
   Dim strData() As String
   Dim lngIndex As Long
    
   With ListView1
       .SortOrder = lvwAscending
       '.SortOrder = lvwDescending
       .SortKey = ColumnHeader.SubItemIndex
       '.Sorted = True
   End With
   
   If ColumnHeader.text = "IR ID" Then
        lngIndex = ColumnHeader.Index - 1
        strFormat = String(30, "0") & "." & String(30, "0")
        With ListView1.ListItems
            If (lngIndex > 0) Then
                For l = 1 To .Count
                    'DoEvents
                    With .item(l).ListSubItems(lngIndex)
                        .Tag = .text & Chr$(0) & .Tag
                        If IsNumeric(.text) Then
                            If CDbl(.text) >= 0 Then
                                .text = Format(CDbl(.text), _
                                    strFormat)
                            Else
                                .text = "&" & InvNumber( _
                                    Format(0 - CDbl(.text), _
                                    strFormat))
                            End If
                        Else
                            .text = ""
                        End If
                    End With
                Next l
            Else
                For l = 1 To .Count
                    'DoEvents
                    With .item(l)
                        .Tag = .text & Chr$(0) & .Tag
                        If IsNumeric(.text) Then
                            If CDbl(.text) >= 0 Then
                                .text = Format(CDbl(.text), _
                                    strFormat)
                            Else
                                .text = "&" & InvNumber( _
                                    Format(0 - CDbl(.text), _
                                    strFormat))
                            End If
                        Else
                            .text = ""
                        End If
                    End With
                Next l
            End If
        End With
        ListView1.Sorted = True
        
        With ListView1.ListItems
                If (lngIndex > 0) Then
                    For l = 1 To .Count
                        'DoEvents
                        With .item(l).ListSubItems(lngIndex)
                            strData = Split(.Tag, Chr$(0))
                            .text = strData(0)
                            .Tag = strData(1)
                        End With
                    Next l
                Else
                    For l = 1 To .Count
                        'DoEvents
                        With .item(l)
                            strData = Split(.Tag, Chr$(0))
                            .text = strData(0)
                            .Tag = strData(1)
                        End With
                    Next l
                End If
        End With
   Else
        ListView1.Sorted = True
   End If
End Sub

Private Function cmp_roadname(r As ADOR.Recordset, cmpstr As String) As Boolean
On Error GoTo ErrorHandler
    cmp_roadname = False
    r.MoveFirst
    While Not r.EOF
        'DoEvents
        'MsgBox "r!RoadName=" & r!RoadName
        If cmpstr = r!roadname Then
            cmp_roadname = True
            Exit Function
        Else
            r.MoveNext
        End If
    Wend
    Exit Function
ErrorHandler:
  'MsgBox "frmdlgSearch: SSTab1_Click- " & Err.Description
  cmp_roadname = False
  Resume Next
End Function

Private Sub stimeLabel1_Click()
On Error Resume Next
    Dim pT As POINTAPI, lresult As Long
    lresult = GetCursorPos(pT)
    frmtimeset.Left = pT.X * Screen.TwipsPerPixelX + 50
    frmtimeset.Top = pT.Y * Screen.TwipsPerPixelY + 50
    frmtimeset.Ctrflag = False
    frmtimeset.Show vbModal
End Sub

Private Sub typeCombo_Click()
    'MsgBox "Clicked"
    'With dlgSearch.typeCombo
    '      .Clear
    '      .AddItem "TED"
    '      .AddItem "TMD"
    'End With
End Sub

Private Sub SearchByType(strEqtType As String, strGrpName As String, strLyrName As String, strExpCode As String, _
                        strExpName As String, strEqtID As String, strmsg As String, ByRef rr As ADOR.Recordset, _
                        strSharedQuery As String)
On Error GoTo ErrHandler

Dim pQFilt As IQueryFilter
Dim pFeatCur As IFeatureCursor
Dim pFeatcls As IFeatureClass
Dim pFeatLayer As IFeatureLayer
Dim pDisTable As IDisplayTable
'
Dim pFeat As IFeature
Dim lAIndex0 As Long, lAIndex1 As Long, lAIndex2 As Long
Dim fldstr0 As String, fldstr1 As String, fldstr2 As String
Dim strSQL As String

    Screen.MousePointer = vbHourglass
    Set pFeatLayer = Get_pfeatureLayer(m_pApp.Document, strGrpName, strLyrName)
    If (pFeatLayer Is Nothing) Then
        MsgBox "Please enable " & strmsg
    Else
'        MsgBox "featureLayer is searched"
        Set pDisTable = pFeatLayer
        Set pFeatcls = pDisTable.DisplayTable
        Set pQFilt = New QueryFilter
        strSQL = strSharedQuery & "EWAY_CODE = '" & strExpCode & "'"
        If strEqtID <> "" Then
            strSQL = strSQL & " AND " & strSharedQuery & "EQT_ID Like '%" & UCase(strEqtID) & "%'"
        End If
        pQFilt.whereClause = strSQL
'        MsgBox pQFilt.whereClause
        Set pFeatCur = Nothing
        Set pFeatCur = pFeatcls.Search(pQFilt, False)
        Set pFeat = pFeatCur.NextFeature
        If Not pFeat Is Nothing Then
'           MsgBox "Find pFeat."
           Do While Not pFeat Is Nothing
               'DoEvents
               fldstr0 = ""
               fldstr1 = ""
               fldstr2 = ""
                 
               lAIndex0 = pFeat.Fields.FindField(strSharedQuery & "EQT_ID")
               If lAIndex0 = -1 Then
'                   MsgBox "Can't find EQT_ID field"
                   dlgSearch.resultLabel.Caption = "No results found."
                   Screen.MousePointer = vbNormal
                   rr.Close
                   Set rr = Nothing
                   Exit Sub
               End If
               If Not IsNull(pFeat.Value(lAIndex0)) Then fldstr0 = CStr(pFeat.Value(lAIndex0))
               'MsgBox "fldstr0=" & fldstr0
               fldstr1 = strEqtType 'Eqt type value in 2nd column of list view
               'MsgBox "fldstr1=" & fldstr1
               lAIndex2 = pFeat.Fields.FindField(strSharedQuery & "ROADCODE")
               If lAIndex2 = -1 Then
                  dlgSearch.resultLabel.Caption = "No results found."
                  Screen.MousePointer = vbNormal
                  rr.Close
                  Set rr = Nothing
                  Exit Sub
               End If
               If Not IsNull(pFeat.Value(lAIndex2)) Then fldstr2 = EWayName(CStr(pFeat.Value(lAIndex2)))
               'MsgBox "fldstr2=" & fldstr2
               '------------------------Start to write record--------------------
               If fldstr0 <> "" Then
                    rr.AddNew
                    rr.Fields("EqtID").Value = fldstr0
                    If fldstr1 <> "" Then rr.Fields("TYPE").Value = fldstr1
                    If fldstr2 <> "" Then rr.Fields("RNAME").Value = fldstr2
               End If
               Set pFeat = pFeatCur.NextFeature
            Loop
        End If
    End If
Exit Sub
ErrHandler:
MsgBox "SearchByType err : " & Err.Description
End Sub
