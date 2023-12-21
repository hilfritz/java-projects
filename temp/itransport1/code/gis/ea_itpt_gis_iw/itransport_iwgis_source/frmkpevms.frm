VERSION 5.00
Begin VB.Form frmkpevms 
   Appearance      =   0  'Flat
   AutoRedraw      =   -1  'True
   BackColor       =   &H00C0C0C0&
   BorderStyle     =   0  'None
   Caption         =   "KPE VMS Message Display "
   ClientHeight    =   6492
   ClientLeft      =   0
   ClientTop       =   0
   ClientWidth     =   3252
   BeginProperty Font 
      Name            =   "Lucida Console"
      Size            =   6
      Charset         =   0
      Weight          =   400
      Underline       =   0   'False
      Italic          =   0   'False
      Strikethrough   =   0   'False
   EndProperty
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   6492
   ScaleWidth      =   3252
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox vmsPicture11 
      BackColor       =   &H80000002&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      ForeColor       =   &H8000000E&
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   10
      Top             =   5880
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture10 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   9
      Top             =   5280
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture9 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   8
      Top             =   4800
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture8 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   7
      Top             =   4200
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture7 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   6
      Top             =   3600
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture6 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   5
      Top             =   3000
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture5 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   612
      Left            =   0
      ScaleHeight     =   600
      ScaleMode       =   0  'User
      ScaleWidth      =   3252
      TabIndex        =   4
      Top             =   2400
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture4 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   3
      Top             =   1800
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture3 
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   600
      ScaleWidth      =   3252
      TabIndex        =   2
      Top             =   1200
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture2 
      BackColor       =   &H80000006&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   588.235
      ScaleMode       =   0  'User
      ScaleWidth      =   3252
      TabIndex        =   1
      Top             =   600
      Width           =   3252
   End
   Begin VB.PictureBox vmsPicture1 
      BackColor       =   &H80000006&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Height          =   600
      Left            =   0
      ScaleHeight     =   588.235
      ScaleMode       =   0  'User
      ScaleWidth      =   3252
      TabIndex        =   0
      Top             =   0
      Width           =   3252
   End
End
Attribute VB_Name = "frmkpevms"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 05/09/2005
'Form Name:frmkpevms.frm
'Display KPE VMS message of all pages
'--------------------------------------------------------------
Option Explicit
Private Sub Form_Load()
    'Tmdmsgfrm.tmdPicture.AutoRedraw = True
    'Tmdmsgfrm.tmdPicture1.AutoRedraw = True
    frmkpevms.vmsPicture1.AutoRedraw = True
    frmkpevms.vmsPicture2.AutoRedraw = True
    frmkpevms.vmsPicture3.AutoRedraw = True
    frmkpevms.vmsPicture4.AutoRedraw = True
    frmkpevms.vmsPicture5.AutoRedraw = True
    frmkpevms.vmsPicture6.AutoRedraw = True
    frmkpevms.vmsPicture7.AutoRedraw = True
    frmkpevms.vmsPicture8.AutoRedraw = True
    frmkpevms.vmsPicture9.AutoRedraw = True
    frmkpevms.vmsPicture10.AutoRedraw = True
    
    
End Sub
'Set ten pages message's display for KPE Tunnel VMS
Public Sub render_avmspicture(picfile1 As String, picfile2 As String, picfile3 As String, Optional picfile4 As String, Optional picfile5 As String, _
    Optional picfile6 As String, Optional picfile7 As String, Optional picfile8 As String, Optional picfile9 As String, Optional picfile10 As String)
On Error GoTo ErrorH
'    MsgBox picfile1 = " & picfile1"
'    MsgBox picfile2 = " & picfile2"
'    MsgBox picfile3 = " & picfile3"
    
    If Not IsNull(picfile1) And picfile1 <> "" Then vmsPicture1.Picture = LoadPicture(picfile1)
    If Not IsNull(picfile2) And picfile2 <> "" Then vmsPicture2.Picture = LoadPicture(picfile2)
    If Not IsNull(picfile3) And picfile3 <> "" Then vmsPicture3.Picture = LoadPicture(picfile3)
    
    If IsMissing(picfile4) Then Exit Sub
    If Not IsNull(picfile4) And picfile4 <> "" Then vmsPicture4.Picture = LoadPicture(picfile4)
    
    If IsMissing(picfile5) Then Exit Sub
    If Not IsNull(picfile5) And picfile5 <> "" Then vmsPicture5.Picture = LoadPicture(picfile5)
    
    If IsMissing(picfile6) Then Exit Sub
    If Not IsNull(picfile6) And picfile6 <> "" Then vmsPicture6.Picture = LoadPicture(picfile6)
    
    If IsMissing(picfile7) Then Exit Sub
    If Not IsNull(picfile7) And picfile7 <> "" Then vmsPicture7.Picture = LoadPicture(picfile7)
    
    If IsMissing(picfile8) Then Exit Sub
    If Not IsNull(picfile8) And picfile8 <> "" Then vmsPicture8.Picture = LoadPicture(picfile8)
    
    If IsMissing(picfile9) Then Exit Sub
    If Not IsNull(picfile9) And picfile9 <> "" Then vmsPicture9.Picture = LoadPicture(picfile9)
    
    If IsMissing(picfile10) Then Exit Sub
    If Not IsNull(picfile10) And picfile10 <> "" Then vmsPicture10.Picture = LoadPicture(picfile10)
    
ErrorH:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub
Public Sub render_avmstext(picflag As Boolean, page1 As String, page2 As String, page3 As String, Optional page4 As String, Optional page5 As String, _
    Optional page6 As String, Optional page7 As String, Optional page8 As String, Optional page9 As String, Optional page10 As String)
    
    End Sub
