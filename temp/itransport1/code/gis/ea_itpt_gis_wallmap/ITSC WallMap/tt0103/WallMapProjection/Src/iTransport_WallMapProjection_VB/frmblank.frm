VERSION 5.00
Begin VB.Form blank 
   Appearance      =   0  'Flat
   BackColor       =   &H80000005&
   BorderStyle     =   1  'Fixed Single
   Caption         =   "blank"
   ClientHeight    =   705
   ClientLeft      =   45
   ClientTop       =   435
   ClientWidth     =   945
   LinkTopic       =   "Form1"
   MaxButton       =   0   'False
   MinButton       =   0   'False
   ScaleHeight     =   705
   ScaleWidth      =   945
   StartUpPosition =   3  'Windows Default
   Visible         =   0   'False
   Begin VB.Timer RefreshTimer 
      Enabled         =   0   'False
      Left            =   120
      Top             =   120
   End
End
Attribute VB_Name = "blank"
Attribute VB_GlobalNameSpace = False
Attribute VB_Creatable = False
Attribute VB_PredeclaredId = True
Attribute VB_Exposed = False
Private Sub RefreshTimer_Timer()
    Dim intval As Integer
    Dim connchk As Boolean
    intval = CInt(gstrInterval)
    'MsgBox "Interval=" & intvaln
    gTimerOutCount = gTimerOutCount + 1
    'MsgBox "TCount=" & gTimerOutCount
    If gTimerOutCount >= intval Then
        'MsgBox "To refresh GIS map"
       Call Utilities.AutoRefresh_GISMap(g_mApp)    'It's time to refresh Map
       gTimerOutCount = 0
       
       'Call gLogMsgHandler("It's time to refresh Map, interval= " & intval)
    End If
    
End Sub
