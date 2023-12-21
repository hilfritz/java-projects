VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Monitor"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
'-----------------------IW_GIS Module -----------------------------
'Company Name: Singapore Technologies Electronics Pte Ltd (Info-Comm System)
'Author Name : Zhang Li
'Last Date of Update: 07/01/2008
'------------------------------------------------------------------
'Title: Monitor
Option Explicit
Private m_pBitmap As IPictureDisp

Private m_pX As Single      ' current x position
Private m_pY As Single      ' current y position
Private m_pLastX As Single  ' x position when timer starts
Private m_pLastY As Single  ' y position when timer starts

'Junction Display
Private m_plview As MSFlexGrid
Private m_jPicture As PictureBox

'TTD display
Private m_tPicture As PictureBox
Private m_tPicture1 As PictureBox
'TID display
Private m_iPicture As PictureBox
Private m_iPicture1 As PictureBox
'TED display
Private m_ePicture As PictureBox
Private m_ePicture1 As PictureBox
'TMD display
Private m_mPicture As PictureBox
Private m_mPicture1 As PictureBox
'TSD display
Private m_sPicture As PictureBox
Private m_sPicture1 As PictureBox

'IR
Private m_irView As PictureBox
Private m_irLabel As Label
'SURVEILLANCE CAMERA
'Private WithEvents m_ptzView As PictureBox
Private m_ptzView As PictureBox
Private m_ptzLabel As Label
'DETECTION CAMERA
Private m_decView As PictureBox
Private m_decLabel As Label
'SOS
Private m_sosView As PictureBox
Private m_sosLabel As Label

'***  Picture box for Full Graphic VMS -- osh
Private m_FullGraphicVMSPicBx As PictureBox
Private m_FullGraphicVMSIDPicBx As PictureBox
'****

'Private WithEvents Testfrm As Form

Private m_juncFLayer As IFeatureLayer  ' For junctions layer to search
Private m_pFLayer As IFeatureLayer

Private m_irFLayer As IFeatureLayer  ' For IR layer to search

Private m_pFLayer1 As IFeatureLayer  'For vms (exclude TID) layer to search
Private m_vmsFLayer As IFeatureLayer  'For vms (exclude TID) layer to control

Private m_pFLayer2 As IFeatureLayer  'For surveillance camera layer to search
Private m_pFLayer3 As IFeatureLayer  'For detection camera layer to search
Private m_pFLayer4 As IFeatureLayer  'For sos layer to search
Private m_tidFLayer As IFeatureLayer  'For TID layer to search
Private m_jeFLayer As IFeatureLayer  'For J'EYE Camera to search

'** OSH
Private m_CorrKMFLayer As IFeatureLayer ' For searching Corridor KM layer
Private m_CorrFLayer As IFeatureLayer ' For searching Corridor layer

Private m_EACJuncFLayer As IFeatureLayer ' For searching EAC junction

'--- For EA EQT CONTROL
Private m_EAVMSFLayer As IFeatureLayer  'For EA VMS
Private m_PGSVMSFLayer As IFeatureLayer 'For PGS VMS

Private m_EADCamFLayer As IFeatureLayer 'For EA Det CAM
Private m_EASurvFLayer As IFeatureLayer 'For EA Surv Cam
'**

Private m_rdFLayer As IFeatureLayer  'For expressway layer to search
Private m_kmFLayer As IFeatureLayer  'For expressway km Mark layer to search
Private m_artFLayer As IFeatureLayer 'For Arterial road layer(CATB) to search
Private m_artFLayer1 As IFeatureLayer 'For Arterial road layer(OTHERS) to search
Private m_lusFLayer As IFeatureLayer  'For LUS layer to search
'-----For FCT EQT -----------------------------
Private m_fctvmsFLayer As IFeatureLayer
Private m_fctnesFLayer As IFeatureLayer
Private m_fctptzFLayer As IFeatureLayer
Private m_fctdetFLayer As IFeatureLayer
'-----For KPE VMS message display-----------------------------------
Private m_avmsFLayer As IFeatureLayer   'for KPE Open AVMS
Private m_evmsFLayer As IFeatureLayer   'for KPE Open EVMS
Private m_tvmsFLayer As IFeatureLayer   'for KPE Open TVMS
Private m_ktidFLayer As IFeatureLayer    'for KPE Open TID
Private m_tledFLayer As IFeatureLayer   'for KPE Open TLED
Private m_vslFLayer As IFeatureLayer    'for KPE Open VSL
Private m_aidcFLayer As IFeatureLayer   'for KPE Open AIDC camera
Private m_cctcFLayer As IFeatureLayer   'for KPE Open CCTC camera
Private m_barFLayer As IFeatureLayer   'for KPE Open Barrier
Private m_tfsFLayer As IFeatureLayer   'for KPE Open TFS
'-----For MCE full graphic VMS message display and other eqt mouse over eqt detail-----------------------------------
Private m_avmmFLayer As IFeatureLayer   'for MCE Open AVMM
Private m_evmmFLayer As IFeatureLayer   'for MCE Open EVMM
Private m_mvmsFLayer As IFeatureLayer   'for MCE Open MVMS
Private m_tidmFLayer As IFeatureLayer   'for MCE Open TIDM
Private m_vslmFLayer As IFeatureLayer   'for MCE Open VSLM
Private m_tclmFLayer  As IFeatureLayer  'for MCE Open TCLM
Private m_midcFLayer As IFeatureLayer   'for MCE Open MIDC
Private m_mcctcFLayer  As IFeatureLayer 'for MCE Open CCTC
Private m_barrFLayer As IFeatureLayer   'for MCE Open BARRIER
Private m_tfsmFLayer As IFeatureLayer   'for MCE Open TFSM
'-----For New ERS message display-----------------------------------
Private m_ersFLayer As IFeatureLayer   'for Open ERS
'For --------kpe vms picture display--------------------------------
Private m_kPicture1 As PictureBox
Private m_kPicture2 As PictureBox
Private m_kPicture3 As PictureBox
Private m_kPicture4 As PictureBox
Private m_kPicture5 As PictureBox
Private m_kPicture6 As PictureBox
Private m_kPicture7 As PictureBox
Private m_kPicture8 As PictureBox
Private m_kPicture9 As PictureBox
Private m_kPicture10 As PictureBox
Private m_kPicture11 As PictureBox
'For --------FCT vms picture display------------
Private m_fPicture1 As PictureBox
Private m_fPicture2 As PictureBox
Private m_fPicture3 As PictureBox
Private m_fPicture4 As PictureBox
Private m_fPicture5 As PictureBox
Private m_fPicture6 As PictureBox
Private m_fPicture7 As PictureBox
Private m_fPicture8 As PictureBox
Private m_fPicture9 As PictureBox
Private m_fPicture10 As PictureBox
Private m_fPicture11 As PictureBox
'Private pdGpLayer As IGroupLayer
Private pdGpLayer As esriCore.ICompositeLayer
Private pcsGpLayer As esriCore.ICompositeLayer

Private pFeatLayerCol As Collection

Private WithEvents m_pTimer As Timer
Attribute m_pTimer.VB_VarHelpID = -1

Private WithEvents m_dispTimer As Timer
Attribute m_dispTimer.VB_VarHelpID = -1

Private Type POINTAPI
        X As Long
        Y As Long
End Type
Private Declare Function GetCursorPos Lib "user32" (lpPoint As POINTAPI) As Long
Private Declare Function SetCapture Lib "user32" (ByVal hwnd As Long) As Long
Private Declare Function GetCapture Lib "user32" () As Long
Private Declare Function ReleaseCapture Lib "user32" () As Long

'-------------------------------Initializing------------------------------------------'
'Private ofrmTest As frmTest
Dim stext0 As String, stext1 As String, stext2 As String, stext3 As String, stext4 As String
Dim m_pApp As IApplication
Dim pMouseCursor As IMouseCursor

Implements ICommand
Implements ITool
Property Get GetPosstr() As String
   GetPosstr = girstr
End Property
Property Get GetJunction_SiteID() As String
   GetJunction_SiteID = siteid_str
End Property

Public Property Get CurrentApp() As IApplication
    Set CurrentApp = m_sApp
End Property
Private Sub ShowJunPlan(text As String)
On Error Resume Next
  m_jPicture.Height = m_plview.Height + 60
  m_jPicture.Width = m_plview.Width + 60
  m_plview.Left = 20
  m_plview.Top = 20
  'm_jPicture.Height = m_plview.Height
  'm_jPicture.Width = m_plview.Width
  'm_plview.Left = 0
  'm_plview.Top = 0
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  ' position the picture
  'm_pPicture.Width = m_pLabel.Width + 50
  
  'frmjplan.Caption = "Junction Signal Plan (junction id: " & text & ")"
  'frmjplan.Caption = "Junction Signal Plan"
  
  'MsgBox "Check Range:"
  'If (Screen.Height - (pT.y * Screen.TwipsPerPixelY + 50)) < frmjplan.Height Then
    'MsgBox "Top not enough"
  '  frmjplan.Top = pT.y * Screen.TwipsPerPixelY - frmjplan.Height - 50
  'Else
  '  frmjplan.Top = pT.y * Screen.TwipsPerPixelY + 50
  'End If
  'If (Screen.Width - (pT.x * Screen.TwipsPerPixelX + 50)) < frmjplan.Width Then
    'MsgBox "Right not enough"
  '  frmjplan.Left = pT.x * Screen.TwipsPerPixelX - frmjplan.Width - 50
  'Else
  '  frmjplan.Left = pT.x * Screen.TwipsPerPixelX + 50
  'End If
  Dim iret As Long
  'iret = SetParent(m_plview.hwnd, m_pApp.hwnd)
  iret = SetParent(m_jPicture.hwnd, m_pApp.hwnd)
  
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_jPicture.Height + 800) Then
     m_jPicture.Top = pT.Y * Screen.TwipsPerPixelY - (m_jPicture.Height + 50) - 280 - 100
     'MsgBox "out"
  Else
    m_jPicture.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_jPicture.Width Then
        m_jPicture.Left = pT.X * Screen.TwipsPerPixelX - m_jPicture.Width - 50
    Else
        m_jPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_jPicture.Width Then
        m_jPicture.Left = pT.X * Screen.TwipsPerPixelX - m_jPicture.Width - 50
    Else
        m_jPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  End If
   
  Dim site_id As String
  site_id = text
  Set_pview site_id
  
  'frmjplan.Show
  'frmjplan.Visible = True
  
  m_dispTimer.Interval = 500
  'm_plview.Visible = True
  m_jPicture.Visible = True
  'm_pPicture.Visible = True
  'MsgBox "Show TipText"
End Sub
Private Function Check_JunSPLITVAL(sval As Long) As String
On Error Resume Next
    Dim phex
    Dim mhex
    If sval = 0 Then
        Check_JunSPLITVAL = "0"
    ElseIf sval = 1 Then
        Check_JunSPLITVAL = "SKIP"
    ElseIf sval = -1 Then
        Check_JunSPLITVAL = ""
    Else
        phex = Hex(sval)
        mhex = ("&H" & phex) And &H8000
        If mhex = 0 Then
            Check_JunSPLITVAL = CStr(sval) & "%"
        Else
             mhex = ("&H" & phex) And &H7FFF
             Check_JunSPLITVAL = CStr(mhex) & "s"
        End If
    End If
End Function
Private Sub Set_pview(site_id As String)
On Error GoTo ErrHandler
    Dim cl As String, sp As String, lp As String, op As String, phaseid As String, _
    spl As String, a As String, b As String, c As String, d As String, e As String, opl As String
    cl = ""
    sp = ""
    lp = ""
    op = ""
    spl = ""
    a = ""
    b = ""
    c = ""
    d = ""
    e = ""
    opl = ""
    
'    If gfallback_flag Then
'        Set conn = OpenGeoDB(gfbackDBfileDir)        'Connect to Personal GEO DB
'    Else
        Set conn = OpenDBOConn                 'Connect to SDE DB
'    End If
    '-----------------Open DBO.SITE_PLAN_STATUS table---------------------
    Dim strSQL As String
    Dim rstPlan As ADODB.Recordset
    Dim intIrCount As Integer
    Set rstPlan = New ADODB.Recordset
   
    strSQL = "Select * from " & gdbpath & "SITE_PLAN_STATUS WHERE SITE_ID = "
    strSQL = strSQL & Val(site_id)
    'MsgBox strSQL
    rstPlan.Open strSQL, _
                conn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    'MsgBox "Open Table OK"
    If Not rstPlan.EOF Then
        rstPlan.MoveFirst
        If Not IsNull(rstPlan!CYCLE_TIME) Then cl = CStr(rstPlan!CYCLE_TIME)
        If Not IsNull(rstPlan!SPLIT_PLAN_NO) Then sp = CStr(rstPlan!SPLIT_PLAN_NO)
        If Not IsNull(rstPlan!LINK_PLAN_NO) Then lp = CStr(rstPlan!LINK_PLAN_NO)
        If Not IsNull(rstPlan!OFFSET_PLAN_NO) Then op = CStr(rstPlan!OFFSET_PLAN_NO)
        If Not IsNull(rstPlan!SP_LOCKED) Then spl = Trim(CStr(rstPlan!SP_LOCKED))
        If Not IsNull(rstPlan!OP_LOCKED) Then opl = Trim(CStr(rstPlan!OP_LOCKED))
        
        If spl = "1" Then
            spl = "Yes"
        Else
            spl = "No"
        End If
        If opl = "1" Then
            opl = "Yes"
        Else
            opl = "No"
        End If
        'MsgBox "cl=" & cl & "spl=" & spl
        If Val(sp) = 0 Then
            a = Check_JunSPLITVAL(rstPlan!PT_A)
            b = Check_JunSPLITVAL(rstPlan!PT_B)
            c = Check_JunSPLITVAL(rstPlan!PT_C)
            d = Check_JunSPLITVAL(rstPlan!PT_D)
            e = Check_JunSPLITVAL(rstPlan!PT_E)
            'MsgBox "A=" & a & ",B=" & b
            rstPlan.Close
            Set rstPlan = Nothing
            
        ElseIf Val(sp) > 0 Then
            rstPlan.Close
            Set rstPlan = Nothing
            '-----------Start to take junc info from SITE_SPLIT_PLAN table-------------
            Set rstPlan = New ADODB.Recordset
            strSQL = "Select * from " & gdbpath & "SITE_SPLIT_PLAN WHERE SITE_ID="
            strSQL = strSQL & Val(site_id) & "AND SPLIT_PLAN_NO="
            strSQL = strSQL & Val(sp)
            rstPlan.Open strSQL, _
                        conn, _
                        ADODB.adOpenDynamic, _
                        ADODB.adLockOptimistic
            If Not rstPlan.EOF Then
                rstPlan.MoveFirst
                'MsgBox "step 2"
                While Not rstPlan.EOF
                    If (Not IsNull(rstPlan!PHASE_ID)) And (Not IsNull(rstPlan!SPLIT_VAL)) Then
                        phaseid = rstPlan!PHASE_ID
                        'MsgBox "step 3"
                        Select Case phaseid
                            Case "A":
                                 'a = CStr(rstPlan!SPLIT_VAL) & "%"
                                 a = Check_JunSPLITVAL(rstPlan!SPLIT_VAL)
                            Case "B":
                                'b = CStr(rstPlan!SPLIT_VAL) & "%"
                                b = Check_JunSPLITVAL(rstPlan!SPLIT_VAL)
                            Case "C":
                                'c = CStr(rstPlan!SPLIT_VAL) & "%"
                                c = Check_JunSPLITVAL(rstPlan!SPLIT_VAL)
                            Case "D":
                                'd = CStr(rstPlan!SPLIT_VAL) & "%"
                                d = Check_JunSPLITVAL(rstPlan!SPLIT_VAL)
                            Case "E":
                                'e = CStr(rstPlan!SPLIT_VAL) & "%"
                                e = Check_JunSPLITVAL(rstPlan!SPLIT_VAL)
                        End Select
                     End If
                    rstPlan.MoveNext
                Wend
                'MsgBox "phase_id=" & phaseid & ", a=" & a
            End If
            rstPlan.Close
            Set rstPlan = Nothing
        End If
    Else
        'MsgBox "There is no this Jiuction's Info."
    End If
        
    conn.Close
    Set conn = Nothing
    'Set table Values
    If gfallback_flag Then
        m_plview.Row = 1: m_plview.Col = 0
        m_plview.text = site_id
        m_plview.Row = 1: m_plview.Col = 1
        m_plview.text = sp
        m_plview.Row = 1: m_plview.Col = 2
        m_plview.text = op
        m_plview.Row = 1: m_plview.Col = 3
        m_plview.text = spl
        m_plview.Row = 1: m_plview.Col = 4
        m_plview.text = opl
                
        m_plview.Row = 3: m_plview.Col = 0
        m_plview.text = a
        m_plview.Row = 3: m_plview.Col = 1
        m_plview.text = b
        m_plview.Row = 3: m_plview.Col = 2
        m_plview.text = c
        m_plview.Row = 3: m_plview.Col = 3
        m_plview.text = d
        m_plview.Row = 3: m_plview.Col = 4
        m_plview.text = e
        
    Else
        m_plview.Row = 1: m_plview.Col = 0
        m_plview.text = site_id
        m_plview.Row = 1: m_plview.Col = 1
        m_plview.text = cl
        m_plview.Row = 1: m_plview.Col = 2
        m_plview.text = sp
        m_plview.Row = 1: m_plview.Col = 3
        m_plview.text = lp
        m_plview.Row = 1: m_plview.Col = 4
        m_plview.text = op
        m_plview.Row = 1: m_plview.Col = 5
        m_plview.text = spl
        
        m_plview.Row = 3: m_plview.Col = 0
        m_plview.text = a
        m_plview.Row = 3: m_plview.Col = 1
        m_plview.text = b
        m_plview.Row = 3: m_plview.Col = 2
        m_plview.text = c
        m_plview.Row = 3: m_plview.Col = 3
        m_plview.text = d
        m_plview.Row = 3: m_plview.Col = 4
        m_plview.text = e
        m_plview.Row = 3: m_plview.Col = 5
        m_plview.text = opl
    End If
    
    m_plview.Refresh
    
    Exit Sub
ErrHandler:
    conn.Close
    Set conn = Nothing
    'MsgBox "Set_pview: " & Err.Description
    Resume Next
End Sub
Private Sub init_pview()
On Error Resume Next
  Dim myArray As Variant
  Dim myArray1 As Variant
  Dim icount As Integer
  'Dim itmX As ListItem
  
  myArray = Array("Site Id", "Cycle Time", "Split Plan", "Link Plan", "Offset Plan", "SPLock")
  myArray1 = Array("A", "B", "C", "D", "E", "OPLock")
  With m_plview
        .Cols = 6
        .Rows = 4
        .FixedRows = 0
        .FixedCols = 0
        .FocusRect = flexFocusNone
        '.SelectionMode = flexSelectionByRow
        '.GridLines=flexGridNone
        
    End With
    
    m_plview.Row = 0
    m_plview.RowHeight(0) = m_plview.Height / 4
     m_plview.RowHeight(1) = m_plview.Height / 4
    'MsgBox "Step2"
    For icount = 0 To 5
      m_plview.ColWidth(icount) = 800
      m_plview.ColAlignment(icount) = 4
      m_plview.Col = icount
      m_plview.CellBackColor = RGB(192, 192, 192)
      m_plview.text = myArray(icount)
    Next icount
           
    m_plview.Row = 2
    m_plview.RowHeight(2) = m_plview.Height / 4
    m_plview.RowHeight(3) = m_plview.Height - m_plview.RowHeight(2) - m_plview.RowHeight(1) - m_plview.RowHeight(0)
    For icount = 0 To 5
      'm_plview.ColWidth(icount) = 800
      m_plview.ColAlignment(icount) = 4
      m_plview.Col = icount
      m_plview.text = myArray1(icount)
      m_plview.CellBackColor = RGB(192, 192, 192)
    Next icount
       
    m_plview.ColWidth(1) = m_plview.ColWidth(1) + 100
    m_plview.ColWidth(4) = m_plview.ColWidth(4) + 130
    
    m_plview.Refresh

End Sub
Private Sub init_pview_fallback()
On Error Resume Next
     Dim myArray As Variant
     Dim myArray1 As Variant
     Dim icount As Integer
    
     myArray = Array("Site Id", "Split Plan", "Offset Plan", "SPLock", "OPLock")
     myArray1 = Array("A", "B", "C", "D", "E")
     With m_plview
           .Cols = 5
           .Rows = 4
           .FixedRows = 0
           .FixedCols = 0
           .FocusRect = flexFocusNone
     End With
    
     m_plview.Width = m_plview.Width - 900
     m_jPicture.Width = m_plview.Width
    
     m_plview.Row = 0
     m_plview.RowHeight(0) = m_plview.Height / 4
     m_plview.RowHeight(1) = m_plview.Height / 4
     
    'MsgBox "Step2"
     For icount = 0 To 4
        m_plview.ColWidth(icount) = 800
        m_plview.ColAlignment(icount) = 4
        m_plview.Col = icount
        m_plview.CellBackColor = RGB(192, 192, 192)
        m_plview.text = myArray(icount)
     Next icount
           
     m_plview.Row = 2
     m_plview.RowHeight(2) = m_plview.Height / 4
     m_plview.RowHeight(3) = m_plview.Height - m_plview.RowHeight(2) - m_plview.RowHeight(1) - m_plview.RowHeight(0)
     For icount = 0 To 4
        'm_plview.ColWidth(icount) = 800
        m_plview.ColAlignment(icount) = 4
        m_plview.Col = icount
        m_plview.text = myArray1(icount)
        m_plview.CellBackColor = RGB(192, 192, 192)
     Next icount
       
     m_plview.ColWidth(1) = m_plview.ColWidth(1) + 130      '100
     
     m_plview.Refresh

End Sub
Private Sub ShowTtdText(text0 As String, text1 As String, text2 As String, text3 As String, text4 As String, text5 As String, text6 As String, text7 As String, _
    text10 As String, text11 As String, text12 As String, text13 As String, text14 As String, text15 As String, text16 As String, text17 As String, text18 As String, flash_flag As Boolean)
On Error Resume Next
  Dim txt0 As String, txt1 As String, txt2 As String, txt3 As String, txt4 As String
  txt0 = "    " & text0
  txt1 = " " & text1 & Space(15 - Len(text1))
  txt2 = " " & text2 & Space(15 - Len(text2)) & vbNewLine & " " & text3 & Space(15 - Len(text3))
  txt3 = " " & text4 & Space(13 - Len(text4)) & Space(2 - Len(text10)) & text10 & vbNewLine & " " & text5 & Space(13 - Len(text5)) & Space(2 - Len(text11)) & text11 & _
         vbNewLine & " " & text6 & Space(13 - Len(text6)) & Space(2 - Len(text12)) & text12
  txt4 = " " & text13 & Space(13 - Len(text13)) & Space(2 - Len(text16)) & text16 & vbNewLine & " " & text14 & Space(13 - Len(text14)) & Space(2 - Len(text17)) & text17 & _
         vbNewLine & " " & text15 & Space(13 - Len(text15)) & Space(2 - Len(text18)) & text18
  
  Dim ttddir As String, str1 As String, str2 As String
  Dim strIndex As Integer
  strIndex = InStr(text7, "/")
  If strIndex > 0 Then
     str1 = Left(text7, strIndex - 2)
     str2 = Mid(text7, strIndex + 2)
     ttddir = Left(str1, 15) & vbNewLine & "    "
     ttddir = ttddir & Left(str2, 15) & vbNewLine & "    "
   ElseIf Len(text7) > 15 Then
     str1 = Left(text7, (Len(text7) / 2))
     str2 = Mid(text7, (Len(text7) / 2))
     ttddir = ttddir & str1 & vbNewLine & "    "
     ttddir = ttddir & str2 & vbNewLine & "    "
   Else
     ttddir = ttddir & text7 & vbNewLine & "    "
     'ttddir = ttddir & Space(15) & vbNewLine
   End If
   
  stext0 = txt0 & vbNewLine & "    " & ttddir
  stext1 = txt1
  stext2 = txt2
  stext3 = txt3
  stext4 = txt4
  
  m_tPicture.FontSize = 6.5
  
  m_tPicture1.FontSize = 6.5
  m_tPicture1.BackColor = RGB(38, 63, 200)
  m_tPicture1.Width = m_tPicture.Width
  If flash_flag Then
    m_tPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\flashing.bmp")
  Else
     m_tPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\noflashing.bmp")
  End If
  
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
    
  Dim iret As Long
  iret = SetParent(m_tPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_tPicture1.hwnd, m_pApp.hwnd)
  
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_tPicture.Height + m_tPicture1.Height + 800) Then
     m_tPicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_tPicture1.Height + 50) - 280 - 100
     m_tPicture.Top = m_tPicture1.Top - m_tPicture.Height
  Else
    m_tPicture.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
    m_tPicture1.Top = m_tPicture.Top + m_tPicture.Height
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_tPicture.Width Then
        m_tPicture.Left = pT.X * Screen.TwipsPerPixelX - m_tPicture.Width - 50
        m_tPicture1.Left = m_tPicture.Left
    Else
        m_tPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_tPicture1.Left = m_tPicture.Left
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_tPicture.Width Then
        m_tPicture.Left = pT.X * Screen.TwipsPerPixelX - m_tPicture.Width - 50
        m_tPicture1.Left = m_tPicture.Left
    Else
        m_tPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_tPicture1.Left = m_tPicture.Left
    End If
  End If
  Ttdmsgfrm.render_ttdtext stext0, stext1, stext2, stext3, stext4
  m_tPicture.Visible = True
  m_tPicture1.Visible = True
  m_dispTimer.Interval = 500
End Sub

'*** for EA, PGS, MCE Full graphic message rendering in frm
Private Sub ShowFullGraphicVMSMsg(strVMSType As String, strEqtID As String, Optional strFileExt As String = ".bmp")
    On Error GoTo ErrHandler
    Dim strFilePath As String
    'strFilePath = gresfilesDir & "AVMS\" & strEqtID & ".bmp"
    strFilePath = gresfilesDir & "AVMS\" & strEqtID & strFileExt 'file ext (for new EMAS, EA and PGS VMS, it will be .emf)

    If FileExist(strFilePath) = False Then
        strFilePath = gresfilesDir & "AVMS\empty.bmp"
    End If
    
    Dim pT As POINTAPI, lresult As Long
    lresult = GetCursorPos(pT)
    pT = CheckCurPos(pT)
    Dim iret As Long
    
    If strVMSType = "RVMS" Or strVMSType = "VMS1" Then
        m_FullGraphicVMSPicBx.Top = 0
        m_FullGraphicVMSPicBx.Height = 2895
        m_FullGraphicVMSPicBx.Width = 1935
    ElseIf strVMSType = "CVMS" Or strVMSType = "VMS2" Then    'CVMS or VMS2
        m_FullGraphicVMSPicBx.Top = 0
        m_FullGraphicVMSPicBx.Height = 1935
        m_FullGraphicVMSPicBx.Width = 2945
    ElseIf strVMSType = "AVMM" Then
        m_FullGraphicVMSPicBx.Top = 0
        m_FullGraphicVMSPicBx.Height = 850
        m_FullGraphicVMSPicBx.Width = 2940
    ElseIf strVMSType = "MVMS" Then
        m_FullGraphicVMSPicBx.Top = 0
        m_FullGraphicVMSPicBx.Height = 910
        m_FullGraphicVMSPicBx.Width = 3840
    ElseIf strVMSType = "EVMM" Or strVMSType = "TIDM" Then
        m_FullGraphicVMSPicBx.Top = 0
        m_FullGraphicVMSPicBx.Height = 1750
        m_FullGraphicVMSPicBx.Width = 2940
    ElseIf strVMSType = "TIP" Or strVMSType = "TEP" Or strVMSType = "TTP" Or strVMSType = "TSP" Or strVMSType = "TIC" Then
        m_FullGraphicVMSPicBx.Top = 0
        m_FullGraphicVMSPicBx.Height = 850
        m_FullGraphicVMSPicBx.Width = 2940
    End If
    
    m_FullGraphicVMSPicBx.Picture = LoadPicture(strFilePath)
    m_FullGraphicVMSPicBx.FontSize = 6
    m_FullGraphicVMSIDPicBx.FontSize = 6
    m_FullGraphicVMSIDPicBx.BackColor = RGB(38, 63, 200)
    m_FullGraphicVMSIDPicBx.Width = m_FullGraphicVMSPicBx.Width
      
    iret = SetParent(m_FullGraphicVMSPicBx.hwnd, m_pApp.hwnd)
    iret = SetParent(m_FullGraphicVMSIDPicBx.hwnd, m_pApp.hwnd)
    
    If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_FullGraphicVMSPicBx.Height + m_FullGraphicVMSIDPicBx.Height + 800) Then
       m_FullGraphicVMSIDPicBx.Top = pT.Y * Screen.TwipsPerPixelY - (m_FullGraphicVMSIDPicBx.Height + 50) - 280 - 100
       m_FullGraphicVMSPicBx.Top = m_FullGraphicVMSIDPicBx.Top - m_FullGraphicVMSPicBx.Height
    Else
        m_FullGraphicVMSPicBx.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
        m_FullGraphicVMSIDPicBx.Top = m_FullGraphicVMSPicBx.Top + m_FullGraphicVMSPicBx.Height
    End If
    If Screen.Width < 30720 Then
      If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_FullGraphicVMSPicBx.Width Then
          m_FullGraphicVMSPicBx.Left = pT.X * Screen.TwipsPerPixelX - m_FullGraphicVMSPicBx.Width - 50
          m_FullGraphicVMSIDPicBx.Left = m_FullGraphicVMSPicBx.Left
      Else
          m_FullGraphicVMSPicBx.Left = pT.X * Screen.TwipsPerPixelX + 50
          m_FullGraphicVMSIDPicBx.Left = m_FullGraphicVMSPicBx.Left
      End If
    Else
      If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_FullGraphicVMSPicBx.Width Then
          m_FullGraphicVMSPicBx.Left = pT.X * Screen.TwipsPerPixelX - m_FullGraphicVMSPicBx.Width - 50
          m_FullGraphicVMSIDPicBx.Left = m_FullGraphicVMSPicBx.Left
      Else
          m_FullGraphicVMSPicBx.Left = pT.X * Screen.TwipsPerPixelX + 50
          m_FullGraphicVMSIDPicBx.Left = m_FullGraphicVMSPicBx.Left
      End If
    End If
    frmFullGraphicVMS.RenderVMSMsg strEqtID
    m_FullGraphicVMSPicBx.Visible = True
    m_FullGraphicVMSIDPicBx.Visible = True
  
    m_dispTimer.Interval = 500
Exit Sub
ErrHandler:
    MsgBox "ShowFullGraphicVMSMsg " & Err.Description & ",  " & strFilePath
'    MsgBox "VMS Message not available."
End Sub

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

Private Sub ShowTidText(text0 As String, text1 As String, text2 As String, text3 As String, text4 As String, text5 As String, flash_flag As Boolean)
On Error Resume Next
  Dim txt0 As String, txt1 As String, txt2 As String
  txt0 = "    " & text0 & " "
  txt1 = "         " & text1 & Space(18 - Len(text1)) & vbNewLine & "         " & text3 & Space(18 - Len(text3))
  txt2 = "         " & text2 & Space(18 - Len(text2)) & vbNewLine & "         " & text4 & Space(18 - Len(text4))
        
  stext0 = txt0
  stext1 = txt1
  stext2 = txt2
  m_iPicture.FontSize = 6.5
  'MsgBox "text5=" & text5
  Dim exp_conn As ADODB.Connection
  Set exp_conn = OpenDBOConn
  If exp_conn Is Nothing Then
    'MsgBox "Can't open DB"
    Call gLogMsgHandler("Can't open DB for accessing table DBO.PIC_CODE")
    Exit Sub
  End If
  Dim filedir As String
  filedir = gresfilesDir & "graphic_code\" & Trim(Find_PicCodeFile(exp_conn, text5))
  'MsgBox "filedir=" & filedir
  m_iPicture.Picture = Nothing
  If Not IsNull(filedir) Or filedir <> "" Then m_iPicture.Picture = LoadPicture(filedir)
  
  m_iPicture1.BackColor = RGB(38, 63, 200)
  m_iPicture1.Width = m_iPicture.Width
  If flash_flag Then
    m_iPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\flashing.bmp")
  Else
     m_iPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\noflashing.bmp")
  End If
  
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  Dim iret As Long
  iret = SetParent(m_iPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_iPicture1.hwnd, m_pApp.hwnd)
   
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_iPicture.Height + m_iPicture1.Height + 800) Then
     m_iPicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_iPicture1.Height + 50) - 280 - 100
      m_iPicture.Top = m_iPicture1.Top - m_iPicture.Height
  Else
    m_iPicture.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
    m_iPicture1.Top = m_iPicture.Top + m_iPicture.Height
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_iPicture.Width Then
        m_iPicture.Left = pT.X * Screen.TwipsPerPixelX - m_iPicture.Width - 50
        m_iPicture1.Left = m_iPicture.Left
    Else
        m_iPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_iPicture1.Left = m_iPicture.Left
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_iPicture.Width Then
        m_iPicture.Left = pT.X * Screen.TwipsPerPixelX - m_iPicture.Width - 50
        m_iPicture1.Left = m_iPicture.Left
    Else
        m_iPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_iPicture1.Left = m_iPicture.Left
    End If
  End If
  'MsgBox "x=" & pT.x & "y=" & pT.y
  Tidmsgfrm.render_tidtext stext0, stext1, stext2
  m_dispTimer.Interval = 500
  m_iPicture.Visible = True
  m_iPicture1.Visible = True
End Sub
Private Sub ShowTsdText(text0 As String, text1 As String, flash_flag As Boolean)
On Error Resume Next
  Dim exp_conn As ADODB.Connection
  Set exp_conn = OpenDBOConn
  If exp_conn Is Nothing Then
    'MsgBox "Can't open DB"
    Call gLogMsgHandler("Can't open DB for accessing table DBO.PIC_CODE")
    Exit Sub
  End If
  Dim filedir As String
  filedir = gresfilesDir & "graphic_code\" & Trim(Find_PicCodeFile(exp_conn, text1))
  'MsgBox "filedir=" & filedir
  m_sPicture.Picture = Nothing
  If Not IsNull(filedir) Or filedir <> "" Then m_sPicture.Picture = LoadPicture(filedir)
  
  Dim txt0 As String
  txt0 = "    " & text0 & " "
  stext0 = txt0
  m_sPicture1.FontSize = 6.5
  m_sPicture1.BackColor = RGB(38, 63, 200)
  m_sPicture1.Width = m_sPicture1.TextWidth(stext0)
  m_sPicture1.Height = m_sPicture1.TextHeight(stext0)
  If flash_flag Then
    m_sPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\flashing.bmp")
  Else
     m_sPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\noflashing.bmp")
  End If
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  Tsdmsgfrm.Visible = False
  
  Dim iret As Long
  iret = SetParent(m_sPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_sPicture1.hwnd, m_pApp.hwnd)
  
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_sPicture.Height + m_sPicture1.Height + 800) Then
     m_sPicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_sPicture1.Height + 50) - 280 - 100
     m_sPicture.Top = m_sPicture1.Top - m_sPicture.Height
     'MsgBox "out"
  Else
    m_sPicture.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
    m_sPicture1.Top = m_sPicture.Top + m_sPicture.Height
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_sPicture1.Width Then
        m_sPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_sPicture1.Width - 50
        m_sPicture.Left = m_sPicture1.Left '+ 960
        m_sPicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_sPicture1.Height + 50) - 280 - 100
        m_sPicture.Top = m_sPicture1.Top - m_sPicture.Height
    Else
        m_sPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_sPicture.Left = m_sPicture1.Left '+ 960
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_sPicture1.Width Then
        m_sPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_sPicture1.Width - 50
        m_sPicture.Left = m_sPicture1.Left '+ 960
        m_sPicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_sPicture1.Height + 50) - 280 - 100
        m_sPicture.Top = m_sPicture1.Top - m_sPicture.Height
    Else
        m_sPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_sPicture.Left = m_sPicture1.Left '+ 960
    End If
  End If
  
  m_sPicture.Visible = True
  m_sPicture1.Visible = True
  Tsdmsgfrm.render_tsdtext stext0
  m_dispTimer.Interval = 500
End Sub
Private Sub ShowTedText(text0 As String, text1 As String, text2 As String, text3 As String, text4 As String, text10 As String, text13 As String, flash_flag As Boolean)
On Error Resume Next
     
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  Dim txt0 As String, txt1 As String, txt2 As String
  txt0 = "    " & text0 & " "
  txt1 = " " & text1 & Space(6 - Len(text1)) & vbNewLine & " " & text2 & Space(6 - Len(text2)) & vbNewLine & " " & text3 & Space(6 - Len(text3))
  txt2 = " " & text4 & Space(6 - Len(text4)) & vbNewLine & " " & text10 & Space(6 - Len(text10)) & vbNewLine & " " & text13 & Space(6 - Len(text13))
        
  stext0 = txt0
  stext1 = txt1
  stext2 = txt2
  m_ePicture.FontSize = 6.5
  m_ePicture1.FontSize = 6.5
  m_ePicture1.BackColor = RGB(38, 63, 200)
  m_ePicture1.Width = m_ePicture1.TextWidth(stext0)
  m_ePicture1.Height = m_ePicture1.TextHeight(stext0)
  'If flash_flag Then                                       'No flash_mode for TED
  '  m_ePicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\flashing.bmp")
  'Else
     m_ePicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\noflashing.bmp")
  'End If
  
  m_ePicture.Height = m_ePicture.TextHeight(stext1) + m_ePicture.TextHeight("............") + m_ePicture.TextHeight(stext2)
  'MsgBox text0
  Dim iret As Long
  iret = SetParent(m_ePicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_ePicture1.hwnd, m_pApp.hwnd)
  
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_ePicture.Height + m_ePicture1.Height + 800) Then
     m_ePicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_ePicture1.Height + 50) - 280 - 100
     m_ePicture.Top = m_ePicture1.Top - m_ePicture.Height
     'MsgBox "out"
  Else
    m_ePicture.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
    m_ePicture1.Top = m_ePicture.Top + m_ePicture.Height
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ePicture1.Width Then
        m_ePicture1.Left = pT.X * Screen.TwipsPerPixelX - m_ePicture1.Width - 50
        m_ePicture.Left = m_ePicture1.Left '+ 960
        m_ePicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_ePicture1.Height + 50) - 280 - 100
        m_ePicture.Top = m_ePicture1.Top - m_ePicture.Height
    Else
        m_ePicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_ePicture.Left = m_ePicture1.Left
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ePicture1.Width Then
        m_ePicture1.Left = pT.X * Screen.TwipsPerPixelX - m_ePicture1.Width - 50
        m_ePicture.Left = m_ePicture1.Left '+ 960
        m_ePicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_ePicture1.Height + 50) - 280 - 100
        m_ePicture.Top = m_ePicture1.Top - m_ePicture.Height
    Else
        m_ePicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_ePicture.Left = m_ePicture1.Left
    End If
  End If
  Tedmsgfrm.render_tedtext stext0, stext1, stext2
  m_ePicture.Visible = True
  m_ePicture1.Visible = True
  m_dispTimer.Interval = 500
