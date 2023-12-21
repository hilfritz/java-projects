VERSION 5.00
Object = "{EAB22AC0-30C1-11CF-A7EB-0000C05BAE0B}#1.1#0"; "shdocvw.dll"
Begin VB.Form frmHelp 
   Caption         =   "Welcome to IW GUI Help"
   ClientHeight    =   6435
   ClientLeft      =   45
   ClientTop       =   330
   ClientWidth     =   8235
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   ScaleHeight     =   6435
   ScaleWidth      =   8235
   StartUpPosition =   3  'Windows Default
   Begin SHDocVwCtl.WebBrowser WebBrowser1 
      Height          =   5772
      Left            =   40
      TabIndex        =   0
      Top             =   600
      Width           =   8172
      ExtentX         =   14420
      ExtentY         =   10186
      ViewMode        =   0
      Offline         =   0
      Silent          =   0
      RegisterAsBrowser=   0
      RegisterAsDropTarget=   1
      AutoArrange     =   0   'False
      NoClientEdge    =   0   'False
      AlignLeft       =   0   'False
      NoWebView       =   0   'False
      HideFileNames   =   0   'False
      SingleClick     =   0   'False
      SingleSelection =   0   'False
      NoFolders       =   0   'False
      Transparent     =   0   'False
      ViewID          =   "{0057D0E0-3573-11CF-AE69-08002B2E1262}"
      Location        =   "http:///"
   End
   Begin VB.CommandButton btnHome 
      Caption         =   "Home"
      Height          =   372
      Left            =   40
      TabIndex        =   4
      Top             =   120
      Width           =   972
   End
   Begin VB.CommandButton btnNext 
      Caption         =   ">>"
      Height          =   372
      Left            =   1720
      TabIndex        =   3
      Top             =   120
      Width           =   492
   End
   Begin VB.CommandButton btnBack 
      Caption         =   "<<"
      Height          =   372
      Left            =   1120
      TabIndex        =   2
      Top             =   120
      Width           =   492
   End
   Begin VB.CommandButton btnCloseHelp 
      Caption         =   "Close"
      Height          =   372
      Left            =   2320
      TabIndex        =   1
      Top             =   120
      Width           =   972
   End
End
Attribute VB_Name = "frmHelp"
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

Private m_pApp As IApplication
Public Property Set pApplication(inApplication As IApplication)
  Set m_pApp = inApplication
End Property
Private Sub btnBack_Click()
    On Error Resume Next
    ' so that if there's no more pages
    ' to go back to, error will not occur
    WebBrowser1.GoBack
End Sub

Private Sub btnCloseHelp_Click()
    Unload frmHelp
End Sub

Private Sub btnHome_Click()
    WebBrowser1.Navigate2 ghelpfilesDir & "IW_GUI_help_index.htm"
End Sub

Private Sub btnNext_Click()
    On Error Resume Next
    ' so that if there's no more pages
    ' to go forward to, error will not occur
    WebBrowser1.GoForward
End Sub

Private Sub Form_Load()
On Error Resume Next
    'Dim lhSysMenu As Long, iStyle As Long
    'iStyle = GetWindowLong(Me.hwnd, GWL_STYLE)
    ''iStyle = iStyle And Not WS_MINIMIZEBOX And Not WS_MAXIMIZEBOX And Not WS_THICKFRAME
    'iStyle = iStyle And Not WS_MAXIMIZEBOX
    'SetWindowLong Me.hwnd, GWL_STYLE, iStyle
    'lhSysMenu = GetSystemMenu(Me.hwnd, False)
    'lDBolVal = DeleteMenu(lhSysMenu, SC_CLOSE, MF_BYCOMMAND)
    'lDBolVal = DeleteMenu(lhSysMenu, SC_MOVE, MF_BYCOMMAND)
    'lDBolVal = DeleteMenu(lhSysMenu, SC_MAXIMIZE, MF_BYCOMMAND)
    
    If Screen.Width < 30720 Then
        frmHelp.Width = Screen.Width * 0.9
        frmHelp.Height = (Screen.Height) * 0.9
        'Me.Move (Screen.Width - Me.Width) - 200, (Screen.Height - Me.Height) \ 2
        'Me.Move (Screen.Width - Me.Width) \ 2, (Screen.Height - Me.Height) \ 2
        frmHelp.Left = (Screen.Width - Me.Width) \ 2
        frmHelp.Top = (Screen.Height - Me.Height) \ 2
    Else
    frmHelp.Width = (Screen.Width / 2) * 0.9
    frmHelp.Height = (Screen.Height) * 0.9
    'Me.Move (Screen.Width / 2 - Me.Width) - 200, (Screen.Height - Me.Height) \ 2
    'Me.Move (Screen.Width / 2) + (Screen.Width / 2 - Me.Width) \ 2, (Screen.Height - Me.Height) \ 2
    frmHelp.Left = (Screen.Width / 2) + (Screen.Width / 2 - Me.Width) \ 2
    frmHelp.Top = (Screen.Height - Me.Height) \ 2
    End If
    
    WebBrowser1.Navigate2 ghelpfilesDir & "IW_GUI_help_index.htm"
End Sub

Private Sub Form_Resize()
On Error Resume Next
    If frmHelp.WindowState = vbMinimized Then Exit Sub
    If Screen.Width < 30720 Then
        
    Else
        'If frmHelp.Left < Screen.Width / 2 Then
        '    frmHelp.Left = Screen.Width / 2
        'End If
        If frmHelp.Width > Screen.Width / 2 Then frmHelp.Width = Screen.Width / 2
    End If
    WebBrowser1.Width = frmHelp.Width - 200
    WebBrowser1.Height = frmHelp.Height - 1200
    
End Sub
