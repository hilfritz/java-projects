VERSION 5.00
Begin VB.Form Tedmsgfrm 
   Caption         =   "Form1"
   ClientHeight    =   2100
   ClientLeft      =   45
   ClientTop       =   435
   ClientWidth     =   2505
   LinkTopic       =   "Form1"
   ScaleHeight     =   2100
   ScaleWidth      =   2505
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox tedPicture1 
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
      Picture         =   "Tedmsgfrm.frx":0000
      ScaleHeight     =   255
      ScaleWidth      =   2415
      TabIndex        =   1
      Top             =   1440
      Width           =   2412
   End
   Begin VB.PictureBox tedPicture 
      Appearance      =   0  'Flat
      BackColor       =   &H80000006&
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
      ForeColor       =   &H0000FFFF&
      Height          =   1452
      Left            =   0
      ScaleHeight     =   1455
      ScaleWidth      =   735
      TabIndex        =   0
      Top             =   0
      Width           =   732
   End
End
Attribute VB_Name = "Tedmsgfrm"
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
    Tedmsgfrm.tedPicture.AutoRedraw = True
    Tedmsgfrm.tedPicture1.AutoRedraw = True
End Sub
Public Sub render_tedtext(txt0 As String, txt1 As String, txt2 As String)
On Error GoTo ErrorHandler
    tedPicture.Cls
    tedPicture.FontSize = 6.5
    tedPicture.ForeColor = vbYellow
    tedPicture.CurrentX = 0 'Tedmsgfrm.Label1.Left
    tedPicture.CurrentY = 0 'Tedmsgfrm.Label1.Top
    tedPicture.Print txt1
    
    tedPicture.ForeColor = RGB(125, 125, 125)
    tedPicture.CurrentX = 0
    tedPicture.CurrentY = tedPicture.TextHeight(txt1)
    Dim strdot As String
    strdot = "............"
    tedPicture.Print strdot
    
    tedPicture.ForeColor = RGB(255, 170, 0)
    tedPicture.CurrentX = 0
    tedPicture.CurrentY = tedPicture.TextHeight(txt1) + tedPicture.TextHeight(strdot)
    tedPicture.Print txt2
    
    tedPicture1.Cls
    tedPicture1.FontSize = 6.5
    tedPicture1.ForeColor = vbWhite
    tedPicture1.CurrentX = 0
    tedPicture1.CurrentY = 0
    tedPicture1.Print txt0
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tedtext: " & Err.Description
    Resume Next
End Sub
