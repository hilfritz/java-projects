VERSION 5.00
Begin VB.Form frmMapTips 
   BackColor       =   &H00C0C0C0&
   BorderStyle     =   0  'None
   Caption         =   "MapTips Sample"
   ClientHeight    =   345
   ClientLeft      =   1305
   ClientTop       =   1260
   ClientWidth     =   630
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   PaletteMode     =   1  'UseZOrder
   ScaleHeight     =   23
   ScaleMode       =   3  'Pixel
   ScaleWidth      =   42
   ShowInTaskbar   =   0   'False
   Begin VB.PictureBox picToolTip 
      Appearance      =   0  'Flat
      BackColor       =   &H00C0FFFF&
      ForeColor       =   &H80000008&
      Height          =   345
      Left            =   0
      ScaleHeight     =   315
      ScaleWidth      =   585
      TabIndex        =   0
      Top             =   0
      Visible         =   0   'False
      Width           =   615
      Begin VB.Label lblToolTip 
         BackStyle       =   0  'Transparent
         Caption         =   "Label"
         ForeColor       =   &H000000FF&
         Height          =   195
         Left            =   30
         TabIndex        =   1
         Top             =   30
         Width           =   390
      End
   End
   Begin VB.Timer tmrToolTip 
      Left            =   0
      Top             =   0
   End
End
Attribute VB_Name = "frmMapTips"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False