End Sub
Private Sub ShowTmdText(text0 As String, text1 As String, text2 As String, text3 As String, text4 As String, text5 As String, flash_flag As Boolean)
On Error Resume Next
  Dim txt0 As String, txt1 As String, txt2 As String
  txt0 = "    " & text0 & " "
  txt1 = "         " & text1 & Space(18 - Len(text1)) & vbNewLine & "         " & text3 & Space(18 - Len(text3))
  txt2 = "         " & text2 & Space(18 - Len(text2)) & vbNewLine & "         " & text4 & Space(18 - Len(text4))
        
  stext0 = txt0
  stext1 = txt1
  stext2 = txt2
  m_mPicture.FontSize = 6.5
  Dim exp_conn As ADODB.Connection
  Set exp_conn = OpenDBOConn
  If exp_conn Is Nothing Then
    'MsgBox "Can't open DB"
    Call gLogMsgHandler("Can't open DB for accessing table DBO.PIC_CODE")
    Exit Sub
  End If
  Dim filedir As String
  filedir = gresfilesDir & "graphic_code\" & Trim(Find_PicCodeFile(exp_conn, text5))
  'MsgBox "filedir=" & filedir
  m_mPicture.Picture = Nothing
  If Not IsNull(filedir) Or filedir <> "" Then m_mPicture.Picture = LoadPicture(filedir)
  
  m_mPicture1.FontSize = 6.5
  m_mPicture1.BackColor = RGB(38, 63, 200)
  m_mPicture1.Width = m_mPicture.Width
  If flash_flag Then
    m_mPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\flashing.bmp")
  Else
     m_mPicture1.Picture = LoadPicture(gresfilesDir & "devices_icon\noflashing.bmp")
  End If
  'm_mPicture.Height = m_mPicture.TextHeight(stext1) + m_mPicture.TextHeight(stext2)
  'm_mPicture.Width = m_mPicture.TextWidth(stext1)
  
    
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  Dim iret As Long
  iret = SetParent(m_mPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture1.hwnd, m_pApp.hwnd)
  
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_mPicture.Height + m_mPicture1.Height + 800) Then
     m_mPicture1.Top = pT.Y * Screen.TwipsPerPixelY - (m_mPicture1.Height + 50) - 280 - 100
     m_mPicture.Top = m_mPicture1.Top - m_mPicture.Height
  Else
    m_mPicture.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
    m_mPicture1.Top = m_mPicture.Top + m_mPicture.Height
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_mPicture.Width Then
        m_mPicture.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture.Width - 50
        m_mPicture1.Left = m_mPicture.Left
    Else
        m_mPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_mPicture1.Left = m_mPicture.Left
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_mPicture.Width Then
        m_mPicture.Left = pT.X * Screen.TwipsPerPixelX - m_mPicture.Width - 50
        m_mPicture1.Left = m_mPicture.Left
    Else
        m_mPicture.Left = pT.X * Screen.TwipsPerPixelX + 50
        m_mPicture1.Left = m_mPicture.Left
    End If
  End If
  'MsgBox "x=" & pT.x & "y=" & pT.y
  Tmdmsgfrm.render_tmdtext stext0, stext1, stext2
  m_dispTimer.Interval = 500
  m_mPicture.Visible = True
  m_mPicture1.Visible = True
End Sub
Private Sub ShowPtzText(text0 As String)
On Error Resume Next
  m_ptzLabel.FontSize = 6.5
  m_ptzLabel.Caption = UCase(text0)
  m_ptzView.Width = m_ptzLabel.Width + 100
  m_ptzView.Height = 300
  'frmptz.Width = m_ptzView.Width
  Dim pT As POINTAPI, lresult As Long, udtRect As RECT
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  'MsgBox "pT.y=" & pT.y
  'MsgBox "Screen.Height=" & Screen.Height
  'lresult = GetClientRect(m_pApp.hwnd, udtRect)
  'If lresult = 0 Then Exit Sub
  'Dim lWidth As Long, lHeight As Long
  'lWidth = udtRect.Right - udtRect.Left
  'lHeight = udtRect.Bottom - udtRect.Top

  'MsgBox "Check Range:"
  'If (Screen.Height - (pT.y * Screen.TwipsPerPixelY + 50)) < frmptz.Height Then
  '  frmptz.Top = pT.y * Screen.TwipsPerPixelY - frmptz.Height - 50
  'Else
  '  frmptz.Top = pT.y * Screen.TwipsPerPixelY + 50
  'End If
  'If (Screen.Width - (pT.x * Screen.TwipsPerPixelX + 50)) < frmptz.Width Then
  '  frmptz.Left = pT.x * Screen.TwipsPerPixelX - frmptz.Width - 50
  'Else
  '  frmptz.Left = pT.x * Screen.TwipsPerPixelX + 50
  'End If
  'frmptz.Show
  'frmptz.Visible = True
  Dim iret As Long
  iret = SetParent(m_ptzView.hwnd, m_pApp.hwnd)
    
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_ptzView.Height + 800) Then
   'If (udtRect.Bottom * Screen.TwipsPerPixelY - (pT.y * Screen.TwipsPerPixelY + 50)) < m_ptzView.Height Then
  'If (Screen.Height - (pT.y * Screen.TwipsPerPixelY + 50)) < m_ptzView.Height Then
     m_ptzView.Top = pT.Y * Screen.TwipsPerPixelY - (m_ptzView.Height + 50) - 280 - 100
     'MsgBox "out"
  Else
    m_ptzView.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
     'm_ptzView.Top = pT.y * Screen.TwipsPerPixelY - (m_ptzView.Height + 50) - 280
  End If
  'If (udtRect.Right * Screen.TwipsPerPixelY - (pT.x * Screen.TwipsPerPixelX + 50)) < m_ptzView.Width Then
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ptzView.Width Then
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX - m_ptzView.Width - 50
    Else
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ptzView.Width Then
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX - m_ptzView.Width - 50
    Else
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  End If
   
  'frmptz.Show
  'If m_pApp.hwnd <> 0 Then
  '  SetWindowPos frmptz.hwnd, _
  '     HWND_TOPMOST, 0, 0, 0, 0, FLAGS
  '  iret = PutFocus(m_pApp.hwnd)
  'Else
  ' 'MsgBox "This Application is not running."
  'End If
  
  'frmptz.Visible = True
  m_ptzView.Visible = True
  'm_dispTimer.Enabled = True
  m_dispTimer.Interval = 500
End Sub
Private Sub ShowNESNLTSText_FCT(text0 As String)
On Error Resume Next
  m_ptzLabel.FontSize = 6.5
  m_ptzLabel.Caption = UCase(text0)
  m_ptzView.Width = m_ptzLabel.Width + 100
  m_ptzView.Height = 300
 
  Dim pT As POINTAPI, lresult As Long, udtRect As RECT
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  Dim iret As Long
  iret = SetParent(m_ptzView.hwnd, m_pApp.hwnd)
    
  If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_ptzView.Height + 800) Then
      m_ptzView.Top = pT.Y * Screen.TwipsPerPixelY - (m_ptzView.Height + 50) - 280 - 100
     'MsgBox "out"
  Else
    m_ptzView.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ptzView.Width Then
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX - m_ptzView.Width - 50
    Else
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ptzView.Width Then
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX - m_ptzView.Width - 50
    Else
        m_ptzView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  End If
   
  m_ptzView.Visible = True
  m_dispTimer.Interval = 500
End Sub
Private Sub ShowIRText(text0 As String)
On Error Resume Next
    m_irLabel.FontSize = 6.5
    m_irLabel.Caption = UCase(text0)
    m_irLabel.Left = 50
     m_irLabel.Top = 50
    m_irView.Width = m_irLabel.Width + 100
    m_irView.Height = 240
    'frmdec.Width = m_irView.Width
    Dim pT As POINTAPI, lresult As Long
    lresult = GetCursorPos(pT)
    pT = CheckCurPos(pT)
    
    Dim iret As Long
    iret = SetParent(m_irView.hwnd, m_pApp.hwnd)
      
     If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_irView.Height + 800) Then
       m_irView.Top = pT.Y * Screen.TwipsPerPixelY - (m_irView.Height + 50) - 280 - 100
       'MsgBox "out"
    Else
      m_irView.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
    End If
    If Screen.Width < 30720 Then
      If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_irView.Width Then
          m_irView.Left = pT.X * Screen.TwipsPerPixelX - m_irView.Width - 50
      Else
          m_irView.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_irView.Width Then
          m_irView.Left = pT.X * Screen.TwipsPerPixelX - m_irView.Width - 50
      Else
          m_irView.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    
    m_irView.Visible = True
    m_dispTimer.Interval = 500
End Sub
Private Sub ShowDecText(text0 As String)
On Error Resume Next
  m_decLabel.FontSize = 6.5
  m_decLabel.Caption = UCase(text0)
  m_decView.Width = m_decLabel.Width + 100
  m_decView.Height = 300
  'frmdec.Width = m_decView.Width
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  'MsgBox "Check Range:"
  'If (Screen.Height - (pT.y * Screen.TwipsPerPixelY + 50)) < frmdec.Height Then
    'MsgBox "Top not enough"
  '  frmdec.Top = pT.y * Screen.TwipsPerPixelY - frmdec.Height - 50
  'Else
  '  frmdec.Top = pT.y * Screen.TwipsPerPixelY + 50
  'End If
  'If (Screen.Width - (pT.x * Screen.TwipsPerPixelX + 50)) < frmdec.Width Then
    'MsgBox "Right not enough"
  '  frmdec.Left = pT.x * Screen.TwipsPerPixelX - frmdec.Width - 50
  'Else
  '  frmdec.Left = pT.x * Screen.TwipsPerPixelX + 50
  'End If
  'frmdec.Show
  'frmdec.Visible = True
  Dim iret As Long
  iret = SetParent(m_decView.hwnd, m_pApp.hwnd)
    
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_decView.Height + 800) Then
     m_decView.Top = pT.Y * Screen.TwipsPerPixelY - (m_decView.Height + 50) - 280 - 100
     'MsgBox "out"
  Else
    m_decView.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_decView.Width Then
        m_decView.Left = pT.X * Screen.TwipsPerPixelX - m_decView.Width - 50
    Else
        m_decView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_decView.Width Then
        m_decView.Left = pT.X * Screen.TwipsPerPixelX - m_decView.Width - 50
    Else
        m_decView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  End If
  
  m_decView.Visible = True
  m_dispTimer.Interval = 500
End Sub
Private Sub ShowSosText(text0 As String)
On Error Resume Next
  m_sosLabel.FontSize = 6.5
  m_sosLabel.Caption = UCase(text0)
  m_sosView.Width = m_sosLabel.Width + 100
  m_sosView.Height = 300
  'frmsos.Width = m_sosView.Width
  Dim pT As POINTAPI, lresult As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  'MsgBox "Check Range:"
  'If (Screen.Height - (pT.y * Screen.TwipsPerPixelY + 50)) < frmsos.Height Then
    'MsgBox "Top not enough"
  '  frmsos.Top = pT.y * Screen.TwipsPerPixelY - frmsos.Height - 50
  'Else
  '  frmsos.Top = pT.y * Screen.TwipsPerPixelY + 50
  'End If
  'If (Screen.Width - (pT.x * Screen.TwipsPerPixelX + 50)) < frmsos.Width Then
    'MsgBox "Right not enough"
  '  frmsos.Left = pT.x * Screen.TwipsPerPixelX - frmsos.Width - 50
  'Else
  '  frmsos.Left = pT.x * Screen.TwipsPerPixelX + 50
  'End If
  'frmsos.Show
  'frmsos.Visible = True
  Dim iret As Long
  iret = SetParent(m_sosView.hwnd, m_pApp.hwnd)
    
   If Screen.Height < (pT.Y * Screen.TwipsPerPixelY + m_sosView.Height + 800) Then
     m_sosView.Top = pT.Y * Screen.TwipsPerPixelY - (m_sosView.Height + 50) - 280 - 100
     'MsgBox "out"
  Else
    m_sosView.Top = pT.Y * Screen.TwipsPerPixelY + 50 - 280
  End If
  If Screen.Width < 30720 Then
    If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_sosView.Width Then
        m_sosView.Left = pT.X * Screen.TwipsPerPixelX - m_sosView.Width - 50
    Else
        m_sosView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  Else
    If (Screen.Width / 2 - (pT.X * Screen.TwipsPerPixelX + 50)) < m_sosView.Width Then
        m_sosView.Left = pT.X * Screen.TwipsPerPixelX - m_sosView.Width - 50
    Else
        m_sosView.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
  End If
  
  m_sosView.Visible = True
  m_dispTimer.Interval = 500
End Sub
Private Sub PopUp_JunMenu(m_pApp As IApplication)
On Error GoTo ErrorHandler
    Dim pSubMenu As ICommandBar
    Dim pContextMenu As ICommandBar
    Dim pcmdItem As ICommandItem, pcmdItem1 As ICommandItem, pcmdItem2 As ICommandItem
    Dim pcmdItem3 As ICommandItem
    Set pContextMenu = m_pApp.Document.CommandBars.Create("MyContextMenu", _
                     esriCmdBarTypeShortcutMenu)
    Set pcmdItem1 = pContextMenu.CreateMacroItem("View Junction Layout", 6, "Normal.ThisDocument.Vjunction")
    'MsgBox "create menu 1"
    pcmdItem1.FaceID = LoadPicture(gresfilesDir & "junctions\viewjunc.bmp")
    'MsgBox "load icon for menu 1"
    'Set pcmdItem2 = pContextMenu.CreateMacroItem("View GLIDE System", 7, "Normal.ThisDocument.Vsm")
    'pcmdItem2.FaceID = LoadPicture(gresfilesDir & "junctions\vsm.bmp")
           
    Set pcmdItem3 = pContextMenu.CreateMacroItem("Cancel", 8, "Normal.ThisDocument.Cancel")
    pcmdItem3.FaceID = LoadPicture(gresfilesDir & "ir_types\Delete.bmp")
            
    pContextMenu.Popup
            
    Exit Sub
            
ErrorHandler:
  'MsgBox "Monitor_PopUp_JunMenu: " & Err.Description
  Resume Next
End Sub

Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  Set m_pBitmap = LoadResPicture("Monitor", vbResBitmap)
  ICommand_Bitmap = m_pBitmap
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "Monitor"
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
  ICommand_Message = "Monitor and Control Equipments for Expressways"
End Property

Private Property Get ICommand_Name() As String
  ICommand_Name = "Itransport_Iwgis.Monitor"
End Property

Private Sub ICommand_OnClick()
On Error GoTo ErrorHandler
   Dim iret As Long

  'blankfrm.Show for MouseOver timer
  Set m_pTimer = blankfrm.MoveTimer
  Set m_dispTimer = blankfrm.DispTimer
  'blankfrm.Visible = False
  
  'Dim mcop As Communication
  'Set mcop = New Communication
  'mcop.SetParentHWnd m_pApp.hwnd
  'mcop.load_Aircharts
  
  'Initialize for junctions layer
  frmjplan.Visible = False
  'frmjplan.Show
  'Set m_pTimer = frmjplan.tmrToolTip
  'Set m_pPicture = frmjplan.picToolTip
  Set m_plview = frmjplan.MSFlexGrid1
  Set m_jPicture = frmjplan.Picture1
  'Set m_pLabel = frmjplan.lblToolTip
  frmjplan.Visible = False
  m_plview.Visible = True
  m_jPicture.Visible = False
  'iret = SetParent(m_plview.hwnd, m_pApp.hwnd)
  iret = SetParent(m_jPicture.hwnd, m_pApp.hwnd)
  
  If gfallback_flag Then
        Call init_pview_fallback
  Else
        Call init_pview
  End If
  
  'm_pPicture.Visible = False
  'm_pPicture.BackColor = vbInfoBackground
  'm_pLabel.ForeColor = vbInfoText
  'm_pLabel.AutoSize = True
  'm_pLabel.BackStyle = 0 ' transparent
  
  'Initialize for TTD display
  Ttdmsgfrm.Visible = False
  Set m_tPicture = Ttdmsgfrm.ttdPicture
  Set m_tPicture1 = Ttdmsgfrm.ttdPicture1
  m_tPicture.Visible = False
  m_tPicture.AutoRedraw = True
  m_tPicture1.Visible = False
  m_tPicture1.AutoRedraw = True
  iret = SetParent(m_tPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_tPicture1.hwnd, m_pApp.hwnd)
  
  'Initialize for TID display
  Tidmsgfrm.Visible = False
  'Tidmsgfrm.Show
  Set m_iPicture = Tidmsgfrm.tidPicture
  Set m_iPicture1 = Tidmsgfrm.tidPicture1
  m_iPicture.Visible = False
  m_iPicture.AutoRedraw = True
  m_iPicture1.Visible = False
  m_iPicture1.AutoRedraw = True
  iret = SetParent(m_iPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_iPicture1.hwnd, m_pApp.hwnd)
  
  '**** osh
  'Initialize for EA/PGS, MCE full graphic VMS display
  Set m_FullGraphicVMSPicBx = frmFullGraphicVMS.PicVMSMsg
  Set m_FullGraphicVMSIDPicBx = frmFullGraphicVMS.PicVMSID
  m_FullGraphicVMSPicBx.Visible = False
  m_FullGraphicVMSPicBx.AutoRedraw = True
  m_FullGraphicVMSIDPicBx.Visible = False
  m_FullGraphicVMSIDPicBx.AutoRedraw = True
  iret = SetParent(m_FullGraphicVMSPicBx.hwnd, m_pApp.hwnd)
  iret = SetParent(m_FullGraphicVMSIDPicBx.hwnd, m_pApp.hwnd)
  '****
  
  'Initialize for TED display
  Tedmsgfrm.Visible = False
  Set m_ePicture = Tedmsgfrm.tedPicture
  m_ePicture.AutoRedraw = True
  Set m_ePicture1 = Tedmsgfrm.tedPicture1
  m_ePicture1.AutoRedraw = True
  Tedmsgfrm.Visible = False
  m_ePicture.Visible = False
  m_ePicture1.Visible = False
  iret = SetParent(m_ePicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_ePicture1.hwnd, m_pApp.hwnd)
  
  'Initialize for TMD display
  Tmdmsgfrm.Visible = False
  Set m_mPicture = Tmdmsgfrm.tmdPicture
  m_mPicture.AutoRedraw = True
  Set m_mPicture1 = Tmdmsgfrm.tmdPicture1
  m_mPicture1.AutoRedraw = True
  m_mPicture.Visible = False
  m_mPicture1.Visible = False
  
  iret = SetParent(m_mPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_mPicture1.hwnd, m_pApp.hwnd)
  
  'Initialize for TSD display
  Tsdmsgfrm.Visible = False
  'Tsdmsgfrm.Show
  Set m_sPicture = Tsdmsgfrm.tsdPicture
  Set m_sPicture1 = Tsdmsgfrm.tsdPicture1
  m_sPicture.AutoRedraw = True
  m_sPicture1.AutoRedraw = True
  m_sPicture.Visible = False
  m_sPicture1.Visible = False
  iret = SetParent(m_sPicture.hwnd, m_pApp.hwnd)
  iret = SetParent(m_sPicture1.hwnd, m_pApp.hwnd)
  
  frmir.Visible = False
  Set m_irLabel = frmir.irLabel
  Set m_irView = frmir.irPicture
  m_irView.AutoRedraw = True
  m_irView.Visible = False
  iret = SetParent(m_irView.hwnd, m_pApp.hwnd)
  
  frmptz.Visible = False
  Set m_ptzLabel = frmptz.ptzLabel
  Set m_ptzView = frmptz.ptzPicture
  m_ptzView.AutoRedraw = True
  m_ptzView.Visible = False
  iret = SetParent(m_ptzView.hwnd, m_pApp.hwnd)
  'If Not m_pApp Is Nothing Then
  '   Dim pMXDoc As IMxDocument
  '  Set pMXDoc = m_pApp.Document
  'iret = SetParent(m_ptzView.hWnd, pMXDoc.ActiveView.ScreenDisplay.hWnd)
      
  frmdec.Visible = False
  Set m_decLabel = frmdec.decLabel
  Set m_decView = frmdec.decPicture
  m_decView.Visible = False
  m_decView.AutoRedraw = True
  iret = SetParent(m_decView.hwnd, m_pApp.hwnd)
   
  frmsos.Visible = False
  Set m_sosLabel = frmsos.sosLabel
  Set m_sosView = frmsos.sosPicture
  m_sosView.Visible = False
  m_sosView.AutoRedraw = True
  iret = SetParent(m_sosView.hwnd, m_pApp.hwnd)
  
  '------------Initialize for KPE OPEN VMS 10 pages Message display-------------
  frmkpevms.Visible = False
  Set m_kPicture1 = frmkpevms.vmsPicture1
  m_kPicture1.AutoRedraw = True
  m_kPicture1.Visible = False
  Set m_kPicture2 = frmkpevms.vmsPicture2
  m_kPicture2.AutoRedraw = True
  m_kPicture2.Visible = False
  Set m_kPicture3 = frmkpevms.vmsPicture3
  m_kPicture3.AutoRedraw = True
  m_kPicture3.Visible = False
  Set m_kPicture4 = frmkpevms.vmsPicture4
  m_kPicture4.AutoRedraw = True
  m_kPicture4.Visible = False
  Set m_kPicture5 = frmkpevms.vmsPicture5
  m_kPicture5.AutoRedraw = True
  m_kPicture5.Visible = False
  Set m_kPicture6 = frmkpevms.vmsPicture6
  m_kPicture6.AutoRedraw = True
  m_kPicture6.Visible = False
  Set m_kPicture7 = frmkpevms.vmsPicture7
  m_kPicture7.AutoRedraw = True
  m_kPicture7.Visible = False
  Set m_kPicture8 = frmkpevms.vmsPicture8
  m_kPicture8.AutoRedraw = True
  m_kPicture8.Visible = False
  Set m_kPicture9 = frmkpevms.vmsPicture9
  m_kPicture9.AutoRedraw = True
  m_kPicture9.Visible = False
  Set m_kPicture10 = frmkpevms.vmsPicture10
  m_kPicture10.AutoRedraw = True
  m_kPicture10.Visible = False
  Set m_kPicture11 = frmkpevms.vmsPicture11
  m_kPicture11.AutoRedraw = True
  m_kPicture11.Visible = False
  
  iret = SetParent(m_kPicture1.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture2.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture3.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture4.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture5.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture6.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture7.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture8.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture9.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture10.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture11.hwnd, m_pApp.hwnd)
  '------------Initialize for FCT OPEN VMS 10 pages Message display-------------
  frmfctvms.Visible = False
  Set m_fPicture1 = frmfctvms.vmsPicture1
  m_fPicture1.AutoRedraw = True
  m_fPicture1.Visible = False
  Set m_fPicture2 = frmfctvms.vmsPicture2
  m_fPicture2.AutoRedraw = True
  m_fPicture2.Visible = False
  Set m_fPicture3 = frmfctvms.vmsPicture3
  m_fPicture3.AutoRedraw = True
  m_fPicture3.Visible = False
  Set m_fPicture4 = frmfctvms.vmsPicture4
  m_fPicture4.AutoRedraw = True
  m_fPicture4.Visible = False
  Set m_fPicture5 = frmfctvms.vmsPicture5
  m_fPicture5.AutoRedraw = True
  m_fPicture5.Visible = False
  Set m_fPicture6 = frmfctvms.vmsPicture6
  m_fPicture6.AutoRedraw = True
  m_fPicture6.Visible = False
  Set m_fPicture7 = frmfctvms.vmsPicture7
  m_fPicture7.AutoRedraw = True
  m_fPicture7.Visible = False
  Set m_fPicture8 = frmfctvms.vmsPicture8
  m_fPicture8.AutoRedraw = True
  m_fPicture8.Visible = False
  Set m_fPicture9 = frmfctvms.vmsPicture9
  m_fPicture9.AutoRedraw = True
  m_fPicture9.Visible = False
  Set m_fPicture10 = frmfctvms.vmsPicture10
  m_fPicture10.AutoRedraw = True
  m_fPicture10.Visible = False
  Set m_fPicture11 = frmfctvms.vmsPicture11
  m_fPicture11.AutoRedraw = True
  m_fPicture11.Visible = False
  
  iret = SetParent(m_fPicture1.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture2.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture3.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture4.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture5.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture6.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture7.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture8.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture9.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture10.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture11.hwnd, m_pApp.hwnd)
  
  Exit Sub
ErrorHandler:
  'MsgBox "Monitor_OnCreate - " & Err.Description
End Sub

Private Sub ICommand_OnCreate(ByVal hook As Object)
  Set m_pApp = hook
  Set m_sApp = hook
End Sub

Private Property Get ICommand_Tooltip() As String
  ICommand_Tooltip = "Monitor"
End Property

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
    ITool_Cursor = LoadResPicture("CMonitor", vbResCursor)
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
  'Set m_pPicture = Nothing
  Set m_plview = Nothing
  Set m_jPicture = Nothing
  Unload frmjplan

    '*** osh
    Set m_FullGraphicVMSPicBx = Nothing
    Unload frmFullGraphicVMS
    '***
    
  Set m_tPicture = Nothing
  Set m_tPicture1 = Nothing
  Unload Ttdmsgfrm
    
  Set m_iPicture = Nothing
  Set m_iPicture1 = Nothing
  Unload Tidmsgfrm
  
  Set m_ePicture = Nothing
  Set m_ePicture1 = Nothing
  Unload Tedmsgfrm
  
  Set m_mPicture = Nothing
  Set m_mPicture1 = Nothing
  Unload Tmdmsgfrm
  
  Set m_sPicture = Nothing
  Set m_sPicture1 = Nothing
  Unload Tsdmsgfrm
    
  Set m_irView = Nothing
  Set m_irLabel = Nothing
  Unload frmir
    
  Set m_ptzView = Nothing
  Set m_ptzLabel = Nothing
  Unload frmptz
  
  Set m_decView = Nothing
  Set m_decLabel = Nothing
  Unload frmdec
  
  Set m_sosView = Nothing
  Set m_sosLabel = Nothing
  Unload frmsos
  
  Set m_kPicture1 = Nothing
  Set m_kPicture2 = Nothing
  Set m_kPicture3 = Nothing
  Set m_kPicture4 = Nothing
  Set m_kPicture5 = Nothing
  Set m_kPicture6 = Nothing
  Set m_kPicture7 = Nothing
  Set m_kPicture8 = Nothing
  Set m_kPicture9 = Nothing
  Set m_kPicture10 = Nothing
  Set m_kPicture11 = Nothing
  Unload frmkpevms
  
  Set m_fPicture1 = Nothing
  Set m_fPicture2 = Nothing
  Set m_fPicture3 = Nothing
  Set m_fPicture4 = Nothing
  Set m_fPicture5 = Nothing
  Set m_fPicture6 = Nothing
  Set m_fPicture7 = Nothing
  Set m_fPicture8 = Nothing
  Set m_fPicture9 = Nothing
  Set m_fPicture10 = Nothing
  Set m_fPicture11 = Nothing
  Unload frmfctvms
  
  Set m_pApp.CurrentTool = Nothing
  'Unload blankfrm
  pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, pActiveView.Extent
  pMap.ClearSelection
  ITool_Deactivate = True
  
  Exit Function
  
EH:
  'MsgBox "Monitor_Deactivate: " & Err.Description
  Resume Next
End Function

Private Function ITool_OnContextMenu(ByVal X As Long, ByVal Y As Long) As Boolean
On Error GoTo EH

    'Search all loaded layers--------------------
    Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, lNum As Long
    Set pDoc = m_pApp.Document
    Set pMap = pDoc.FocusMap
    Dim pActiveView As IActiveView
    Set pActiveView = pDoc.FocusMap
    
    '** OSH
    Set m_CorrKMFLayer = Nothing
    Set m_CorrFLayer = Nothing
    Set m_EACJuncFLayer = Nothing
    '**
    
    Set m_juncFLayer = Nothing
    Set m_rdFLayer = Nothing
    Set m_kmFLayer = Nothing
    Set m_artFLayer = Nothing
    Set m_artFLayer1 = Nothing
        
    ITool_OnContextMenu = True
    
    Call ClipMPointer(m_pApp)           'Fixed Mouse Pointer in App Display
    
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, pActiveView.Extent
    pMap.ClearSelection
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'm_strpos = Str$(x) + "|" + Str$(y)
    'girstr = Str$(x) + "|" + Str$(y)
    'MsgBox "On Click,girstr=" & girstr
    lNum = 0
    Dim Player As ILayer
    Dim dCount As Long
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = "JUNCTIONS" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then GoTo ExitFunction
                'MsgBox "SubpLayer Name=" & player.Name
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "Map_ref=" & pMap.MapScale
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_GLIDE_SITE" Then
                        'MsgBox "Mini=" & pdGpLayer.Layer(dCount).MinimumScale
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_juncFLayer = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "This is displayed."
                            Else
                                MsgBox "GIS_GLIDE_SITE is not enabled."
                            End If
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                Next dCount
            Else
                'MsgBox "JUNCTIONS is not enabled."
            End If
        End If
        'If UCase(pMap.Layer(lLoop).Name) = "RDCTRLN" Then
        '    Set m_rdFLayer = pMap.Layer(lLoop)
        '    lNum = lNum + 1
        'End If
        If UCase(pMap.Layer(lLoop).name) = "BASIC_LAYERS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then GoTo ExitFunction
                'MsgBox "SubpLayer Name=" & player.Name
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                'Dim dCount As Long
                For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "Map_ref=" & pMap.MapScale
                    'If UCase(pdGpLayer.Layer(dCount).Name) = "RDCTRLN" Then
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_CARRIAGEWAY_CATA" Then  'for expressway IR creation
                        'MsgBox "Mini=" & pdGpLayer.Layer(dCount).MinimumScale
                        'If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_rdFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "This is displayed."
                        Else
                            'MsgBox "This is not displayed."
                            
                        End If
                    End If
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_CARRIAGEWAY_CATB" Then  'for Arterial Road IR creation
                        'MsgBox "MIN=" & pdGpLayer.Layer(dCount).MinimumScale
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_artFLayer = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "This is displayed."
                            Else
                            'MsgBox "This is not displayed."
                            End If
                        End If
                    End If
                    
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_CARRIAGEWAY_OTHERS" Then  'for Arterial Road IR creation
                        'MsgBox "MIN=" & pdGpLayer.Layer(dCount).MinimumScale
                        If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_artFLayer1 = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "GIS_CARRIAGEWAY_OTHERS layer is displayed."
                            Else
                                'MsgBox "GIS_CARRIAGEWAY_OTHERS layer is not displayed."
                            End If
                        End If
                    End If
                    
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EXPRESSWAY" Then  'for Expressway KM calculation
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_kmFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
'                            MsgBox "This is displayed."
                        Else
'                            MsgBox "This is not displayed."
                            
                        End If
                    End If
                    
                    '** OSH
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).Name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_CORRIDOR" Then  'for Corridor KM calculation
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_CorrKMFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
'                            MsgBox "GIS_CORRIDOR is displayed."
                        Else
'                            MsgBox "GIS_CORRIDOR is NOT displayed."
                            
                        End If
                    End If
                    
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_CARRIAGEWAY_CORR" Then  'for Corridor
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_CorrFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
'                            MsgBox "GIS_CARRIAGEWAY_CORR is displayed."
                        Else
'                            MsgBox "GIS_CARRIAGEWAY_CORR is NOT displayed."
                        End If
                    End If
                    
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EAC_JUNCTION" Then  'for EAC Junction IR
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_EACJuncFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
'                            MsgBox "GIS_EAC_JUNCTION is displayed."
                        Else
'                            MsgBox "GIS_EAC_JUNCTION is NOT displayed."
                            
                        End If
                    End If
                    '**
                    
                Next dCount
            Else
                'MsgBox "BASIC_LAYERS is not enabled."
            End If
        End If
        
        'If lNum = 4 Then
        '    Exit For
        'End If
    Next lLoop
    
    '** comments OSH
    '** above code finds the layers according to the layer name and creates the featurelayer for use later

    'Start operation------------------------
    Dim flag As Long
    
    flag = 0
    m_pX = X
    m_pY = Y
    Dim pApp As IMxApplication, pPt As IPoint
    Set pApp = m_pApp
    Dim pMxDoc As IMxDocument
    Set pMxDoc = m_pApp.Document
    Set pPt = pMxDoc.ActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
    Dim strxy As String
    strxy = Str$(Format(pPt.X, "######.##")) + "|" + Str$(Format(pPt.Y, "######.##"))
    'MsgBox "In Monitor:" & strxy
    
    Dim pQFilt As IQueryFilter
    Dim pFeat As esriCore.IFeature, pFeat1 As esriCore.IFeature
    
    Dim lIndex As Long, lIndex1 As Long, lIndex2 As Long, lIndex3 As Long
    Dim lIndex4 As Long, lIndex5 As Long, lIndex6 As Long, lIndex7 As Long, lIndex8 As Long
    Dim sString As String, sString1 As String, sString2 As String, sString3 As String, sString9 As String
    Dim sString4 As String, sString5 As String, sString6 As String, sString7 As String, sString8 As String
   
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor, pPoint As IPoint
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim pDisTable As IDisplayTable
    
    'Dim artLink As Long
    Dim NewFeat As IFeature
    'Dim apline As IPolyline
    'Dim pISTable As ITable, pGDTable As ITable
    'Dim fnid As Long, tnid As Long
    'Dim distToUp As Double
    'Dim upflag As Boolean, dnflag As Boolean
    'Dim strzid As String
    
    'For Junction context Menu
    If Not m_juncFLayer Is Nothing Then
        Set pMouseCursor = New MouseCursor
        pMouseCursor.SetCursor 2
        m_pApp.StatusBar.Message(0) = "Retriving Junction Infomation......"
    
        Set pPoint = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
        Set pTopo = pPoint
        'Set pBufGeom = pTopo.Buffer(30)
        'MsgBox "SearchTol=" & pMxDoc.SearchTolerance
        Set pBufGeom = pTopo.Buffer(pMxDoc.SearchTolerance * 4)
        Set pFilter = New SpatialFilter
        Set pFilter.Geometry = pBufGeom
        pFilter.SpatialRel = esriSpatialRelIntersects
        Set pDisTable = m_juncFLayer
        Set pFeatureClass = pDisTable.DisplayTable
               
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        'Set pFeatCursor = m_pFLayer.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        '-----------------------------------------------------------------------
        If (Not pFeat Is Nothing) Then
            flag = 1
            
            'lIndex1 = pFeat.Fields.FindField("SITE_ID")
            'If lIndex1 = -1 Then
            '   MsgBox "There is no this field."
            '    GoTo ExitFunction
            'End If
            'sString = pFeat.Value(lIndex1)
            Dim fPt As IPoint
            If pFeat.Shape.GeometryType = esriGeometryPoint Then
                Set fPt = pFeat.Shape
                sString = Str$(Format(fPt.X, "######.##")) + "|" + Str$(Format(fPt.Y, "######.##"))
                siteid_str = Trim(sString)
            Else
                siteid_str = Trim(strxy)
            End If
            'MsgBox "SIDE_ID=" & sString
            'Create and popup a Context Menu
            FlashFeature pFeat, m_pApp.Document
            'Highlight pFeat, m_juncFLayer, m_pApp.Document
            
            PopUp_JunMenu m_pApp
            
            ITool_OnContextMenu = True
            GoTo ExitFunction
        Else
            flag = 0
        End If
    Else
        flag = 0
    End If
    'MsgBox "flag=" & flag
    'For carriageway CATA (Expressway) context Menu
    If (Not m_rdFLayer Is Nothing) And flag = 0 Then
        flag = 1
        GetClosestFeature m_pApp, pPt, m_rdFLayer, pFeat
        If (Not pFeat Is Nothing) Then
            'MsgBox "Find a Feat in CATA"
            Set pMouseCursor = New MouseCursor
            pMouseCursor.SetCursor 2
            m_pApp.StatusBar.Message(0) = "Retriving Expressway Link Infomation......"
        
            Get_RightFeat m_rdFLayer, pFeat, "CATA", pPt, NewFeat
            If NewFeat Is Nothing Then GoTo ExitFunction
            Set pFeat = NewFeat
            '---------------- Set Up Message String girstr -----------------------------------
            Dim expfeat As IFeature
            Set expfeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_rdFLayer, m_kmFLayer)
            'Set expfeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_kmFLayer)
            Dim mflag As Boolean
            ExpTun_IRCreation "EXP", m_pApp, pFeat, m_kmFLayer, pPt, girstr, mflag, expfeat
            'MsgBox "mflag=" & mflag
            If mflag = False Then GoTo ExitFunction
            'MsgBox "girstr=" & girstr
            'FlashFeature pFeat, m_pApp.Document
            Highlight pFeat, m_rdFLayer, m_pApp.Document
            '------------------Creat And Pop up IR Menu---------------------------------------
            'MsgBox "Creat And Pop up IR Menu"
            PopUp_IRMenu m_pApp, X, Y, "OPE"
            ITool_OnContextMenu = True
            GoTo ExitFunction
        Else
            flag = 0
        End If
    Else
        flag = 0
    End If
    'MsgBox "flag=" & flag
    
    '** OSH
'*** For EAC junction IR Creation -- need to check for if EAC junction is visible before EAC corridor
    Dim corrfeat As IFeature
    If (Not m_EACJuncFLayer Is Nothing) And flag = 0 Then
