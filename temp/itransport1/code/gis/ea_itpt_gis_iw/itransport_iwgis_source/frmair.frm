VERSION 5.00
Begin VB.Form frmair 
   Caption         =   "Form1"
   ClientHeight    =   2400
   ClientLeft      =   45
   ClientTop       =   435
   ClientWidth     =   6075
   LinkTopic       =   "Form1"
   ScaleHeight     =   2400
   ScaleWidth      =   6075
   StartUpPosition =   3  'Windows Default
   Begin VB.PictureBox Picture5 
      Appearance      =   0  'Flat
      BackColor       =   &H000080FF&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1092
      Left            =   3240
      Picture         =   "frmair.frx":0000
      ScaleHeight     =   1095
      ScaleWidth      =   1575
      TabIndex        =   4
      Top             =   0
      Width           =   1572
      Begin VB.Label Label1 
         Caption         =   "Label1"
         Height          =   252
         Left            =   840
         TabIndex        =   5
         Top             =   120
         Width           =   612
      End
   End
   Begin VB.PictureBox Picture4 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1092
      Left            =   1560
      ScaleHeight     =   1095
      ScaleWidth      =   1575
      TabIndex        =   3
      Top             =   1200
      Width           =   1572
   End
   Begin VB.PictureBox Picture3 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1092
      Left            =   0
      ScaleHeight     =   1095
      ScaleWidth      =   1455
      TabIndex        =   2
      Top             =   1200
      Width           =   1452
   End
   Begin VB.PictureBox Picture2 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1092
      Left            =   1560
      ScaleHeight     =   1095
      ScaleWidth      =   1575
      TabIndex        =   1
      Top             =   0
      Width           =   1572
   End
   Begin VB.PictureBox Picture1 
      Appearance      =   0  'Flat
      BackColor       =   &H80000013&
      BorderStyle     =   0  'None
      ForeColor       =   &H80000008&
      Height          =   1092
      Left            =   0
      ScaleHeight     =   1095
      ScaleWidth      =   1455
      TabIndex        =   0
      Top             =   0
      Width           =   1452
      Begin VB.Timer Timer1 
         Left            =   120
         Top             =   120
      End
   End
End
Attribute VB_Name = "frmair"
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
'Const cbtr_eqtid As String = "axrtp_rm501"
Dim cb_tr(1 To 60) As Double   'Picture1---Telecom Room Tempture for Control Building
Public lsizeflag1 As Boolean

'Const cbcr_eqtid As String = "axrtp_rm502"
Dim cb_cr(1 To 60) As Double   'Picture2---for Comms Room Tempture for Control Building
Public lsizeflag2 As Boolean

'Const fbtr_eqtid As String = "axrtp_rm201"
Dim fb_tr(1 To 60) As Double   'Picture3---for Telecom Room Tempture for Facility Building
Public lsizeflag3 As Boolean

'Const fbcr_eqtid As String = "axrtp_rm202"
Dim fb_cr(1 To 60) As Double   'Picture4---for Comms Room Tempture for Facility Building
Public lsizeflag4 As Boolean

Public tolsec As Long
'Dim airTable As ITable
'Public Property Set pApplication(inApplication As IApplication)
'  Set m_pApp = inApplication
'End Property
Private Sub Form_Load()
On Error GoTo ErrorHandler
    Dim icount As Integer
    
    Timer1.Enabled = True
    Timer1.Interval = 1000
    tolsec = 1
    'MsgBox "Step1"
'    If gfallback_flag Then
'        Set airTable = OpenGEOTable(gfbackDBfileDir, "GIS_PMCS_AIRCON_TEMP")
'    Else
        Set airTable = OpenSDETable("GISDBO.GIS_PMCS_AIRCON_TEMP")
