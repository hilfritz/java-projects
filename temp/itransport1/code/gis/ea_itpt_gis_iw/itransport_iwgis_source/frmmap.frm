VERSION 5.00
Object = "{C552EA90-6FBB-11D5-A9C1-00104BB6FC1C}#1.0#0"; "MapControl.ocx"
Object = "{831FDD16-0C5C-11D2-A9FC-0000F8754DA1}#2.0#0"; "MSCOMCTL.OCX"
Begin VB.Form frmmap 
   Caption         =   "LUS Layout Display"
   ClientHeight    =   10545
   ClientLeft      =   60
   ClientTop       =   345
   ClientWidth     =   9240
   LinkTopic       =   "Form1"
   ScaleHeight     =   10545
   ScaleWidth      =   9240
   StartUpPosition =   3  'Windows Default
   Begin esriMapControl.MapControl MapControl1 
      Height          =   10095
      Left            =   0
      OleObjectBlob   =   "frmmap.frx":0000
      TabIndex        =   1
      Top             =   480
      Width           =   9255
   End
   Begin MSComctlLib.Toolbar Toolbar1 
      Align           =   1  'Align Top
      Height          =   360
      Left            =   0
      TabIndex        =   0
      Top             =   0
      Width           =   9240
      _ExtentX        =   16298
      _ExtentY        =   635
      ButtonWidth     =   609
      ButtonHeight    =   582
      Appearance      =   1
      Style           =   1
      ImageList       =   "ImageList1"
      _Version        =   393216
      BeginProperty Buttons {66833FE8-8583-11D1-B16A-00C0F0283628} 
         NumButtons      =   2
         BeginProperty Button1 {66833FEA-8583-11D1-B16A-00C0F0283628} 
            Key             =   "Pan"
            Object.ToolTipText     =   "Pan"
            ImageIndex      =   1
            Style           =   2
         EndProperty
         BeginProperty Button2 {66833FEA-8583-11D1-B16A-00C0F0283628} 
            Key             =   "Monitor"
            Object.ToolTipText     =   "Monitor"
            ImageIndex      =   2
            Style           =   2
         EndProperty
      EndProperty
      Begin MSComctlLib.ImageList ImageList1 
         Left            =   6240
         Top             =   120
         _ExtentX        =   1005
         _ExtentY        =   1005
         BackColor       =   -2147483643
         ImageWidth      =   16
         ImageHeight     =   16
         MaskColor       =   16711935
         _Version        =   393216
         BeginProperty Images {2C247F25-8591-11D1-B16A-00C0F0283628} 
            NumListImages   =   2
            BeginProperty ListImage1 {2C247F27-8591-11D1-B16A-00C0F0283628} 
               Picture         =   "frmmap.frx":6073
               Key             =   "Pan"
            EndProperty
            BeginProperty ListImage2 {2C247F27-8591-11D1-B16A-00C0F0283628} 
               Picture         =   "frmmap.frx":6185
               Key             =   "Monitor"
            EndProperty
         EndProperty
      End
   End
End
Attribute VB_Name = "frmmap"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
Option Explicit
Private m_panCommand As ICommand
Private m_monCommand As ICommand
Private Sub Form_Load()
    Form_Resize
    'Picture1_Resize
    MapControl1.ShowScrollBars = False
    'MapControl1.MousePointer = esriPointerPan
    ZoomToScale
    Set MapControl1.CurrentTool = Nothing
    
    Set m_panCommand = New ESRI_PanZoom.Pan
    m_panCommand.OnCreate MapControl1.Object
    'Set m_monCommand = New ESRI_PanZoom.Monitor
    Set m_monCommand = New ESRI_PanZoom.Monitor
    m_monCommand.OnCreate MapControl1.Object
End Sub
Public Sub ZoomToScale()
  'Dim pMxDocument As IMxDocument
  Dim pActiveView As IActiveView
  Dim pDisplayTransform As IDisplayTransformation
    
  Set pActiveView = MapControl1.ActiveView
  Set pDisplayTransform = pActiveView.ScreenDisplay.DisplayTransformation
  pDisplayTransform.ScaleRatio = 7000
  pActiveView.Refresh
End Sub

Private Sub Form_Unload(Cancel As Integer)
    Set MapControl1.CurrentTool = Nothing
End Sub

Private Sub Toolbar1_ButtonClick(ByVal Button As MSComctlLib.Button)
    Set MapControl1.CurrentTool = Nothing
    Select Case Button.Key
      Case "Pan"
        'MapControl1.MousePointer = esriPointerPan
        m_panCommand.OnClick
        Set MapControl1.CurrentTool = m_panCommand
      Case "Monitor"
        m_monCommand.OnClick
        Set MapControl1.CurrentTool = m_monCommand
    End Select
End Sub
Private Sub Picture1_Resize()
  'Resize the mapcontrol to match the picture box
  'Picture1.Top = 0
  'Picture1.Left = 0
  'Picture1.Width = frmmap.Width
  'Picture1.Height = frmmap.Height - frmmap.Toolbar1.Height
  MapControl1.Top = 0
  MapControl1.Left = 0
  MapControl1.Width = frmmap.Width
  MapControl1.Height = frmmap.Height - frmmap.Toolbar1.Height

End Sub
Private Sub Form_Resize()
    
    If (ScaleWidth <> 0) Then
        Dim maptop As Integer, mapheight As Integer
        maptop = frmmap.Toolbar1.Top + frmmap.Toolbar1.Height
        mapheight = ScaleHeight - maptop
        If (mapheight > 0) Then
            'Picture1.Move 0, maptop, ScaleWidth, mapheight
            MapControl1.Move 0, maptop, ScaleWidth, mapheight
        End If
    End If
End Sub

