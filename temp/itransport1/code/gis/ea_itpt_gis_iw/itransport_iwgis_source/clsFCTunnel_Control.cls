VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "FCTunnel_Control"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
'-----------------------IW_GIS Class Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 12/04/2007
'FileName: FCTunnel_Control.Cls
'-------------------------------------------------------------------
' This module also applies to WVT - osh 2011

Option Explicit
Private m_pBitmap As IPictureDisp

Private Declare Sub Sleep Lib "kernel32" (ByVal dwMilliseconds As Long)

Private m_pX As Single      ' current x position
Private m_pY As Single      ' current y position
Private m_pLastX As Single  ' x position when timer starts
Private m_pLastY As Single  ' y position when timer starts
Private m_pPicture As PictureBox
Private m_pLabel As Label

Private m_lusFLayer As IFeatureLayer    'For FCT Tunnel LUS
Private m_bvmsFLayer As IFeatureLayer   'for FCT Tunnel Big VMS
Private m_svmsFLayer As IFeatureLayer   'for FCT Tunnel Small VMS
Private m_nltnesFLayer  As IFeatureLayer   'for FCT Tunnel No Entry Sign and No Left Turn Sign

Private m_detFLayer As IFeatureLayer   'for FCT Tunnel Detection camera
Private m_ptzFLayer As IFeatureLayer   'for FCT Tunnel PTZ camera
Private m_jfnFLayer As IFeatureLayer   'for FCT Tunnel Jet Fan
Private m_beaFLayer As IFeatureLayer   'for FCT Tunnel Beacon Lights
Private m_tlsFLayer As IFeatureLayer   'for FCT Tunnel Lighting system
Private m_rbbiFLayer As IFeatureLayer   'for FCT Tunnel Radio-Rebroadcast
Private m_acmFLayer As IFeatureLayer   'for FCT Air-Condition in plant room
Private m_genFLayer As IFeatureLayer   'for FCT Power Generator in FCT Power View

Private m_rdFLayer As IFeatureLayer  'For expressway layer to search
Private m_kmFLayer As IFeatureLayer  'For expressway km Mark layer to search
Private m_fireZoneFLayer As IFeatureLayer    'For FCT Fire Zone, use for WSV Fire zone too (osh)

'***** for WSV added by osh
Private m_wsv_lusFLayer As IFeatureLayer    'For WSV Tunnel LUS
Private m_wsv_evmsFLayer As IFeatureLayer   'for WSV Tunnel EVMS
Private m_wsv_avmsFLayer As IFeatureLayer   'for WSV Tunnel AVMS
Private m_wsv_tsFLayer  As IFeatureLayer    'for WSV Tunnel Traffic Sign

Private m_wsv_detFLayer As IFeatureLayer   'for WSV Tunnel Detection camera
Private m_wsv_ptzFLayer As IFeatureLayer   'for WSV Tunnel PTZ camera
Private m_wsv_jfnFLayer As IFeatureLayer   'for WSV Measure Jet Fan
'Private m_wsv_jfngFLayer As IFeatureLayer   'for WSV Measure Jet Fan Group
'Private m_wsv_lscFLayer As IFeatureLayer   'for WSV Measure Jet Fan

Private m_wsv_beaFLayer As IFeatureLayer   'for WSV Tunnel Beacon Lights
Private m_wsv_tlcFLayer As IFeatureLayer   'for WSV Tunnel Lighting system control
Private m_wsv_rbbiFLayer As IFeatureLayer  'for WSV Tunnel Radio-Rebroadcast
Private m_wsv_acmFLayer As IFeatureLayer   'for WSV Air-Condition in plant room

Private m_wsv_genFLayer As IFeatureLayer   'for WSV Power Generator in FB
Private m_wsv_fopFLayer As IFeatureLayer   'for WSV FOP in FB
Private m_wsv_dorFLayer As IFeatureLayer   'for WSV DOR in FB
Private m_wsv_iascFLayer As IFeatureLayer   'for WSV IASC in FB
Private m_wsv_drtmFLayer As IFeatureLayer   'for WSV DRTM in FB

Private m_wsv_secuFLayer As IFeatureLayer   'for WSV Tunnel Security Doors
Private m_wsv_dctFLayer As IFeatureLayer   'for WSV Deluge counter in FPS
Private m_wsv_dsvFLayer As IFeatureLayer   'for WSV Deluge Valve in Tunnel

Private m_wsv_fireZoneFLayer As IFeatureLayer    'For WSV Fire Zone

'***** for SGT added by osh
Private m_sgt_lusFLayer As IFeatureLayer    'For SGT Tunnel LUS
Private m_sgt_evmsFLayer As IFeatureLayer   'for SGT Tunnel EVMS
Private m_sgt_avmsFLayer As IFeatureLayer   'for SGT Tunnel AVMS
Private m_sgt_tsFLayer  As IFeatureLayer    'for SGT Tunnel Traffic Sign

Private m_sgt_detFLayer As IFeatureLayer   'for SGT Tunnel Detection camera
Private m_sgt_ptzFLayer As IFeatureLayer   'for SGT Tunnel PTZ camera
Private m_sgt_jfnFLayer As IFeatureLayer   'for SGT Measure Jet Fan
'Private m_sgt_jfngFLayer As IFeatureLayer   'for SGT Measure Jet Fan Group
'Private m_sgt_lscFLayer As IFeatureLayer   'for SGT Measure Jet Fan

Private m_sgt_beaFLayer As IFeatureLayer   'for SGT Tunnel Beacon Lights
Private m_sgt_tlcFLayer As IFeatureLayer   'for SGT Tunnel Lighting system control
Private m_sgt_rbbiFLayer As IFeatureLayer  'for SGT Tunnel Radio-Rebroadcast
Private m_sgt_acmFLayer As IFeatureLayer   'for SGT Air-Condition in plant room

Private m_sgt_genFLayer As IFeatureLayer   'for SGT Power Generator in FB
Private m_sgt_fopFLayer As IFeatureLayer   'for SGT FOP in FB
Private m_sgt_dorFLayer As IFeatureLayer   'for SGT DOR in FB
Private m_sgt_iascFLayer As IFeatureLayer   'for SGT IASC in FB
Private m_sgt_drtmFLayer As IFeatureLayer   'for SGT DRTM in FB

Private m_sgt_secuFLayer As IFeatureLayer   'for SGT Tunnel Security Doors
Private m_sgt_dctFLayer As IFeatureLayer   'for SGT Deluge counter in FPS
Private m_sgt_dsvFLayer As IFeatureLayer   'for SGT Deluge Valve in Tunnel

Private m_sgt_fireZoneFLayer As IFeatureLayer    'For SGT Fire Zone

'********

Private m_subsys As String

Private pcsGpLayer As esriCore.ICompositeLayer

Private WithEvents m_pTimer As Timer
Attribute m_pTimer.VB_VarHelpID = -1
Private WithEvents m_dispTimer As Timer
Attribute m_dispTimer.VB_VarHelpID = -1
Private m_fplanPicture As PictureBox
'FCT vms display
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
Dim m_pArtIRctl As New Monitor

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
   
    frmfctvms.Visible = False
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
'  If Not picflag Then
'    Set m_mPicture1.Picture = Nothing
'    Set m_mPicture2.Picture = Nothing
'    Set m_mPicture3.Picture = Nothing
'    Set m_mPicture4.Picture = Nothing
'    Set m_mPicture5.Picture = Nothing
'    Set m_mPicture6.Picture = Nothing
'    Set m_mPicture7.Picture = Nothing
'    Set m_mPicture8.Picture = Nothing
'    Set m_mPicture9.Picture = Nothing
'    Set m_mPicture10.Picture = Nothing
'  End If
  
  If (IsMissing(page4)) Then
    'MsgBox "Display 3 pages"
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3
        
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3
    End If
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
    'MsgBox "page5=" & page5
    iret = SetParent(m_mPicture5.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   End If

    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    End If
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height _
        + m_mPicture4.Height + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + m_mPicture10.Height + 300) Then
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_mPicture1.Height + m_mPicture2.Height + m_mPicture3.Height + m_mPicture4.Height _
        + m_mPicture5.Height + m_mPicture6.Height + m_mPicture7.Height + m_mPicture8.Height + m_mPicture9.Height + m_mPicture10.Height + 600) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 600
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
Private Sub Display_VMSMsgFlash(flh1 As Variant, flh2 As Variant, flh3 As Variant, Optional flh4 As Variant, Optional flh5 As Variant, _
    Optional flh6 As Variant, Optional flh7 As Variant, Optional flh8 As Variant, Optional flh9 As Variant, Optional flh10 As Variant)
On Error GoTo ErrorHandler
    frmfctvms.render_vmsflashflag m_mPicture1, flh1
    frmfctvms.render_vmsflashflag m_mPicture2, flh2
    frmfctvms.render_vmsflashflag m_mPicture3, flh3
    
    If (IsMissing(flh4)) Then
        'MsgBox "flh4 is missing."
        Exit Sub
    End If
    If (IsMissing(flh5)) Then
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
    ElseIf (IsMissing(flh6)) Then
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
        frmfctvms.render_vmsflashflag m_mPicture5, flh5
    ElseIf (IsMissing(flh7)) Then
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
        frmfctvms.render_vmsflashflag m_mPicture5, flh5
        frmfctvms.render_vmsflashflag m_mPicture6, flh6
    ElseIf (IsMissing(flh8)) Then
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
        frmfctvms.render_vmsflashflag m_mPicture5, flh5
        frmfctvms.render_vmsflashflag m_mPicture6, flh6
        frmfctvms.render_vmsflashflag m_mPicture7, flh7
    ElseIf (IsMissing(flh9)) Then
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
        frmfctvms.render_vmsflashflag m_mPicture5, flh5
        frmfctvms.render_vmsflashflag m_mPicture6, flh6
        frmfctvms.render_vmsflashflag m_mPicture7, flh7
        frmfctvms.render_vmsflashflag m_mPicture8, flh8
    ElseIf (IsMissing(flh10)) Then
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
        frmfctvms.render_vmsflashflag m_mPicture5, flh5
        frmfctvms.render_vmsflashflag m_mPicture6, flh6
        frmfctvms.render_vmsflashflag m_mPicture7, flh7
        frmfctvms.render_vmsflashflag m_mPicture8, flh8
        frmfctvms.render_vmsflashflag m_mPicture9, flh9
    Else
        frmfctvms.render_vmsflashflag m_mPicture4, flh4
        frmfctvms.render_vmsflashflag m_mPicture5, flh5
        frmfctvms.render_vmsflashflag m_mPicture6, flh6
        frmfctvms.render_vmsflashflag m_mPicture7, flh7
        frmfctvms.render_vmsflashflag m_mPicture8, flh8
        frmfctvms.render_vmsflashflag m_mPicture9, flh9
        frmfctvms.render_vmsflashflag m_mPicture10, flh10
    End If

    Exit Sub
ErrorHandler:
    Resume Next
