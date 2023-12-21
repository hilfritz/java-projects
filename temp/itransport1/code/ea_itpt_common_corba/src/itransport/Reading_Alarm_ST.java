package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_st_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Reading_Alarm_ST
 * <li> <b>Repository Id</b> IDL:itransport/Reading_Alarm_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Reading_Alarm_ST {
  ...
};
 * </pre>
 */
public final class Reading_Alarm_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm_id;
  
  public long detectDate;
  
  public long ackTime;
  
  public long clearTime;
  
  public java.lang.String userId;
  
  public java.lang.String equipmentId;
  
  public java.lang.String alarmCode;
  
  public java.lang.String freeText;
  
  public java.lang.String status;
  
  public java.lang.String alarm_description;
  
  public java.lang.String tunnelID;
  
  public byte zoneId;
  
  public java.lang.String UMH_send_flag;
  
  public long report_time;
  
  public byte work_order_priority;
  
  public java.lang.String reported_failure_class;
  
  public java.lang.String remarks;
  
  public java.lang.String reported_by;
  
  public java.lang.String caller_name;
  
  public java.lang.String caller_contact_no;
  
  public long caller_time;
  
  public java.lang.String cso_name;
  
  public boolean dup;
  
  public short caller_Origin;

  public Reading_Alarm_ST () {
    alarm_id = "";
    userId = "";
    equipmentId = "";
    alarmCode = "";
    freeText = "";
    status = "";
    alarm_description = "";
    tunnelID = "";
    UMH_send_flag = "";
    reported_failure_class = "";
    remarks = "";
    reported_by = "";
    caller_name = "";
    caller_contact_no = "";
    cso_name = "";
  }

  public Reading_Alarm_ST (final java.lang.String alarm_id, 
                           final long detectDate, 
                           final long ackTime, 
                           final long clearTime, 
                           final java.lang.String userId, 
                           final java.lang.String equipmentId, 
                           final java.lang.String alarmCode, 
                           final java.lang.String freeText, 
                           final java.lang.String status, 
                           final java.lang.String alarm_description, 
                           final java.lang.String tunnelID, 
                           final byte zoneId, 
                           final java.lang.String UMH_send_flag, 
                           final long report_time, 
                           final byte work_order_priority, 
                           final java.lang.String reported_failure_class, 
                           final java.lang.String remarks, 
                           final java.lang.String reported_by, 
                           final java.lang.String caller_name, 
                           final java.lang.String caller_contact_no, 
                           final long caller_time, 
                           final java.lang.String cso_name, 
                           final boolean dup, 
                           final short caller_Origin) {
    this.alarm_id = alarm_id;
    this.detectDate = detectDate;
    this.ackTime = ackTime;
    this.clearTime = clearTime;
    this.userId = userId;
    this.equipmentId = equipmentId;
    this.alarmCode = alarmCode;
    this.freeText = freeText;
    this.status = status;
    this.alarm_description = alarm_description;
    this.tunnelID = tunnelID;
    this.zoneId = zoneId;
    this.UMH_send_flag = UMH_send_flag;
    this.report_time = report_time;
    this.work_order_priority = work_order_priority;
    this.reported_failure_class = reported_failure_class;
    this.remarks = remarks;
    this.reported_by = reported_by;
    this.caller_name = caller_name;
    this.caller_contact_no = caller_contact_no;
    this.caller_time = caller_time;
    this.cso_name = cso_name;
    this.dup = dup;
    this.caller_Origin = caller_Origin;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Reading_Alarm_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm_id=");
    _ret.append(alarm_id != null?'\"' + alarm_id + '\"':null);
    _ret.append(",\n");
    _ret.append("long detectDate=");
    _ret.append(detectDate);
    _ret.append(",\n");
    _ret.append("long ackTime=");
    _ret.append(ackTime);
    _ret.append(",\n");
    _ret.append("long clearTime=");
    _ret.append(clearTime);
    _ret.append(",\n");
    _ret.append("java.lang.String userId=");
    _ret.append(userId != null?'\"' + userId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String equipmentId=");
    _ret.append(equipmentId != null?'\"' + equipmentId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String alarmCode=");
    _ret.append(alarmCode != null?'\"' + alarmCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String freeText=");
    _ret.append(freeText != null?'\"' + freeText + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String status=");
    _ret.append(status != null?'\"' + status + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String alarm_description=");
    _ret.append(alarm_description != null?'\"' + alarm_description + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String tunnelID=");
    _ret.append(tunnelID != null?'\"' + tunnelID + '\"':null);
    _ret.append(",\n");
    _ret.append("byte zoneId=");
    _ret.append(zoneId);
    _ret.append(",\n");
    _ret.append("java.lang.String UMH_send_flag=");
    _ret.append(UMH_send_flag != null?'\"' + UMH_send_flag + '\"':null);
    _ret.append(",\n");
    _ret.append("long report_time=");
    _ret.append(report_time);
    _ret.append(",\n");
    _ret.append("byte work_order_priority=");
    _ret.append(work_order_priority);
    _ret.append(",\n");
    _ret.append("java.lang.String reported_failure_class=");
    _ret.append(reported_failure_class != null?'\"' + reported_failure_class + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String remarks=");
    _ret.append(remarks != null?'\"' + remarks + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String reported_by=");
    _ret.append(reported_by != null?'\"' + reported_by + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String caller_name=");
    _ret.append(caller_name != null?'\"' + caller_name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String caller_contact_no=");
    _ret.append(caller_contact_no != null?'\"' + caller_contact_no + '\"':null);
    _ret.append(",\n");
    _ret.append("long caller_time=");
    _ret.append(caller_time);
    _ret.append(",\n");
    _ret.append("java.lang.String cso_name=");
    _ret.append(cso_name != null?'\"' + cso_name + '\"':null);
    _ret.append(",\n");
    _ret.append("boolean dup=");
    _ret.append(dup);
    _ret.append(",\n");
    _ret.append("short caller_Origin=");
    _ret.append(caller_Origin);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Reading_Alarm_ST) {
      final itransport.Reading_Alarm_ST obj = (itransport.Reading_Alarm_ST)o;
      boolean res = true;
      do {
        res = this.alarm_id == obj.alarm_id ||
         (this.alarm_id != null && obj.alarm_id != null && this.alarm_id.equals(obj.alarm_id));
        if (!res) break;
        res = this.detectDate == obj.detectDate;
        if (!res) break;
        res = this.ackTime == obj.ackTime;
        if (!res) break;
        res = this.clearTime == obj.clearTime;
        if (!res) break;
        res = this.userId == obj.userId ||
         (this.userId != null && obj.userId != null && this.userId.equals(obj.userId));
        if (!res) break;
        res = this.equipmentId == obj.equipmentId ||
         (this.equipmentId != null && obj.equipmentId != null && this.equipmentId.equals(obj.equipmentId));
        if (!res) break;
        res = this.alarmCode == obj.alarmCode ||
         (this.alarmCode != null && obj.alarmCode != null && this.alarmCode.equals(obj.alarmCode));
        if (!res) break;
        res = this.freeText == obj.freeText ||
         (this.freeText != null && obj.freeText != null && this.freeText.equals(obj.freeText));
        if (!res) break;
        res = this.status == obj.status ||
         (this.status != null && obj.status != null && this.status.equals(obj.status));
        if (!res) break;
        res = this.alarm_description == obj.alarm_description ||
         (this.alarm_description != null && obj.alarm_description != null && this.alarm_description.equals(obj.alarm_description));
        if (!res) break;
        res = this.tunnelID == obj.tunnelID ||
         (this.tunnelID != null && obj.tunnelID != null && this.tunnelID.equals(obj.tunnelID));
        if (!res) break;
        res = this.zoneId == obj.zoneId;
        if (!res) break;
        res = this.UMH_send_flag == obj.UMH_send_flag ||
         (this.UMH_send_flag != null && obj.UMH_send_flag != null && this.UMH_send_flag.equals(obj.UMH_send_flag));
        if (!res) break;
        res = this.report_time == obj.report_time;
        if (!res) break;
        res = this.work_order_priority == obj.work_order_priority;
        if (!res) break;
        res = this.reported_failure_class == obj.reported_failure_class ||
         (this.reported_failure_class != null && obj.reported_failure_class != null && this.reported_failure_class.equals(obj.reported_failure_class));
        if (!res) break;
        res = this.remarks == obj.remarks ||
         (this.remarks != null && obj.remarks != null && this.remarks.equals(obj.remarks));
        if (!res) break;
        res = this.reported_by == obj.reported_by ||
         (this.reported_by != null && obj.reported_by != null && this.reported_by.equals(obj.reported_by));
        if (!res) break;
        res = this.caller_name == obj.caller_name ||
         (this.caller_name != null && obj.caller_name != null && this.caller_name.equals(obj.caller_name));
        if (!res) break;
        res = this.caller_contact_no == obj.caller_contact_no ||
         (this.caller_contact_no != null && obj.caller_contact_no != null && this.caller_contact_no.equals(obj.caller_contact_no));
        if (!res) break;
        res = this.caller_time == obj.caller_time;
        if (!res) break;
        res = this.cso_name == obj.cso_name ||
         (this.cso_name != null && obj.cso_name != null && this.cso_name.equals(obj.cso_name));
        if (!res) break;
        res = this.dup == obj.dup;
        if (!res) break;
        res = this.caller_Origin == obj.caller_Origin;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
