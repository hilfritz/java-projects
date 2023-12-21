VERSION 5.00
Object = "{86CF1D34-0C5F-11D2-A9FC-0000F8754DA1}#2.0#0"; "MSCOMCT2.OCX"
Begin VB.Form frmtimeset 
   BorderStyle     =   0  'None
   Caption         =   "Date/Time setting"
   ClientHeight    =   1584
   ClientLeft      =   0
   ClientTop       =   0
   ClientWidth     =   2904
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   1584
   ScaleWidth      =   2904
   ShowInTaskbar   =   0   'False
   StartUpPosition =   3  'Windows Default
   Begin VB.CommandButton clearCommand 
      Caption         =   "Clear"
      Height          =   252
      Left            =   1080
      TabIndex        =   6
      Top             =   1080
      Width           =   612
   End
   Begin VB.CommandButton cancelCommand 
      Caption         =   "Cancel"
      Height          =   252
      Left            =   1920
      TabIndex        =   3
      Top             =   1080
      Width           =   732
   End
   Begin VB.CommandButton okCommand 
      Caption         =   "OK"
      Height          =   252
      Left            =   240
      TabIndex        =   2
      Top             =   1080
      Width           =   612
   End
   Begin MSComCtl2.DTPicker timeDTPicker 
      Height          =   252
      Left            =   840
      TabIndex        =   1
      Top             =   600
      Width           =   1692
      _ExtentX        =   2985
      _ExtentY        =   445
      _Version        =   393216
      BeginProperty Font {0BE35203-8F91-11CE-9DE3-00AA004BB851} 
         Name            =   "MS Sans Serif"
         Size            =   7.8
         Charset         =   0
         Weight          =   400
         Underline       =   0   'False
         Italic          =   0   'False
         Strikethrough   =   0   'False
      EndProperty
      Format          =   19726338
      UpDown          =   -1  'True
      CurrentDate     =   37859.7083333333
   End
   Begin MSComCtl2.DTPicker dateDTPicker 
      Height          =   252
      Left            =   840
      TabIndex        =   0
      Top             =   240
      Width           =   1692
      _ExtentX        =   2985
      _ExtentY        =   445
      _Version        =   393216
      Format          =   19726337
      CurrentDate     =   37859
   End
   Begin VB.Line Line4 
      X1              =   0
      X2              =   0
      Y1              =   1560
      Y2              =   0
   End
   Begin VB.Line Line3 
      X1              =   0
      X2              =   2880
      Y1              =   1560
      Y2              =   1560
   End
   Begin VB.Line Line2 
      X1              =   2880
      X2              =   2880
      Y1              =   1560
      Y2              =   0
   End
   Begin VB.Line Line1 
      X1              =   0
      X2              =   2880
      Y1              =   0
      Y2              =   0
   End
   Begin VB.Label timeLabel 
      Caption         =   "Time:"
      Height          =   252
      Left            =   240
      TabIndex        =   5
      Top             =   600
      Width           =   492
   End
   Begin VB.Label dateLabel 
      Caption         =   "Date:"
      Height          =   252
      Left            =   240
      TabIndex        =   4
      Top             =   240
      Width           =   492
   End
End
Attribute VB_Name = "frmtimeset"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 26/08/2003
'--------------------------------------------------------------
Option Explicit
Private m_ctlflag As Boolean
Public Property Let Ctrflag(cflag As Boolean)
   m_ctlflag = cflag
End Property
Private Sub cancelCommand_Click()
    Unload frmtimeset
End Sub

Private Sub clearCommand_Click()
    If m_ctlflag Then
        dlgSearch.etimeLabel1.Caption = ""
    Else
        dlgSearch.stimeLabel1.Caption = ""
    End If
    Unload frmtimeset
End Sub

Private Sub Form_Load()
On Error Resume Next
    SetWindowPos Me.hwnd, _
        HWND_TOPMOST, 0, 0, 0, 0, FLAGS
    frmtimeset.dateDTPicker.Format = dtpCustom
    frmtimeset.dateDTPicker.CustomFormat = "dd/MM/yyyyyy"
    frmtimeset.dateDTPicker.CustomFormat = frmtimeset.dateDTPicker.CustomFormat
    
    frmtimeset.dateDTPicker.Value = (Format(Now(), "mm/dd/yyyy"))
    
    'MsgBox "Format=" & Format(Now, "dd/mm/yyyy")
    'MsgBox "Before date.Value=" & frmtimeset.dateDTPicker.Value
    'frmtimeset.timeDTPicker.Value = (Format(Now(), "dd/mm/yyyy hh:mm:ss AM/PM"))
    frmtimeset.timeDTPicker.Value = (Format(Now(), "hh:mm:ss AM/PM"))
    'MsgBox "After date.Value=" & frmtimeset.dateDTPicker.Value
End Sub
Private Sub okCommand_Click()
On Error Resume Next
    Dim strtime As String, strdate As String
      
    strtime = TimeValue(frmtimeset.timeDTPicker.Value)
    'MsgBox "strtime= " & strtime
    strdate = Format(DateValue(frmtimeset.dateDTPicker.Value), "dd/mm/yyyy")
    'MsgBox "strdate=" & strdate
    'If  dlgSearch.ActiveControl
    If m_ctlflag Then
        dlgSearch.etimeLabel1.Caption = strdate & " " & strtime
    Else
        dlgSearch.stimeLabel1.Caption = strdate & " " & strtime
    End If
    Unload frmtimeset
End Sub