'    End If
    Call InitAirConEQ
    
    Picture1.AutoRedraw = True
    lsizeflag1 = False
    Picture1_Resize
    'cb_tr(tolsec) = (tolsec Mod 5) + 20#
    cb_tr(tolsec) = 0
    Call Set_AirCon_TMValue(cbtr_eqtid)
    cb_tr(tolsec) = gCbtr
    Call render1(Picture1)
    
    Picture2.AutoRedraw = True
    lsizeflag2 = False
    Picture2_Resize
    'cb_cr(tolsec) = (tolsec Mod 5) + 20#
    cb_cr(tolsec) = 0
    
    Call Set_AirCon_TMValue(cbcr_eqtid)
    cb_cr(tolsec) = gCbcr
    Call render2(Picture2)
    
    Picture3.AutoRedraw = True
    lsizeflag3 = False
    Picture3_Resize
    'fb_tr(tolsec) = (tolsec Mod 5) + 20#
     fb_tr(tolsec) = 0
    
    Call Set_AirCon_TMValue(fbtr_eqtid)
    fb_tr(tolsec) = gFbtr
    Call render3(Picture3)
    
    Picture4.AutoRedraw = True
    lsizeflag4 = False
    Picture4_Resize
    'fb_cr(tolsec) = (tolsec Mod 5) + 20#
    fb_cr(tolsec) = 0
    
    Call Set_AirCon_TMValue(fbcr_eqtid)
    fb_cr(tolsec) = gFbtr
    Call render4(Picture4)
    'MsgBox cb_tr(tolsec) & "," & cb_cr(tolsec) & "," & fb_tr(tolsec) & "," & fb_cr(tolsec)
    'Picture5.AutoRedraw = True
    'Picture5.Line (0, 0)-(0, 0), vbBlack
    'Picture5_Resize
    
    Exit Sub
ErrorHandler:
    'MsgBox "Form_Load: " & Err.Description
    Resume Next
End Sub
Private Sub render1(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 50          ' Set to find range of data
    Minima = 0#
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.25)
    BorderXmax = Points * 1.25
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.1
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 5
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag1 Then
        For Ndx = YMin To YMax Step YDelta / 5
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 5) * 2
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    
    'Dim myArray As Variant
    'Dim myColor As Variant
    'myArray = Array("vi02", "vi04", "vi06", "vi08", "vi10")
    'myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'Dim iy As Integer
    'iy = 0
    'For Ndt = XMin To XMax Step XDelta / 5
    '    Txt = Trim(myArray(iy))
    '    obj.ForeColor = myColor(iy)
    '    obj.FontSize = 8
    '    iy = iy + 1
    '    obj.CurrentX = Ndt
    '    obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    '    obj.Print Txt
    'Next Ndt
    'obj.ForeColor = vbWhite
    'obj.FontSize = 8
    'Txt = "CB_TR"
    'obj.CurrentX = XDelta / 2
    'obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    'obj.Print Txt
    
    OldY = cb_tr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, cb_tr(icount)), vbGreen
        OldY = cb_tr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render1: " & Err.Description
    Resume Next
End Sub
Private Sub render2(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 50          ' Set to find range of data
    Minima = 0#
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.25)
    BorderXmax = Points * 1.25
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.1
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 5
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag2 Then
        For Ndx = YMin To YMax Step YDelta / 5
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 5) * 2
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    
    'Dim myArray As Variant
    'Dim myColor As Variant
    'myArray = Array("vi02", "vi04", "vi06", "vi08", "vi10")
    'myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'Dim iy As Integer
    'iy = 0
    'For Ndt = XMin To XMax Step XDelta / 5
    '    Txt = Trim(myArray(iy))
    '    obj.ForeColor = myColor(iy)
    '    obj.FontSize = 8
    '    iy = iy + 1
    '    obj.CurrentX = Ndt
    '    obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    '    obj.Print Txt
    'Next Ndt
    'obj.ForeColor = vbWhite
    'obj.FontSize = 8
    'Txt = "CB_CR"
    'obj.CurrentX = XDelta / 2
    'obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    'obj.Print Txt
    
    OldY = cb_cr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, cb_cr(icount)), vbGreen
        OldY = cb_cr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render2: " & Err.Description
    Resume Next
