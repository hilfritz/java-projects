Attribute VB_Name = "GetDynamicValue"
Option Explicit

'-----------Ventilation AirQuality Const---------
Global ventqTable As ITable

Public Const wan1_eqtid As String = "axane_an02"
Public Const wan2_eqtid As String = "axane_an04"
Public Const wan3_eqtid As String = "axane_an06"
Public Const wan4_eqtid As String = "axane_an08"
Public Const wan5_eqtid As String = "axane_an10"
Global gWan1 As Double
Global gWan2 As Double
Global gWan3 As Double
Global gWan4 As Double
Global gWan5 As Double

Public Const wvi1_eqtid As String = "axvis_vi02"
Public Const wvi2_eqtid As String = "axvis_vi04"
Public Const wvi3_eqtid As String = "axvis_vi06"
Public Const wvi4_eqtid As String = "axvis_vi08"
Public Const wvi5_eqtid As String = "axvis_vi10"
Global gWvi1 As Double
Global gWvi2 As Double
Global gWvi3 As Double
Global gWvi4 As Double
Global gWvi5 As Double

Public Const winco1_eqtid As String = "axcot_co04"
Public Const winco2_eqtid As String = "axcot_co06"
Public Const winco3_eqtid As String = "axcot_co12"
Public Const winco4_eqtid As String = "axcot_co14"
Public Const winco5_eqtid As String = "axcot_co16"
Global gWinco1 As Double
Global gWinco2 As Double
Global gWinco3 As Double
Global gWinco4 As Double
Global gWinco5 As Double

Public Const wexco1_eqtid As String = "axcoe_co02"
Public Const wexco2_eqtid As String = "axcoe_co08"
Public Const wexco3_eqtid As String = "axcoe_co10"
Public Const wexco4_eqtid As String = "axcoe_co18"
Global gWexco1 As Double
Global gWexco2 As Double
Global gWexco3 As Double
Global gWexco4 As Double

Public Const ean1_eqtid As String = "axane_an01"
Public Const ean2_eqtid As String = "axane_an03"
Public Const ean3_eqtid As String = "axane_an05"
Public Const ean4_eqtid As String = "axane_an07"
Public Const ean5_eqtid As String = "axane_an09"
Global gEan1 As Double
Global gEan2 As Double
Global gEan3 As Double
Global gEan4 As Double
Global gEan5 As Double

Public Const evi1_eqtid As String = "axvis_vi01"
Public Const evi2_eqtid As String = "axvis_vi03"
Public Const evi3_eqtid As String = "axvis_vi05"
Public Const evi4_eqtid As String = "axvis_vi07"
Public Const evi5_eqtid As String = "axvis_vi09"
Global gEvi1 As Double
Global gEvi2 As Double
Global gEvi3 As Double
Global gEvi4 As Double
Global gEvi5 As Double

Public Const einco1_eqtid As String = "axcot_co03"
Public Const einco2_eqtid As String = "axcot_co05"
Public Const einco3_eqtid As String = "axcot_co11"
Public Const einco4_eqtid As String = "axcot_co13"
Public Const einco5_eqtid As String = "axcot_co15"
Global gEinco1 As Double
Global gEinco2 As Double
Global gEinco3 As Double
Global gEinco4 As Double
Global gEinco5 As Double

