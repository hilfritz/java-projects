Attribute VB_Name = "OracleDB"
'-----------------------IW_GIS Module -------------------------
'Company Name: CET Technologies Pte Ltd
'Author Name : Zhang Li
'Last Date of Update: 08/08/2003
'--------------------------------------------------------------
Option Explicit

Public Function OpenDBOConn() As ADODB.Connection
On Error GoTo ErrHandler
    Dim strConn As String
    Set OpenDBOConn = New ADODB.Connection
    'strConn = "Provider=MSDAORA;" & _
    '          "Data Source=TT0103;User Id=dbo;Password=dbo;"
    'OpenDBOConn.Open strConn, "dbo", "dbo"
    strConn = "Provider=MSDAORA;" & _
             "Data Source=TT0103;User Id=" & gisdbopr_user & ";Password=" & gisdbopr_password & ";"
    'OpenDBOConn.Open strConn, "dbo", "dbo"
    OpenDBOConn.ConnectionString = strConn
    OpenDBOConn.Open
    
Exit Function
ErrHandler:
    Set OpenDBOConn = Nothing
    'MsgBox "In OracleDB.OpenDBOConn - " & Err.Description
    Call gLogMsgHandler("In OracleDB.OpenDBOConn - " & Err.Description)
    Resume Next
End Function

Public Function OpenPPTable(zoneID As Long, _
                        pDBConn As ADODB.Connection) As String
    On Error GoTo ErrorHandler
    
    Dim pDBCur As ADODB.Recordset
    Dim strSQL As String
    Dim act_plan As String
    Dim deact_plan As String
    
    Set pDBCur = New ADODB.Recordset
    'strSQL = "Select FIREAREA_ID, FIRE_PLANT_PLAN, TRAFFIC_FIRE_PLAN, DEACT_VD_PLAN, DEACT_PD_PLAN, DEACT_EME_PLAN, DEACT_VENT_PLAN from DBO.FIREAREA_PLAN_CONFIG WHERE FIREAREA_ID =" & _
             zoneID
    strSQL = "SELECT * FROM " & gdbpath & "FIREAREA_PLAN_CONFIG WHERE FIREAREA_ID = " & zoneID
    'MsgBox strSQL
    If pDBConn Is Nothing Then
        MsgBox "DB can't be connected"
    End If
    pDBCur.Open strSQL, _
                pDBConn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    'MsgBox "Step4"
    act_plan = "ACTIVATION" & vbNewLine & "--------------------" & vbNewLine
    deact_plan = "DEACTIVATION" & vbNewLine & "-------------------------" & vbNewLine
    While Not pDBCur.EOF
        'If pDBCur!DEACTIVATION = 0 Then
            'Debug.Print pDBCur!FIRE_ZONE, " | "; pDBCur!pP, " | "; pDBCur!DEACTIVATION
            act_plan = act_plan & pDBCur!FIRE_PLANT_PLAN & vbNewLine
            act_plan = act_plan & pDBCur!TRAFFIC_FIRE_PLAN & vbNewLine
        'Else
            deact_plan = deact_plan & pDBCur!DEACT_VD_PLAN & vbNewLine
            deact_plan = deact_plan & pDBCur!DEACT_PD_PLAN & vbNewLine
            deact_plan = deact_plan & pDBCur!DEACT_EME_PLAN & vbNewLine
            deact_plan = deact_plan & pDBCur!DEACT_VENT_PLAN & vbNewLine
        'End If
      pDBCur.MoveNext
    Wend
    OpenPPTable = act_plan & vbNewLine & deact_plan
    
    pDBCur.Close
    Set pDBCur = Nothing
    Exit Function
ErrorHandler:
    pDBCur.Close
    Set pDBCur = Nothing
    MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at OpenPPTable"
    Resume Next
End Function

Public Function OpenSDETable(tabname As String) As ITable
On Error GoTo ErrHandler
    Dim pWorkspace As IWorkspace
    Dim pFact As IWorkspaceFactory
  
    ' This example uses an SDE connection. This code works the
    ' same for any open IWorkspace.
    
    Dim pPropSet As IPropertySet
    Set pPropSet = New PropertySet
