VERSION 5.00
Begin VB.Form frmfireplan 
   Appearance      =   0  'Flat
   BackColor       =   &H80000005&
   BorderStyle     =   0  'None
   Caption         =   "Form1"
   ClientHeight    =   3840
   ClientLeft      =   0
   ClientTop       =   90
   ClientWidth     =   3240
   ControlBox      =   0   'False
   FontTransparent =   0   'False
   ForeColor       =   &H00FFFFFF&
   LinkTopic       =   "Form1"
   Moveable        =   0   'False
   ScaleHeight     =   3840
   ScaleWidth      =   3240
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox pic_FirePlan 
      Appearance      =   0  'Flat
      BackColor       =   &H80000012&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   5172
      Left            =   0
      ScaleHeight     =   5175
      ScaleWidth      =   3255
      TabIndex        =   0
      Top             =   0
      Width           =   3252
   End
End
Attribute VB_Name = "frmfireplan"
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

Private plan As String
Private m_pApp As IApplication
Public Property Set pApplication(inApplication As IApplication)
  Set m_pApp = inApplication
End Property

Private Sub Form_Load()
On Error GoTo ErrorHandler
    
    pic_FirePlan.AutoRedraw = True
    frmfireplan.Top = 4500
    frmfireplan.Left = 400 + (Screen.TwipsPerPixelX * (Screen.Width / 2))
    
    frmfireplan.pic_FirePlan.BackColor = RGB(0, 38, 99)
    'frmfireplan.pic_FirePlan.BackColor = vbBlack
    plan = ""
    
    Exit Sub
ErrorHandler:
    'MsgBox "Form_Load: " & Err.Description
    Resume Next
End Sub

Public Sub render_fire_plan(txt As String)
On Error GoTo ErrorHandler
    pic_FirePlan.Cls
    pic_FirePlan.FontSize = 8
    pic_FirePlan.ForeColor = vbWhite
    pic_FirePlan.CurrentX = 5  'Right justify
    pic_FirePlan.CurrentY = 5  'center around line
    pic_FirePlan.Print txt     'Print legend
    plan = txt
            'obj.Print Format(Ndx, "0.000")
    Exit Sub
ErrorHandler:
    'MsgBox "render_fire_plan: " & Err.Description
    Resume Next
End Sub