Public Const eexco1_eqtid As String = "axcoe_co01"
Public Const eexco2_eqtid As String = "axcoe_co07"
Public Const eexco3_eqtid As String = "axcoe_co09"
Public Const eexco4_eqtid As String = "axcoe_co17"
Global gEexco1 As Double
Global gEexco2 As Double
Global gEexco3 As Double
Global gEexco4 As Double
'----------------Air Con------------------------------
Global airTable As ITable
Public Const cbtr_eqtid As String = "axrtp_rm501"
Public Const cbcr_eqtid As String = "axrtp_rm502"
Public Const fbtr_eqtid As String = "axrtp_rm201"
Public Const fbcr_eqtid As String = "axrtp_rm202"
Global gCbtr As Double
Global gCbcr As Double
Global gFbtr As Double
Global gFbcr As Double
'------------------Power Measures------------------------
Public Const pu51_a_eqtid As String = "axhic_pu51"
Public Const pu51_kv_eqtid As String = "axhiv_pu51"
Public Const pu51_kwh_eqtid As String = "axhip_pu51"
Public Const pu52_a_eqtid As String = "axhic_pu52"
Public Const pu52_kv_eqtid As String = "axhiv_pu52"
Public Const pu52_kwh_eqtid As String = "axhip_pu52"
Public Const tf51_eqtid As String = "axhvf_tf51"
Public Const tf52_eqtid As String = "axhvf_tf52"
Public Const pu11_a_eqtid As String = "axhic_pu11"
Public Const pu11_kv_eqtid As String = "axhiv_pu11"
Public Const pu11_kwh_eqtid As String = "axhip_pu11"
Public Const pu12_a_eqtid As String = "axhic_pu12"
Public Const pu12_kv_eqtid As String = "axhiv_pu12"
Public Const pu12_kwh_eqtid As String = "axhip_pu12"
Public Const tf11_eqtid As String = "axhvf_tf11"
Public Const tf12_eqtid As String = "axhvf_tf12"
Public Const tf21_eqtid As String = "axhvf_tf21"
Public Const tf22_eqtid As String = "axhvf_tf22"
Public Const tf31_eqtid As String = "axhvf_tf31"
Public Const tf32_eqtid As String = "axhvf_tf32"
Public Const tf41_eqtid As String = "axhvf_tf41"
Public Const tf42_eqtid As String = "axhvf_tf42"
'---Added for TT172---
Public Const tf13_eqtid As String = "axhvf_tf13"
Public Const tf14_eqtid As String = "axhvf_tf14"
Public Const tf23_eqtid As String = "axhvf_tf23"
Public Const tf43_eqtid As String = "axhvf_tf43"
Public Const tf53_eqtid As String = "axhvf_tf53"
'---------------------

Global powTable As ITable
Global gpu51_a_m As Double
Global gpu51_kv_m As Double
Global gpu51_kwh_m As Double
Global gpu52_a_m As Double
Global gpu52_kv_m As Double
Global gpu52_kwh_m As Double
Global gtf51_m As Double
Global gtf52_m As Double
Global gpu11_a_m As Double
Global gpu11_kv_m As Double
Global gpu11_kwh_m As Double
Global gpu12_a_m As Double
Global gpu12_kv_m As Double
Global gpu12_kwh_m As Double
Global gtf11_m As Double
Global gtf12_m As Double
Global gtf21_m As Double
Global gtf22_m As Double
Global gtf31_m As Double
Global gtf32_m As Double
Global gtf41_m As Double
Global gtf42_m As Double
'---Added for TT172---
Global gtf13_m As Double
Global gtf14_m As Double
Global gtf23_m As Double
Global gtf43_m As Double
Global gtf53_m As Double
'---------------------


Public Function InitAirConEQ()
    gCbtr = 0
    gCbcr = 0
    gFbtr = 0
    gFbcr = 0
End Function
Public Function InitAirQualityEQ()
    gWan1 = 0
    gWan2 = 0
    gWan3 = 0
    gWan4 = 0
    gWan5 = 0

    gWvi1 = 0
    gWvi2 = 0
    gWvi3 = 0
    gWvi4 = 0
    gWvi5 = 0
    
    gWinco1 = 0
    gWinco2 = 0
    gWinco3 = 0
    gWinco4 = 0
    gWinco5 = 0
    
    gWexco1 = 0
    gWexco2 = 0
    gWexco3 = 0
    gWexco4 = 0
    
    gEan1 = 0
    gEan2 = 0
    gEan3 = 0
    gEan4 = 0
    gEan5 = 0
    
    gEvi1 = 0
    gEvi2 = 0
    gEvi3 = 0
    gEvi4 = 0
    gEvi5 = 0
    
    gEinco1 = 0
    gEinco2 = 0
    gEinco3 = 0
    gEinco4 = 0
    gEinco5 = 0
     
    gEexco1 = 0
    gEexco2 = 0
    gEexco3 = 0
    gEexco4 = 0