'        MsgBox "EAC Junction Found"
        flag = 1
        'check if point clicked is within junction area
        Dim pJuncPolygon As IPolygon
        Dim pJuncArea As IArea
        Dim pJuncPoint As IPoint
        Dim pJuncFeat As IFeature
        Set pJuncPoint = New Point
        
        Dim bJuncSelected As Boolean
        bJuncSelected = Check_EACJunction_Selected(pMxDoc, m_EACJuncFLayer, pPt, pJuncFeat)
        
        If Not pJuncFeat Is Nothing Then
            Set pJuncPolygon = pJuncFeat.ShapeCopy
            Set pJuncArea = pJuncPolygon
            Set pJuncPoint = pJuncArea.Centroid
        Else
            flag = 0
            GoTo exitJunc
        End If
        
        If bJuncSelected = True And Not pJuncFeat Is Nothing Then
            'need to create Corridor IR msg also in case user decide not to create Junction IR
            GetClosestFeature m_pApp, pPt, m_CorrFLayer, pFeat
'            GetClosestFeature m_pApp, pJuncPoint, m_CorrFLayer, pFeat
            If (Not pFeat Is Nothing) Then
    '            MsgBox "Find a Feat in CATB for Corridor"
                Set pMouseCursor = New MouseCursor
                pMouseCursor.SetCursor 2
                m_pApp.StatusBar.Message(0) = "Retrieving Corridor Link Information......"

                Get_RightFeat m_CorrFLayer, pFeat, "CATB", pPt, NewFeat
                If NewFeat Is Nothing Then GoTo ExitFunction

                Set pFeat = NewFeat
                '---------------- Set Up Message String girstr -----------------------------------
'                Dim corrfeat As IFeature
                Set corrfeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_CorrFLayer, m_CorrKMFLayer)

                COR_IRCreation "COR", m_CorrFLayer, pFeat, m_CorrKMFLayer, pPt, girstr, mflag, corrfeat

                If mflag = False Then GoTo ExitFunction
                'MsgBox "girstr=" & girstr
                'FlashFeature pFeat, m_pApp.Document
                Highlight pFeat, m_CorrFLayer, m_pApp.Document
                '------------------Creat And Pop up IR Menu---------------------------------------
                'call Junction IR Pop up
                'MsgBox "Creat And Pop up IR Menu"
                PopUp_IRMenu m_pApp, X, Y, "OPE"
                ITool_OnContextMenu = True
                GoTo ExitFunction
            Else
                ' if cannot find feature, implies user didn't click near any link, not valid IR
                ' temp use this condition to test for junction IR. i.e
                
                'highlight the main IR link on Dir 1 - pFeat to be that link
                'Highlight pFeat, m_CorrFLayer, m_pApp.Document
                'show junction Junction IR context menu only if the clicked point is within the junction area
                Dim pJFeatCol As Collection
                Dim pCorrFeatClass  As IFeatureClass
                Set pCorrFeatClass = m_CorrFLayer.FeatureClass
                
                Set pJFeatCol = GetJunctionLinkFeatSet(pJuncFeat, pCorrFeatClass, pJuncPoint)
                
'                MsgBox "1. " & pJFeatCol.Count
                Set pMouseCursor = New MouseCursor
                pMouseCursor.SetCursor 2
                m_pApp.StatusBar.Message(0) = "Retrieving Corridor Junction Link Information......"
                
                'osh**
'                MsgBox "1. " & pFeat.OID
'                Get_RightFeat m_CorrFLayer, pFeat, "CATB", pJuncPoint, NewFeat
'                If NewFeat Is Nothing Then GoTo ExitFunction
'
'                Set pFeat = NewFeat
'                MsgBox "2. " & pFeat.OID
'
'                '---------------- Set Up Message String gJIRstr -----------------------------------
'                Set corrfeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_CorrFLayer, m_CorrKMFLayer)
'
'                MsgBox "3." & corrfeat.OID
'                COR_JN_IRCreation "COR", m_CorrFLayer, m_CorrKMFLayer, pPt, gJIRStr, mflag, pJFeatCol
'                COR_JN_IRCreation "JCR", m_artFLayer, m_CorrKMFLayer, pPt, gJIRStr, mflag, pJFeatCol

'                COR_JN_IRCreation "JCR", m_artFLayer, m_CorrKMFLayer, pPt, girstr, mflag, pJFeatCol
                COR_JN_IRCreation "JCR", m_artFLayer, m_CorrKMFLayer, pJuncPoint, girstr, mflag, pJFeatCol
                
'                If mflag = False Then GoTo ExitFunction
                
'                Highlight pFeat, m_CorrFLayer, m_pApp.Document
'                gJIRStr = "JCR|testing of Junction IR message"
                PopUp_IRMenu m_pApp, X, Y, "OPE", True
                ITool_OnContextMenu = True
                GoTo ExitFunction
'                flag = 0
            End If

        Else
            'exit EAC Junction IR
            flag = 0
        End If
    Else
        flag = 0
    End If

exitJunc:

    'For Corridor context Menu - CATB roads
    If (Not m_CorrFLayer Is Nothing) And flag = 0 Then
'        MsgBox "Corr Found"
        flag = 1
        GetClosestFeature m_pApp, pPt, m_CorrFLayer, pFeat
        If (Not pFeat Is Nothing) Then
'            MsgBox "Find a Feat in CATB for Corridor"
            Set pMouseCursor = New MouseCursor
            pMouseCursor.SetCursor 2
            m_pApp.StatusBar.Message(0) = "Retrieving Corridor Link Information......"
        
            Get_RightFeat m_CorrFLayer, pFeat, "CATB", pPt, NewFeat
            If NewFeat Is Nothing Then GoTo ExitFunction

            Set pFeat = NewFeat
            '---------------- Set Up Message String girstr -----------------------------------
'            Dim corrfeat As IFeature
            Set corrfeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_CorrFLayer, m_CorrKMFLayer)
'            Dim bflag As Boolean

            'ExpTun_IRCreation "EXP", m_pApp, pFeat, m_kmFLayer, pPt, girstr, mflag, expfeat
            'Dim artflag1 As Boolean
            'Art_IRCreation "ART", m_artFLayer, pFeat, pPt, girstr, artflag1
            
            COR_IRCreation "COR", m_CorrFLayer, pFeat, m_CorrKMFLayer, pPt, girstr, mflag, corrfeat
           
            If mflag = False Then GoTo ExitFunction
            'MsgBox "girstr=" & girstr
            'FlashFeature pFeat, m_pApp.Document
            Highlight pFeat, m_CorrFLayer, m_pApp.Document
            '------------------Creat And Pop up IR Menu---------------------------------------
            'MsgBox "Creat And Pop up IR Menu"
            PopUp_IRMenu m_pApp, X, Y, "OPE"
            ITool_OnContextMenu = True
            GoTo ExitFunction
        Else
            flag = 0
        End If
    Else
        flag = 0
    End If
'    '**

    'For carriageway CATB (Aterial Road) context Menu
    'For carriageway OTHERS (Aterial Road) context Menu
    If (Not m_artFLayer Is Nothing) And flag = 0 Then
        GetClosestFeature m_pApp, pPt, m_artFLayer, pFeat
        If (Not pFeat Is Nothing) Then
            Set pMouseCursor = New MouseCursor
            pMouseCursor.SetCursor 2
            m_pApp.StatusBar.Message(0) = "Retriving Arterial Road Link Infomation......"
            'MsgBox "Find a Feat in CATB"
            '---------------Fisrt check GIS_CARRIAGEWAY_OTHERS Dislpay----------
            Dim strcat
            strcat = pFeat.Value(pFeat.Fields.FindField("CAT"))
            'MsgBox "CAT=" & strcat
            If strcat <> "CATA" And strcat <> "CATB" Then
                If m_artFLayer1 Is Nothing Then
                    'MsgBox "m_artFLayer1 is Nothing"
                    GoTo ExitFunction
                Else
                    'MsgBox "m_artFLayer1 is OK"
                End If
            End If
            'MsgBox "Start to get correction Feat......"
            flag = 1
            Get_RightFeat m_artFLayer, pFeat, "UNDERCATB", pPt, NewFeat
            If NewFeat Is Nothing Then
                'MsgBox "NewFeat is nothong"
                GoTo ExitFunction
            End If
            Set pFeat = NewFeat
            
            'MsgBox "Get right feature, strcat=" & strcat
            '-----Identify Slip road is whether Expressway Entrance or Atrial road------------
            Dim entFeat As IFeature
            Dim rname As String
            Dim tunnelxy As String
            'Set entFeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_kmFLayer)
            Set entFeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_artFLayer, m_kmFLayer)
            
            '** osh - identify if Corr ent and exi slip road
            Dim eaSlipFeat As IFeature
            Set eaSlipFeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_CorrFLayer, m_CorrKMFLayer)
            '***
            If Not entFeat Is Nothing Then
                rname = entFeat.Value(entFeat.Fields.FindField("ROADNAME"))
                'MsgBox "It is contained by EXP slip:roadname=" & rname
                If rname = "PEN" Or rname = "STF" Then
                    'For PENANG Road and STAMFORD Road IR creation in open view
                    If gfallback_flag Then GoTo ExitFunction
                    Dim artflag0 As Boolean
                    Art_IRCreation "ART", m_artFLayer, pFeat, pPt, girstr, artflag0
                    'MsgBox "artflag1=" & artflag0
                    If artflag0 = False Then GoTo ExitFunction
                     'MsgBox "In Monitor irstr=" & girstr
                    'query distance(km) and dir with the point
                    Dim actualMs As Double
                    Dim tPt As IPoint
                    Dim offset As Double
                    Dim pFCTunnelFC As IFeatureClass
                    Dim pCurve As ICurve
                    Dim pNearPoint As IPoint
                    Set pNearPoint = New Point
                    Dim DistOnCurve As Double
                    Dim nearDist As Double
                    Dim bRight As Boolean
                    Set pCurve = entFeat.Shape
                    pCurve.QueryPointAndDistance esriNoExtension, pPt, False, pNearPoint, DistOnCurve, nearDist, bRight
                    actualMs = pNearPoint.M
                    'MsgBox "EXP:actualMs=" & actualMs
                    offset = 5          'IR offset is 5m in FCT Tunnel view
                    Set pFCTunnelFC = OpenSDEFeatureClass("GISDBO.GIS_ST_FCTUN_OUTLINE", gisdbopr_user, gisdbopr_password)
                    
                    Set tPt = FindPointRouteLocation(pFCTunnelFC, "NAME", rname, "", actualMs, offset)
                    If tPt Is Nothing Then
                       tunnelxy = "0.00" & "|" & "0.00"
                    Else
                        tunnelxy = Str$(Format(tPt.X, "######.##")) + "|" + Str$(Format(tPt.Y, "######.##"))
                    End If
                    'MsgBox tunnelxy
                    girstr = girstr & "|" & tunnelxy
                Else
                    '--------------Process an Expressway Entrance & Exit-------------------------
                    'MsgBox "Yes, It is a Expressway Entrance or Exit"
                    Dim mflag1 As Boolean
                    ExpTun_IRCreation "EXP", m_pApp, pFeat, m_kmFLayer, pPt, girstr, mflag1, entFeat
                    'MsgBox "mflag=" & mflag
                    If mflag1 = False Then GoTo ExitFunction
                End If
            ElseIf Not eaSlipFeat Is Nothing Then 'osh
                '** process as Corridor entrance or exit
                COR_IRCreation "COR", m_CorrFLayer, pFeat, m_CorrKMFLayer, pPt, girstr, mflag, eaSlipFeat
           
                If mflag = False Then GoTo ExitFunction
                'MsgBox "girstr=" & girstr
                'FlashFeature pFeat, m_pApp.Document
                Highlight pFeat, m_CorrFLayer, m_pApp.Document
                '------------------Creat And Pop up IR Menu---------------------------------------
                'MsgBox "Creat And Pop up IR Menu"
                PopUp_IRMenu m_pApp, X, Y, "OPE"
                ITool_OnContextMenu = True
                GoTo ExitFunction
            Else
                'MsgBox "It is still a arterial road Link"
                If gfallback_flag Then GoTo ExitFunction
                
                Dim artflag1 As Boolean
                Art_IRCreation "ART", m_artFLayer, pFeat, pPt, girstr, artflag1
                'MsgBox "artflag1=" & artflag1
                If artflag1 = False Then GoTo ExitFunction
                 'MsgBox "In Monitor irstr=" & girstr
                'tunnelxy = Str$(Format(tPt.X, "######.##")) + "|" + Str$(Format(tPt.Y, "######.##"))
                girstr = girstr & "|" & "0.00" & "|" & "0.00"
            End If
            'MsgBox "Create and popup a Context Menu"
            'FlashFeature pFeat, m_pApp.Document
            If strcat <> "CATA" And strcat <> "CATB" Then
                Dim wclause As String
                wclause = "LINK_ID= " & pFeat.Value(pFeat.Fields.FindField("LINK_ID"))
                Set pFeat = FindFeat_ByAttr(m_artFLayer1, wclause)
                If pFeat Is Nothing Then Exit Function
                
                Highlight pFeat, m_artFLayer1, m_pApp.Document
            Else
                Highlight pFeat, m_artFLayer, m_pApp.Document
            End If
            'MsgBox "Highlight a feat"
            '----------------- Creat And Pop up IR Menu -----------------------------
            PopUp_IRMenu m_pApp, X, Y, "OPE"
            ITool_OnContextMenu = True
            GoTo ExitFunction
        Else
            flag = 0
        End If
    Else
        flag = 0
    End If
ExitFunction:
    Set pFilter = Nothing
    ITool_OnContextMenu = True
    
    Call ReleaseMPointer        'Release Mouse Pointer
    Exit Function
  
EH:
    Call ReleaseMPointer
    'MsgBox "Monitor_OnContextMenu: " & Err.Description
    Resume Next
End Function

Private Sub ITool_OnDblClick()

End Sub

Private Sub ITool_OnKeyDown(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

Private Sub ITool_OnKeyUp(ByVal keyCode As Long, ByVal Shift As Long)

End Sub

'Private Sub ITool_OnMouseDown(ByVal button As Long, ByVal shift As Long, ByVal x As Long, ByVal y As Long)
Private Sub ITool_OnMouseDown_old(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
On Error GoTo EH
     If Button <> 1 Then Exit Sub
        
     Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, lNum As Long, flag As Long
     Dim pActiveView As IActiveView
     Set pDoc = m_pApp.Document
     Set pMap = pDoc.FocusMap
     Set pActiveView = pDoc.FocusMap
     Set m_pFLayer = Nothing
     Set m_vmsFLayer = Nothing
     Set m_tidFLayer = Nothing
     Set m_pFLayer2 = Nothing
     Set m_pFLayer3 = Nothing
     Set m_jeFLayer = Nothing
     Dim Player As ILayer
     Dim dCount As Long
    
     flag = 0
     lNum = 0
     For lLoop = 0 To pMap.LayerCount - 1
        '--------------------------For JUNCTION Control---------------------------
        If UCase(pMap.Layer(lLoop).name) = "JUNCTIONS" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_GLIDE_SITE" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_JE_PTZ_ATTR" Then
'                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
'                                If pdGpLayer.Layer(dCount).Visible Then
'                                    Set m_jeFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
'                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
'                                End If
'                            End If
'                        End If
                    Next dCount
                End If
            End If
        End If
        'For --------------------JEYE Camera Control-------------------------
        If UCase(pMap.Layer(lLoop).name) = "JEYE_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_JE_PTZ_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_jeFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '--------------------------For VMS Control---------------------------
        If UCase(pMap.Layer(lLoop).name) = "VMS" Then
            'MsgBox "Fint VMS layer."
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
               'MsgBox "SubpLayer Name=" & Player.name
               Set pdGpLayer = pMap.Layer(lLoop)
               'Dim dCount As Long
               For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_ATTR" Then
                         If pdGpLayer.Layer(dCount).Visible Then
                            Set m_vmsFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_vmsFLayer.name
                         End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_TID_ATTR" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_tidFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_tidFLayer.name
                        End If
                    End If
                Next dCount
            End If
       End If
       If UCase(pMap.Layer(lLoop).name) = "SURVEILLANCE_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PTZ_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pFLayer2 = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer2.Name
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        'If UCase(pMap.Layer(lLoop).name) = "DETECTION_CAMERA" Then
        '    Set Player = pMap.Layer(lLoop)
        '    If (TypeOf Player Is ICompositeLayer) Then
        '        'MsgBox "SubpLayer Name=" & Player.Name
        '        If pMap.Layer(lLoop).Visible Then
        '            Set pdGpLayer = pMap.Layer(lLoop)
        '            For dCount = 0 To pdGpLayer.Count - 1
        '                If UCase(pdGpLayer.Layer(dCount).name) = "GIS_FELS_TRAFFIC_ATTR" Then
        '                    If pdGpLayer.Layer(dCount).Visible Then
        '                        Set m_pFLayer3 = pdGpLayer.Layer(dCount)
        '                        lNum = lNum + 1
        '                        'MsgBox "SubpLayer Name=" & m_pFLayer3.Name
        '                    End If
        '                End If
        '            Next dCount
        '        End If
        '    End If
        'End If
        
       'If lNum = 5 Then
       '     Exit For
       'End If
    Next lLoop
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
        
    m_pX = X
    m_pY = Y
        
    Dim tIndex0 As Long, tIndex1 As Long, tIndex As Long
    Dim sString0 As String, sString1 As String, sString As String
    
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor, pPt As IPoint
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry, pApp As IMxApplication
    Dim pFeat As IFeature
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim pDisTable As IDisplayTable
     
    Set pApp = m_pApp
    Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
    Set pTopo = pPt
    'Set pBufGeom = pTopo.Buffer(30) '10
    Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    
    If (Not m_pFLayer Is Nothing) Then
        Set pDisTable = m_pFLayer
        Set pFeatureClass = pDisTable.DisplayTable
               
        'Set pFeatureClass = m_pFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        'Set pFeatCursor = m_pFLayer.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
       
        If pFeat Is Nothing Then
            flag = 0
            ' nothing at this location
            'm_pPicture.Visible = False
        Else
            flag = 1
            'MsgBox "Find a Featur!"
            FlashFeature pFeat, pDoc
            tIndex1 = pFeat.Fields.FindField("SITE_ID")
            If tIndex1 = -1 Then
                'MsgBox "There is no this field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
            Call Send_messageEQ_CTL("GLIDE", "JUNCTION", sString1)
            'MsgBox "The JUNCTION Control Command  is sent to CCM for Site_id=" & sString1
            Exit Sub
         End If
    Else
        flag = 0
    End If
    '----------------------For VMS Control ---------------------------------------
    If flag = 0 And (Not m_vmsFLayer Is Nothing) Then
        'MsgBox " Find VMS layer"
        Set pDisTable = m_vmsFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
    
        'Set pFeatCursor = m_vmsFLayer.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
       
        If pFeat Is Nothing Then
            flag = 0
        Else
            'MsgBox "Search a VMS"
            flag = 1
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
            'MsgBox "tIndex0" & tIndex0
            If tIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
            'MsgBox "1 sString0=" & sString0
            
            tIndex = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TYPE")
            If tIndex = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)
            'MsgBox "sString=" & sString
            Select Case sString
                Case "TID":
                     'MsgBox "Control TID"
                    If m_tidFLayer Is Nothing Then Exit Sub
                    Call Send_messageEQ_CTL("VMS", "VMS", sString0)
                    'MsgBox "The VMS: VMS Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TTD":
                    'MsgBox "Control TTD"
                    Call Send_messageEQ_CTL("VMS", "TTD", sString0)
                    'MsgBox "The VMS: TTD Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TED":
                    'MsgBox "Control TED"
                    Call Send_messageEQ_CTL("VMS", "TED", sString0)
                    'MsgBox "The VMS: TED Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TMD":
                    'MsgBox "Control TMD"
                    Call Send_messageEQ_CTL("VMS", "TMD", sString0)
                    'MsgBox "The VMS: TMD Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TSD":
                    'MsgBox "Control TSD"
                    Call Send_messageEQ_CTL("VMS", "ASI", sString0)
                    'MsgBox "The VMS: ASI Control Command is sent to CCM for Eqt_id=" & sString0
            End Select
            Exit Sub
        End If
    Else
        flag = 0
    End If
    ' for SURVEILLANCE_CAMERA Control
    If flag = 0 And (Not m_pFLayer2 Is Nothing) Then
        Set pFeatureClass = m_pFLayer2.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        
        If pFeat Is Nothing Then
            flag = 0
        Else
            'MsgBox "Search a PTZ"
            flag = 1
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            Call Send_messageEQ_CTL("CAM", "PTZ", sString0)
            'MsgBox "The Surveillance Camera(PTZ) Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    
    'If flag = 0 And (Not m_pFLayer3 Is Nothing) Then
    '    Set pFeatureClass = m_pFLayer3.FeatureClass
    '    strShapeFieldName = pFeatureClass.ShapeFieldName
    '    Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
    '    pFilter.GeometryField = pFeatureClass.ShapeFieldName
    '    Set pFeatCursor = pFeatureClass.Search(pFilter, False)
    '    Set pFeat = pFeatCursor.NextFeature
    '
    '    If pFeat Is Nothing Then
    '        flag = 0
    '    Else
    '        flag = 1
    '        FlashFeature pFeat, pDoc
    '        tIndex0 = pFeat.Fields.FindField("EQT_ID")
    '        If tIndex0 = -1 Then
    '            Exit Sub
    '        End If
    '        If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
    '        'MsgBox "eqt_id=" & sString0
    '        Call Send_messageEQ_CTL("CAM", "DET", sString0)
    '        MsgBox "The Detection Camera Control Command is sent to CCM for Eqt_id=" & sString0
    '        Exit Sub
    '    End If
    'Else
    '    flag = 0
    'End If
    
    If flag = 0 And (Not m_jeFLayer Is Nothing) Then
        Set pFeatureClass = m_jeFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            
            tIndex0 = pFeat.Fields.FindField("CAMERA_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            Call Send_messageEQ_CTL("CAM", "JCM", sString0)
            'MsgBox "The Junction Camera Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    
    Exit Sub
  
EH:
  'MsgBox "Monitor_OnMouseDown: " & Err.Description
  Resume Next
End Sub
Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
On Error Resume Next
  m_pX = X
  m_pY = Y
  Call DisableViews
  If m_pTimer.Interval = 0 Then  ' start the timer
    m_pLastX = X
    m_pLastY = Y
    m_pTimer.Interval = 100
    
    m_dispTimer.Interval = 0
  Else  ' hide the tooltip
    'frmjplan.Visible = False
    'm_plview.Visible = False
    'Ttdmsgfrm.Visible = False
    'm_tPicture.Visible = False
    'Tidmsgfrm.Visible = False
    'm_iPicture.Visible = False
    'Tsdmsgfrm.Visible = False
    'm_sPicture.Visible = False
    
    'Call DisableViews
  End If
End Sub

Private Sub ITool_OnMouseUp(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)

End Sub

Private Sub ITool_Refresh(ByVal hDC As esriCore.OLE_HANDLE)

End Sub

Private Sub m_dispTimer_Timer()
On Error Resume Next
    If m_ptzView.Visible Then
        m_ptzView.Refresh
    ElseIf m_decView.Visible Then
        m_decView.Refresh
    ElseIf m_sosView.Visible Then
        m_sosView.Refresh
    ElseIf m_irView.Visible Then
        m_irView.Refresh
    ElseIf m_iPicture.Visible Then
        m_iPicture.Refresh
        m_iPicture1.Refresh
    ElseIf m_sPicture.Visible Then
        m_sPicture.Refresh
        m_sPicture1.Refresh
    ElseIf m_tPicture.Visible Then
        m_tPicture.Refresh
        m_tPicture1.Refresh
    ElseIf m_ePicture.Visible Then
        m_ePicture.Refresh
        m_ePicture1.Refresh
    ElseIf m_mPicture.Visible Then
        m_mPicture.Refresh
        m_mPicture1.Refresh
    ElseIf m_jPicture.Visible Then
        m_plview.Redraw = True
        'frmjplan.render_jtext " "
    '---------------kpe vms display------
    ElseIf m_kPicture10.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture5.Refresh
       m_kPicture6.Refresh
       m_kPicture7.Refresh
       m_kPicture8.Refresh
       m_kPicture9.Refresh
       m_kPicture10.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture9.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture5.Refresh
       m_kPicture6.Refresh
       m_kPicture7.Refresh
       m_kPicture8.Refresh
       m_kPicture9.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture8.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture5.Refresh
       m_kPicture6.Refresh
       m_kPicture7.Refresh
       m_kPicture8.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture7.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture5.Refresh
       m_kPicture6.Refresh
       m_kPicture7.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture6.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture5.Refresh
       m_kPicture6.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture5.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture5.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture4.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture4.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture3.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture3.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture2.Visible Then
       m_kPicture1.Refresh
       m_kPicture2.Refresh
       m_kPicture11.Refresh
    ElseIf m_kPicture1.Visible Then
        m_kPicture1.Refresh
        m_kPicture11.Refresh
    ElseIf m_kPicture11.Visible Then
        m_kPicture11.Refresh
    '---------------FCt vms display------
    ElseIf m_fPicture10.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture5.Refresh
       m_fPicture6.Refresh
       m_fPicture7.Refresh
       m_fPicture8.Refresh
       m_fPicture9.Refresh
       m_fPicture10.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture9.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture5.Refresh
       m_fPicture6.Refresh
       m_fPicture7.Refresh
       m_fPicture8.Refresh
       m_fPicture9.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture8.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture5.Refresh
       m_fPicture6.Refresh
       m_fPicture7.Refresh
       m_fPicture8.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture7.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture5.Refresh
       m_fPicture6.Refresh
       m_fPicture7.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture6.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture5.Refresh
       m_fPicture6.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture5.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture5.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture4.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture4.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture3.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture3.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture2.Visible Then
       m_fPicture1.Refresh
       m_fPicture2.Refresh
       m_fPicture11.Refresh
    ElseIf m_fPicture1.Visible Then
        m_fPicture1.Refresh
        m_fPicture11.Refresh
    ElseIf m_fPicture11.Visible Then
        m_fPicture11.Refresh
    '*** Full graphic VMS Picture Box -- osh
    ElseIf m_FullGraphicVMSPicBx.Visible Then
        m_FullGraphicVMSPicBx.Refresh
        m_FullGraphicVMSIDPicBx.Refresh
    '***
    Else
        m_dispTimer.Interval = 0
    End If
End Sub

Private Sub m_pTimer_Timer_old()
'Private Sub m_pTimer_Timer()
On Error GoTo EH
  If m_pX = m_pLastX And m_pY = m_pLastY Then
    ' mouse didn't move
    'Search all loaded Layers-----------------------------
    Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, lNum As Long
    Set pDoc = m_pApp.Document
    Set pMap = pDoc.FocusMap
    Set m_pFLayer = Nothing
    Set m_pFLayer1 = Nothing
    Set m_tidFLayer = Nothing
    Set m_pFLayer2 = Nothing
    Set m_pFLayer3 = Nothing
    Set m_pFLayer4 = Nothing
    Set m_irFLayer = Nothing
    
    Dim Player As ILayer
    Dim dCount As Long
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = "IR_DISPLAY" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "IR EVENTS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_irFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "JUNCTIONS" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_GLIDE_SITE" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "VMS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'Dim dCount As Long
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer1 = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer1.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_TID_ATTR" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tidFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_pFLayer2.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "SURVEILLANCE_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "GroupLayer_Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PTZ_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer2 = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer_Name=" & m_pFLayer2.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
                
        If UCase(pMap.Layer(lLoop).name) = "DETECTION_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_FELS_TRAFFIC_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer3 = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                    'MsgBox "2 SubpLayer Name=" & m_pFLayer3.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "OTHERS" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_SOS_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer4 = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        'If lNum = 6 Then
        '   Exit For
        'End If
    Next lLoop
    
    'If lNum = 0 Then Exit Sub
    'If the target layer is not found, then unset the tool
    'If m_pFLayer Is Nothing Then
    'If lNum = 0 Then
    ' MsgBox "Could not find target layer."
    ' Set m_pApp.CurrentTool = Nothing
    'Exit Sub
  'End If
  ' Search End-----------------------------------
    m_pTimer.Interval = 0
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor, pPt As IPoint
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry, pApp As IMxApplication
    Dim pFeat As IFeature
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim flag As Long
    Dim tIndex0 As Long, tIndex1 As Long, tIndex2 As Long, tIndex3 As Long, tIndex As Long
    Dim tIndex4 As Long, tIndex5 As Long, tIndex6 As Long, tIndex7 As Long
    Dim tIndex10 As Long, tIndex11 As Long, tIndex12 As Long, tIndex13 As Long, tIndex18 As Long
    Dim tIndex14 As Long, tIndex15 As Long, tIndex16 As Long, tIndex17 As Long
    
    Dim sString0 As String, sString1 As String, sString2 As String, sString7 As String, ewayid As String
    Dim sString3 As String, sString4 As String, sString5 As String, sString6 As String, sString As String
    Dim sString10 As String, sString11 As String, sString12 As String, sString17 As String
    Dim sString13 As String, sString14 As String, sString15 As String, sString16 As String, sString18 As String
    Dim sStrflash As Integer, flash_flag As Boolean
    
    Dim pDisTable As IDisplayTable
   
    flag = 0
    Set pApp = m_pApp
    Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
    Set pTopo = pPt
    'Set pBufGeom = pTopo.Buffer(30) '10
    'MsgBox "stolerance=" & pDoc.SearchTolerance
    'MsgBox "stolerancePixels=" & pDoc.SearchTolerancePixels
    Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    
    '------------------For IR MouseOver Display--------------------
    If (Not m_irFLayer Is Nothing) Then
        Set pFeatureClass = m_irFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
         pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        Call DisableViews
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Feature"
            flag = 0
        Else
            flag = 1
            
            tIndex0 = pFeat.Fields.FindField("IR_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            ShowIRText sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    
    If flag = 0 And (Not m_pFLayer Is Nothing) Then
        Set pDisTable = m_pFLayer
        Set pFeatureClass = pDisTable.DisplayTable
               
        'Set pFeatureClass = m_pFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        'Set pFeatCursor = m_pFLayer.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        Call DisableViews
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Feature"
            flag = 0
        Else
            flag = 1
                       
            tIndex1 = pFeat.Fields.FindField("SITE_ID")
            If tIndex1 = -1 Then
                'MsgBox "There is no this field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
            'MsgBox "Index=" & tIndex1 & ",side_id=" & sString1
            ShowJunPlan sString1
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------VMS Layer process------------------------------
    If flag = 0 And (Not m_pFLayer1 Is Nothing) Then
        Set pDisTable = m_pFLayer1
        If pDisTable.DisplayTable Is Nothing Then
             MsgBox "The Layer is not joined"
        Else
            Set pFeatureClass = pDisTable.DisplayTable
        End If
        'Set pFeatureClass = m_pFLayer1.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
    
        'Set pFeatCursor = m_pFLayer1.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        Call DisableViews
        If pFeat Is Nothing Then
            flag = 0
            'MsgBox "Don't find a Feat"
        Else
            flag = 1
            
            'MsgBox "Find a Feat"
            'First check Eqt TYPE
            tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.FLASHING_MODE")
            If tIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(tIndex0)) Then sStrflash = pFeat.Value(tIndex0)
            flash_flag = False
            If sStrflash = 1 Then flash_flag = True
            
            tIndex = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EWAY_CODE")
            If tIndex = -1 Then
                MsgBox "There is no GIS_VMS_ATTR.EWAY_CODE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then ewayid = CStr(pFeat.Value(tIndex))
            'MsgBox "EWAY_CODE=" & ewayid
            tIndex = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TYPE")
            If tIndex = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)
            'MsgBox "sString=" & sString
            Select Case sString
                Case "TID":
                    If m_tidFLayer Is Nothing Then Exit Sub   'Confirm TID layer display
                    'MsgBox "show ttd MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "2 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    'MsgBox "1 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & " / " & CStr(pFeat.Value(tIndex0)) & " KM"
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = pFeat.Value(tIndex2)
                                        
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = pFeat.Value(tIndex3)
                    'MsgBox "sString3=" & sString3
                    
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2A")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = pFeat.Value(tIndex4)
                                      
                    tIndex5 = pFeat.Fields.FindField(gdbpath & "PIC_CODE.PIC_FILE_NAME")
                    If tIndex5 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex5)) Then sString5 = gresfilesDir & "graphic_code\" + pFeat.Value(tIndex5)
                    'MsgBox "sString5=" & sString5
                                       
                    ShowTidText sString0, sString1, sString2, sString3, sString4, sString5, flash_flag
                    
                Case "TTD":
                    'MsgBox "show ttd MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & " / " & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = Trim(pFeat.Value(tIndex1))
                    'MsgBox "sString1=" & sString1
                    
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = Trim(pFeat.Value(tIndex2))
                                        
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1B")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = Trim(pFeat.Value(tIndex3))
                    'MsgBox "sString3=" & sString3
                    
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST1")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = Trim(pFeat.Value(tIndex4))
                    tIndex10 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME1")
                    If tIndex10 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex10)) Then sString10 = Trim(pFeat.Value(tIndex10))
                    'MsgBox "ds1_len=" & Len(sString4)
                    tIndex13 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST1A")
                    If tIndex13 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex13)) Then sString13 = Trim(pFeat.Value(tIndex13))
                   
                    tIndex16 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME1A")
                    If tIndex16 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex16)) Then sString16 = Trim(pFeat.Value(tIndex16))
                    'MsgBox "sString4=" & sString4
                    
                    tIndex5 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST2")
                    If tIndex5 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex5)) Then sString5 = Trim(pFeat.Value(tIndex5))
                    'MsgBox "s5=" & sString5
                    tIndex11 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME2")
                    If tIndex11 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex11)) Then sString11 = Trim(pFeat.Value(tIndex11))
                    'MsgBox "ds2_len=" & Len(sString5)
                    tIndex14 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST2A")
                    If tIndex14 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex14)) Then sString14 = Trim(pFeat.Value(tIndex14))
                    'MsgBox "s14=" & sString14
                    tIndex17 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME2A")
                    If tIndex17 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex17)) Then sString17 = Trim(pFeat.Value(tIndex17))
                    'MsgBox "sString5=" & sString5
                    
                    tIndex6 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST3")
                    If tIndex6 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex6)) Then sString6 = Trim(pFeat.Value(tIndex6))
                    tIndex12 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME3")
                    If tIndex12 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex12)) Then sString12 = Trim(pFeat.Value(tIndex12))
                    
                    tIndex15 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST3A")
                    If tIndex15 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex15)) Then sString15 = Trim(pFeat.Value(tIndex15))
                    tIndex18 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME3A")
                    If tIndex18 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex18)) Then sString18 = Trim(pFeat.Value(tIndex18))
                    
                    tIndex7 = pFeat.Fields.FindField(gdbpath & "TTD_CONFIG.EWAY_END")
                    If tIndex7 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex7)) Then sString7 = pFeat.Value(tIndex7)
                    'MsgBox "Len1:" & Len(sString4) & ",s1=" & sString4
                    'MsgBox "Len2:" & Len(sString5) & ",s2=" & sString5
                    'MsgBox "Len3:" & Len(sString6) & ",s3=" & sString6
                    'MsgBox sString4 & vbNewLine & sString5 & vbNewLine & sString6
                    'MsgBox "s14=" & sString14
                    ShowTtdText sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7, _
                        sString10, sString11, sString12, sString13, sString14, sString15, sString16, sString17, sString18, flash_flag
                Case "TED":
                    'MsgBox "show ted MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & " / " & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = Trim(pFeat.Value(tIndex1))
                    'MsgBox "sString1=" & sString1
                    
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = Trim(pFeat.Value(tIndex2))
                                        
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE3")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = Trim(pFeat.Value(tIndex3))
                    'MsgBox "sString3=" & sString3
                    
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = Trim(pFeat.Value(tIndex4))
                    
                    tIndex10 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2A")
                    If tIndex10 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex10)) Then sString10 = Trim(pFeat.Value(tIndex10))
                                        
                    tIndex13 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE3A")
                    If tIndex13 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex13)) Then sString13 = Trim(pFeat.Value(tIndex13))
                     
                    ShowTedText sString0, sString1, sString2, sString3, sString4, sString10, sString13, flash_flag
                
                Case "TMD":
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & " / " & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = pFeat.Value(tIndex2)
                                       
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = pFeat.Value(tIndex3)
                    'MsgBox "sString3=" & sString3
                                        
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2A")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = pFeat.Value(tIndex4)
                                      
                    tIndex5 = pFeat.Fields.FindField(gdbpath & "PIC_CODE.PIC_FILE_NAME")
                    If tIndex5 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex5)) Then sString5 = gresfilesDir & "graphic_code\" + pFeat.Value(tIndex5)
                    'MsgBox "sString5=" & sString5
                    ShowTmdText sString0, sString1, sString2, sString3, sString4, sString5, flash_flag
                    
                Case "TSD":
                    'MsgBox "show ttd MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                                        
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    
                    'MsgBox "1 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & " / " & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gdbpath & "PIC_CODE.PIC_FILE_NAME")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = gresfilesDir & "graphic_code\" + pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    ShowTsdText sString0, sString1, flash_flag
                    
            End Select
            Exit Sub
        End If
    Else
        flag = 0
    End If
    
    If flag = 0 And (Not m_pFLayer2 Is Nothing) Then
        Set pFeatureClass = m_pFLayer2.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        Call DisableViews
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Feature"
            flag = 0
        Else
            flag = 1
            
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
    
            ShowPtzText sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    
    If flag = 0 And (Not m_pFLayer3 Is Nothing) Then
        Set pFeatureClass = m_pFLayer3.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = "EQT_TYPE='det' OR EQT_TYPE='vtr'"
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        Call DisableViews
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
    
            ShowDecText sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
        
    If flag = 0 And (Not m_pFLayer4 Is Nothing) Then
        Set pFeatureClass = m_pFLayer4.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = ""
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        Call DisableViews
        If pFeat Is Nothing Then
            flag = 0
        Else
            flag = 1
            
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
    
            ShowSosText sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
        
  Else ' start over at the current location
    m_pLastX = m_pX
    m_pLastY = m_pY
  End If
  
  Exit Sub
  
EH:
  'MsgBox "Monitor_m_pTimer_Timer: " & Err.Description
  Resume Next
End Sub
Private Sub DisableViews()
On Error Resume Next
    '*** osh
    frmFullGraphicVMS.Visible = False
    m_FullGraphicVMSPicBx.Visible = False
    m_FullGraphicVMSIDPicBx.Visible = False
    '***
    
    frmjplan.Visible = False
    'm_plview.Visible = False
    m_jPicture.Visible = False
    
    Ttdmsgfrm.Visible = False
    m_tPicture.Visible = False
    m_tPicture1.Visible = False
    
    Tidmsgfrm.Visible = False
    m_iPicture.Visible = False
    m_iPicture1.Visible = False
    
    Tsdmsgfrm.Visible = False
    m_sPicture.Visible = False
    m_sPicture1.Visible = False
    
    m_ePicture.Visible = False
    m_ePicture1.Visible = False
    Tedmsgfrm.Visible = False
    
    m_mPicture.Visible = False
    m_mPicture1.Visible = False
    Tmdmsgfrm.Visible = False
    
    frmir.Visible = False
    m_irView.Visible = False
    
    frmptz.Visible = False
    m_ptzView.Visible = False
    
    frmdec.Visible = False
    m_decView.Visible = False
    
    frmsos.Visible = False
    m_sosView.Visible = False
    
    m_kPicture1.Visible = False
    m_kPicture2.Visible = False
    m_kPicture3.Visible = False
    m_kPicture4.Visible = False
    m_kPicture5.Visible = False
    m_kPicture6.Visible = False
    m_kPicture7.Visible = False
    m_kPicture8.Visible = False
    m_kPicture9.Visible = False
    m_kPicture10.Visible = False
    m_kPicture11.Visible = False
    frmkpevms.Visible = False
    
    m_fPicture1.Visible = False
    m_fPicture2.Visible = False
    m_fPicture3.Visible = False
    m_fPicture4.Visible = False
    m_fPicture5.Visible = False
    m_fPicture6.Visible = False
    m_fPicture7.Visible = False
    m_fPicture8.Visible = False
    m_fPicture9.Visible = False
    m_fPicture10.Visible = False
    m_fPicture11.Visible = False
    frmfctvms.Visible = False
End Sub
Public Function ConvertPixelsToMapUnits(pActiveView As esriCore.IActiveView, pixelUnits As Double) As Double
On Error GoTo ErrorHandler

  Dim realWorldDisplayExtent As Double
  Dim pixelExtent As Integer
  Dim sizeOfOnePixel As Double
  
  pixelExtent = pActiveView.ScreenDisplay.DisplayTransformation.DeviceFrame.Right - pActiveView.ScreenDisplay.DisplayTransformation.DeviceFrame.Left
  realWorldDisplayExtent = pActiveView.ScreenDisplay.DisplayTransformation.VisibleBounds.Width
  sizeOfOnePixel = realWorldDisplayExtent / pixelExtent
  ConvertPixelsToMapUnits = pixelUnits * sizeOfOnePixel

  Exit Function
ErrorHandler:
    'MsgBox "Monitor_ConvertPixelsToMapUnits: " & Err.Description
    Resume Next
  'HandleError True, "ConvertPixelsToMapUnits " & c_ModuleFileName & " " & GetErrorLineNumberString(Erl), Err.Number, Err.Source, Err.Description, 1
End Function


'Private Sub m_ptzView_Resize()
'    Dim pT As POINTAPI, lresult As Long
'    lresult = GetCursorPos(pT)
    
    'm_ptzView.Width = m_ptzLabel.Width + 100
    
'    m_ptzView.Width = 4500
    'm_ptzView.Height = 372*3
'    m_ptzView.Left = Screen.Width / 2
    'm_ptzView.Top = Screen.Height / 4
'    m_ptzView.Top = 2000
    'm_ptzView.Left = (Screen.Width - m_ptzView.Width) / 2
    'm_ptzView.Top = (Screen.Height - m_ptzView.Height) / 2
    'If (Screen.Height - (pT.Y * Screen.TwipsPerPixelY + 50)) < m_ptzView.Height Then
    '  m_ptzView.Top = pT.Y * Screen.TwipsPerPixelY - m_ptzView.Height - 50
    'Else
    '  m_ptzView.Top = pT.Y * Screen.TwipsPerPixelY + 50
    'End If
    'If (Screen.Width - (pT.X * Screen.TwipsPerPixelX + 50)) < m_ptzView.Width Then
    '  m_ptzView.Left = pT.X * Screen.TwipsPerPixelX - m_ptzView.Width - 50
    'Else
    '  m_ptzView.Left = pT.X * Screen.TwipsPerPixelX + 50
    'End If
    
'End Sub


'Private Sub Testfrm_Load()
'   m_ptzView.AutoRedraw = True
'   m_ptzView_Resize
'   MsgBox "Form is called"
'End Sub

Private Function Get_NodeDesp(nodeid As Long, pISTable As ITable) As String
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long

    Set pQFilt = New QueryFilter
    'pQfilt.SubFields = "*.*"
    pQFilt.whereClause = "NODE_CAT='E' AND NODE_ID=" & nodeid
    
    Set pCursor = pISTable.Search(pQFilt, False)
    Set pRow = pCursor.NextRow
    fieldNumber = pISTable.FindField("LOC_DESC")
    Get_NodeDesp = ""
    If fieldNumber = -1 Then Exit Function
    If Not IsNull(pRow.Value(fieldNumber)) Then Get_NodeDesp = pRow.Value(fieldNumber)
    'While Not pRow Is Nothing
    '     Debug.Print pRow.Value(2)
    '    Set pRow = pCursor.NextRow
    'Wend
    
    Set pQFilt = Nothing
    Exit Function
ErrorHandler:
    'MsgBox "Monitor_Get_NodeDesp: " & Err.Description
    Resume Next
End Function
Private Function Get_NodeSiteID(nodeid As Long, pISTable As ITable) As String
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
    
    Get_NodeSiteID = "-1"
    Set pQFilt = New QueryFilter
    'pQfilt.SubFields = "*.*"
    pQFilt.whereClause = "NODE_ID=" & nodeid
    Set pCursor = pISTable.Search(pQFilt, False)
    
    Set pRow = pCursor.NextRow
    'fieldNumber = pISTable.FindField("SITE_ID")
    If Not pRow Is Nothing Then
        fieldNumber = pRow.Fields.FindField("SITE_ID")
        If fieldNumber = -1 Then Exit Function
        If Not IsNull(pRow.Value(fieldNumber)) Then Get_NodeSiteID = pRow.Value(fieldNumber)
    Else
        'MsgBox "No SiteID for this UpNode"
    End If
    'While Not pRow Is Nothing
    '     Debug.Print pRow.Value(2)
    '    Set pRow = pCursor.NextRow
    'Wend
    Set pQFilt = Nothing
    Exit Function
ErrorHandler:
    'MsgBox "Monitor_Get_NodeSiteID: " & Err.Description
    Resume Next
End Function
Private Function Get_GlideSiteID(nodeid As Long, pISTable As ITable, strNodedesc As String, ByRef bPC As Boolean) As String
'added by osh - to return GILDE site ID that also identify if it's a PC
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
    
    Get_GlideSiteID = "-1"
    bPC = False
    
    If ChkMultName(strNodedesc) = False Then
        'PC node desc is the same roadname seperated by one "/"
        bPC = True ' Glide stite is a PC
    End If
    
    Set pQFilt = New QueryFilter
    'pQfilt.SubFields = "*.*"
    pQFilt.whereClause = "NODE_ID=" & nodeid
    Set pCursor = pISTable.Search(pQFilt, False)
    
    Set pRow = pCursor.NextRow
    'fieldNumber = pISTable.FindField("SITE_ID")
    If Not pRow Is Nothing Then
        fieldNumber = pRow.Fields.FindField("SITE_ID")
        If fieldNumber = -1 Then Exit Function
        If Not IsNull(pRow.Value(fieldNumber)) Then Get_GlideSiteID = pRow.Value(fieldNumber)
    Else
        'MsgBox "No SiteID for this UpNode"
    End If
    
    Set pQFilt = Nothing
    Exit Function
ErrorHandler:
    'MsgBox "Monitor_Get_NonPC_NodeSiteID: " & Err.Description
    Resume Next
End Function

Private Function Get_NonPC_NodeSiteID(nodeid As Long, pISTable As ITable, strNodedesc As String) As String
'added by osh to return only non PC GILDE site ID
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
    
    Get_NonPC_NodeSiteID = "-1"
    
    If ChkMultName(strNodedesc) = False Then
        'PC node desc is the same roadname seperated by one "/"
    Else
        Set pQFilt = New QueryFilter
        'pQfilt.SubFields = "*.*"
        pQFilt.whereClause = "NODE_ID=" & nodeid
        Set pCursor = pISTable.Search(pQFilt, False)
        
        Set pRow = pCursor.NextRow
        'fieldNumber = pISTable.FindField("SITE_ID")
        If Not pRow Is Nothing Then
            fieldNumber = pRow.Fields.FindField("SITE_ID")
            If fieldNumber = -1 Then Exit Function
            If Not IsNull(pRow.Value(fieldNumber)) Then Get_NonPC_NodeSiteID = pRow.Value(fieldNumber)
        Else
            'MsgBox "No SiteID for this UpNode"
        End If
    End If
    
    Set pQFilt = Nothing
    Exit Function
ErrorHandler:
    'MsgBox "Monitor_Get_NonPC_NodeSiteID: " & Err.Description
    Resume Next
End Function

Private Sub Get_Unode(mFLayer As IFeatureLayer, elink_id As Long, rname As String, mnode_id As Long, ByRef upFeat As esriCore.IFeature)
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pFeatCursor As IFeatureCursor
    Dim pFeatureClass As IFeatureClass
    Dim exu_node As IPoint
    Dim samelink As Long, lIndex As Long, sLinkid As Long
    Dim sqlstr As String
    'Dim elink_id As Long
    Set pFeatureClass = mFLayer.FeatureClass
    Set pQFilt = New QueryFilter
    Set upFeat = Nothing
    
    sqlstr = "(FNODE=" & mnode_id & " AND ROADNAME='" & rname & "' AND MOD(LINK_ID, 2)=1" & ")"
    sqlstr = sqlstr & " OR (TNODE=" & mnode_id & " AND ROADNAME='" & rname & "' AND MOD(LINK_ID, 2)=0)"
    pQFilt.whereClause = sqlstr
    'MsgBox pQFilt.whereClause
    Set pFeatCursor = pFeatureClass.Search(pQFilt, False)
    Set upFeat = pFeatCursor.NextFeature
    If upFeat Is Nothing Then Exit Sub
    
    While Not upFeat Is Nothing
        lIndex = upFeat.Fields.FindField("LINK_ID")
        If lIndex = -1 Then Exit Sub
        If Not IsNull(upFeat.Value(lIndex)) Then sLinkid = upFeat.Value(lIndex)
              
        If (elink_id Mod 4) = 2 Then
           samelink = elink_id + 1
           If sLinkid <> samelink And sLinkid <> elink_id Then
                'MsgBox "UP_Searched Link_ID=" & sLinkid
                Exit Sub
           End If
        ElseIf (elink_id Mod 4) = 3 Then
           samelink = elink_id - 1
           If sLinkid <> samelink And sLinkid <> elink_id Then
                'MsgBox "UP_Searched Link_ID=" & sLinkid
                Exit Sub
           End If
        ElseIf (elink_id Mod 4) = 0 Then
           If sLinkid <> elink_id Then
                'MsgBox "UP_Searched Link_ID=" & sLinkid
                Exit Sub
           End If
        ElseIf (elink_id Mod 4) = 1 Then
           If sLinkid <> elink_id Then
                'MsgBox "UP_Searched Link_ID=" & sLinkid
                Exit Sub
           End If
        End If
    
    Set upFeat = pFeatCursor.NextFeature
    Wend
    Set upFeat = Nothing
    Set pQFilt = Nothing
    Set pFeatCursor = Nothing
    Set pFeatureClass = Nothing
    Set exu_node = Nothing
    
    Exit Sub
ErrorHandler:
    'MsgBox "Monitor_Get_Unode: " & Err.Description
    Resume Next
End Sub
Private Sub Search_Upnode(m_artFLayer As IFeatureLayer, pISTable As ITable, pGDTable As ITable, tmprname As String, tmpid As Long, fnode_id As Long, tnode_id As Long, distToUp As Double, _
    sUpNodeID As String, sUpNodeDesc As String, sUpSiteID As String, sDistUpNode As String, lcflag As Boolean, okflag As Boolean)
On Error GoTo ErrorHandler
    Dim lIndex As Long
    Dim strdesc As String
    Dim upnode_id As Long, first_upnode As Long
    Dim upFeat As IFeature
    Dim golp As Boolean
    Dim gintPos As Integer
    Dim roadstr As String
    Dim first_distToUp As Double
    Dim first_strdesc As String
    
    Dim bFoundValidNode As Boolean
    Dim bIsPC As Boolean
    Dim iNodeCounter As Integer
    iNodeCounter = 0
    
    sUpNodeID = ""
    sUpNodeDesc = ""
    sUpSiteID = "-1"
    sDistUpNode = ""
    golp = True
    okflag = False
    Select Case (tmpid Mod 4)
       Case 0, 2
          upnode_id = fnode_id
       Case 1, 3
          upnode_id = tnode_id
    End Select
    
    strdesc = Get_NodeDesp(upnode_id, pISTable)
'    MsgBox "upnode: " & strdesc
    
    lcflag = False
    bIsPC = False
    
    'sUpSiteID = Get_NodeSiteID(upnode_id, pGDTable)
    'sUpSiteID = Get_NonPC_NodeSiteID(upnode_id, pGDTable, strdesc)
    sUpSiteID = Get_GlideSiteID(upnode_id, pGDTable, strdesc, bIsPC)
    
'    MsgBox "Up_SiteID=" & sUpSiteID & ", distToUp: " & distToUp & ", bIsPC=" & bIsPC
    
    If Round(distToUp, 0) <= JUNCTION_SEARCH_DIST Then  'And sUpSiteID <> "-1" Then
        lcflag = True
    Else
        lcflag = False
    End If
    
    bFoundValidNode = ProcessRnameGroup(strdesc, tmprname)

    'If ProcessRnameGroup(strdesc, tmprname) And (sUpSiteID <> "-1") Then
    If bFoundValidNode = True And (sUpSiteID <> "-1") Then
    'valid node is found if node has more than 1 rdname and where it's a valid glide site
       'MsgBox "Find a UpNode lcflag=" & lcflag
        sUpNodeID = CStr(upnode_id)
        sUpNodeDesc = strdesc
'        MsgBox "First ok: desc=" & strdesc & " upSiteID = " & sUpSiteID
        'sDistUpNode = CStr(Format(distToUp, "#0.0####"))
        sDistUpNode = CStr(Round(distToUp, 0))
        golp = False
        okflag = True
        Exit Sub
    End If
    
    'continue looking for the next possible node
    first_upnode = upnode_id
    'If (golp) Then MsgBox "The current Link_UpNode is not a up Node so Start to find..."
    Do While (golp) ' Or (iNodeCounter < 20)
       
       Get_Unode m_artFLayer, tmpid, tmprname, upnode_id, upFeat
       If Not upFeat Is Nothing Then
            'MsgBox "Find a upnode feat."
            'Highlight upFeat, m_artFLayer, m_pApp.Document
            
            lIndex = upFeat.Fields.FindField("SHAPE.LEN")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(upFeat.Value(lIndex)) Then distToUp = distToUp + (upFeat.Value(lIndex))
            'MsgBox "distToUp=" & distToUp
            lIndex = upFeat.Fields.FindField("LINK_ID")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(upFeat.Value(lIndex)) Then tmpid = upFeat.Value(lIndex)
            'MsgBox "UP_Searched_Link_iD=" & tmpid
            lIndex = upFeat.Fields.FindField("FNODE")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(upFeat.Value(lIndex)) Then fnode_id = upFeat.Value(lIndex)
            'MsgBox "FNOTE=" & fnode_id
            lIndex = upFeat.Fields.FindField("TNODE")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(upFeat.Value(lIndex)) Then tnode_id = upFeat.Value(lIndex)
            'MsgBox "TNOTE=" & tnode_id
'            lIndex = upFeat.Fields.FindField("ROADNAME")
'            If lIndex = -1 Then Exit Sub
'            If Not IsNull(upFeat.Value(lIndex)) Then tmprname = upFeat.Value(lIndex)
            'MsgBox "tmprname=" & tmprname
            
            Select Case (tmpid Mod 4)
                Case 0, 2
                   upnode_id = fnode_id
                Case 1, 3
                   upnode_id = tnode_id
            End Select
            
'            MsgBox iNodeCounter & ": upnode: desc=" & strdesc & " ;rname=" & tmprname
            
            'sUpSiteID = Get_NodeSiteID(upnode_id, pGDTable)
            'sUpSiteID = Get_NonPC_NodeSiteID(upnode_id, pGDTable, strdesc)
            If sUpSiteID = "-1" Then 'previous node cannot find a glide site
                sUpSiteID = Get_GlideSiteID(upnode_id, pGDTable, strdesc, bIsPC)
            End If
'            MsgBox "Up_SiteID=" & sUpSiteID
            
'            If Round(distToUp, 0) <= JUNCTION_SEARCH_DIST Then 'And sUpSiteID <> "-1" Then
'                lcflag = True
'            Else
'                lcflag = False
'            End If
            If bFoundValidNode = False Then
                strdesc = Get_NodeDesp(upnode_id, pISTable)
                bFoundValidNode = ProcessRnameGroup(strdesc, tmprname)
            End If
            
            If bFoundValidNode = True And sUpSiteID <> "-1" Then
                'MsgBox "Find a UpNode lcflag=" & lcflag
                sUpNodeID = CStr(upnode_id)
                sUpNodeDesc = strdesc
                'MsgBox "Last ok: desc=" & strdesc
'                MsgBox iNodeCounter & ": desc=" & strdesc & " upSiteID = " & sUpSiteID
                'sDistUpNode = CStr(Format(distToUp, "#0.0####"))
                sDistUpNode = CStr(Round(distToUp, 0))
                okflag = True
                golp = False
                Exit Do
            Else
                If iNodeCounter >= 20 Then
                    'Infinite node check encountered
                    sUpNodeID = CStr(upnode_id)
                    sUpNodeDesc = strdesc
                    sDistUpNode = CStr(Round(distToUp, 0))
                    golp = False
                    Exit Do
                End If
            End If
       Else
           golp = False
           sUpNodeID = CStr(upnode_id)
           sUpNodeDesc = strdesc
           
           'sDistUpNode = CStr(Format(distToUp, "#0.0####"))
           sDistUpNode = CStr(Round(distToUp, 0))
           Exit Do
       End If
        iNodeCounter = iNodeCounter + 1
    Loop
    
    Exit Sub
ErrorHandler:
    'MsgBox "Monitor_Search_Upnode: " & Err.Description
    Resume Next
End Sub

Private Sub Get_Dnode(mFLayer As IFeatureLayer, elink_id As Long, rname As String, mnode_id As Long, ByRef dnFeat As esriCore.IFeature)
On Error GoTo ErrorHandler
    Dim pQFilt As IQueryFilter
    Dim pFeatCursor As IFeatureCursor
    Dim pFeatureClass As IFeatureClass
    Dim samelink As Long, lIndex As Long, sLinkid As Long
    Dim sqlstr As String
    'Dim elink_id As Long
    Set pFeatureClass = mFLayer.FeatureClass
    Set pQFilt = New QueryFilter
    Set dnFeat = Nothing
    sqlstr = "(FNODE=" & mnode_id & " AND ROADNAME='" & rname & "' AND MOD(LINK_ID, 2)=0" & ")"
    sqlstr = sqlstr & " OR (TNODE=" & mnode_id & " AND ROADNAME='" & rname & "' AND MOD(LINK_ID, 2)=1)"
    pQFilt.whereClause = sqlstr
    'MsgBox pQFilt.whereClause
    Set pFeatCursor = pFeatureClass.Search(pQFilt, False)
    Set dnFeat = pFeatCursor.NextFeature
    If dnFeat Is Nothing Then Exit Sub
    
    While Not dnFeat Is Nothing
        lIndex = dnFeat.Fields.FindField("LINK_ID")
        If lIndex = -1 Then Exit Sub
        If Not IsNull(dnFeat.Value(lIndex)) Then sLinkid = dnFeat.Value(lIndex)
        'MsgBox "Searched Link_ID=" & sLinkid
           
        If (elink_id Mod 4) = 2 Then
           samelink = elink_id + 1
           If sLinkid <> samelink And sLinkid <> elink_id Then
                'MsgBox "SLink_ID=" & sLinkid
                Exit Sub
           End If
        ElseIf (elink_id Mod 4) = 3 Then
           samelink = elink_id - 1
           If sLinkid <> samelink And sLinkid <> elink_id Then
                'MsgBox "SLink_ID=" & sLinkid
                Exit Sub
           End If
        ElseIf (elink_id Mod 4) = 0 Then
           If sLinkid <> elink_id Then
                'MsgBox "SLink_ID=" & sLinkid
                Exit Sub
           End If
        ElseIf (elink_id Mod 4) = 1 Then
           If sLinkid <> elink_id Then
                'MsgBox "SLink_ID=" & sLinkid
                Exit Sub
           End If
        End If
        
        Set dnFeat = pFeatCursor.NextFeature
    Wend
    Set dnFeat = Nothing
    
    Set pQFilt = Nothing
    Set pFeatCursor = Nothing
    Set pFeatureClass = Nothing
    Exit Sub
ErrorHandler:
    'MsgBox "Monitor_Get_Dnode: " & Err.Description
    Resume Next
End Sub
Private Sub Search_Dnnode(m_artFLayer As IFeatureLayer, pISTable As ITable, pGDTable As ITable, tmprname As String, tmpid As Long, fnode_id As Long, tnode_id As Long, distToDn As Double, _
    sDnNodeID As String, sDnNodeDesc As String, sDnSiteID As String, lcflag As Boolean, okflag As Boolean)
On Error GoTo ErrorHandler
    Dim lIndex As Long
    Dim strdesc As String, first_strdesc As String
    Dim dnnode_id As Long, first_dnnode As Long
    Dim dnFeat As IFeature
    Dim golp As Boolean
    Dim gintPos As Integer
    Dim roadstr1 As String, roadstr2 As String

    Dim bFoundValidNode As Boolean
    Dim bIsPC As Boolean
    Dim iNodeCounter As Integer
    iNodeCounter = 0
    
    sDnNodeID = ""
    sDnNodeDesc = ""
    sDnSiteID = "-1"
    golp = True
    okflag = False
    Select Case (tmpid Mod 4)
       Case 0, 2
           dnnode_id = tnode_id
       Case 1, 3
           dnnode_id = fnode_id
    End Select
    
    strdesc = Get_NodeDesp(dnnode_id, pISTable)
    'MsgBox "dnnode: " & strdesc
    
    lcflag = False
    bIsPC = False
        
'    sDnSiteID = Get_NodeSiteID(dnnode_id, pGDTable)
'    sDnSiteID = Get_NonPC_NodeSiteID(dnnode_id, pGDTable, strdesc)
    sDnSiteID = Get_GlideSiteID(dnnode_id, pGDTable, strdesc, bIsPC)
    
    'MsgBox "Up_SiteID=" & sString4
    If Round(distToDn, 0) <= JUNCTION_SEARCH_DIST Then  'And sDnSiteID <> "-1" Then
        lcflag = True
    Else
        lcflag = False
    End If
    
    bFoundValidNode = ProcessRnameGroup(strdesc, tmprname)


    If bFoundValidNode = True And sDnSiteID <> "-1" Then
        'MsgBox "Find a DownNode lcflag=" & lcflag
        'MsgBox "flag=" & ChkMultName(strdesc) & ", sDnSiteID=" & sDnSiteID
        sDnNodeID = CStr(dnnode_id)
        sDnNodeDesc = strdesc
       
        golp = False
        okflag = True
        Exit Sub
    End If
    
    'continue looking for the next possible node
    'MsgBox "INput Link_ID=" & tmpid
    first_dnnode = dnnode_id
    first_strdesc = strdesc
    Do While (golp)
        Get_Dnode m_artFLayer, tmpid, tmprname, dnnode_id, dnFeat
        If Not dnFeat Is Nothing Then
            'Highlight dnFeat, m_artFLayer, m_pApp.Document
             
            lIndex = dnFeat.Fields.FindField("SHAPE.LEN")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(dnFeat.Value(lIndex)) Then distToDn = distToDn + (dnFeat.Value(lIndex))
            'MsgBox "distToDn=" & distToDn
        
            lIndex = dnFeat.Fields.FindField("LINK_ID")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(dnFeat.Value(lIndex)) Then tmpid = dnFeat.Value(lIndex)
            'MsgBox "DN_Searched Link_ID=" & tmpid
            lIndex = dnFeat.Fields.FindField("FNODE")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(dnFeat.Value(lIndex)) Then fnode_id = dnFeat.Value(lIndex)
            'MsgBox "FNOTE=" & fnode_id
            lIndex = dnFeat.Fields.FindField("TNODE")
            If lIndex = -1 Then Exit Sub
            If Not IsNull(dnFeat.Value(lIndex)) Then tnode_id = dnFeat.Value(lIndex)
            'MsgBox "TNOTE=" & tnode_id
            Select Case (tmpid Mod 4)
                Case 0, 2
                    dnnode_id = tnode_id
                Case 1, 3
                    dnnode_id = fnode_id
            End Select
            
            'MsgBox "Dnde desc: " & strdesc
            
'            sDnSiteID = Get_NodeSiteID(dnnode_id, pGDTable)
'            sDnSiteID = Get_NonPC_NodeSiteID(dnnode_id, pGDTable, strdesc)
            If sDnSiteID = "-1" Then 'previous link cannot find a glide site
                sDnSiteID = Get_GlideSiteID(dnnode_id, pGDTable, strdesc, bIsPC)
            End If
            'MsgBox "Up_SiteID=" & sDnSiteID
'
'            If Round(distToDn, 0) <= JUNCTION_SEARCH_DIST Then  'And sDnSiteID <> "-1" Then
'                lcflag = True
'            Else
'                lcflag = False
'            End If
            
            If bFoundValidNode = False Then
                strdesc = Get_NodeDesp(dnnode_id, pISTable)
                bFoundValidNode = ProcessRnameGroup(strdesc, tmprname)
            End If
            
            'If ProcessRnameGroup(strdesc, tmprname) And sDnSiteID <> "-1" Then
            If bFoundValidNode = True And sDnSiteID <> "-1" Then
               'MsgBox "Find a DownNode lcflag=" & lcflag
               'MsgBox "flag=" & ChkMultName(strdesc) & ", sDnSiteID=" & sDnSiteID
               'MsgBox "last Dnde_desc: " & strdesc
               sDnNodeID = CStr(dnnode_id)
               sDnNodeDesc = strdesc
               golp = False
               okflag = True
               Exit Do
            Else
                If iNodeCounter >= 20 Then
                    'Infinite node check encountered
                    sDnNodeID = CStr(dnnode_id)
                    sDnNodeDesc = strdesc
                    golp = False
                    Exit Do
                End If
            End If
        Else
            golp = False
            sDnNodeID = CStr(dnnode_id)
            sDnNodeDesc = strdesc
            'MsgBox "dnnode_id=" & sDnNodeID
            Exit Do
        End If
    iNodeCounter = iNodeCounter + 1
    Loop

    Exit Sub
ErrorHandler:
    'MsgBox "Monitor_Search_Dnnode: " & Err.Description
    Resume Next
End Sub
Public Sub Art_IRCreation(whereIR As String, m_artFLayer As IFeatureLayer, pFeat As IFeature, _
    pPt As IPoint, girstr As String, mflag As Boolean)
On Error GoTo ErrorHandler
        Dim pISTable As ITable, pGDTable As ITable
        Dim fnid As Long, tnid As Long
        Dim distToUp As Double, distToDn As Double
        Dim upflag As Boolean, dnflag As Boolean
        Dim strzid As String
        Dim lIndex As Long, lIndex1 As Long, lIndex2 As Long, lIndex3 As Long
        Dim lIndex4 As Long, lIndex5 As Long, lIndex6 As Long, lIndex7 As Long, lIndex8 As Long
        Dim sString As String, sString1 As String, sString2 As String, sString3 As String, sString9 As String
        Dim sString4 As String, sString5 As String, sString6 As String, sString7 As String, sString8 As String
        Dim strxy As String, sString10 As String
        
        mflag = False
        strxy = Str$(Format(pPt.X, "######.##")) + "|" + Str$(Format(pPt.Y, "######.##"))
        
        Dim artLink As Long
        '-----------------Start to get attributes of pFeat -----------------
        lIndex = pFeat.Fields.FindField("LINK_ID")
        If lIndex = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex)) Then artLink = pFeat.Value(lIndex)
        'MsgBox "Actual: art_LinkID=" & artLink & " ... " & (artLink Mod 4)
        sString = CStr(artLink)
        lIndex1 = pFeat.Fields.FindField("ROADNAME")
        If lIndex1 = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex1)) Then sString1 = pFeat.Value(lIndex1)
        'MsgBox "RDNAME=" & sString1
        '-----------------Check Click Point Location------------------------
        Dim NoLane As String
        lIndex7 = pFeat.Fields.FindField("NO_OF_LANE")
        If lIndex7 = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex7)) Then NoLane = pFeat.Value(lIndex7)
        'MsgBox "NO_OF_LANE=" & NoLane
        
        Dim new_strxy As String
        Dim NewX As Double, NewY As Double
        new_strxy = strxy
        Dim newPt As IPoint
        Set newPt = MoveToPnt(pPt, pFeat, NoLane)
        If Not newPt Is Nothing Then
            new_strxy = Str$(Format(newPt.X, "######.##")) + "|" + Str$(Format(newPt.Y, "######.##"))
            'MsgBox "MoveToPnt:" & newPt.x & "," & newPt.y
        End If
        '----------------------Get Up Node ---------------------------------
'        If gfallback_flag Then
'            Set pISTable = OpenGEOTable(gfbackDBfileDir, "GIS_INTERSECTION")
'            Set pGDTable = OpenGEOTable(gfbackDBfileDir, "GIS_GLIDE_SITE")
'        Else
            Set pISTable = OpenSDETable("GISDBO.GIS_INTERSECTION")
            Set pGDTable = OpenSDETable("GISDBO.GIS_GLIDE_SITE")
'        End If
        'MsgBox "step1"
        If pISTable Is Nothing Then Exit Sub
        'MsgBox "step2"
        If pGDTable Is Nothing Then Exit Sub
        'MsgBox "step3"
        lIndex2 = pFeat.Fields.FindField("FNODE")
        If lIndex2 = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex2)) Then fnid = pFeat.Value(lIndex2)
        'MsgBox "FNODE=" & fnid
        lIndex2 = pFeat.Fields.FindField("TNODE")
        If lIndex2 = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex2)) Then tnid = pFeat.Value(lIndex2)
        'MsgBox "TNODE=" & tnid
        sString2 = ""
        sString3 = ""
        sString4 = "-1"
      
        distToUp = 1000 * LocatePntKM(newPt, pFeat)
        'sString9 = CStr(Format(distToUp, "#0.0####"))
        sString9 = CStr(Round(distToUp, 2))
        'MsgBox "dist= " & distToUp & "," & sString9
        Dim lccflag As Boolean, tmpLink As Long
        Dim tmp_fnid As Long, tmp_tnid As Long
        Dim tmp_rname As String
        tmp_rname = sString1
        tmpLink = artLink
        tmp_fnid = fnid
        tmp_tnid = tnid
        'MsgBox "UPnode_artLink=" & tmpLink
        Search_Upnode m_artFLayer, pISTable, pGDTable, tmp_rname, tmpLink, tmp_fnid, tmp_tnid, distToUp, _
        sString2, sString3, sString4, sString8, lccflag, upflag
        'MsgBox "lccflag=" & lccflag & ",siteid=" & sString4
        If lccflag Then
            sString10 = "1"     'Intersection Yellow Box
        Else
            sString10 = "0"     'Road Link
        End If
        'MsgBox "upflag=" & upflag
        'If upflag = False Then Exit Function
        '----------------------Get Down Node ---------------------------------
        lIndex = pFeat.Fields.FindField("SHAPE.LEN")
        If lIndex = -1 Then Exit Sub
        distToDn = 0
        If Not IsNull(pFeat.Value(lIndex)) Then
           distToDn = (pFeat.Value(lIndex)) - 1000 * LocatePntKM(newPt, pFeat)
        End If
        sString5 = ""
        sString6 = ""
        sString7 = "-1"
        Dim lccflag1 As Boolean, tmpLink1 As Long
        tmpLink1 = artLink
        Dim tmp_fnid1 As Long, tmp_tnid1 As Long
        Dim tmp_rname1 As String
        tmp_rname1 = sString1
        tmp_fnid1 = fnid
        tmp_tnid1 = tnid
        'MsgBox "Dnnode_artLink=" & tmpLink1
        Search_Dnnode m_artFLayer, pISTable, pGDTable, tmp_rname1, tmpLink1, tmp_fnid1, tmp_tnid1, distToDn, _
        sString5, sString6, sString7, lccflag1, dnflag
        'MsgBox "lccflag1=" & lccflag1 & ",siteid=" & sString7
        If lccflag = False Then
            If lccflag1 Then
                sString10 = "1"     'Intersection Yellow Box
            Else
                sString10 = "0"
            End If
        End If
        'MsgBox "dnflag=" & dnflag
        'If dnflag = False Then Exit Function
        '----------------------Get ZONE_ID--------------------------------------------------
        'MsgBox "Dis_ToUp=" & sString8
        'MsgBox "Dis_ToLinkUp=" & sString9
        Dim zoneID As Integer
        zoneID = 0
        lIndex6 = pFeat.Fields.FindField("ZONE_ID")
        If lIndex6 = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex6)) Then zoneID = pFeat.Value(lIndex6)
        strzid = CStr(zoneID)
        '------------------------Get NO_OF_LANE---------------------------------------------
        Dim num_lanes As String
        num_lanes = ""
        lIndex6 = pFeat.Fields.FindField("NO_OF_LANE")
        If lIndex6 = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIndex6)) Then num_lanes = CStr(pFeat.Value(lIndex6))
'*************************************************************************************
'---KPE Version---------------Check newPt in KPE Boundary-----------------------------
        Dim blkflag As Boolean
        blkflag = False
'        blkflag = Check_IsInKPEBnd(m_pApp.Document, newPt)
'        If blkflag Then
'            strzid = CStr(zoneID + 10)
'        End If

        Dim iZonePlus As Integer
        iZonePlus = Check_IsInEWAYBoundary(m_pApp.Document, newPt)
        '=10 if within KPE zone, =20 if within MCE zone
        If iZonePlus > 0 Then
          blkflag = True
           strzid = CStr(zoneID + iZonePlus)
        End If
        'MsgBox "ZONE_ID=" & strzid
'---KPE Version---------------End of Checking newPt in KPE Boundary---------------------
'***************************************************************************************
'        '-----------------Check Click Point Location------------------------
'        Dim NoLane As String
'        lIndex7 = pFeat.Fields.FindField("NO_OF_LANE")
'        If lIndex7 = -1 Then Exit Sub
'        If Not IsNull(pFeat.Value(lIndex7)) Then NoLane = pFeat.Value(lIndex7)
'        'MsgBox "NO_OF_LANE=" & sString7
'
'        Dim new_strxy As String
'        Dim NewX As Double, NewY As Double
'        new_strxy = strxy
'        Dim newPt As IPoint
'        Set newPt = MoveToPnt(pPt, pFeat, NoLane)
'        If Not newPt Is Nothing Then
'            new_strxy = Str$(Format(newPt.x, "######.##")) + "|" + Str$(Format(newPt.y, "######.##"))
'            'MsgBox "MoveToPnt:" & newPt.x & "," & newPt.y
'        End If
        '-------------------------------------------------------------
'        If Not ChkLink_ZoneID(strzid) Then
'             'Dim zids As String
'             'zids = PrintAllUsers()
'             'MsgBox "User(Selected Zone id=" & zids & ") can't create IR in other Zone(id=" & strzid & ")"
'             MsgBox "User can't create IR in this Zone!"
'             mflag = False
'             Exit Sub
'        End If
        Dim strZONEID As String
        strZONEID = strzid
        If blkflag Then
            strZONEID = CStr(CInt(strzid) - 10)
        End If
        If ChkLink_ZoneID(strZONEID) Then      'changed on 14/10/2008
            gzoneok_flag = True
        Else
            gzoneok_flag = False
        End If
        
        girstr = "ART" & "|" & Trim(sString) & "|" & Trim(sString1) & "|" & Trim(sString2) & "|" & Trim(sString3) & "|" & Trim(sString4) _
            & "|" & Trim(sString5) & "|" & Trim(sString6) & "|" & Trim(sString7) & "|" & Trim(sString8) & "|" & Trim(sString9) & "|" & _
            Trim(sString10) & "|" & Trim(new_strxy) & "|" & strzid & "|" & num_lanes
        mflag = True
        Exit Sub
ErrorHandler:
'        MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
'            & Err.HelpContext & vbNewLine _
'            & "In " & Err.Source & " at Monitor.Art_IRCreation"
        Resume Next
End Sub

'** OSH
Public Sub COR_IRCreation(whereIR As String, m_artFLayer As IFeatureLayer, pFeat As IFeature, m_kmFLayer As IFeatureLayer, _
    pPt As IPoint, girstr As String, mflag As Boolean, kmFeat As IFeature)
On Error GoTo ErrorHandler

    Dim clsMonitor As Monitor
    Set clsMonitor = New Monitor
        Dim lIdxLinkID As Long, iIdxRDNAME As Long, lIdxLOCID As Long
        Dim lIdxLOCDETAILS As Long, lIdxZONEID As Long, lIdxNUMLANE As Long
        Dim strLinkID As String, strRDNAME As String, strdir As String, strLOCCODE As String, strLOCDETAILS As String
        Dim strZONEID As String, strNUMLANE As String, strSTARTPTKM As String
        Dim strxy As String
        
        mflag = False
        strxy = Str$(Format(pPt.X, "######.##")) + "|" + Str$(Format(pPt.Y, "######.##"))
        
'        MsgBox "XY: " & strxy
        
        Dim lLinkID As Long
        Dim pLine As IPolyline
        '-----------------Start to get attributes of pFeat -----------------
        lIdxLinkID = pFeat.Fields.FindField("LINK_ID")
        If lIdxLinkID = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIdxLinkID)) Then lLinkID = pFeat.Value(lIdxLinkID)
        'MsgBox "Actual: Link_iD=" & lLinkID & " ... " & (lLinkID Mod 4)
        strLinkID = CStr(lLinkID)
        
'        MsgBox "LinkID:" & strLinkID

        strRDNAME = ""
        strLOCCODE = ""
        strdir = ""
        strLOCDETAILS = ""
'        strDISTUPLK = ""
        strSTARTPTKM = ""
        
        iIdxRDNAME = pFeat.Fields.FindField("ROADNAME")
        If iIdxRDNAME = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(iIdxRDNAME)) Then strRDNAME = pFeat.Value(iIdxRDNAME)

        '-----------------------NO_OF_LANE--------------------------
        lIdxNUMLANE = pFeat.Fields.FindField("NO_OF_LANE")
        If lIdxNUMLANE = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIdxNUMLANE)) Then strNUMLANE = pFeat.Value(lIdxNUMLANE)
        'MsgBox "NO_OF_LANE=" & strNUMLANE
        '-----------------Check Click Point Location------------------------
        Dim new_strxy As String
        Dim NewX As Double, NewY As Double
        new_strxy = strxy
        Dim newPt As IPoint
        Set newPt = MoveToPnt(pPt, pFeat, strNUMLANE)
        If Not newPt Is Nothing Then
            new_strxy = Str$(Format(newPt.X, "######.##")) + "|" + Str$(Format(newPt.Y, "######.##"))
            'MsgBox "MoveToPnt:" & newPt.x & "," & newPt.y
            'If (Not kmFeat Is Nothing) Then
            '    strSTARTPTKM = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
            'End If
        End If
'        MsgBox "new strXY =" & new_strxy
        '--------------------------Calculate KM------------------------
        If (Not m_kmFLayer Is Nothing) Then
                 
            'GetClosestFeature m_pApp, newPt, m_kmFLayer, kmFeat
            'MsgBox kmFeat.Value(kmFeat.Fields.FindField("LOC_DETAIL")) & " |||| " & kmFeat.Value(kmFeat.Fields.FindField("OBJECTID"))
            If (Not kmFeat Is Nothing) Then
                  'Highlight kmfeat, m_kmFLayer, m_pApp.Document
                  
'                  iIdxRDNAME = kmFeat.Fields.FindField("ROADNAME")
'                  If iIdxRDNAME = -1 Then Exit Sub
'                  If Not IsNull(kmFeat.Value(iIdxRDNAME)) Then strRDNAME = kmFeat.Value(iIdxRDNAME)
''                  MsgBox "RoadName=" & strRDNAME
                  lIdxLOCID = kmFeat.Fields.FindField("LOC_CODE") 'Expressway is called LOC_CODE_ID
                  If lIdxLOCID = -1 Then Exit Sub
                  If Not IsNull(kmFeat.Value(lIdxLOCID)) Then strLOCCODE = CStr(kmFeat.Value(lIdxLOCID))
'                  MsgBox "LOC_CODE=" & strLOCCODE & "index=" & lIdxLOCID
                  lIdxLOCDETAILS = kmFeat.Fields.FindField("LOC_DETAIL")
                  If lIdxLOCDETAILS = -1 Then Exit Sub
                  If Not IsNull(kmFeat.Value(lIdxLOCDETAILS)) Then strLOCDETAILS = kmFeat.Value(lIdxLOCDETAILS)
'                  MsgBox "LOC_DETAIL=" & strLOCDETAILS
                  strSTARTPTKM = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
                  Set pLine = pFeat.Shape
                  'If LocatePntKM(pLine.FromPoint, kmFeat) < LocatePntKM(pLine.ToPoint, kmFeat) Then
                  Dim fpdist As Double, tpdist As Double
                  fpdist = LocatePntKM(pLine.FromPoint, kmFeat)
                  tpdist = LocatePntKM(pLine.ToPoint, kmFeat)
                  'MsgBox "pLine.FromPoint.x=" & pLine.FromPoint.X & ", pLine.FromPoint.y=" & pLine.FromPoint.Y
                  'MsgBox "pLine.ToPoint.x=" & pLine.ToPoint.X & ", pLine.ToPoint.y=" & pLine.ToPoint.Y
'                  MsgBox "Link_id=" & lLinkID & ", fpdist=" & fpdist & ", tpdist=" & tpdist
                  If fpdist < tpdist Then
                       strdir = "1"
                  Else
                       strdir = "2"
                  End If
                  'strDISTUPLK = CStr(Format(Abs(LocatePntKM(newPt, kmFeat) - LocatePntKM(pLine.FromPoint, kmFeat)), "#0.0####"))
                  'strDISTUPLK = CStr(Round(Abs(1000 * (LocatePntKM(newPt, kmFeat) - LocatePntKM(pLine.FromPoint, kmFeat))), 2))
'                  strDISTUPLK = 1000 * LocatePntKM(newPt, pFeat)
            Else
                MsgBox "kmFeat Is Nothing"
            End If
        End If
        'MsgBox strRDNAME & ": KM=" & strSTARTPTKM
        
        '----------------------Get Up Node ---------------------------------
        Dim upflag As Boolean, dnflag As Boolean
        Dim pISTable As ITable, pGDTable As ITable
        Dim lIdxNODE As Long, lIdxSHAPELEN As Long
        Dim lFNODEID As Long, lTNODEID As Long
        
        Dim strUPNODEID As String, strUPNODEDESC As String, strUPNODESITEID As String
        Dim strDISTUPNODE As String, strDISTUPLK As String
        Dim strDNNODEID As String, strDNNODEDESC As String, strDNNODESITEID As String
        Dim dDistToUpLk As Double, dDistToDownLk As Double
        
        Set pISTable = OpenSDETable("GISDBO.GIS_INTERSECTION")
        Set pGDTable = OpenSDETable("GISDBO.GIS_GLIDE_SITE")

'        MsgBox "step1"
        If pISTable Is Nothing Then Exit Sub
'        MsgBox "step2"
        If pGDTable Is Nothing Then Exit Sub
'        MsgBox "step3"
        lIdxNODE = pFeat.Fields.FindField("FNODE")
        If lIdxNODE = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIdxNODE)) Then lFNODEID = pFeat.Value(lIdxNODE)
'        MsgBox "FNODE=" & lFNODEID
        lIdxNODE = pFeat.Fields.FindField("TNODE")
        If lIdxNODE = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIdxNODE)) Then lTNODEID = pFeat.Value(lIdxNODE)
'        MsgBox "TNODE=" & lTNODEID
        strUPNODEID = ""
        strUPNODEDESC = ""
        strUPNODESITEID = "0"   'change from -1 to 0 to resolve TEM cannot receive -1 23 Feb 2011
      
        dDistToUpLk = LocatePntKM(newPt, pFeat) 'distance from the start pt of the link to the pt clicked on the link
'        MsgBox "dDistToUpLk: " & dDistToUpLk
        dDistToUpLk = 1000 * dDistToUpLk  ' X1000 to get distance in metres
        'strDISTUPLK = CStr(Format(dDistToUpLink, "#0.0####"))
        strDISTUPLK = CStr(Round(dDistToUpLk, 2))
'        MsgBox "dist= " & dDistToUpLk & "," & strDISTUPLK
        Dim lccflag As Boolean, tmpLink As Long
        Dim tmp_fnid As Long, tmp_tnid As Long
        Dim tmp_rname As String
        tmp_rname = strRDNAME
        tmpLink = lLinkID
        tmp_fnid = lFNODEID
        tmp_tnid = lTNODEID
'        MsgBox "UPnode_artLink=" & tmpLink
        Search_Upnode m_artFLayer, pISTable, pGDTable, tmp_rname, tmpLink, tmp_fnid, tmp_tnid, dDistToUpLk, _
        strUPNODEID, strUPNODEDESC, strUPNODESITEID, strDISTUPNODE, lccflag, upflag
        
'        MsgBox "strUPNODESITEID: " & strUPNODESITEID
        If strUPNODESITEID = "-1" Then strUPNODESITEID = "0"    'Search_Upnode will return -1 if cannot find UP NODE
'        MsgBox "lccflag=" & lccflag & ",siteid=" & strUPNODESITEID
'        If lccflag Then
'            strLOCCODE = "1"     'Intersection Yellow Box
'        Else
'            strLOCCODE = "0"     'Road Link
'        End If
        'MsgBox "upflag=" & upflag
        'If upflag = False Then Exit Function
        '----------------------Get Down Node ---------------------------------
        lIdxSHAPELEN = pFeat.Fields.FindField("SHAPE.LEN")
        If lIdxSHAPELEN = -1 Then Exit Sub
        dDistToDownLk = 0
        If Not IsNull(pFeat.Value(lIdxSHAPELEN)) Then
           dDistToDownLk = (pFeat.Value(lIdxSHAPELEN)) - 1000 * LocatePntKM(newPt, pFeat)
        End If
        strDNNODEID = ""
        strDNNODEDESC = ""
        strDNNODESITEID = "0"    'change from -1 to 0 to resolve TEM cannot receive -1 23 Feb 2011
        Dim lccflag1 As Boolean, tmpLink1 As Long
        tmpLink1 = lLinkID
        Dim tmp_fnid1 As Long, tmp_tnid1 As Long
        Dim tmp_rname1 As String
        tmp_rname1 = strRDNAME
        tmp_fnid1 = lFNODEID
        tmp_tnid1 = lTNODEID
'        MsgBox "Dnnode_artLink=" & tmpLink1
        Search_Dnnode m_artFLayer, pISTable, pGDTable, tmp_rname1, tmpLink1, tmp_fnid1, tmp_tnid1, dDistToDownLk, _
        strDNNODEID, strDNNODEDESC, strDNNODESITEID, lccflag1, dnflag
        
        If strDNNODESITEID = "-1" Then strDNNODESITEID = "0"    'Search_Dnnode will return -1 if cannot find Down NODE
        'MsgBox "lccflag1=" & lccflag1 & ",siteid=" & strDISTDNNODE
'        If lccflag = False Then
'            If lccflag1 Then
'                strLOCCODE = "1"     'Intersection Yellow Box
'            Else
'                strLOCCODE = "0"
'            End If
'        End If
        'MsgBox "dnflag=" & dnflag
        'If dnflag = False Then Exit Function
        '------------------------------------------------------------------------
        
        '---------------------------ZONE_ID------------------------------------

        strZONEID = "0"
        lIdxZONEID = pFeat.Fields.FindField("ZONE_ID")
        If lIdxZONEID = -1 Then Exit Sub
        If Not IsNull(pFeat.Value(lIdxZONEID)) Then strZONEID = CStr(pFeat.Value(lIdxZONEID))

        If ChkLink_ZoneID(strZONEID) Then
            gzoneok_flag = True
        Else
            gzoneok_flag = False
        End If
        
        '-----------------Package Message--------------------------------
        girstr = "COR" & "|" & Trim(strLinkID) & "|" & Trim(strRDNAME) & "|" & Trim(strdir) & "|" & Trim(strLOCCODE) & _
        "|" & Trim(strLOCDETAILS) & "|" & Trim(strUPNODEID) & "|" & Trim(strUPNODEDESC) & _
        "|" & Trim(strUPNODESITEID) & "|" & Trim(strDNNODEID) & "|" & Trim(strDNNODEDESC) & _
        "|" & Trim(strDNNODESITEID) & "|" & Trim(strDISTUPNODE) & "|" & Trim(strDISTUPLK) & "|" & Trim(strZONEID) & "|" & Trim(strNUMLANE) & _
        "|" & Trim(new_strxy) & "|" & Trim(strSTARTPTKM)
'        MsgBox "IRC: " & girstr
        mflag = True
        
        'MsgBox girstr
        Exit Sub
'strUPNODEID, strUPNODEDESC, strUPNODESITEID, strDISTUPNODE
'strDNNODEID, strDNNODEDESC, strDNNODESITEID
ErrorHandler:
'    MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
        & Err.HelpContext & vbNewLine _
        & "In " & Err.Source & " at basIRCreation.ExpTun_IRCreation"
    Resume Next
End Sub

'** EAC Corridor Junction IR - OSH
Public Sub COR_JN_IRCreation(whereIR As String, m_artFLayer As IFeatureLayer, m_kmFLayer As IFeatureLayer, _
     pPt As IPoint, girstr As String, mflag As Boolean, pFeatCol As Collection)
    'pFeat is the 1st feature in the set of feature in the Junction?
    'pPt will be the centre of the junction
On Error GoTo ErrorHandler
    Dim clsMonitor As Monitor
    Set clsMonitor = New Monitor

    Dim i As Integer
    Dim pFeat As IFeature
    Dim NewFeat As IFeature
    Dim strDetails As String
    Dim strDetailsSet As String
    
    Dim iFeatColCount As Integer
    iFeatColCount = pFeatCol.Count

    Dim bFoundStartFeat As Boolean
    Dim iDir As Integer 'if ret 1= dir1, 2 = dir2, -1 = not EAC
    iDir = 0
    Dim pStartFeat As IFeature
    Set pStartFeat = Nothing
    
    ReDim strLinksDetailArray(iFeatColCount - 1) As String
    ReDim strFeatOIDArray(iFeatColCount - 1) As String


    Dim pNewFeatCol As Collection
    Set pNewFeatCol = New Collection
    
    i = 0
    For i = 0 To iFeatColCount - 1
        bFoundStartFeat = False
        Set pFeat = pFeatCol.item(i + 1)
'        MsgBox "Feat " & i & ": " & pFeat.OID
'        Get_RightFeat m_artFLayer, pFeat, "CATB", pPt, NewFeat
'        If NewFeat Is Nothing Then GoTo ErrorHandler
'
'        Set pFeat = NewFeat
        Dim corrfeat As IFeature
        Set corrfeat = Get_ContainKMFeat(m_pApp.Document, pFeat, m_artFLayer, m_kmFLayer)
        
        If corrfeat Is Nothing Then
'            MsgBox pFeat.OID & ": cannot get corr feat"
            'ignore feat if it is not a corr feat (i.e arterial or expressway)
            strLinksDetailArray(i) = ""
            strFeatOIDArray(i) = pFeat.OID
        Else
'            MsgBox pFeat.OID & ": found corr feat"
            pNewFeatCol.Add pFeat
            strDetails = GetEachDirJuncDetails(pFeat, m_kmFLayer, corrfeat, pPt, mflag, iDir)
            
            If iDir = 2 And pStartFeat Is Nothing Then
                Set pStartFeat = pFeat
            ElseIf iDir = 1 Then
                Set pStartFeat = pFeat
            End If

            strLinksDetailArray(i) = strDetails
            strFeatOIDArray(i) = pFeat.OID
        End If
    Next i
    
'    MsgBox "Start Feat OID : " & pStartFeat.OID
    'reOrder feat detail in clockwise dir from start feat
    Dim j As Integer
    Dim strOID As String
    ReDim strFeatOIDArrayRet(iFeatColCount - 1) As String

'    MsgBox "Ret Array: " & UBound(strFeatOIDArrayRet()) & ", Org Array: " & UBound(strFeatOIDArray())
    
    If Not pStartFeat Is Nothing Then
        'SequenceJuncFeat pFeatCol, pStartFeat, strFeatOIDArrayRet
        SequenceJuncFeat pNewFeatCol, pStartFeat, strFeatOIDArrayRet
        'For i = 0 To iFeatColCount - 1
        For i = 0 To pNewFeatCol.Count - 1
            strOID = strFeatOIDArrayRet(i)
'            MsgBox i & ": " & strOID
            For j = 0 To iFeatColCount - 1
                If strOID = strFeatOIDArray(j) Then
                    strDetails = strLinksDetailArray(j)
                    Exit For
                End If
            Next j
            'MsgBox strOID & ": " & strDetails
            If strOID <> "" Then
                If i = 0 Then '1st link
                    strDetailsSet = ReSetJunctLocCode(strDetails)
                Else
                    strDetailsSet = strDetailsSet & "?" & strDetails
                End If
            End If
        Next i
    Else
        MsgBox "No start feature??"
    End If
    
    '-----------------Check Click Point Location------------------------
    Dim new_strxy As String
    If Not pPt Is Nothing Then
        new_strxy = Str$(Format(pPt.X, "######.##")) + "|" + Str$(Format(pPt.Y, "######.##"))
    End If

    '---------------------------ZONE_ID------------------------------------
    'last pFeat in col is used to determine the zone id which are the same for all links at junction
    Dim strZONEID As String
    Dim lIdxZONEID As Long
    
    strZONEID = "0"
    lIdxZONEID = pFeat.Fields.FindField("ZONE_ID")
    If lIdxZONEID = -1 Then Exit Sub
    If Not IsNull(pFeat.Value(lIdxZONEID)) Then strZONEID = CStr(pFeat.Value(lIdxZONEID))

    If ChkLink_ZoneID(strZONEID) Then
        gzoneok_flag = True
    Else
        gzoneok_flag = False
    End If
    
    '-----------------Package Message--------------------------------
    'gJIRStr = "COR" & "|" & Trim(strZONEID) & "|" & Trim(new_strxy) & "|" & strDetailsSet
    girstr = "JCR" & "|" & Trim(strZONEID) & "|" & Trim(new_strxy) & "|" & strDetailsSet
    
    'MsgBox "IRC: " & gJIRStr
    mflag = True
ErrorHandler:
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
        & Err.HelpContext & vbNewLine _
        & "In " & Err.Source & " at basIRCreation.ExpTun_IRCreation"
    Resume Next
End Sub

Private Function GetEachDirJuncDetails(pFeat As IFeature, m_kmFLayer As IFeatureLayer, kmFeat As IFeature, _
     pPt As IPoint, mflag As Boolean, ByRef iDir As Integer) As String
On Error GoTo ErrHandler:

        Dim lIdxLinkID As Long, iIdxRDNAME As Long, lIdxLOCID As Long
        Dim lIdxLOCDETAILS As Long, lIdxNUMLANE As Long
        Dim lIdxLinkType As Long
        
        Dim strLinkID As String, strRDNAME As String, strdir As String, strLOCCODE As String, strLOCDETAILS As String
        Dim strNUMLANE As String, strSTARTPTKM As String
        Dim strLinkType As String
        
        Dim strxy As String

        mflag = False
        strxy = Str$(Format(pPt.X, "######.##")) + "|" + Str$(Format(pPt.Y, "######.##"))

'        MsgBox "XY: " & strxy

        Dim lLinkID As Long
        Dim pLine As IPolyline
        '-----------------Start to get attributes of pFeat -----------------
        lIdxLinkID = pFeat.Fields.FindField("LINK_ID")
        If lIdxLinkID = -1 Then Exit Function
        If Not IsNull(pFeat.Value(lIdxLinkID)) Then lLinkID = pFeat.Value(lIdxLinkID)
        'MsgBox "Actual: Link_iD=" & lLinkID & " ... " & (lLinkID Mod 4)
        strLinkID = CStr(lLinkID)
'        MsgBox "LinkID:" & strLinkID

        lIdxLinkType = pFeat.Fields.FindField("Type")
        If lIdxLinkType = -1 Then Exit Function
        If Not IsNull(pFeat.Value(lIdxLinkType)) Then strLinkType = pFeat.Value(lIdxLinkType)
        
        strRDNAME = ""
        'strLOCCODE = "3"     'LCC = 3 for EA Junction
'        strLOCCODE = strLinkType
        strdir = ""
        strLOCDETAILS = ""  'LCD = "" for EA Junction
        strSTARTPTKM = ""

        iIdxRDNAME = pFeat.Fields.FindField("ROADNAME")
        If iIdxRDNAME = -1 Then Exit Function
        If Not IsNull(pFeat.Value(iIdxRDNAME)) Then strRDNAME = pFeat.Value(iIdxRDNAME)

        '-----------------------NO_OF_LANE--------------------------
        lIdxNUMLANE = pFeat.Fields.FindField("NO_OF_LANE")
        If lIdxNUMLANE = -1 Then Exit Function
        If Not IsNull(pFeat.Value(lIdxNUMLANE)) Then strNUMLANE = pFeat.Value(lIdxNUMLANE)
        'MsgBox "NO_OF_LANE=" & strNUMLANE
        '-----------------Check Click Point Location------------------------
        Dim new_strxy As String
        Dim NewX As Double, NewY As Double
        new_strxy = strxy
        Dim newPt As IPoint
        Set newPt = MoveToPnt(pPt, pFeat, strNUMLANE)
        If Not newPt Is Nothing Then
            new_strxy = Str$(Format(newPt.X, "######.##")) + "|" + Str$(Format(newPt.Y, "######.##"))
            'MsgBox "MoveToPnt:" & newPt.x & "," & newPt.y
            'If (Not kmFeat Is Nothing) Then
            '    strSTARTPTKM = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
            'End If
        End If
'        MsgBox "new strXY =" & new_strxy
        '--------------------------Calculate KM------------------------
        If (Not m_kmFLayer Is Nothing) Then

            'GetClosestFeature m_pApp, newPt, m_kmFLayer, kmFeat
            'MsgBox kmFeat.Value(kmFeat.Fields.FindField("LOC_DETAIL")) & " |||| " & kmFeat.Value(kmFeat.Fields.FindField("OBJECTID"))
            If (Not kmFeat Is Nothing) Then
                  'Highlight kmfeat, m_kmFLayer, m_pApp.Document

'                  iIdxRDNAME = kmFeat.Fields.FindField("ROADNAME")
'                  If iIdxRDNAME = -1 Then Exit Sub
'                  If Not IsNull(kmFeat.Value(iIdxRDNAME)) Then strRDNAME = kmFeat.Value(iIdxRDNAME)
''                  MsgBox "RoadName=" & strRDNAME
                  lIdxLOCID = kmFeat.Fields.FindField("LOC_CODE") 'Expressway is called LOC_CODE_ID
                  If lIdxLOCID = -1 Then Exit Function
                  If Not IsNull(kmFeat.Value(lIdxLOCID)) Then strLOCCODE = CStr(kmFeat.Value(lIdxLOCID))
'                  MsgBox "LOC_CODE=" & strLOCCODE & "index=" & lIdxLOCID
                  lIdxLOCDETAILS = kmFeat.Fields.FindField("LOC_DETAIL")
                  If lIdxLOCDETAILS = -1 Then Exit Function
                  If Not IsNull(kmFeat.Value(lIdxLOCDETAILS)) Then strLOCDETAILS = kmFeat.Value(lIdxLOCDETAILS)
'                  MsgBox "LOC_DETAIL=" & strLOCDETAILS
                  strSTARTPTKM = CStr(Round(LocatePntKM(newPt, kmFeat), 2))
                  Set pLine = pFeat.Shape
                  'If LocatePntKM(pLine.FromPoint, kmFeat) < LocatePntKM(pLine.ToPoint, kmFeat) Then
                  Dim fpdist As Double, tpdist As Double
                  fpdist = LocatePntKM(pLine.FromPoint, kmFeat)
                  tpdist = LocatePntKM(pLine.ToPoint, kmFeat)
                  'MsgBox "pLine.FromPoint.x=" & pLine.FromPoint.X & ", pLine.FromPoint.y=" & pLine.FromPoint.Y
                  'MsgBox "pLine.ToPoint.x=" & pLine.ToPoint.X & ", pLine.ToPoint.y=" & pLine.ToPoint.Y
'                  MsgBox "Link_id=" & lLinkID & ", fpdist=" & fpdist & ", tpdist=" & tpdist
                  If fpdist < tpdist Then
                       strdir = "1"
                  Else
                       strdir = "2"
                  End If
            Else
                MsgBox "kmFeat Is Nothing"
                strdir = 0  'arterial rd no km mark, no dir
            End If
        End If
        'MsgBox strRDNAME & ": KM=" & strSTARTPTKM

        '----------------------Get Up Node ---------------------------------
        Dim upflag As Boolean, dnflag As Boolean
        Dim pISTable As ITable, pGDTable As ITable
        Dim lIdxNODE As Long, lIdxSHAPELEN As Long
        Dim lFNODEID As Long, lTNODEID As Long

        Dim strUPNODEID As String, strUPNODEDESC As String, strUPNODESITEID As String
        Dim strDISTUPNODE As String, strDISTUPLK As String
        Dim strDNNODEID As String, strDNNODEDESC As String, strDNNODESITEID As String
        Dim dDistToUpLk As Double, dDistToDownLk As Double

        Set pISTable = OpenSDETable("GISDBO.GIS_INTERSECTION")
        Set pGDTable = OpenSDETable("GISDBO.GIS_GLIDE_SITE")

'        MsgBox "step1"
        If pISTable Is Nothing Then Exit Function
'        MsgBox "step2"
        If pGDTable Is Nothing Then Exit Function
'        MsgBox "step3"
        lIdxNODE = pFeat.Fields.FindField("FNODE")
        If lIdxNODE = -1 Then Exit Function
        If Not IsNull(pFeat.Value(lIdxNODE)) Then lFNODEID = pFeat.Value(lIdxNODE)
'        MsgBox "FNODE=" & lFNODEID
        lIdxNODE = pFeat.Fields.FindField("TNODE")
        If lIdxNODE = -1 Then Exit Function
        If Not IsNull(pFeat.Value(lIdxNODE)) Then lTNODEID = pFeat.Value(lIdxNODE)
'        MsgBox "TNODE=" & lTNODEID
        strUPNODEID = ""
        strUPNODEDESC = ""
        strUPNODESITEID = "0" 'change from -1 to 0 to overcome TEM err if there are no site

        dDistToUpLk = 1000 * LocatePntKM(newPt, pFeat)
        'strDISTUPLK = CStr(Format(dDistToUpLink, "#0.0####"))
        strDISTUPLK = CStr(Round(dDistToUpLk, 2))
'        MsgBox "dist= " & dDistToUpLk & "," & strDISTUPLK
        Dim lccflag As Boolean, tmpLink As Long
        Dim tmp_fnid As Long, tmp_tnid As Long
        Dim tmp_rname As String
        tmp_rname = strRDNAME
        tmpLink = lLinkID
        tmp_fnid = lFNODEID
        tmp_tnid = lTNODEID
'        MsgBox "UPnode_artLink=" & tmpLink
        Search_Upnode m_artFLayer, pISTable, pGDTable, tmp_rname, tmpLink, tmp_fnid, tmp_tnid, dDistToUpLk, _
        strUPNODEID, strUPNODEDESC, strUPNODESITEID, strDISTUPNODE, lccflag, upflag
        
        If strUPNODESITEID = "-1" Then strUPNODESITEID = "0"    'Search_Upnode will return -1 if cannot find UP NODE
'        MsgBox "lccflag=" & lccflag & ",siteid=" & strUPNODESITEID
        '----------------------Get Down Node ---------------------------------
        lIdxSHAPELEN = pFeat.Fields.FindField("SHAPE.LEN")
        If lIdxSHAPELEN = -1 Then Exit Function
        dDistToDownLk = 0
        If Not IsNull(pFeat.Value(lIdxSHAPELEN)) Then
           dDistToDownLk = (pFeat.Value(lIdxSHAPELEN)) - 1000 * LocatePntKM(newPt, pFeat)
        End If
        strDNNODEID = ""
        strDNNODEDESC = ""
        strDNNODESITEID = "0"   'change from -1 to 0 to overcome TEM err if there are no site
        Dim lccflag1 As Boolean, tmpLink1 As Long
        tmpLink1 = lLinkID
        Dim tmp_fnid1 As Long, tmp_tnid1 As Long
        Dim tmp_rname1 As String
        tmp_rname1 = strRDNAME
        tmp_fnid1 = lFNODEID
        tmp_tnid1 = lTNODEID
'        MsgBox "Dnnode_artLink=" & tmpLink1
        Search_Dnnode m_artFLayer, pISTable, pGDTable, tmp_rname1, tmpLink1, tmp_fnid1, tmp_tnid1, dDistToDownLk, _
        strDNNODEID, strDNNODEDESC, strDNNODESITEID, lccflag1, dnflag
        
        If strDNNODESITEID = "-1" Then strDNNODESITEID = "0"    'Search_Dnnode will return -1 if cannot find Down NODE
        
        If strLinkType = "0" Then
            iDir = CInt(strdir)
        Else
            iDir = -1
        End If
        
        GetEachDirJuncDetails = Trim(strLinkID) & "|" & Trim(strSTARTPTKM) & "|" & Trim(strNUMLANE) & "|" & Trim(strRDNAME) & "|" & _
                                Trim(strdir) & "|" & Trim(strLOCCODE) & "|" & Trim(strLOCDETAILS) & "|" & _
                                Trim(strUPNODEID) & "|" & Trim(strUPNODEDESC) & "|" & Trim(strUPNODESITEID) & "|" & _
                                Trim(strDNNODEID) & "|" & Trim(strDNNODEDESC) & "|" & Trim(strDNNODESITEID) & "|" & _
                                Trim(strDISTUPNODE) & "|" & Trim(strDISTUPLK)
                                
'        MsgBox "Details: " & GetEachDirJuncDetails
        mflag = True

    Exit Function
ErrHandler:
    MsgBox "Err: " & Err.Description
    GetEachDirJuncDetails = ""
Resume Next
End Function

Private Function ProcessRnameGroup(indesc As String, rname As String) As Boolean
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    Dim roadstr1 As String, roadstr2 As String, namestr As String
    
    ProcessRnameGroup = False
'    MsgBox "indesc=" & indesc & " ||rname=" & rname
    If IsEmpty(indesc) Or indesc = "" Then Exit Function
    gintPos = InStr(indesc, ",")
    If gintPos <= 0 Then    'all cases so far discovered
'    MsgBox "1: " & indesc
       If ChkMultName(indesc) Then  'if true i.e there are more than 1 rd name in the node
'        MsgBox "1: Multiple road name"
            If ChkInvalidRdName(indesc) = False Then
                ProcessRnameGroup = True
            End If
        End If
       Exit Function
    End If
    If IsEmpty(rname) Or rname = "" Then Exit Function
    
    namestr = Trim(Left(indesc, gintPos - 1))
    indesc = Trim(Mid(indesc, gintPos + 1))
    Do While (1)    'this loop will never be called since indesc is always from 1 node
        gintPos = InStr(namestr, rname)
        If gintPos > 0 Then
'        MsgBox "2 : " & namestr
            If ChkMultName(namestr) Then
                If ChkInvalidRdName(namestr) = False Then
                    ProcessRnameGroup = True
                End If
            End If
            Exit Function
        End If
        
        gintPos = InStr(indesc, ",")
        If gintPos <= 0 Then
            namestr = indesc
            gintPos = InStr(namestr, rname)
            If gintPos > 0 Then
'                MsgBox "3 : " & namestr
                If ChkMultName(namestr) Then
                    If ChkInvalidRdName(namestr) = False Then
                        ProcessRnameGroup = True
                    End If
                End If
                Exit Function
            Else
                Exit Function
            End If
        Else
            namestr = Trim(Left(indesc, gintPos - 1))
            indesc = Trim(Mid(indesc, gintPos + 1))
        End If
    Loop
    
    Exit Function
ErrorHandler:
    'MsgBox "Monitor_ProcessRnameGroup: " & Err.Description
    Resume Next
End Function
Private Function ChkMultName_old(strdesc As String) As Boolean
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    Dim roadstr1 As String, roadstr2 As String, namestr As String
    ChkMultName_old = False
    namestr = strdesc
    'MsgBox "strdesc=" & strdesc
    gintPos = InStr(namestr, "/")
    If gintPos <= 0 Then
        ChkMultName_old = True
        Exit Function
    End If
    roadstr1 = Trim(Left(namestr, gintPos - 1))
    roadstr2 = Trim(Mid(namestr, gintPos + 1))
    namestr = roadstr2
    Do While (1)
        gintPos = InStr(namestr, "/")
        If gintPos > 0 Then
            roadstr2 = Trim(Left(namestr, gintPos - 1))
            If roadstr1 <> "" And roadstr2 <> "" And roadstr1 <> roadstr2 Then
                ChkMultName_old = True
                Exit Function
            End If
            roadstr1 = roadstr2
            roadstr2 = Trim(Mid(namestr, gintPos + 1))
            namestr = roadstr2
        Else
            'MsgBox roadstr1 & "|" & roadstr2
            If roadstr1 <> "" And roadstr2 <> "" And roadstr1 <> roadstr2 Then
                ChkMultName_old = True
            Else
                ChkMultName_old = False
            End If
             'MsgBox roadstr1 & "|" & roadstr2 & "," & ChkMultName
            Exit Function
        End If
    Loop
    Exit Function
    
ErrorHandler:
    'MsgBox "Monitor_ChkMultName_old: " & Err.Description
    Resume Next
End Function
Private Function ChkMultName_OLD2(strdesc As String) As Boolean
On Error GoTo ErrorHandler
    Dim gintPos As Integer
    Dim roadstr1 As String, roadstr2 As String, namestr As String
    ChkMultName_OLD2 = False
    namestr = strdesc
    'MsgBox "strdesc=" & strdesc
    gintPos = InStr(namestr, "/")
    If gintPos <= 0 Then
        ChkMultName_OLD2 = True
        Exit Function
    End If
    
    roadstr1 = Trim(Left(namestr, gintPos - 1))
    roadstr2 = Trim(Mid(namestr, gintPos + 1))
    namestr = roadstr2
    gintPos = InStr(namestr, "/")
    
    If gintPos > 0 Then
        
            ChkMultName_OLD2 = True
           
    Else
        'MsgBox roadstr1 & "|" & roadstr2
        If roadstr1 <> "" And roadstr2 <> "" And roadstr1 <> roadstr2 Then
            ChkMultName_OLD2 = True
        Else
            ChkMultName_OLD2 = False
        End If
         'MsgBox roadstr1 & "|" & roadstr2 & "," & ChkMultName
      
    End If
    
    Exit Function
    
ErrorHandler:
    'MsgBox "Monitor_ChkMultName: " & Err.Description
    Resume Next
End Function

Private Function ChkMultName(strdesc As String) As Boolean
On Error GoTo ErrorHandler
    Dim strRdnameArr() As String
    Dim i As Integer
    Dim iarrsize As Integer
    Dim bFoundMultipleRd As Boolean
    
    bFoundMultipleRd = False
    strRdnameArr = Split(strdesc, "/")
    iarrsize = UBound(strRdnameArr)
    
    'compare the 1st road name to the rest, if any other name than return true
    For i = 1 To iarrsize
        If strRdnameArr(0) <> strRdnameArr(i) Then
            bFoundMultipleRd = True
            Exit For
        End If
    Next i

    ChkMultName = bFoundMultipleRd
   
'   MsgBox "ChkMultiName :" & CStr(ChkMultName)
    Exit Function
    
ErrorHandler:
    'MsgBox "Monitor_ChkMultName: " & Err.Description
    Resume Next
End Function

Private Function ChkInvalidRdName(strdesc As String) As Boolean
On Error GoTo ErrorHandler
    Dim strInvalidRdNameArr(0 To 3) As String
    strInvalidRdNameArr(0) = "ACCESS ROAD"
    strInvalidRdNameArr(1) = "UNNAMED ROAD"
    strInvalidRdNameArr(2) = "UN-NAMED ROAD"
    strInvalidRdNameArr(3) = "SERVICE ROAD"
    
    'Dim strRdnameArr() As String
    Dim ipos As Integer
    Dim i As Integer
    Dim iarrsize As Integer
    Dim bFound As Boolean
    
    bFound = False
    
    iarrsize = UBound(strInvalidRdNameArr)
    
    'compare the 1st road name to the rest, if any other name than return true
    For i = 0 To iarrsize
        ipos = InStr(strdesc, strInvalidRdNameArr(i))
        If ipos > 0 Then
'            MsgBox strInvalidRdNameArr(i)
            bFound = True
            Exit For
        End If
    Next i

    ChkInvalidRdName = bFound
   
    Exit Function
    
ErrorHandler:
'    MsgBox "Monitor_ChkInvalidRdName: " & Err.Description
    Resume Next
End Function

Private Function Search_YellowBox(pPoint As IPoint) As Boolean
On Error GoTo EH:
  Dim pMxDoc As IMxDocument
  Set pMxDoc = m_pApp.Document
  Dim pMap As IMap, lLoop As Long
  Dim pFeatureLayer As IFeatureLayer
  Dim pFeat As esriCore.IFeature
  
  Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
  Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
  Dim pFeatureClass As IFeatureClass
  Dim strShapeFieldName As String
  Dim pDisTable As IDisplayTable
  
  Set pMap = pMxDoc.FocusMap
  Search_YellowBox = False
  Set pFeatureLayer = Nothing
  Dim lNum As Long
  lNum = 0
  For lLoop = 0 To pMap.LayerCount - 1
    'MsgBox "layer Name=" & UCase(pMap.Layer(lLoop).Name)
    If UCase(pMap.Layer(lLoop).name) = UCase("junctions") Then
        Dim Player As ILayer
        Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                'MsgBox "SubpLayer Name=" & player.Name
                Dim pcsGpLayer As esriCore.ICompositeLayer
                Set pcsGpLayer = pMap.Layer(lLoop)
                Dim dCount As Long
                For dCount = 0 To pcsGpLayer.Count - 1
                   If UCase(pcsGpLayer.Layer(dCount).name) = UCase("GIS_GLIDE_SITE") Then
                        If Not TypeOf pcsGpLayer.Layer(dCount) Is IFeatureLayer Then Exit Function
                        If pcsGpLayer.Layer(dCount).Visible Then
                            Set pFeatureLayer = pcsGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "Target layer_Name=" & UCase(pcsGpLayer.Layer(dCount).Name)
                            Exit For
                        End If
                   End If
                Next dCount
           End If
    End If
    
    'If lNum = 1 Then
    '    Exit For
    'End If
  Next lLoop
  
  If Not pFeatureLayer Is Nothing Then
    'MsgBox "Find feature you wanted"
    'Set pMouseCursor = New MouseCursor
    'pMouseCursor.SetCursor 2
    'm_pApp.StatusBar.Message(0) = "Retriving Junction Infomation......"
    
    Set pTopo = pPoint
    Set pBufGeom = pTopo.Buffer(30)     'Set the buffer distance to 30 map units

    'Set pBufGeom = pTopo.Buffer(pMxDoc.SearchTolerance * 4)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    Set pDisTable = m_juncFLayer
    Set pFeatureClass = pDisTable.DisplayTable
   
    strShapeFieldName = pFeatureClass.ShapeFieldName
    Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
    pFilter.GeometryField = pFeatureClass.ShapeFieldName
    pFilter.whereClause = "SITE_ID IS NOT NULL"
    
    Set pFeatCursor = pFeatureClass.Search(pFilter, False)
    
    Set pFeat = pFeatCursor.NextFeature
    
    If (Not pFeat Is Nothing) Then Search_YellowBox = True
    
    Set pFilter = Nothing
  End If
  Exit Function
EH:
  'MsgBox "Monitor: Search_YellowBox---- " & Err.Description
  Resume Next
End Function

'------------------------------------------------------------------------------
'Private Sub m_pTimer_Timer_new()
Private Sub m_pTimer_Timer()
On Error GoTo EH
  If m_pX = m_pLastX And m_pY = m_pLastY Then
    ' mouse didn't move
    'Search all loaded Layers-----------------------------
    Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long ', lNum As Long
    Set pDoc = m_pApp.Document
    Set pMap = pDoc.FocusMap
    Set m_pFLayer = Nothing
    Set m_jeFLayer = Nothing
    Set m_pFLayer1 = Nothing
    Set m_tidFLayer = Nothing
    Set m_pFLayer2 = Nothing
    Set m_pFLayer3 = Nothing
    Set m_pFLayer4 = Nothing
    Set m_irFLayer = Nothing
    
    '---- For KPE eqt
    Set m_avmsFLayer = Nothing
    Set m_evmsFLayer = Nothing
    Set m_tvmsFLayer = Nothing
    Set m_ktidFLayer = Nothing
    Set m_tledFLayer = Nothing
    Set m_vslFLayer = Nothing
    Set m_aidcFLayer = Nothing
    Set m_cctcFLayer = Nothing
    Set m_barFLayer = Nothing
    Set m_tfsFLayer = Nothing
    Set m_ersFLayer = Nothing
    '-----For FCT eqt layer's mouse over
    Set m_fctvmsFLayer = Nothing
    Set m_fctnesFLayer = Nothing
    Set m_fctptzFLayer = Nothing
    Set m_fctdetFLayer = Nothing
    
    '*** For EA & PGS VMS - osh
    Set m_EAVMSFLayer = Nothing
    Set m_PGSVMSFLayer = Nothing
    
    ' For EA Det and Surv Cam
    Set m_EADCamFLayer = Nothing
    Set m_EASurvFLayer = Nothing
    '***
    
    '*** For MCE eqt mouse over
    Set m_avmmFLayer = Nothing
    Set m_evmmFLayer = Nothing
    Set m_mvmsFLayer = Nothing
    Set m_tidmFLayer = Nothing
    Set m_vslmFLayer = Nothing
    Set m_tclmFLayer = Nothing
    Set m_midcFLayer = Nothing
    Set m_mcctcFLayer = Nothing
    Set m_barrFLayer = Nothing
    Set m_tfsmFLayer = Nothing
    '***
    
    Set pFeatLayerCol = New Collection
    
    Dim Player As ILayer
    Dim dCount As Long
'    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = "IR_DISPLAY" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "IR EVENTS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_irFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_irFLayer
'                                    lNum = lNum + 1
'                                MsgBox "SubpLayer Name=" & m_pFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "JUNCTIONS" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_GLIDE_SITE" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_pFLayer
'                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '------------------for jeye camera--------------
         If UCase(pMap.Layer(lLoop).name) = "JEYE_CAMERA" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_JE_PTZ_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_jeFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_jeFLayer
'                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '--------------------------for VMS --------------------------------------------
        If UCase(pMap.Layer(lLoop).name) = "VMS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'Dim dCount As Long
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer1 = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_pFLayer1
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_pFLayer1.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_TID_ATTR" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tidFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_tidFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_pFLayer2.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_BSVMS" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_fctvmsFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_fctvmsFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "Name=" & m_fctvmsFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_NLTNES" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_fctnesFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_fctnesFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_fctnesFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ERS_ATTR" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_ersFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_ersFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_ersFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        '*** For MCE full graphic VMS mouse over -- osh
        If UCase(pMap.Layer(lLoop).name) = "MCE_OPEN_VMS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'Dim dCount As Long
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_AVMS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_avmmFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_avmmFLayer
'                                    MsgBox "SubpLayer Name=" & m_avmmFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_EVMS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_evmmFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_evmmFLayer
'                                    MsgBox "SubpLayer Name=" & m_evmmFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_MVMS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_mvmsFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_mvmsFLayer
'                                    MsgBox "SubpLayer Name=" & m_mvmsFLayer.name
                                End If
                            End If
                        End If '
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_TID" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tidmFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_tidmFLayer
'                                    MsgBox "SubpLayer Name=" & m_tidmFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_VSL" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_vslmFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_vslmFLayer
'                                    MsgBox "SubpLayer Name=" & m_vslmFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_TCL" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tclmFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_tclmFLayer
'                                    MsgBox "SubpLayer Name=" & m_tclmFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '*** Other MCE eqt that requires mouse over
        '----------------------For MCE AIDC Camera--------------------------
        If UCase(pMap.Layer(lLoop).name) = "MCE_OPEN_AIDC" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_AIDC" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_midcFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_midcFLayer
                                    'MsgBox "SubpLayer Name=" & m_midcFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '----------------------For MCE CCTC Camera--------------------------
        If UCase(pMap.Layer(lLoop).name) = "MCE_OPEN_CCTC" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_CCTC" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_mcctcFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_mcctcFLayer
                                    'MsgBox "2 SubpLayer Name=" & m_mcctcFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
         '----------------------For MCE BARRIER and TFS--------------------------
        If UCase(pMap.Layer(lLoop).name) = "MCE_OPEN_BARRIER" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_BARRIER" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_barrFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_barrFLayer
                                    'MsgBox "2 SubpLayer Name=" & m_barrFLayer.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_MCE_OPEN_TFS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tfsmFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_tfsmFLayer
                                    'MsgBox "2 SubpLayer Name=" & m_tfsmFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        '*** For EA/PGS VMS mouse over -- osh
        If UCase(pMap.Layer(lLoop).name) = "EA_VMS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'Dim dCount As Long
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EA_VMS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_EAVMSFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_EAVMSFLayer
'                                    lNum = lNum + 1
'                                    MsgBox "SubpLayer Name=" & m_EAVMSFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "PGS_VMS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'Dim dCount As Long
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PGS_VMS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_PGSVMSFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_PGSVMSFLayer
'                                    lNum = lNum + 1
'                                    MsgBox "SubpLayer Name=" & m_PGSVMSFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '******
        
        If UCase(pMap.Layer(lLoop).name) = "SURVEILLANCE_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "GroupLayer_Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PTZ_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer2 = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_pFLayer2
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer_Name=" & m_pFLayer2.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_PTZ" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_fctptzFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_fctptzFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer_Name=" & m_fctptzFLayer.Name
                                End If
                            End If
                        End If
                        '*** EA Surv Cam - osh
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EA_SURV" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_EASurvFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_EASurvFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer_Name=" & m_fctptzFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
                
        If UCase(pMap.Layer(lLoop).name) = "DETECTION_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_FELS_TRAFFIC_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer3 = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_pFLayer3
'                                    lNum = lNum + 1
                                    'MsgBox "2 SubpLayer Name=" & m_pFLayer3.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_CAMERA" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_fctdetFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_fctdetFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer_Name=" & m_fctdetFLayer.Name
                                End If
                            End If
                        End If
                        ' EA Detection camera - osh
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EA_DCAM" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_EADCamFLayer = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_EADCamFLayer
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer_Name=" & m_fctdetFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        If UCase(pMap.Layer(lLoop).name) = "OTHERS" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_SOS_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer4 = pdGpLayer.Layer(dCount)
                                    pFeatLayerCol.Add m_pFLayer4
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        '--------------------------for KPE VMS ---------------------------------------
        If UCase(pMap.Layer(lLoop).name) = "KPE_OPEN_VMS" Then
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "SubpLayer Name=" & player.Name
                If pMap.Layer(lLoop).Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'Dim dCount As Long
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_AVMS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_avmsFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_avmsFLayer.name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_EVMS" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_evmsFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_evmsFLayer.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_TID" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_ktidFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_ktidFLayer.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_TLED" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tledFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_tledFLayer.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_TVMS" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tvmsFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_tvmsFLayer.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_VSL" Then
                           If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_vslFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_vslFLayer.Name
                                End If
                            End If
                        End If
                        
                    Next dCount
                End If
            End If
        End If
        '----------------------For KPE AIDC Camera--------------------------
        If UCase(pMap.Layer(lLoop).name) = "KPE_OPEN_AIDC" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_AIDC" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_aidcFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "SubpLayer Name=" & m_aidcFLayer.name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '----------------------For KPE CCTC Camera--------------------------
        If UCase(pMap.Layer(lLoop).name) = "KPE_OPEN_CCTC" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_CCTC" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_cctcFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "2 SubpLayer Name=" & m_cctcFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
         '----------------------For KPE BARRIER and TFS--------------------------
        If UCase(pMap.Layer(lLoop).name) = "KPE_OPEN_BARRIER" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                'MsgBox "GrouppLayer Name=" & Player.Name
                If pMap.Layer(lLoop).Visible Then
                     Set pdGpLayer = pMap.Layer(lLoop)
                     For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_BARRIER" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_barFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "2 SubpLayer Name=" & m_barFLayer.Name
                                End If
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_TFS" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_tfsFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
                                    'MsgBox "2 SubpLayer Name=" & m_tfsFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        
        'If lNum = 6 Then
        '   Exit For
        'End If
    Next lLoop
    
    'If lNum = 0 Then Exit Sub
    'If the target layer is not found, then unset the tool
    'If m_pFLayer Is Nothing Then
    'If lNum = 0 Then
    ' MsgBox "Could not find target layer."
    ' Set m_pApp.CurrentTool = Nothing
    'Exit Sub
  'End If
  ' Search End-----------------------------------
    m_pTimer.Interval = 0
    Dim pPt As IPoint
    Dim pApp As IMxApplication
    Dim pFeat As IFeature
    Dim pDisTable As IDisplayTable
    Dim pFeatureClass As IFeatureClass
    
    Dim tIndex0 As Long, tIndex1 As Long, tIndex2 As Long, tIndex3 As Long, tIndex As Long
    Dim tIndex4 As Long, tIndex5 As Long, tIndex6 As Long, tIndex7 As Long
    Dim tIndex10 As Long, tIndex11 As Long, tIndex12 As Long, tIndex13 As Long, tIndex18 As Long
    Dim tIndex14 As Long, tIndex15 As Long, tIndex16 As Long, tIndex17 As Long
    Dim lIndex0 As String
    Dim sString0 As String, sString1 As String, sString2 As String, sString7 As String, ewayid As String
    Dim sString3 As String, sString4 As String, sString5 As String, sString6 As String, sString As String
    Dim sString8 As String, sString9
    Dim sString10 As String, sString11 As String, sString12 As String, sString17 As String
    Dim sString13 As String, sString14 As String, sString15 As String, sString16 As String, sString18 As String
    
    Dim pcode1 As String, pcode2 As String, pcode3 As String, pcode4 As String
    Dim pcode5 As String, pcode6 As String, pcode7 As String, pcode8 As String
    Dim pcode9 As String, pcode10 As String
    
    Dim sStrflash As Integer, flash_flag As Boolean
    
    Dim strFlag As String, strmsg As String, strFlash As String
    Dim flag1 As String, flag2 As String, flag3 As String, flag4 As String
    Dim flag5 As String, flag6 As String, flag7 As String, flag8 As String
    Dim flag9 As String, flag10 As String
    Dim flash1 As String, flash2 As String, flash3 As String, flash4 As String
    Dim flash5 As String, flash6 As String, flash7 As String, flash8 As String
    Dim flash9 As String, flash10 As String
    Dim gintPos As Integer
    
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
    
    '----------------Search ClosedFeat by Space----------------------------------------
    Dim pSelected As Collection
    Dim pSelected1 As Collection
    Dim i As Long
    Dim tempFeature As esriCore.IFeature
'    Set pSelected = MouseOver_TotalSelectedFeatures(pDoc, pPt, m_irFLayer, m_jeFLayer, _
'        m_pFLayer, m_pFLayer1, m_pFLayer2, m_pFLayer3, m_pFLayer4, m_fctvmsFLayer, _
'            m_fctptzFLayer, m_fctdetFLayer, m_ersFLayer, m_EAVMSFLayer, m_PGSVMSFLayer, m_EADCamFLayer, m_EASurvFLayer)
'            'osh added m_EAVMSFLayer & m_PGSVMSFLayer to above function call
'    MsgBox "B4 FeatureLayer count : " & pFeatLayerCol.Count
    Set pSelected = MouseOver_TotalSelectedFeaturesByCol(pDoc, pPt, pFeatLayerCol)
'    MsgBox "Feature count " & pSelected.Count
            
    Set pSelected1 = MouseOverKPE_TotalSelectedFeatures(pDoc, pPt, m_avmsFLayer, m_evmsFLayer, m_ktidFLayer, _
        m_tledFLayer, m_tvmsFLayer, m_vslFLayer, m_barFLayer, m_aidcFLayer, m_cctcFLayer, m_tfsFLayer)
        
    If pSelected1.Count > 0 Then
        For i = 1 To pSelected1.Count
          Set tempFeature = pSelected1.item(i)
          pSelected.Add tempFeature
        Next i
    End If
    'MsgBox "pSelected.Count=" & pSelected.Count
    If pSelected.Count = 0 Then Exit Sub
    
    GetClosestFeatureInCol pMap, pSelected, pPt, pFeat
    
    Dim faname As String
    Dim pDS As IDataset
    Set pDS = pFeat.Class
    faname = pDS.name
'    MsgBox "Closest Feat_Class.Name=" & pDS.name
    '------------------For IR MouseOver Display--------------------
    If (Not m_irFLayer Is Nothing) Then
        Set pDisTable = m_irFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_irFLayer.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            'MsgBox "The Feat belongs to IR"
            Call DisableViews
            If gfallback_flag Then
                tIndex0 = pFeat.Fields.FindField("ELS_ID1")
            Else
                tIndex0 = pFeat.Fields.FindField("IR_ID")
            End If
            
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            sString0 = "IR:" & sString0
            ShowIRText sString0
            Exit Sub
        End If
    End If
    '------------------For J'EYE Camera Display--------------------
    If (Not m_jeFLayer Is Nothing) Then
        Set pDisTable = m_jeFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_irFLayer.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            'MsgBox "The Feat belongs to J-EYE Camera"
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("CAMERA_ID")
            
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            ShowIRText sString0
            Exit Sub
        End If
    End If
    '------------------For Junction Display--------------------
    If (Not m_pFLayer Is Nothing) Then
        Set pDisTable = m_pFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            Call DisableViews
                                   
            tIndex1 = pFeat.Fields.FindField("SITE_ID")
            If tIndex1 = -1 Then
                'MsgBox "There is no this field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
            'MsgBox "Index=" & tIndex1 & ",side_id=" & sString1
            ShowJunPlan sString1
            Exit Sub
         End If
    End If
    '---------------------------VMS Layer process------------------------------
    If (Not m_pFLayer1 Is Nothing) Then
        Set pDisTable = m_pFLayer1
        Set pFeatureClass = pDisTable.DisplayTable
       
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            'MsgBox "This feat belongs to VMS"
            Call DisableViews
             
            tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.FLASHING_MODE")
            If tIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(tIndex0)) Then sStrflash = pFeat.Value(tIndex0)
            flash_flag = False
            If sStrflash > 0 Then flash_flag = True
            
            tIndex = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EWAY_CODE")
            If tIndex = -1 Then
                MsgBox "There is no GIS_VMS_ATTR.EWAY_CODE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then ewayid = CStr(pFeat.Value(tIndex))
            'MsgBox "EWAY_CODE=" & ewayid
            tIndex = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TYPE")
            If tIndex = -1 Then
                MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)
            'MsgBox "sString=" & sString
            Select Case sString
                Case "TID":
                    If m_tidFLayer Is Nothing Then Exit Sub   'Confirm TID layer display
                    'MsgBox "show ttd MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "2 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    'MsgBox "1 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & CStr(pFeat.Value(tIndex0)) & " KM"
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = pFeat.Value(tIndex2)
                                        
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = pFeat.Value(tIndex3)
                    'MsgBox "sString3=" & sString3
                    
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2A")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = pFeat.Value(tIndex4)
                                      
                    'tIndex5 = pFeat.Fields.FindField(gdbpath & "PIC_CODE.PIC_FILE_NAME")
                    tIndex5 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.GRAPHIC_CODE")
                    If tIndex5 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex5)) Then
                        'sString5 = gresfilesDir & "graphic_code\" + pFeat.Value(tIndex5)
                        sString5 = CStr(pFeat.Value(tIndex5))
                    Else
                        sString5 = ""
                    End If
                    
                    'MsgBox "sString5=" & sString5
                                       
                    ShowTidText sString0, sString1, sString2, sString3, sString4, sString5, flash_flag
                    
                Case "TTD":
                    'MsgBox "show ttd MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = pFeat.Value(tIndex2)
                                        
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1B")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = pFeat.Value(tIndex3)
                    'MsgBox "sString3=" & sString3
                    
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST1")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = pFeat.Value(tIndex4)
                    tIndex10 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME1")
                    If tIndex10 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex10)) Then sString10 = pFeat.Value(tIndex10)
                    'MsgBox "ds1_len=" & Len(sString4)
                    tIndex13 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST1A")
                    If tIndex13 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex13)) Then sString13 = pFeat.Value(tIndex13)
                   
                    tIndex16 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME1A")
                    If tIndex16 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex16)) Then sString16 = pFeat.Value(tIndex16)
                    'MsgBox "sString4=" & sString4
                    
                    tIndex5 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST2")
                    If tIndex5 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex5)) Then sString5 = pFeat.Value(tIndex5)
                    'MsgBox "s5=" & sString5
                    tIndex11 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME2")
                    If tIndex11 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex11)) Then sString11 = pFeat.Value(tIndex11)
                    'MsgBox "ds2_len=" & Len(sString5)
                    tIndex14 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST2A")
                    If tIndex14 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex14)) Then sString14 = pFeat.Value(tIndex14)
                    'MsgBox "s14=" & sString14
                    tIndex17 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME2A")
                    If tIndex17 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex17)) Then sString17 = pFeat.Value(tIndex17)
                    'MsgBox "sString5=" & sString5
                    
                    tIndex6 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST3")
                    If tIndex6 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex6)) Then sString6 = pFeat.Value(tIndex6)
                    tIndex12 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME3")
                    If tIndex12 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex12)) Then sString12 = pFeat.Value(tIndex12)
                    
                    tIndex15 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DEST3A")
                    If tIndex15 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex15)) Then sString15 = pFeat.Value(tIndex15)
                    tIndex18 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TIME3A")
                    If tIndex18 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex18)) Then sString18 = pFeat.Value(tIndex18)
                    
                    tIndex7 = pFeat.Fields.FindField(gdbpath & "TTD_CONFIG.EWAY_END")
                    If tIndex7 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex7)) Then sString7 = pFeat.Value(tIndex7)
                    'MsgBox "Len1:" & Len(sString4) & ",s1=" & sString4
                    'MsgBox "Len2:" & Len(sString5) & ",s2=" & sString5
                    'MsgBox "Len3:" & Len(sString6) & ",s3=" & sString6
                    'MsgBox sString4 & vbNewLine & sString5 & vbNewLine & sString6
                    'MsgBox "s14=" & sString14
                    ShowTtdText sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7, _
                        sString10, sString11, sString12, sString13, sString14, sString15, sString16, sString17, sString18, flash_flag
                Case "TED":
                    'MsgBox "show ted MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                            Else
                                sString0 = sString0 & vbNewLine & "    South"
                            End If
                        End If
                    End If
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = pFeat.Value(tIndex2)
                                        
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE3")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = pFeat.Value(tIndex3)
                    'MsgBox "sString3=" & sString3
                    
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = pFeat.Value(tIndex4)
                    
                    tIndex10 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2A")
                    If tIndex10 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex10)) Then sString10 = pFeat.Value(tIndex10)
                                        
                    tIndex13 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE3A")
                    If tIndex13 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex13)) Then sString13 = pFeat.Value(tIndex13)
                     
                    ShowTedText sString0, sString1, sString2, sString3, sString4, sString10, sString13, flash_flag
                
                Case "TMD":
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
                    'MsgBox "sString1=" & sString1
                    tIndex2 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE1A")
                    If tIndex2 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex2)) Then sString2 = pFeat.Value(tIndex2)
                                       
                    tIndex3 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2")
                    If tIndex3 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex3)) Then sString3 = pFeat.Value(tIndex3)
                    'MsgBox "sString3=" & sString3
                                        
                    tIndex4 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.LINE2A")
                    If tIndex4 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex4)) Then sString4 = pFeat.Value(tIndex4)
                                      
                    'tIndex5 = pFeat.Fields.FindField(gdbpath & "PIC_CODE.PIC_FILE_NAME")
                    tIndex5 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.GRAPHIC_CODE")
                    If tIndex5 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex5)) Then
                        'sString5 = gresfilesDir & "graphic_code\" + pFeat.Value(tIndex5)
                        sString5 = CStr(pFeat.Value(tIndex5))
                    Else
                        sString5 = ""
                    End If
                    'MsgBox "sString5=" & sString5
                    ShowTmdText sString0, sString1, sString2, sString3, sString4, sString5, flash_flag
                    
                Case "TSD":
                    'MsgBox "show ttd MessageTip"
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                                        
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DIR")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then
                        If ewayid = 0 Or ewayid = 1 Or ewayid = 5 Then
                           If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    North"
                           Else
                                sString0 = sString0 & vbNewLine & "    South"
                           End If
                        Else
                            If pFeat.Value(tIndex0) = 1 Then
                                sString0 = sString0 & vbNewLine & "    West"
                            Else
                                sString0 = sString0 & vbNewLine & "    East"
                            End If
                        End If
                    End If
                    
                    'MsgBox "1 sString0=" & sString0
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.DST_KM")
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & CStr(pFeat.Value(tIndex0)) & " KM"
                    'MsgBox "2 sString0=" & sString0
                    
                    'tIndex1 = pFeat.Fields.FindField(gdbpath & "PIC_CODE.PIC_FILE_NAME")
                    tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.GRAPHIC_CODE")
                    If tIndex1 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex1)) Then
                        'sString1 = gresfilesDir & "graphic_code\" + pFeat.Value(tIndex1)
                        sString1 = CStr(pFeat.Value(tIndex1))
                    Else
                        sString1 = ""
                    End If
                    'MsgBox "sString1=" & sString1
                    ShowTsdText sString0, sString1, flash_flag
                Case "TIP", "TEP", "TTP", "TSP", "TIC":
                    tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
                    'MsgBox "tIndex0" & tIndex0
                    If tIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
                    'MsgBox "1 sString0=" & sString0
                    ShowFullGraphicVMSMsg sString, sString0, ".emf"
                    
            End Select
            Exit Sub
        End If
    End If
    
    '*** For MCE full graphic VMS Msg Display
    If (Not m_avmmFLayer Is Nothing) Or (Not m_evmmFLayer Is Nothing) Or (Not m_mvmsFLayer Is Nothing) _
        Or (Not m_tidmFLayer Is Nothing) Then
        Set pDisTable = m_avmmFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer3.FeatureClass
        Set pDS = pFeatureClass
        If faname = pDS.name Then
            Call DisableViews
            tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_MCE_OPEN_TDS.EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            Else
                sString0 = pFeat.Value(tIndex0)
            End If
            
            tIndex1 = pFeat.Fields.FindField(gisdbpath & "GIS_MCE_OPEN_TDS.EQT_TYPE") 'Equip type
            If tIndex1 = -1 Then
                Exit Sub
            Else
                sString1 = pFeat.Value(tIndex1)
            End If
            'MsgBox sString0
'            ShowEAPGSVMSMsg sString1, sString0
            ShowFullGraphicVMSMsg sString1, sString0, ".bmp"
            Exit Sub
        End If
    End If
    
    '*** For EA & PGS VMS Msg Display
    If (Not m_EAVMSFLayer Is Nothing) Then
        Set pDisTable = m_EAVMSFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer3.FeatureClass
        Set pDS = pFeatureClass
        If faname = pDS.name Then
            Call DisableViews
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            Else
                sString0 = pFeat.Value(tIndex0)
            End If
            
            tIndex1 = pFeat.Fields.FindField("TYPE") 'Equip type
            If tIndex1 = -1 Then
                Exit Sub
            Else
                sString1 = pFeat.Value(tIndex1)
            End If
            'MsgBox sString0
'            ShowEAPGSVMSMsg sString1, sString0
            'ShowFullGraphicVMSMsg sString1, sString0 & ".bmp"
            ShowFullGraphicVMSMsg sString1, sString0, ".emf"
            Exit Sub
        End If
    End If
    
    If (Not m_PGSVMSFLayer Is Nothing) Then
        Set pDisTable = m_PGSVMSFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer3.FeatureClass
        Set pDS = pFeatureClass
        If faname = pDS.name Then
            Call DisableViews
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            Else
                sString0 = pFeat.Value(tIndex0)
            End If
            tIndex1 = pFeat.Fields.FindField("TYPE") 'Equip type
            If tIndex1 = -1 Then
                Exit Sub
            Else
                sString1 = pFeat.Value(tIndex1)
            End If
'            ShowEAPGSVMSMsg sString1, sString0
            'ShowFullGraphicVMSMsg sString1, sString0 & ".bmp"
            ShowFullGraphicVMSMsg sString1, sString0, ".emf"
            Exit Sub
        End If
    End If
    
    
    '*** For EA DET & Surv Cam (Surv & det cam are in the same shapefile) - osh
    If (Not m_EADCamFLayer Is Nothing) Then
        Set pDisTable = m_EADCamFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer3.FeatureClass
        Set pDS = pFeatureClass
        If faname = pDS.name Then
            Call DisableViews
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)

            ShowDecText sString0
            Exit Sub
        End If
    End If
    If (Not m_EASurvFLayer Is Nothing) Then
        Set pDisTable = m_EASurvFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer3.FeatureClass
        Set pDS = pFeatureClass
        If faname = pDS.name Then
            Call DisableViews
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)

            ShowDecText sString0
            Exit Sub
        End If
    End If
    '***
    '------------------For SURVEILLANCE_CAMERA Display--------------------
    If (Not m_pFLayer2 Is Nothing) Then
        Set pDisTable = m_pFLayer2
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer2.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            'MsgBox "This feat belongs to SURVEILLANCE_CAMERA"
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
    
            ShowPtzText sString0
            Exit Sub
        End If
    End If
    '------------------For DETECTION_CAMERA Display--------------------
    If (Not m_pFLayer3 Is Nothing) Then
        Set pDisTable = m_pFLayer3
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer3.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            tIndex1 = pFeat.Fields.FindField("EQT_TYPE")
            If tIndex1 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = CStr(pFeat.Value(tIndex1))
            
            If sString1 = "det" Or sString1 = "vtr" Or sString1 = "dtt" Then
                Call DisableViews
                tIndex0 = pFeat.Fields.FindField("EQT_ID")
                If tIndex0 = -1 Then
                    Exit Sub
                End If
                If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
                'MsgBox "eqt_id=" & sString0
                tIndex0 = pFeat.Fields.FindField("LOC_DESC")
                If tIndex0 = -1 Then
                    'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                    Exit Sub
                End If
                If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
                'MsgBox "Msg=" & sString0
        
                ShowDecText sString0
                Exit Sub
            End If
        End If
    End If
    
    '------------------For SOS Display--------------------
    If (Not m_pFLayer4 Is Nothing) Then
        Set pDisTable = m_pFLayer4
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer4.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
    
            ShowSosText sString0
            Exit Sub
        End If
    End If
    '---------------------------For KPE OPEN AVMS ALL MESSAGE DISPLAY---------------------------
    If (Not m_avmsFLayer Is Nothing) Then
         Set pDisTable = m_avmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         If faname = pDS.name Then
            'MsgBox "This feat belongs to VMS"
            Call DisableViews
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString1
            
             lIndex0 = pFeat.Fields.FindField("MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
            If IsNull(sString2) Or Trim(sString2) = "" Then
             Display_VMSMsgView 3, False, sString0, sString1
            Else
             lIndex0 = pFeat.Fields.FindField("MSG03")
             If lIndex0 = -1 Then Exit Sub
             If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString3
             If IsNull(sString3) Or Trim(sString3) = "" Then
                Display_VMSMsgView 3, False, sString0, sString1, sString2
             Else
              lIndex0 = pFeat.Fields.FindField("MSG04")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
              'MsgBox "eqt_id=" & sString4
              If IsNull(sString4) Or Trim(sString4) = "" Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3
              Else
                lIndex0 = pFeat.Fields.FindField("MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                If IsNull(sString5) Or Trim(sString5) = "" Then
                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField("MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    If IsNull(sString6) Or Trim(sString6) = "" Then
                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField("MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        If IsNull(sString7) Or Trim(sString7) = "" Then
                            Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField("MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            If IsNull(sString8) Or Trim(sString8) = "" Then
                                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField("MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                If IsNull(sString9) Or Trim(sString9) = "" Then
                                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField("MSG10")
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
             End If
            End If
            'MsgBox "before Flash"
           
            Exit Sub
        End If
    End If
    '------------------For FCT PTZ Camera Display--------------------
    If (Not m_fctptzFLayer Is Nothing) Then
        Set pDisTable = m_fctptzFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        Set pDS = pFeatureClass
        'MsgBox "faname=" & faname
        'MsgBox "pDS.name=" & pDS.name
        If faname = pDS.name Then
            'MsgBox "This feat belongs to SURVEILLANCE_CAMERA"
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowNESNLTSText_FCT sString0
            Exit Sub
        End If
    End If
    '------------------For FCT DETECTION Camera Display--------------------
    If (Not m_fctdetFLayer Is Nothing) Then
        Set pDisTable = m_fctdetFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            'MsgBox "This feat belongs to SURVEILLANCE_CAMERA"
            Call DisableViews
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowNESNLTSText_FCT sString0
            Exit Sub
        End If
    End If
    '---------------------------For FCT OPEN VMS ALL MESSAGE DISPLAY---------------------
    If (Not m_fctvmsFLayer Is Nothing) Then
         Set pDisTable = m_fctvmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "faname=" & faname
         'MsgBox "pDS.name=" & pDS.name
         If faname = pDS.name Then
            'MsgBox "This feat belongs to FCT VMS"
            Call DisableViews
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
             tIndex = pFeat.Fields.FindField("TYPE")
            If tIndex = -1 Then
                MsgBox "There is no GIS_ST_FCT_VMS.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)
            'MsgBox "sString=" & sString
            If sString = "NLT" Or sString = "NES" Then
                If m_fctnesFLayer Is Nothing Then Exit Sub   'Confirm NLTS & NES layer display
                tIndex0 = pFeat.Fields.FindField("LOC_DESC")
                If tIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
                'MsgBox "sString0=" & sString0
                ShowNESNLTSText_FCT sString0
                Exit Sub
            End If
            '----------------For FCT TMD & AVMS---------------------------------
            lIndex0 = pFeat.Fields.FindField("PAGE_FLAG")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then strFlag = pFeat.Value(lIndex0)
            'MsgBox "strFlag=" & strFlag
             lIndex0 = pFeat.Fields.FindField("PAGE_MSG")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then strmsg = pFeat.Value(lIndex0)
            'MsgBox "strMsg=" & strmsg
             lIndex0 = pFeat.Fields.FindField("FLASH_MODE")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then strFlash = pFeat.Value(lIndex0)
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
            If flag1 = "" Then Exit Sub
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
            If flag2 = "" Then
                If sString = "BVMS" Then
                        Display_VMSMsgPic_FCT "BVMS", True, pcode1
                        Display_VMSMsgView_FCT 3, True, sString0, sString1
                ElseIf sString = "SVMS" Then
                        Display_VMSMsgPic_FCT "SVMS", False, pcode1
                        Display_VMSMsgView_FCT 3, False, sString0, sString1
                End If
                Display_VMSMsgFlash flash1
                Exit Sub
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
            If flag3 = "" Then
                If sString = "BVMS" Then
                        Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2
                        Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2
                ElseIf sString = "SVMS" Then
                        Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2
                        Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2
                End If
                Display_VMSMsgFlash flash1, flash2
                Exit Sub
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3
                End If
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4
                End If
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4, pcode5
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4, sString5
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4, pcode5
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4, sString5
                End If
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                End If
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                End If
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8
                End If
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
                If sString = "BVMS" Then
                    Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                    Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8, sString9
                ElseIf sString = "SVMS" Then
                    Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                    Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                    sString6, sString7, sString8, sString9
                End If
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
            If sString = "BVMS" Then
                Display_VMSMsgPic_FCT "BVMS", True, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                Display_VMSMsgView_FCT 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                sString6, sString7, sString8, sString9, sString10
            ElseIf sString = "SVMS" Then
                Display_VMSMsgPic_FCT "SVMS", False, pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                Display_VMSMsgView_FCT 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                sString6, sString7, sString8, sString9, sString10
            End If
            Display_VMSMsgFlash flash1, flash2, flash3, flash4, flash5, flash6, flash7, flash8, flash9, flash10
            Exit Sub
        End If
    End If
     '---------------------------For KPE Open TVMS ALL MESSAGE DISPLAY-----------------------
    If (Not m_tvmsFLayer Is Nothing) Then
         Set pDisTable = m_tvmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call DisableViews
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "msg01=" & sString1
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE1")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
            
            lIndex0 = pFeat.Fields.FindField("MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE2")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode2 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode2
            If (IsNull(sString2) Or Trim(sString2) = "") And (IsNull(pcode2) Or CInt(pcode2) <= 0) Then
                Display_VMSMsgPic_atCenter pcode1
                Display_VMSMsgView 2, True, sString0, sString1
            Else
             lIndex0 = pFeat.Fields.FindField("MSG03")
             If lIndex0 = -1 Then Exit Sub
             If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
             'MsgBox "Page3=" & sString3
             lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE3")
             If lIndex0 = -1 Then Exit Sub
             If Not IsNull(pFeat.Value(lIndex0)) Then pcode3 = CStr(pFeat.Value(lIndex0))
             'MsgBox "code_id=" & pcode3
             If (IsNull(sString3) Or Trim(sString3) = "") And (IsNull(pcode3) Or CInt(pcode3) <= 0) Then
                Display_VMSMsgPic_atCenter pcode1, pcode2
                Display_VMSMsgView 2, True, sString0, sString1, sString2
             Else
              lIndex0 = pFeat.Fields.FindField("MSG04")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
              'MsgBox "eqt_id=" & sString4
              lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE4")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then pcode4 = CStr(pFeat.Value(lIndex0))
              'MsgBox "eqt_id=" & pcode4
              If (IsNull(sString4) Or Trim(sString4) = "") And (IsNull(pcode4) Or CInt(pcode4) <= 0) Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3
                Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3
              Else
                lIndex0 = pFeat.Fields.FindField("MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE5")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then pcode5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & pcode5
                
                If (IsNull(sString5) Or Trim(sString5) = "") And (IsNull(pcode5) Or CInt(pcode5) <= 0) Then
                    Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField("MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE6")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & pcode6
                    If (IsNull(sString6) Or Trim(sString6) = "") And (IsNull(pcode6) Or CInt(pcode6) <= 0) Then
                        Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4, pcode5
                        Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField("MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE7")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then pcode7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & pcode7
                        If (IsNull(sString7) Or Trim(sString7) = "") And (IsNull(pcode7) Or CInt(pcode7) <= 0) Then
                            Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                            Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField("MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE8")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then pcode8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & pcode8
                            If (IsNull(sString8) Or Trim(sString8) = "") And (IsNull(pcode8) Or CInt(pcode8) <= 0) Then
                                Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                                Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField("MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE9")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then pcode9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & pcode9
                                If (IsNull(sString9) Or Trim(sString9) = "") And (IsNull(pcode9) Or CInt(pcode9) <= 0) Then
                                    Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                    Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField("MSG10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & sString10
                                    lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & pcode10
                                    If (IsNull(sString10) Or Trim(sString10) = "") And (IsNull(pcode10) Or CInt(pcode10) <= 0) Then
                                        Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9
                                        Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9
                                    Else
                                        Display_VMSMsgPic_atCenter pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8, pcode9, pcode10
                                        Display_VMSMsgView 2, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                            sString6, sString7, sString8, sString9, sString10
                                    End If
                                End If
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
    '---------------------------For KPE OPEN EVMS ALL MESSAGE DISPLAY----------------------------
    If (Not m_evmsFLayer Is Nothing) Then
         Set pDisTable = m_evmsFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         If faname = pDS.name Then
            'MsgBox "This feat belongs to VMS"
           Call DisableViews
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString1
             lIndex0 = pFeat.Fields.FindField("MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
            If IsNull(sString2) Or Trim(sString2) = "" Then
                Display_VMSMsgView 3, False, sString0, sString1
            Else
             lIndex0 = pFeat.Fields.FindField("MSG03")
             If lIndex0 = -1 Then Exit Sub
             If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
             'MsgBox "eqt_id=" & sString3
             If IsNull(sString3) Or Trim(sString3) = "" Then
                'MsgBox "String3 is null"
                Display_VMSMsgView 3, False, sString0, sString1, sString2
             Else
              lIndex0 = pFeat.Fields.FindField("MSG04")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
              'MsgBox "eqt_id=" & sString4
              If IsNull(sString4) Or Trim(sString4) = "" Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3
              Else
                lIndex0 = pFeat.Fields.FindField("MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                If IsNull(sString5) Or Trim(sString5) = "" Then
                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField("MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    If IsNull(sString6) Or Trim(sString6) = "" Then
                        Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField("MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        If IsNull(sString7) Or Trim(sString7) = "" Then
                            Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField("MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            If IsNull(sString8) Or Trim(sString8) = "" Then
                                Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField("MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                If IsNull(sString9) Or Trim(sString9) = "" Then
                                    Display_VMSMsgView 3, False, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField("MSG10")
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
             End If
            End If
            Exit Sub
        End If
    End If
        
    '---------------------------For KPE OPEN TID ALL MESSAGE DISPLAY----------------------------
    If (Not m_ktidFLayer Is Nothing) Then
         Set pDisTable = m_ktidFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call DisableViews
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "GIS_KPE_TUN_AVMS.EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("MSG01")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "msg01=" & sString1
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE1")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
            
            lIndex0 = pFeat.Fields.FindField("MSG02")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "eqt_id=" & sString2
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE2")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode2 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode2
            If (IsNull(sString2) Or Trim(sString2) = "") And (IsNull(pcode2) Or CInt(pcode2) <= 0) Then
                Display_VMSMsgPic pcode1
                Display_VMSMsgView 3, True, sString0, sString1
            Else
             lIndex0 = pFeat.Fields.FindField("MSG03")
             If lIndex0 = -1 Then Exit Sub
             If Not IsNull(pFeat.Value(lIndex0)) Then sString3 = pFeat.Value(lIndex0)
             'MsgBox "Page3=" & sString3
             lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE3")
             If lIndex0 = -1 Then Exit Sub
             If Not IsNull(pFeat.Value(lIndex0)) Then pcode3 = CStr(pFeat.Value(lIndex0))
             'MsgBox "code_id=" & pcode3
             If (IsNull(sString3) Or Trim(sString3) = "") And (IsNull(pcode3) Or CInt(pcode3) <= 0) Then
                Display_VMSMsgPic pcode1, pcode2
                Display_VMSMsgView 3, True, sString0, sString1, sString2
             Else
              lIndex0 = pFeat.Fields.FindField("MSG04")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then sString4 = pFeat.Value(lIndex0)
              'MsgBox "eqt_id=" & sString4
              lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE4")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then pcode4 = CStr(pFeat.Value(lIndex0))
              'MsgBox "eqt_id=" & pcode4
              If (IsNull(sString4) Or Trim(sString4) = "") And (IsNull(pcode4) Or CInt(pcode4) <= 0) Then
                'MsgBox "sString4 is null or empty"
                Display_VMSMsgPic pcode1, pcode2, pcode3
                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3
              Else
                lIndex0 = pFeat.Fields.FindField("MSG05")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then sString5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & sString5
                lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE5")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then pcode5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & pcode5
                
                If (IsNull(sString5) Or Trim(sString5) = "") And (IsNull(pcode5) Or CInt(pcode5) <= 0) Then
                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4
                Else
                    lIndex0 = pFeat.Fields.FindField("MSG06")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then sString6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & sString6
                    lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE6")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & pcode6
                    If (IsNull(sString6) Or Trim(sString6) = "") And (IsNull(pcode6) Or CInt(pcode6) <= 0) Then
                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5
                        Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5
                    Else
                        lIndex0 = pFeat.Fields.FindField("MSG07")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then sString7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & sString7
                        lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE7")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then pcode7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & pcode7
                        If (IsNull(sString7) Or Trim(sString7) = "") And (IsNull(pcode7) Or CInt(pcode7) <= 0) Then
                            Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                            Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6
                        Else
                            lIndex0 = pFeat.Fields.FindField("MSG08")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then sString8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & sString8
                            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE8")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then pcode8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & pcode8
                            If (IsNull(sString8) Or Trim(sString8) = "") And (IsNull(pcode8) Or CInt(pcode8) <= 0) Then
                                Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                                Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, sString6, sString7
                            Else
                                lIndex0 = pFeat.Fields.FindField("MSG09")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then sString9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & sString9
                                lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE9")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then pcode9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & pcode9
                                If (IsNull(sString9) Or Trim(sString9) = "") And (IsNull(pcode9) Or CInt(pcode9) <= 0) Then
                                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                    Display_VMSMsgView 3, True, sString0, sString1, sString2, sString3, sString4, sString5, _
                                        sString6, sString7, sString8
                                Else
                                    lIndex0 = pFeat.Fields.FindField("MSG10")
                                    If lIndex0 = -1 Then Exit Sub
                                    If Not IsNull(pFeat.Value(lIndex0)) Then sString10 = CStr(pFeat.Value(lIndex0))
                                    'MsgBox "eqt_id=" & sString10
                                    lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE10")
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
             End If
            End If
            Exit Sub
        End If
    End If
    '---------------------------For KPE/MCE Open VSL ALL Picture DISPLAY-----------------------
    If (Not m_vslFLayer Is Nothing) Or (Not m_vslmFLayer Is Nothing) Then
         If (Not m_vslFLayer Is Nothing) Then
            Set pDisTable = m_vslFLayer
         Else
            Set pDisTable = m_vslmFLayer
         End If
         'Featureclass/SDE table name is the same one for KPE and MCE
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            Call DisableViews
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & gisdbpath & "EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE1")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE2")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then pcode2 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & pcode2
            If IsNull(pcode2) Or CInt(pcode2) <= 0 Then
                Display_VMSMsgPic pcode1
                Display_VMSMsgView 0, True, sString0, ""
            Else
              lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE3")
              If lIndex0 = -1 Then Exit Sub
              If Not IsNull(pFeat.Value(lIndex0)) Then pcode3 = CStr(pFeat.Value(lIndex0))
              'MsgBox "code_id=" & pcode3
              If IsNull(pcode3) Or CInt(pcode3) <= 0 Then
                Display_VMSMsgPic pcode1, pcode2
                Display_VMSMsgView 0, True, sString0, "", ""
              Else
               lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE4")
               If lIndex0 = -1 Then Exit Sub
               If Not IsNull(pFeat.Value(lIndex0)) Then pcode4 = CStr(pFeat.Value(lIndex0))
               'MsgBox "eqt_id=" & pcode4
               If IsNull(pcode4) Or CInt(pcode4) <= 0 Then
                  Display_VMSMsgPic pcode1, pcode2, pcode3
                  Display_VMSMsgView 0, True, sString0, "", "", ""
                
               Else
                lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE5")
                If lIndex0 = -1 Then Exit Sub
                If Not IsNull(pFeat.Value(lIndex0)) Then pcode5 = CStr(pFeat.Value(lIndex0))
                'MsgBox "eqt_id=" & pcode5
                
                If IsNull(pcode5) Or CInt(pcode5) <= 0 Then
                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4
                    Display_VMSMsgView 0, True, sString0, "", "", "", ""
                Else
                    lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE6")
                    If lIndex0 = -1 Then Exit Sub
                    If Not IsNull(pFeat.Value(lIndex0)) Then pcode6 = CStr(pFeat.Value(lIndex0))
                    'MsgBox "eqt_id=" & pcode6
                    If IsNull(pcode6) Or CInt(pcode6) <= 0 Then
                        Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5
                        Display_VMSMsgView 0, True, sString0, "", "", "", "", ""
                    Else
                        lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE7")
                        If lIndex0 = -1 Then Exit Sub
                        If Not IsNull(pFeat.Value(lIndex0)) Then pcode7 = CStr(pFeat.Value(lIndex0))
                        'MsgBox "eqt_id=" & pcode7
                        If IsNull(pcode7) Or CInt(pcode7) <= 0 Then
                            Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6
                            Display_VMSMsgView 0, True, sString0, "", "", "", "", "", ""
                        Else
                            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE8")
                            If lIndex0 = -1 Then Exit Sub
                            If Not IsNull(pFeat.Value(lIndex0)) Then pcode8 = CStr(pFeat.Value(lIndex0))
                            'MsgBox "eqt_id=" & pcode8
                            If IsNull(pcode8) Or CInt(pcode8) <= 0 Then
                                Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7
                                Display_VMSMsgView 0, True, sString0, "", "", "", "", "", "", ""
                            Else
                                lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE9")
                                If lIndex0 = -1 Then Exit Sub
                                If Not IsNull(pFeat.Value(lIndex0)) Then pcode9 = CStr(pFeat.Value(lIndex0))
                                'MsgBox "eqt_id=" & pcode9
                                If IsNull(pcode9) Or CInt(pcode9) <= 0 Then
                                    Display_VMSMsgPic pcode1, pcode2, pcode3, pcode4, pcode5, pcode6, pcode7, pcode8
                                    Display_VMSMsgView 0, True, sString0, "", "", "", "", "", "", "", ""
                                Else
                                    lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE10")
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
             End If
            End If
            Exit Sub
        End If
    End If
    '---------------------------For KPE/MCE OPEN TLED/TCL ALL MESSAGE DISPLAY----------------------------
    If (Not m_tledFLayer Is Nothing) Or (Not m_tclmFLayer Is Nothing) Then
         If (Not m_tledFLayer Is Nothing) Then
            Set pDisTable = m_tledFLayer
         Else
            Set pDisTable = m_tclmFLayer
         End If
         
         'Featureclass/SDE table name is the same one for KPE and MCE
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TLED"
            Call DisableViews
'            lIndex0 = pFeat.Fields.FindField("EQT_ON")
'            If lIndex0 = -1 Then
'                'MsgBox "Can't find a field name=" & "EQT_ON"
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
'            If sString0 = "0" Then Exit Sub     'means TLED is off, so close msg display
            
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                'MsgBox "Can't find a field name=" & "EQT_ID"
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex0 = pFeat.Fields.FindField("TEXT_LINE")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString1 = pFeat.Value(lIndex0)
            'MsgBox "msg01=" & sString1
            lIndex0 = pFeat.Fields.FindField("EQT_ON")
            If lIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(lIndex0)) Then sString2 = pFeat.Value(lIndex0)
            'MsgBox "msg01=" & sString2
            pcode1 = gresfilesDir & "graphic_code\"             'Changed on 27/12/2007
            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE")
            If lIndex0 = -1 Then Exit Sub
            If (pFeat.Value(lIndex0)) = 63 Then
                If Trim(sString2) = "0" Then
                    pcode1 = pcode1 & "kpe_tled_arrowoff.bmp"
                Else
                    pcode1 = pcode1 & "kpe_tled_arrow.bmp"
                End If
                ResizePicture_KPE pcode1, m_kPicture1
            ElseIf (pFeat.Value(lIndex0)) = 64 Then
                If Trim(sString2) = "0" Then
                    pcode1 = pcode1 & "kpe_tled_arrow_rightoff.bmp"
                Else
                    pcode1 = pcode1 & "kpe_tled_arrow_right.bmp"
                End If
                ResizePicture_KPE pcode1, m_kPicture1, 2
            Else
                pcode1 = pcode1 & "kpe_tled_arrow.bmp"
                ResizePicture_KPE pcode1, m_kPicture1
            End If
'            lIndex0 = pFeat.Fields.FindField("GRAPHIC_CODE")
'            If lIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(lIndex0)) Then pcode1 = CStr(pFeat.Value(lIndex0))
            'MsgBox "code_id1=" & pcode1
       
            'ResizePicture_KPE pcode1, m_kPicture1, 2
           'Display_VMSMsgPic pcode1
            Display_VMSMsgView 1, True, sString0, sString1
            'Reset display timer so change text color
            m_dispTimer.Interval = 0
            m_kPicture1.Visible = False
            If Trim(sString2) = "0" Then
                frmkpevms.render_vmstext1lineColor True, sString1
            End If
            m_kPicture1.Visible = True
            m_dispTimer.Interval = 500
            Exit Sub
         End If
    End If
    '---------------------------For KPE/MCE OPEN AIDC Camera DISPLAY----------------------------
    If (Not m_aidcFLayer Is Nothing) Or (Not m_midcFLayer Is Nothing) Then
        If (Not m_aidcFLayer Is Nothing) Then
            Set pDisTable = m_aidcFLayer
        Else
            Set pDisTable = m_midcFLayer
        End If
         
         'Featureclass/SDE table name is the same one for KPE and MCE
         
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
'         MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to AIDC"
            
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowKPE_CameraText sString0
            Exit Sub
         End If
    End If
    '---------------------------For KPE/MCE OPEN CCTC Camera DISPLAY----------------------------
    If (Not m_cctcFLayer Is Nothing) Or (Not m_mcctcFLayer Is Nothing) Then
        If (Not m_cctcFLayer Is Nothing) Then
            Set pDisTable = m_cctcFLayer
        Else
            Set pDisTable = m_mcctcFLayer
        End If
         'Featureclass/SDE table name is the same one for KPE and MCE
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowKPE_CameraText sString0
            Exit Sub
         End If
    End If
    '---------------------------For KPE/MCE OPEN BARRIER DISPLAY----------------------------
    If (Not m_barFLayer Is Nothing) Or (Not m_barrFLayer Is Nothing) Then
         If (Not m_barFLayer Is Nothing) Then
            Set pDisTable = m_barFLayer
         Else
            Set pDisTable = m_barrFLayer
         End If
         'Featureclass/SDE table name is the same one for KPE and MCE
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowKPE_CameraText sString0
            Exit Sub
         End If
    End If
    '---------------------------For KPE/MCE OPEN TFS DISPLAY----------------------------
    If (Not m_tfsFLayer Is Nothing) Or (Not m_tfsmFLayer Is Nothing) Then
         If (Not m_tfsFLayer Is Nothing) Then
            Set pDisTable = m_tfsFLayer
         Else
            Set pDisTable = m_tfsmFLayer
         End If
         'Featureclass/SDE table name is the same one for KPE and MCE
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowKPE_CameraText sString0
            Exit Sub
         End If
    End If
    '---------------------------For OPEN ERS DISPLAY----------------------------
    If (Not m_ersFLayer Is Nothing) Then
         Set pDisTable = m_ersFLayer
         Set pFeatureClass = pDisTable.DisplayTable
         Set pDS = pFeatureClass
         'MsgBox "ldatset.name=" & pDS.name
         'MsgBox "fname=" & faname
         If faname = pDS.name Then
            'MsgBox "This feat belongs to TVMS"
            
            Call DisableViews
                        
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("LOC_DESC")
            If tIndex0 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = sString0 & "/" & pFeat.Value(tIndex0)
            'MsgBox "Msg=" & sString0
            ShowNESNLTSText_FCT sString0
            Exit Sub
         End If
    End If
    
  Else ' start over at the current location
    m_pLastX = m_pX
    m_pLastY = m_pY
  End If
  
  Exit Sub
  
EH:
  'MsgBox "Monitor_m_pTimer_Timer_new: " & Err.Description
  Resume Next
End Sub

Private Function MouseOver_TotalSelectedFeaturesByCol(pDoc As IMxDocument, pPt As IPoint, colFLayer As Collection) As Collection
'Put all visible Feature Layer into collection instead of each as a parameter

On Error GoTo ErrHandler
    Dim pMap As IMap
    Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor
    Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry
    Dim pDisTable As IDisplayTable
    Dim pFeatureClass As IFeatureClass
    Dim strShapeFieldName As String
    Dim pFeature As IFeature
    Dim pFeatures As Collection
     
    Dim pFeatLayer As IFeatureLayer
    Dim i As Integer
    
    Set pMap = pDoc.FocusMap
    Set pTopo = pPt
    Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
    Set pFilter = New SpatialFilter
    Set pFilter.Geometry = pBufGeom
    pFilter.SpatialRel = esriSpatialRelIntersects
    
    Set pFeatures = New Collection

    'Check through collection of visible feature layer
'    MsgBox "Layer count " & colFLayer.Count
    If colFLayer.Count > 0 Then
        For i = 0 To colFLayer.Count
            Set pFeatLayer = colFLayer.item(i)
            If Not pFeatLayer Is Nothing Then
                If (UCase(pFeatLayer.name) = "GIS_PTZ_ATTR") Or (UCase(pFeatLayer.name) = "GIS_SOS_ATTR") Then
                    pFilter.whereClause = "ZONE_ID <> 0"
                ElseIf UCase(pFeatLayer.name) = "GIS_FELS_TRAFFIC_ATTR" Then
                    pFilter.whereClause = "(EQT_TYPE='det' OR EQT_TYPE='vtr') AND ZONE_ID <> 0" & _
                                            " AND (EQT_ID NOT LIKE '%b')"
                ElseIf UCase(pFeatLayer.name) = "GIS_ST_FCT_CAMERA" Then
                    pFilter.whereClause = "EQT_TYPE='DET'"
                Else
                    pFilter.whereClause = ""
                End If
                
                Set pDisTable = pFeatLayer
                Set pFeatureClass = pDisTable.DisplayTable
                strShapeFieldName = pFeatureClass.ShapeFieldName
                Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
                pFilter.GeometryField = pFeatureClass.ShapeFieldName
'                 pFilter.whereClause = ""
                Set pFeatCursor = pFeatureClass.Search(pFilter, False)
                Set pFeature = pFeatCursor.NextFeature
                     
                If Not pFeature Is Nothing Then
                    Do While Not pFeature Is Nothing
                        pFeatures.Add pFeature
                        Set pFeature = pFeatCursor.NextFeature
                    Loop
                End If
                 
            End If
        Next i
'    Else
'        ' No visible layer??
'        Set MouseOver_TotalSelectedFeaturesByCol = Nothing
    End If


    Set MouseOver_TotalSelectedFeaturesByCol = pFeatures
    Exit Function
ErrHandler:
  'MsgBox "Monitor.MouseOver_TotalSelectedFeaturesByCol:  " & Err.Description
  Resume Next
End Function

'Private Sub ITool_OnMouseDown_new(ByVal button As Long, ByVal shift As Long, ByVal x As Long, ByVal y As Long)
Private Sub ITool_OnMouseDown(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
On Error GoTo EH
     If Button <> 1 Then Exit Sub
        
     Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, lNum As Long, flag As Long
     Dim pActiveView As IActiveView
     Set pDoc = m_pApp.Document
     Set pMap = pDoc.FocusMap
     Set pActiveView = pDoc.FocusMap
     Set m_pFLayer = Nothing
     Set m_vmsFLayer = Nothing
     Set m_tidFLayer = Nothing
     Set m_pFLayer2 = Nothing
     Set m_pFLayer3 = Nothing
     Set m_jeFLayer = Nothing
     Set m_cctcFLayer = Nothing
     
     Set m_fctvmsFLayer = Nothing
     Set m_fctptzFLayer = Nothing
     Set m_fctnesFLayer = Nothing
     Set m_fctdetFLayer = Nothing
     
     '*** osh
'     Set m_EADCamFLayer = Nothing
'     Set m_EASurvFLayer = Nothing
     Set m_EAVMSFLayer = Nothing
     Set m_PGSVMSFLayer = Nothing
     '***
     
     Dim Player As ILayer
     Dim dCount As Long
    
     flag = 0
     lNum = 0
     For lLoop = 0 To pMap.LayerCount - 1
        '--------------------------For JUNCTION Control---------------------------
        If UCase(pMap.Layer(lLoop).name) = "JUNCTIONS" Then
            If pMap.Layer(lLoop).Visible Then
                Set Player = pMap.Layer(lLoop)
                If (TypeOf Player Is ICompositeLayer) Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_GLIDE_SITE" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_pFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_JE_PTZ_ATTR" Then
'                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
'                                If pdGpLayer.Layer(dCount).Visible Then
'                                    Set m_jeFLayer = pdGpLayer.Layer(dCount)
'                                    lNum = lNum + 1
'                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
'                                End If
'                            End If
'                        End If
                    Next dCount
                End If
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "JEYE_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_JE_PTZ_ATTR" Then
                            If pMap.MapScale < pdGpLayer.Layer(dCount).MinimumScale Or pdGpLayer.Layer(dCount).MinimumScale = 0 Then
                                If pdGpLayer.Layer(dCount).Visible Then
                                    Set m_jeFLayer = pdGpLayer.Layer(dCount)
                                    lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer.Name
                                End If
                            End If
                        End If
                    Next dCount
                End If
            End If
        End If
        '--------------------------For VMS Control---------------------------
        If UCase(pMap.Layer(lLoop).name) = "VMS" Then
            'MsgBox "Fint VMS layer."
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
               'MsgBox "SubpLayer Name=" & Player.name
               Set pdGpLayer = pMap.Layer(lLoop)
               'Dim dCount As Long
               For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_ATTR" Then
                         If pdGpLayer.Layer(dCount).Visible Then
                            Set m_vmsFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_vmsFLayer.name
                         End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_VMS_TID_ATTR" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_tidFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_tidFLayer.name
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_BSVMS" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_fctvmsFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_fctvmsFLayer.name
                        End If
                    End If
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_NLTNES" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_fctnesFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_fctnesFLayer.name
                        End If
                    End If
                Next dCount
            End If
       End If
       '*** EA/PGS VMS EQUIP CTRL -- osh
       If UCase(pMap.Layer(lLoop).name) = "EA_VMS" Then
            'MsgBox "Find VMS layer."
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
               'MsgBox "SubpLayer Name=" & Player.name
               Set pdGpLayer = pMap.Layer(lLoop)
               'Dim dCount As Long
               For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EA_VMS" Then
                         If pdGpLayer.Layer(dCount).Visible Then
                            Set m_EAVMSFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_vmsFLayer.name
                         End If
                    End If
                Next dCount
            End If
       End If
       
       If UCase(pMap.Layer(lLoop).name) = "PGS_VMS" Then
            'MsgBox "Find VMS layer."
            'Dim Player As ILayer
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
               'MsgBox "SubpLayer Name=" & Player.name
               Set pdGpLayer = pMap.Layer(lLoop)
               'Dim dCount As Long
               For dCount = 0 To pdGpLayer.Count - 1
                    'MsgBox "SubpLayer Name=" & pdGpLayer.Layer(dCount).name
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PGS_VMS" Then
                         If pdGpLayer.Layer(dCount).Visible Then
                            Set m_PGSVMSFLayer = pdGpLayer.Layer(dCount)
                            lNum = lNum + 1
                            'MsgBox "SubpLayer Name=" & m_vmsFLayer.name
                         End If
                    End If
                Next dCount
            End If
       End If
       '******
       
       If UCase(pMap.Layer(lLoop).name) = "SURVEILLANCE_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PTZ_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pFLayer2 = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer2.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_PTZ" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_fctptzFLayer = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_fctptzFLayer.name
                            End If
                        End If
'                        ' EA Sur camera - osh
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EA_SURV" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_EASurvFLayer = pdGpLayer.Layer(dCount)
'                                lNum = lNum + 1
'                                'MsgBox "SubpLayer Name=" & m_fctptzFLayer.name
'                            End If
'                        End If
                    Next dCount
                End If
            End If
       End If
       If UCase(pMap.Layer(lLoop).name) = "DETECTION_CAMERA" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_FELS_TRAFFIC_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pFLayer3 = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer3.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_ST_FCT_CAMERA" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_fctdetFLayer = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_fctptzFLayer.name
                            End If
                        End If
'                        ' EA Det camera - osh
'                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_EA_DCAM" Then
'                            If pdGpLayer.Layer(dCount).Visible Then
'                                Set m_EADCamFLayer = pdGpLayer.Layer(dCount)
'                                lNum = lNum + 1
'                                'MsgBox "SubpLayer Name=" & m_fctptzFLayer.name
'                            End If
'                        End If
                    Next dCount
                End If
            End If
       End If
       '---------------For KPE CCTC Camera Control---------------------------
       If UCase(pMap.Layer(lLoop).name) = "KPE_OPEN_CCTC" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                If pMap.Layer(lLoop).Visible Then
                    'MsgBox "SubpLayer Name=" & Player.Name
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_KPE_OPEN_CCTC" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_cctcFLayer = pdGpLayer.Layer(dCount)
                                lNum = lNum + 1
                                'MsgBox "SubpLayer Name=" & m_pFLayer3.Name
                            End If
                        End If
                    Next dCount
                End If
            End If
       End If
   Next lLoop
   
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    pMap.ClearSelection
        
    m_pX = X
    m_pY = Y
        
    Dim tIndex0 As Long, tIndex1 As Long, tIndex As Long
    Dim sString0 As String, sString1 As String, sString As String
    Dim pPt As IPoint
    Dim pApp As IMxApplication
    Dim pFeat As IFeature
    Dim pFeatureClass As IFeatureClass
    Dim pDisTable As IDisplayTable
     
    Set pApp = m_pApp
    Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
    '----------------Search ClosedFeat by Space----------------------
    Dim pSelected As Collection
    Set pSelected = MouseDown_TotalSelectedFeatures(pDoc, pPt, m_pFLayer, m_vmsFLayer, _
            m_pFLayer2, m_pFLayer3, m_jeFLayer, m_cctcFLayer, m_fctvmsFLayer, _
            m_fctptzFLayer, m_EAVMSFLayer, m_PGSVMSFLayer) ', m_EADCamFLayer, m_EASurvFLayer)
            
    If pSelected.Count = 0 Then Exit Sub
    'MsgBox "pSelected.Count=" & pSelected.Count
    GetClosestFeatureInCol pMap, pSelected, pPt, pFeat
    
    Dim faname As String
    Dim pDS As IDataset
    Set pDS = pFeat.Class
    faname = pDS.name
    'MsgBox "Feat_Class.Name=" & faname
    '------------------For Junction Control-----------------------------------
    If (Not m_pFLayer Is Nothing) Then
        Set pDisTable = m_pFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex1 = pFeat.Fields.FindField("SITE_ID")
            If tIndex1 = -1 Then
                'MsgBox "There is no this field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex1)) Then sString1 = pFeat.Value(tIndex1)
            Call Send_messageEQ_CTL("GLIDE", "JUNCTION", sString1)
            'MsgBox "The JUNCTION Control Command  is sent to CCM for Site_id=" & sString1
            Exit Sub
        End If
    End If
    '----------------------For VMS Control ---------------------------------------
    If (Not m_vmsFLayer Is Nothing) Then
        'MsgBox " Find VMS layer"
        Set pDisTable = m_vmsFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.EQT_ID")
            'MsgBox "tIndex0" & tIndex0
            If tIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)
            'MsgBox "1 sString0=" & sString0
            
            tIndex = pFeat.Fields.FindField(gisdbpath & "GIS_VMS_ATTR.TYPE")
            If tIndex = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)
            'MsgBox "sString=" & sString
            Select Case sString
                Case "TID":
                     'MsgBox "Control TID"
                    If m_tidFLayer Is Nothing Then Exit Sub
                    Call Send_messageEQ_CTL("VMS", "VMS", sString0)
                    'MsgBox "The VMS: VMS Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TTD":
                    'MsgBox "Control TTD"
                    Call Send_messageEQ_CTL("VMS", "TTD", sString0)
                    'MsgBox "The VMS: TTD Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TED":
                    'MsgBox "Control TED"
                    Call Send_messageEQ_CTL("VMS", "TED", sString0)
                    'MsgBox "The VMS: TED Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TMD":
                    'MsgBox "Control TMD"
                    Call Send_messageEQ_CTL("VMS", "TMD", sString0)
                    'MsgBox "The VMS: TMD Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TSD":
                    'MsgBox "Control TSD"
                    Call Send_messageEQ_CTL("VMS", "ASI", sString0)
                    'MsgBox "The VMS: ASI Control Command is sent to CCM for Eqt_id=" & sString0
                Case "TIP", "TEP", "TTP", "TSP", "TIC":
                    Call Send_messageEQ_CTL("VMS", sString, sString0)
            End Select
            Exit Sub
        End If
    End If
    '***** for EA / PGS VMS, DCam & Surv Control -- osh
    If (Not m_EAVMSFLayer Is Nothing) Then
        'MsgBox " Find VMS layer"
        Set pDisTable = m_EAVMSFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
'            MsgBox "tIndex0" & tIndex0
            If tIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)    'sString0 is the eqt id
'            MsgBox "1 sString0=" & sString0
            
            tIndex = pFeat.Fields.FindField("TYPE")
            If tIndex = -1 Then
'                MsgBox "There is no TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)   'sString = RVMS or CVMS
'            MsgBox "sString=" & sString
            Call Send_messageEQ_CTL("EAVMS", sString, sString0)
            Exit Sub
        End If
    End If
    
    If (Not m_PGSVMSFLayer Is Nothing) Then
        'MsgBox " Find VMS layer"
        Set pDisTable = m_PGSVMSFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            'MsgBox "tIndex0" & tIndex0
            If tIndex0 = -1 Then Exit Sub
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)    'sString0 is the eqt id
            'MsgBox "1 sString0=" & sString0
            
            tIndex = pFeat.Fields.FindField("TYPE")
            If tIndex = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)   'sString = VMS1 or VMS2
            'MsgBox "sString=" & sString
            Call Send_messageEQ_CTL("EAVMS", sString, sString0)
            Exit Sub
        End If
    End If
    
'    If (Not m_EADCamFLayer Is Nothing) Then
'        'MsgBox " Find VMS layer"
'        Set pDisTable = m_EADCamFLayer
'        Set pFeatureClass = pDisTable.DisplayTable
'        Set pDS = pFeatureClass
'        'MsgBox "ldatset.name=" & pDS.name
'        If faname = pDS.name Then
'            FlashFeature pFeat, pDoc
'            tIndex0 = pFeat.Fields.FindField("EQT_ID")
'            'MsgBox "tIndex0" & tIndex0
'            If tIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)    'sString0 is the eqt id
'            'MsgBox "1 sString0=" & sString0
'
'            tIndex = pFeat.Fields.FindField("EQT_TYPE")
'            If tIndex = -1 Then
'                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)   'sString = dcam
'            'MsgBox "sString=" & sString
'            Call Send_messageEQ_CTL("CAM", "EA" & UCase(sString), sString0)
'            Exit Sub
'        End If
'    End If
'
'    If (Not m_EASurvFLayer Is Nothing) Then
'        'MsgBox " Find VMS layer"
'        Set pDisTable = m_EASurvFLayer
'        Set pFeatureClass = pDisTable.DisplayTable
'        Set pDS = pFeatureClass
'        'MsgBox "ldatset.name=" & pDS.name
'        If faname = pDS.name Then
'            FlashFeature pFeat, pDoc
'            tIndex0 = pFeat.Fields.FindField("EQT_ID")
'            'MsgBox "tIndex0" & tIndex0
'            If tIndex0 = -1 Then Exit Sub
'            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = pFeat.Value(tIndex0)    'sString0 is the eqt id
'            'MsgBox "1 sString0=" & sString0
'
'            tIndex = pFeat.Fields.FindField("EQT_TYPE")
'            If tIndex = -1 Then
'                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
'                Exit Sub
'            End If
'            If Not IsNull(pFeat.Value(tIndex)) Then sString = pFeat.Value(tIndex)   'sString = surv
'            'MsgBox "sString=" & sString
'            Call Send_messageEQ_CTL("CAM", "EA" & UCase(sString), sString0)
'            Exit Sub
'        End If
'    End If
    '*****
    '----------------for FCT VMS Control------------------------------
    If (Not m_fctvmsFLayer Is Nothing) Then
        'MsgBox " Find fctvms layer"
        Set pDisTable = m_fctvmsFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer2.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            tIndex0 = pFeat.Fields.FindField("TYPE")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString1 = CStr(pFeat.Value(tIndex0))
            If sString1 = "BVMS" Then
                Call Send_messageEQ_CTL("VMS", "FCTTMD", sString0)
            ElseIf sString1 = "SVMS" Then
                Call Send_messageEQ_CTL("VMS", "FCTAVMS", sString0)
            ElseIf sString1 = "NLT" Then
                If m_fctnesFLayer Is Nothing Then Exit Sub
                Call Send_messageEQ_CTL("VMS", "FCTNLTS", sString0)
            ElseIf sString1 = "NES" Then
                If m_fctnesFLayer Is Nothing Then Exit Sub
                Call Send_messageEQ_CTL("VMS", "FCTNES", sString0)
            End If
            'MsgBox "The Surveillance Camera(PTZ) Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
'    Else
'         MsgBox " fctvms layer is nothing"
    End If
    '----------------for FCT PTZ Control------------------------------
    If (Not m_fctptzFLayer Is Nothing) Then
        Set pDisTable = m_fctptzFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer2.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            Call Send_messageEQ_CTL("CAM", "FCTPTZ", sString0)
            'MsgBox "The Surveillance Camera(PTZ) Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    End If
    '----------------for SURVEILLANCE_CAMERA Control------------------------------
    If (Not m_pFLayer2 Is Nothing) Then
        Set pDisTable = m_pFLayer2
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer2.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            Call Send_messageEQ_CTL("CAM", "PTZ", sString0)
            'MsgBox "The Surveillance Camera(PTZ) Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    End If
    '----------------for DETECTION_CAMERA Control------------------------------
    If (Not m_pFLayer3 Is Nothing) Then
        Set pDisTable = m_pFLayer3
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_pFLayer2.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
          
        If faname = pDS.name Then
             FlashFeature pFeat, pDoc
             tIndex0 = pFeat.Fields.FindField("EQT_ID")
             If tIndex0 = -1 Then
                 Exit Sub
             End If
             If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
             'MsgBox "eqt_id=" & sString0
             Call Send_messageEQ_CTL("CAM", "DET", sString0)
             'MsgBox "The Surveillance Camera(PTZ) Control Command is sent to CCM for Eqt_id=" & sString0
             Exit Sub
         End If

    End If
    '----------------for JEYE's_CAMERA Control------------------------------
    If (Not m_jeFLayer Is Nothing) Then
        Set pDisTable = m_jeFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_jeFLayer.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("CAMERA_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            Call Send_messageEQ_CTL("CAM", "JCM", sString0)
            'MsgBox "The Junction Camera Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    End If
    '----------------for KPE OPEN CCTC_CAMERA Control------------------------------
    If (Not m_cctcFLayer Is Nothing) Then
        Set pDisTable = m_cctcFLayer
        Set pFeatureClass = pDisTable.DisplayTable
        'Set pFeatureClass = m_jeFLayer.FeatureClass
        Set pDS = pFeatureClass
        'MsgBox "ldatset.name=" & pDS.name
        If faname = pDS.name Then
            FlashFeature pFeat, pDoc
            tIndex0 = pFeat.Fields.FindField("EQT_ID")
            If tIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(tIndex0)) Then sString0 = CStr(pFeat.Value(tIndex0))
            'MsgBox "eqt_id=" & sString0
            Call Send_messageEQ_CTL("CAM", "CCTC", sString0)
            'MsgBox "The Junction Camera Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    End If
    
    Exit Sub
  
EH:
  'MsgBox "Monitor_OnMouseDown: " & Err.Description
  Resume Next
End Sub
Private Function MouseDown_TotalSelectedFeatures(pDoc As IMxDocument, pPt As IPoint, m_pFLayer, m_vmsFLayer As IFeatureLayer, _
            m_pFLayer2 As IFeatureLayer, m_pFLayer3 As IFeatureLayer, m_jeFLayer As IFeatureLayer, m_cctcFLayer As IFeatureLayer, _
            m_fctvmsFLayer As IFeatureLayer, m_fctptzFLayer As IFeatureLayer, _
            m_EAVMSFLayer As IFeatureLayer, m_PGSVMSFLayer As IFeatureLayer) As Collection ', _
'            m_EADCamFLayer As IFeatureLayer, m_EASurvFLayer As IFeatureLayer) As Collection
    '***osh m_EAVMSFLayer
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
    If Not m_pFLayer Is Nothing Then
        Set pDisTable = m_pFLayer
        'If Not TypeOf pDisTable.DisplayTable Is IRelQueryTable Then
             'MsgBox "The ir_fclyr is not joined"
        'Else
            'MsgBox "The ir_fclyr is joined"
        'End If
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

    If Not m_vmsFLayer Is Nothing Then
        Set pDisTable = m_vmsFLayer
         'If Not TypeOf pDisTable.DisplayTable Is IRelQueryTable Then
             'MsgBox "The jun_fclyr is not joined"
        'Else
            'MsgBox "The jun_fclyr is joined"
        'End If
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
    
    '**** For EA PGS VMS - osh
    If Not m_EAVMSFLayer Is Nothing Then
        Set pDisTable = m_EAVMSFLayer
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

    If Not m_PGSVMSFLayer Is Nothing Then
        Set pDisTable = m_PGSVMSFLayer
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
    
'    If Not m_EADCamFLayer Is Nothing Then
'        Set pDisTable = m_EADCamFLayer
'        Set pFeatureClass = pDisTable.DisplayTable
'
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        pFilter.whereClause = ""
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeature = pFeatCursor.NextFeature
'
'        If Not pFeature Is Nothing Then
'            Do While Not pFeature Is Nothing
'              pFeatures.Add pFeature
'              Set pFeature = pFeatCursor.NextFeature
'            Loop
'        End If
'    End If
'
'    If Not m_EASurvFLayer Is Nothing Then
'        Set pDisTable = m_EASurvFLayer
'        Set pFeatureClass = pDisTable.DisplayTable
'
'        strShapeFieldName = pFeatureClass.ShapeFieldName
'        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
'        pFilter.GeometryField = pFeatureClass.ShapeFieldName
'        pFilter.whereClause = ""
'        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
'        Set pFeature = pFeatCursor.NextFeature
'
'        If Not pFeature Is Nothing Then
'            Do While Not pFeature Is Nothing
'              pFeatures.Add pFeature
'              Set pFeature = pFeatCursor.NextFeature
'            Loop
'        End If
'    End If
    '*****
    
    If Not m_pFLayer2 Is Nothing Then
        Set pDisTable = m_pFLayer2
        'If Not TypeOf pDisTable.DisplayTable Is IRelQueryTable Then
        '     MsgBox "Tvms_fclyr is not joined"
        'Else
        '    MsgBox "vms_fclyr is joined"
        'End If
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
    
    If Not m_pFLayer3 Is Nothing Then
        Set pDisTable = m_pFLayer3
        'If Not TypeOf pDisTable.DisplayTable Is IRelQueryTable Then
        '     MsgBox "Tvms_fclyr is not joined"
        'Else
        '    MsgBox "vms_fclyr is joined"
        'End If
        Set pFeatureClass = pDisTable.DisplayTable
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = "EWAY_CODE=1 AND EQT_TYPE='det'"
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeature = pFeatCursor.NextFeature
        
        If Not pFeature Is Nothing Then
            Do While Not pFeature Is Nothing
              pFeatures.Add pFeature
              Set pFeature = pFeatCursor.NextFeature
            Loop
        End If
    End If
    
    If Not m_jeFLayer Is Nothing Then
        Set pDisTable = m_jeFLayer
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
    
    If Not m_cctcFLayer Is Nothing Then
        Set pDisTable = m_cctcFLayer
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
    '-----------------For FCT VMS -----------------------
    If Not m_fctvmsFLayer Is Nothing Then
        Set pDisTable = m_fctvmsFLayer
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
    '-----------------For FCT PTZ -----------------------
    If Not m_fctptzFLayer Is Nothing Then
        Set pDisTable = m_fctptzFLayer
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
           
    Set MouseDown_TotalSelectedFeatures = pFeatures
    
    Set pFeatures = Nothing
    Exit Function
ErrorHandler:
  'MsgBox "Monitor.MouseDown_TotalSelectedFeatures:  " & Err.Description
  Resume Next
End Function

Private Function MouseOverKPE_TotalSelectedFeatures(pDoc As IMxDocument, pPt As IPoint, avms_fclyr As IFeatureLayer, _
    evms_clyr As IFeatureLayer, tid_fclyr As IFeatureLayer, tled_fclyr As IFeatureLayer, tvms_fclyr As IFeatureLayer, _
    vsl_fclyr As IFeatureLayer, bar_fclyr As IFeatureLayer, aidc_fclyr As IFeatureLayer, cctc_fclyr As IFeatureLayer, tfs_fclyr As IFeatureLayer) As Collection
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
     '-----------------Search for  tled_fclyr---------------
    If Not tled_fclyr Is Nothing Then
        Set pDisTable = tled_fclyr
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
    '-----------------Search for  bar_fclyr---------------
    If Not bar_fclyr Is Nothing Then
        Set pDisTable = bar_fclyr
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
    '-----------------Search for  aidc_fclyr---------------
    If Not aidc_fclyr Is Nothing Then
        Set pDisTable = aidc_fclyr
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
    '-----------------Search for  cctc_fclyr---------------
    If Not cctc_fclyr Is Nothing Then
        Set pDisTable = cctc_fclyr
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
    '-----------------Search for  tfs_fclyr---------------
    If Not tfs_fclyr Is Nothing Then
        Set pDisTable = tfs_fclyr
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
    
    Set MouseOverKPE_TotalSelectedFeatures = pFeatures
    Exit Function
ErrorHandler:
  'MsgBox "KPETunnel_Control.MouseOver_TotalSelectedFeatures:  " & Err.Description
  Resume Next
End Function
Private Sub Display_VMSMsgPic(pic1 As Variant, Optional pic2 As Variant, Optional pic3 As Variant, Optional pic4 As Variant, Optional pic5 As Variant, _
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
    m_kPicture1.Visible = False
    m_kPicture2.Visible = False
    m_kPicture3.Visible = False
    m_kPicture4.Visible = False
    m_kPicture5.Visible = False
    m_kPicture6.Visible = False
    m_kPicture7.Visible = False
    m_kPicture8.Visible = False
    m_kPicture9.Visible = False
    m_kPicture10.Visible = False
    m_kPicture11.Visible = False
    
    Set m_kPicture1.Picture = Nothing
    Set m_kPicture2.Picture = Nothing
    Set m_kPicture3.Picture = Nothing
    Set m_kPicture4.Picture = Nothing
    Set m_kPicture5.Picture = Nothing
    Set m_kPicture6.Picture = Nothing
    Set m_kPicture7.Picture = Nothing
    Set m_kPicture8.Picture = Nothing
    Set m_kPicture9.Picture = Nothing
    Set m_kPicture10.Picture = Nothing
    Set m_kPicture11.Picture = Nothing
    
    Dim filedir As String
    filedir = gresfilesDir & "graphic_code\"
    
    pFile1 = Trim(Find_PicCodeFile(exp_conn, pic1))
    If Not IsNull(pFile1) And pFile1 <> "" Then
        'MsgBox "FDir1=" & filedir & pFile1
        'm_kPicture1.Picture = LoadPicture(filedir & pFile1)
        ResizePicture_KPE filedir & pFile1, m_kPicture1
    Else
        'MsgBox "FDir1 is empty."
    End If
    
    If (IsMissing(pic2)) Then
        'MsgBox "Pic2 is missing."
        GoTo ExitF
    End If
    If (IsMissing(pic3)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
    ElseIf (IsMissing(pic4)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
    ElseIf (IsMissing(pic5)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
       
    ElseIf (IsMissing(pic6)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5
        
    ElseIf (IsMissing(pic7)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6
         
    ElseIf (IsMissing(pic8)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7
       
    ElseIf (IsMissing(pic9)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture_KPE filedir & pFile8, m_kPicture8
        
    ElseIf (IsMissing(pic10)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture_KPE filedir & pFile8, m_kPicture8
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture_KPE filedir & pFile9, m_kPicture9
        
    Else
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture_KPE filedir & pFile8, m_kPicture8
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture_KPE filedir & pFile9, m_kPicture9
        pFile10 = Find_PicCodeFile(exp_conn, pic10)
        'MsgBox "Code10=" & pic10 & ",File10=" & pFile10
        If Not IsNull(pFile10) And pFile10 <> "" Then ResizePicture_KPE filedir & pFile10, m_kPicture10
        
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
Private Sub Display_VMSMsgPic_atCenter(pic1 As Variant, Optional pic2 As Variant, Optional pic3 As Variant, Optional pic4 As Variant, Optional pic5 As Variant, _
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
    m_kPicture1.Visible = False
    m_kPicture2.Visible = False
    m_kPicture3.Visible = False
    m_kPicture4.Visible = False
    m_kPicture5.Visible = False
    m_kPicture6.Visible = False
    m_kPicture7.Visible = False
    m_kPicture8.Visible = False
    m_kPicture9.Visible = False
    m_kPicture10.Visible = False
    m_kPicture11.Visible = False
    
    Set m_kPicture1.Picture = Nothing
    Set m_kPicture2.Picture = Nothing
    Set m_kPicture3.Picture = Nothing
    Set m_kPicture4.Picture = Nothing
    Set m_kPicture5.Picture = Nothing
    Set m_kPicture6.Picture = Nothing
    Set m_kPicture7.Picture = Nothing
    Set m_kPicture8.Picture = Nothing
    Set m_kPicture9.Picture = Nothing
    Set m_kPicture10.Picture = Nothing
    Set m_kPicture11.Picture = Nothing
    
    Dim filedir As String
    filedir = gresfilesDir & "graphic_code\"
    
    pFile1 = Trim(Find_PicCodeFile(exp_conn, pic1))
    If Not IsNull(pFile1) And pFile1 <> "" Then
        'MsgBox "FDir1=" & filedir & pFile1
        'm_kPicture1.Picture = LoadPicture(filedir & pFile1)
        ResizePicture_KPE filedir & pFile1, m_kPicture1, 1
    Else
        'MsgBox "FDir1 is empty."
    End If
    
    If (IsMissing(pic2)) Then
        'MsgBox "Pic2 is missing."
        GoTo ExitF
    End If
    If (IsMissing(pic3)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
    ElseIf (IsMissing(pic4)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
    ElseIf (IsMissing(pic5)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
       
    ElseIf (IsMissing(pic6)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5, 1
        
    ElseIf (IsMissing(pic7)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6, 1
         
    ElseIf (IsMissing(pic8)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7, 1
       
    ElseIf (IsMissing(pic9)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7, 1
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture_KPE filedir & pFile8, m_kPicture8, 1
        
    ElseIf (IsMissing(pic10)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7, 1
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture_KPE filedir & pFile8, m_kPicture8, 1
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture_KPE filedir & pFile9, m_kPicture9, 1
        
    Else
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture_KPE filedir & pFile2, m_kPicture2, 1
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3))
        If (Not IsNull(pFile3)) And pFile3 <> "" Then ResizePicture_KPE filedir & pFile3, m_kPicture3, 1
        pFile4 = Find_PicCodeFile(exp_conn, pic4)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture_KPE filedir & pFile4, m_kPicture4, 1
        pFile5 = Find_PicCodeFile(exp_conn, pic5)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture_KPE filedir & pFile5, m_kPicture5, 1
        pFile6 = Find_PicCodeFile(exp_conn, pic6)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture_KPE filedir & pFile6, m_kPicture6, 1
        pFile7 = Find_PicCodeFile(exp_conn, pic7)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture_KPE filedir & pFile7, m_kPicture7, 1
        pFile8 = Find_PicCodeFile(exp_conn, pic8)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture_KPE filedir & pFile8, m_kPicture8, 1
        pFile9 = Find_PicCodeFile(exp_conn, pic9)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture_KPE filedir & pFile9, m_kPicture9, 1
        pFile10 = Find_PicCodeFile(exp_conn, pic10)
        'MsgBox "Code10=" & pic10 & ",File10=" & pFile10
        If Not IsNull(pFile10) And pFile10 <> "" Then ResizePicture_KPE filedir & pFile10, m_kPicture10, 1
        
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
Private Function Find_PicCodeFile(exp_conn As ADODB.Connection, code As Variant, Optional ptype As Variant) As String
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
    If (IsMissing(ptype)) Then
        strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid) & "AND ITS_ID='EMAS'"
    Else
        If ptype = "BVMS" Then
            strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid) & "AND ITS_ID='ST' AND EQUIP_TYPE='BVMS'"
        Else
            strSQL = "Select * from " & gdbpath & "PIC_CODE WHERE CODE_ID = " & CInt(codeid) & "AND ITS_ID='ST' AND EQUIP_TYPE='SVMS'"
        End If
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
    'MsgBox "FileName in Tab=" & Find_PicCodeFile
    Exit Function
ErrorHandler:
    rstlink.Close
    Set rstlink = Nothing
    'exp_conn.Close
    'Set exp_conn = Nothing
    'MsgBox "Globals: process_AIDLinks: " & Err.Description
    Resume Next
    
End Function

Private Sub ShowKPE_CameraText(strcap As String)
On Error Resume Next
  Dim pT As POINTAPI, lresult As Long
  Dim iret As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  iret = SetParent(m_kPicture11.hwnd, m_pApp.hwnd)
  frmkpevms.render_cameratextline False, strcap
        
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture11.Height + 300) Then
    m_kPicture11.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture11.Height + 300) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
    m_kPicture11.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
       
    If Screen.Width < 30720 Then
    If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture11.Width + 150) Then
       m_kPicture11.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture11.Width - 50
       'MsgBox "Right side is not enough"
    Else
        m_kPicture11.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
    Else
    If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture11.Width + 50) Then
        m_kPicture11.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture11.Width - 50
    Else
        m_kPicture11.Left = pT.X * Screen.TwipsPerPixelX + 50
    End If
    End If
    m_kPicture11.Left = m_kPicture11.Left
    m_kPicture11.Visible = True
    m_kPicture11.Visible = True
  
  m_dispTimer.Interval = 500
End Sub

Private Sub Display_VMSMsgView(linenum As Integer, picflag As Boolean, strcap As Variant, page1 As Variant, Optional page2 As Variant, Optional page3 As Variant, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)
  
On Error Resume Next
  Dim pT As POINTAPI, lresult As Long
  Dim iret As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  iret = SetParent(m_kPicture1.hwnd, m_pApp.hwnd)
  iret = SetParent(m_kPicture11.hwnd, m_pApp.hwnd)
  m_kPicture1.Visible = False
  m_kPicture2.Visible = False
  m_kPicture3.Visible = False
  m_kPicture4.Visible = False
  m_kPicture5.Visible = False
  m_kPicture6.Visible = False
  m_kPicture7.Visible = False
  m_kPicture8.Visible = False
  m_kPicture9.Visible = False
  m_kPicture10.Visible = False
   m_kPicture11.Visible = False
  If Not picflag Then
    Set m_kPicture1.Picture = Nothing
    Set m_kPicture2.Picture = Nothing
    Set m_kPicture3.Picture = Nothing
    Set m_kPicture4.Picture = Nothing
    Set m_kPicture5.Picture = Nothing
    Set m_kPicture6.Picture = Nothing
    Set m_kPicture7.Picture = Nothing
    Set m_kPicture8.Picture = Nothing
    Set m_kPicture9.Picture = Nothing
    Set m_kPicture10.Picture = Nothing
    Set m_kPicture11.Picture = Nothing
  End If
  
  If Mid(strcap, 1, 4) = "VMS_" Then picflag = False
  
  If (IsMissing(page2)) Then
    'MsgBox "Page2 is missing!"
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1
    ElseIf linenum = 1 Then
        'MsgBox "Display 1 pages"
        frmkpevms.render_vmstext1line picflag, page1
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1
    Else
        frmkpevms.render_vmstext picflag, page1
    End If
        
    frmkpevms.render_vmstitleline False, strcap
        
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture11.Height + 400) Then '400
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY)) '400
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture11.Top = m_kPicture1.Top + m_kPicture1.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture11.Visible = True
  ElseIf (IsMissing(page3)) Then
    'MsgBox "Page3 is missing!"
    iret = SetParent(m_kPicture2.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2
    Else
        frmkpevms.render_vmstext picflag, page1, page2
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture11.Top = m_kPicture2.Top + m_kPicture2.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page4)) Then
    'MsgBox "Display 4 pages"
    iret = SetParent(m_kPicture2.hwnd, m_pApp.hwnd)
    iret = SetParent(m_kPicture3.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture11.Top = m_kPicture3.Top + m_kPicture3.Height
     
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page5)) Then
    'MsgBox "Display 4 pages"
    iret = SetParent(m_kPicture4.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture11.Top = m_kPicture4.Top + m_kPicture4.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page6)) Then
    'MsgBox "Display 5 pages"
    iret = SetParent(m_kPicture5.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height _
        + m_kPicture4.Height + m_kPicture5.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height _
        + m_kPicture5.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture5.Top = m_kPicture4.Top + m_kPicture4.Height
    m_kPicture11.Top = m_kPicture5.Top + m_kPicture5.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture5.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture5.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page7)) Then
    'MsgBox "Display 6 pages"
    iret = SetParent(m_kPicture6.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height _
        + m_kPicture4.Height + m_kPicture5.Height + m_kPicture6.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height _
        + m_kPicture5.Height + m_kPicture6.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture5.Top = m_kPicture4.Top + m_kPicture4.Height
    m_kPicture6.Top = m_kPicture5.Top + m_kPicture5.Height
    m_kPicture11.Top = m_kPicture6.Top + m_kPicture6.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture5.Left = m_kPicture1.Left
    m_kPicture6.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture5.Visible = True
    m_kPicture6.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page8)) Then
    'MsgBox "Display 7 pages"
    iret = SetParent(m_kPicture7.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height _
        + m_kPicture4.Height + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height _
        + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture5.Top = m_kPicture4.Top + m_kPicture4.Height
    m_kPicture6.Top = m_kPicture5.Top + m_kPicture5.Height
    m_kPicture7.Top = m_kPicture6.Top + m_kPicture6.Height
    m_kPicture11.Top = m_kPicture7.Top + m_kPicture7.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture5.Left = m_kPicture1.Left
    m_kPicture6.Left = m_kPicture1.Left
    m_kPicture7.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture5.Visible = True
    m_kPicture6.Visible = True
    m_kPicture7.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page9)) Then
    'MsgBox "Display 8 pages"
    iret = SetParent(m_kPicture8.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8
    End If
    frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height _
        + m_kPicture4.Height + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture8.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height _
        + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture8.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture5.Top = m_kPicture4.Top + m_kPicture4.Height
    m_kPicture6.Top = m_kPicture5.Top + m_kPicture5.Height
    m_kPicture7.Top = m_kPicture6.Top + m_kPicture6.Height
    m_kPicture8.Top = m_kPicture7.Top + m_kPicture7.Height
    m_kPicture11.Top = m_kPicture8.Top + m_kPicture8.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture5.Left = m_kPicture1.Left
    m_kPicture6.Left = m_kPicture1.Left
    m_kPicture7.Left = m_kPicture1.Left
    m_kPicture8.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
     
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture5.Visible = True
    m_kPicture6.Visible = True
    m_kPicture7.Visible = True
    m_kPicture8.Visible = True
    m_kPicture11.Visible = True
    
  ElseIf (IsMissing(page10)) Then
   'MsgBox "Display 9 pages"
   iret = SetParent(m_kPicture9.hwnd, m_pApp.hwnd)
   If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   End If
   frmkpevms.render_vmstitleline False, strcap

   If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height _
        + m_kPicture4.Height + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture8.Height + m_kPicture9.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height _
        + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture8.Height + m_kPicture9.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture5.Top = m_kPicture4.Top + m_kPicture4.Height
    m_kPicture6.Top = m_kPicture5.Top + m_kPicture5.Height
    m_kPicture7.Top = m_kPicture6.Top + m_kPicture6.Height
    m_kPicture8.Top = m_kPicture7.Top + m_kPicture7.Height
    m_kPicture9.Top = m_kPicture8.Top + m_kPicture8.Height
    m_kPicture11.Top = m_kPicture9.Top + m_kPicture9.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture5.Left = m_kPicture1.Left
    m_kPicture6.Left = m_kPicture1.Left
    m_kPicture7.Left = m_kPicture1.Left
    m_kPicture8.Left = m_kPicture1.Left
    m_kPicture9.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture5.Visible = True
    m_kPicture6.Visible = True
    m_kPicture7.Visible = True
    m_kPicture8.Visible = True
    m_kPicture9.Visible = True
    m_kPicture11.Visible = True
    
  Else
    'MsgBox "Display 10 pages"
    iret = SetParent(m_kPicture10.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmkpevms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    ElseIf linenum = 2 Then
        frmkpevms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    Else
        frmkpevms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    End If
     frmkpevms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height _
        + m_kPicture4.Height + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture8.Height + m_kPicture9.Height + m_kPicture10.Height + m_kPicture11.Height + 400) Then
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_kPicture1.Height + m_kPicture2.Height + m_kPicture3.Height + m_kPicture4.Height _
        + m_kPicture5.Height + m_kPicture6.Height + m_kPicture7.Height + m_kPicture8.Height + m_kPicture9.Height + m_kPicture10.Height + m_kPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_kPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_kPicture2.Top = m_kPicture1.Top + m_kPicture1.Height
    m_kPicture3.Top = m_kPicture2.Top + m_kPicture2.Height
    m_kPicture4.Top = m_kPicture3.Top + m_kPicture3.Height
    m_kPicture5.Top = m_kPicture4.Top + m_kPicture4.Height
    m_kPicture6.Top = m_kPicture5.Top + m_kPicture5.Height
    m_kPicture7.Top = m_kPicture6.Top + m_kPicture6.Height
    m_kPicture8.Top = m_kPicture7.Top + m_kPicture7.Height
    m_kPicture9.Top = m_kPicture8.Top + m_kPicture8.Height
    m_kPicture10.Top = m_kPicture9.Top + m_kPicture9.Height
    m_kPicture11.Top = m_kPicture10.Top + m_kPicture10.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 150) Then
         m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 200
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_kPicture1.Width + 50) Then
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_kPicture1.Width - 50
      Else
          m_kPicture1.Left = pT.X * Screen.TwipsPerPixelX + 200
      End If
    End If
    m_kPicture2.Left = m_kPicture1.Left
    m_kPicture3.Left = m_kPicture1.Left
    m_kPicture4.Left = m_kPicture1.Left
    m_kPicture5.Left = m_kPicture1.Left
    m_kPicture6.Left = m_kPicture1.Left
    m_kPicture7.Left = m_kPicture1.Left
    m_kPicture8.Left = m_kPicture1.Left
    m_kPicture9.Left = m_kPicture1.Left
    m_kPicture10.Left = m_kPicture1.Left
    m_kPicture11.Left = m_kPicture1.Left
    
    m_kPicture1.Visible = True
    m_kPicture2.Visible = True
    m_kPicture3.Visible = True
    m_kPicture4.Visible = True
    m_kPicture5.Visible = True
    m_kPicture6.Visible = True
    m_kPicture7.Visible = True
    m_kPicture8.Visible = True
    m_kPicture9.Visible = True
    m_kPicture10.Visible = True
    m_kPicture11.Visible = True
  End If
  m_kPicture1.Visible = False
  m_kPicture1.Top = m_kPicture1.Top + 2
  m_kPicture1.Visible = True
  
  m_dispTimer.Interval = 500
End Sub
Private Sub Display_VMSMsgView_FCT(linenum As Integer, picflag As Boolean, strcap As Variant, page1 As Variant, Optional page2 As Variant, Optional page3 As Variant, Optional page4 As Variant, Optional page5 As Variant, _
    Optional page6 As Variant, Optional page7 As Variant, Optional page8 As Variant, Optional page9 As Variant, Optional page10 As Variant)
  
On Error Resume Next
  Dim pT As POINTAPI, lresult As Long
  Dim iret As Long
  lresult = GetCursorPos(pT)
  pT = CheckCurPos(pT)
  
  iret = SetParent(m_fPicture1.hwnd, m_pApp.hwnd)
  iret = SetParent(m_fPicture11.hwnd, m_pApp.hwnd)
  m_fPicture1.Visible = False
  m_fPicture2.Visible = False
  m_fPicture3.Visible = False
  m_fPicture4.Visible = False
  m_fPicture5.Visible = False
  m_fPicture6.Visible = False
  m_fPicture7.Visible = False
  m_fPicture8.Visible = False
  m_fPicture9.Visible = False
  m_fPicture10.Visible = False
   m_fPicture11.Visible = False
'  If Not picflag Then
'    Set m_fPicture1.Picture = Nothing
'    Set m_fPicture2.Picture = Nothing
'    Set m_fPicture3.Picture = Nothing
'    Set m_fPicture4.Picture = Nothing
'    Set m_fPicture5.Picture = Nothing
'    Set m_fPicture6.Picture = Nothing
'    Set m_fPicture7.Picture = Nothing
'    Set m_fPicture8.Picture = Nothing
'    Set m_fPicture9.Picture = Nothing
'    Set m_fPicture10.Picture = Nothing
'    Set m_fPicture11.Picture = Nothing
'  End If
  
  If (IsMissing(page2)) Then
    'MsgBox "Page2 is missing!"
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1
    ElseIf linenum = 1 Then
        'MsgBox "Display 1 pages"
        frmfctvms.render_vmstext1line picflag, page1
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1
    Else
        frmfctvms.render_vmstext picflag, page1
    End If
        
    frmfctvms.render_vmstitleline False, strcap
        
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture11.Top = m_fPicture1.Top + m_fPicture1.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture11.Visible = True
  ElseIf (IsMissing(page3)) Then
    'MsgBox "Page3 is missing!"
    iret = SetParent(m_fPicture2.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2
    Else
        frmfctvms.render_vmstext picflag, page1, page2
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture11.Top = m_fPicture2.Top + m_fPicture2.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page4)) Then
    'MsgBox "Display 4 pages"
    iret = SetParent(m_fPicture2.hwnd, m_pApp.hwnd)
    iret = SetParent(m_fPicture3.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture11.Top = m_fPicture3.Top + m_fPicture3.Height
     
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page5)) Then
    'MsgBox "Display 4 pages"
    iret = SetParent(m_fPicture4.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture11.Top = m_fPicture4.Top + m_fPicture4.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page6)) Then
    'MsgBox "Display 5 pages"
    iret = SetParent(m_fPicture5.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height _
        + m_fPicture4.Height + m_fPicture5.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height _
        + m_fPicture5.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture5.Top = m_fPicture4.Top + m_fPicture4.Height
    m_fPicture11.Top = m_fPicture5.Top + m_fPicture5.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture5.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture5.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page7)) Then
    'MsgBox "Display 6 pages"
    iret = SetParent(m_fPicture6.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height _
        + m_fPicture4.Height + m_fPicture5.Height + m_fPicture6.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height _
        + m_fPicture5.Height + m_fPicture6.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture5.Top = m_fPicture4.Top + m_fPicture4.Height
    m_fPicture6.Top = m_fPicture5.Top + m_fPicture5.Height
    m_fPicture11.Top = m_fPicture6.Top + m_fPicture6.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture5.Left = m_fPicture1.Left
    m_fPicture6.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture5.Visible = True
    m_fPicture6.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page8)) Then
    'MsgBox "Display 7 pages"
    iret = SetParent(m_fPicture7.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height _
        + m_fPicture4.Height + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height _
        + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture5.Top = m_fPicture4.Top + m_fPicture4.Height
    m_fPicture6.Top = m_fPicture5.Top + m_fPicture5.Height
    m_fPicture7.Top = m_fPicture6.Top + m_fPicture6.Height
    m_fPicture11.Top = m_fPicture7.Top + m_fPicture7.Height
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture5.Left = m_fPicture1.Left
    m_fPicture6.Left = m_fPicture1.Left
    m_fPicture7.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture5.Visible = True
    m_fPicture6.Visible = True
    m_fPicture7.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page9)) Then
    'MsgBox "Display 8 pages"
    iret = SetParent(m_fPicture8.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8
    End If
    frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height _
        + m_fPicture4.Height + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture8.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height _
        + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture8.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture5.Top = m_fPicture4.Top + m_fPicture4.Height
    m_fPicture6.Top = m_fPicture5.Top + m_fPicture5.Height
    m_fPicture7.Top = m_fPicture6.Top + m_fPicture6.Height
    m_fPicture8.Top = m_fPicture7.Top + m_fPicture7.Height
    m_fPicture11.Top = m_fPicture8.Top + m_fPicture8.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture5.Left = m_fPicture1.Left
    m_fPicture6.Left = m_fPicture1.Left
    m_fPicture7.Left = m_fPicture1.Left
    m_fPicture8.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
     
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture5.Visible = True
    m_fPicture6.Visible = True
    m_fPicture7.Visible = True
    m_fPicture8.Visible = True
    m_fPicture11.Visible = True
    
  ElseIf (IsMissing(page10)) Then
   'MsgBox "Display 9 pages"
   iret = SetParent(m_fPicture9.hwnd, m_pApp.hwnd)
   If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9
   End If
   frmfctvms.render_vmstitleline False, strcap

   If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height _
        + m_fPicture4.Height + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture8.Height + m_fPicture9.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height _
        + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture8.Height + m_fPicture9.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture5.Top = m_fPicture4.Top + m_fPicture4.Height
    m_fPicture6.Top = m_fPicture5.Top + m_fPicture5.Height
    m_fPicture7.Top = m_fPicture6.Top + m_fPicture6.Height
    m_fPicture8.Top = m_fPicture7.Top + m_fPicture7.Height
    m_fPicture9.Top = m_fPicture8.Top + m_fPicture8.Height
    m_fPicture11.Top = m_fPicture9.Top + m_fPicture9.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 50
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture5.Left = m_fPicture1.Left
    m_fPicture6.Left = m_fPicture1.Left
    m_fPicture7.Left = m_fPicture1.Left
    m_fPicture8.Left = m_fPicture1.Left
    m_fPicture9.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture5.Visible = True
    m_fPicture6.Visible = True
    m_fPicture7.Visible = True
    m_fPicture8.Visible = True
    m_fPicture9.Visible = True
    m_fPicture11.Visible = True
    
  Else
    'MsgBox "Display 10 pages"
    iret = SetParent(m_fPicture10.hwnd, m_pApp.hwnd)
    If linenum = 0 Then
        frmfctvms.render_vmstext0line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    ElseIf linenum = 2 Then
        frmfctvms.render_vmstext2line picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    Else
        frmfctvms.render_vmstext picflag, page1, page2, page3, page4, page5, page6, page7, page8, page9, page10
    End If
     frmfctvms.render_vmstitleline False, strcap
    
    If (Screen.Height - pT.Y * Screen.TwipsPerPixelY) < (m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height _
        + m_fPicture4.Height + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture8.Height + m_fPicture9.Height + m_fPicture10.Height + m_fPicture11.Height + 400) Then
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - ((m_fPicture1.Height + m_fPicture2.Height + m_fPicture3.Height + m_fPicture4.Height _
        + m_fPicture5.Height + m_fPicture6.Height + m_fPicture7.Height + m_fPicture8.Height + m_fPicture9.Height + m_fPicture10.Height + m_fPicture11.Height + 400) - (Screen.Height - pT.Y * Screen.TwipsPerPixelY))
    Else
      m_fPicture1.Top = pT.Y * Screen.TwipsPerPixelY - 200
    End If
    m_fPicture2.Top = m_fPicture1.Top + m_fPicture1.Height
    m_fPicture3.Top = m_fPicture2.Top + m_fPicture2.Height
    m_fPicture4.Top = m_fPicture3.Top + m_fPicture3.Height
    m_fPicture5.Top = m_fPicture4.Top + m_fPicture4.Height
    m_fPicture6.Top = m_fPicture5.Top + m_fPicture5.Height
    m_fPicture7.Top = m_fPicture6.Top + m_fPicture6.Height
    m_fPicture8.Top = m_fPicture7.Top + m_fPicture7.Height
    m_fPicture9.Top = m_fPicture8.Top + m_fPicture8.Height
    m_fPicture10.Top = m_fPicture9.Top + m_fPicture9.Height
    m_fPicture11.Top = m_fPicture10.Top + m_fPicture10.Height
    
    If Screen.Width < 30720 Then
      If (Screen.Width - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 150) Then
         m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
         'MsgBox "Right side is not enough"
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 200
      End If
    Else
      If (Screen.Width / 2 - pT.X * Screen.TwipsPerPixelX) < (m_fPicture1.Width + 50) Then
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX - m_fPicture1.Width - 50
      Else
          m_fPicture1.Left = pT.X * Screen.TwipsPerPixelX + 200
      End If
    End If
    m_fPicture2.Left = m_fPicture1.Left
    m_fPicture3.Left = m_fPicture1.Left
    m_fPicture4.Left = m_fPicture1.Left
    m_fPicture5.Left = m_fPicture1.Left
    m_fPicture6.Left = m_fPicture1.Left
    m_fPicture7.Left = m_fPicture1.Left
    m_fPicture8.Left = m_fPicture1.Left
    m_fPicture9.Left = m_fPicture1.Left
    m_fPicture10.Left = m_fPicture1.Left
    m_fPicture11.Left = m_fPicture1.Left
    
    m_fPicture1.Visible = True
    m_fPicture2.Visible = True
    m_fPicture3.Visible = True
    m_fPicture4.Visible = True
    m_fPicture5.Visible = True
    m_fPicture6.Visible = True
    m_fPicture7.Visible = True
    m_fPicture8.Visible = True
    m_fPicture9.Visible = True
    m_fPicture10.Visible = True
    m_fPicture11.Visible = True
  End If
  
  m_dispTimer.Interval = 500
End Sub

Private Sub Display_VMSMsgPic_FCT(vmstype As String, lright As Boolean, pic1 As Variant, Optional pic2 As Variant, Optional pic3 As Variant, Optional pic4 As Variant, Optional pic5 As Variant, _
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
    'MsgBox "picid= " & pic1 & ",pFile1 = " & pFile1
    m_fPicture1.Visible = False
    m_fPicture2.Visible = False
    m_fPicture3.Visible = False
    m_fPicture4.Visible = False
    m_fPicture5.Visible = False
    m_fPicture6.Visible = False
    m_fPicture7.Visible = False
    m_fPicture8.Visible = False
    m_fPicture9.Visible = False
    m_fPicture10.Visible = False
    
    Set m_fPicture1.Picture = Nothing
    Set m_fPicture2.Picture = Nothing
    Set m_fPicture3.Picture = Nothing
    Set m_fPicture4.Picture = Nothing
    Set m_fPicture5.Picture = Nothing
    Set m_fPicture6.Picture = Nothing
    Set m_fPicture7.Picture = Nothing
    Set m_fPicture8.Picture = Nothing
    Set m_fPicture9.Picture = Nothing
    Set m_fPicture10.Picture = Nothing
    
    m_fPicture1.Width = frmfctvms.Config_Pictures_width(lright)
    m_fPicture2.Width = m_fPicture1.Width
    m_fPicture3.Width = m_fPicture1.Width
    m_fPicture4.Width = m_fPicture1.Width
    m_fPicture5.Width = m_fPicture1.Width
    m_fPicture6.Width = m_fPicture1.Width
    m_fPicture7.Width = m_fPicture1.Width
    m_fPicture8.Width = m_fPicture1.Width
    m_fPicture9.Width = m_fPicture1.Width
    m_fPicture10.Width = m_fPicture1.Width
    'MsgBox "lright=" & lright & "m_fPicture1.Width=" & m_fPicture1.Width
    If Not IsNull(pFile1) And pFile1 <> "" Then
        'MsgBox "FDir1=" & filedir & pFile1
        ResizePicture filedir & pFile1, m_fPicture1, lright
    Else
        'MsgBox "FDir1 is empty."
    End If
    If (IsMissing(pic2)) Then
        'MsgBox "Pic2 is missing."
        GoTo ExitF
    End If
    If (IsMissing(pic3)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
    ElseIf (IsMissing(pic4)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
    ElseIf (IsMissing(pic5)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
    ElseIf (IsMissing(pic6)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_fPicture5, lright
        
    ElseIf (IsMissing(pic7)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_fPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_fPicture6, lright
         
    ElseIf (IsMissing(pic8)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
    
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_fPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_fPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_fPicture7, lright
       
    ElseIf (IsMissing(pic9)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
    
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_fPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_fPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_fPicture7, lright
        pFile8 = Find_PicCodeFile(exp_conn, pic8, vmstype)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_fPicture8, lright
        
    ElseIf (IsMissing(pic10)) Then
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
    
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_fPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_fPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_fPicture7, lright
        pFile8 = Find_PicCodeFile(exp_conn, pic8, vmstype)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_fPicture8, lright
        pFile9 = Find_PicCodeFile(exp_conn, pic9, vmstype)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile8, m_fPicture9, lright
        
    Else
        pFile2 = Trim(Find_PicCodeFile(exp_conn, pic2, vmstype))
        If Not IsNull(pFile2) And pFile2 <> "" Then ResizePicture filedir & pFile2, m_fPicture2, lright
        pFile3 = Trim(Find_PicCodeFile(exp_conn, pic3, vmstype))
        If Not IsNull(pFile3) And pFile3 <> "" Then ResizePicture filedir & pFile3, m_fPicture3, lright
        
        pFile4 = Find_PicCodeFile(exp_conn, pic4, vmstype)
        'MsgBox "Code4=" & pic4 & ",File4=" & pFile4
        If Not IsNull(pFile4) And pFile4 <> "" Then ResizePicture filedir & pFile4, m_fPicture4, lright
        pFile5 = Find_PicCodeFile(exp_conn, pic5, vmstype)
        'MsgBox "Code5=" & pic5 & ",File5=" & pFile5
        If Not IsNull(pFile5) And pFile5 <> "" Then ResizePicture filedir & pFile5, m_fPicture5, lright
        pFile6 = Find_PicCodeFile(exp_conn, pic6, vmstype)
        'MsgBox "Code6=" & pic6 & ",File6=" & pFile6
        If Not IsNull(pFile6) And pFile6 <> "" Then ResizePicture filedir & pFile6, m_fPicture6, lright
        pFile7 = Find_PicCodeFile(exp_conn, pic7, vmstype)
         'MsgBox "Code7=" & pic7 & ",File7=" & pFile7
        If Not IsNull(pFile7) And pFile7 <> "" Then ResizePicture filedir & pFile7, m_fPicture7, lright
        pFile8 = Find_PicCodeFile(exp_conn, pic8, vmstype)
         'MsgBox "Code8=" & pic8 & ",File8=" & pFile8
        If Not IsNull(pFile8) And pFile8 <> "" Then ResizePicture filedir & pFile8, m_fPicture8, lright
        pFile9 = Find_PicCodeFile(exp_conn, pic9, vmstype)
        'MsgBox "Code9=" & pic9 & ",File9=" & pFile9
        If Not IsNull(pFile9) And pFile9 <> "" Then ResizePicture filedir & pFile9, m_fPicture9, lright
        pFile10 = Find_PicCodeFile(exp_conn, pic10, vmstype)
        'MsgBox "Code10=" & pic10 & ",File10=" & pFile10
        If Not IsNull(pFile10) And pFile10 <> "" Then ResizePicture filedir & pFile10, m_fPicture10, lright
        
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
Private Sub Display_VMSMsgFlash(flh1 As Variant, Optional flh2 As Variant, Optional flh3 As Variant, Optional flh4 As Variant, Optional flh5 As Variant, _
    Optional flh6 As Variant, Optional flh7 As Variant, Optional flh8 As Variant, Optional flh9 As Variant, Optional flh10 As Variant)
On Error GoTo ErrorHandler
    frmfctvms.render_vmsflashflag m_fPicture1, flh1
    frmfctvms.render_vmsflashflag m_fPicture2, flh2
    frmfctvms.render_vmsflashflag m_fPicture3, flh3
    
    If (IsMissing(flh4)) Then
        'MsgBox "flh4 is missing."
        Exit Sub
    End If
    If (IsMissing(flh5)) Then
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
    ElseIf (IsMissing(flh6)) Then
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
        frmfctvms.render_vmsflashflag m_fPicture5, flh5
    ElseIf (IsMissing(flh7)) Then
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
        frmfctvms.render_vmsflashflag m_fPicture5, flh5
        frmfctvms.render_vmsflashflag m_fPicture6, flh6
    ElseIf (IsMissing(flh8)) Then
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
        frmfctvms.render_vmsflashflag m_fPicture5, flh5
        frmfctvms.render_vmsflashflag m_fPicture6, flh6
        frmfctvms.render_vmsflashflag m_fPicture7, flh7
    ElseIf (IsMissing(flh9)) Then
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
        frmfctvms.render_vmsflashflag m_fPicture5, flh5
        frmfctvms.render_vmsflashflag m_fPicture6, flh6
        frmfctvms.render_vmsflashflag m_fPicture7, flh7
        frmfctvms.render_vmsflashflag m_fPicture8, flh8
    ElseIf (IsMissing(flh10)) Then
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
        frmfctvms.render_vmsflashflag m_fPicture5, flh5
        frmfctvms.render_vmsflashflag m_fPicture6, flh6
        frmfctvms.render_vmsflashflag m_fPicture7, flh7
        frmfctvms.render_vmsflashflag m_fPicture8, flh8
        frmfctvms.render_vmsflashflag m_fPicture9, flh9
    Else
        frmfctvms.render_vmsflashflag m_fPicture4, flh4
        frmfctvms.render_vmsflashflag m_fPicture5, flh5
        frmfctvms.render_vmsflashflag m_fPicture6, flh6
        frmfctvms.render_vmsflashflag m_fPicture7, flh7
        frmfctvms.render_vmsflashflag m_fPicture8, flh8
        frmfctvms.render_vmsflashflag m_fPicture9, flh9
        frmfctvms.render_vmsflashflag m_fPicture10, flh10
    End If

    Exit Sub
ErrorHandler:
    Resume Next
End Sub

Private Sub ResizePicture(filename As String, pBox As PictureBox, lright As Boolean)        'For FCT VMS
  On Error Resume Next
    Dim lWidth      As Single, lHeight    As Single
    Dim lnewWidth   As Single, lnewHeight As Single
    Dim pPic As Picture
    Set pPic = LoadPicture(filename)
    'MsgBox "filename=" & filename
    'MsgBox "pPic.W=" & pPic.Width & ",pPic.H=" & pPic.Height
    lWidth = pBox.ScaleX(pPic.Width, vbHimetric, pBox.ScaleMode)
    lHeight = pBox.ScaleY(pPic.Height, vbHimetric, pBox.ScaleMode)
    lnewWidth = 0.8 * lWidth         '0.6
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
Private Sub ResizePicture_KPE(filename As String, pBox As PictureBox, Optional lCenter As Variant)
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
    If (IsMissing(lCenter)) Then        'show picture at left
        pBox.PaintPicture pPic, 20, 20, lnewWidth, lnewHeight
    ElseIf lCenter = 2 Then             'show picture at right
        pBox.CurrentX = 0
        pBox.CurrentY = 0
        pBox.PaintPicture pPic, (pBox.Width - lnewWidth - 20), 20, lnewWidth, lnewHeight
    Else                                'show picture at centre
        strdot = "......................"
        pBox.Width = pBox.TextWidth(strdot)
        'pBox.Height = 2 * (pBox.TextHeight(strdot) + pBox.TextHeight("ABCD"))
        pBox.CurrentX = 0
        pBox.CurrentY = 0
        pBox.PaintPicture pPic, (pBox.Width - lnewWidth) / 2, 1, lnewWidth, lnewHeight 'Show picture at center
    End If
    
    Set pBox.Picture = pBox.Image
  End Sub

Public Property Get GetJIRPosStr() As String
    GetJIRPosStr = gJIRStr
End Property

