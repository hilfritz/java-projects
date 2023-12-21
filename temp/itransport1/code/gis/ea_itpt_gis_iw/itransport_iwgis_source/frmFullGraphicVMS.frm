VERSION 5.00
Begin VB.Form frmFullGraphicVMS 
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "Full Graphic VMS"
   ClientHeight    =   2490
   ClientLeft      =   45
   ClientTop       =   315
   ClientWidth     =   3810
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   2490
   ScaleWidth      =   3810
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox PicVMSID 
      Appearance      =   0  'Flat
      BackColor       =   &H80000002&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   255
      Left            =   0
      ScaleHeight     =   255
      ScaleWidth      =   3615
      TabIndex        =   1
      Top             =   2040
      Width           =   3615
   End
   Begin VB.PictureBox PicVMSMsg 
      Appearance      =   0  'Flat
      AutoSize        =   -1  'True
      BackColor       =   &H80000006&
      ForeColor       =   &H80000008&
      Height          =   2055
      Left            =   0
      ScaleHeight     =   2025
      ScaleWidth      =   3585
      TabIndex        =   0
      Top             =   0
      Width           =   3615
   End
End
Attribute VB_Name = "frmFullGraphicVMS"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
Private Sub Form_Load()
    PicVMSMsg.AutoRedraw = True
    PicVMSID.AutoRedraw = True
End Sub

Public Sub RenderVMSMsg(strVMSID As String)
    PicVMSID.Cls
    PicVMSID.FontSize = 6
    PicVMSID.ForeColor = vbWhite
    PicVMSID.CurrentX = 0
    PicVMSID.CurrentY = 0
    PicVMSID.Print strVMSID
End Sub
