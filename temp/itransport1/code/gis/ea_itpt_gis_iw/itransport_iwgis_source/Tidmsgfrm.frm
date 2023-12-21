VERSION 5.00
Begin VB.Form Tidmsgfrm 
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "TID"
   ClientHeight    =   1425
   ClientLeft      =   45
   ClientTop       =   285
   ClientWidth     =   2535
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   1425
   ScaleWidth      =   2535
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Visible         =   0   'False
   Begin VB.PictureBox tidPicture1 
      Appearance      =   0  'Flat
      BackColor       =   &H80000002&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.5
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      ForeColor       =   &H80000008&
      Height          =   252
      Left            =   0
      Picture         =   "Tidmsgfrm.frx":0000
      ScaleHeight     =   255
      ScaleWidth      =   2415
      TabIndex        =   1
      Top             =   840
      Width           =   2412
   End
   Begin VB.PictureBox tidPicture 
      Appearance      =   0  'Flat
      BackColor       =   &H00000000&
      BorderStyle     =   0  'None
      BeginProperty Font 
         Name            =   "Lucida Console"
         Size            =   7.5
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      ForeColor       =   &H80000008&
      Height          =   852
      Left            =   0
      Picture         =   "Tidmsgfrm.frx":0902
      ScaleHeight     =   855
      ScaleWidth      =   2415
      TabIndex        =   0
      Top             =   0
      Visible         =   0   'False
      Width           =   2412
   End
End
Attribute VB_Name = "Tidmsgfrm"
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
    Tidmsgfrm.tidPicture.AutoRedraw = True
    'Tidmsgfrm.tidPicture1.AutoRedraw = True
End Sub
Public Sub render_tidtext(txt0 As String, txt1 As String, txt2 As String)
On Error GoTo ErrorHandler
    tidPicture.Cls
    tidPicture.FontSize = 6.5
    tidPicture.ForeColor = vbYellow
    tidPicture.CurrentX = 0
    tidPicture.CurrentY = 0
    tidPicture.Print txt1
    
    tidPicture.ForeColor = RGB(125, 125, 125)
    tidPicture.CurrentX = 0
    tidPicture.CurrentY = tidPicture.TextHeight(txt1)
    Dim strdot As String
    strdot = "         .................."
    tidPicture.Print strdot
    
    tidPicture.ForeColor = RGB(255, 170, 0)
    tidPicture.CurrentX = 0
    tidPicture.CurrentY = tidPicture.TextHeight(txt1) + tidPicture.TextHeight(strdot)
    tidPicture.Print txt2
    
    tidPicture1.Cls
    tidPicture1.FontSize = 6.5
    tidPicture1.ForeColor = vbWhite
    tidPicture1.CurrentX = 0
    tidPicture1.CurrentY = 0
    tidPicture1.Print txt0
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tidtext: " & Err.Description
    Resume Next
End Sub