'    With pPropSet
'        .SetProperty "Server", "tcserver"
'        .SetProperty "Instance", "esri_sde"
'        .SetProperty "Database", "" 'IGNORED WITH ArcSDE for Oracle
'        .SetProperty "user", "gisopr"
'        .SetProperty "password", "gisopr"
'        .SetProperty "version", "sde.DEFAULT"
'    End With
    
    With pPropSet
        .SetProperty "Instance", "sde:oracle"
        .SetProperty "Database", "" 'IGNORED WITH ArcSDE for Oracle
        .SetProperty "user", gisdbopr_user
        .SetProperty "password", gisdbopr_password & "@tt0103"
        .SetProperty "version", "sde.DEFAULT"
    End With
    Set pFact = New SdeWorkspaceFactory
    Set pWorkspace = pFact.Open(pPropSet, 0)
    Dim pFeatureWorkspace As IFeatureWorkspace
    Set pFeatureWorkspace = pWorkspace
    
    Set OpenSDETable = pFeatureWorkspace.OpenTable(tabname)
    'MsgBox "Ok Open Table: " & tabname
    
    Set pWorkspace = Nothing
    Set pFact = Nothing
    Set pFeatureWorkspace = Nothing
    Set pPropSet = Nothing
    Exit Function
ErrHandler:
    Set OpenSDETable = Nothing
    'MsgBox "In OracleDB.OpenSDETable - " & Err.Description
    Resume Next
End Function
Public Function OpenGEOTable(geodb_pathstr As String, tabname As String) As ITable
On Error GoTo ErrHandler
    Dim pDestFeatWorkspace As IFeatureWorkspace
    Dim pWSF As IWorkspaceFactory
    Set pWSF = New AccessWorkspaceFactory
    Dim pWorkspace As IWorkspace
    Set pWorkspace = pWSF.OpenFromFile(geodb_pathstr, 0)
    
    Set pDestFeatWorkspace = pWorkspace
    Dim pDestTable As ITable
    Set pDestTable = pDestFeatWorkspace.OpenTable(tabname)
    Set OpenGEOTable = pDestTable
    
    Set pDestFeatWorkspace = Nothing
    Set pWSF = Nothing
    Set pWSF = Nothing
    Set pWorkspace = Nothing
    Set pDestTable = Nothing
    
    Exit Function
ErrHandler:
    Set OpenGEOTable = Nothing
    'MsgBox "In OracleDB.OpenGEOTable - " & Err.Description
    Resume Next
End Function

Public Function OpenSDEFeatureClass(strFeatureClass As String, user As String, pword As String) As IFeatureClass
On Error GoTo ErrHandler
    Dim pPropSet As IPropertySet
    Set pPropSet = New PropertySet
    
    Dim pFact As IWorkspaceFactory
    Dim pWorkspace As IWorkspace
    
'    With pPropSet
'    .SetProperty "Server", "tcserver"
'    .SetProperty "Instance", "esri_sde"
'    .SetProperty "Database", "" ' Ignored with ArcSDE for Oracle
'    .SetProperty "user", user
'    .SetProperty "password", user
'    .SetProperty "version", "sde.DEFAULT"
'    End With
    
    With pPropSet
    .SetProperty "Instance", "sde:oracle"
    .SetProperty "Database", "" ' Ignored with ArcSDE for Oracle
    .SetProperty "user", user
    .SetProperty "password", pword & "@tt0103"
    .SetProperty "version", "sde.DEFAULT"
    End With
    
    Set pFact = New SdeWorkspaceFactory
    Set pWorkspace = pFact.Open(pPropSet, 0)
    
    Dim pFeatureWorkspace As IFeatureWorkspace
    Set pFeatureWorkspace = pWorkspace
    
    Set OpenSDEFeatureClass = pFeatureWorkspace.OpenFeatureClass(strFeatureClass)
    
    Set pPropSet = Nothing
    Set pFact = Nothing
    Set pWorkspace = Nothing
    Exit Function
ErrHandler:
    Set OpenSDEFeatureClass = Nothing
    'MsgBox "In OracleDB.OpenSDEFeatureClass - " & Err.Description
    Call gErrorHandler("In OracleDB.OpenSDEFeatureClass -", Err.Description)
    Resume Next
End Function
Public Function OpenGEOFeatureClass(geodb_pathstr As String, strFeatureClass As String) As IFeatureClass
On Error Resume Next
    Dim pDestFeatWorkspace As IFeatureWorkspace
    Dim pWSF As IWorkspaceFactory
    Set pWSF = New AccessWorkspaceFactory
    Dim pWorkspace As IWorkspace
    Set pWorkspace = pWSF.OpenFromFile(geodb_pathstr, 0)
    
    Set pDestFeatWorkspace = pWorkspace
    Dim pDestFeatureClass As IFeatureClass
    Set pDestFeatureClass = pDestFeatWorkspace.OpenFeatureClass(strFeatureClass)
    Set OpenGEOFeatureClass = pDestFeatureClass
    