End Function
Public Function InitPowerMeasures()
    gpu51_a_m = 0
    gpu51_kv_m = 0
    gpu51_kwh_m = 0

    gpu52_a_m = 0
    gpu52_kv_m = 0
    gpu52_kwh_m = 0

    gtf51_m = 0
    gtf52_m = 0

    gpu11_a_m = 0
    gpu11_kv_m = 0
    gpu11_kwh_m = 0
    gpu12_a_m = 0
    gpu12_kv_m = 0
    gpu12_kwh_m = 0

    gtf11_m = 0
    gtf12_m = 0

    gtf21_m = 0
    gtf22_m = 0

    gtf31_m = 0
    gtf32_m = 0

    gtf41_m = 0
    gtf42_m = 0
    
    '---Added for TT172---
    gtf13_m = 0
    gtf14_m = 0
    gtf23_m = 0
    gtf43_m = 0
    gtf53_m = 0
    '---------------------

End Function
Public Function Get_AirConTemp(airTable As ITable, strid As String) As String
On Error GoTo Err_IN
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
    
    Get_AirConTemp = ""
    If airTable Is Nothing Then Exit Function
    
    Set pQFilt = New QueryFilter
    pQFilt.whereClause = "EQT_ID = '" & strid & "'"
    Set pCursor = airTable.Search(pQFilt, False)
    Set pRow = pCursor.NextRow
    
    fieldNumber = airTable.FindField("TEMPERATURE")
    
    If fieldNumber = -1 Then Exit Function
    If Not IsNull(pRow.Value(fieldNumber)) Then Get_AirConTemp = CStr(pRow.Value(fieldNumber))

    Exit Function
Err_IN:
     Resume Next
End Function
Public Function Get_AirQuality(qTable As ITable, strid As String) As String
    On Error GoTo Err_IN
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
    
    Get_AirQuality = ""
    If qTable Is Nothing Then Exit Function
    
    Set pQFilt = New QueryFilter
    pQFilt.whereClause = "EQT_ID = '" & strid & "'"
    Set pCursor = qTable.Search(pQFilt, False)
    Set pRow = pCursor.NextRow
    
    fieldNumber = qTable.FindField("MEASURE")
    If fieldNumber = -1 Then Exit Function
    If Not IsNull(pRow.Value(fieldNumber)) Then Get_AirQuality = CStr(pRow.Value(fieldNumber))

    Exit Function
Err_IN:
     Resume Next
End Function
Public Function Get_PowerMeasure(qTable As ITable, strid As String) As String
    On Error GoTo Err_IN
    Dim pQFilt As IQueryFilter
    Dim pCursor As ICursor
    Dim pRow As iRow
    Dim fieldNumber As Long
    
    Get_PowerMeasure = ""
    If qTable Is Nothing Then Exit Function
    
    Set pQFilt = New QueryFilter
    pQFilt.whereClause = "EQT_ID = '" & strid & "'"
    Set pCursor = qTable.Search(pQFilt, False)
    Set pRow = pCursor.NextRow
    
    ' try to get measure (Current)
    fieldNumber = qTable.FindField("MEAS_CURRENT")
    
    If fieldNumber = -1 Then Exit Function
    If Not IsNull(pRow.Value(fieldNumber)) Then
        Get_PowerMeasure = CStr(pRow.Value(fieldNumber))
        'MsgBox strid & " " & CStr(pRow.Value(fieldNumber))
        Exit Function
    End If

    ' try to get measure (Voltage)
    fieldNumber = qTable.FindField("MEAS_VOLT")
    Get_PowerMeasure = ""
    If Not IsNull(pRow.Value(fieldNumber)) Then
        Get_PowerMeasure = CStr(pRow.Value(fieldNumber))
        'MsgBox strid & " " & CStr(pRow.Value(fieldNumber))
        Exit Function
    End If
    
    ' try to get measure (Watt)
    fieldNumber = qTable.FindField("MEAS_WATT")
    Get_PowerMeasure = ""
    If Not IsNull(pRow.Value(fieldNumber)) Then
        Get_PowerMeasure = CStr(pRow.Value(fieldNumber) / 1000)
        'MsgBox strid & " " & CStr(pRow.Value(fieldNumber))
        Exit Function
    End If
    
    Exit Function