Public Sub render_vmstext(picflag As Boolean, page1 As Variant, Optional page2 As Variant, Optional page3 As Variant, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String, txt1 As String, txt2 As String, txt3 As String
    strdot = "................."
    If picflag Then strdot = "........................"
    'strdot = "----------------------------------"
    vmsPicture1.Visible = False
    vmsPicture2.Visible = False
    vmsPicture3.Visible = False
    vmsPicture4.Visible = False
    vmsPicture5.Visible = False
    vmsPicture6.Visible = False
    vmsPicture7.Visible = False
    vmsPicture8.Visible = False
    vmsPicture9.Visible = False
    vmsPicture10.Visible = False
    
    vmsPicture1.Cls
    vmsPicture1.FontSize = 7
    vmsPicture1.ForeColor = RGB(0, 255, 0)
    Call Enterprete_OnePageMsg(picflag, page1, txt1, txt2, txt3)
    'vmsPicture1.Top = 0
    vmsPicture1.Height = vmsPicture1.TextHeight(txt1) + vmsPicture1.TextHeight(txt2) _
        + vmsPicture1.TextHeight(txt3) + vmsPicture1.TextHeight(strdot)
    'MsgBox "ph11=" & vmsPicture1.Height
    'If picflag Then vmsPicture1.Height = vmsPicture1.Height + 3 * vmsPicture1.TextHeight(strdot)
    vmsPicture1.Width = vmsPicture1.TextWidth(strdot)
    Call Display_OnePage(picflag, vmsPicture1, txt1, txt2, txt3)
    
    If IsMissing(page2) Then Exit Sub
    'vmsPicture1.Height = vmsPicture1.Height + vmsPicture1.TextHeight(strdot)
    'MsgBox "ph12=" & vmsPicture1.Height
    vmsPicture1.CurrentX = 0
    vmsPicture1.CurrentY = vmsPicture1.TextHeight(txt1) + vmsPicture1.TextHeight(txt2) + vmsPicture1.TextHeight(txt3)
    'If picflag Then vmsPicture1.CurrentY = vmsPicture1.CurrentY + 3 * vmsPicture1.TextHeight(strdot)
    vmsPicture1.Print strdot
    'vmsPicture1.Visible = True
    
    vmsPicture2.Cls
    vmsPicture2.FontSize = 7
    vmsPicture2.ForeColor = RGB(0, 255, 0)
    'vmsPicture2.Top = vmsPicture1.Height
    Call Enterprete_OnePageMsg(picflag, page2, txt1, txt2, txt3)
    vmsPicture2.Height = vmsPicture2.TextHeight(txt1) + vmsPicture2.TextHeight(txt2) _
        + vmsPicture2.TextHeight(txt3) + vmsPicture2.TextHeight(strdot) + 10
    'If picflag Then vmsPicture2.Height = vmsPicture2.Height + 3 * vmsPicture2.TextHeight(strdot)
    vmsPicture2.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture2, txt1, txt2, txt3)
    
    If IsMissing(page3) Then Exit Sub
    'vmsPicture2.Height = vmsPicture2.Height + vmsPicture2.TextHeight(strdot)
    vmsPicture2.CurrentX = 0
    vmsPicture2.CurrentY = vmsPicture2.TextHeight(txt1) + vmsPicture2.TextHeight(txt2) + vmsPicture2.TextHeight(txt3)
    'If picflag Then vmsPicture2.CurrentY = vmsPicture2.CurrentY + 3 * vmsPicture2.TextHeight(strdot)
    vmsPicture2.Print strdot
    'vmsPicture2.Visible = True
    
    vmsPicture3.Cls
    vmsPicture3.FontSize = 7
    vmsPicture3.ForeColor = RGB(0, 255, 0)
    'vmsPicture3.Top = vmsPicture1.Height + vmsPicture2.Height
    Call Enterprete_OnePageMsg(picflag, page3, txt1, txt2, txt3)
    vmsPicture3.Height = vmsPicture3.TextHeight(txt1) + vmsPicture3.TextHeight(txt2) _
        + vmsPicture3.TextHeight(txt3) + vmsPicture3.TextHeight(strdot)
    'If picflag Then vmsPicture3.Height = vmsPicture3.Height + 3 * vmsPicture3.TextHeight(strdot)
    'MsgBox "ph31=" & vmsPicture3.Height
    vmsPicture3.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture3, txt1, txt2, txt3)
    'vmsPicture3.Visible = True
    'MsgBox "ph1=" & vmsPicture1.Height & "ph2=" & vmsPicture2.Height & "ph3=" & vmsPicture3.Height
    'vmsPicture3.Height = vmsPicture3.Height + vmsPicture3.TextHeight(strdot)
    If IsMissing(page4) Then
         'MsgBox "Message page4 is missing"
         Exit Sub
    Else
        'MsgBox "page4 is not missing"
        'vmsPicture3.Height = vmsPicture3.Height + vmsPicture3.TextHeight(strdot)
        'MsgBox "ph32=" & vmsPicture3.Height
        vmsPicture3.CurrentX = 0
        vmsPicture3.CurrentY = vmsPicture3.TextHeight(txt1) + vmsPicture3.TextHeight(txt2) + vmsPicture3.TextHeight(txt3)
        'If picflag Then vmsPicture3.CurrentY = vmsPicture3.CurrentY + 3 * vmsPicture3.TextHeight(strdot)
        vmsPicture3.Print strdot
        
        vmsPicture4.Cls
        vmsPicture4.FontSize = 7
        vmsPicture4.ForeColor = RGB(0, 255, 0)
        'vmsPicture4.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height
        Call Enterprete_OnePageMsg(picflag, page4, txt1, txt2, txt3)
        vmsPicture4.Height = vmsPicture4.TextHeight(txt1) + vmsPicture4.TextHeight(txt2) _
            + vmsPicture4.TextHeight(txt3) + vmsPicture4.TextHeight(strdot)
        'If picflag Then vmsPicture4.Height = vmsPicture4.Height + 3 * vmsPicture4.TextHeight(strdot)
        vmsPicture4.Width = vmsPicture1.Width
        Call Display_OnePage(picflag, vmsPicture4, txt1, txt2, txt3)
        'vmsPicture4.Visible = True
    End If
    If IsMissing(page5) Then Exit Sub
    'vmsPicture4.Height = vmsPicture4.Height + vmsPicture4.TextHeight(strdot)
    vmsPicture4.CurrentX = 0
    vmsPicture4.CurrentY = vmsPicture4.TextHeight(txt1) + vmsPicture4.TextHeight(txt2) + vmsPicture4.TextHeight(txt3)
    'If picflag Then vmsPicture4.CurrentY = vmsPicture4.CurrentY + 3 * vmsPicture4.TextHeight(strdot)
    vmsPicture4.Print strdot
    
    vmsPicture5.Cls
    vmsPicture5.FontSize = 7
    vmsPicture5.ForeColor = RGB(0, 255, 0)
    'vmsPicture5.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height
    Call Enterprete_OnePageMsg(picflag, page5, txt1, txt2, txt3)
    vmsPicture5.Height = vmsPicture5.TextHeight(txt1) + vmsPicture5.TextHeight(txt2) _
        + vmsPicture5.TextHeight(txt3) + vmsPicture5.TextHeight(strdot)
    'If picflag Then vmsPicture5.Height = vmsPicture5.Height + 3 * vmsPicture5.TextHeight(strdot)
    'MsgBox "ph51=" & vmsPicture5.Height
    vmsPicture5.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture5, txt1, txt2, txt3)
    'vmsPicture5.Visible = True
    
    If IsMissing(page6) Then Exit Sub
    'vmsPicture5.Height = vmsPicture5.Height + vmsPicture5.TextHeight(strdot)
    'MsgBox "ph52=" & vmsPicture5.Height
    vmsPicture5.CurrentX = 0
    vmsPicture5.CurrentY = vmsPicture5.TextHeight(txt1) + vmsPicture5.TextHeight(txt2) + vmsPicture5.TextHeight(txt3)
    'If picflag Then vmsPicture5.CurrentY = vmsPicture5.CurrentY + 3 * vmsPicture5.TextHeight(strdot)
    vmsPicture5.Print strdot
    
    vmsPicture6.Cls
    vmsPicture6.FontSize = 7
    vmsPicture6.ForeColor = RGB(0, 255, 0)
    'vmsPicture6.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height + vmsPicture5.Height
    Call Enterprete_OnePageMsg(picflag, page6, txt1, txt2, txt3)
    vmsPicture6.Height = vmsPicture6.TextHeight(txt1) + vmsPicture6.TextHeight(txt2) _
        + vmsPicture6.TextHeight(txt3) + vmsPicture6.TextHeight(strdot)
    'If picflag Then vmsPicture6.Height = vmsPicture6.Height + 3 * vmsPicture6.TextHeight(strdot)
    vmsPicture6.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture6, txt1, txt2, txt3)
    'vmsPicture6.Visible = True
    
    If IsMissing(page7) Then Exit Sub
    'vmsPicture6.Height = vmsPicture6.Height + vmsPicture6.TextHeight(strdot)
    vmsPicture6.CurrentX = 0
    vmsPicture6.CurrentY = vmsPicture6.TextHeight(txt1) + vmsPicture6.TextHeight(txt2) + vmsPicture6.TextHeight(txt3)
    'If picflag Then vmsPicture6.CurrentY = vmsPicture6.CurrentY + 3 * vmsPicture6.TextHeight(strdot)
    vmsPicture6.Print strdot
    
    vmsPicture7.Cls
    vmsPicture7.FontSize = 7
    vmsPicture7.ForeColor = RGB(0, 255, 0)
    'vmsPicture7.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height
    Call Enterprete_OnePageMsg(picflag, page7, txt1, txt2, txt3)
    vmsPicture7.Height = vmsPicture7.TextHeight(txt1) + vmsPicture7.TextHeight(txt2) _
        + vmsPicture7.TextHeight(txt3) + vmsPicture7.TextHeight(strdot)
    'If picflag Then vmsPicture7.Height = vmsPicture7.Height + 3 * vmsPicture7.TextHeight(strdot)
    vmsPicture7.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture7, txt1, txt2, txt3)
    'vmsPicture7.Visible = True
    
    If IsMissing(page8) Then Exit Sub
    'vmsPicture7.Height = vmsPicture7.Height + vmsPicture7.TextHeight(strdot)
    vmsPicture7.CurrentX = 0
    vmsPicture7.CurrentY = vmsPicture7.TextHeight(txt1) + vmsPicture7.TextHeight(txt2) + vmsPicture7.TextHeight(txt3)
    'If picflag Then vmsPicture7.CurrentY = vmsPicture7.CurrentY + 3 * vmsPicture7.TextHeight(strdot)
    vmsPicture7.Print strdot
    
    vmsPicture8.Cls
    vmsPicture8.FontSize = 7
    vmsPicture8.ForeColor = RGB(0, 255, 0)
    'vmsPicture8.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height + vmsPicture7.Height
    Call Enterprete_OnePageMsg(picflag, page8, txt1, txt2, txt3)
    vmsPicture8.Height = vmsPicture8.TextHeight(txt1) + vmsPicture8.TextHeight(txt2) _
        + vmsPicture8.TextHeight(txt3) + vmsPicture8.TextHeight(strdot)
    'If picflag Then vmsPicture8.Height = vmsPicture8.Height + 3 * vmsPicture8.TextHeight(strdot)
    vmsPicture8.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture8, txt1, txt2, txt3)
    'vmsPicture8.Visible = True
    
    If IsMissing(page9) Then Exit Sub
    'vmsPicture8.Height = vmsPicture8.Height + vmsPicture8.TextHeight(strdot)
    vmsPicture8.CurrentX = 0
    vmsPicture8.CurrentY = vmsPicture8.TextHeight(txt1) + vmsPicture8.TextHeight(txt2) + vmsPicture8.TextHeight(txt3)
    'If picflag Then vmsPicture8.CurrentY = vmsPicture8.CurrentY + 3 * vmsPicture8.TextHeight(strdot)
    vmsPicture8.Print strdot
    
    vmsPicture9.Cls
    vmsPicture9.FontSize = 7
    vmsPicture9.ForeColor = RGB(0, 255, 0)
    'vmsPicture9.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height + vmsPicture7.Height + vmsPicture8.Height
    Call Enterprete_OnePageMsg(picflag, page9, txt1, txt2, txt3)
    vmsPicture9.Height = vmsPicture9.TextHeight(txt1) + vmsPicture9.TextHeight(txt2) _
        + vmsPicture9.TextHeight(txt3) + vmsPicture9.TextHeight(strdot)
    'If picflag Then vmsPicture9.Height = vmsPicture9.Height + 3 * vmsPicture9.TextHeight(strdot)
    'MsgBox "ph91=" & vmsPicture9.Height
    vmsPicture9.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture9, txt1, txt2, txt3)
    'vmsPicture9.Visible = True
    
    If IsMissing(page10) Then Exit Sub
    'vmsPicture9.Height = vmsPicture9.Height + vmsPicture9.TextHeight(strdot)
     vmsPicture9.CurrentX = 0
    vmsPicture9.CurrentY = vmsPicture9.TextHeight(txt1) + vmsPicture9.TextHeight(txt2) + vmsPicture9.TextHeight(txt3)
    'If picflag Then vmsPicture9.CurrentY = vmsPicture9.CurrentY + 3 * vmsPicture9.TextHeight(strdot)
    vmsPicture9.Print strdot
    'MsgBox "ph92=" & vmsPicture9.Height
    vmsPicture10.Cls
    vmsPicture10.FontSize = 7
    vmsPicture10.ForeColor = RGB(0, 255, 0)
    'vmsPicture10.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height + vmsPicture7.Height + vmsPicture8.Height + vmsPicture9.Height
    Call Enterprete_OnePageMsg(picflag, page10, txt1, txt2, txt3)
    vmsPicture10.Height = vmsPicture10.TextHeight(txt1) + vmsPicture10.TextHeight(txt2) _
        + vmsPicture10.TextHeight(txt3) + vmsPicture10.TextHeight(strdot)
    'If picflag Then vmsPicture10.Height = vmsPicture10.Height + 3 * vmsPicture10.TextHeight(strdot)
    vmsPicture10.Width = vmsPicture1.Width
    Call Display_OnePage(picflag, vmsPicture10, txt1, txt2, txt3)
    'vmsPicture10.Visible = True