End Sub
Private Sub render3(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 50          ' Set to find range of data
    Minima = 0#
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.25)
    BorderXmax = Points * 1.25
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.1
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 5
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag3 Then
        For Ndx = YMin To YMax Step YDelta / 5
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 5) * 2
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    
    'Dim myArray As Variant
    'Dim myColor As Variant
    'myArray = Array("vi02", "vi04", "vi06", "vi08", "vi10")
    'myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'Dim iy As Integer
    'iy = 0
    'For Ndt = XMin To XMax Step XDelta / 5
    '    Txt = Trim(myArray(iy))
    '    obj.ForeColor = myColor(iy)
    '    obj.FontSize = 8
    '    iy = iy + 1
    '    obj.CurrentX = Ndt
    '    obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    '    obj.Print Txt
    'Next Ndt
    'obj.ForeColor = vbWhite
    'obj.FontSize = 8
    'Txt = "FB_TR"
    'obj.CurrentX = XDelta / 2
    'obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    'obj.Print Txt
    
    OldY = fb_tr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, fb_tr(icount)), vbGreen
        OldY = fb_tr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render3: " & Err.Description
    Resume Next
End Sub
Private Sub render4(obj As Object)
On Error GoTo ErrorHandler
    Dim Maxima      As Double       ' Extrema in Y
    Dim Minima      As Double       ' Extrema in Y
    Dim Points      As Integer      ' Number of data points in X
    Dim BorderXmin  As Double       ' Outer margin of graph left
    Dim BorderXmax  As Double       ' Ditto right
    Dim BorderYmin  As Double       ' Ditto bottom
    Dim BorderYmax  As Double       ' Ditto top
    Dim XMin        As Integer      ' Plot area minima in X
    Dim YMin        As Double       ' Plot area minima in Y
    Dim XMax        As Integer      ' Plot area maxima in X
    Dim YMax        As Double       ' Plot area maxima in Y
    Dim YDelta      As Double       ' Spread in Y
    Dim XDelta      As Integer      ' Spread in X
    Dim Ndx         As Double       ' Generic FOR...NEXT index
    Dim Ndt         As Integer
    Dim OldX        As Integer      ' Last point plotted X
    Dim OldY        As Double       ' Last point plotted Y
    Dim NewX        As Integer      ' This point plotted X
    Dim NewY        As Double       ' This point plotted Y
    Dim txt         As String       ' Legend text
    Dim icount      As Integer

    Maxima = 50          ' Set to find range of data
    Minima = 0#
    Points = 60             'No points in list

    Points = Points - 1             'Don't include endpoint
    BorderXmin = (Points * -0.25)
    BorderXmax = Points * 1.25
    YDelta = Abs(Maxima - Minima)

    BorderYmin = Minima - YDelta * 0.1
    BorderYmax = Maxima + YDelta * 0.2

    XMin = 0
    XMax = Points
    YMin = Minima
    YMax = Maxima
    XDelta = Abs(XMax - XMin)
   
    'obj.Cls
    obj.Scale (BorderXmin, BorderYmax)-(BorderXmax, BorderYmin)    'UL vs LR
    
    obj.Line (XMin, YMin)-(XMax, YMin), vbWhite  'I like green lines, change color to what you like - this is bottom
    obj.Line (XMin, YMin)-(XMin, YMax), vbWhite  'Left side
    obj.Line (XMax, YMin)-(XMax, YMax), vbWhite  'Right side
    obj.Line (XMin, YMax)-(XMax, YMax), vbWhite  'Top
    
    obj.DrawStyle = vbDot
    For Ndx = YMin To YMax Step YDelta / 5
        obj.Line (XMin, Ndx)-(XMax, Ndx), vbWhite
    Next Ndx

    obj.DrawStyle = vbSolid
    For Ndx = YMin To YMax Step YDelta / 10
        obj.Line (XMin, Ndx)-(Points * 0.02, Ndx), vbWhite  '2% is a nice length for a tick mark
    Next Ndx
    obj.FontSize = 8
    obj.ForeColor = vbWhite
    If lsizeflag4 Then
        For Ndx = YMin To YMax Step YDelta / 5
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    Else
        For Ndx = YMin To YMax Step (YDelta / 5) * 2
            'Txt = ((Format(Ndx, "0.000")))                       'Generate legend
            txt = Str(Ndx)
            'MsgBox "Txt=" & Txt
            obj.CurrentX = 0 - obj.TextWidth(txt & " ")     'Right justify
            obj.CurrentY = Ndx - (obj.TextHeight(txt)) / 2  'center around line
            obj.Print txt                                   'Print legend
            'obj.Print Format(Ndx, "0.000")
        Next Ndx
    End If
    
    'Dim myArray As Variant
    'Dim myColor As Variant
    'myArray = Array("vi02", "vi04", "vi06", "vi08", "vi10")
    'myColor = Array(vbBlue, vbGreen, vbRed, vbCyan, vbYellow)
    'Dim iy As Integer
    'iy = 0
    'For Ndt = XMin To XMax Step XDelta / 5
    '    Txt = Trim(myArray(iy))
    '    obj.ForeColor = myColor(iy)
    '    obj.FontSize = 8
    '    iy = iy + 1
    '    obj.CurrentX = Ndt
    '    obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    '    obj.Print Txt
    'Next Ndt
    'obj.ForeColor = vbWhite
    'obj.FontSize = 8
    'Txt = "FB_CR"
    'obj.CurrentX = XDelta / 2
    'obj.CurrentY = Maxima + YDelta * 0.2 / 2 - (obj.TextHeight(Txt)) / 3
    'obj.Print Txt
    
    OldY = fb_cr(1)
    OldX = 0
    NewX = 0
    For icount = 1 To tolsec
        obj.Line (OldX, OldY)-(NewX, fb_cr(icount)), vbGreen
        OldY = fb_cr(icount)         'Save old endpoint
        NewX = NewX + 1         'Advance right endpoint
        OldX = NewX - 1
    Next
       
    Exit Sub
