VERSION 5.00
Begin VB.Form Tmdmsgfrm 
   Caption         =   "Form1"
   ClientHeight    =   1344
   ClientLeft      =   48
   ClientTop       =   432
   ClientWidth     =   2568
   LinkTopic       =   "Form1"
   ScaleHeight     =   1344
   ScaleWidth      =   2568
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox tmdPicture1 
      Appearance      =   0  'Flat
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
      ForeColor       =   &H80000008&
      Height          =   252
      Left            =   0
      Picture         =   "Tmdmsgfrm.frx":0000
      ScaleHeight     =   252
      ScaleWidth      =   2412
      TabIndex        =   1
      Top             =   840
      Width           =   2412
   End
   Begin VB.PictureBox tmdPicture 
      Appearance      =   0  'Flat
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
      ForeColor       =   &H0000FFFF&
      Height          =   852
      Left            =   0
      Picture         =   "Tmdmsgfrm.frx":0902
      ScaleHeight     =   852
      ScaleWidth      =   2412
      TabIndex        =   0
      Top             =   0
      Width           =   2412
   End
End
Attribute VB_Name = "Tmdmsgfrm"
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
Private Sub Form_Load()
    Tmdmsgfrm.tmdPicture.AutoRedraw = True
    'Tmdmsgfrm.tmdPicture1.AutoRedraw = True
End Sub
Public Sub render_tmdtext(txt0 As String, txt1 As String, txt2 As String)
On Error GoTo ErrorHandler
    tmdPicture.Cls
    tmdPicture.FontSize = 6.5
    tmdPicture.ForeColor = vbYellow
    tmdPicture.CurrentX = 0
    tmdPicture.CurrentY = 0
    tmdPicture.Print txt1
    
    tmdPicture.ForeColor = RGB(125, 125, 125)
    tmdPicture.CurrentX = 0
    tmdPicture.CurrentY = tmdPicture.TextHeight(txt1)
    Dim strdot As String
    strdot = "         .................."
    tmdPicture.Print strdot
    
    tmdPicture.ForeColor = RGB(255, 170, 0)
    tmdPicture.CurrentX = 0
    tmdPicture.CurrentY = tmdPicture.TextHeight(txt1) + tmdPicture.TextHeight(strdot)
    tmdPicture.Print txt2
    
    tmdPicture1.Cls
    tmdPicture1.FontSize = 6.5
    tmdPicture1.ForeColor = vbWhite
    tmdPicture1.CurrentX = 0
    tmdPicture1.CurrentY = 0
    tmdPicture1.Print txt0
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tmdtext: " & Err.Description
    Resume Next
End Sub