'    MsgBox "ph1=" & vmsPicture1.Height & "ph2=" & vmsPicture2.Height & "ph3=" & vmsPicture3.Height
'    MsgBox "ph4=" & vmsPicture4.Height & "ph5=" & vmsPicture5.Height & "ph6=" & vmsPicture6.Height
'    MsgBox "ph7=" & vmsPicture7.Height & "ph8=" & vmsPicture8.Height & "ph9=" & vmsPicture9.Height & "ph10=" & vmsPicture10.Height
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub
Public Sub render_vmstext2line(picflag As Boolean, page1 As Variant, Optional page2 As Variant, Optional page3 As Variant, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String, txt1 As String, txt2 As String, txt3 As String
    strdot = "......................"
    If picflag Then strdot = "............................."
    'strdot = "----------------------------------"
    vmsPicture1.Visible = False
    vmsPicture2.Visible = False
    vmsPicture3.Visible = False
    vmsPicture4.Visible = False
    vmsPicture5.Visible = False
    vmsPicture6.Visible = False
    vmsPicture7.Visible = False
    vmsPicture8.Visible = False
    vmsPicture9.Visible = False
    vmsPicture10.Visible = False
    
    vmsPicture1.Cls
    vmsPicture1.FontSize = 7
    vmsPicture1.ForeColor = RGB(0, 255, 0)
    Call Enterprete_OnePageMsg(picflag, page1, txt1, txt2, txt3)
    'MsgBox "txt1=" & txt1
    'MsgBox "txt2=" & txt2
    'vmsPicture1.Top = 0
    vmsPicture1.Height = vmsPicture1.TextHeight(txt1) + vmsPicture1.TextHeight(txt2) _
        + 1.5 * vmsPicture1.TextHeight(strdot)
    If picflag Then vmsPicture1.Height = vmsPicture1.Height + 1# * vmsPicture1.TextHeight(strdot)
    'MsgBox "ph11=" & vmsPicture1.Height
    vmsPicture1.Width = vmsPicture1.TextWidth(strdot)
    
    Call Display_OnePage(picflag, vmsPicture1, txt1, txt2)
        
    If IsMissing(page2) Then Exit Sub
    'vmsPicture1.Height = vmsPicture1.Height + vmsPicture1.TextHeight(strdot)
    'MsgBox "ph12=" & vmsPicture1.Height
    vmsPicture1.CurrentX = 0
    vmsPicture1.CurrentY = vmsPicture1.TextHeight(txt1) + vmsPicture1.TextHeight(txt2) + 0.5 * vmsPicture1.TextHeight(strdot)
    If picflag Then vmsPicture1.CurrentY = vmsPicture1.CurrentY + 1# * vmsPicture1.TextHeight(strdot)
    vmsPicture1.Print strdot
    'vmsPicture1.Visible = True
    
    vmsPicture2.Cls
    vmsPicture2.FontSize = 7
    vmsPicture2.ForeColor = RGB(0, 255, 0)
    'vmsPicture2.Top = vmsPicture1.Height
    Call Enterprete_OnePageMsg(picflag, page2, txt1, txt2, txt3)
    vmsPicture2.Height = vmsPicture2.TextHeight(txt1) + vmsPicture2.TextHeight(txt2) _
        + 1.5 * vmsPicture2.TextHeight(strdot) + 10
        
    If picflag Then vmsPicture2.Height = vmsPicture2.Height + 1# * vmsPicture2.TextHeight(strdot)
    vmsPicture2.Width = vmsPicture1.Width
    
    Call Display_OnePage(picflag, vmsPicture2, txt1, txt2)
    
    If IsMissing(page3) Then Exit Sub
    'vmsPicture2.Height = vmsPicture2.Height + vmsPicture2.TextHeight(strdot)
    vmsPicture2.CurrentX = 0
    vmsPicture2.CurrentY = vmsPicture2.TextHeight(txt1) + vmsPicture2.TextHeight(txt2) + 0.5 * vmsPicture2.TextHeight(strdot)
    If picflag Then vmsPicture2.CurrentY = vmsPicture2.CurrentY + 1# * vmsPicture2.TextHeight(strdot)
    vmsPicture2.Print strdot
    'vmsPicture2.Visible = True
    
    vmsPicture3.Cls
    vmsPicture3.FontSize = 7
    vmsPicture3.ForeColor = RGB(0, 255, 0)
    'vmsPicture3.Top = vmsPicture1.Height + vmsPicture2.Height
    Call Enterprete_OnePageMsg(picflag, page3, txt1, txt2, txt3)
    vmsPicture3.Height = vmsPicture3.TextHeight(txt1) + vmsPicture3.TextHeight(txt2) _
        + 1.5 * vmsPicture3.TextHeight(strdot)
    'MsgBox "ph31=" & vmsPicture3.Height
    If picflag Then vmsPicture3.Height = vmsPicture3.Height + 1# * vmsPicture3.TextHeight(strdot)
    vmsPicture3.Width = vmsPicture1.Width

    Call Display_OnePage(picflag, vmsPicture3, txt1, txt2)
    
    If IsMissing(page4) Then
         'MsgBox "Message page4 is missing"
         Exit Sub
    Else
        'MsgBox "page4 is not missing"
        'vmsPicture3.Height = vmsPicture3.Height + vmsPicture3.TextHeight(strdot)
        'MsgBox "ph32=" & vmsPicture3.Height
        vmsPicture3.CurrentX = 0
        vmsPicture3.CurrentY = vmsPicture3.TextHeight(txt1) + vmsPicture3.TextHeight(txt2) + 0.5 * vmsPicture3.TextHeight(strdot)
        If picflag Then vmsPicture3.CurrentY = vmsPicture3.CurrentY + 1# * vmsPicture3.TextHeight(strdot)
        vmsPicture3.Print strdot
        
        vmsPicture4.Cls
        vmsPicture4.FontSize = 7
        vmsPicture4.ForeColor = RGB(0, 255, 0)
        'vmsPicture4.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height
        Call Enterprete_OnePageMsg(picflag, page4, txt1, txt2, txt3)
        vmsPicture4.Height = vmsPicture4.TextHeight(txt1) + vmsPicture4.TextHeight(txt2) _
            + 1.5 * vmsPicture4.TextHeight(strdot)
        If picflag Then vmsPicture4.Height = vmsPicture4.Height + 1# * vmsPicture4.TextHeight(strdot)
        vmsPicture4.Width = vmsPicture1.Width
        
        'vmsPicture4.Visible = True
       Call Display_OnePage(picflag, vmsPicture4, txt1, txt2)
      
    End If
    If IsMissing(page5) Then Exit Sub
    'vmsPicture4.Height = vmsPicture4.Height + vmsPicture4.TextHeight(strdot)
    vmsPicture4.CurrentX = 0
    vmsPicture4.CurrentY = vmsPicture4.TextHeight(txt1) + vmsPicture4.TextHeight(txt2) + 0.5 * vmsPicture4.TextHeight(strdot)
    If picflag Then vmsPicture4.CurrentY = vmsPicture4.CurrentY + 1# * vmsPicture4.TextHeight(strdot)
    vmsPicture4.Print strdot
    
    vmsPicture5.Cls
    vmsPicture5.FontSize = 7
    vmsPicture5.ForeColor = RGB(0, 255, 0)
    'vmsPicture5.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height
    Call Enterprete_OnePageMsg(picflag, page5, txt1, txt2, txt3)
    vmsPicture5.Height = vmsPicture5.TextHeight(txt1) + vmsPicture5.TextHeight(txt2) _
        + 1.5 * vmsPicture5.TextHeight(strdot)
    'MsgBox "ph51=" & vmsPicture5.Height
    If picflag Then vmsPicture5.Height = vmsPicture5.Height + 1# * vmsPicture5.TextHeight(strdot)
    vmsPicture5.Width = vmsPicture1.Width
   
    'vmsPicture5.Visible = True
    Call Display_OnePage(picflag, vmsPicture5, txt1, txt2)
    
    If IsMissing(page6) Then Exit Sub
    'vmsPicture5.Height = vmsPicture5.Height + vmsPicture5.TextHeight(strdot)
    'MsgBox "ph52=" & vmsPicture5.Height
    vmsPicture5.CurrentX = 0
    vmsPicture5.CurrentY = vmsPicture5.TextHeight(txt1) + vmsPicture5.TextHeight(txt2) + 0.5 * vmsPicture5.TextHeight(strdot)
    If picflag Then vmsPicture5.CurrentY = vmsPicture5.CurrentY + 1# * vmsPicture5.TextHeight(strdot)
    vmsPicture5.Print strdot
    
    vmsPicture6.Cls
    vmsPicture6.FontSize = 7
    vmsPicture6.ForeColor = RGB(0, 255, 0)
    'vmsPicture6.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height + vmsPicture5.Height
    Call Enterprete_OnePageMsg(picflag, page6, txt1, txt2, txt3)
    vmsPicture6.Height = vmsPicture6.TextHeight(txt1) + vmsPicture6.TextHeight(txt2) _
        + 1.5 * vmsPicture6.TextHeight(strdot)
    If picflag Then vmsPicture6.Height = vmsPicture6.Height + 1# * vmsPicture6.TextHeight(strdot)
    vmsPicture6.Width = vmsPicture1.Width
    
    'vmsPicture6.Visible = True
    Call Display_OnePage(picflag, vmsPicture6, txt1, txt2)
    
    If IsMissing(page7) Then Exit Sub
    'vmsPicture6.Height = vmsPicture6.Height + vmsPicture6.TextHeight(strdot)
    vmsPicture6.CurrentX = 0
    vmsPicture6.CurrentY = vmsPicture6.TextHeight(txt1) + vmsPicture6.TextHeight(txt2) + 0.5 * vmsPicture6.TextHeight(strdot)
    If picflag Then vmsPicture6.CurrentY = vmsPicture6.CurrentY + 1# * vmsPicture6.TextHeight(strdot)
    vmsPicture6.Print strdot
    
    vmsPicture7.Cls
    vmsPicture7.FontSize = 7
    vmsPicture7.ForeColor = RGB(0, 255, 0)
    'vmsPicture7.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height
    Call Enterprete_OnePageMsg(picflag, page7, txt1, txt2, txt3)
    vmsPicture7.Height = vmsPicture7.TextHeight(txt1) + vmsPicture7.TextHeight(txt2) _
        + 1.5 * vmsPicture7.TextHeight(strdot)
    If picflag Then vmsPicture7.Height = vmsPicture7.Height + 1# * vmsPicture7.TextHeight(strdot)
    vmsPicture7.Width = vmsPicture1.Width
    
    'vmsPicture7.Visible = True
    Call Display_OnePage(picflag, vmsPicture7, txt1, txt2)
    
    If IsMissing(page8) Then Exit Sub
    'vmsPicture7.Height = vmsPicture7.Height + vmsPicture7.TextHeight(strdot)
    vmsPicture7.CurrentX = 0
    vmsPicture7.CurrentY = vmsPicture7.TextHeight(txt1) + vmsPicture7.TextHeight(txt2) + 0.5 * vmsPicture7.TextHeight(strdot)
    If picflag Then vmsPicture7.CurrentY = vmsPicture7.CurrentY + 1# * vmsPicture7.TextHeight(strdot)
    vmsPicture7.Print strdot
    
    vmsPicture8.Cls
    vmsPicture8.FontSize = 7
    vmsPicture8.ForeColor = RGB(0, 255, 0)
    'vmsPicture8.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height + vmsPicture7.Height
    Call Enterprete_OnePageMsg(picflag, page8, txt1, txt2, txt3)
    vmsPicture8.Height = vmsPicture8.TextHeight(txt1) + vmsPicture8.TextHeight(txt2) _
        + 1.5 * vmsPicture8.TextHeight(strdot)
    If picflag Then vmsPicture8.Height = vmsPicture8.Height + 1# * vmsPicture8.TextHeight(strdot)
    vmsPicture8.Width = vmsPicture1.Width
    
    'vmsPicture8.Visible = True
    Call Display_OnePage(picflag, vmsPicture8, txt1, txt2)
    
    If IsMissing(page9) Then Exit Sub
    'vmsPicture8.Height = vmsPicture8.Height + vmsPicture8.TextHeight(strdot)
    vmsPicture8.CurrentX = 0
    vmsPicture8.CurrentY = vmsPicture8.TextHeight(txt1) + vmsPicture8.TextHeight(txt2) + 0.5 * vmsPicture3.TextHeight(strdot)
    If picflag Then vmsPicture8.CurrentY = vmsPicture8.CurrentY + 1# * vmsPicture8.TextHeight(strdot)
    vmsPicture8.Print strdot
    
    vmsPicture9.Cls
    vmsPicture9.FontSize = 7
    vmsPicture9.ForeColor = RGB(0, 255, 0)
    'vmsPicture9.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height + vmsPicture7.Height + vmsPicture8.Height
    Call Enterprete_OnePageMsg(picflag, page9, txt1, txt2, txt3)
   vmsPicture9.Height = vmsPicture9.TextHeight(txt1) + vmsPicture9.TextHeight(txt2) _
        + 1.5 * vmsPicture9.TextHeight(strdot)
    If picflag Then vmsPicture9.Height = vmsPicture9.Height + 1# * vmsPicture9.TextHeight(strdot)
    'MsgBox "ph91=" & vmsPicture9.Height
    vmsPicture9.Width = vmsPicture1.Width
    
    'vmsPicture9.Visible = True
    Call Display_OnePage(picflag, vmsPicture9, txt1, txt2)
   
    If IsMissing(page10) Then Exit Sub
    'vmsPicture9.Height = vmsPicture9.Height + vmsPicture9.TextHeight(strdot)
     vmsPicture9.CurrentX = 0
    vmsPicture9.CurrentY = vmsPicture9.TextHeight(txt1) + vmsPicture9.TextHeight(txt2) + 0.5 * vmsPicture9.TextHeight(strdot)
    If picflag Then vmsPicture9.CurrentY = vmsPicture9.CurrentY + 1# * vmsPicture9.TextHeight(strdot)
    vmsPicture9.Print strdot
    'MsgBox "ph92=" & vmsPicture9.Height
    vmsPicture10.Cls
    vmsPicture10.FontSize = 7
    vmsPicture10.ForeColor = RGB(0, 255, 0)
    'vmsPicture10.Top = vmsPicture1.Height + vmsPicture2.Height + vmsPicture3.Height + vmsPicture4.Height _
        + vmsPicture5.Height + vmsPicture6.Height + vmsPicture7.Height + vmsPicture8.Height + vmsPicture9.Height
    Call Enterprete_OnePageMsg(picflag, page10, txt1, txt2, txt3)
    vmsPicture10.Height = vmsPicture10.TextHeight(txt1) + vmsPicture10.TextHeight(txt2) _
        + 1.5 * vmsPicture10.TextHeight(strdot)
    If picflag Then vmsPicture10.Height = vmsPicture10.Height + 1# * vmsPicture10.TextHeight(strdot)
    vmsPicture10.Width = vmsPicture1.Width
    
   Call Display_OnePage(picflag, vmsPicture10, txt1, txt2)
    
    'vmsPicture10.Visible = True
'    MsgBox "ph1=" & vmsPicture1.Height & "ph2=" & vmsPicture2.Height & "ph3=" & vmsPicture3.Height
'    MsgBox "ph4=" & vmsPicture4.Height & "ph5=" & vmsPicture5.Height & "ph6=" & vmsPicture6.Height
'    MsgBox "ph7=" & vmsPicture7.Height & "ph8=" & vmsPicture8.Height & "ph9=" & vmsPicture9.Height & "ph10=" & vmsPicture10.Height
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub

Private Function Display_OnePage(picflag As Boolean, xPicture As PictureBox, stxt1 As Variant, Optional stxt2 As Variant, Optional stxt3 As Variant)
On Error Resume Next
    Dim txt1 As String, txt2 As String, txt3 As String
    txt1 = stxt1
    xPicture.CurrentX = 0
    xPicture.CurrentY = 50
    If picflag Then
        xPicture.CurrentX = xPicture.TextWidth("AAAAAA")
        'MsgBox "Fsize=" & xPicture.FontSize & ", Cur_X = " & xPicture.CurrentX
        'xPicture.CurrentY = 100
    End If
    xPicture.Print txt1
    
    If IsMissing(txt2) Then Exit Function
    txt2 = stxt2
    xPicture.CurrentX = 0
    xPicture.CurrentY = xPicture.TextHeight(txt1) + 50
    If picflag Then
        xPicture.CurrentX = xPicture.TextWidth("AAAAAA")
        'xPicture.CurrentY = xPicture.TextHeight(txt1) + 100
    End If
    xPicture.Print txt2
    
    If IsMissing(txt3) Then Exit Function
    txt3 = stxt3
    xPicture.CurrentX = 0
    xPicture.CurrentY = xPicture.TextHeight(txt1) + xPicture.TextHeight(txt2) + 50
    If picflag Then
        xPicture.CurrentX = xPicture.TextWidth("AAAAAA")
        'xPicture.CurrentY = xPicture.TextHeight(txt1) + xPicture.TextHeight(txt2) + 100
    End If
    xPicture.Print txt3
    
End Function

Private Function Enterprete_OnePageMsg(picflag As Boolean, pagemsg As Variant, txt1 As String, txt2 As String, txt3 As String)
On Error Resume Next
    Dim gintPos As Integer
    Dim strmsg As String
    strmsg = pagemsg
    txt1 = ""
    txt2 = ""
    txt3 = ""
    
    If strmsg = "" Then GoTo ExPort
    txt1 = strmsg
    gintPos = InStr(strmsg, ",")
    If gintPos <= 0 Then GoTo ExPort
    
    txt1 = Mid(strmsg, 1, gintPos - 1)
    strmsg = Mid(strmsg, gintPos + 1)
    txt2 = strmsg
    gintPos = InStr(strmsg, ",")
    If gintPos <= 0 Then GoTo ExPort
    
    txt2 = Mid(strmsg, 1, gintPos - 1)
    txt3 = Mid(strmsg, gintPos + 1)
    
ExPort:
    txt1 = " " & txt1 & Space(20 - Len(txt1))
    txt2 = " " & txt2 & Space(20 - Len(txt2))
    txt3 = " " & txt3 & Space(20 - Len(txt3))
'    If picflag Then
'        txt1 = "         " & txt1
'        txt2 = "         " & txt2
'        txt3 = "         " & txt3
'    End If
    
End Function
Public Sub render_cameratextline(picflag As Boolean, page As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String
    strdot = "................."
    If picflag Then strdot = "......................."
    'strdot = "----------------------------------"
    vmsPicture11.Visible = False
    page = " " & page & " "
    vmsPicture11.Cls
    vmsPicture11.FontSize = 7
    'vmsPicture11.ForeColor = RGB(0, 255, 0)
    'vmsPicture11.Height = 600
    vmsPicture11.Height = vmsPicture11.TextHeight(page) + vmsPicture11.TextHeight(strdot)
    If picflag Then vmsPicture11.Height = vmsPicture11.Height + 2 * vmsPicture11.TextHeight(strdot)
    vmsPicture11.Width = vmsPicture11.TextWidth(page)
    vmsPicture11.CurrentX = 0
    vmsPicture11.CurrentY = 50
    If picflag Then
        vmsPicture11.CurrentX = vmsPicture1.TextWidth("AAAAAAA")
        vmsPicture11.CurrentY = 250
    End If
    vmsPicture11.Print page
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub
Public Sub render_vmstitleline(picflag As Boolean, page As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String
    strdot = "................."
    If picflag Then strdot = "......................."
    'strdot = "----------------------------------"
    vmsPicture11.Visible = False
    page = " " & page
    vmsPicture11.Cls
    vmsPicture11.FontSize = 7
    'vmsPicture11.ForeColor = RGB(0, 255, 0)
    'vmsPicture11.Height = 600
    vmsPicture11.Height = vmsPicture11.TextHeight(page) + vmsPicture11.TextHeight(strdot)
    If picflag Then vmsPicture11.Height = vmsPicture11.Height + 2 * vmsPicture11.TextHeight(strdot)
    vmsPicture11.Width = vmsPicture1.Width
    If vmsPicture11.TextWidth(page) > vmsPicture1.Width Then vmsPicture11.Width = vmsPicture11.TextWidth(page) + vmsPicture11.TextWidth("A")
    
    vmsPicture11.CurrentX = 0
    vmsPicture11.CurrentY = 50
    If picflag Then
        vmsPicture11.CurrentX = vmsPicture1.TextWidth("AAAAAAA")
        vmsPicture11.CurrentY = 250
    End If
    vmsPicture11.Print page
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub
Public Sub render_vmstext1lineColor(picflag As Boolean, page As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String
    strdot = "................."
    If picflag Then strdot = "..................."
    'strdot = "----------------------------------"
    vmsPicture1.Visible = False
    vmsPicture1.Cls
    vmsPicture1.FontSize = 8
    'vmsPicture1.ForeColor = RGB(0, 255, 0)
    vmsPicture1.ForeColor = RGB(156, 156, 156)
    vmsPicture1.Height = vmsPicture1.TextHeight(page)
    If picflag Then vmsPicture1.Height = vmsPicture1.Height + 0.7 * vmsPicture1.TextHeight(strdot)
    vmsPicture1.Width = vmsPicture1.TextWidth(strdot)
    vmsPicture1.CurrentX = 20
    vmsPicture1.CurrentY = 50
    If picflag Then
        vmsPicture1.CurrentX = vmsPicture1.TextWidth("AAA")
        vmsPicture1.CurrentY = 50
    End If
    vmsPicture1.Print page
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub


Public Sub render_vmstext1line(picflag As Boolean, page As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String
    strdot = "................."
    If picflag Then strdot = "..................."
    'strdot = "----------------------------------"
    vmsPicture1.Visible = False
    vmsPicture2.Visible = False
    vmsPicture3.Visible = False
    vmsPicture4.Visible = False
    vmsPicture5.Visible = False
    vmsPicture6.Visible = False
    vmsPicture7.Visible = False
    vmsPicture8.Visible = False
    vmsPicture9.Visible = False
    vmsPicture10.Visible = False
    
    vmsPicture1.Cls
    vmsPicture1.FontSize = 8
    vmsPicture1.ForeColor = RGB(0, 255, 0)
    'vmsPicture1.ForeColor = RGB(156, 156, 156)
    'vmsPicture1.Height = 650
    vmsPicture1.Height = vmsPicture1.TextHeight(page)
    If picflag Then vmsPicture1.Height = vmsPicture1.Height + 0.7 * vmsPicture1.TextHeight(strdot)
    vmsPicture1.Width = vmsPicture1.TextWidth(strdot)
'    Call Display_OnePage(picflag, vmsPicture1, page)
    vmsPicture1.CurrentX = 20
    vmsPicture1.CurrentY = 50
    If picflag Then
        vmsPicture1.CurrentX = vmsPicture1.TextWidth("AAA")
        vmsPicture1.CurrentY = 50
    End If
    vmsPicture1.Print page
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub

Public Sub render_vmstext0line(picflag As Boolean, page1 As Variant, Optional page2 As Variant, Optional page3 As Variant, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)
On Error GoTo ErrorHandler
    Dim strdot As String
    strdot = "................."
    If picflag Then strdot = "AAAAAA"
    'strdot = "----------------------------------"
    vmsPicture1.Visible = False
    vmsPicture2.Visible = False
    vmsPicture3.Visible = False
    vmsPicture4.Visible = False
    vmsPicture5.Visible = False
    vmsPicture6.Visible = False
    vmsPicture7.Visible = False
    vmsPicture8.Visible = False
    vmsPicture9.Visible = False
    vmsPicture10.Visible = False
        
    vmsPicture1.Cls
    vmsPicture1.FontSize = 7
    vmsPicture1.ForeColor = RGB(0, 255, 0)
    'vmsPicture1.Height = 3 * vmsPicture1.TextHeight(strdot)
'    vmsPicture1.Height = vmsPicture1.TextHeight(page)
'    If picflag Then vmsPicture1.Height = vmsPicture1.Height + 2 * vmsPicture1.TextHeight(strdot)
    vmsPicture1.Width = vmsPicture1.TextWidth(strdot)
    vmsPicture1.Height = vmsPicture1.Width
'    Call Display_OnePage(picflag, vmsPicture1, page)
    If (IsMissing(page2)) Then Exit Sub
        vmsPicture2.Cls
        vmsPicture2.FontSize = 7
        vmsPicture2.ForeColor = RGB(0, 255, 0)
        'vmsPicture2.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture2.Width = vmsPicture2.TextWidth(strdot)
        vmsPicture2.Height = vmsPicture2.Width
    If (IsMissing(page3)) Then Exit Sub
        vmsPicture3.Cls
        vmsPicture3.FontSize = 7
        vmsPicture3.ForeColor = RGB(0, 255, 0)
        'vmsPicture3.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture3.Width = vmsPicture3.TextWidth(strdot)
        vmsPicture3.Height = vmsPicture3.Width
    If (IsMissing(page4)) Then Exit Sub
        vmsPicture4.Cls
        vmsPicture4.FontSize = 7
        vmsPicture4.ForeColor = RGB(0, 255, 0)
        'vmsPicture4.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture4.Width = vmsPicture4.TextWidth(strdot)
        vmsPicture4.Height = vmsPicture4.Width
    If (IsMissing(page5)) Then Exit Sub
        vmsPicture5.Cls
        vmsPicture5.FontSize = 7
        vmsPicture5.ForeColor = RGB(0, 255, 0)
        'vmsPicture5.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture5.Width = vmsPicture5.TextWidth(strdot)
        vmsPicture5.Height = vmsPicture5.Width
    If (IsMissing(page6)) Then Exit Sub
        vmsPicture6.Cls
        vmsPicture6.FontSize = 7
        vmsPicture6.ForeColor = RGB(0, 255, 0)
        'vmsPicture6.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture6.Width = vmsPicture6.TextWidth(strdot)
        vmsPicture6.Height = vmsPicture6.Width
    If (IsMissing(page7)) Then Exit Sub
        vmsPicture7.Cls
        vmsPicture7.FontSize = 7
        vmsPicture7.ForeColor = RGB(0, 255, 0)
        'vmsPicture7.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture7.Width = vmsPicture7.TextWidth(strdot)
        vmsPicture7.Height = vmsPicture7.Width
    If (IsMissing(page8)) Then Exit Sub
        vmsPicture8.Cls
        vmsPicture8.FontSize = 7
        vmsPicture8.ForeColor = RGB(0, 255, 0)
        'vmsPicture8.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture8.Width = vmsPicture8.TextWidth(strdot)
        vmsPicture8.Height = vmsPicture8.Width
    If (IsMissing(page9)) Then Exit Sub
        vmsPicture9.Cls
        vmsPicture9.FontSize = 7
        vmsPicture9.ForeColor = RGB(0, 255, 0)
        'vmsPicture9.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture9.Width = vmsPicture9.TextWidth(strdot)
        vmsPicture9.Height = vmsPicture9.Width
    If (IsMissing(page10)) Then Exit Sub
        vmsPicture10.Cls
        vmsPicture10.FontSize = 7
        vmsPicture10.ForeColor = RGB(0, 255, 0)
        'vmsPicture10.Height = 3 * vmsPicture1.TextHeight(strdot)
        vmsPicture10.Width = vmsPicture10.TextWidth(strdot)
        vmsPicture10.Height = vmsPicture10.Width
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub
