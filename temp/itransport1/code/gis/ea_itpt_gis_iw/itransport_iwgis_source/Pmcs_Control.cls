VERSION 1.0 CLASS
BEGIN
  MultiUse = -1  'True
  Persistable = 0  'NotPersistable
  DataBindingBehavior = 0  'vbNone
  DataSourceBehavior  = 0  'vbNone
  MTSTransactionMode  = 0  'NotAnMTSObject
END
Attribute VB_Name = "Pmcs_Control"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = True
Attribute VB_PredeclaredId = False
Attribute VB_Exposed = True
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 11/10/2004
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

Private m_lusFLayer As IFeatureLayer    ' For Tunnel LUS
Private m_tvmsFLayer As IFeatureLayer   'for Tunnel VMS
Private m_tptzFLayer As IFeatureLayer   'for Tunnel PTZ
Private m_tdetFLayer As IFeatureLayer   'for Tunnel DET

Private m_vjfFLayer As IFeatureLayer    'For PMCS Ventilation
Private m_vtsFLayer As IFeatureLayer
Private m_vvmFLayer As IFeatureLayer

Private m_airFLayer As IFeatureLayer    'For PMCS Air Condition

Private m_lpmFLayer As IFeatureLayer    'For PMCS Lighting
Private m_lblwFLayer As IFeatureLayer
Private m_lblgFLayer As IFeatureLayer
Private m_lnslsFLayer As IFeatureLayer

Private m_pumpFLayer As IFeatureLayer   'For PMCS Drainage
Private m_sumpFLayer As IFeatureLayer
Private m_sumsub As String

Private m_fireZoneFLayer As IFeatureLayer    'For PMCS Fire
Private m_rdFLayer As IFeatureLayer  'For expressway layer to search
Private m_kmFLayer As IFeatureLayer  'For expressway km Mark layer to search
Private m_svdFLayer As IFeatureLayer
Private m_spdFLayer As IFeatureLayer
Private m_spfFLayer As IFeatureLayer
Private m_snfFLayer As IFeatureLayer

Private m_powerFLayer As IFeatureLayer    'For PMCS Power
Private m_subsys As String

Private pcsGpLayer As esriCore.ICompositeLayer
Private WithEvents m_pTimer As Timer
Attribute m_pTimer.VB_VarHelpID = -1
Private WithEvents m_dispTimer As Timer
Attribute m_dispTimer.VB_VarHelpID = -1
Private m_fplanPicture As PictureBox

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
  m_fplanPicture.Visible = False
  Dim iret As Long
  iret = SetParent(m_fplanPicture.hwnd, m_pApp.hwnd)
  
  m_fplanPicture.Height = m_fplanPicture.TextHeight(text0)
  'm_fplanPicture.Top = 4500
  m_fplanPicture.Top = Screen.Height - m_fplanPicture.Height - 1500
  'm_fplanPicture.Left = 400 + (Screen.TwipsPerPixelX * 1280)
  m_fplanPicture.Left = 1000
  stext0 = text0
  m_fplanPicture.Visible = True
  'frmfireplan.render_fire_plan text0
  'm_dispTimer.Enabled = True
  m_dispTimer.Interval = 200
End Sub

Private Property Get ICommand_Bitmap() As esriCore.OLE_HANDLE
  Set m_pBitmap = LoadResPicture("PMCS", vbResBitmap)
  ICommand_Bitmap = m_pBitmap
End Property

Private Property Get ICommand_Caption() As String
  ICommand_Caption = "pmcs_Control"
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
  ICommand_Message = "PMCS Control"
End Property

Private Property Get ICommand_Name() As String
  ICommand_Name = "Itransport_Iwgis.pmcs_control"
End Property

Private Sub ICommand_OnClick()
On Error GoTo ErrorHandler
  'Initialize everything
  Dim pDoc As IMxDocument
  Dim pActiveView As IActiveView
  Dim pMap As IMap
  Set pDoc = m_pApp.Document
  Set pMap = pDoc.FocusMap
  Set pActiveView = pDoc.FocusMap
  
  'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
  'pMap.ClearSelection
  
  Set m_dispTimer = blankfrm.DispTimer
  Set m_fplanPicture = frmfireplan.pic_FirePlan
  m_fplanPicture.Visible = False
  Dim iret As Long
  iret = SetParent(m_fplanPicture.hwnd, m_pApp.hwnd)
  
  frmMapTips.Show
  Set m_pTimer = frmMapTips.tmrToolTip
  Set m_pPicture = frmMapTips.picToolTip
  Set m_pLabel = frmMapTips.lblToolTip
  
  frmMapTips.Visible = False
  m_pPicture.Visible = False
  m_pPicture.BackColor = vbInfoBackground
  
  'm_pLabel.ForeColor = vbInfoText
  'm_pLabel.AutoSize = True
  'm_pLabel.BackStyle = 0 ' transparent
  Exit Sub
ErrorHandler:
  'MsgBox "PMCSControl_OnCreate - " & Err.Description
  Resume Next
End Sub

Private Sub ICommand_OnCreate(ByVal hook As Object)
  Set m_pApp = hook
End Sub

Private Property Get ICommand_Tooltip() As String
  ICommand_Tooltip = "pmcs_Control"
End Property

Private Property Get ITool_Cursor() As esriCore.OLE_HANDLE
    ITool_Cursor = LoadResPicture("CPMCS", vbResCursor)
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
  frmfireplan.Visible = False
  Set m_fplanPicture = Nothing
  Unload frmfireplan
        
  Set m_pPicture = Nothing
  Set m_pLabel = Nothing
  Set m_pApp.CurrentTool = Nothing
  
  Unload frmMapTips
    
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

    Dim pDoc As IMxDocument, pMap As IMap, lLoop As Long, dCount As Long, lNum As Long, flag As Long
        Dim Player As ILayer
        Dim pdGpLayer As esriCore.ICompositeLayer
    Dim pActiveView As IActiveView
    Dim pFeat As esriCore.IFeature, NewFeat As esriCore.IFeature
    
    ITool_OnContextMenu = True
    
    Set pDoc = m_pApp.Document
    Set pMap = pDoc.FocusMap
    Set pActiveView = pDoc.FocusMap
    Set m_fireZoneFLayer = Nothing
    Set m_lusFLayer = Nothing
    flag = 0
    lNum = 0
    For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = "FIRE" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Function
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_FIRE_ZONE" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                            ShowContextMenuFire pMap
                            ITool_OnContextMenu = True
                            ' Let the application know that you handled the OnContextMenu event.
                            ' If you don't do this, the standard context menu will be displayed after
                            ' this custom context menu.
                            Exit For
                        End If
                    End If
                Next dCount
            End If
        ElseIf UCase(pMap.Layer(lLoop).name) = "LUS" Then
            Set Player = pMap.Layer(lLoop)
            If (TypeOf Player Is ICompositeLayer) Then
                Set pdGpLayer = pMap.Layer(lLoop)
                For dCount = 0 To pdGpLayer.Count - 1
                    If pdGpLayer.Layer(dCount).name = "GIS_TUN_LUS_ATTR" Then
                        If pdGpLayer.Layer(dCount).Visible Then
                            Set m_lusFLayer = pdGpLayer.Layer(dCount)
                            ' show affected lus and
                            ' actual pt on expressway
                            Set pMouseCursor = New MouseCursor
                            pMouseCursor.SetCursor 2
                            m_pApp.StatusBar.Message(0) = "Retrieving Expressway Link Infomation......"
                            
                            Dim pPt As IPoint
                            Dim strLocDetail As String
                            Set pPt = New Point
                            flag = ShowLus(pDoc, pActiveView, pMap, X, Y, pPt, strLocDetail)
                            'MsgBox "flag of ShowLus=" & flag
                            ITool_OnContextMenu = True
                            If flag = 0 Then
                                GoTo ExitFunction
                            Else
                                ' showLus operation is successful, assign flag back to 0
                                flag = 0
                            End If
                            
                            ' get rd and km map layer
                            Dim lLoop2 As Long, dCount2 As Long
                            For lLoop2 = 0 To pMap.LayerCount - 1
                                If UCase(pMap.Layer(lLoop2).name) = "BASIC_LAYERS" Then
                                    Set Player = pMap.Layer(lLoop2)
                                    If (Not TypeOf Player Is ICompositeLayer) Then GoTo ExitFunction
                                    
                                    Set pdGpLayer = pMap.Layer(lLoop2)
                                    For dCount2 = 0 To pdGpLayer.Count - 1
                                        If UCase(pdGpLayer.Layer(dCount2).name) = "GIS_CARRIAGEWAY_CATA" Then  'for expressway IR creation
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
                                wclause1 = "LOC_DETAIL = '" & strLocDetail & "' and ROADNAME = 'CTE'"
                                wclause2 = ""
'                                If strLocDetail = " " Then
'                                    wclause2 = "CAT = 'CATA'"
'                                Else
'                                    wclause2 = "CAT = 'SLIP_ROAD'"
'                                End If
                                'MsgBox "wclause1=" & wclause1
                                'MsgBox "wclause2=" & wclause2
                                Dim expfeat As IFeature
                                Set featcol = GetContainedFeats(pDoc, m_rdFLayer, m_kmFLayer, wclause1, wclause2, expfeat)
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
                                    'guser_id1 = "0"
                                    ExpTun_IRCreation "TUN", m_pApp, pFeat, m_kmFLayer, pPt, girstr, mflag, expfeat
                                    
                                    Dim tPt As IPoint
                                    Set tPt = pDoc.ActiveView.ScreenDisplay.DisplayTransformation.ToMapPoint(X, Y)
                                    Dim tunnelxy As String
                                    tunnelxy = Str$(Format(tPt.X, "######.##")) + "|" + Str$(Format(tPt.Y, "######.##"))
                                    'MsgBox tunnelxy
                                    girstr = girstr & "|" & tunnelxy
                                    'MsgBox "mflag=" & mflag
                                    If mflag = False Then GoTo ExitFunction
                                    'MsgBox "girstr=" & girstr
                                    'FlashFeature pFeat, m_pApp.Document
                                    'Highlight pFeat, m_rdFLayer, m_pApp.Document
                                    '------------------Creat And Pop up IR Menu---------------------------------------
                                    'MsgBox "Creat And Pop up IR Menu"
                                    PopUp_IRMenu m_pApp, X, Y, "TUN"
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
    Next
    Exit Function
ExitFunction:
    pMap.ClearSelection
    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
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
      
     'Init for fire plan display
     Set m_lusFLayer = Nothing
     Set m_tvmsFLayer = Nothing
     Set m_tptzFLayer = Nothing
     Set m_tdetFLayer = Nothing
     
     Set m_vjfFLayer = Nothing
     Set m_vtsFLayer = Nothing
     Set m_vvmFLayer = Nothing
     
     Set m_airFLayer = Nothing
     
     Set m_lpmFLayer = Nothing
     Set m_lblwFLayer = Nothing
     Set m_lblgFLayer = Nothing
     Set m_lnslsFLayer = Nothing
     
     Set m_pumpFLayer = Nothing
     Set m_sumpFLayer = Nothing
     m_sumsub = ""
     
     Set m_fireZoneFLayer = Nothing
     Set m_svdFLayer = Nothing
     Set m_spdFLayer = Nothing
     Set m_spfFLayer = Nothing
     Set m_snfFLayer = Nothing
     
     Set m_powerFLayer = Nothing
     m_subsys = ""
     
     m_dispTimer.Interval = 0
     frmfireplan.Visible = False
     Unload frmfireplan
        
     flag = 0
     lNum = 0
        
     For lLoop = 0 To pMap.LayerCount - 1
        If UCase(pMap.Layer(lLoop).name) = "FIRE" Then
            Set Player = pMap.Layer(lLoop)
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                Set pdGpLayer = pMap.Layer(lLoop)
                   For dCount = 0 To pdGpLayer.Count - 1
                       If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_FIRE_ZONE" Then
                           If pdGpLayer.Layer(dCount).Visible Then
                               Set m_fireZoneFLayer = pdGpLayer.Layer(dCount)
                               Exit For
                           End If
                       End If
                   Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "LUS" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    'MsgBox pdGpLayer.Count
                    For dCount = 0 To pdGpLayer.Count - 1
                        'MsgBox "SubLayer_Name=" & pdGpLayer.Layer(dCount).name
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_TUN_LUS_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_lusFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lusFLayer.name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_TUN_VMS_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_tvmsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_TUN_PTZ_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_tptzFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_TUN_FELS_TRAFFIC_ATTR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_tdetFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_tvmsFLayer.Name
                                'Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "VENTILATION_FAN" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
                If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_VENT_FAN" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_vjfFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_vjfFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_VENT_FAN_OVERVIEW" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_vjfFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_vjfFLayer.Name
                            End If
                        End If
                        'If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_VENT_LEVELBAR" Then
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_VENT_SECTION" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_vtsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_vtsFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "VENTILATION_QUALITY" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_VENT_AIRQUALITY" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_vvmFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_vvmFLayer.Name
                                Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "AIRCON" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_AIRCON_FAN" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_airFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_airFLayer.Name
                                Exit For
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "LIGHTING" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_LIGHTING_CONTROL" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_lpmFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lpmFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_LIGHTING_SWITCHING" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_lblwFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lblwFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_LIGHTING_SWITCHUNIT" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_lblgFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lblgFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_LIGHTING_LINEBAR" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_lnslsFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_lnslsFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "DRAINAGE_SUMP1" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_PUMP_1" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pumpFLayer = pdGpLayer.Layer(dCount)
                                m_sumsub = "SUMP1"
                                'MsgBox "SubLayer_Name=" & m_pumpFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_SUMPBAR_1" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_sumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP1"
                                'MsgBox "SubLayer_Name=" & m_sumpFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
         If UCase(pMap.Layer(lLoop).name) = "DRAINAGE_SUMP2" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_PUMP_2" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP2"
                                'MsgBox "SubLayer_Name=" & m_pumpFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_SUMPBAR_2" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_sumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP2"
                                'MsgBox "SubLayer_Name=" & m_sumpFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
         If UCase(pMap.Layer(lLoop).name) = "DRAINAGE_SUMP3" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_PUMP_3" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP3"
                                'MsgBox "SubLayer_Name=" & m_pumpFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_SUMPBAR_3" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_sumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP3"
                                'MsgBox "SubLayer_Name=" & m_sumpFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "DRAINAGE_SUMP4" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_PUMP_4" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP4"
                                'MsgBox "SubLayer_Name=" & m_pumpFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_SUMPBAR_4" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_sumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP4"
                                'MsgBox "SubLayer_Name=" & m_sumpFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "DRAINAGE_SUMP5" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_PUMP_5" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_pumpFLayer = pdGpLayer.Layer(dCount)
                                 m_sumsub = "SUMP5"
                                'MsgBox "SubLayer_Name=" & m_pumpFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_DRAINAGE_SUMPBAR_5" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_sumpFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_sumpFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "FIRE" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_FIRE_DOOR_STAIRCASE (VDO)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_svdFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_svdFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_FIRE_DOOR_STAIRCASE (PDO)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_spdFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_sumpFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_FIRE_STAIRCASE_FAN (PFA)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_spfFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_spfFLayer.Name
                            End If
                        End If
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_FIRE_STAIRCASE_FAN (NFA)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_snfFLayer = pdGpLayer.Layer(dCount)
                                'MsgBox "SubLayer_Name=" & m_snfFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "POWER_CB" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_POWER_EQUIP_CB (CIR)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_powerFLayer = pdGpLayer.Layer(dCount)
                                m_subsys = "CB"
                                'MsgBox "SubLayer_Name=" & m_powerFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "POWER_FB1" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_POWER_EQUIP_FB1 (CIR)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_powerFLayer = pdGpLayer.Layer(dCount)
                                m_subsys = "FB1"
                                'MsgBox "SubLayer_Name=" & m_powerFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "POWER_FB2" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_POWER_EQUIP_FB2 (CIR)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_powerFLayer = pdGpLayer.Layer(dCount)
                                m_subsys = "FB2"
                                'MsgBox "SubLayer_Name=" & m_powerFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "POWER_FB3" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_POWER_EQUIP_FB3 (CIR)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_powerFLayer = pdGpLayer.Layer(dCount)
                                m_subsys = "FB3"
                                'MsgBox "SubLayer_Name=" & m_powerFLayer.Name
                            End If
                        End If
                    Next dCount
            End If
        End If
        If UCase(pMap.Layer(lLoop).name) = "POWER_FB4" Then
            Set Player = pMap.Layer(lLoop)
            'MsgBox "GLayer_Name=" & Player.Name
            If (Not TypeOf Player Is ICompositeLayer) Then Exit Sub
            If Player.Visible Then
                    Set pdGpLayer = pMap.Layer(lLoop)
                    For dCount = 0 To pdGpLayer.Count - 1
                        If UCase(pdGpLayer.Layer(dCount).name) = "GIS_PMCS_POWER_EQUIP_FB4 (CIR)" Then
                            If pdGpLayer.Layer(dCount).Visible Then
                                Set m_powerFLayer = pdGpLayer.Layer(dCount)
                                m_subsys = "FB4"
                                'MsgBox "SubLayer_Name=" & m_powerFLayer.Name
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
     Dim lIndex1 As Long, lIndex0 As Long, sString0 As String, sString1 As String
     Dim pFilter As ISpatialFilter, pFeatCursor As IFeatureCursor, pPt As IPoint
     Dim pTopo As ITopologicalOperator, pBufGeom As IGeometry, pApp As IMxApplication
     Dim pFeat As IFeature
     Dim pFeatureClass As IFeatureClass
     Dim strShapeFieldName As String
    
     Set pApp = m_pApp
     Set pPt = pApp.Display.DisplayTransformation.ToMapPoint(m_pX, m_pY)
     Set pTopo = pPt
     Set pFilter = New SpatialFilter
     'Set pBufGeom = pTopo.Buffer(40) '10
     Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
     Set pFilter.Geometry = pBufGeom
     pFilter.SpatialRel = esriSpatialRelIntersects
       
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
            Dim mconn As ADODB.Connection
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
            Dim fplanstr As String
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
     '---------------------------For LUS Control-----------------------------------------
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
            'MsgBox "Can't find a LUS Feature"
            flag = 0
        Else
            'MsgBox "Find a LUS Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("LUS", "LUS", sString0)
            'MsgBox "The LUS Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '---------------------------For Tunnel VMS Control-----------------------------------------
     If flag = 0 And (Not m_tvmsFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_tvmsFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a VMS Feature"
            flag = 0
        Else
            'MsgBox "Find a VMS Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            lIndex1 = pFeat.Fields.FindField("TYPE")
            If lIndex1 = -1 Then
                'MsgBox "There is no GIS_VMS_ATTR.TYPE field."
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex1)) Then sString1 = pFeat.Value(lIndex1)
            'MsgBox "sString=" & sString1
            FlashFeature pFeat, pDoc
            Select Case sString1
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
                Case "TTP":
                    Call Send_messageEQ_CTL("VMS", "TTP", sString0)
                Case "TIP":
                    Call Send_messageEQ_CTL("VMS", "TIP", sString0)
                Case "TEP":
                    Call Send_messageEQ_CTL("VMS", "TEP", sString0)
            End Select
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '---------------------------For Tunnel PTZ Control-----------------------------------------
     If flag = 0 And (Not m_tptzFLayer Is Nothing) Then
        'MsgBox "name=" & m_tptzFLayer.name
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_tptzFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = "EWAY_CODE=0"
        'MsgBox "name=" & pFeatureClass.AliasName
        
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
        
        If pFeat Is Nothing Then
            'MsgBox "Can't find a SCM Feature"
            flag = 0
        Else
            'MsgBox "Find a SCM Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("CAM", "PTZ", sString0)
            'MsgBox "The CAM: PTZ Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '---------------------------For Tunnel DET Control-----------------------------------------
     If flag = 0 And (Not m_tdetFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_tdetFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        pFilter.whereClause = "(EWAY_CODE = 0 OR EWAY_CODE > 8) AND EQT_TYPE = 'det'"
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a SCM Feature"
            flag = 0
        Else
            'MsgBox "Find a det Feature"
            'Only det controlled on CTE Tunnel
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("CAM", "DET", sString0)
            'MsgBox "The CAM: Tunnel DET Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub

        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS Ventilation: Jet Fan Control-------------------------
    If flag = 0 And (Not m_vjfFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_vjfFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Jet Fan Feature"
            flag = 0
        Else
            'MsgBox "Find a Jet Fan Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "JFA", sString0)
            'MsgBox "The PMCS: JFA Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
      '--------------------For PMCS Ventilation: TUNNEL SECTION Control-------------------------
    If flag = 0 And (Not m_vtsFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
        Set pFilter.Geometry = pBufGeom
        
        Set pFeatureClass = m_vtsFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find TUNNEL SECTION Feature"
            flag = 0
        Else
            'MsgBox "Find TUNNEL SECTION Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            If UCase(Mid(sString0, 3, 3)) = "TSF" Then
                FlashFeature pFeat, pDoc
                Call Send_messageEQ_CTL("PMCS", "TSF", sString0)
                'MsgBox "The PMCS: TSF Control Command is sent to CCM for Eqt_id=" & sString0
            End If
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '--------------------For PMCS Ventilation: AirQuality Control-------------------------
     If flag = 0 And (Not m_vvmFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "TYPE='vis'"
        
        Set pFeatureClass = m_vvmFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Visibility Meter Feature"
            flag = 0
        Else
            'MsgBox "Find a Visibility Meter Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "VIS", sString0)
            'MsgBox "The PMCS: VIS Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS Air-Condition Control-------------------------
     If flag = 0 And (Not m_airFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 15)
        Set pFilter.Geometry = pBufGeom
              
        Set pFeatureClass = m_airFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Air-Condition Feature"
            flag = 0
        Else
            'MsgBox "Find a Air-Condition Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "AIR", sString0)
            'MsgBox "The PMCS: AIR Control Command is sent to CCM for Eqt_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '--------------------For PMCS Lighting: Photometer Control-------------------------
     If flag = 0 And (Not m_lpmFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
        Set pFilter.Geometry = pBufGeom
              
        Set pFeatureClass = m_lpmFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Air-Condition Feature"
            flag = 0
        Else
            'MsgBox "Find a Air-Condition Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID") 'LC_ID
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "PHO", sString0)
            'MsgBox "The PMCS Lighting: PhotoMeter Control Command(PHO) is sent to CCM for LC_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '--------------------For PMCS: Boost Lighting switching Control-------------------------
     If flag = 0 And (Not m_lblwFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
        Set pFilter.Geometry = pBufGeom
              
        Set pFeatureClass = m_lblwFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Air-Condition Feature"
            flag = 0
        Else
            'MsgBox "Find a Air-Condition Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID") 'LS_ID
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "BSW", sString0)
            'MsgBox "The PMCS Boost Lighting Switching Control Command (BSW) is sent to CCM for LS_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Boost Lighting Group Control-------------------------
     If flag = 0 And (Not m_lblgFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
        Set pFilter.Geometry = pBufGeom
              
        Set pFeatureClass = m_lblgFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Air-Condition Feature"
            flag = 0
        Else
            'MsgBox "Find a Air-Condition Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID") 'LS_ID
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "BLG", sString0)
            'MsgBox "The PMCS Boost Lighting Group Control Command (BLG) is sent to CCM for LS_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Line Lighting Control-------------------------
     If flag = 0 And (Not m_lnslsFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
        Set pFilter.Geometry = pBufGeom
              
        Set pFeatureClass = m_lnslsFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Air-Condition Feature"
            flag = 0
        Else
            'MsgBox "Find a Air-Condition Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID") 'LLS_ID
            If lIndex0 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "LLS_id=" & sString0
            lIndex1 = pFeat.Fields.FindField("DIM_EQT_ID")
            If lIndex1 = -1 Then
                Exit Sub
            End If
            If Not IsNull(pFeat.Value(lIndex1)) Then sString1 = CStr(pFeat.Value(lIndex1))
            'MsgBox "Dim_Eqt_id=" & sString1
            
            Dim strlls As String
            strlls = UCase(Left(sString0, 5))
            'MsgBox "strlls=" & strlls
            
            Select Case strlls
                Case "AXLLN"
                    frmllc.Llsdir = "LLN"
                Case "AXLLS"
                    frmllc.Llsdir = "LLS"
            End Select
             'MsgBox "llsdir is set"
            FlashFeature pFeat, pDoc
            
            frmllc.llsnEqtid = sString0
            frmllc.lswEqtid = sString1
            'MsgBox "Eqtid is set"
            Dim pT As POINTAPI, lresult As Long
            lresult = GetCursorPos(pT)
            frmllc.Left = pT.X * Screen.TwipsPerPixelX + 50
            frmllc.Top = pT.Y * Screen.TwipsPerPixelY + 50
            frmllc.Show vbModal
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '--------------------For PMCS: Drainage Pump Control-------------------------
     If flag = 0 And (Not m_pumpFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 10)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "SUBSYS='" & m_sumsub & "'"
        Set pFeatureClass = m_pumpFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find a Drainage PUmp Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Pump Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            Dim dpid As String
            dpid = ""
            If sString0 <> "" Then dpid = UCase(Trim(Left(sString0, 5)))
            'MsgBox "dpid=" & dpid
            Select Case dpid
                Case "AXTMP"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "TMP", sString0)
                    'MsgBox "The PMCS Drainage: TMP Control Command is sent to CCM for EQT_id=" & sString0
                Case "AXCLP"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "CLP", sString0)
                    'MsgBox "The PMCS Drainage: CLP Control Command is sent to CCM for EQT_id=" & sString0
                Case "AXDWP"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "DWP", sString0)
                    'MsgBox "The PMCS Drainage: DWP Control Command is sent to CCM for EQT_id=" & sString0
            End Select
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Drainage Sump Control-------------------------
     If flag = 0 And (Not m_sumpFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 3)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "SUBSYS='" & m_sumsub & "'"
        Set pFeatureClass = m_sumpFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find Drainage Sump Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Sump Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            Dim dsid As String
            dsid = ""
             If sString0 <> "" Then dsid = UCase(Trim(Left(sString0, 5)))
            'MsgBox "dsid=" & dsid
            Select Case dsid
                Case "AXTMS"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "TMS", sString0)
                    'MsgBox "The PMCS Drainage: TMS Control Command is sent to CCM for EQT_id=" & sString0
                Case "AXCLS"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "CLS", sString0)
                    'MsgBox "The PMCS Drainage: CLS Control Command is sent to CCM for EQT_id=" & sString0
                Case "AXDWS"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "DWS", sString0)
                    'MsgBox "The PMCS Drainage: DWS Control Command is sent to CCM for EQT_id=" & sString0
            End Select
            Exit Sub
        End If
    Else
        flag = 0
    End If
     '--------------------For PMCS: Fire Vehicle Door Control-------------------------
     If flag = 0 And (Not m_svdFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "TYPE='vdo'"
        Set pFeatureClass = m_svdFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find Drainage Sump Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Sump Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "VDO", sString0)
            'MsgBox "The PMCS Vehicle Door(VDO) Control Command is sent to CCM for EQT_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Fire Pedestrian Door Control-------------------------
     If flag = 0 And (Not m_spdFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "TYPE='pdo'"
        Set pFeatureClass = m_spdFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find Drainage Sump Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Sump Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "PDO", sString0)
            'MsgBox "The PMCS Pedestrian Door(PDO) Control Command is sent to CCM for EQT_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Fire Pressurization Fan Control-------------------------
     If flag = 0 And (Not m_spfFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 8)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "TYPE='pfa'"
        Set pFeatureClass = m_spfFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find Drainage Sump Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Sump Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "PFA", sString0)
            'MsgBox "The PMCS Pedestrian Door(PFA) Control Command is sent to CCM for EQT_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Fire ES Normal Fan Control-------------------------
     If flag = 0 And (Not m_snfFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 4)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "TYPE='nfa'"
        Set pFeatureClass = m_snfFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find Drainage Sump Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Sump Feature"
            flag = 1
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            FlashFeature pFeat, pDoc
            Call Send_messageEQ_CTL("PMCS", "NFA", sString0)
            'MsgBox "The PMCS Pedestrian Door(NFA) Control Command is sent to CCM for EQT_id=" & sString0
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '--------------------For PMCS: Power Control-------------------------
     If flag = 0 And (Not m_powerFLayer Is Nothing) Then
        Set pBufGeom = pTopo.Buffer(pDoc.SearchTolerance * 2)
        Set pFilter.Geometry = pBufGeom
        pFilter.whereClause = "SUBSYS='" & m_subsys & "'"
        Set pFeatureClass = m_powerFLayer.FeatureClass
        strShapeFieldName = pFeatureClass.ShapeFieldName
        Set pFilter.OutputSpatialReference(strShapeFieldName) = pMap.SpatialReference
        pFilter.GeometryField = pFeatureClass.ShapeFieldName
        Set pFeatCursor = pFeatureClass.Search(pFilter, False)
        Set pFeat = pFeatCursor.NextFeature
         
        If pFeat Is Nothing Then
            'MsgBox "Can't find Drainage Sump Feature"
            flag = 0
        Else
            'MsgBox "Find a Drainage Sump Feature"
            flag = 1
           
            lIndex0 = pFeat.Fields.FindField("EQT_ID")
            If lIndex0 = -1 Then
                Exit Sub
            End If
            sString0 = ""
            If Not IsNull(pFeat.Value(lIndex0)) Then sString0 = CStr(pFeat.Value(lIndex0))
            'MsgBox "eqt_id=" & sString0
            Dim powerid As String
            powerid = ""
            If sString0 <> "" Then powerid = UCase(Trim(Left(sString0, 5)))
            Select Case powerid
                Case "AXLMO"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "LMO", sString0)
                    'MsgBox "The PMCS Pedestrian Door(LMO) Control Command is sent to CCM for EQT_id=" & sString0
                Case "AXGEN"
                    FlashFeature pFeat, pDoc
                    Call Send_messageEQ_CTL("PMCS", "GEN", sString0)
                    'MsgBox "The PMCS Pedestrian Door(GEN) Control Command is sent to CCM for EQT_id=" & sString0
            End Select
            Exit Sub
        End If
    Else
        flag = 0
    End If
    '-----------------------------end-----------------------------------------------------------
    Exit Sub
EH:
  'MsgBox "PMCSControl_OnMouseDown: " & Err.Description
  Resume Next
End Sub

Private Sub ITool_OnMouseMove(ByVal Button As Long, ByVal Shift As Long, ByVal X As Long, ByVal Y As Long)
On Error Resume Next
  m_pX = X
  m_pY = Y
  If m_pTimer.Interval = 0 Then  ' start the timer
    m_pLastX = X
    m_pLastY = Y
    m_pTimer.Interval = 100
  Else  ' hide the tooltip
    frmMapTips.Visible = False
    m_pPicture.Visible = False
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
End Sub
Private Sub m_pTimer_Timer()
On Error GoTo EH
  If m_pX = m_pLastX And m_pY = m_pLastY Then
    ' mouse didn't move
    'For Mouse Over Layer
  Else ' start over at the current location
    m_pLastX = m_pX
    m_pLastY = m_pY
  End If
  
  Exit Sub
  
EH:
  'MsgBox "PMCSControl_m_pTimer_Timer: " & Err.Description
  Resume Next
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
        If pFeature.Class.AliasName = "GIS_PMCS_FIRE_ZONE" Then
            fireZoneSelected = True
        End If
        Set pFeature = pSelected.Next
    Loop
    
    If Not fireZoneSelected Then
        ' no fire zone selected
        Exit Sub
    End If
    'pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
    'pMap.ClearSelection
    'pDoc.FocusMap.ClearSelection
    ''If the target layer is not found, then unset the tool
    
    If m_fireZoneFLayer Is Nothing Then
       MsgBox "Could not find fire zone layer."
       'Set m_pApp.CurrentTool = Nothing
       Exit Sub
    End If
       
    ' Add some code to show a custom context menu when there is a right click.
    ' This example creates a new context menu with one macro item
    Dim pFirePlanContMenu As ICommandBar
    Dim pitem As ICommandItem
    ' Create a new context menu
    Set pFirePlanContMenu = m_pApp.Document.CommandBars.Create("FirePlanContextMenu", esriCmdBarTypeShortcutMenu)
    ' Add an item to it
    Set pitem = pFirePlanContMenu.CreateMacroItem("Activate", 4, "Normal.ThisDocument.Activate_plan")
    Set pitem = pFirePlanContMenu.CreateMacroItem("De-Activate", 4, "Normal.ThisDocument.DeActivate_plan")
    ' Display the menu
    pFirePlanContMenu.Popup
End Sub
Private Function GetContainedFeats(pDoc As IMxDocument, artLayer As IFeatureLayer, kmLayer As IFeatureLayer, wclause1 As String, wclause2 As String, ByRef pFeat As IFeature) As Collection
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
     Set GetContainedFeats = Nothing
     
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
     Set GetContainedFeats = pFeatures
     
     Set pFeatures = Nothing
Exit Function
ErrorHandler:
  MsgBox "Pmcs_Control: GetCotainedFeats---  " & Err.Description
  Resume Next
End Function
Private Function ShowLus(pDoc As IMxDocument, pActiveView As IActiveView, pMap As IMap, X As Long, Y As Long, ByRef pPt As IPoint, ByRef strLocDetail As String) As Integer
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
'        If gfallback_flag Then
'            Set pCur = SpatialQuery(OpenGEOFeatureClass(gfbackDBfileDir, "GIS_TUN_BOX"), pPt, esriSpatialRelIntersects, "")
'        Else
            Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_TUN_BOX", gisdbopr_user, gisdbopr_password), pPt, esriSpatialRelIntersects, "")
'        End If
        Set pFeat = pCur.NextFeature
        Do While Not pFeat Is Nothing
            tmp = pFeat.Value(pFeat.Fields.FindField("NAME"))
            'MsgBox "tmp = " & tmp
            If tmp = "CS_TUN" Or tmp = "KJ_TUN" Or tmp = "TUN" Then
                Set pPolygon = pFeat.Shape
                'MsgBox "tmp = " & tmp
                'MsgBox "BOX_OBJECTID = " & pFeat.Value(pFeat.Fields.FindField("OBJECTID"))
                Exit Do
            End If
            Set pFeat = pCur.NextFeature
        Loop
        
        'get center line feature
        If pPolygon Is Nothing Then
            MsgBox "Attempt to create IR start point on an invalid location"
            ShowLus = 0
            Exit Function
        End If
