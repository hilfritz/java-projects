VERSION 5.00
Begin VB.Form Tsdmsgfrm 
   BackColor       =   &H00808080&
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "TSD Display"
   ClientHeight    =   1770
   ClientLeft      =   45
   ClientTop       =   345
   ClientWidth     =   3420
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   1770
   ScaleWidth      =   3420
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox tsdPicture1 
      Appearance      =   0  'Flat
      BackColor       =   &H00C00000&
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
      Picture         =   "Tsdmsgfrm.frx":0000
      ScaleHeight     =   255
      ScaleWidth      =   2055
      TabIndex        =   1
      Top             =   840
      Width           =   2052
   End
   Begin VB.PictureBox tsdPicture 
      Appearance      =   0  'Flat
      AutoRedraw      =   -1  'True
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   732
      Left            =   0
      Picture         =   "Tsdmsgfrm.frx":0902
      ScaleHeight     =   735
      ScaleWidth      =   735
      TabIndex        =   0
      Top             =   120
      Width           =   732
   End
End
Attribute VB_Name = "Tsdmsgfrm"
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
    Tsdmsgfrm.tsdPicture.AutoRedraw = True
    Tsdmsgfrm.tsdPicture1.AutoRedraw = True
End Sub
Public Sub render_tsdtext(txt0 As String)
On Error GoTo ErrorHandler
        
    tsdPicture1.Cls
    tsdPicture1.FontSize = 6.5
    tsdPicture1.ForeColor = vbWhite
    tsdPicture1.CurrentX = 0
    tsdPicture1.CurrentY = 0
    tsdPicture1.Print txt0
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_tsdtext: " & Err.Description
    Resume Next
End Sub

