VERSION 5.00
Begin VB.Form frmllc 
   BorderStyle     =   0  'None
   Caption         =   "Line Lighting Control"
   ClientHeight    =   1236
   ClientLeft      =   0
   ClientTop       =   0
   ClientWidth     =   3372
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   1236
   ScaleWidth      =   3372
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.CommandButton cancelCommand 
      Caption         =   "Cancel"
      Height          =   252
      Left            =   1920
      TabIndex        =   5
      Top             =   840
      Width           =   732
   End
   Begin VB.CommandButton okCommand 
      Caption         =   "OK"
      Height          =   252
      Left            =   480
      TabIndex        =   4
      Top             =   840
      Width           =   732
   End
   Begin VB.OptionButton Option2 
      Height          =   192
      Left            =   240
      TabIndex        =   1
      Top             =   480
      Width           =   252
   End
   Begin VB.OptionButton Option1 
      Caption         =   "Option1"
      Height          =   192
      Left            =   240
      TabIndex        =   0
      Top             =   120
      Width           =   252
   End
   Begin VB.Label Label2 
      Caption         =   "Line Lighting Control For South Tunnel"
      Height          =   252
      Left            =   480
      TabIndex        =   3
      Top             =   480
      Width           =   2772
   End
   Begin VB.Label Label1 
      Caption         =   "Line Lighting Switching"
      Height          =   252
      Left            =   480
      TabIndex        =   2
      Top             =   120
      Width           =   2172
   End
End
Attribute VB_Name = "frmllc"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 28/08/2003
'--------------------------------------------------------------
Option Explicit
Private m_llsdir As String
Private m_lswid As String
Private m_llsnid As String
Public Property Let Llsdir(strlab As String)
  m_llsdir = strlab
End Property
Public Property Let llsnEqtid(strid As String)
  m_llsnid = strid
End Property
Public Property Let lswEqtid(strid As String)
  m_lswid = strid
End Property
Private Sub cancelCommand_Click()
    Unload Me
End Sub

Private Sub Form_Load()
On Error Resume Next
    'MsgBox "Ini frmllc in Load"
    SetWindowPos Me.hwnd, _
        HWND_TOPMOST, 0, 0, 0, 0, FLAGS
    frmllc.Label1.Caption = "Line Lighting Switching"
    Select Case m_llsdir
        Case "LLN":
            frmllc.Label2.Caption = "Line Lighting Control For North Tunnel"
        Case "LLS":
            frmllc.Label2.Caption = "Line Lighting Control For South Tunnel"
    End Select
    frmllc.Option1 = True
    frmllc.Option2 = False
     'MsgBox "End ini in Load"
End Sub

Private Sub okCommand_Click()
On Error Resume Next
    Dim sentcmd As String
    If frmllc.Option2 = True Then
        Call Send_messageEQ_CTL("PMCS", m_llsdir, m_llsnid)
        sentcmd = "The PMCS: " & frmllc.Label2.Caption & " Command is sent to CCM with LS_id=" & m_llsnid
    ElseIf frmllc.Option1 = True Then
        Call Send_messageEQ_CTL("PMCS", "LSW", m_lswid)
        sentcmd = "The PMCS: " & frmllc.Label1.Caption & " Command(LSW) is sent to CCM with LS_id=" & m_lswid
    End If
    Unload Me
    'MsgBox sentcmd
End Sub
