VERSION 5.00
Begin VB.Form frmptz 
   Appearance      =   0  'Flat
   BackColor       =   &H00404040&
   BorderStyle     =   0  'None
   Caption         =   "Form1"
   ClientHeight    =   384
   ClientLeft      =   0
   ClientTop       =   0
   ClientWidth     =   4356
   LinkTopic       =   "Form1"
   ScaleHeight     =   384
   ScaleWidth      =   4356
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox ptzPicture 
      Appearance      =   0  'Flat
      BackColor       =   &H80000002&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   384
      Left            =   0
      ScaleHeight     =   384
      ScaleWidth      =   4356
      TabIndex        =   0
      Top             =   0
      Width           =   4356
      Begin VB.Label ptzLabel 
         AutoSize        =   -1  'True
         BackColor       =   &H00404040&
         BackStyle       =   0  'Transparent
         Caption         =   "Label1"
         BeginProperty Font 
            Name            =   "Lucida Console"
            Size            =   7.8
            Charset         =   0
            Weight          =   400
            Underline       =   0   'False
            Italic          =   0   'False
            Strikethrough   =   0   'False
         EndProperty
         ForeColor       =   &H00FFFFFF&
         Height          =   156
         Left            =   48
         TabIndex        =   1
         Top             =   100
         Width           =   576
      End
   End
End
Attribute VB_Name = "frmptz"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False

