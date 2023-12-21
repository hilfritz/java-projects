VERSION 5.00
Object = "{5E9E78A0-531B-11CF-91F6-C2863C385E30}#1.0#0"; "MSFLXGRD.OCX"
Begin VB.Form frmjplan 
   BackColor       =   &H8000000C&
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "Junction Signal Plan"
   ClientHeight    =   2025
   ClientLeft      =   30
   ClientTop       =   300
   ClientWidth     =   5805
   DrawWidth       =   2
   LinkTopic       =   "Form2"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   2025
   ScaleWidth      =   5805
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox Picture1 
      Appearance      =   0  'Flat
      AutoRedraw      =   -1  'True
      BackColor       =   &H00000000&
      ForeColor       =   &H80000008&
      Height          =   1000
      Left            =   0
      ScaleHeight     =   975
      ScaleWidth      =   4965
      TabIndex        =   0
      Top             =   0
      Width           =   5000
      Begin MSFlexGridLib.MSFlexGrid MSFlexGrid1 
         Height          =   1000
         Left            =   0
         TabIndex        =   1
         Top             =   0
         Width           =   5000
         _ExtentX        =   8811
         _ExtentY        =   1773
         _Version        =   393216
         FixedCols       =   0
         BackColor       =   12648447
         BackColorFixed  =   -2147483648
         BackColorBkg    =   12648447
         GridColor       =   0
         WordWrap        =   -1  'True
         FocusRect       =   0
         HighLight       =   0
         GridLinesFixed  =   1
         ScrollBars      =   0
         Appearance      =   0
         BeginProperty Font {0BE35203-8F91-11CE-9DE3-00AA004BB851} 
            Name            =   "MS Sans Serif"
            Size            =   8.25
            Charset         =   0
            Weight          =   400
            Underline       =   0   'False
            Italic          =   0   'False
            Strikethrough   =   0   'False
         EndProperty
      End
   End
End
Attribute VB_Name = "frmjplan"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 12/08/2003
'--------------------------------------------------------------
Option Explicit
Private Sub Form_Load()
    frmjplan.Picture1.AutoRedraw = True
    
End Sub
Public Sub render_jtext(txt0 As String)
On Error GoTo ErrorHandler
        
    Picture1.Cls
    Picture1.FontSize = 6.5
    Picture1.ForeColor = vbWhite
    Picture1.CurrentX = 0
    Picture1.CurrentY = 0
    Picture1.Print txt0
    
    Exit Sub
ErrorHandler:
    'MsgBox "render_jtext: " & Err.Description
    Resume Next
End Sub


