VERSION 5.00
Begin VB.Form Ttdmsgfrm 
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "TTD"
   ClientHeight    =   2385
   ClientLeft      =   45
   ClientTop       =   285
   ClientWidth     =   2565
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   2385
   ScaleWidth      =   2565
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Visible         =   0   'False
   Begin VB.PictureBox ttdPicture1 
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
      ForeColor       =   &H80000004&
      Height          =   612
      Left            =   0
      Picture         =   "Ttdmsgfrm.frx":0000
      ScaleHeight     =   615
      ScaleWidth      =   1560
      TabIndex        =   1
      Top             =   1560
      Width           =   1560
   End
   Begin VB.PictureBox ttdPicture 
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
      ForeColor       =   &H0000FFFF&
      Height          =   1572
      Left            =   0
      ScaleHeight     =   1575
      ScaleWidth      =   1560
      TabIndex        =   0
      Top             =   0
      Visible         =   0   'False
      Width           =   1560
   End
End
Attribute VB_Name = "Ttdmsgfrm"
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
    Ttdmsgfrm.ttdPicture.AutoRedraw = True
    Ttdmsgfrm.ttdPicture1.AutoRedraw = True
End Sub
Public Sub render_ttdtext(txt0 As String, txt1 As String, txt2 As String, txt3 As String, txt4 As String)
On Error GoTo ErrorHandler
    ttdPicture.Cls
    ttdPicture.FontSize = 6.5
    ttdPicture.ForeColor = vbYellow
    ttdPicture.CurrentX = 0
    ttdPicture.CurrentY = 0
    ttdPicture.Print txt1
    
    ttdPicture.ForeColor = RGB(255, 170, 0)
    ttdPicture.CurrentX = 0
    ttdPicture.CurrentY = ttdPicture.TextHeight(txt1)
    ttdPicture.Print txt2
    
    ttdPicture.ForeColor = RGB(125, 125, 125)
    ttdPicture.CurrentX = 0
    ttdPicture.CurrentY = ttdPicture.TextHeight(txt1) + ttdPicture.TextHeight(txt2)
    Dim strdot As String
    strdot = "...................."
    ttdPicture.Print strdot
    
    ttdPicture.ForeColor = vbYellow
    ttdPicture.CurrentX = 0
    ttdPicture.CurrentY = ttdPicture.TextHeight(txt1) + ttdPicture.TextHeight(txt2) + ttdPicture.TextHeight(strdot)
    ttdPicture.Print txt3
    
    ttdPicture.ForeColor = RGB(125, 125, 125)
    ttdPicture.CurrentX = 0
    ttdPicture.CurrentY = ttdPicture.TextHeight(txt1) + ttdPicture.TextHeight(txt2) + ttdPicture.TextHeight(strdot) + ttdPicture.TextHeight(txt3)
    ttdPicture.Print strdot
    
    ttdPicture.ForeColor = RGB(255, 170, 0)
    ttdPicture.CurrentX = 0
    ttdPicture.CurrentY = ttdPicture.TextHeight(txt1) + ttdPicture.TextHeight(txt2) + ttdPicture.TextHeight(strdot) + ttdPicture.TextHeight(txt3) + ttdPicture.TextHeight(strdot)
    ttdPicture.Print txt4
    
    ttdPicture1.Cls
    ttdPicture1.FontSize = 6.5
    ttdPicture1.ForeColor = vbWhite
    ttdPicture1.CurrentX = 0
    ttdPicture1.CurrentY = 0
    ttdPicture1.Print txt0
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_ttdtext: " & Err.Description
End Sub