End Sub
Private Sub Display_VMSMsgPic(vmstype As String, lright As Boolean, pic1 As Variant, pic2 As Variant, pic3 As Variant, Optional pic4 As Variant, Optional pic5 As Variant, _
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
    'filedir = gresfilesDir & "graphic_code\"
    If vmstype = "BVMS" Then
        filedir = graphicfilesDir & "STIcons\BVMS\"
    Else
        filedir = graphicfilesDir & "STIcons\SVMS\"
    End If
    
    pFile1 = Trim(Find_PicCodeFile(exp_conn, pic1, vmstype))
    pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
    pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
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
    
    m_mPicture1.Width = frmfctvms.Config_Pictures_width(lright)
    m_mPicture2.Width = m_mPicture1.Width
    m_mPicture3.Width = m_mPicture1.Width
    m_mPicture4.Width = m_mPicture1.Width
    m_mPicture5.Width = m_mPicture1.Width
    m_mPicture6.Width = m_mPicture1.Width
    m_mPicture7.Width = m_mPicture1.Width
    m_mPicture8.Width = m_mPicture1.Width
    m_mPicture9.Width = m_mPicture1.Width
    m_mPicture10.Width = m_mPicture1.Width
    'MsgBox "lright=" & lright & "m_mPicture1.Width=" & m_mPicture1.Width
    If Not IsNull(pFile1) And pFile1 <> "" Then
        'MsgBox "FDir1=" & filedir & pFile1
        'm_mPicture1.Picture = LoadPicture(filedir & pFile1)
        ResizePicture filedir & pFile1, m_mPicture1, lright
    Else
        'MsgBox "FDir1 is empty."
    End If
    'MsgBox "pic3= " & pic3 & ",pFile3 = " & pFile3
    If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_mPicture2, lright
    If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_mPicture3, lright
    
'    m_mPicture1.Visible = True
'    m_mPicture2.Visible = True
'    m_mPicture3.Visible = True
     'MsgBox "after pic3 load"
    If (IsMissing(pic4)) Then
        'MsgBox "Pic4 is missing."
        GoTo ExitF
    End If
   
    If (IsMissing(pic5)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
       
    ElseIf (IsMissing(pic6)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, lright
        
    ElseIf (IsMissing(pic7)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, lright
         
    ElseIf (IsMissing(pic8)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, lright
       
    ElseIf (IsMissing(pic9)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, lright
        pFile8 = Find_PicCodeFile(exp_conn, pic8, vmstype)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8, lright
        
    ElseIf (IsMissing(pic10)) Then
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, lright
        pFile8 = Find_PicCodeFile(exp_conn, pic8, vmstype)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8, lright
        pFile9 = Find_PicCodeFile(exp_conn, pic9, vmstype)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile8, m_mPicture9, lright
        
    Else
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_mPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_mPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_mPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_mPicture7, lright
        pFile8 = Find_PicCodeFile(exp_conn, pic8, vmstype)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_mPicture8, lright
        pFile9 = Find_PicCodeFile(exp_conn, pic9, vmstype)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile9, m_mPicture9, lright
        pFile10 = Find_PicCodeFile(exp_conn, pic10, vmstype)
        'MsgBox "Code10=" & pic10 & ",File10=" & pFile10
        If Not IsNull(pFile10) And pFile10 <> "" Then ResizePicture filedir & pFile10, m_mPicture10, lright
        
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
  Private Sub ResizePicture(filename As String, pBox As PictureBox, lright As Boolean)
  On Error Resume Next
    Dim lWidth      As Single, lHeight    As Single
    Dim lnewWidth   As Single, lnewHeight As Single
    Dim pPic As Picture
    Set pPic = LoadPicture(filename)
    lWidth = pBox.ScaleX(pPic.Width, vbHimetric, pBox.ScaleMode)
    lHeight = pBox.ScaleY(pPic.Height, vbHimetric, pBox.ScaleMode)
    lnewWidth = 0.8 * lWidth
    lnewHeight = 0.8 * lHeight
    pBox.AutoRedraw = True
    pBox.Picture = Nothing
    pBox.Cls
    'pBox.Width = frmfctvms.Config_Pictures_width(lright)
    'pBox.PaintPicture pPic, 0, 0, lnewWidth, lnewHeight
    If lright Then
        pBox.PaintPicture pPic, (pBox.Width - lnewWidth - 90), 40, lnewWidth, lnewHeight
        'MsgBox "pBox.Width=" & pBox.Width & ",lnewWidth=" & lnewWidth
    Else
        pBox.PaintPicture pPic, (pBox.Width - lnewWidth) / 2, 60, lnewWidth, lnewHeight
    End If
    Set pBox.Picture = pBox.Image
  End Sub
  Private Function Find_PicCodeFile(exp_conn As ADODB.Connection, code As Variant, ptype As Variant) As String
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
    If ptype = "BVMS" Then
        strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid) & "AND ITS_ID='ST' AND EQUIP_TYPE='BVMS'"
    Else
        strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid) & "AND ITS_ID='ST' AND EQUIP_TYPE='SVMS'"
    End If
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
Private Function MouseOver_TotalSelectedFeatures(pDoc As IMxDocument, pPt As IPoint, bvms_fclyr As IFeatureLayer, _
    svms_fclyr As IFeatureLayer) As Collection
On Error GoTo ErrorHandler
    Dim pMap As IMap
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
    Dim pDisTable As IDisplayTable
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim pFeature As IFeature
    Dim pFeatures As Collection
    
    Set MouseOver_TotalSelectedFeatures = Nothing
    
    Set pMap = pDoc.FocusMap
    Set pTopo = pPt
    Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    
    Set pFeatures = New Collection
    '-----------------Search for  bvms_fclyr---------------
    If Not bvms_fclyr Is Nothing Then
        Set pDisTable = bvms_fclyr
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
    '-----------------Search for  svms_fclyr---------------
    If Not svms_fclyr Is Nothing Then
        Set pDisTable = svms_fclyr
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
  Set m_pBitmap = LoadResPicture("FCTUN", vbResBitmap)
  ICommand_Bitmap = m_pBitmap
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "fctun_Control"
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
  ICommand_Message = "FCT Tunnel Control"
End Property

Private Property Get ICommand_Name() As String
  ICommand_Name = "Itransport_Iwgis.fctun_control"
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
  Set m_fplanPicture = frmfireplan.pic_FirePlan
  m_fplanPicture.Visible = False
  Dim iret0 As Long
  iret0 = SetParent(m_fplanPicture.hwnd, m_pApp.hwnd)
'  frmMapTips.Show
'  Set m_pTimer = frmMapTips.tmrToolTip
'  Set m_pPicture = frmMapTips.picToolTip
'  Set m_pLabel = frmMapTips.lblToolTip
'  frmMapTips.Visible = False
'  m_pPicture.Visible = False
'  m_pPicture.BackColor = vbInfoBackground

' Initialize for FCT Tunnel VMS 10 pages Message display
  frmfctvms.Visible = False
  Set m_mPicture1 = frmfctvms.vmsPicture1
  m_mPicture1.AutoRedraw = True
  m_mPicture1.Visible = False
  Set m_mPicture2 = frmfctvms.vmsPicture2
  m_mPicture2.AutoRedraw = True
  m_mPicture2.Visible = False
  Set m_mPicture3 = frmfctvms.vmsPicture3
  m_mPicture3.AutoRedraw = True
  m_mPicture3.Visible = False
  Set m_mPicture4 = frmfctvms.vmsPicture4
  m_mPicture4.AutoRedraw = True
  m_mPicture4.Visible = False
  Set m_mPicture5 = frmfctvms.vmsPicture5
  m_mPicture5.AutoRedraw = True
  m_mPicture5.Visible = False
  Set m_mPicture6 = frmfctvms.vmsPicture6
  m_mPicture6.AutoRedraw = True
  m_mPicture6.Visible = False
  Set m_mPicture7 = frmfctvms.vmsPicture7
  m_mPicture7.AutoRedraw = True
  m_mPicture7.Visible = False
  Set m_mPicture8 = frmfctvms.vmsPicture8
  m_mPicture8.AutoRedraw = True
  m_mPicture8.Visible = False
  Set m_mPicture9 = frmfctvms.vmsPicture9
  m_mPicture9.AutoRedraw = True
  m_mPicture9.Visible = False
  Set m_mPicture10 = frmfctvms.vmsPicture10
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
  ICommand_Tooltip = "FCTunnel_Control"
End Property

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
    ITool_Cursor = LoadResPicture("CFCTUN", vbResCursor)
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
        
  Set m_fireZoneFLayer = Nothing
'  Set m_wsv_fireZoneFLayer = Nothing
  frmfireplan.Visible = False
  Set m_fplanPicture = Nothing
  Unload frmfireplan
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
  Unload frmfctvms
  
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
    Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, dCount As Long, lNum As Long, flag As Integer
    Dim Player As ILayer
    Dim pdGpLayer As esriCore.ICompositeLayer
    Dim pActiveView As IActiveView
    Dim pFeat As esriCore.IFeature, NewFeat As esriCore.IFeature
    
    ITool_OnContextMenu = True
    
    Set pDoc = m_pApp.Document
    Set pMap = pDoc.FocusMap
    Set pActiveView = pDoc.FocusMap
    Set m_fireZoneFLayer = Nothing
'    Set m_wsv_fireZoneFLayer = Nothing
    Set m_lusFLayer = Nothing
    Set m_wsv_lusFLayer = Nothing
    flag = 0
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
    '********* checking for SGT Fire Zone ... need to check??
        If UCase(pMap.Layer(lLoop).name) = "SGT_TUNNEL_FIRE" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_SGTPMCS_FIRE_ZONE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                            ShowContextMenuFire pMap
                            ITool_OnContextMenu = True
                            Exit Function
                        End If
                    End If
                Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "SGT_TUNNEL_LUS" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_SGTTUN_LUS" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_sgt_lusFLayer = pdGpLayer.Layer(dCount)
                        End If
                    End If
                Next dCount
            Else
                GoTo NextLayer
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "SGT_TUNNEL_VIEW" Then
            Set Player = pMap.Layer(lLoop)
            If Player.Visible = False Then GoTo NextLayer
            If (TypeOf Player Is ICompositeLayer) Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If pdGpLayer.Layer(dCount).name = "GIS_ST_SGTTUN_OUTLINE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pMouseCursor = New MouseCursor
                            pMouseCursor.SetCursor 2
                            m_pApp.StatusBar.Message(0) = "Retrieving Expressway Link Infomation......"
                            
                            Dim pPts As IPoint
                            Dim strRoadNames As String
                            Set pPts = New Point
                            flag = GetSGTTunInfo(pDoc, pActiveView, pMap, X, Y, pPts, strRoadNames)
'                            MsgBox "flag of GetSGTTunInfo=" & flag & ", Roadnames" & strRoadNames
                            ITool_OnContextMenu = True
                            If flag = 0 Then
                                GoTo ExitFunction
                            Else
                                ' GetSGTTunInfo operation is successful, assign flag back to 0
                                flag = 0
                            End If
                            
                            ' get lus, rd and km map layer
                            Dim lLoop2s As Long, dCount2s As Long
                            For lLoop2s = 0 To pMap.LayerCount - 1
                                If UCase(pMap.Layer(lLoop2s).name) = "BASIC_LAYERS" Then
                                    Set Player = pMap.Layer(lLoop2s)
                                    If (Not TypeOf Player Is ICompositeLayer) Then GoTo ExitFunction
                                    Set pdGpLayer = pMap.Layer(lLoop2s)
                                    For dCount2s = 0 To pdGpLayer.Count - 1
                                        If UCase(pdGpLayer.Layer(dCount2s).name) = "GIS_CARRIAGEWAY_CATB" Then  'for expressway IR creation
                                            Set m_rdFLayer = pdGpLayer.Layer(dCount2s)
                                        End If
                                        If UCase(pdGpLayer.Layer(dCount2s).name) = "GIS_EXPRESSWAY" Then  'for Expressway KM calculation
                                            Set m_kmFLayer = pdGpLayer.Layer(dCount2s)
                                        End If
                                    Next dCount2s
                                End If
                            Next
                            
                            If (Not m_rdFLayer Is Nothing) And flag = 0 Then
                                flag = 1
                                Dim wclause1s As String, wclause2s As String
                                Dim featcols As Collection
                                wclause1s = "ROADNAME = '" & strRoadNames & "'"
                                wclause2s = ""
'                                MsgBox "wclause1=" & wclause1s
                                'MsgBox "wclause2=" & wclause2s
                                Dim expfeats As IFeature
                                Set featcols = GetContainedFeats1(pDoc, m_rdFLayer, m_kmFLayer, wclause1s, wclause2s, expfeats)
'                                MsgBox "featcols.Count=" & featcols.Count
                                If featcols.Count = 0 Or expfeats Is Nothing Then
                                    Set pFeat = Nothing
                                Else
                                    'MsgBox "featcol.Count=" & featcol.Count
                                    GetClosestFeatureInCol pMap, featcols, pPts, pFeat
                                End If

                                If (Not pFeat Is Nothing) Then
                                    Get_RightFeat m_rdFLayer, pFeat, pFeat.Value(pFeat.Fields.FindField("CAT")), pPts, NewFeat
                                    If NewFeat Is Nothing Then GoTo ExitFunction
                                    Set pFeat = NewFeat
                                    'MsgBox "Got link feature " & pFeat.Value(pFeat.Fields.FindField("LINK_ID")) & " " & pFeat.Value(pFeat.Fields.FindField("CAT"))
                                    '---------------- Set Up Message String girstr -----------------------------------
                                    Dim mflags As Boolean
                                    Dim roadnames As String
                                    roadnames = pFeat.Value(pFeat.Fields.FindField("ROADNAME"))
                                    'guser_id1 = "0"
                                    If UCase(roadnames) = "SENTOSA GATEWAY TUNNEL" Then   'For SGT IR creation in SGT Tunnel view
                                        ExpTun_IRCreation "TUN", m_pApp, pFeat, m_kmFLayer, pPts, girstr, mflags, expfeats
'                                        MsgBox "mflags=" & mflags & ", girstr " & girstr
                                        If mflags = False Then GoTo ExitFunction
                                        'MsgBox "girstr=" & girstr
                                    End If
                                    Dim tPts As IPoint
                                    Set tPts = pDoc.ActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
                                    Dim tunnelxys As String
                                    tunnelxys = Str$(Format(tPts.X, "######.##")) + "|" + Str$(Format(tPts.Y, "######.##"))
                                    'MsgBox tunnelxys
                                    girstr = girstr & "|" & tunnelxys
'                                    MsgBox girstr
                                    'FlashFeature pFeat, m_pApp.Document
                                    'Highlight pFeat, m_rdFLayer, m_pApp.Document
                                    '------------------Creat And Pop up IR Menu---------------------------------------
                                    'MsgBox "Creat And Pop up IR Menu"
                                    If Left(roadnames, 3) = "SGT" Then  'GIS_EXPRESSWAY feature
                                        PopUp_IRMenu m_pApp, X, Y, "FCT"
                                    Else
                                        PopUp_IRMenu m_pApp, X, Y, "OPE"
                                    End If
                                    ITool_OnContextMenu = True
                                    Exit Function
                                Else
                                    flag = 0
                                    'MsgBox "Feat is Nothing"
                                End If
                            Else
                                flag = 0
                            End If
                            Exit For
                        End If
                    End If
                Next dCount
            End If
        End If
        
        
    '********* checking for WSV Fire Zone
        'If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_VIEW" Then
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_FIRE" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_FIRE_ZONE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            'Set m_wsv_fireZoneFLayer = pdGpLayer.Layer(dCount)
                            Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                            ShowContextMenuFire pMap
                            ITool_OnContextMenu = True
                            Exit Function
                            'GoTo ExitFunction
                        End If
                    End If
                Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_LUS" Then
            Set Player = pMap.Layer(lLoop)
'            If Player.Visible = False Then GoTo NextLayer
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVTUN_LUS" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_wsv_lusFLayer = pdGpLayer.Layer(dCount)
                        End If
                    End If
                Next dCount
            Else
                GoTo NextLayer
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_VIEW" Then
            Set Player = pMap.Layer(lLoop)
            If Player.Visible = False Then GoTo NextLayer
            If (TypeOf Player Is ICompositeLayer) Then
'            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
'            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If pdGpLayer.Layer(dCount).name = "GIS_ST_WSVTUN_OUTLINE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pMouseCursor = New MouseCursor
                            pMouseCursor.SetCursor 2
                            m_pApp.StatusBar.Message(0) = "Retrieving Expressway Link Infomation......"
                            
                            Dim pPtw As IPoint
                            Dim strRoadNamew As String
                            Set pPtw = New Point
                            flag = GetWSVTunInfo(pDoc, pActiveView, pMap, X, Y, pPtw, strRoadNamew)
                            'MsgBox "flag of GetFCTunInfo=" & flag
                            ITool_OnContextMenu = True
                            If flag = 0 Then
                                GoTo ExitFunction
                            Else
                                ' GetFCTunInfo operation is successful, assign flag back to 0
                                flag = 0
                            End If
                            
                            ' get lus, rd and km map layer
                            Dim lLoop2w As Long, dCount2w As Long
                            For lLoop2w = 0 To pMap.LayerCount - 1
                                If UCase(pMap.Layer(lLoop2w).name) = "BASIC_LAYERS" Then
                                    Set Player = pMap.Layer(lLoop2w)
                                    If (Not TypeOf Player Is ICompositeLayer) Then GoTo ExitFunction
                                    Set pdGpLayer = pMap.Layer(lLoop2w)
                                    For dCount2w = 0 To pdGpLayer.Count - 1
                                        If UCase(pdGpLayer.Layer(dCount2w).name) = "GIS_CARRIAGEWAY_CATB" Then  'for expressway IR creation
                                            Set m_rdFLayer = pdGpLayer.Layer(dCount2w)
                                        End If
                                        If UCase(pdGpLayer.Layer(dCount2w).name) = "GIS_EXPRESSWAY" Then  'for Expressway KM calculation
                                            Set m_kmFLayer = pdGpLayer.Layer(dCount2w)
                                        End If
                                    Next dCount2w
                                End If
                            Next
                            
                            If (Not m_rdFLayer Is Nothing) And flag = 0 Then
                                flag = 1
                                Dim wclause1w As String, wclause2w As String
                                Dim featcolw As Collection
                                'MsgBox "strLocDetail=" & strLocDetail
                                'wclause1 = "LOC_DETAIL = '" & strLocDetail & "' and ROADNAME = 'CTE'"
                                wclause1w = "ROADNAME = '" & strRoadNamew & "'"
                                wclause2w = ""
'                                MsgBox "wclause1=" & wclause1w
                                'MsgBox "wclause2=" & wclause2
                                Dim expfeatw As IFeature
                                Set featcolw = GetContainedFeats1(pDoc, m_rdFLayer, m_kmFLayer, wclause1w, wclause2w, expfeatw)
                                'MsgBox "featcol.Count=" & featcol.Count
                                If featcolw.Count = 0 Or expfeatw Is Nothing Then
                                    Set pFeat = Nothing
                                Else
                                    'MsgBox "featcol.Count=" & featcol.Count
                                    GetClosestFeatureInCol pMap, featcolw, pPtw, pFeat
                                End If

                                If (Not pFeat Is Nothing) Then
                                    Get_RightFeat m_rdFLayer, pFeat, pFeat.Value(pFeat.Fields.FindField("CAT")), pPtw, NewFeat
                                    If NewFeat Is Nothing Then GoTo ExitFunction
                                    Set pFeat = NewFeat
                                    'MsgBox "Got link feature " & pFeat.Value(pFeat.Fields.FindField("LINK_ID")) & " " & pFeat.Value(pFeat.Fields.FindField("CAT"))
                                    '---------------- Set Up Message String girstr -----------------------------------
                                    Dim mflagw As Boolean
                                    Dim roadnamew As String
                                    roadnamew = pFeat.Value(pFeat.Fields.FindField("ROADNAME"))
                                    'guser_id1 = "0"
                                    If UCase(roadnamew) = "WOODSVILLE TUNNEL" Then   'For WSV IR creation in FCT Tunnel view
                                        ExpTun_IRCreation "TUN", m_pApp, pFeat, m_kmFLayer, pPtw, girstr, mflagw, expfeatw
                                        'MsgBox "mflag=" & mflag
                                        If mflagw = False Then GoTo ExitFunction
                                        'MsgBox "girstr=" & girstr
'                                    Else    'For PENANG Road and STAMFORD Road IR creation in FCT Tunnel view
'                                        Dim artflag As Boolean
'                                        m_pArtIRctl.Art_IRCreation "ART", m_rdFLayer, pFeat, pPt, girstr, artflag
'                                        'MsgBox "artflag1=" & artflag1
'                                        MsgBox "W366"
'                                        If artflag = False Then GoTo ExitFunction
                                    End If
                                    Dim tPtw As IPoint
                                    Set tPtw = pDoc.ActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
                                    Dim tunnelxyw As String
                                    tunnelxyw = Str$(Format(tPtw.X, "######.##")) + "|" + Str$(Format(tPtw.Y, "######.##"))
                                    'MsgBox tunnelxyw
                                    girstr = girstr & "|" & tunnelxyw
'                                    MsgBox girstr
                                    'FlashFeature pFeat, m_pApp.Document
                                    'Highlight pFeat, m_rdFLayer, m_pApp.Document
                                    '------------------Creat And Pop up IR Menu---------------------------------------
                                    'MsgBox "Creat And Pop up IR Menu"
                                    If Left(roadnamew, 3) = "WSV" Then
                                        PopUp_IRMenu m_pApp, X, Y, "FCT"
                                    Else
                                        PopUp_IRMenu m_pApp, X, Y, "OPE"
                                    End If
                                    ITool_OnContextMenu = True
                                    Exit Function
                                Else
                                    flag = 0
                                    'MsgBox "Feat is Nothing"
                                End If
                            Else
                                flag = 0
                            End If
                            Exit For
                        End If
                    End If
                Next dCount
            End If
        End If
    '********* checking for FCT IR
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_VIEW" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCPMCS_FIRE_ZONE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                            ShowContextMenuFire pMap
                            ITool_OnContextMenu = True
                            Exit Function
                            'GoTo ExitFunction
                        End If
                    End If
                Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_LUS" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_LUS" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_lusFLayer = pdGpLayer.Layer(dCount)
                        End If
                    End If
                Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_VIEW" Then
            Set Player = pMap.Layer(lLoop)
            If Player.Visible = False Then GoTo NextLayer
            If (TypeOf Player Is ICompositeLayer) Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If pdGpLayer.Layer(dCount).name = "GIS_ST_FCTUN_OUTLINE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set pMouseCursor = New MouseCursor
                            pMouseCursor.SetCursor 2
                            m_pApp.StatusBar.Message(0) = "Retrieving Expressway Link Infomation......"
                            
                            Dim pPt As IPoint
                            Dim strRoadName As String
                            Set pPt = New Point
                            flag = GetFCTunInfo(pDoc, pActiveView, pMap, X, Y, pPt, strRoadName)
                            'MsgBox "flag of GetFCTunInfo=" & flag
                            ITool_OnContextMenu = True
                            If flag = 0 Then
                                GoTo ExitFunction
                            Else
                                ' GetFCTunInfo operation is successful, assign flag back to 0
                                flag = 0
                            End If
                            
                            ' get lus, rd and km map layer
                            Dim lLoop2 As Long, dCount2 As Long
                            For lLoop2 = 0 To pMap.LayerCount - 1
                                If UCase(pMap.Layer(lLoop2).name) = "BASIC_LAYERS" Then
                                    Set Player = pMap.Layer(lLoop2)
                                    If (Not TypeOf Player Is ICompositeLayer) Then GoTo ExitFunction
                                    Set pdGpLayer = pMap.Layer(lLoop2)
                                    For dCount2 = 0 To pdGpLayer.Count - 1
                                        If UCase(pdGpLayer.Layer(dCount2).name) = "GIS_CARRIAGEWAY_CATB" Then  'for expressway IR creation
                                            Set m_rdFLayer = pdGpLayer.Layer(dCount2)
                                        End If
                                        If UCase(pdGpLayer.Layer(dCount2).name) = "GIS_EXPRESSWAY" Then  'for Expressway KM calculation
                                            Set m_kmFLayer = pdGpLayer.Layer(dCount2)
                                        End If
                                    Next dCount2
                                End If
                            Next
                            
                            If (Not m_rdFLayer Is Nothing) And flag = 0 Then
                                flag = 1
                                Dim wclause1 As String, wclause2 As String
                                Dim featcol As Collection
                                'MsgBox "strLocDetail=" & strLocDetail
                                'wclause1 = "LOC_DETAIL = '" & strLocDetail & "' and ROADNAME = 'CTE'"
                                wclause1 = "ROADNAME = '" & strRoadName & "'"
                                wclause2 = ""
                                'MsgBox "wclause1=" & wclause1
                                'MsgBox "wclause2=" & wclause2
                                Dim expfeat As IFeature
                                Set featcol = GetContainedFeats1(pDoc, m_rdFLayer, m_kmFLayer, wclause1, wclause2, expfeat)
                                'MsgBox "featcol.Count=" & featcol.Count
                                If featcol.Count = 0 Or expfeat Is Nothing Then
                                    Set pFeat = Nothing
                                Else
                                    'MsgBox "featcol.Count=" & featcol.Count
                                    GetClosestFeatureInCol pMap, featcol, pPt, pFeat
                                End If

                                If (Not pFeat Is Nothing) Then
                                    Get_RightFeat m_rdFLayer, pFeat, pFeat.Value(pFeat.Fields.FindField("CAT")), pPt, NewFeat
                                    If NewFeat Is Nothing Then GoTo ExitFunction
                                    Set pFeat = NewFeat
                                    'MsgBox "Got link feature " & pFeat.Value(pFeat.Fields.FindField("LINK_ID")) & " " & pFeat.Value(pFeat.Fields.FindField("CAT"))
                                    '---------------- Set Up Message String girstr -----------------------------------
                                    Dim mflag As Boolean
                                    Dim roadname As String
                                    roadname = pFeat.Value(pFeat.Fields.FindField("ROADNAME"))
                                    'guser_id1 = "0"
                                    If UCase(roadname) = "FORT CANNING TUNNEL" Or UCase(roadname) = "FORT CANNING LINK" Then   'For FCT IR creation in FCT Tunnel view
                                        ExpTun_IRCreation "TUN", m_pApp, pFeat, m_kmFLayer, pPt, girstr, mflag, expfeat
                                        'MsgBox "mflag=" & mflag
                                        If mflag = False Then GoTo ExitFunction
                                        'MsgBox "girstr=" & girstr
                                    Else    'For PENANG Road and STAMFORD Road IR creation in FCT Tunnel view
                                        Dim artflag As Boolean
                                        m_pArtIRctl.Art_IRCreation "ART", m_rdFLayer, pFeat, pPt, girstr, artflag
                                        'MsgBox "artflag1=" & artflag1
                                        If artflag = False Then GoTo ExitFunction
                                    End If
                                    Dim tPt As IPoint
                                    Set tPt = pDoc.ActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
                                    Dim tunnelxy As String
                                    tunnelxy = Str$(Format(tPt.X, "######.##")) + "|" + Str$(Format(tPt.Y, "######.##"))
                                    'MsgBox tunnelxy
                                    girstr = girstr & "|" & tunnelxy
'                                    MsgBox girstr
                                    'FlashFeature pFeat, m_pApp.Document
                                    'Highlight pFeat, m_rdFLayer, m_pApp.Document
                                    '------------------Creat And Pop up IR Menu---------------------------------------
                                    'MsgBox "Creat And Pop up IR Menu"
                                    If roadname = "FCT" Then
                                        PopUp_IRMenu m_pApp, X, Y, "FCT"
                                    Else
                                        PopUp_IRMenu m_pApp, X, Y, "OPE"
                                    End If
                                    ITool_OnContextMenu = True
                                    Exit Function
                                Else
                                    flag = 0
                                    'MsgBox "Feat is Nothing"
                                End If
                            Else
                                flag = 0
                            End If
                            Exit For
                        End If
                    End If
                Next dCount
            End If
        End If
NextLayer:
    Next
    Exit Function
ExitFunction:
    pMap.ClearSelection
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    Exit Function
EH:
  'MsgBox "FCTunnel_OnContextMenu: " & Err.Description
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
      
     Set m_bvmsFLayer = Nothing
     Set m_svmsFLayer = Nothing
     Set m_nltnesFLayer = Nothing
          
     Set m_detFLayer = Nothing
     Set m_ptzFLayer = Nothing
     
     Set m_lusFLayer = Nothing
     Set m_jfnFLayer = Nothing
     Set m_beaFLayer = Nothing
     Set m_tlsFLayer = Nothing
     Set m_rbbiFLayer = Nothing
     Set m_acmFLayer = Nothing
     Set m_fireZoneFLayer = Nothing
     
     'add for wsv eqt by osh
     Set m_wsv_lusFLayer = Nothing
     Set m_wsv_evmsFLayer = Nothing
     Set m_wsv_avmsFLayer = Nothing
     Set m_wsv_beaFLayer = Nothing
     Set m_wsv_rbbiFLayer = Nothing
     Set m_wsv_tlcFLayer = Nothing
     
     Set m_wsv_jfnFLayer = Nothing
     Set m_wsv_acmFLayer = Nothing
     
     Set m_wsv_genFLayer = Nothing
     Set m_wsv_fopFLayer = Nothing
     Set m_wsv_dorFLayer = Nothing
     Set m_wsv_iascFLayer = Nothing
     Set m_wsv_drtmFLayer = Nothing
     
     Set m_wsv_secuFLayer = Nothing
     Set m_wsv_dctFLayer = Nothing
     Set m_wsv_dsvFLayer = Nothing
    
     m_subsys = ""
     m_dispTimer.Interval = 0
     flag = 0
     lNum = 0
        
     For lLoop = 0 To pMap.LayerCount - 1
        '-------------for FCT Tunnel Firezone Plan----------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_VIEW" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCPMCS_FIRE_ZONE" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '----------------For FCT VMS Control ----------------------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_VMS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_BSVMS" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_bvmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_NLTNES" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_nltnesFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_nltnesFLayer.name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For FCT Cameras Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_CAMERAS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_CAMERA" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_detFLayer = pdGpLayer.Layer(dCount)
'                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
'                                'Exit For
'                            End If
'                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_PTZ" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_ptzFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For FCT LUS Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_LUS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_LUS" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_lusFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For FCT Jet Fan Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_VENTILATION" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCPMCS_VENT_FAN" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_jfnFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For FCT Lighting Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_AMSLIGHT" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCPMCS_LIGHT" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_tlsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For FCT Beacon Light & RBBI Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_COMMS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_COMM" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_beaFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_RBBI" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_rbbiFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '------------------For FCT Power Generator Control in Power View------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_PMCS_POWER" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCPMCS_POWER_STATE" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_genFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '------------------For FCT Air-Condition in Plant Room Control------------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_PLANTROOM" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCPLANT_AIRCON" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_acmFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        
        '-------------for WSV Tunnel Firezone Plan----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_FIRE" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_FIRE_ZONE" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                'Set m_wsv_fireZoneFLayer = pdGpLayer.Layer(dCount)
                                Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        
        '------------------For WSV LUS in Tunnel - added by osh ------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_LUS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVTUN_LUS" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_lusFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        
        '------------------For WSV VMS in Tunnel - added by osh ------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_VMS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVTUN_VMS" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_evmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVTUN_TS" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_tsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_nltnesFLayer.name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For WSV Lighting Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_MEASURE" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_LIGHT_CONTROL" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_tlcFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For WSV Beacon Light & RBBI Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_COMMS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVTUN_COMM" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_beaFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVTUN_RBBI" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_rbbiFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For WSV Jet Fan Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_MEASURE" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_VENT_FAN" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_jfnFLayer = pdGpLayer.Layer(dCount)
                            End If
'                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_VENT_FAN_GROUP" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_wsv_jfngFLayer = pdGpLayer.Layer(dCount)
'                            End If
'                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_VENT_FAN_LSC" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_wsv_lscFLayer = pdGpLayer.Layer(dCount)
'                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For WSV Security Door Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_SECURITY" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_SECURITY_DOOR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_secuFLayer = pdGpLayer.Layer(dCount)
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For WSV Deluge Counter (FPS) Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_PMCS_FIRE_PROTECTION" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PMCS_DELUGE_DCT" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_dctFLayer = pdGpLayer.Layer(dCount)
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-----------------------------For WSV Deluge Valve Control-----------------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_TUNNEL_FIRE" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_WSVPMCS_DELUGE" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_dsvFLayer = pdGpLayer.Layer(dCount)
                            End If
                        End If
                    Next dCount
            End If
        End If
        '------------------For WSV Air-Condition and others in Plant Room Control------------------
        If UCase(pMap.Layer(lLoop).name) = "WSV_PLANTROOM_LEVEL1" Then
            Set Player = pMap.Layer(lLoop)
'            MsgBox "GLayer_Name=" & Player.name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
'                    MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
'                        MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_AIRCON" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_acmFLayer = pdGpLayer.Layer(dCount)
                            End If
                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_DOOR" Then ' for DOR
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_dorFLayer = pdGpLayer.Layer(dCount)
                            End If
                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_OTHEREQT" Then ' for GEN
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_genFLayer = pdGpLayer.Layer(dCount)
                            End If
                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_PUMP" Then ' for FOP
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_fopFLayer = pdGpLayer.Layer(dCount)
                            End If
                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_DRTM" Then ' for DRTM
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_drtmFLayer = pdGpLayer.Layer(dCount)
                            End If
                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_IAS" Then ' for IASC
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_iascFLayer = pdGpLayer.Layer(dCount)
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "WSV_PLANTROOM_LEVEL2" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_AIRCON" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_acmFLayer = pdGpLayer.Layer(dCount)
                            End If
                        ElseIf UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_PLANT_DOOR" Then ' for DOR
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_wsv_dorFLayer = pdGpLayer.Layer(dCount)
                            End If
                        End If
                    Next dCount
            End If
        End If
        '-------------------------end checking---------------------------------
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
    
     Dim mconn As ADODB.Connection
     Dim fplanstr As String
     
     Set pApp = m_pApp
     Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
     Set pTopo = pPt
     Set pFilter = New SpatialFilter
     'Set pBufGeom = pTopo.Buffer(40) '10
     Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
     Set pFilter.Geometry = pBufGeom
     pFilter.SpatialRel = esriSpatialRelIntersects
     '------------------For FCT Fire Zone Plan-----------------------------
     If (Not m_fireZoneFLayer Is Nothing) Then
        Set pFeatCursor = m_fireZoneFLayer.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
            Unload frmfireplan
        Else
        
            Highlight pFeat, m_fireZoneFLayer, m_pApp.Document
            'MsgBox "step1"
            lIndex1 = pFeat.Fields.FindField("NAME")
'            Dim mconn As ADODB.Connection
'            If gfallback_flag Then
'                Set mconn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
'            Else
                Set mconn = OpenDBOConn
'            End If
            'MsgBox "step2"
            'Dim iret As Long
            'iret = SetParent(frmfireplan.pic_FirePlan.hwnd, m_pApp.hwnd)
            Screen.MousePointer = vbHourglass
            'frmfireplan.render_fire_plan OpenPPTable(pFeat.Value(lIndex1), conn)
'            Dim fplanstr As String
            fplanstr = OpenPPTable(pFeat.Value(lIndex1), mconn)
            'MsgBox "fplanstr" & fplanstr
            ShowFirePlanText fplanstr
            Screen.MousePointer = vbNormal
           
            'frmfireplan.Show vbModeless
            'SetWindowLong frmfireplan.hwnd, GWL_HWNDPARENT, m_pApp.hwnd
            mconn.Close
            Set mconn = Nothing
            flag = 1
            Exit Sub
        End If
     Else
       flag = 0
     End If
    '---------------------------For FCT TMD & AVMS Control---------------------------
    If flag = 0 And (Not m_bvmsFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_bvmsFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            'MsgBox "Can't find a BVMS Feature"
            flag = 0
        Else
            'MsgBox "Find a BVMS Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            FlashFeature pFeat, pDoc
            If sString1 = "BVMS" Then
                Call Send_messageEQ_CTL("VMS", "FCTTMD", sString0)
            ElseIf sString1 = "SVMS" Then
                Call Send_messageEQ_CTL("VMS", "FCTAVMS", sString0)
            ElseIf sString1 = "NLT" Then
                If m_nltnesFLayer Is Nothing Then Exit Sub
                Call Send_messageEQ_CTL("VMS", "FCTNLTS", sString0)
            ElseIf sString1 = "NES" Then
                If m_nltnesFLayer Is Nothing Then Exit Sub
                Call Send_messageEQ_CTL("VMS", "FCTNES", sString0)
            End If
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT PTZ CAMERA Control------------------------
    If flag = 0 And (Not m_ptzFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_ptzFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("CAM", "FCTPTZ", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT LUS Control------------------------
    If flag = 0 And (Not m_lusFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_lusFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("LUS", "FCTLUS", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT Jet Fan Control------------------------
    If flag = 0 And (Not m_jfnFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_jfnFLayer.FeatureClass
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
            lIndex0 = pFeat.Fields.FindField("EQT_TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            FlashFeature pFeat, pDoc
            If sString1 = "JFN" Then
                Call Send_messageEQ_CTL("PMCS", "FCTJFN", sString0)
                'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            End If
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT Beacon Light Control------------------------
    If flag = 0 And (Not m_beaFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_beaFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("PMCS", "FCTBEA", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT Lighting Control------------------------
    If flag = 0 And (Not m_tlsFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_tlsFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("PMCS", "FCTTLS", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT RBBI Control------------------------
    If flag = 0 And (Not m_rbbiFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_rbbiFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("PMCS", "FCTRBBI", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT Air-Condition Control------------------------
    If flag = 0 And (Not m_acmFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_acmFLayer.FeatureClass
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
            lIndex0 = pFeat.Fields.FindField("SUBSYS")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "AIRCON" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PLANT", "FCTACM", sString0)
            ElseIf sString1 = "FAFFAN" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PLANT", "FCTFAF", sString0)
            End If
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For FCT POWER Generator Control------------------------
    If flag = 0 And (Not m_genFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_genFLayer.FeatureClass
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
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "GEN" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PLANT", "FCTGEN", sString0)
                'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            End If
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '------------------For WSV Fire Zone Plan-----------------------------
     'If (Not m_wsv_fireZoneFLayer Is Nothing) Then
     If (Not m_fireZoneFLayer Is Nothing) Then
        Set pFeatCursor = m_wsv_fireZoneFLayer.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
            Unload frmfireplan
        Else
        
            'Highlight pFeat, m_wsv_fireZoneFLayer, m_pApp.Document
            Highlight pFeat, m_fireZoneFLayer, m_pApp.Document
            'MsgBox "step1"
            lIndex1 = pFeat.Fields.FindField("NAME")
'            Dim mconn As ADODB.Connection
'            If gfallback_flag Then
'                Set mconn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
'            Else
                Set mconn = OpenDBOConn
'            End If
            'MsgBox "step2"
            'Dim iret As Long
            'iret = SetParent(frmfireplan.pic_FirePlan.hwnd, m_pApp.hwnd)
            Screen.MousePointer = vbHourglass
            'frmfireplan.render_fire_plan OpenPPTable(pFeat.Value(lIndex1), conn)
'            Dim fplanstr As String
            fplanstr = OpenPPTable(pFeat.Value(lIndex1), mconn)
            'MsgBox "fplanstr" & fplanstr
            ShowFirePlanText fplanstr
            Screen.MousePointer = vbNormal
           
            'frmfireplan.Show vbModeless
            'SetWindowLong frmfireplan.hwnd, GWL_HWNDPARENT, m_pApp.hwnd
            mconn.Close
            Set mconn = Nothing
            flag = 1
            Exit Sub
        End If
     Else
       flag = 0
     End If
    
    '---------------------------For WSV LUS Control------------------------
    If flag = 0 And (Not m_wsv_lusFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_lusFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("LUS", "WSVLUS", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV VMS & TS Control---------------------------
    If flag = 0 And (Not m_wsv_evmsFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_evmsFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            'MsgBox "Can't find a EVMS Feature"
            flag = 0
        Else
            'MsgBox "Find a EVMS Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            FlashFeature pFeat, pDoc
            If sString1 = "EVMS" Then
                Call Send_messageEQ_CTL("VMS", "WSVEVMS", sString0)
            ElseIf sString1 = "AVMS" Then
                Call Send_messageEQ_CTL("VMS", "WSVAVMS", sString0)
            ElseIf sString1 = "TS" Then
                If m_wsv_tsFLayer Is Nothing Then Exit Sub
                Call Send_messageEQ_CTL("VMS", "WSVTS", sString0)
            End If
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV Beacon Light Control------------------------
    If flag = 0 And (Not m_wsv_beaFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_beaFLayer.FeatureClass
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
            Call Send_messageEQ_CTL("PMCS", "WSVBEA", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV Lighting Control------------------------
    If flag = 0 And (Not m_wsv_tlcFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_tlcFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            
            'check if eqt type is TLC. Only TLC has control, TLS do not
            lIndex1 = pFeat.Fields.FindField("EQT_TYPE")
            If lIndex1 = -1 Then
                Exit Sub
            Else
'                MsgBox pFeat.Value(lIndex1)
                If pFeat.Value(lIndex1) = "TLS" Then Exit Sub
            End If
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "WSVTLC", sString0)
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV RBBI Control------------------------
    If flag = 0 And (Not m_wsv_rbbiFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_rbbiFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "WSVRBIW", sString0)
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV Jet Fan Control------------------------
    If flag = 0 And (Not m_wsv_jfnFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_jfnFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("EQT_TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            FlashFeature pFeat, pDoc
            If sString1 = "JFN" Then
                Call Send_messageEQ_CTL("PMCS", "WSVJFN", sString0)
            ElseIf sString1 = "JFNG" Then
                Call Send_messageEQ_CTL("PMCS", "WSVJFNG", sString0)
            ElseIf sString1 = "LSC" Then
                Call Send_messageEQ_CTL("PMCS", "WSVLSC", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV Air-Condition Control------------------------
    If flag = 0 And (Not m_wsv_acmFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_acmFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("SUBSYS")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "AIRCON" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PLANT", "WSVACM", sString0)
            ElseIf sString1 = "FAFFAN" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PLANT", "WSVFAF", sString0)
             ElseIf sString1 = "MECFAN" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PLANT", "WSVMVF", sString0)
            End If
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV Security Door Control------------------------
    If flag = 0 And (Not m_wsv_secuFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_secuFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "ITDR" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVITDR", sString0)
            ElseIf sString1 = "ELDR" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVELDR", sString0)
             ElseIf sString1 = "FEDR" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVFEDR", sString0)
            End If
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV IASC Control------------------------
    If flag = 0 And (Not m_wsv_iascFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_iascFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "WSVIASC", sString0)
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV DRTM Control------------------------
    If flag = 0 And (Not m_wsv_drtmFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_drtmFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "DRT" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVDRTM", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV GEN Control------------------------
    If flag = 0 And (Not m_wsv_genFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_genFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "GEN" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVGEN", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV FOP Control------------------------
    If flag = 0 And (Not m_wsv_fopFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_fopFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            MsgBox "eqt_id=" & sString0
            
            lIndex0 = pFeat.Fields.FindField("SUBSYS")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "FOP" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVFOP", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For WSV DOR Control------------------------
    If flag = 0 And (Not m_wsv_dorFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_dorFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            MsgBox "eqt_id=" & sString0
            
            lIndex0 = pFeat.Fields.FindField("TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "DOR" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVDOR", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '---------------------------For WSV DCT Control------------------------
    If flag = 0 And (Not m_wsv_dctFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_dctFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("EQT_TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "DCT" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVDCT", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If     '---------------------------For WSV DSV Control------------------------
    If flag = 0 And (Not m_wsv_dsvFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_wsv_dsvFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("EQT_TYPE")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = CStr(pFeat.Value(lIndex0))
            If sString1 = "DSV" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "WSVDSV", sString0)
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '-----------------------------end-----------------------------------------------------------
    Exit Sub
    
EH:
  'MsgBox "FCTControl_OnMouseDown: " & Err.Description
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
    If m_fplanPicture.Visible Then
       frmfireplan.render_fire_plan stext0
    End If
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
     Set m_bvmsFLayer = Nothing
     Set m_svmsFLayer = Nothing
     'Set m_nesFLayer = Nothing
     'Set m_nltFLayer = Nothing
     'Set m_detFLayer = Nothing
     'Set m_ptzFLayer = Nothing
     m_subsys = ""
     
'     Close_VMSMsgDlg
'     m_dispTimer.Interval = 0
'     frmfireplan.Visible = False
'     Unload frmfireplan
     lNum = 0
        
     For lLoop = 0 To pMap.LayerCount - 1
        
        If UCase(pMap.Layer(lLoop).name) = "FCT_TUNNEL_VMS" Then
            Set Player = pMap.Layer(lLoop)
'            MsgBox "GLayer_Name=" & Player.name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                m_subsys = "FCT"
                'MsgBox pdGpLayer.Count
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_BVMS_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_bvmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lusFLayer.name
                            End If
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCTUN_SVMS_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_svmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.name
                                'Exit For
                            End If
                        End If
                    End If
                Next dCount
            End If
        End If
        '-----------------For Simulation VMS Msg Mouseover-----------------
        If UCase(pMap.Layer(lLoop).name) = "FCT_SIMULATION" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                m_subsys = "FCTSIM"
                'MsgBox pdGpLayer.Count
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_SIM_FCTUN_BVMS_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_bvmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lusFLayer.name
                            End If
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_SIM_FCTUN_SVMS_PAGE1" Then
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_svmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.name
                                'Exit For
                            End If
                        End If
                    End If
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
     Dim strFlag As String, strmsg As String, strFlash As String
     Dim flag1 As String, flag2 As String, flag3 As String, flag4 As String
     Dim flag5 As String, flag6 As String, flag7 As String, flag8 As String
     Dim flag9 As String, flag10 As String
     Dim flash1 As String, flash2 As String, flash3 As String, flash4 As String
     Dim flash5 As String, flash6 As String, flash7 As String, flash8 As String
     Dim flash9 As String, flash10 As String
     Dim gintPos As Integer
          
     Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
     Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
     Dim pPt As IPoint
     Dim pApp As IMxApplication
     Dim pFeat As IFeature
     Dim pFeatureClass As IFeatureClass
     Dim pDisTable As IDisplayTable
     Dim strShapeFieldName As String
    
     pcode1 = ""
     pcode2 = ""
     pcode3 = ""
     pcode4 = ""
     pcode5 = ""
     pcode6 = ""
     pcode7 = ""
     pcode8 = ""
     pcode9 = ""
     pcode10 = ""
     Set pApp = m_pApp
     Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
     
'     Set pTopo = pPt
'     Set pFilter = New SpatialFilter
'     Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
'     Set pFilter.Geometry = pBufGeom
'     pFilter.SpatialRel = esriSpatialRelIntersects
      '----------------Search ClosedFeat by Space----------------------------------------
     Dim pSelected As Collection
     Set pSelected = MouseOver_TotalSelectedFeatures(pDoc, pPt, m_bvmsFLayer, m_svmsFLayer)
            
     If pSelected.Count = 0 Then Exit Sub
     'MsgBox "pSelected.Count=" & pSelected.Count
     GetClosestFeatureInCol pMap, pSelected, pPt, pFeat
    
     If pFeat Is Nothing Then Exit Sub
     Dim faname As String
     Dim pDS As IDataset
     Set pDS = pFeat.Class
     faname = pDS.name
     'MsgBox "Feat_Class.Name=" & pDS.name
     Dim strtype As String
     If m_subsys = "FCTSIM" Then
        lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.TYPE")
        If lIndex0 = -1 Then
           'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
           Exit Sub
        End If
        If Not IsNull(pFeat.Value(lIndex0)) Then strtype = CStr(pFeat.Value(lIndex0))
    Else
        'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.TYPE")
        lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.TYPE")
        If lIndex0 = -1 Then
           'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
           Exit Sub
        End If
        If Not IsNull(pFeat.Value(lIndex0)) Then strtype = CStr(pFeat.Value(lIndex0))
    End If
     'MsgBox "TYPE=" & strtype
     '---------------------------For FCTUNNEL BVMS ALL MESSAGE DISPLAY---------------------------
    If (Not m_bvmsFLayer Is Nothing) And strtype = "BVMS" Then
         Set pDisTable = m_bvmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         If faname = pDS.name Then
            'MsgBox "This feat belongs to BVMS"
            Call Disable_VMSMsgView
            If m_subsys = "FCTSIM" Then
                lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.EQT_ID")
                If lIndex0 = -1 Then
                    'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                    Exit Sub
                End If
                If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString0
                lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.PAGE_FLAG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlag = pFeat.Value(lIndex0)
                'MsgBox "strFlag=" & strFlag
                 lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.PAGE_MSG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strmsg = pFeat.Value(lIndex0)
                'MsgBox "strMsg=" & strmsg
                 lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.FLASH_MODE")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlash = pFeat.Value(lIndex0)
            Else
                'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.EQT_ID")
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.EQT_ID")
                If lIndex0 = -1 Then
                    'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                    Exit Sub
                End If
                If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString0
                'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.PAGE_FLAG")
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.PAGE_FLAG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlag = pFeat.Value(lIndex0)
                'MsgBox "strFlag=" & strFlag
                 'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.PAGE_MSG")
                 lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.PAGE_MSG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strmsg = pFeat.Value(lIndex0)
                'MsgBox "strMsg=" & strmsg
                 'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.FLASH_MODE")
                 lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.FLASH_MODE")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlash = pFeat.Value(lIndex0)
            End If
            '---------------Inteprete strFlag-------------------------------------
            m_subsys = ""
            flag2 = ""
            flag3 = ""
            flag4 = ""
            flag5 = ""
            flag6 = ""
            flag7 = ""
            flag8 = ""
            flag9 = ""
            flag10 = ""
            flag1 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag1 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag2 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag2 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag3 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag3 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag4 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag4 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag5 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag5 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag6 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag6 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag7 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag7 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag8 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag8 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag9 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort
            flag9 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag10 = strFlag
ExPort:
            '---------------Inteprete strmsg-------------------------------------
            sString2 = ""
            sString3 = ""
            sString4 = ""
            sString5 = ""
            sString6 = ""
            sString7 = ""
            sString8 = ""
            sString9 = ""
            sString10 = ""
            sString1 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString1 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString2 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString2 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString3 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString3 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString4 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString4 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString5 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString5 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString6 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString6 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString7 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString7 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString8 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString8 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString9 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort1
            sString9 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString10 = strmsg
ExPort1:
            '---------------Inteprete strFlash-------------------------------------
            flash2 = ""
            flash3 = ""
            flash4 = ""
            flash5 = ""
            flash6 = ""
            flash7 = ""
            flash8 = ""
            flash9 = ""
            flash10 = ""
            flash1 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash1 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash2 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash2 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash3 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash3 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash4 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash4 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash5 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash5 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash6 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash6 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash7 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash7 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash8 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash8 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash9 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort2
            flash9 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash10 = strFlash
ExPort2:
            If flag3 = "" Then Exit Sub
            'MsgBox "flag3=" & flag3
            '---------------Process Page1-------------
            If flag1 = "G" Then
                pcode1 = sString1
                sString1 = ""
            ElseIf flag1 = "C" Then
                gintPos = InStr(sString1, "|")
                If gintPos <= 0 Then
                    pcode1 = sString1
                    sString1 = ""
                Else
                    pcode1 = Mid(sString1, 1, gintPos - 1)
                    sString1 = Mid(sString1, gintPos + 1)
                End If
            End If
            '---------------Process Page2-------------
            If flag2 = "G" Then
               pcode2 = sString2
               sString2 = ""
            ElseIf flag2 = "C" Then
                gintPos = InStr(sString2, "|")
                If gintPos <= 0 Then
                    pcode2 = sString2
                    sString2 = ""
                Else
                    pcode2 = Mid(sString2, 1, gintPos - 1)
                    sString2 = Mid(sString2, gintPos + 1)
                End If
            End If
            '---------------Process Page3-------------
            If flag3 = "G" Then
                pcode3 = sString3
                sString3 = ""
            ElseIf flag3 = "C" Then
                gintPos = InStr(sString3, "|")
                If gintPos <= 0 Then
                    pcode3 = sString3
                    sString3 = ""
                Else
                    pcode3 = Mid(sString3, 1, gintPos - 1)
                    sString3 = Mid(sString3, gintPos + 1)
                End If
            End If
            '----------------To display Message & Picture----------------
            If flag4 = "" Then
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3
                Display_VMSMsgFlash flash1, flash2, flash3
                Exit Sub
            End If
            '---------------Process Page4-------------
            If flag4 = "G" Then
                pcode4 = sString4
                sString4 = ""
            ElseIf flag4 = "C" Then
                gintPos = InStr(sString4, "|")
                If gintPos <= 0 Then
                    pcode4 = sString4
                    sString4 = ""
                Else
                    pcode4 = Mid(sString4, 1, gintPos - 1)
                    sString4 = Mid(sString4, gintPos + 1)
                End If
            End If
            If flag5 = "" Then
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4
                Display_VMSMsgFlash flash1, flash2, flash3, flash4
                Exit Sub
            End If
            '---------------Process Page5-------------
            If flag5 = "G" Then
                pcode5 = sString5
                sString5 = ""
            ElseIf flag5 = "C" Then
                gintPos = InStr(sString5, "|")
                If gintPos <= 0 Then
                    pcode5 = sString5
                    sString5 = ""
                Else
                    pcode5 = Mid(sString5, 1, gintPos - 1)
                    sString5 = Mid(sString5, gintPos + 1)
                End If
            End If
            'MsgBox "pcode=5" & pcode5 & ",string5=" & sString5
            If flag6 = "" Then
                'MsgBox "Display 5 Pages!"
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4, pcode5
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5
                Exit Sub
            End If
            '---------------Process Page6-------------
            If flag6 = "G" Then
                pcode6 = sString6
                sString6 = ""
            ElseIf flag6 = "C" Then
                gintPos = InStr(sString6, "|")
                If gintPos <= 0 Then
                    pcode6 = sString6
                    sString6 = ""
                Else
                    pcode6 = Mid(sString6, 1, gintPos - 1)
                    sString6 = Mid(sString6, gintPos + 1)
                End If
            End If
            If flag7 = "" Then
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6
                Exit Sub
            End If
            '---------------Process Page7-------------
            If flag7 = "G" Then
                pcode7 = sString7
                sString7 = ""
            ElseIf flag7 = "C" Then
                gintPos = InStr(sString7, "|")
                If gintPos <= 0 Then
                    pcode7 = sString7
                    sString7 = ""
                Else
                    pcode7 = Mid(sString7, 1, gintPos - 1)
                    sString7 = Mid(sString7, gintPos + 1)
                End If
            End If
            If flag8 = "" Then
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7
                Exit Sub
            End If
            '---------------Process Page8-------------
            If flag8 = "G" Then
                pcode8 = sString8
                sString8 = ""
            ElseIf flag8 = "C" Then
                gintPos = InStr(sString8, "|")
                If gintPos <= 0 Then
                    pcode8 = sString8
                    sString8 = ""
                Else
                    pcode8 = Mid(sString8, 1, gintPos - 1)
                    sString8 = Mid(sString8, gintPos + 1)
                End If
            End If
            If flag9 = "" Then
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8
                Exit Sub
            End If
            '---------------Process Page9-------------
            If flag9 = "G" Then
                pcode9 = sString9
                sString9 = ""
            ElseIf flag9 = "C" Then
                gintPos = InStr(sString9, "|")
                If gintPos <= 0 Then
                    pcode9 = sString9
                    sString9 = ""
                Else
                    pcode9 = Mid(sString9, 1, gintPos - 1)
                    sString9 = Mid(sString9, gintPos + 1)
                End If
            End If
            If flag10 = "" Then
                Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8, sString9
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8, flash9
                Exit Sub
            End If
            '---------------Process Page10-------------
            If flag10 = "G" Then
                pcode10 = sString10
                sString10 = ""
            ElseIf flag10 = "C" Then
                gintPos = InStr(sString10, "|")
                If gintPos <= 0 Then
                    pcode10 = sString10
                    sString10 = ""
                Else
                    pcode10 = Mid(sString10, 1, gintPos - 1)
                    sString10 = Mid(sString10, gintPos + 1)
                End If
            End If
            Display_VMSMsgPic strtype, True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
            Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                sString6, sString7, sString8, sString9, sString10
            Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8, flash9, flash10
            Exit Sub
        End If
    End If
    '---------------------------For FCTunnel SVMS ALL MESSAGE DISPLAY-----------------------
    If (Not m_svmsFLayer Is Nothing) And strtype = "SVMS" Then
         Set pDisTable = m_svmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call Disable_VMSMsgView
            
            If m_subsys = "FCTSIM" Then
                lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.EQT_ID")
                If lIndex0 = -1 Then
                    'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                    Exit Sub
                End If
                If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString0
                lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.PAGE_FLAG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlag = pFeat.Value(lIndex0)
                'MsgBox "strFlag=" & strFlag
                 lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.PAGE_MSG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strmsg = pFeat.Value(lIndex0)
                'MsgBox "strMsg=" & strMsg
                 lIndex0 = pFeat.Fields.FindField("GIS_ST_SIM_FCTUN_VMS.FLASH_MODE")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlash = pFeat.Value(lIndex0)
                'MsgBox "strFlash=" & strFlash
            Else
                'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.EQT_ID")
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.EQT_ID")
                If lIndex0 = -1 Then
                    'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                    Exit Sub
                End If
                If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString0
                'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.PAGE_FLAG")
                lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.PAGE_FLAG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlag = pFeat.Value(lIndex0)
                'MsgBox "strFlag=" & strFlag
                 'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.PAGE_MSG")
                 lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.PAGE_FLAG")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strmsg = pFeat.Value(lIndex0)
                'MsgBox "strMsg=" & strMsg
                 'lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_FCTUN_VMS.FLASH_MODE")
                 lIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_ST_TUN_VMS.FLASH_MODE")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then strFlash = pFeat.Value(lIndex0)
                'MsgBox "strFlash=" & strFlash
            End If
            '---------------Inteprete strFlag-------------------------------------
            flag2 = ""
            flag3 = ""
            flag4 = ""
            flag5 = ""
            flag6 = ""
            flag7 = ""
            flag8 = ""
            flag9 = ""
            flag10 = ""
            flag1 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag1 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag2 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag2 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag3 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag3 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag4 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag4 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag5 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag5 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag6 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag6 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag7 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag7 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag8 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag8 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag9 = strFlag
            gintPos = InStr(strFlag, "/")
            If gintPos <= 0 Then GoTo ExPort3
            flag9 = Mid(strFlag, 1, gintPos - 1)
            strFlag = Mid(strFlag, gintPos + 1)
            flag10 = strFlag
ExPort3:
            '---------------Inteprete strmsg-------------------------------------
            sString2 = ""
            sString3 = ""
            sString4 = ""
            sString5 = ""
            sString6 = ""
            sString7 = ""
            sString8 = ""
            sString9 = ""
            sString10 = ""
            sString1 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString1 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString2 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString2 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString3 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString3 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString4 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString4 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString5 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString5 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString6 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString6 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString7 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString7 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString8 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString8 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString9 = strmsg
            gintPos = InStr(strmsg, "/")
            If gintPos <= 0 Then GoTo ExPort4
            sString9 = Mid(strmsg, 1, gintPos - 1)
            strmsg = Mid(strmsg, gintPos + 1)
            sString10 = strmsg
ExPort4:
            '---------------Inteprete strFlash-------------------------------------
            flash2 = ""
            flash3 = ""
            flash4 = ""
            flash5 = ""
            flash6 = ""
            flash7 = ""
            flash8 = ""
            flash9 = ""
            flash10 = ""
            flash1 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash1 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash2 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash2 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash3 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash3 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash4 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash4 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash5 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash5 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash6 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash6 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash7 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash7 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash8 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash8 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash9 = strFlash
            gintPos = InStr(strFlash, "/")
            If gintPos <= 0 Then GoTo ExPort5
            flash9 = Mid(strFlash, 1, gintPos - 1)
            strFlash = Mid(strFlash, gintPos + 1)
            flash10 = strFlash
ExPort5:
            If flag3 = "" Then Exit Sub
            '---------------Process Page1-------------
            If flag1 = "G" Then
                pcode1 = sString1
                sString1 = ""
            End If
            '---------------Process Page2-------------
            If flag2 = "G" Then
               pcode2 = sString2
               sString2 = ""
            End If
            '---------------Process Page3-------------
            If flag3 = "G" Then
                pcode3 = sString3
                sString3 = ""
            End If
            '----------------To display Message & Picture----------------
            If flag4 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3
                Display_VMSMsgFlash flash1, flash2, flash3
                Exit Sub
            End If
            '---------------Process Page4-------------
            If flag4 = "G" Then
                pcode4 = sString4
                sString4 = ""
            End If
            If flag5 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4
                Display_VMSMsgFlash flash1, flash2, flash3, flash4
                Exit Sub
            End If
            '---------------Process Page5-------------
            If flag5 = "G" Then
                pcode5 = sString5
                sString5 = ""
            End If
                    
            If flag6 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4, pcode5
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5
                Exit Sub
            End If
            '---------------Process Page6-------------
            If flag6 = "G" Then
                pcode6 = sString6
                sString6 = ""
            End If
            If flag7 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6
                Exit Sub
            End If
            '---------------Process Page7-------------
            If flag7 = "G" Then
                pcode7 = sString7
                sString7 = ""
            End If
            If flag8 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7
                Exit Sub
            End If
            '---------------Process Page8-------------
            If flag8 = "G" Then
                pcode8 = sString8
                sString8 = ""
            End If
            If flag9 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8
                Exit Sub
            End If
            '---------------Process Page9-------------
            If flag9 = "G" Then
                pcode9 = sString9
                sString9 = ""
            End If
            If flag10 = "" Then
                Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8, sString9
                Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8, flash9
                Exit Sub
            End If
            '---------------Process Page10-------------
            If flag10 = "G" Then
                pcode10 = sString10
                sString10 = ""
            End If
            Display_VMSMsgPic strtype, False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
            Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                sString6, sString7, sString8, sString9, sString10
            Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8, flash9, flash10
            Exit Sub
        End If
    End If
    '---------------------------------End Checking-----------------------------------
    
  Else ' start over at the current location
    m_pLastX = m_pX
    m_pLastY = m_pY
  End If
  
  Exit Sub
  
EH:
  'MsgBox "PMCSControl_m_pTimer_Timer: " & Err.Description
  Resume Next
End Sub

Private Function GetFCTunInfo(pDoc As IMxDocument, pActiveView As IActiveView, pMap As IMap, X As Long, Y As Long, ByRef pPt As IPoint, ByRef strLocDetail As String) As Integer
On Error Resume Next
        pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
        pMap.ClearSelection

        m_pX = X
        m_pY = Y
        Dim lIndex1 As Long, lIndex2 As Long, sString As String
        Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor ', pPt As IPoint
        Dim pApp As IMxApplication
        Dim pCur As IFeatureCursor
        Dim pQueryFilter As IQueryFilter
        Set pQueryFilter = New QueryFilter
        Dim pCurve As ICurve
        Dim pFeat As IFeature
        Dim pNearPoint As IPoint
        Set pNearPoint = New Point
        Dim DistOnCurve As Double
        Dim nearDist As Double
        Dim bRight As Boolean
        Set pApp = m_pApp
        Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)

        'get the box the point falls in
        Dim pPolygon As IPolygon
        Dim tmp As String
        Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_FCTUN_BOX", gisdbopr_user, gisdbopr_password), pPt, esriSpatialRelIntersects, "")
        Set pFeat = pCur.NextFeature
        Do While Not pFeat Is Nothing
            tmp = Trim(pFeat.Value(pFeat.Fields.FindField("NAME")))
            'MsgBox "tmp = " & tmp
            Set pPolygon = Nothing
            Select Case tmp
                Case "FCT_Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
                Case "PENANG_IR_Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
                Case "STAMFORD_IR_Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
            End Select
            Set pFeat = pCur.NextFeature
        Loop
        
        'get center line feature
        If pPolygon Is Nothing Then
            MsgBox "Attempt to create IR start point on an invalid FCT location"
            GetFCTunInfo = 0
            Exit Function
        End If
        Set pCur = Nothing
        Select Case tmp
            Case "FCT_Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_FCTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='CL' AND NAME='Centre Line'")
            Case "PENANG_IR_Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_FCTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='IR' AND NAME='PEN'")
            Case "STAMFORD_IR_Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_FCTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='IR' AND NAME='STF'")
        End Select
        If pCur Is Nothing Then
            MsgBox "Can't find IR creation baseline!"
            GetFCTunInfo = 0
            Exit Function
        End If
        Dim name As String
        Set pFeat = pCur.NextFeature
        '----------------------------------
        If Not pFeat Is Nothing Then
           'MsgBox "Has pFeat"
            Set pCurve = pFeat.Shape
            name = pFeat.Value(pFeat.Fields.FindField("NAME"))
            'MsgBox "name=" & name
            If name = "Centre Line" Then name = "FCT"
        Else
            MsgBox "Cannot create IR : cannot find matching outline feature"
            GetFCTunInfo = 0
            Exit Function
        End If
    
        'query distance(km) and dir with the point
        Dim actualMs As Double
        pCurve.QueryPointAndDistance esriNoExtension, pPt, False, pNearPoint, DistOnCurve, nearDist, bRight
        actualMs = pNearPoint.M
        'MsgBox "km=" & actualMs
        'check if clicked pt is exactly on a lus
        'if it's exactly on lus, +10 metres
        Dim offset As Double
        offset = 0
        Dim lane As String
        lane = "1"
        If name = "FCT" Then 'For FCT main Road
            If m_lusFLayer Is Nothing Then
                MsgBox "Please enable LUS layer!"
                GetFCTunInfo = 0
                Exit Function
            End If
            Set pCur = SpatialQuery(m_lusFLayer.FeatureClass, pPt, esriSpatialRelIntersects, "")
            Set pFeat = pCur.NextFeature
            If Not pFeat Is Nothing Then
                offset = 1
            End If
            'select the row of lus affected (down point)
            Set pFeat = Nothing
            actualMs = actualMs + offset
            pQueryFilter.whereClause = "DIR = 1 and DST_METER < " & actualMs
            'pQueryFilter.whereClause = pQueryFilter.whereClause & " and eway_code = " & eway_code
            'MsgBox pQueryFilter.whereClause
            Set pFeat = GetClosestFeature2(pPt, 3000, pQueryFilter, m_lusFLayer.FeatureClass)
            
            If Not pFeat Is Nothing Then
                lane = Trim(pFeat.Value(pFeat.Fields.FindField("NO_LANE")))
                lane = Right(lane, 1)
                pQueryFilter.whereClause = pQueryFilter.whereClause & " and NO_LANE like '%" & lane & "'"
                'If gfallback_flag Then pQueryFilter.whereClause = pQueryFilter.whereClause & " and eqt_id like '*" & lane & "'"
                'MsgBox pQueryFilter.whereClause
                Set pCur = m_lusFLayer.FeatureClass.Search(pQueryFilter, False)
                HighlightFeatures pCur, m_lusFLayer, pDoc
            Else
              'MsgBox "feat is nth in highlight"
            End If
        End If
        'Get the expressway feature
        pQueryFilter.whereClause = "ROADNAME = '" & name & "'"
        'MsgBox pQueryFilter.whereClause
        
        Dim pExpFC As IFeatureClass
       
'        If gfallback_flag Then
'            Set pExpFC = OpenGEOFeatureClass(gfbackDBfileDir, "GIS_EXPRESSWAY")
'        Else
            Set pExpFC = OpenSDEFeatureClass("GISDBO.GIS_EXPRESSWAY", gisdbopr_user, gisdbopr_password)
'        End If
         
        Set pCur = pExpFC.Search(pQueryFilter, False)
        Set pFeat = pCur.NextFeature
        If Not pFeat Is Nothing Then
            'Set pCurve = pFeat.Shape
        Else
            'MsgBox pQueryFilter.whereClause
            MsgBox "Cannot create IR : cannot find matching expressway feature"
            GetFCTunInfo = 0
            Exit Function
        End If
        
        If bRight Then
            offset = (lane * 3.5) / 2
        Else
            offset = -1 * (lane * 3.5) / 2
        End If
        m_pApp.StatusBar.Message(0) = "Offset : " & CStr(offset)
        'MsgBox offset
        Set pPt = FindPointRouteLocation(pExpFC, "ROADNAME", name, "", actualMs, offset)
        strLocDetail = name
        'shift normal line from km of expressway to either left or right of exp (15m - 20m)
        'the to point of the normal line will be the IR point
        GetFCTunInfo = 1
        'MsgBox pPt.X & "," & pPt.Y
End Function

Private Function GetWSVTunInfo(pDoc As IMxDocument, pActiveView As IActiveView, pMap As IMap, X As Long, Y As Long, ByRef pPt As IPoint, ByRef strLocDetail As String) As Integer
'added by osh for WSV
On Error Resume Next
        pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
        pMap.ClearSelection

        m_pX = X
        m_pY = Y
        Dim lIndex1 As Long, lIndex2 As Long, sString As String
        Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor ', pPt As IPoint
        Dim pApp As IMxApplication
        Dim pCur As IFeatureCursor
        Dim pQueryFilter As IQueryFilter
        Set pQueryFilter = New QueryFilter
        Dim pCurve As ICurve
        Dim pFeat As IFeature
        Dim pNearPoint As IPoint
        Set pNearPoint = New Point
        Dim DistOnCurve As Double
        Dim nearDist As Double
        Dim bRight As Boolean
        Set pApp = m_pApp
        Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)

        'get the box the point falls in
        Dim pPolygon As IPolygon
        Dim tmp As String
        Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_WSVTUN_BOX", gisdbopr_user, gisdbopr_password), pPt, esriSpatialRelIntersects, "")
        Set pFeat = pCur.NextFeature
        Do While Not pFeat Is Nothing
            tmp = Trim(pFeat.Value(pFeat.Fields.FindField("NAME")))
            'MsgBox "tmp = " & tmp
            Set pPolygon = Nothing
            Select Case tmp
                Case "MCN_Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
                Case "MCS_Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
                Case "MAC_Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
            End Select
            Set pFeat = pCur.NextFeature
        Loop
        
        'get center line feature
        If pPolygon Is Nothing Then
            MsgBox "Attempt to create IR start point on an invalid WVT location"
            GetWSVTunInfo = 0
            Exit Function
        End If
        Set pCur = Nothing
        Dim strdir, strCond As String
        strdir = "2"    'MCS and MAC are both dir 2
        strCond = ">"   'MCS and MAC condition are both > than the actualM value
        
        Select Case tmp
            Case "MCN_Boundary":
                strdir = "1"
                strCond = "<"
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_WSVTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='MM' AND NAME='WSV_MCN'")
            Case "MCS_Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_WSVTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='MC' AND NAME='WSV_MCS'")
            Case "MAC_Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_WSVTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='MM' AND NAME='WSV_MAC'")
        End Select
        If pCur Is Nothing Then
            MsgBox "Can't find IR creation baseline!"
            GetWSVTunInfo = 0
            Exit Function
        End If
        Dim name As String
        Set pFeat = pCur.NextFeature
        '----------------------------------
        If Not pFeat Is Nothing Then
           'MsgBox "Has pFeat"
            Set pCurve = pFeat.Shape
            name = pFeat.Value(pFeat.Fields.FindField("NAME"))
            'MsgBox "name=" & name
'            If name = "Centre Line" Then name = "FCT"
        Else
            MsgBox "Cannot create IR : cannot find matching outline feature"
            GetWSVTunInfo = 0
            Exit Function
        End If
    
        'query distance(km) and dir with the point
        Dim actualMs As Double
        pCurve.QueryPointAndDistance esriNoExtension, pPt, False, pNearPoint, DistOnCurve, nearDist, bRight
        actualMs = pNearPoint.M
        'MsgBox "km=" & actualMs
        'check if clicked pt is exactly on a lus
        'if it's exactly on lus, +10 metres
        Dim offset As Double
        offset = 0
        Dim lane As String
        lane = "1"
        If Left(name, 3) = "WSV" Then 'For
            If m_wsv_lusFLayer Is Nothing Then
                MsgBox "Please enable LUS layer!"
                GetWSVTunInfo = 0
                Exit Function
            End If
            Set pCur = SpatialQuery(m_wsv_lusFLayer.FeatureClass, pPt, esriSpatialRelIntersects, "")
            Set pFeat = pCur.NextFeature
            If Not pFeat Is Nothing Then
                offset = 1
            End If
            'select the row of lus affected (down point)
            Set pFeat = Nothing
            actualMs = actualMs + offset
            'pQueryFilter.whereClause = "DIR = 1 and DST_METER < " & actualMs
            pQueryFilter.whereClause = "DIR = " & strdir & " and DST_METER " & strCond & " " & actualMs & " and LOCATION = '" & Right(name, 3) & "'"
            'pQueryFilter.whereClause = pQueryFilter.whereClause & " and eway_code = " & eway_code
'            MsgBox pQueryFilter.whereClause
            Set pFeat = GetClosestFeature2(pPt, 3000, pQueryFilter, m_wsv_lusFLayer.FeatureClass)
            
            If Not pFeat Is Nothing Then
                lane = Trim(pFeat.Value(pFeat.Fields.FindField("NO_LANE")))
                lane = Right(lane, 2)
                pQueryFilter.whereClause = pQueryFilter.whereClause & " and NO_LANE like '%" & lane & "'"
                'If gfallback_flag Then pQueryFilter.whereClause = pQueryFilter.whereClause & " and eqt_id like '*" & lane & "'"
'                MsgBox pQueryFilter.whereClause
                Set pCur = m_wsv_lusFLayer.FeatureClass.Search(pQueryFilter, False)
                HighlightFeatures pCur, m_wsv_lusFLayer, pDoc
            Else
'              MsgBox "feat is nth in highlight"
            End If
        End If
        'Get the expressway feature
        pQueryFilter.whereClause = "ROADNAME = '" & name & "'"
'        MsgBox pQueryFilter.whereClause
        
        Dim pExpFC As IFeatureClass
       
'        If gfallback_flag Then
'            Set pExpFC = OpenGEOFeatureClass(gfbackDBfileDir, "GIS_EXPRESSWAY")
'        Else
            Set pExpFC = OpenSDEFeatureClass("GISDBO.GIS_EXPRESSWAY", gisdbopr_user, gisdbopr_password)
'        End If
         
        Set pCur = pExpFC.Search(pQueryFilter, False)
        Set pFeat = pCur.NextFeature
        If Not pFeat Is Nothing Then
            'Set pCurve = pFeat.Shape
        Else
            'MsgBox pQueryFilter.whereClause
            MsgBox "Cannot create IR : cannot find matching expressway feature"
            GetWSVTunInfo = 0
            Exit Function
        End If
        
        lane = Right(lane, 1)
        If bRight Then
            offset = (lane * 3.5) / 2
        Else
            offset = -1 * (lane * 3.5) / 2
        End If
        m_pApp.StatusBar.Message(0) = "Offset : " & CStr(offset)
'        MsgBox "Offset: " & offset
        Set pPt = FindPointRouteLocation(pExpFC, "ROADNAME", name, "", actualMs, offset)
        strLocDetail = name
        'strLocDetail = "WSV"
        'shift normal line from km of expressway to either left or right of exp (15m - 20m)
        'the to point of the normal line will be the IR point
        GetWSVTunInfo = 1
'        MsgBox pPt.X & "," & pPt.Y
End Function

Private Function GetSGTTunInfo(pDoc As IMxDocument, pActiveView As IActiveView, pMap As IMap, X As Long, Y As Long, ByRef pPt As IPoint, ByRef strLocDetail As String) As Integer
'added by osh for SGT
On Error Resume Next
        pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
        pMap.ClearSelection

        m_pX = X
        m_pY = Y
        Dim lIndex1 As Long, lIndex2 As Long, sString As String
        Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor ', pPt As IPoint
        Dim pApp As IMxApplication
        Dim pCur As IFeatureCursor
        Dim pQueryFilter As IQueryFilter
        Set pQueryFilter = New QueryFilter
        Dim pCurve As ICurve
        Dim pFeat As IFeature
        Dim pNearPoint As IPoint
        Set pNearPoint = New Point
        Dim DistOnCurve As Double
        Dim nearDist As Double
        Dim bRight As Boolean
        Set pApp = m_pApp
        Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)

        'get the box the point falls in
        Dim pPolygon As IPolygon
        Dim tmp As String
        Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_SGTTUN_BOX", gisdbopr_user, gisdbopr_password), pPt, esriSpatialRelIntersects, "")
        Set pFeat = pCur.NextFeature
        Do While Not pFeat Is Nothing
            tmp = Trim(pFeat.Value(pFeat.Fields.FindField("NAME")))
            'MsgBox "tmp = " & tmp
            Set pPolygon = Nothing
            Select Case tmp
                Case "SGW Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
                Case "SGL Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
                Case "SGK Boundary":
                    Set pPolygon = pFeat.Shape
                    'MsgBox "tmp2 = " & tmp
                    Exit Do
            End Select
            Set pFeat = pCur.NextFeature
        Loop
        
        'get center line feature
        If pPolygon Is Nothing Then
            MsgBox "Attempt to create IR start point on an invalid SGT location"
            GetSGTTunInfo = 0
            Exit Function
        End If
        Set pCur = Nothing
        Dim strdir, strCond As String
        strdir = "1"    'All SGT links are Dir 1
        strCond = "<"
        
        Select Case tmp
            Case "SGW Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_SGTTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='MM' AND NAME='SGW KM Mark'")
            Case "SGL Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_SGTTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='MM' AND NAME='SGL KM Mark'")
            Case "SGK Boundary":
                Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_ST_SGTTUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "TYPE='MM' AND NAME='SGK KM Mark'")
        End Select
        If pCur Is Nothing Then
            MsgBox "Can't find IR creation baseline!"
            GetSGTTunInfo = 0
            Exit Function
        End If
        Dim name As String
        Set pFeat = pCur.NextFeature
        '----------------------------------
        If Not pFeat Is Nothing Then
           'MsgBox "Has pFeat"
            Set pCurve = pFeat.Shape
            name = pFeat.Value(pFeat.Fields.FindField("NAME"))
'            MsgBox "name=" & name
'            If name = "Centre Line" Then name = "FCT"
        Else
            MsgBox "Cannot create IR : cannot find matching outline feature"
            GetSGTTunInfo = 0
            Exit Function
        End If
    
        'query distance(km) and dir with the point
        Dim actualMs As Double
        pCurve.QueryPointAndDistance esriNoExtension, pPt, False, pNearPoint, DistOnCurve, nearDist, bRight
        actualMs = pNearPoint.M
'        MsgBox "km=" & actualMs
        'check if clicked pt is exactly on a lus
        'if it's exactly on lus, +10 metres
        Dim offset As Double
        offset = 0
        Dim lane As String
        lane = "1"
        'If Left(name, 3) = "SGT" Then 'NAME attribute value of the centre line with KM mark is "SGT"???
        If Right(name, 7) = "KM Mark" Then 'NAME attribute value of the KM mark line
            If m_sgt_lusFLayer Is Nothing Then
                MsgBox "Please enable LUS layer!"
                GetSGTTunInfo = 0
                Exit Function
            End If
            Set pCur = SpatialQuery(m_sgt_lusFLayer.FeatureClass, pPt, esriSpatialRelIntersects, "")
            Set pFeat = pCur.NextFeature
            If Not pFeat Is Nothing Then
                offset = 1
            End If
            'select the row of lus affected (down point)
            Set pFeat = Nothing
            actualMs = actualMs + offset
            'pQueryFilter.whereClause = "DIR = 1 and DST_METER < " & actualMs
            pQueryFilter.whereClause = "DIR = " & strdir & " and DST_METER " & strCond & " " & actualMs & " and LOCATION = '" & Left(name, 3) & "'"
            'pQueryFilter.whereClause = pQueryFilter.whereClause & " and eway_code = " & eway_code
'            MsgBox pQueryFilter.whereClause
            Set pFeat = GetClosestFeature2(pPt, 3000, pQueryFilter, m_sgt_lusFLayer.FeatureClass)
            
            If Not pFeat Is Nothing Then
                lane = Trim(pFeat.Value(pFeat.Fields.FindField("NO_LANE")))
                lane = Right(lane, 1)
                pQueryFilter.whereClause = pQueryFilter.whereClause & " and NO_LANE like '%" & lane & "'"
                'If gfallback_flag Then pQueryFilter.whereClause = pQueryFilter.whereClause & " and eqt_id like '*" & lane & "'"
'                MsgBox pQueryFilter.whereClause
                Set pCur = m_sgt_lusFLayer.FeatureClass.Search(pQueryFilter, False)
                HighlightFeatures pCur, m_sgt_lusFLayer, pDoc
            Else
'              MsgBox "feat is nth in highlight"
            End If
        End If
        'Get the expressway feature
        pQueryFilter.whereClause = "ROADNAME = '" & Left(name, 3) & "'" 'the 1st 3 char from KM Mark feature
'        MsgBox pQueryFilter.whereClause
        
        Dim pExpFC As IFeatureClass
       
'        If gfallback_flag Then
'            Set pExpFC = OpenGEOFeatureClass(gfbackDBfileDir, "GIS_EXPRESSWAY")
'        Else
            Set pExpFC = OpenSDEFeatureClass("GISDBO.GIS_EXPRESSWAY", gisdbopr_user, gisdbopr_password)
'        End If
         
        Set pCur = pExpFC.Search(pQueryFilter, False)
        Set pFeat = pCur.NextFeature
        If Not pFeat Is Nothing Then
            'Set pCurve = pFeat.Shape
        Else
            'MsgBox pQueryFilter.whereClause
            MsgBox "Cannot create IR : cannot find matching expressway feature"
            GetSGTTunInfo = 0
            Exit Function
        End If
        
        lane = Right(lane, 1)
        If bRight Then
            offset = (lane * 3.5) / 2
        Else
            offset = -1 * (lane * 3.5) / 2
        End If
        m_pApp.StatusBar.Message(0) = "Offset : " & CStr(offset)
'        MsgBox "Offset: " & offset
        Set pPt = FindPointRouteLocation(pExpFC, "ROADNAME", Left(name, 3), "", actualMs, offset)
        strLocDetail = Left(name, 3) '1st 3 char from KM Mark, SGK, SGL or SGW
        'strLocDetail = "SGT"
        'shift normal line from km of expressway to either left or right of exp (15m - 20m)
        'the to point of the normal line will be the IR point
        GetSGTTunInfo = 1
'        MsgBox pPt.X & "," & pPt.Y
End Function

Private Function GetContainedFeats1(pDoc As IMxDocument, artLayer As IFeatureLayer, kmLayer As IFeatureLayer, wclause1 As String, wclause2 As String, ByRef pFeat As IFeature) As Collection
On Error GoTo ErrorHandler
     Dim pMap As IMap
     Dim pFeatures As Collection
     Dim pFeatcls As IFeatureClass, pFeatureClass As IFeatureClass
     Dim pFeatCur As IFeatureCursor
     Dim pFeatCursor As IFeatureCursor
     'Dim pFeat As IFeature
     Dim pFeature As IFeature
     Dim pQFilt As IQueryFilter
     Dim pFilter As ISpatialFilter
     Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
     Dim pDisTable As IDisplayTable
     Dim strShapeFieldName As String
     
     Set pMap = pDoc.FocusMap
     Set pFeatures = New Collection
     Set pFeat = Nothing
     Set pFeature = Nothing
     Set GetContainedFeats1 = Nothing
     
     If Not artLayer Is Nothing Then
        If Not kmLayer Is Nothing Then
            Set pFeatcls = kmLayer.FeatureClass
            Set pQFilt = New QueryFilter
            'MsgBox wclause1
            pQFilt.whereClause = wclause1
            Set pFeatCur = pFeatcls.Search(pQFilt, False)
            Set pFeat = pFeatCur.NextFeature
            If pFeat Is Nothing Then
                'MsgBox "pFeat is Nothing in kmLayer"
                Exit Function
            End If
            Set pTopo = pFeat.ShapeCopy
            Set pBufGeom = pTopo.Buffer(0.001)
            Set pFilter = New SpatialFilter
            Set pFilter.Geometry = pBufGeom
            pFilter.SpatialRel = esriSpatialRelContains
            
            Set pDisTable = artLayer
             'If Not TypeOf pDisTable.DisplayTable Is IRelQueryTable Then
                  'MsgBox "The ir_fclyr is not joined"
             'Else
                 'MsgBox "The ir_fclyr is joined"
             'End If
             Set pFeatureClass = pDisTable.DisplayTable
            
             strShapeFieldName = pFeatureClass.ShapeFieldName
             Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
             pFilter.GeometryField = pFeatureClass.ShapeFieldName
             pFilter.whereClause = wclause2
             'MsgBox "wclause1=" & wclause1
             'MsgBox "wclause2=" & wclause2
             Set pFeatCursor = pFeatureClass.Search(pFilter, False)
             Set pFeature = pFeatCursor.NextFeature
                 
             If Not pFeature Is Nothing Then
                'MsgBox "pFeature got in artLayer"
                Do While Not pFeature Is Nothing
                   pFeatures.Add pFeature
                   Set pFeature = pFeatCursor.NextFeature
                Loop
             Else
                'MsgBox "pFeature is Nothing in artLayer"
             End If
        End If
     End If
     Set GetContainedFeats1 = pFeatures
     
     Set pFeatures = Nothing
Exit Function
ErrorHandler:
  'MsgBox "Pmcs_Control: GetCotainedFeats---  " & Err.Description
  
  Resume Next
End Function
Private Sub ShowFirePlanText(text0 As String)
On Error Resume Next
  m_fplanPicture.Visible = False
  Dim iret As Long
  iret = SetParent(m_fplanPicture.hwnd, m_pApp.hwnd)
  'MsgBox "text0"
  m_fplanPicture.Height = m_fplanPicture.TextHeight(text0)
  m_fplanPicture.Width = m_fplanPicture.TextWidth(text0)
  'MsgBox "Screen.Width=" & Screen.Width & "Screen.Height=" & Screen.Height
'  m_fplanPicture.Top = Screen.Height - m_fplanPicture.Height - 1500
'  m_fplanPicture.Left = 1000
  'MsgBox "old_Top=" & m_fplanPicture.Top & "old_Left=" & m_fplanPicture.Left
  m_fplanPicture.Top = 1500
  If Screen.Width < 30720 Then
    m_fplanPicture.Left = Screen.Width - m_fplanPicture.Width - 500
  Else
    m_fplanPicture.Left = Screen.Width / 2 - m_fplanPicture.Width - 500
  End If
  
  stext0 = text0
  m_fplanPicture.Visible = True
  'frmfireplan.render_fire_plan text0
  'm_dispTimer.Enabled = True
  m_dispTimer.Interval = 200
End Sub
Private Sub ShowContextMenuFire(pMap As IMap)
On Error Resume Next
    Dim pSelected As esriCore.IEnumFeature
    Dim pFeature As esriCore.IFeature
    Dim fireZoneSelected As Boolean
    
    fireZoneSelected = False
    Set pSelected = pMap.FeatureSelection
    pSelected.Reset
    Set pFeature = pSelected.Next
    Do While (Not pFeature Is Nothing)
        If pFeature.Class.AliasName = "GIS_ST_PMCS_FIRE_ZONE" Then
            fireZoneSelected = True
        End If
        'MsgBox "pFeature.Class.AliasName=" & pFeature.Class.AliasName
        Set pFeature = pSelected.Next
    Loop
    
    If Not fireZoneSelected Then
        MsgBox "No fire zone selected"
        Exit Sub
    End If
    If m_fireZoneFLayer Is Nothing Then
       MsgBox "Could not find fire zone layer."
       'Set m_pApp.CurrentTool = Nothing
       Exit Sub
    End If
    Dim pFirePlanContMenu As ICommandBar
    Dim pitem As ICommandItem
    ' Create a new context menu
    Set pFirePlanContMenu = m_pApp.Document.CommandBars.Create("FirePlanContextMenu", esriCmdBarTypeShortcutMenu)
    ' Add an item to it
    Set pitem = pFirePlanContMenu.CreateMacroItem("Activate", 4, "Normal.ThisDocument.Activate_plan_ST")
    Set pitem = pFirePlanContMenu.CreateMacroItem("De-Activate", 4, "Normal.ThisDocument.DeActivate_plan_ST")
    ' Display the menu
    pFirePlanContMenu.Popup
End Sub