ErrorHandler:
    'MsgBox "render4: " & Err.Description
    Resume Next
End Sub

Private Sub Form_Unload(Cancel As Integer)
    Set airTable = Nothing
End Sub

Private Sub Picture1_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag4 Then Exit Sub
    
    lsizeflag1 = Not lsizeflag1
    frmair.Picture1.Visible = False
    Picture1_Resize
    frmair.Picture1.Visible = True
End Sub

Private Sub Picture1_Resize()
    If lsizeflag1 Then
        If Screen.Width < 30720 Then
            frmair.Picture1.Left = (Screen.Width - frmair.Picture1.Width) / 2
        Else
            frmair.Picture1.Left = (Screen.Width / 2 - frmair.Picture1.Width) / 2
        End If
        frmair.Picture1.Top = (Screen.Height - frmair.Picture1.Height) / 2 - 300
        'frmair.Picture1.Left = 200
        frmair.Picture1.Height = 2815
        'frmair.Picture1.Top = Screen.Height - frmair.Picture1.Height - 2000
        frmair.Picture1.Width = 4935
        'frmair.Picture1.BorderStyle = 1
        'frmair.Picture1.BackColor = RGB(222, 232, 250)
        'frmair.Picture1.BackColor = RGB(255, 255, 213)
        frmair.Picture1.BackColor = RGB(0, 0, 64)
        'frmair.Picture1.Refresh
    Else
        frmair.Picture1.Width = 2500
        frmair.Picture1.Height = 1800
        frmair.Picture1.Top = Screen.Height - frmair.Picture1.Height - 6200
        frmair.Picture1.Left = 3300
        'MsgBox Screen.Width
        frmair.Picture1.BackColor = RGB(0, 38, 99)
        'frmair.Picture1.BorderStyle = 0
        'frmair.Picture1.Refresh
    End If
