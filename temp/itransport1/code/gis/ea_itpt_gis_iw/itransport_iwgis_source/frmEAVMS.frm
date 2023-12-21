VERSION 5.00
Begin VB.Form frmEAVMS 
   BorderStyle     =   4  'Fixed ToolWindow
   Caption         =   "EA/PGS VMS"
   ClientHeight    =   3540
   ClientLeft      =   45
   ClientTop       =   315
   ClientWidth     =   2505
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   3540
   ScaleWidth      =   2505
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox PicVMSID 
      BackColor       =   &H80000002&
      BorderStyle     =   0  'None
      Height          =   255
      Left            =   0
      ScaleHeight     =   255
      ScaleWidth      =   1935
      TabIndex        =   1
      Top             =   2880
      Width           =   1935
   End
   Begin VB.PictureBox PicVMSMsg 
      Appearance      =   0  'Flat
      BackColor       =   &H80000006&
      ForeColor       =   &H80000008&
      Height          =   2895
      Left            =   0
      ScaleHeight     =   2865
      ScaleWidth      =   1905
      TabIndex        =   0
      Top             =   0
      Width           =   1935
   End
End
Attribute VB_Name = "frmEAVMS"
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