'        If gfallback_flag Then
'            Set pCur = SpatialQuery(OpenGEOFeatureClass(gfbackDBfileDir, "GIS_TUN_OUTLINE"), pPolygon, esriSpatialRelIntersects, "NAME like 'cc*_*' or NAME = ' '")
'        Else
        'MsgBox "bf spat"
            Set pCur = SpatialQuery(OpenSDEFeatureClass("GISDBO.GIS_TUN_OUTLINE", gisdbopr_user, gisdbopr_password), pPolygon, esriSpatialRelIntersects, "NAME like 'cc%_%' or NAME = ' '")
'        End If
        
        Dim name As String
        Dim eway_code As Variant ' not all outline has outlineid, some maybe null
        Set pFeat = pCur.NextFeature
        '---------check feat count-------------------------
'        Dim cont As Integer
'        cont = 0
'        Do While Not pFeat Is Nothing
'            tmp = pFeat.Value(pFeat.Fields.FindField("NAME"))
'            cont = cont + 1
'            MsgBox "NAME = " & tmp
'            Set pFeat = pCur.NextFeature
'        Loop
'         MsgBox "cont= " & cont
        '----------------------------------
        If Not pFeat Is Nothing Then
           'MsgBox "Has pFeat"
            Set pCurve = pFeat.Shape
            name = pFeat.Value(pFeat.Fields.FindField("NAME"))
            eway_code = pFeat.Value(pFeat.Fields.FindField("OUTLINEID"))
            'MsgBox "selected_name=" & name
            'MsgBox "OUTLINEID=" & eway_code
            If IsNull(eway_code) Then
                eway_code = -1
            End If
        Else
            MsgBox "Cannot create IR : cannot find matching outline feature"
            ShowLus = 0
            Exit Function
        End If
    
        'query distance(km) and dir with the point
        Dim actualMs As Double
        pCurve.QueryPointAndDistance esriNoExtension, pPt, False, pNearPoint, DistOnCurve, nearDist, bRight
        actualMs = pNearPoint.M
        'MsgBox "MValue out=" & actualMs
        'check if clicked pt is exactly on a lus
        'if it's exactly on lus, + or - 10 metres
        Dim offset As Double
        offset = 0#
        Set pCur = SpatialQuery(m_lusFLayer.FeatureClass, pPt, esriSpatialRelIntersects, "")
        Set pFeat = pCur.NextFeature
        If Not pFeat Is Nothing Then
            offset = 10#
        End If
        
        'select the row of lus affected (down point)
        Dim lane As String
        Set pFeat = Nothing
        lane = "1"
        pQueryFilter.whereClause = ""
        If InStr(name, "tunn") > 0 Or InStr(name, "cten") > 0 Then  ' northbound tunnel entrance n exit
            actualMs = actualMs + offset
            If InStr(name, "ent") > 0 Then
                pQueryFilter.whereClause = "DST_TUN < " & actualMs
            ElseIf InStr(name, "exi") > 0 Then
                pQueryFilter.whereClause = "DST_TUN < " & actualMs
            End If
        ElseIf InStr(name, "tuns") > 0 Or InStr(name, "ctes") > 0 Then ' southbound tunnel entrance n exit
            actualMs = actualMs - offset
            If InStr(name, "ent") > 0 Then
                pQueryFilter.whereClause = "DST_TUN > " & actualMs
            ElseIf InStr(name, "exi") > 0 Then
                pQueryFilter.whereClause = "DST_TUN > " & actualMs
            End If
        ElseIf InStr(name, "tun") > 0 Then ' special for southbound tunnel merchant entrance "ccent_tunmech
            actualMs = actualMs - offset
            If InStr(name, "ent") > 0 Then
                pQueryFilter.whereClause = "DST_TUN > " & actualMs
            ElseIf InStr(name, "exi") > 0 Then
                pQueryFilter.whereClause = "DST_TUN > " & actualMs
            End If
        Else ' main portal
            If bRight Then
                actualMs = actualMs - offset
                pQueryFilter.whereClause = "dir = 2 and DST_TUN > " & actualMs
            Else
                actualMs = actualMs + offset
                pQueryFilter.whereClause = "dir = 1 and DST_TUN < " & actualMs
            End If
        End If
       
        If pQueryFilter.whereClause <> "" Then
            pQueryFilter.whereClause = pQueryFilter.whereClause & " and eway_code = " & eway_code
            'MsgBox pQueryFilter.whereClause
            Set pFeat = GetClosestFeature2(pPt, 1000, pQueryFilter, m_lusFLayer.FeatureClass)
            'MsgBox pQueryFilter.whereClause
            If Not pFeat Is Nothing Then
                lane = Trim(pFeat.Value(pFeat.Fields.FindField("EQT_ID")))
                lane = Right(lane, 1)
                pQueryFilter.whereClause = pQueryFilter.whereClause & " and eqt_id like '%" & lane & "'"
                'If gfallback_flag Then pQueryFilter.whereClause = pQueryFilter.whereClause & " and eqt_id like '*" & lane & "'"
                
                Set pCur = m_lusFLayer.FeatureClass.Search(pQueryFilter, False)
                HighlightFeatures pCur, m_lusFLayer, pDoc
            Else
              'MsgBox "feat is nth in highlight"
            End If
        End If
       
        'ask for confirmation to create ir
        'If MsgBox("Confirm Create IR here?", vbOKCancel) = vbCancel Then
        '    pActiveView.PartialRefresh esriViewGeoSelection, Nothing, Nothing
        '    pMap.ClearSelection
        '    ShowLus = 0
        '    Exit Function
        'End If
            
        'if yes, get the expressway feature
        pQueryFilter.whereClause = "LOC_DETAIL = '" & name & "' and ROADNAME = 'CTE'"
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
            Set pCurve = pFeat.Shape

        Else
            'MsgBox pQueryFilter.whereClause
            MsgBox "Cannot create IR : cannot find matching expressway feature"
            ShowLus = 0
            Exit Function
        End If
        
        If bRight Then
            offset = (lane * 3.5) / 2
        Else
            offset = -1 * (lane * 3.5) / 2
        End If
        m_pApp.StatusBar.Message(0) = "Offset : " & CStr(offset)
        'MsgBox offset
         'MsgBox "MValue in=" & actualMs
        Set pPt = FindPointRouteLocation(pExpFC, "ROADNAME", "CTE", "LOC_DETAIL = '" & name & "'", actualMs, offset)
        strLocDetail = name
        'shift normal line from km of expressway to either left or right of exp (15m - 20m)
        'the to point of the normal line will be the IR point
''''        Dim pNormal As esriCore.ILine
''''        Set pNormal = New esriCore.Line
''''        If bRight Then
''''            'pCurve.QueryNormal esriNoExtension, DistOnCurve, False, lane * 2 - 1.5, pNormal
''''            pCurve.QueryNormal esriNoExtension, DistOnCurve, False, 0, pNormal
''''        Else
''''            'pCurve.QueryNormal esriNoExtension, DistOnCurve, False, -1 * (lane * 2 - 1.5), pNormal
''''
''''        End If
''''
''''        Set pPt = pNormal.ToPoint
        ShowLus = 1
        'MsgBox pPt.X & "," & pPt.Y
End Function