End Sub
Private Sub Picture2_DblClick()
    If lsizeflag1 Or lsizeflag3 Or lsizeflag4 Then Exit Sub
    lsizeflag2 = Not lsizeflag2
    frmair.Picture2.Visible = False
    Picture2_Resize
    frmair.Picture2.Visible = True
End Sub
Private Sub Picture2_Resize()
    If lsizeflag2 Then
        If Screen.Width < 30720 Then
            frmair.Picture2.Left = (Screen.Width - frmair.Picture2.Width) / 2
        Else
            frmair.Picture2.Left = (Screen.Width / 2 - frmair.Picture2.Width) / 2
        End If
        frmair.Picture2.Top = (Screen.Height - frmair.Picture2.Height) / 2 - 300
        'frmair.Picture2.Left = 200
        frmair.Picture2.Height = 2815
        'frmair.Picture2.Top = frmair.Picture1.Top - frmair.Picture2.Height - 100
        frmair.Picture2.Width = 4935
        'frmair.Picture2.BackColor = RGB(255, 255, 213)
        'frmair.Picture2.BackColor = RGB(222, 232, 250)
        frmair.Picture2.BackColor = RGB(0, 0, 64)
    Else
        frmair.Picture2.Width = 2500
        frmair.Picture2.Height = 1800
        frmair.Picture2.Top = Screen.Height - frmair.Picture2.Height - 3200
        frmair.Picture2.Left = 3300
        frmair.Picture2.BackColor = RGB(0, 38, 99)
        
    End If
End Sub

Private Sub Picture3_DblClick()
    If lsizeflag2 Or lsizeflag1 Or lsizeflag4 Then Exit Sub
    
    lsizeflag3 = Not lsizeflag3
    frmair.Picture3.Visible = False
    Picture3_Resize
    frmair.Picture3.Visible = True
End Sub

Private Sub Picture3_Resize()
    If lsizeflag3 Then
        If Screen.Width < 30720 Then
            frmair.Picture3.Left = (Screen.Width - frmair.Picture3.Width) / 2
        Else
            frmair.Picture3.Left = (Screen.Width / 2 - frmair.Picture3.Width) / 2
        End If
        frmair.Picture3.Top = (Screen.Height - frmair.Picture3.Height) / 2 - 300
        'frmair.Picture3.Left = 200
        frmair.Picture3.Height = 2815
        'frmair.Picture3.Top = frmair.Picture2.Top - frmair.Picture3.Height - 100
        frmair.Picture3.Width = 4935
        'frmair.Picture3.BackColor = RGB(255, 255, 213)
        'frmair.Picture3.BackColor = RGB(222, 232, 250)
        frmair.Picture3.BackColor = RGB(0, 0, 64)
    Else
        
        frmair.Picture3.Height = 1800
        frmair.Picture3.Width = 2500
        frmair.Picture3.Top = Screen.Height - frmair.Picture3.Height - 6200
        If Screen.Width < 30720 Then
            frmair.Picture3.Left = Screen.Width - 4300
        Else
            frmair.Picture3.Left = Screen.Width / 2 - 4300
        End If
        frmair.Picture3.BackColor = RGB(0, 38, 99)
        
    End If
End Sub

Private Sub Picture4_DblClick()
    If lsizeflag2 Or lsizeflag3 Or lsizeflag1 Then Exit Sub
    
    lsizeflag4 = Not lsizeflag4
    frmair.Picture4.Visible = False
    Picture4_Resize
    frmair.Picture4.Visible = True
End Sub