End Function
'-----------------For Compress Personal geo_database --------------------------------
Public Sub CompactDB(strdbname As String)
On Error GoTo ErrHandler
  'strdbname="C:\arcgis\ArcTutor\BuildingaGeodatabase\Montgomery.mdb"
  Dim pWorkspace As IWorkspace
  Dim pWorkspaceFactory As IWorkspaceFactory
  
  Set pWorkspaceFactory = New AccessWorkspaceFactory
  Set pWorkspace = pWorkspaceFactory.OpenFromFile(strdbname, 0)
  
  Dim pDatabaseCompact As IDatabaseCompact
  If TypeOf pWorkspace Is IDatabaseCompact Then
    Set pDatabaseCompact = pWorkspace
    If pDatabaseCompact.CanCompact Then
        pDatabaseCompact.Compact
    Else
        MsgBox "This DB can't be compacted."
    End If
  End If
ErrHandler:
    'MsgBox "In OracleDB.CompactDB - " & Err.Description
    Resume Next
End Sub
Public Function UpdateDB_ClearLUS(m_adoCon As ADODB.Connection)
On Error GoTo ErrorHandler
    Dim selSQL As String
    
    selSQL = "UPDATE GIS_SIM_TUN_LUS_ATTR SET ALARM=0, GRAPHIC_CODE='4', STATUS='2'"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    'MsgBox "start to commit"
    'm_adoCon.Execute "commit"
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function

Public Function UpdateDB_ClearSTLUS(m_adoCon As ADODB.Connection)
' for FCT & WVT simulate PP function - osh
On Error GoTo ErrorHandler
    Dim selSQL As String
    
    selSQL = "UPDATE GIS_ST_TUN_LUS SET ALARM=0, DISP_STATUS=0"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function
Public Function UpdateDB_ClearFCTLUS(m_adoCon As ADODB.Connection)
On Error GoTo ErrorHandler
    Dim selSQL As String
    
    selSQL = "UPDATE GIS_ST_SIM_FCTUN_LUS SET ALARM=0, DISP_STATUS=0"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function
Public Function UpdateDB_ClearVMS_msg(m_adoCon As ADODB.Connection)
On Error GoTo ErrorHandler
    Dim selSQL As String
    
    selSQL = "UPDATE GIS_SIM_TUN_VMS_ATTR SET LINE1='   ', LINE1A='   ', LINE1B='   ', "
    selSQL = selSQL & "LINE2='   ', LINE2A='   ', LINE3='  ', LINE3A='   ', GRAPHIC_CODE=0, FLASHING_MODE=0"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    'm_adoCon.Execute "commit"
    
    selSQL = "UPDATE GIS_SIM_TUN_VMS_ATTR SET DEST1='   ', DEST1A='   ', DEST2='   ', DEST2A='   ', "
    selSQL = selSQL & "DEST3='   ', DEST3A='   ', TIME1='  ', TIME1A='   ', TIME2='  ', TIME2A='   ', TIME3='  ', TIME3A='   '"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function

Public Function UpdateDB_ClearSTVMS_msg(m_adoCon As ADODB.Connection)
' for FCT & WVT simulate PP function - osh
On Error GoTo ErrorHandler
    Dim selSQL As String
    
    selSQL = "UPDATE GIS_ST_TUN_VMS SET ALARM=0, PAGE_FLAG=' ', PAGE_MSG='  ', FLASH_MODE='  ', STATUS='1'"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    'm_adoCon.Execute "commit"
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function
Public Function UpdateDB_ClearFCTVMS_msg(m_adoCon As ADODB.Connection)
On Error GoTo ErrorHandler
    Dim selSQL As String
    
    selSQL = "UPDATE GIS_ST_SIM_FCTUN_VMS SET ALARM=0, PAGE_FLAG=' ', PAGE_MSG='  ', FLASH_MODE='  ', STATUS='1'"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    'm_adoCon.Execute "commit"
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function
Public Function UpdateMDB_Info(m_adoCon As ADODB.Connection, selSQL As String)
On Error GoTo ErrorHandler
    'Dim selSQL As String
    'selSQL = "UPDATE GIS_ST_SIM_FCTUN_VMS SET ALARM=0, PAGE_FLAG=' ', PAGE_MSG='  ', FLASH_MODE='  ', STATUS='1'"
    m_adoCon.Execute selSQL, , adCmdText + adExecuteNoRecords
    'm_adoCon.Execute "commit"
    
    Exit Function