Err_IN:
     Resume Next
End Function
'--------------------------Set Value from DB----------------------------------------------'
Public Function Set_WAN_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case wan1_eqtid:
                tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan1_eqtid)
                If tempstr <> "" Then gWan1 = CDbl(tempstr)
                'MsgBox "wan1=" & wan1_eqtid & "," & wan1(mtolsec)
            
        Case wan2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan2_eqtid)
            If tempstr <> "" Then gWan2 = CDbl(tempstr)
            'MsgBox "wan=" & wan2_eqtid & "," & wan2(mtolsec)
            
        Case wan3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan3_eqtid)
            If tempstr <> "" Then gWan3 = CDbl(tempstr)
            'MsgBox "wan3=" & wan3_eqtid & "," & wan3(mtolsec)
            
        Case wan4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan4_eqtid)
            If tempstr <> "" Then gWan4 = CDbl(tempstr)
            'MsgBox "wan4=" & wan4_eqtid & "," & wan4(mtolsec)
            
        Case wan5_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wan5_eqtid)
            If tempstr <> "" Then gWan5 = CDbl(tempstr)
            'MsgBox "wan5=" & wan5_eqtid & "," & wan5(mtolsec)
    End Select
    
End Function
Public Function Set_WVI_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case wvi1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi1_eqtid)
            If tempstr <> "" Then gWvi1 = CDbl(tempstr)
            
        Case wvi2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi2_eqtid)
            If tempstr <> "" Then gWvi2 = CDbl(tempstr)
            
        Case wvi3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi3_eqtid)
            If tempstr <> "" Then gWvi3 = CDbl(tempstr)
            
        Case wvi4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi4_eqtid)
            If tempstr <> "" Then gWvi4 = CDbl(tempstr)
            
        Case wvi5_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wvi5_eqtid)
            If tempstr <> "" Then gWvi5 = CDbl(tempstr)
    End Select
End Function
Public Function Set_WINCO_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case winco1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco1_eqtid)
            If tempstr <> "" Then gWinco1 = CDbl(tempstr)
            'MsgBox "winco1=" & winco1_eqtid & "," & winco1(mtolsec)
            
        Case winco2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco2_eqtid)
            If tempstr <> "" Then gWinco2 = CDbl(tempstr)
             'MsgBox "winco2=" & winco2_eqtid & "," & winco2(mtolsec)
             
        Case winco3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco3_eqtid)
            If tempstr <> "" Then gWinco3 = CDbl(tempstr)
             'MsgBox "winco3=" & winco3_eqtid & "," & winco3(mtolsec)
             
        Case winco4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco4_eqtid)
             'MsgBox "winco4=" & winco4_eqtid & "," & winco4(mtolsec)
            If tempstr <> "" Then gWinco4 = CDbl(tempstr)
            
        Case winco5_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, winco5_eqtid)
            If tempstr <> "" Then gWinco5 = CDbl(tempstr)
             'MsgBox "winco5=" & winco5_eqtid & "," & winco5(mtolsec)
    End Select
End Function
Public Function Set_WEXCO_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case wexco1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco1_eqtid)
            If tempstr <> "" Then gWexco1 = CDbl(tempstr)
            
        Case wexco2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco2_eqtid)
            If tempstr <> "" Then gWexco2 = CDbl(tempstr)
            
        Case wexco3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco3_eqtid)
            If tempstr <> "" Then gWexco3 = CDbl(tempstr)
            
        Case wexco4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, wexco4_eqtid)
            If tempstr <> "" Then gWexco4 = CDbl(tempstr)
    End Select