Private Sub Picture4_Resize()
    If lsizeflag4 Then
        If Screen.Width < 30720 Then
            frmair.Picture4.Left = (Screen.Width - frmair.Picture4.Width) / 2
        Else
            frmair.Picture4.Left = (Screen.Width / 2 - frmair.Picture4.Width) / 2
        End If
        frmair.Picture4.Top = (Screen.Height - frmair.Picture4.Height) / 2 - 300
        'frmair.Picture4.Left = 200
        frmair.Picture4.Height = 2815
        'frmair.Picture4.Top = frmair.Picture3.Top - frmair.Picture4.Height - 100
        frmair.Picture4.Width = 4935
        'frmair.Picture4.BackColor = RGB(255, 255, 213)
        'frmair.Picture4.BackColor = RGB(222, 232, 250)
        frmair.Picture4.BackColor = RGB(0, 0, 64)
    Else
        
        frmair.Picture4.Height = 1800
        frmair.Picture4.Width = 2500
        frmair.Picture4.Top = Screen.Height - frmair.Picture4.Height - 3000
        If Screen.Width < 30720 Then
            frmair.Picture4.Left = Screen.Width - 5700
        Else
            frmair.Picture4.Left = Screen.Width / 2 - 5700
        End If
            
        frmair.Picture4.BackColor = RGB(0, 38, 99)
    End If
End Sub

Private Sub Picture5_Resize()
    frmair.Picture5.Height = 1800
    frmair.Picture5.Width = 2500
    frmair.Picture5.Top = Screen.Height - frmair.Picture5.Height - 3000
    frmair.Picture5.Left = Screen.Width - 5700
    'frmair.Picture5.BackColor = RGB(0, 38, 99)
End Sub

Private Sub Timer1_Timer()          'Redraw Dynamic Charts
On Error GoTo ErrorHandler
    Dim icount As Integer
    Dim ii As Integer
    
    'Debug.Print tolsec
    If tolsec >= 60 Then
        'cb_tr(60) = cb_tr(1)      'Input New Value
        'cb_cr(60) = cb_cr(1)      'Input New Value
        'fb_tr(60) = fb_tr(1)      'Input New Value
        'fb_cr(60) = fb_cr(1)      'Input New Value
                
        cb_tr(60) = gCbtr
        cb_cr(60) = gCbcr
        fb_tr(60) = gFbtr
        fb_cr(60) = gFbcr
        For ii = 1 To 59
            cb_tr(ii) = cb_tr(ii + 1)
            cb_cr(ii) = cb_cr(ii + 1)
            fb_tr(ii) = fb_tr(ii + 1)
            fb_cr(ii) = fb_cr(ii + 1)
        Next
        
        Picture1.AutoRedraw = True
        Picture1.Cls
        Call render1(Picture1)
        
        Picture2.AutoRedraw = True
        Picture2.Cls
        Call render2(Picture2)
        
        Picture3.AutoRedraw = True
        Picture3.Cls
        Call render3(Picture3)
        
        Picture4.AutoRedraw = True
        Picture4.Cls
        Call render4(Picture4)
                
    Else
        tolsec = tolsec + 1
        'cb_tr(tolsec) = (tolsec Mod 5) + 20#
        'cb_cr(tolsec) = (tolsec Mod 5) + 20#
        'fb_tr(tolsec) = (tolsec Mod 5) + 20#
        'fb_cr(tolsec) = (tolsec Mod 5) + 20#
                
        cb_tr(tolsec) = gCbtr
        cb_cr(tolsec) = gCbcr
        fb_tr(tolsec) = gFbtr
        fb_cr(tolsec) = gFbcr
        Picture1.AutoRedraw = True
        Picture1.Cls
        Call render1(Picture1)
        
        Picture2.AutoRedraw = True
        Picture2.Cls
        Call render2(Picture2)
        
        Picture3.AutoRedraw = True
        Picture3.Cls
        Call render3(Picture3)
        
        Picture4.AutoRedraw = True
        Picture4.Cls
        Call render4(Picture4)
        
        'Picture5.AutoRedraw = True
        'Picture5.Line (0, 0)-(0, 0), vbBlack
        'Picture5.ZOrder 0
        'Picture5.Visible = True
    End If
    Exit Sub
ErrorHandler:
    'MsgBox "Timer1_Timer: " & Err.Description
    Resume
End Sub

