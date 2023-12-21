VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "KPETunnel_Control"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 05/09/2005
'--------------------------------------------------------------
Option Explicit
Private m_pBitmap As IPictureDisp

Private Declare Sub Sleep Lib "kernel32" (ByVal dwMilliseconds As Long)

Private m_pX As Single      ' current x position
Private m_pY As Single      ' current y position
Private m_pLastX As Single  ' x position when timer starts
Private m_pLastY As Single  ' y position when timer starts
Private m_pPicture As PictureBox
Private m_pLabel As Label

'Private m_lusFLayer As IFeatureLayer    'For KPE Tunnel LUS
Private m_avmsFLayer As IFeatureLayer   'for KPE Tunnel AVMS
Private m_evmsFLayer As IFeatureLayer   'for KPE Tunnel EVMS
Private m_tvmsFLayer As IFeatureLayer   'for KPE Tunnel TVMS
Private m_tidFLayer As IFeatureLayer    'for KPE Tunnel TID
Private m_tledFLayer As IFeatureLayer   'for KPE Tunnel TLED
Private m_vslFLayer As IFeatureLayer    'for KPE Tunnel VSL

Private m_aidcFLayer As IFeatureLayer   'for KPE Tunnel AIDC camera
Private m_cctcFLayer As IFeatureLayer   'for KPE Tunnel CCTC camera

'Private m_rdFLayer As IFeatureLayer  'For expressway layer to search
'Private m_kmFLayer As IFeatureLayer  'For expressway km Mark layer to search
Private m_subsys As String

Private pcsGpLayer As esriCore.ICompositeLayer

Private WithEvents m_pTimer As Timer
Attribute m_pTimer.VB_VarHelpID = -1
Private WithEvents m_dispTimer As Timer
Attribute m_dispTimer.VB_VarHelpID = -1
'kpe vms display
Private m_mPicture1 As PictureBox
Private m_mPicture2 As PictureBox
Private m_mPicture3 As PictureBox
Private m_mPicture4 As PictureBox
Private m_mPicture5 As PictureBox
Private m_mPicture6 As PictureBox
Private m_mPicture7 As PictureBox
Private m_mPicture8 As PictureBox
Private m_mPicture9 As PictureBox
Private m_mPicture10 As PictureBox

Private Type POINTAPI
        X As Long
        Y As Long
End Type
Private Declare Function GetCursorPos Lib "user32" (lpPoint As POINTAPI) As Long

Dim stext0 As String

Dim m_pApp As IApplication
Dim pMouseCursor As IMouseCursor

Implements ICommand
Implements ITool
Property Get GetPosstr() As String
   GetPosstr = girstr
End Property
Public Property Get CurrentApp() As IApplication
    Set CurrentApp = m_pApp
End Property
Private Function CheckCurPos(pT As POINTAPI) As POINTAPI
   Dim pTx As Long, pTy As Long
   pTx = pT.X
   pTy = pT.Y
   If pTx > 1280 Then
        pTx = pTx - 1280
   End If
   If pTy > 1024 Then
        pTx = pTx - 1024
   End If
   CheckCurPos.X = pTx
   CheckCurPos.Y = pTy
End Function
Private Sub Disable_VMSMsgView()
    m_mPicture1.Visible = False
    m_mPicture2.Visible = False
    m_mPicture3.Visible = False
    m_mPicture4.Visible = False
    m_mPicture5.Visible = False
    m_mPicture6.Visible = False
    m_mPicture7.Visible = False
    m_mPicture8.Visible = False
    m_mPicture9.Visible = False
    m_mPicture10.Visible = False
    frmkpevms.Visible = False
End Sub
Public Sub Display_VMSMsgDlg_new(picflag As Boolean, strcap As String, page1 As String, page2 As String, page3 As String, _
    Optional page4 As String, Optional page5 As String, Optional page6 As String, Optional page7 As String, _
    Optional page8 As String, Optional page9 As String, Optional page10 As String)

    End Sub
Public Sub Display_VMSMsgDlg_new1(strcap As String, page1 As String, page2 As String, page3 As String, _
    Optional page4 As String, Optional page5 As String, Optional page6 As String, Optional page7 As String, _
    Optional page8 As String, Optional page9 As String, Optional page10 As String)

    End Sub
Public Sub Display_VMSMsgDlg_new2(strcap As Variant, page1 As Variant, page2 As Variant, page3 As String, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)

    'frmkpevms.render_avmstext picflag, page1, page2, page3
    If (IsMissing(page4)) Then
        MsgBox "page4 is missing"
    Else
        MsgBox "page4 is not missing"
    End If
End Sub

Public Sub Display_VMSMsgDlg(strcap As String, picflag As Boolean, page1 As String, page2 As String, page3 As String, _
    Optional page4 As String, Optional page5 As String, Optional page6 As String, Optional page7 As String, _
    Optional page8 As String, Optional page9 As String, Optional page10 As String)
    
    End Sub
Private Sub Display_VMSMsgView(linenum As Integer, picflag As Boolean, strcap As Variant, page1 As Variant, page2 As Variant, page3 As String, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)
  