End Function
Public Function Set_EAN_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case ean1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean1_eqtid)
            If tempstr <> "" Then gEan1 = CDbl(tempstr)
            
        Case ean2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean2_eqtid)
            If tempstr <> "" Then gEan2 = CDbl(tempstr)
            
        Case ean3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean3_eqtid)
            If tempstr <> "" Then gEan3 = CDbl(tempstr)
            
        Case ean4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean4_eqtid)
            If tempstr <> "" Then gEan4 = CDbl(tempstr)
            
        Case ean5_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, ean5_eqtid)
            If tempstr <> "" Then gEan5 = CDbl(tempstr)
    End Select
End Function
Public Function Set_EVI_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case evi1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi1_eqtid)
            If tempstr <> "" Then gEvi1 = CDbl(tempstr)
            
        Case evi2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi2_eqtid)
            If tempstr <> "" Then gEvi2 = CDbl(tempstr)
            
        Case evi3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi3_eqtid)
            If tempstr <> "" Then gEvi3 = CDbl(tempstr)
            
        Case evi4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi4_eqtid)
            If tempstr <> "" Then gEvi4 = CDbl(tempstr)
            
        Case evi5_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, evi5_eqtid)
            If tempstr <> "" Then gEvi5 = CDbl(tempstr)
    End Select
End Function
Public Function Set_EINCO_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case einco1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco1_eqtid)
            If tempstr <> "" Then gEinco1 = CDbl(tempstr)
            'MsgBox "einco1=" & einco1_eqtid & "," & einco1(mtolsec)
            
        Case einco2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco2_eqtid)
            If tempstr <> "" Then gEinco2 = CDbl(tempstr)
            'MsgBox "einco2=" & einco2_eqtid & "," & einco2(mtolsec)
            
        Case einco3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco3_eqtid)
            If tempstr <> "" Then gEinco3 = CDbl(tempstr)
            'MsgBox "einco3=" & einco3_eqtid & "," & einco3(mtolsec)
            
        Case einco4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco4_eqtid)
            If tempstr <> "" Then gEinco4 = CDbl(tempstr)
            'MsgBox "einco4=" & einco4_eqtid & "," & einco4(mtolsec)
            
        Case einco5_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, einco5_eqtid)
            If tempstr <> "" Then gEinco5 = CDbl(tempstr)
            'MsgBox "einco5=" & einco5_eqtid & "," & einco5(mtolsec)
        End Select
End Function
Public Function Set_EEXCO_Value(strid As String)
On Error Resume Next
    Dim tempstr As String
    tempstr = ""
    Select Case strid
        Case eexco1_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco1_eqtid)
            If tempstr <> "" Then gEexco1 = CDbl(tempstr)
            
        Case eexco2_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco2_eqtid)
            If tempstr <> "" Then gEexco2 = CDbl(tempstr)
            
        Case eexco3_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco3_eqtid)
            If tempstr <> "" Then gEexco3 = CDbl(tempstr)
            
        Case eexco4_eqtid:
            tempstr = GetDynamicValue.Get_AirQuality(ventqTable, eexco4_eqtid)
            If tempstr <> "" Then gEexco4 = CDbl(tempstr)
    End Select
End Function
Public Function Set_AirCon_TMValue(strid As String)
On Error Resume Next
    Dim temstr As String
    temstr = ""
    Select Case strid
        Case cbtr_eqtid
            temstr = GetDynamicValue.Get_AirConTemp(airTable, cbtr_eqtid)
            If temstr <> "" Then gCbtr = CDbl(temstr)
        Case cbcr_eqtid
            temstr = GetDynamicValue.Get_AirConTemp(airTable, cbcr_eqtid)
            If temstr <> "" Then gCbcr = CDbl(temstr)
        Case fbtr_eqtid
            temstr = GetDynamicValue.Get_AirConTemp(airTable, fbtr_eqtid)
            If temstr <> "" Then gFbtr = CDbl(temstr)
        Case fbcr_eqtid
            temstr = GetDynamicValue.Get_AirConTemp(airTable, fbcr_eqtid)
            If temstr <> "" Then gFbcr = CDbl(temstr)
    End Select