ErrorHandler:
   'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ClearLUS"
    Resume Next
End Function

Public Function UpdateDB_ST_LUSColumn(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
' for FCT and WVT simulate PP function - osh
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        'MsgBox "Start to update LUS value"
        Do While Not m_adors.EOF
            'MsgBox "OldStatus=" & m_adors.Fields("STATUS").Value & ",newStatus=" & Trim(newstr)
            m_adors.Fields("DISP_STATUS").Value = CInt(Trim(newstr))
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ST_LUSColumn"
    Resume Next
End Function
Public Function UpdateDB_FCT_lusColumn(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        'MsgBox "Start to update LUS value"
        Do While Not m_adors.EOF
            'MsgBox "OldStatus=" & m_adors.Fields("STATUS").Value & ",newStatus=" & Trim(newstr)
            m_adors.Fields("DISP_STATUS").Value = CInt(Trim(newstr))
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_lusColumn"
    Resume Next
End Function
Public Function UpdateDB_lusColumn(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        'MsgBox "Start to update LUS value"
        Do While Not m_adors.EOF
            'MsgBox "OldStatus=" & m_adors.Fields("STATUS").Value & ",newStatus=" & Trim(newstr)
            m_adors.Fields("GRAPHIC_CODE").Value = Trim(newstr)
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_lusColumn"
    Resume Next
End Function
Public Function UpdateDB_FCT_NLTSNESColumn(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        'MsgBox "Start to update LUS value"
        Do While Not m_adors.EOF
            'MsgBox "OldStatus=" & m_adors.Fields("STATUS").Value & ",newStatus=" & Trim(newstr)
            m_adors.Fields("STATUS").Value = Trim(newstr)
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_lusColumn"
    Resume Next
End Function

Public Function UpdateDB_ST_NonVMSColumn(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
'for FCT (NLTS & NES) and WVT (TS) status update for simulate PP function - osh
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        Do While Not m_adors.EOF
            'MsgBox "OldStatus=" & m_adors.Fields("STATUS").Value & ",newStatus=" & Trim(newstr)
            m_adors.Fields("STATUS").Value = Trim(newstr)
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ST_NonVMSColumn"
    Resume Next
End Function

Public Function UpdateDB_ST_VMSColumn(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
'for FCT (AVMS & TMD) and WVT (AVMS & EVMS) simulate PP function - osh
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    Dim page_flag As String
    Dim page_msg As String
    Dim flash_mode As String
    Dim gintPos As Integer
    
    page_flag = " "
    page_msg = " "
    flash_mode = " "
    
    If newstr = "" Then Exit Function
    gintPos = InStr(newstr, ",")
    If gintPos > 0 Then
        page_flag = Left(newstr, gintPos - 1)
        newstr = Mid(newstr, gintPos + 1)
    Else
        page_flag = newstr
        newstr = ""
    End If
           
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            page_msg = Left(newstr, gintPos - 1)
            newstr = Mid(newstr, gintPos + 1)
        Else
            page_msg = newstr
            newstr = ""
        End If
    End If
    
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            flash_mode = Left(newstr, gintPos - 1)
            newstr = Mid(newstr, gintPos + 1)
        Else
            flash_mode = newstr
            newstr = ""
        End If
    End If
    'MsgBox page_flag & "|" & page_msg & "|" & flash_mode
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        Do While Not m_adors.EOF
            m_adors.Fields("PAGE_FLAG").Value = page_flag
            m_adors.Fields("PAGE_MSG").Value = page_msg
            m_adors.Fields("FLASH_MODE").Value = flash_mode
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    '--------------------Check new value-------------
'    Dim new_pageflag As String
'    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
'    If Not m_adors.EOF Then
'        m_adors.MoveFirst
'        new_pageflag = m_adors.Fields("PAGE_FLAG").Value
'    End If
'    MsgBox "new_pageflag=" & new_pageflag
'    m_adors.Close
    '---------------------------------------------------------------
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ST_VMSColumns"
    Resume Next
End Function

Public Function UpdateDB_FCT_BSVMSColumns(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    Dim page_flag As String
    Dim page_msg As String
    Dim flash_mode As String
    Dim gintPos As Integer
    
    page_flag = " "
    page_msg = " "
    flash_mode = " "
    
    If newstr = "" Then Exit Function
    gintPos = InStr(newstr, ",")
    If gintPos > 0 Then
        page_flag = Left(newstr, gintPos - 1)
        newstr = Mid(newstr, gintPos + 1)
    Else
        page_flag = newstr
        newstr = ""
    End If
           
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            page_msg = Left(newstr, gintPos - 1)
            newstr = Mid(newstr, gintPos + 1)
        Else
            page_msg = newstr
            newstr = ""
        End If
    End If
    
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            flash_mode = Left(newstr, gintPos - 1)
            newstr = Mid(newstr, gintPos + 1)
        Else
            flash_mode = newstr
            newstr = ""
        End If
    End If
    'MsgBox page_flag & "|" & page_msg & "|" & flash_mode
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        Do While Not m_adors.EOF
            m_adors.Fields("PAGE_FLAG").Value = page_flag
            m_adors.Fields("PAGE_MSG").Value = page_msg
            m_adors.Fields("FLASH_MODE").Value = flash_mode
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    '--------------------Check new value-------------
'    Dim new_pageflag As String
'    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
'    If Not m_adors.EOF Then
'        m_adors.MoveFirst
'        new_pageflag = m_adors.Fields("PAGE_FLAG").Value
'    End If
'    MsgBox "new_pageflag=" & new_pageflag
'    m_adors.Close
    '---------------------------------------------------------------
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_tedColumns"
    Resume Next
End Function
Public Function UpdateDB_tedColumns(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    Dim strline1 As String, strline1a As String, msgline1 As String
    Dim strline2 As String, strline2a As String, msgline2 As String
    Dim strline3 As String, strline3a As String, msgline3 As String
    Dim gintPos As Integer, gintPos1 As Integer
    
    strline1 = " "
    strline1a = " "
    strline2 = " "
    strline2a = " "
    strline3 = " "
    strline3a = " "
    
    If newstr = "" Then Exit Function
    gintPos = InStr(newstr, ",")
    If gintPos > 0 Then
        msgline1 = Left(newstr, gintPos - 1)
        newstr = Mid(newstr, gintPos + 1)
    Else
        msgline1 = newstr
        newstr = ""
    End If
    gintPos1 = InStr(msgline1, "/")
    If gintPos1 > 0 Then
       strline1 = Left(msgline1, gintPos1 - 1)
       strline1a = Mid(msgline1, gintPos1 + 1)
    Else
       strline1 = msgline1
    End If
       
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            msgline2 = Left(newstr, gintPos - 1)
            msgline3 = Mid(newstr, gintPos + 1)
        Else
            msgline2 = newstr
            msgline3 = ""
        End If
        gintPos1 = InStr(msgline2, "/")
        If gintPos1 > 0 Then
           strline2 = Left(msgline2, gintPos1 - 1)
           strline2a = Mid(msgline2, gintPos1 + 1)
        Else
           strline2 = msgline2
        End If
        
        If msgline3 <> "" Then
            gintPos1 = InStr(msgline3, "/")
            If gintPos1 > 0 Then
               strline3 = Left(msgline3, gintPos1 - 1)
               strline3a = Mid(msgline3, gintPos1 + 1)
            Else
               strline3 = msgline3
            End If
        End If
    End If
    'MsgBox strline1 & "|" & strline1a & "|" & strline2 & "|" & strline2a & "|" & strline3 & "|" & strline3a
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        Do While Not m_adors.EOF
            m_adors.Fields("LINE1").Value = strline1
            m_adors.Fields("LINE1A").Value = strline1a
            m_adors.Fields("LINE2").Value = strline2
            m_adors.Fields("LINE2A").Value = strline2a
            m_adors.Fields("LINE3").Value = strline3
            m_adors.Fields("LINE3A").Value = strline3a
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_tedColumns"
    Resume Next
End Function
Public Function UpdateDB_tmdColumns(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    
    Dim strline1 As String, strline1a As String, msgline1 As String
    Dim strline2 As String, strline2a As String, msgline2 As String
    Dim gcode As String, fmode As String
    Dim gintPos As Integer, gintPos1 As Integer
    
    strline1 = " "
    strline1a = " "
    strline2 = " "
    strline2a = " "
    gcode = "39"
    fmode = "0"
    'MsgBox "newstr=" & newstr
    If newstr = "" Then Exit Function
    
    gintPos = InStr(newstr, ",")
    If gintPos > 0 Then
        gcode = Left(newstr, gintPos - 1)
        newstr = Mid(newstr, gintPos + 1)
    Else
        gcode = newstr
        newstr = ""
    End If
   
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            fmode = Left(newstr, gintPos - 1)
            newstr = Mid(newstr, gintPos + 1)
        Else
            fmode = newstr
            newstr = ""
        End If
    End If
   
    If newstr <> "" Then
        gintPos = InStr(newstr, ",")
        If gintPos > 0 Then
            msgline1 = Left(newstr, gintPos - 1)
            msgline2 = Mid(newstr, gintPos + 1)
        Else
            msgline1 = newstr
            msgline2 = ""
        End If
        gintPos1 = InStr(msgline1, "/")
        If gintPos1 > 0 Then
             strline1 = Left(msgline1, gintPos1 - 1)
             strline1a = Mid(msgline1, gintPos1 + 1)
        Else
             strline1 = msgline1
        End If
        'MsgBox "msgline2=" & msgline2
        If msgline2 <> "" Then
            gintPos1 = InStr(msgline2, "/")
            If gintPos1 > 0 Then
                strline2 = Left(msgline2, gintPos1 - 1)
                strline2a = Mid(msgline2, gintPos1 + 1)
            Else
                strline2 = msgline2
                
            End If
        End If
    End If
    'If m_adoCon Is Nothing Then MsgBox "DB can't open"
    
    'MsgBox "line1=" & strline1 & ",line1a=" & strline1a
    'MsgBox "line2=" & strline2 & ",line2a=" & strline2a
    Set m_adors = New ADODB.Recordset
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        Do While Not m_adors.EOF
            m_adors.Fields("GRAPHIC_CODE").Value = CInt(Trim(gcode))
            m_adors.Fields("FLASHING_MODE").Value = CInt(Trim(fmode))
            m_adors.Fields("LINE1").Value = strline1
            m_adors.Fields("LINE1A").Value = strline1a
            m_adors.Fields("LINE2").Value = strline2
            m_adors.Fields("LINE2A").Value = strline2a
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error at UpdateDB_tmdColumns:" & Err.Description
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_tmdColumns"
    Resume Next
End Function
Public Function UpdateDB_ttdColumns(m_adoCon As ADODB.Connection, selSQL As String, newstr As String)
On Error GoTo ErrorHandler
    Dim m_adors As ADODB.Recordset
    Set m_adors = New ADODB.Recordset
    Dim strline1 As String, strline1a As String, strline1b As String, msgline1 As String
    Dim fmode As String
    Dim gintPos As Integer, gintPos1 As Integer
    
    fmode = "0"
    strline1 = " "
    strline1a = " "
    strline1b = " "
    If newstr = " " Then Exit Function
    gintPos = InStr(newstr, ",")
    If gintPos > 0 Then
        fmode = Left(newstr, gintPos - 1)
        msgline1 = Mid(newstr, gintPos + 1)
    Else
        fmode = newstr
        msgline1 = ""
    End If
    
    If msgline1 <> " " Then
        gintPos1 = InStr(msgline1, "/")
        If gintPos1 > 0 Then
            strline1 = Left(msgline1, gintPos1 - 1)
            msgline1 = Mid(msgline1, gintPos1 + 1)
        Else
            strline1 = msgline1
            msgline1 = ""
        End If
        
        If msgline1 <> " " Then
            gintPos1 = InStr(msgline1, "/")
            If gintPos1 > 0 Then
                strline1a = Left(msgline1, gintPos1 - 1)
                strline1b = Mid(msgline1, gintPos1 + 1)
            Else
                strline1a = msgline1
            End If
        End If
    End If
    m_adors.Open selSQL, m_adoCon, adOpenForwardOnly, adLockOptimistic
    If Not m_adors.EOF Then
        m_adoCon.BeginTrans
        m_adors.MoveFirst
        Do While Not m_adors.EOF
            m_adors.Fields("FLASHING_MODE").Value = CInt(Trim(fmode))
            m_adors.Fields("LINE1").Value = strline1
            m_adors.Fields("LINE1A").Value = strline1a
            m_adors.Fields("LINE1B").Value = strline1b
            m_adors.Update
            m_adors.MoveNext
        Loop
        m_adoCon.CommitTrans
    End If
    m_adors.Close
    Set m_adors = Nothing
    
    Exit Function
ErrorHandler:
    m_adors.Close
    Set m_adors = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at UpdateDB_ttdColumns"
    Resume Next
End Function
Public Function Process_CoveredZones(strcovered As String)
On Error GoTo ErrorHandler
    Dim icount As Integer
    'MsgBox "gCoveredZones.count=" & gCoveredZones.count
    If gCoveredZones.Count = 0 Then
        gCoveredZones.Add strcovered
        Exit Function
    End If
    
    For icount = 1 To gCoveredZones.Count
        If strcovered = gCoveredZones.item(icount) Then Exit Function
    Next icount
    
    gCoveredZones.Add strcovered
    Exit Function
ErrorHandler:
    'MsgBox "Process_CoveredZones: " & Err.Description
    Resume Next
End Function
Public Function Get_CoveredZones(zconn As ADODB.Connection, struser As String)
On Error GoTo ErrorHandler
    '------------------Start to check CoveredZone-------------------------
    'Dim zconn As ADODB.Connection
    'Set zconn = OpenDBOConn
    'If zconn Is Nothing Then MsgBox "Can't open DB"
    '-----------------Open DBO.COVERAGE_ZONE table---------------------
    Dim strSQL As String
    Dim rstzone As ADODB.Recordset
    Dim CoveredID As String
    Set rstzone = New ADODB.Recordset
    
    strSQL = "Select * from " & gdbpath & "ZONE_COVERAGE WHERE COVERING_ZONE = "
    strSQL = strSQL & Val(struser)
    'MsgBox strSQL
    rstzone.Open strSQL, _
                zconn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    'MsgBox "Open Table OK"
    
    If Not rstzone.EOF Then
        rstzone.MoveFirst
        While Not rstzone.EOF
            If Not IsNull(rstzone!COVERED_ZONE) Then
                 CoveredID = CStr(rstzone!COVERED_ZONE)
                'MsgBox "coveredID=" & CoveredID
                Call Process_CoveredZones(CoveredID)
               
            End If
            rstzone.MoveNext
        Wend
    Else
        'MsgBox "There is no this ZONE Info."
    End If

    rstzone.Close
    Set rstzone = Nothing
    Exit Function
    
ErrorHandler:
    rstzone.Close
    Set rstzone = Nothing
    'MsgBox "Get_CoveredZones: " & Err.Description
    Resume Next

End Function
Public Function Init_CoveredZones()
On Error GoTo ErrorHandler
    Set gCoveredZones = New Collection
    Dim zconn As ADODB.Connection
    Set zconn = OpenDBOConn
    If zconn Is Nothing Then
        'MsgBox "Can't open DataBase"
        Exit Function
    End If
    
    If guser_id1 <> "" Then Call Get_CoveredZones(zconn, guser_id1)
    
    If guser_id2 <> "" Then Call Get_CoveredZones(zconn, guser_id2)
    
    If guser_id3 <> "" Then Call Get_CoveredZones(zconn, guser_id3)
    
    If guser_id4 <> "" Then Call Get_CoveredZones(zconn, guser_id4)
    
    If guser_id5 <> "" Then Call Get_CoveredZones(zconn, guser_id5)
    
    If guser_id6 <> "" Then Call Get_CoveredZones(zconn, guser_id6)
    
    If guser_id7 <> "" Then Call Get_CoveredZones(zconn, guser_id7)
    
    zconn.Close
    Set zconn = Nothing
    
'    Dim icount As Integer
'    MsgBox "CoveredZone Count=" & gCoveredZones.count
'    For icount = 1 To gCoveredZones.count
'        MsgBox "CoveredZone=" & gCoveredZones.item(icount)
'    Next icount
    
    Exit Function
    
ErrorHandler:
    zconn.Close
    Set zconn = Nothing
    'MsgBox "Init_CoveredZones: " & Err.Description
    Resume Next
    
End Function
Public Function Get_ExpDirDesc(zconn As ADODB.Connection, streway As String, strdir As String) As String
On Error GoTo ErrorHandler
    DoEvents
    '------------------Start to check IR_DIR-------------------------
    Get_ExpDirDesc = ""
    
    If zconn Is Nothing Then
        'MsgBox "Can't open DB"
        Call gLogMsgHandler("Can't open DB for accessing table IR_DIR")
        Exit Function
    End If
    '-----------------Open DBO.IR_DIR table---------------------
    Dim strSQL As String
    Dim rstzone As ADODB.Recordset
    Dim CoveredID As String
    Set rstzone = New ADODB.Recordset
    
    strSQL = "Select * from " & gdbpath & "IR_DIR WHERE EWAY_NAME = '" & streway
    strSQL = strSQL & "' AND DIR_ID = " & Val(strdir)
    'MsgBox strSQL
    rstzone.Open strSQL, _
                zconn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
    'MsgBox "Open Table OK"
    
    If Not rstzone.EOF Then
        rstzone.MoveFirst
        'While Not rstzone.EOF
            If Not IsNull(rstzone!DIR_DESC) Then
                Get_ExpDirDesc = rstzone!DIR_DESC
                'GoTo ExitFun
            End If
            'rstzone.MoveNext
        'Wend
    Else
        'MsgBox "There is no this ZONE Info."
    End If
'ExitFun:
    rstzone.Close
    Set rstzone = Nothing
    DoEvents
    
    Exit Function
    
ErrorHandler:
    rstzone.Close
    Set rstzone = Nothing
    'MsgBox "Get_CoveredZones: " & Err.Description
    Call gLogMsgHandler("OracleDB.Get_ExpDirDesc: " & Err.Description)
    Resume Next

End Function

Public Function Get_CorrDirDesc(zconn As ADODB.Connection, streway As String, strdir As String, _
                                iCorr As Integer, iType As Integer) As String   'added by osh
On Error GoTo ErrorHandler
    DoEvents
    '------------------Start to check IR_DIR-------------------------
    Get_CorrDirDesc = ""
'    MsgBox "EWAYNAME = " & streway & " DIR = " & strdir & " CORRID = " & iCorr & " TYPE = " & iType
    If zconn Is Nothing Then
        'MsgBox "Can't open DB"
        Call gLogMsgHandler("Can't open DB for accessing table IR_DIR")
        Exit Function
    End If
    '-----------------Open DBO.IR_DIR table---------------------
    Dim strSQL As String
    Dim rstzone As ADODB.Recordset
    Dim CoveredID As String
    Set rstzone = New ADODB.Recordset
    
    strSQL = "Select * from " & gdbpath & "IR_DIR WHERE EWAY_NAME = '" & streway
    strSQL = strSQL & "' AND DIR_ID = " & Val(strdir) & " AND EWAY_CODE = " & CStr(iCorr)
    'strSQL = strSQL & " AND CORR_TYPE = " & CStr(iType) & ";" ' having CORR_TYPE will cause query to fail, to check later, OK for now.
'    MsgBox strSQL
    rstzone.Open strSQL, _
                zconn, _
                ADODB.adOpenDynamic, _
                ADODB.adLockOptimistic
'    MsgBox "Open Table OK"
    
    If Not rstzone.EOF Then
        rstzone.MoveFirst
        If Not IsNull(rstzone!DIR_DESC) Then
            Get_CorrDirDesc = rstzone!DIR_DESC
'                MsgBox "DIR DESC: " & rstzone!DIR_DESC
            'GoTo ExitFun
        Else
'            MsgBox "Cannot find"
        End If
    Else
'        MsgBox "There is no info."
    End If
'ExitFun:
    rstzone.Close
    Set rstzone = Nothing
    DoEvents
    
    Exit Function
    
ErrorHandler:
    rstzone.Close
    Set rstzone = Nothing
    Call gLogMsgHandler("OracleDB.Get_CorrDirDesc: " & Err.Description)
    Resume Next

End Function

Public Function OpenGeoDB(strdbname As String) As ADODB.Connection
On Error GoTo ErrorHandler
    Dim m_fdoCon As IFDOToADOConnection
    Set m_fdoCon = New FdoAdoConnection
        
    Dim m_accWS As IWorkspace
    Dim m_WrkSpcFact As IWorkspaceFactory
    Set m_WrkSpcFact = New AccessWorkspaceFactory
    Set m_accWS = m_WrkSpcFact.OpenFromFile(Trim(strdbname), 0)
    
    Set OpenGeoDB = m_fdoCon.CreateADOConnection(m_accWS)
    
    Exit Function
ErrorHandler:
    OpenGeoDB.Close
    Set OpenGeoDB = Nothing
    'MsgBox "Error " & Err.Number & ": " & Err.Description & vbNewLine _
          & Err.HelpContext & vbNewLine _
          & "In " & Err.Source & " at OpenGeoDB"
    Resume Next
End Function