On Error Resume Next
  Dim pT As POINTAPI, lresult As Long
  Dim iret As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  iret = SetParent(m_mPicture1.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture2.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture3.hwnd, m_pApp.hwnd)
  
  m_mPicture1.Visible = False
  m_mPicture2.Visible = False
  m_mPicture3.Visible = False
  m_mPicture4.Visible = False
  m_mPicture5.Visible = False
  m_mPicture6.Visible = False
  m_mPicture7.Visible = False
  m_mPicture8.Visible = False
  m_mPicture9.Visible = False
  m_mPicture10.Visible = False
  If Not picflag Then
    Set m_mPicture1.Picture = Nothing
    Set m_mPicture2.Picture = Nothing
    Set m_mPicture3.Picture = Nothing
    Set m_mPicture4.Picture = Nothing
    Set m_mPicture5.Picture = Nothing
    Set m_mPicture6.Picture = Nothing
    Set m_mPicture7.Picture = Nothing
    Set m_mPicture8.Picture = Nothing
    Set m_mPicture9.Picture = Nothing
    Set m_mPicture10.Picture = Nothing
  End If
  
  If Mid(strcap, 1, 4) = "VMS_" Then picflag = False
  
  If (IsMissing(page4)) Then
    'MsgBox "Display 3 pages"
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3
    End If
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    
  ElseIf (IsMissing(page5)) Then
    'MsgBox "Display 4 pages"
    iret = SetParent(m_mPicture4.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    
  ElseIf (IsMissing(page6)) Then
    'MsgBox "Display 5 pages"
    iret = SetParent(m_mPicture5.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    m_mPicture5.Top = m_mPicture4.Top + m_mPicture4.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture5.Left = m_mPicture1.Left
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    m_mPicture5.Visible = True
    
  ElseIf (IsMissing(page7)) Then
    'MsgBox "Display 6 pages"
    iret = SetParent(m_mPicture6.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    m_mPicture5.Top = m_mPicture4.Top + m_mPicture4.Height
    m_mPicture6.Top = m_mPicture5.Top + m_mPicture5.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture5.Left = m_mPicture1.Left
    m_mPicture6.Left = m_mPicture1.Left
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    m_mPicture5.Visible = True
    m_mPicture6.Visible = True
    
  ElseIf (IsMissing(page8)) Then
    'MsgBox "Display 7 pages"
    iret = SetParent(m_mPicture7.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    m_mPicture5.Top = m_mPicture4.Top + m_mPicture4.Height
    m_mPicture6.Top = m_mPicture5.Top + m_mPicture5.Height
    m_mPicture7.Top = m_mPicture6.Top + m_mPicture6.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture5.Left = m_mPicture1.Left
    m_mPicture6.Left = m_mPicture1.Left
    m_mPicture7.Left = m_mPicture1.Left
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    m_mPicture5.Visible = True
    m_mPicture6.Visible = True
    m_mPicture7.Visible = True
     
  ElseIf (IsMissing(page9)) Then
    'MsgBox "Display 8 pages"
    iret = SetParent(m_mPicture8.hwnd, m_pApp.hwnd)
   If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    m_mPicture5.Top = m_mPicture4.Top + m_mPicture4.Height
    m_mPicture6.Top = m_mPicture5.Top + m_mPicture5.Height
    m_mPicture7.Top = m_mPicture6.Top + m_mPicture6.Height
    m_mPicture8.Top = m_mPicture7.Top + m_mPicture7.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture5.Left = m_mPicture1.Left
    m_mPicture6.Left = m_mPicture1.Left
    m_mPicture7.Left = m_mPicture1.Left
    m_mPicture8.Left = m_mPicture1.Left
    
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    m_mPicture5.Visible = True
    m_mPicture6.Visible = True
    m_mPicture7.Visible = True
    m_mPicture8.Visible = True
    
  ElseIf (IsMissing(page10)) Then
   'MsgBox "Display 9 pages"
   iret = SetParent(m_mPicture9.hwnd, m_pApp.hwnd)
   If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   End If

    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    m_mPicture5.Top = m_mPicture4.Top + m_mPicture4.Height
    m_mPicture6.Top = m_mPicture5.Top + m_mPicture5.Height
    m_mPicture7.Top = m_mPicture6.Top + m_mPicture6.Height
    m_mPicture8.Top = m_mPicture7.Top + m_mPicture7.Height
    m_mPicture9.Top = m_mPicture8.Top + m_mPicture8.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture5.Left = m_mPicture1.Left
    m_mPicture6.Left = m_mPicture1.Left
    m_mPicture7.Left = m_mPicture1.Left
    m_mPicture8.Left = m_mPicture1.Left
    m_mPicture9.Left = m_mPicture1.Left
    
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    m_mPicture5.Visible = True
    m_mPicture6.Visible = True
    m_mPicture7.Visible = True
    m_mPicture8.Visible = True
    m_mPicture9.Visible = True
    
  Else
    'MsgBox "Display 10 pages"
    iret = SetParent(m_mPicture10.hwnd, m_pApp.hwnd)
     If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + m_mPicture10.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + m_mPicture10.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_mPicture2.Top = m_mPicture1.Top + m_mPicture1.Height
    m_mPicture3.Top = m_mPicture2.Top + m_mPicture2.Height
    m_mPicture4.Top = m_mPicture3.Top + m_mPicture3.Height
    m_mPicture5.Top = m_mPicture4.Top + m_mPicture4.Height
    m_mPicture6.Top = m_mPicture5.Top + m_mPicture5.Height
    m_mPicture7.Top = m_mPicture6.Top + m_mPicture6.Height
    m_mPicture8.Top = m_mPicture7.Top + m_mPicture7.Height
    m_mPicture9.Top = m_mPicture8.Top + m_mPicture8.Height
    m_mPicture10.Top = m_mPicture9.Top + m_mPicture9.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 150) Then
         m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 200
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_mPicture1.Width + 50) Then
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture1.Width - 50
      Else
          m_mPicture1.Left = pT.X * Screen.TwipsPerPixelX + 200
      End If
    End If
    m_mPicture2.Left = m_mPicture1.Left
    m_mPicture3.Left = m_mPicture1.Left
    m_mPicture4.Left = m_mPicture1.Left
    m_mPicture5.Left = m_mPicture1.Left
    m_mPicture6.Left = m_mPicture1.Left
    m_mPicture7.Left = m_mPicture1.Left
    m_mPicture8.Left = m_mPicture1.Left
    m_mPicture9.Left = m_mPicture1.Left
    m_mPicture10.Left = m_mPicture1.Left
    
    m_mPicture1.Visible = True
    m_mPicture2.Visible = True
    m_mPicture3.Visible = True
    m_mPicture4.Visible = True
    m_mPicture5.Visible = True
    m_mPicture6.Visible = True
    m_mPicture7.Visible = True
    m_mPicture8.Visible = True
    m_mPicture9.Visible = True
    m_mPicture10.Visible = True
  End If
  
  m_dispTimer.Interval = 500
End Sub
Private Sub Display_VMSMsgPic(pic1 As Variant, pic2 As Variant, pic3 As Variant, Optional pic4 As Variant, Optional pic5 As Variant, _
    Optional pic6 As Variant, Optional pic7 As Variant, Optional pic8 As Variant, Optional pic9 As Variant, Optional pic10 As Variant)
On Error GoTo ErrorHandler
    Dim pFile1 As String, pFile2 As String, pFile3 As String, pFile4 As String
    Dim pFile5 As String, pFile6 As String, pFile7 As String, pFile8 As String
    Dim pFile9 As String, pFile10 As String
    Dim exp_conn As ADODB.Connection
   
    Set exp_conn = OpenDBOConn
    If exp_conn Is Nothing Then
            'MsgBox "Can't open DB"
            Call gLogMsgHandler("Can't open DB for accessing table DBO.PIC_CODE")
            Exit Sub
    End If
    
    Dim filedir As String
    filedir = gresfilesDir & "graphic_code\"
    pFile1 = Trim(Find_PicCodeFile(exp_conn, pic1))
    pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
    pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
    'MsgBox "picid= " & pic1 & ",pFile1 = " & pFile1
'    MsgBox "pFile = " & pFile2
'    MsgBox "pic3= " & pic3 & ",pFile3 = " & pFile3

    m_mPicture1.Visible = False
    m_mPicture2.Visible = False
    m_mPicture3.Visible = False
    m_mPicture4.Visible = False
    m_mPicture5.Visible = False
    m_mPicture6.Visible = False
    m_mPicture7.Visible = False
    m_mPicture8.Visible = False
    m_mPicture9.Visible = False
    m_mPicture10.Visible = False
    
    Set m_mPicture1.Picture = Nothing
    Set m_mPicture2.Picture = Nothing
    Set m_mPicture3.Picture = Nothing
    Set m_mPicture4.Picture = Nothing
    Set m_mPicture5.Picture = Nothing
    Set m_mPicture6.Picture = Nothing
    Set m_mPicture7.Picture = Nothing
    Set m_mPicture8.Picture = Nothing
    Set m_mPicture9.Picture = Nothing
    Set m_mPicture10.Picture = Nothing
    
    If Not IsNull(pFile1) And pFile1 <> "" Then
        'MsgBox "FDir1=" & filedir & pFile1
        'm_mPicture1.Picture = LoadPicture(filedir & pFile1)
        ResizePicture filedir & pFile1, m_mPicture1
    Else
        'MsgBox "FDir1 is empty."
    End If
    'MsgBox "pic3= " & pic3 & ",pFile3 = " & pFile3
    If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_mPicture2
    If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_mPicture3
    If (IsMissing(pic4)) Then
        'MsgBox "Pic4 is missing."
        GoTo ExitF
    End If
   
    If (IsMissing(pic5)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
       
    ElseIf (IsMissing(pic6)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5
        
    ElseIf (IsMissing(pic7)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6
         
    ElseIf (IsMissing(pic8)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7
       
    ElseIf (IsMissing(pic9)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8
        
    ElseIf (IsMissing(pic10)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile9, m_mPicture9
        
    Else
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile9, m_mPicture9
        pFile10 = Find_PicCodeFile(exp_conn, pic10)
        'MsgBox "Code10=" & pic10 & ",File10=" & pFile10
        If Not IsNull(pFile10) And pFile10 <> "" Then ResizePicture filedir & pFile10, m_mPicture10
        
    End If
    
ExitF:
    exp_conn.Close
    Set exp_conn = Nothing
    Exit Sub
ErrorHandler:
    exp_conn.Close
    Set exp_conn = Nothing
    'MsgBox "Display_VMSMsgPic---- " & Err.Description
    Resume Next
End Sub
Private Sub Display_VMSMsgPic_AtCeter(pic1 As Variant, pic2 As Variant, pic3 As Variant, Optional pic4 As Variant, Optional pic5 As Variant, _
    Optional pic6 As Variant, Optional pic7 As Variant, Optional pic8 As Variant, Optional pic9 As Variant, Optional pic10 As Variant)
On Error GoTo ErrorHandler
    Dim pFile1 As String, pFile2 As String, pFile3 As String, pFile4 As String
    Dim pFile5 As String, pFile6 As String, pFile7 As String, pFile8 As String
    Dim pFile9 As String, pFile10 As String
    Dim exp_conn As ADODB.Connection
   
    Set exp_conn = OpenDBOConn
    If exp_conn Is Nothing Then
            'MsgBox "Can't open DB"
            Call gLogMsgHandler("Can't open DB for accessing table DBO.PIC_CODE")
            Exit Sub
    End If
    
    Dim filedir As String
    filedir = gresfilesDir & "graphic_code\"
    pFile1 = Trim(Find_PicCodeFile(exp_conn, pic1))
    pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
    pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
    'MsgBox "picid= " & pic1 & ",pFile1 = " & pFile1
'    MsgBox "pFile = " & pFile2
'    MsgBox "pic3= " & pic3 & ",pFile3 = " & pFile3

    m_mPicture1.Visible = False
    m_mPicture2.Visible = False
    m_mPicture3.Visible = False
    m_mPicture4.Visible = False
    m_mPicture5.Visible = False
    m_mPicture6.Visible = False
    m_mPicture7.Visible = False
    m_mPicture8.Visible = False
    m_mPicture9.Visible = False
    m_mPicture10.Visible = False
    
    Set m_mPicture1.Picture = Nothing
    Set m_mPicture2.Picture = Nothing
    Set m_mPicture3.Picture = Nothing
    Set m_mPicture4.Picture = Nothing
    Set m_mPicture5.Picture = Nothing
    Set m_mPicture6.Picture = Nothing
    Set m_mPicture7.Picture = Nothing
    Set m_mPicture8.Picture = Nothing
    Set m_mPicture9.Picture = Nothing
    Set m_mPicture10.Picture = Nothing
    
    If Not IsNull(pFile1) And pFile1 <> "" Then
        'MsgBox "FDir1=" & filedir & pFile1
        'm_mPicture1.Picture = LoadPicture(filedir & pFile1)
        ResizePicture filedir & pFile1, m_mPicture1, 1
    Else
        'MsgBox "FDir1 is empty."
    End If
    'MsgBox "pic3= " & pic3 & ",pFile3 = " & pFile3
    If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_mPicture2, 1
    If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_mPicture3, 1
    If (IsMissing(pic4)) Then
        'MsgBox "Pic4 is missing."
        GoTo ExitF
    End If
   
    If (IsMissing(pic5)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
       
    ElseIf (IsMissing(pic6)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, 1
        
    ElseIf (IsMissing(pic7)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, 1
         
    ElseIf (IsMissing(pic8)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, 1
       
    ElseIf (IsMissing(pic9)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, 1
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8, 1
        
    ElseIf (IsMissing(pic10)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, 1
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8, 1
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile9, m_mPicture9, 1
        
    Else
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, 1
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8, 1
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile9, m_mPicture9, 1
        pFile10 = Find_PicCodeFile(exp_conn, pic10)
        'MsgBox "Code10=" & pic10 & ",File10=" & pFile10
        If Not IsNull(pFile10) And pFile10 <> "" Then ResizePicture filedir & pFile10, m_mPicture10, 1
        
    End If
    
ExitF:
    exp_conn.Close
    Set exp_conn = Nothing
    Exit Sub
ErrorHandler:
    exp_conn.Close
    Set exp_conn = Nothing
    'MsgBox "Display_VMSMsgPic---- " & Err.Description
    Resume Next
End Sub
  Private Function Find_PicCodeFile(exp_conn As ADODB.Connection, code As Variant) As String
  On Error Resume Next
    Find_PicCodeFile = ""
    On Error GoTo ErrorHandler
    Dim strSQL As String
    Dim rstlink As ADODB.Recordset
    Dim strfile As String
    Dim codeid As String
        
    If IsNull(code) Or code = "" Then
        'MsgBox "codeid is null"
        Exit Function
    Else
         'MsgBox "codeid is not null"
    End If
    
    codeid = CStr(code)
    'Dim exp_conn As ADODB.Connection
'    Set exp_conn = OpenDBOConn
'    If exp_conn Is Nothing Then
'            'MsgBox "Can't open DB"
'            Call gLogMsgHandler("Can't open DB for accessing table DBO.PIC_CODE")
'            Exit Function
'    End If
            
    Set rstlink = New ADODB.Recordset
    'strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid)
    strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid) & "AND ITS_ID='EMAS'"
    'MsgBox strSQL
    rstlink.Open strSQL, _
                exp_conn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    'MsgBox "Open Table OK"
    
    If Not rstlink.EOF Then
        rstlink.MoveFirst
        If Not IsNull(rstlink!PIC_FILE_NAME) Then
            Find_PicCodeFile = rstlink!PIC_FILE_NAME
        Else
            Find_PicCodeFile = ""
        End If
   Else
        'MsgBox "There is no this ZONE Info."
    End If

    rstlink.Close
    Set rstlink = Nothing
    'exp_conn.Close
    'Set exp_conn = Nothing
    Exit Function
ErrorHandler:
    rstlink.Close
    Set rstlink = Nothing
    'exp_conn.Close
    'Set exp_conn = Nothing
    'MsgBox "Globals: process_AIDLinks: " & Err.Description
    Resume Next
    
  End Function


Private Sub ShowTipText(text As String)
On Error Resume Next
  'set the caption
  m_pLabel.Caption = text
  m_pLabel.Left = 50
  m_pLabel.Top = 0
  
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  
  ' position the picture
  'm_pPicture.Width = m_pLabel.Width + 50
  frmMapTips.Left = pT.X * Screen.TwipsPerPixelX + 50
  frmMapTips.Top = pT.Y * Screen.TwipsPerPixelY - frmMapTips.Height - 50
  'frmMapTips.Width = m_pPicture.Width + 50
  frmMapTips.Visible = True
  m_pPicture.Visible = True
End Sub
Private Sub ShowFirePlanText(text0 As String)
On Error Resume Next
'  m_fplanPicture.Visible = False
'  Dim iret As Long
'  iret = SetParent(m_fplanPicture.hwnd, m_pApp.hwnd)
'
'  m_fplanPicture.Height = m_fplanPicture.TextHeight(text0)
'  'm_fplanPicture.Top = 4500
'  m_fplanPicture.Top = Screen.Height - m_fplanPicture.Height - 1500
'  'm_fplanPicture.Left = 400 + (Screen.TwipsPerPixelX * 1280)
'  m_fplanPicture.Left = 1000
'  stext0 = text0
'  m_fplanPicture.Visible = True
'  'frmfireplan.render_fire_plan text0
'  'm_dispTimer.Enabled = True
'  m_dispTimer.Interval = 200
End Sub
Private Function MouseOver_TotalSelectedFeatures(pDoc As IMxDocument, pPt As IPoint, avms_fclyr As IFeatureLayer, _
    evms_clyr As IFeatureLayer, tvms_fclyr As IFeatureLayer, tid_fclyr As IFeatureLayer, vsl_fclyr As IFeatureLayer) As Collection
On Error GoTo ErrorHandler
    Dim pMap As IMap
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
    Dim pDisTable As IDisplayTable
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim pFeature As IFeature
    Dim pFeatures As Collection
    
    Set pMap = pDoc.FocusMap
    Set pTopo = pPt
    Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    
    Set pFeatures = New Collection
    '-----------------Search for  avms_fclyr---------------
    If Not avms_fclyr Is Nothing Then
        Set pDisTable = avms_fclyr
        Set pFeatureClass = pDisTable.DisplayTable
       
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeature = pFeatCursor.NextFeature
            
        If Not pFeature Is Nothing Then
            Do While Not pFeature Is Nothing
              pFeatures.Add pFeature
              Set pFeature = pFeatCursor.NextFeature
            Loop
        End If
    End If
    '-----------------Search for  evms_fclyr---------------
    If Not evms_clyr Is Nothing Then
        Set pDisTable = evms_clyr
        Set pFeatureClass = pDisTable.DisplayTable
       
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeature = pFeatCursor.NextFeature
            
        If Not pFeature Is Nothing Then
            Do While Not pFeature Is Nothing
              pFeatures.Add pFeature
              Set pFeature = pFeatCursor.NextFeature
            Loop
        End If
    End If
    '-----------------Search for  tvms_fclyr---------------
    If Not tvms_fclyr Is Nothing Then
        Set pDisTable = tvms_fclyr
        Set pFeatureClass = pDisTable.DisplayTable
        
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeature = pFeatCursor.NextFeature
        
        If Not pFeature Is Nothing Then
            Do While Not pFeature Is Nothing
              pFeatures.Add pFeature
              Set pFeature = pFeatCursor.NextFeature
            Loop
        End If
    End If
    '-----------------Search for  tid_fclyr---------------
    If Not tid_fclyr Is Nothing Then
        Set pDisTable = tid_fclyr
        Set pFeatureClass = pDisTable.DisplayTable
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeature = pFeatCursor.NextFeature
        
        If Not pFeature Is Nothing Then
            Do While Not pFeature Is Nothing
              pFeatures.Add pFeature
              Set pFeature = pFeatCursor.NextFeature
            Loop
        End If
    End If
    '-----------------Search for  vsl_fclyr---------------
    If Not vsl_fclyr Is Nothing Then
        Set pDisTable = vsl_fclyr
        Set pFeatureClass = pDisTable.DisplayTable
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeature = pFeatCursor.NextFeature
        
        If Not pFeature Is Nothing Then
            Do While Not pFeature Is Nothing
              pFeatures.Add pFeature
              Set pFeature = pFeatCursor.NextFeature
            Loop
        End If
    End If
    
    Set MouseOver_TotalSelectedFeatures = pFeatures
    Exit Function
ErrorHandler:
  'MsgBox "KPETunnel_Control.MouseOver_TotalSelectedFeatures:  " & Err.Description
  Resume Next
End Function

Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  Set m_pBitmap = LoadResPicture("KPETUN", vbResBitmap)
  ICommand_Bitmap = m_pBitmap
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "kpetun_Control"
End Property

Private Property Get ICommand_Category() As String
  ICommand_Category = "iw_gis Com/tools"
End Property

Private Property Get ICommand_Checked() As Boolean
  ICommand_Checked = False
End Property

Private Property Get ICommand_Enabled() As Boolean
  ICommand_Enabled = True
End Property

Private Property Get ICommand_HelpContextID() As Long

End Property

Private Property Get ICommand_HelpFile() As String

End Property

Private Property Get ICommand_Message() As String
  ICommand_Message = "KPE Tunnel Control"
End Property

Private Property Get ICommand_Name() As String
  ICommand_Name = "Itransport_Iwgis.kpetun_control"
End Property

Private Sub ICommand_OnClick()
On Error GoTo ErrorHandler
  'Initialize everything
  Dim pDoc As IMxDocument
  Dim pActiveView As IActiveView
  Dim pMap As IMap
  Dim iret As Long
  Set pDoc = m_pApp.Document
  Set pMap = pDoc.FocusMap
  Set pActiveView = pDoc.FocusMap
  
  Set m_pTimer = blankfrm.MoveTimer
  Set m_dispTimer = blankfrm.DispTimer
  
'  frmMapTips.Show
'  Set m_pTimer = frmMapTips.tmrToolTip
'  Set m_pPicture = frmMapTips.picToolTip
'  Set m_pLabel = frmMapTips.lblToolTip
'  frmMapTips.Visible = False
'  m_pPicture.Visible = False
'  m_pPicture.BackColor = vbInfoBackground

' Initialize for KPE Tunnel VMS 10 pages Message display
  frmkpevms.Visible = False
  Set m_mPicture1 = frmkpevms.vmsPicture1
  m_mPicture1.AutoRedraw = True
  m_mPicture1.Visible = False
  Set m_mPicture2 = frmkpevms.vmsPicture2
  m_mPicture2.AutoRedraw = True
  m_mPicture2.Visible = False
  Set m_mPicture3 = frmkpevms.vmsPicture3
  m_mPicture3.AutoRedraw = True
  m_mPicture3.Visible = False
  Set m_mPicture4 = frmkpevms.vmsPicture4
  m_mPicture4.AutoRedraw = True
  m_mPicture4.Visible = False
  Set m_mPicture5 = frmkpevms.vmsPicture5
  m_mPicture5.AutoRedraw = True
  m_mPicture5.Visible = False
  Set m_mPicture6 = frmkpevms.vmsPicture6
  m_mPicture6.AutoRedraw = True
  m_mPicture6.Visible = False
  Set m_mPicture7 = frmkpevms.vmsPicture7
  m_mPicture7.AutoRedraw = True
  m_mPicture7.Visible = False
  Set m_mPicture8 = frmkpevms.vmsPicture8
  m_mPicture8.AutoRedraw = True
  m_mPicture8.Visible = False
  Set m_mPicture9 = frmkpevms.vmsPicture9
  m_mPicture9.AutoRedraw = True
  m_mPicture9.Visible = False
  Set m_mPicture10 = frmkpevms.vmsPicture10
  m_mPicture10.AutoRedraw = True
  m_mPicture10.Visible = False
  
  iret = SetParent(m_mPicture1.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture2.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture3.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture4.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture5.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture6.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture7.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture8.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture9.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture10.hwnd, m_pApp.hwnd)
  
  Exit Sub
ErrorHandler:
  'MsgBox "PMCSControl_OnCreate - " & Err.Description
  Resume Next
End Sub

Private Sub ICommand_OnCreate(ByVal hook As Object)
  Set m_pApp = hook
End Sub

Private Property Get ICommand_Tooltip() As String
  ICommand_Tooltip = "KPETunnel_Control"
End Property

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
    ITool_Cursor = LoadResPicture("CKPETUN", vbResCursor)
End Property

Private Function ITool_Deactivate() As Boolean
On Error GoTo EH
  Dim pDoc As IMxDocument
  Dim pActiveView As IActiveView
  Dim pMap As IMap
  Set pDoc = m_pApp.Document
  Set pMap = pDoc.FocusMap
  Set pActiveView = pDoc.FocusMap
  Set m_pTimer = Nothing
  Set m_dispTimer = Nothing
        
'  Set m_pPicture = Nothing
'  Set m_pLabel = Nothing
'  Unload frmMapTips
  Set m_mPicture1 = Nothing
  Set m_mPicture2 = Nothing
  Set m_mPicture3 = Nothing
  Set m_mPicture4 = Nothing
  Set m_mPicture5 = Nothing
  Set m_mPicture6 = Nothing
  Set m_mPicture7 = Nothing
  Set m_mPicture8 = Nothing
  Set m_mPicture9 = Nothing
  Set m_mPicture10 = Nothing
  Unload frmkpevms
  
  Set m_pApp.CurrentTool = Nothing
  pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, pActiveView.Extent
  pMap.ClearSelection
  ITool_Deactivate = True
  
  Exit Function
  
EH:
  'MsgBox "PMCSControl_Deactivate: " & Err.Description
  Resume Next
End Function

Private Function ITool_OnContextMenu(ByVal X As Long, ByVal Y As Long) As Boolean
On Error GoTo EH

    Exit Function
    
EH:
  'MsgBox "PMCSControl_OnContextMenu: " & Err.Description
  Resume Next
End Function

Private Sub ITool_OnDblClick()

End Sub

Private Sub ITool_OnKeyDown(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnKeyUp(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnMouseDown(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
On Error GoTo EH
     If Button <> 1 Then Exit Sub
     
     Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, dCount As Long, lNum As Long, flag As Long
     Dim Player As ILayer
     Dim pdGpLayer As esriCore.ICompositeLayer
     Dim pActiveView As IActiveView
     Set pDoc = m_pApp.Document
     Set pMap = pDoc.FocusMap
     Set pActiveView = pDoc.FocusMap
      
'     Set m_avmsFLayer = Nothing
'     Set m_evmsFLayer = Nothing
'     Set m_tvmsFLayer = Nothing
'     Set m_tidFLayer = Nothing
'     Set m_tledFLayer = Nothing
'     Set m_vslFLayer = Nothing
'     Set m_aidcFLayer = Nothing
     Set m_cctcFLayer = Nothing
     m_subsys = ""
     
     'Close_VMSMsgDlg
      
     m_dispTimer.Interval = 0
'     frmfireplan.Visible = False
'     Unload frmfireplan
        
     flag = 0
     lNum = 0
        
     For lLoop = 0 To pMap.LayerCount - 1
        
        If UCase(pMap.Layer(lLoop).name) = "KPE_TUN_CCTC" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_AVMS_MSG" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_avmsFLayer = pdGpLayer.Layer(dCount)
'                                'MsgBox "SubLayer_Name=" & m_lusFLayer.name
'                                'Exit For
'                            End If
'                        End If
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_TVMS_MSG_PAGE1" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_tvmsFLayer = pdGpLayer.Layer(dCount)
'                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
'                                'Exit For
'                            End If
'                        End If
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_EVMS_MSG" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_evmsFLayer = pdGpLayer.Layer(dCount)
'                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
'                                'Exit For
'                            End If
'                        End If
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_TID_MSG_PAGE1" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_tidFLayer = pdGpLayer.Layer(dCount)
'                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
'                                'Exit For
'                            End If
'                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_CCTC" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_cctcFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        
     Next
    
     pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
     pMap.ClearSelection
     'End Search---------------------------------------------------
     m_pX = X
     m_pY = Y
     Dim lIndex1 As Long, lIndex0 As Long
     Dim sString0 As String, sString1 As String, sString2 As String, sString3 As String
     Dim sString4 As String, sString5 As String, sString6 As String, sString7 As String
     Dim sString8 As String, sString9 As String, sString10 As String
     Dim sPic1 As String, sPic2 As String, sPic3 As String, sPic4 As String
     Dim sPic5 As String, sPic6 As String, sPic7 As String, sPic8 As String
     Dim sPic9 As String, sPic10 As String
     
     Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor, pPt As IPoint
     Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry, pApp As IMxApplication
     Dim pFeat As IFeature
     Dim pFeatureClass As IFeatureClass
     Dim pDisTable As IDisplayTable
     Dim strShapeFieldName As String
    
     Set pApp = m_pApp
     Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
     Set pTopo = pPt
     Set pFilter = New SpatialFilter
     'Set pBufGeom = pTopo.Buffer(40) '10
     Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
     Set pFilter.Geometry = pBufGeom
     pFilter.SpatialRel = esriSpatialRelIntersects
       
     '---------------------------For KPE TUNNEL AVMS ALL MESSAGE DISPLAY---------------------------
'     If flag = 0 And (Not m_avmsFLayer Is Nothing) Then
'        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
'        Set pFilter.Geometry = pBufGeom
'        Set pDisTable = m_avmsFLayer
'        Set pFeatureClass = pDisTable.DisplayTable
'        'Set pFeatureClass = m_avmsFLayer.FeatureClass
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeat = pFeatCursor.NextFeature
'        'MsgBox "m_avmsFLayer.name=" & m_avmsFLayer.name
'        If pFeat Is Nothing Then
'            'MsgBox "Can't find a AVMS Feature"
'            flag = 0
'        Else
'            'MsgBox "Find a AVMS Feature"
'            flag = 1
'
'            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID")
'            If lIndex0 = -1 Then
'                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString0
'            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG01")
'            If lIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString1
'             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG02")
'            If lIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString2
'             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG03")
'            If lIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString3
'            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG04")
'            If lIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString4
'            If IsNull(sString4) Or sString4 = "" Then
'                 Display_VMSMsgDlg sString0, False, sString1, sString2, sString3
'            Else
'                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG05")
'                If lIndex0 = -1 Then Exit Sub
'                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
'                'MsgBox "eqt_id=" & sString5
'                If IsNull(sString5) Or sString5 = "" Then
'                    Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4
'                Else
'                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG06")
'                    If lIndex0 = -1 Then Exit Sub
'                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
'                    'MsgBox "eqt_id=" & sString6
'                    If IsNull(sString6) Or sString6 = "" Then
'                        Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4, sString5
'                    Else
'                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG07")
'                        If lIndex0 = -1 Then Exit Sub
'                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
'                        'MsgBox "eqt_id=" & sString7
'                        If IsNull(sString7) Or sString7 = "" Then
'                            Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4, sString5, sString6
'                        Else
'                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG08")
'                            If lIndex0 = -1 Then Exit Sub
'                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
'                            'MsgBox "eqt_id=" & sString8
'                            If IsNull(sString8) Or sString8 = "" Then
'                                Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4, sString5, sString6, sString7
'                            Else
'                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG09")
'                                If lIndex0 = -1 Then Exit Sub
'                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
'                                'MsgBox "eqt_id=" & sString9
'                                If IsNull(sString9) Or sString9 = "" Then
'                                    Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4, sString5, _
'                                        sString6, sString7, sString8
'                                Else
'                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG10")
'                                    If lIndex0 = -1 Then Exit Sub
'                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
'                                    'MsgBox "eqt_id=" & sString10
'                                    If IsNull(sString10) Or sString10 = "" Then
'                                        Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4, sString5, _
'                                            sString6, sString7, sString8, sString9
'                                    Else
'                                        Display_VMSMsgDlg sString0, False, sString1, sString2, sString3, sString4, sString5, _
'                                            sString6, sString7, sString8, sString9, sString10
'                                    End If
'                                End If
'                            End If
'                        End If
'                    End If
'                End If
'            End If
'            'MsgBox "before Flash"
'            'FlashFeature pFeat, pDoc
'
'            Exit Sub
'        End If
'    Else
'        flag = 0
'    End If
     '---------------------------For KPE Tunnel TVMS ALL MESSAGE DISPLAY-----------------------
'    If flag = 0 And (Not m_tvmsFLayer Is Nothing) Then
'        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
'        Set pFilter.Geometry = pBufGeom
'
'        Set pFeatureClass = m_tvmsFLayer.FeatureClass
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeat = pFeatCursor.NextFeature
'
'        If pFeat Is Nothing Then
'            'MsgBox "Can't find a VMS Feature"
'            flag = 0
'        Else
'            'MsgBox "Find a VMS Feature"
'            flag = 1
'            lIndex0 = pFeat.Fields.FindField("EQT_ID")
'            If lIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString0
'            lIndex1 = pFeat.Fields.FindField("TYPE")
'            If lIndex1 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex1)) Then sString1 = pFeat.Value(lIndex1)
'            'MsgBox "sString=" & sString1
'
'            FlashFeature pFeat, pDoc
'
'            Exit Sub
'        End If
'    Else
'        flag = 0
'    End If
    '---------------------------For KPE Tunnel EVMS ALL MESSAGE DISPLAY----------------------------
'    If flag = 0 And (Not m_evmsFLayer Is Nothing) Then
'        'MsgBox "name=" & m_tptzFLayer.name
'        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
'        Set pFilter.Geometry = pBufGeom
'
'        Set pFeatureClass = m_evmsFLayer.FeatureClass
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        'pFilter.whereClause = "EWAY_CODE=0"
'        'MsgBox "name=" & pFeatureClass.AliasName
'
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeat = pFeatCursor.NextFeature
'
'        If pFeat Is Nothing Then
'            'MsgBox "Can't find a SCM Feature"
'            flag = 0
'        Else
'            'MsgBox "Find a SCM Feature"
'            flag = 1
'            lIndex0 = pFeat.Fields.FindField("EQT_ID")
'            If lIndex0 = -1 Then
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString0
'            'FlashFeature pFeat, pDoc
'            'Call Send_messageEQ_CTL("CAM", "PTZ", sString0)
'            'MsgBox "The CAM: PTZ Control Command is sent to CCM for Eqt_id=" & sString0
'            Exit Sub
'        End If
'    Else
'        flag = 0
'    End If
'    '---------------------------For KPE Tunnel TID ALL MESSAGE DISPLAY----------------------------
'    If flag = 0 And (Not m_tidFLayer Is Nothing) Then
'        'MsgBox "name=" & m_tptzFLayer.name
'        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
'        Set pFilter.Geometry = pBufGeom
'
'        Set pFeatureClass = m_tidFLayer.FeatureClass
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        'pFilter.whereClause = "EWAY_CODE=0"
'        'MsgBox "name=" & pFeatureClass.AliasName
'
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeat = pFeatCursor.NextFeature
'
'        If pFeat Is Nothing Then
'            'MsgBox "Can't find a SCM Feature"
'            flag = 0
'        Else
'            'MsgBox "Find a SCM Feature"
'            flag = 1
'            lIndex0 = pFeat.Fields.FindField("EQT_ID")
'            If lIndex0 = -1 Then
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString0
'            'FlashFeature pFeat, pDoc
'            'Call Send_messageEQ_CTL("CAM", "PTZ", sString0)
'            'MsgBox "The CAM: PTZ Control Command is sent to CCM for Eqt_id=" & sString0
'            Exit Sub
'        End If
'    Else
'        flag = 0
'    End If
    '---------------------------For Tunnel CCTC CAMERA Control-------------------------------------
    If flag = 0 And (Not m_cctcFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_cctcFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            'MsgBox "Can't find a SCM Feature"
            flag = 0
        Else
            'MsgBox "Find a CCTC Feature"
            'Only det controlled on CTE Tunnel
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("CAM", "CCTC", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    
    '-----------------------------end-----------------------------------------------------------
    Exit Sub
EH:
  MsgBox "PMCSControl_OnMouseDown: " & Err.Description
  Resume Next
End Sub

Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
  m_pX = X
  m_pY = Y
  
  Call Disable_VMSMsgView
  
  If m_pTimer.Interval = 0 Then  ' start the timer
    m_pLastX = X
    m_pLastY = Y
    m_pTimer.Interval = 100
    m_dispTimer.Interval = 0
  Else  ' hide the tooltip
    'frmMapTips.Visible = False
    'm_pPicture.Visible = False
  End If
End Sub

Private Sub ITool_OnMouseUp(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)

End Sub
Private Sub ITool_Refresh(ByVal hDC As esriCore.OLE_HANDLE)

End Sub

Private Sub m_dispTimer_Timer()
On Error Resume Next
    If m_mPicture10.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
       m_mPicture5.Refresh
       m_mPicture6.Refresh
       m_mPicture7.Refresh
       m_mPicture8.Refresh
       m_mPicture9.Refresh
       m_mPicture10.Refresh
    ElseIf m_mPicture9.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
       m_mPicture5.Refresh
       m_mPicture6.Refresh
       m_mPicture7.Refresh
       m_mPicture8.Refresh
       m_mPicture9.Refresh
    ElseIf m_mPicture8.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
       m_mPicture5.Refresh
       m_mPicture6.Refresh
       m_mPicture7.Refresh
       m_mPicture8.Refresh
    ElseIf m_mPicture7.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
       m_mPicture5.Refresh
       m_mPicture6.Refresh
       m_mPicture7.Refresh
    ElseIf m_mPicture6.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
       m_mPicture5.Refresh
       m_mPicture6.Refresh
    ElseIf m_mPicture5.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
       m_mPicture5.Refresh
    ElseIf m_mPicture4.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
       m_mPicture4.Refresh
    ElseIf m_mPicture3.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
       m_mPicture3.Refresh
    ElseIf m_mPicture2.Visible Then
       m_mPicture1.Refresh
       m_mPicture2.Refresh
    ElseIf m_mPicture1.Visible Then
        m_mPicture1.Refresh
    End If
End Sub
Private Sub m_pTimer_Timer()
On Error GoTo EH
  If m_pX = m_pLastX And m_pY = m_pLastY Then
    ' mouse didn't move, for Mouse Over Layer
     Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, dCount As Long, lNum As Long, flag As Long
     Dim Player As ILayer
     Dim pdGpLayer As esriCore.ICompositeLayer
     Dim pActiveView As IActiveView
     Set pDoc = m_pApp.Document
     Set pMap = pDoc.FocusMap
     Set pActiveView = pDoc.FocusMap
      
     'Set m_lusFLayer = Nothing
     Set m_avmsFLayer = Nothing
     Set m_evmsFLayer = Nothing
     Set m_tvmsFLayer = Nothing
     Set m_tidFLayer = Nothing
     Set m_tledFLayer = Nothing
     Set m_vslFLayer = Nothing
     Set m_aidcFLayer = Nothing
     Set m_cctcFLayer = Nothing
     m_subsys = ""
     
'     Close_VMSMsgDlg
'     m_dispTimer.Interval = 0
'     frmfireplan.Visible = False
'     Unload frmfireplan
     lNum = 0
        
     For lLoop = 0 To pMap.LayerCount - 1
        
        If UCase(pMap.Layer(lLoop).name) = "KPE_TUN_VMS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                'MsgBox pdGpLayer.Count
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_AVMS_MSG" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_avmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lusFLayer.name
                            End If
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TVMS_MSG_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_tvmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.name
                                'Exit For
                            End If
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_EVMS_MSG_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_evmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_TUN_TID_MSG_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_tidFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_VSL_MSG_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_vslFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    End If
'                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_CCTC" Then
'                        If pdGpLayer.Layer(dCount).Visible Then
'                            Set m_cctcFLayer = pdGpLayer.Layer(dCount)
'                            'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
'                            'Exit For
'                        End If
'                    End If
                Next dCount
            End If
        End If
        
     Next lLoop
    
     'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
     'pMap.ClearSelection
     'End Search---------------------------------------------------
     m_pTimer.Interval = 0
'     m_pX = X
'     m_pY = Y
     Dim lIndex1 As Long, lIndex0 As Long
     Dim sString0 As String, sString1 As String, sString2 As String, sString3 As String
     Dim sString4 As String, sString5 As String, sString6 As String, sString7 As String
     Dim sString8 As String, sString9 As String, sString10 As String
     Dim pcode1 As String, pcode2 As String, pcode3 As String, pcode4 As String
     Dim pcode5 As String, pcode6 As String, pcode7 As String, pcode8 As String
     Dim pcode9 As String, pcode10 As String
          
     Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
     Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
     Dim pPt As IPoint
     Dim pApp As IMxApplication
     Dim pFeat As IFeature
     Dim pFeatureClass As IFeatureClass
     Dim pDisTable As IDisplayTable
     Dim strShapeFieldName As String
    
     Set pApp = m_pApp
     Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
     
'     Set pTopo = pPt
'     Set pFilter = New SpatialFilter
'     Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
'     Set pFilter.Geometry = pBufGeom
'     pFilter.SpatialRel = esriSpatialRelIntersects
      '----------------Search ClosedFeat by Space----------------------------------------
     Dim pSelected As Collection
     Set pSelected = MouseOver_TotalSelectedFeatures(pDoc, pPt, m_avmsFLayer, m_evmsFLayer, _
        m_tvmsFLayer, m_tidFLayer, m_vslFLayer)
            
     If pSelected.Count = 0 Then Exit Sub
     'MsgBox "pSelected.Count=" & pSelected.Count
     GetClosestFeatureInCol pMap, pSelected, pPt, pFeat
    
     Dim faname As String
     Dim pDS As IDataset
     Set pDS = pFeat.Class
     faname = pDS.name
     'MsgBox "Feat_Class.Name=" & pDS.name
     '---------------------------For KPE TUNNEL AVMS ALL MESSAGE DISPLAY---------------------------
     If (Not m_avmsFLayer Is Nothing) Then
'        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
'        Set pFilter.Geometry = pBufGeom
'        Set pFeatureClass = m_avmsFLayer.FeatureClass
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeat = pFeatCursor.NextFeature
'        'MsgBox "m_avmsFLayer.name=" & m_avmsFLayer.name
'        If pFeat Is Nothing Then
'            'MsgBox "Can't find a AVMS Feature"
'            flag = 0
'        Else
'            'MsgBox "Find a AVMS Feature"
'            flag = 1
         Set pDisTable = m_avmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         If faname = pDS.name Then
            'MsgBox "This feat belongs to VMS"
            Call Disable_VMSMsgView
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString1
             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG03")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString3
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG04")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString4
            If IsNull(sString3) Or Trim(sString3) = "" Then Exit Sub
            
            If IsNull(sString4) Or Trim(sString4) = "" Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3
            Else
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                If IsNull(sString5) Or Trim(sString5) = "" Then
                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    If IsNull(sString6) Or Trim(sString6) = "" Then
                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        If IsNull(sString7) Or Trim(sString7) = "" Then
                            Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            If IsNull(sString8) Or Trim(sString8) = "" Then
                                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                If IsNull(sString9) Or Trim(sString9) = "" Then
                                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_AVMS.MSG10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & sString10
                                    If IsNull(sString10) Or Trim(sString10) = "" Then
                                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9
                                    Else
                                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9, sString10
                                    End If
                                End If
                            End If
                        End If
                    End If
                End If
            End If
            'MsgBox "before Flash"
           
            Exit Sub
        End If
    End If
     '---------------------------For KPE Tunnel TVMS ALL MESSAGE DISPLAY-----------------------
    If (Not m_tvmsFLayer Is Nothing) Then
         Set pDisTable = m_tvmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call Disable_VMSMsgView
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "msg01=" & sString1
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE1")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE2")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode2 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode2
            
             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG03")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
            'MsgBox "Page3=" & sString3
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE3")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode3 = CStr(pFeat.Value(lIndex0))
            'MsgBox "pcode3=" & CInt(pcode3)
            If (IsNull(sString3) Or Trim(sString3) = "") And (IsNull(pcode3) Or CInt(pcode3) <= 0) Then Exit Sub
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG04")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString4
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE4")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode4 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode4
            If (IsNull(sString4) Or Trim(sString4) = "") And (IsNull(pcode4) Or CInt(pcode4) <= 0) Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3
                Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3
                'Display_VMSMsgPic pcode1, pcode2, pcode3
                
            Else
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE5")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then pcode5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & pcode5
                
                If (IsNull(sString5) Or Trim(sString5) = "") And (IsNull(pcode5) Or CInt(pcode5) <= 0) Then
                    Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4
                    'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4
                Else
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE6")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & pcode6
                    If (IsNull(sString6) Or Trim(sString6) = "") And (IsNull(pcode6) Or CInt(pcode6) <= 0) Then
                        Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4, pcode5
                        Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5
                        'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5
                    Else
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE7")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then pcode7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & pcode7
                        If (IsNull(sString7) Or Trim(sString7) = "") And (IsNull(pcode7) Or CInt(pcode7) <= 0) Then
                            Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                            Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                            'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                        Else
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE8")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then pcode8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & pcode8
                            If (IsNull(sString8) Or Trim(sString8) = "") And (IsNull(pcode8) Or CInt(pcode8) <= 0) Then
                                Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                                Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                                'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                            Else
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE9")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then pcode9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & pcode9
                                If (IsNull(sString9) Or Trim(sString9) = "") And (IsNull(pcode9) Or CInt(pcode9) <= 0) Then
                                    Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                    Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                    'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                Else
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.MSG10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & sString10
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TVMS.GRAPHIC_CODE10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & pcode10
                                    If (IsNull(sString10) Or Trim(sString10) = "") And (IsNull(pcode10) Or CInt(pcode10) <= 0) Then
                                        Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                                        Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9
                                        'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                                    Else
                                        Display_VMSMsgPic_AtCeter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                                        Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9, sString10
                                        'Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                                    End If
                                End If
                            End If
                        End If
                    End If
                End If
            End If
            Exit Sub
        End If
    End If
    '---------------------------For KPE Tunnel EVMS ALL MESSAGE DISPLAY----------------------------
    If (Not m_evmsFLayer Is Nothing) Then
         Set pDisTable = m_evmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         If faname = pDS.name Then
            'MsgBox "This feat belongs to VMS"
            Call Disable_VMSMsgView
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString1
             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG03")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString3
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG04")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString4
            If IsNull(sString3) Or Trim(sString3) = "" Then Exit Sub
            
            If IsNull(sString4) Or Trim(sString4) = "" Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3
            Else
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                If IsNull(sString5) Or Trim(sString5) = "" Then
                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    If IsNull(sString6) Or Trim(sString6) = "" Then
                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        If IsNull(sString7) Or Trim(sString7) = "" Then
                            Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            If IsNull(sString8) Or Trim(sString8) = "" Then
                                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                If IsNull(sString9) Or Trim(sString9) = "" Then
                                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_EVMS.MSG10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & sString10
                                    If IsNull(sString10) Or Trim(sString10) = "" Then
                                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9
                                    Else
                                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9, sString10
                                    End If
                                End If
                            End If
                        End If
                    End If
                End If
            End If
            Exit Sub
        End If
    End If
        
    '---------------------------For KPE Tunnel TID ALL MESSAGE DISPLAY----------------------------
    If (Not m_tidFLayer Is Nothing) Then
         Set pDisTable = m_tidFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call Disable_VMSMsgView
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "msg01=" & sString1
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE1")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE2")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode2 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode2
            
             lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG03")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
            'MsgBox "Page3=" & sString3
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE3")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode3 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id=" & pcode3
            If (IsNull(sString3) Or Trim(sString3) = "") And (IsNull(pcode3) Or CInt(pcode3) <= 0) Then Exit Sub
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG04")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString4
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE4")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode4 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode4
            If (IsNull(sString4) Or Trim(sString4) = "") And (IsNull(pcode4) Or CInt(pcode4) <= 0) Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgPic pcode1, pcode2, pcode3
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3
                
            Else
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE5")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then pcode5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & pcode5
                
                If (IsNull(sString5) Or Trim(sString5) = "") And (IsNull(pcode5) Or CInt(pcode5) <= 0) Then
                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE6")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & pcode6
                    If (IsNull(sString6) Or Trim(sString6) = "") And (IsNull(pcode6) Or CInt(pcode6) <= 0) Then
                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5
                        Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE7")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then pcode7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & pcode7
                        If (IsNull(sString7) Or Trim(sString7) = "") And (IsNull(pcode7) Or CInt(pcode7) <= 0) Then
                            Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                            Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE8")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then pcode8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & pcode8
                            If (IsNull(sString8) Or Trim(sString8) = "") And (IsNull(pcode8) Or CInt(pcode8) <= 0) Then
                                Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE9")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then pcode9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & pcode9
                                If (IsNull(sString9) Or Trim(sString9) = "") And (IsNull(pcode9) Or CInt(pcode9) <= 0) Then
                                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                    Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.MSG10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & sString10
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_TID.GRAPHIC_CODE10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & pcode10
                                    If (IsNull(sString10) Or Trim(sString10) = "") And (IsNull(pcode10) Or CInt(pcode10) <= 0) Then
                                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                                        Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9
                                    Else
                                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                                        Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9, sString10
                                    End If
                                End If
                            End If
                        End If
                    End If
                End If
            End If
            Exit Sub
        End If
    End If
    '---------------------------For KPE Tunnel VSL ALL MESSAGE DISPLAY----------------------------
    If (Not m_vslFLayer Is Nothing) Then
         Set pDisTable = m_vslFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call Disable_VMSMsgView
            
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE1")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE2")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode2 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode2
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE3")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode3 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id=" & pcode3
            If IsNull(pcode3) Or CInt(pcode3) <= 0 Then Exit Sub
            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE4")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode4 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode4
            If IsNull(pcode4) Or CInt(pcode4) <= 0 Then
                'MsgBox "pcode4 is not null or empty"
                Display_VMSMsgPic pcode1, pcode2, pcode3
                Display_VMSMsgView 0, True, sString0, "", "", ""
            Else
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE5")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then pcode5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & pcode5
                If IsNull(pcode5) Or CInt(pcode5) <= 0 Then
                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView 0, True, sString0, "", "", "", "", ""
                Else
                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE6")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & pcode6
                    If IsNull(pcode6) Or CInt(pcode6) <= 0 Then
                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5
                        Display_VMSMsgView 0, True, sString0, "", "", "", "", ""
                    Else
                        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE7")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then pcode7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & pcode7
                        If IsNull(pcode7) Or CInt(pcode7) <= 0 Then
                            Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                            Display_VMSMsgView 0, True, sString0, "", "", "", "", "", ""
                        Else
                            lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE8")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then pcode8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & pcode8
                            If IsNull(pcode8) Or CInt(pcode8) <= 0 Then
                                Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                                Display_VMSMsgView 0, True, sString0, "", "", "", "", "", "", ""
                            Else
                                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE9")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then pcode9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & pcode9
                                If IsNull(pcode9) Or CInt(pcode9) <= 0 Then
                                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                    Display_VMSMsgView 0, True, sString0, "", "", "", "", "", "", "", ""
                                Else
                                    lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_KPE_TUN_VSL.GRAPHIC_CODE10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & pcode10
                                    If IsNull(pcode10) Or CInt(pcode10) <= 0 Then
                                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                                        Display_VMSMsgView 0, True, sString0, "", "", "", "", "", "", "", "", ""
                                    Else
                                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                                        Display_VMSMsgView 0, True, sString0, "", "", "", "", "", "", "", "", "", ""
                                    End If
                                End If
                            End If
                        End If
                    End If
                End If
            End If
            Exit Sub
        End If
    End If
    '---------------------------For Tunnel CCTC CAMERA Control-------------------------------------
'    If flag = 0 And (Not m_cctcFLayer Is Nothing) Then
'        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
'        Set pFilter.Geometry = pBufGeom
'
'        Set pFeatureClass = m_cctcFLayer.FeatureClass
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeat = pFeatCursor.NextFeature
'        If pFeat Is Nothing Then
'            'MsgBox "Can't find a SCM Feature"
'            flag = 0
'        Else
'            'MsgBox "Find a det Feature"
'            'Only det controlled on CTE Tunnel
'            flag = 1
'            lIndex0 = pFeat.Fields.FindField("EQT_ID")
'            If lIndex0 = -1 Then
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            'MsgBox "eqt_id=" & sString0
'            FlashFeature pFeat, pDoc
'            Call Send_messageEQ_CTL("CAM", "CCTC", sString0)
'            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
'            Exit Sub
'
'        End If
'    Else
'        flag = 0
'    End If
    
    
  Else ' start over at the current location
    m_pLastX = m_pX
    m_pLastY = m_pY
  End If
  
  Exit Sub
  
EH:
  'MsgBox "PMCSControl_m_pTimer_Timer: " & Err.Description
  Resume Next
End Sub
Private Sub ResizePicture(filename As String, pBox As PictureBox, Optional lCenter As Variant)
  On Error Resume Next
    Dim lWidth      As Single, lHeight    As Single
    Dim lnewWidth   As Single, lnewHeight As Single
    Dim strdot As String
    Dim pPic As Picture
    Set pPic = LoadPicture(filename)
    lWidth = pBox.ScaleX(pPic.Width, vbHimetric, pBox.ScaleMode)
    lHeight = pBox.ScaleY(pPic.Height, vbHimetric, pBox.ScaleMode)
    lnewWidth = 0.6 * lWidth
    lnewHeight = 0.6 * lHeight
    pBox.AutoRedraw = True
    pBox.Picture = Nothing
    pBox.Cls
    If (IsMissing(lCenter)) Then
        pBox.PaintPicture pPic, 20, 20, lnewWidth, lnewHeight         'Show picture at left
    Else
        strdot = "......................"
        pBox.Width = pBox.TextWidth(strdot)
        'pBox.Height = 2 * (pBox.TextHeight(strdot) + pBox.TextHeight("ABCD"))
        pBox.CurrentX = 0
        pBox.CurrentY = 0
        pBox.PaintPicture pPic, (pBox.Width - lnewWidth) / 2, 1, lnewWidth, lnewHeight 'Show picture at center
    End If
    Set pBox.Picture = pBox.Image
  End Sub