End Function
    
Public Function Set_PowerMeasures(strid As String)
On Error Resume Next
    Dim tempstr As String
    Select Case strid
        Case pu51_a_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu51_a_eqtid)
            If tempstr <> "" Then gpu51_a_m = CDbl(tempstr)
        Case pu51_kv_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu51_kv_eqtid)
            If tempstr <> "" Then gpu51_kv_m = CDbl(tempstr)
        Case pu51_kwh_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu51_kwh_eqtid)
            If tempstr <> "" Then gpu51_kwh_m = CDbl(tempstr)
        Case pu52_a_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu52_a_eqtid)
            If tempstr <> "" Then gpu52_a_m = CDbl(tempstr)
        Case pu52_kv_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu52_kv_eqtid)
            If tempstr <> "" Then gpu52_kv_m = CDbl(tempstr)
        Case pu52_kwh_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu52_kwh_eqtid)
            If tempstr <> "" Then gpu52_kwh_m = CDbl(tempstr)
        Case tf51_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf51_eqtid)
            If tempstr <> "" Then gtf51_m = CDbl(tempstr)
        Case tf52_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf52_eqtid)
            If tempstr <> "" Then gtf52_m = CDbl(tempstr)
        Case pu11_a_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu11_a_eqtid)
            If tempstr <> "" Then gpu11_a_m = CDbl(tempstr)
        Case pu11_kv_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu11_kv_eqtid)
            If tempstr <> "" Then gpu11_kv_m = CDbl(tempstr)
        Case pu11_kwh_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu11_kwh_eqtid)
            If tempstr <> "" Then gpu11_kwh_m = CDbl(tempstr)
        Case pu12_a_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu12_a_eqtid)
            If tempstr <> "" Then gpu12_a_m = CDbl(tempstr)
        Case pu12_kv_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu12_kv_eqtid)
            If tempstr <> "" Then gpu12_kv_m = CDbl(tempstr)
        Case pu12_kwh_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, pu12_kwh_eqtid)
            If tempstr <> "" Then gpu12_kwh_m = CDbl(tempstr)
        Case tf11_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf11_eqtid)
            If tempstr <> "" Then gtf11_m = CDbl(tempstr)
        Case tf12_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf12_eqtid)
            If tempstr <> "" Then gtf12_m = CDbl(tempstr)
        Case tf21_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf21_eqtid)
            If tempstr <> "" Then gtf21_m = CDbl(tempstr)
        Case tf22_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf22_eqtid)
            If tempstr <> "" Then gtf22_m = CDbl(tempstr)
        Case tf31_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf31_eqtid)
            If tempstr <> "" Then gtf31_m = CDbl(tempstr)
        Case tf32_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf32_eqtid)
            If tempstr <> "" Then gtf32_m = CDbl(tempstr)
        Case tf41_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf41_eqtid)
            If tempstr <> "" Then gtf41_m = CDbl(tempstr)
        Case tf42_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf42_eqtid)
            If tempstr <> "" Then gtf42_m = CDbl(tempstr)
        '---Added for TT172---
         Case tf13_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf13_eqtid)
            If tempstr <> "" Then gtf13_m = CDbl(tempstr)
        Case tf14_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf14_eqtid)
            If tempstr <> "" Then gtf14_m = CDbl(tempstr)
        Case tf23_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf23_eqtid)
            If tempstr <> "" Then gtf23_m = CDbl(tempstr)
        Case tf43_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf43_eqtid)
            If tempstr <> "" Then gtf43_m = CDbl(tempstr)
        Case tf53_eqtid:
            tempstr = GetDynamicValue.Get_PowerMeasure(powTable, tf53_eqtid)
            If tempstr <> "" Then gtf53_m = CDbl(tempstr)
        '---------------------
    End Select
End Function

