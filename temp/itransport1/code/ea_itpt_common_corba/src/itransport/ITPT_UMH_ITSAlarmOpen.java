package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ITPT_UMH_ITSAlarmOpen
 * <li> <b>Repository Id</b> IDL:itransport/ITPT_UMH_ITSAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ITPT_UMH_ITSAlarmOpen {
  ...
};
 * </pre>
 */
public final class ITPT_UMH_ITSAlarmOpen implements org.omg.CORBA.portable.IDLEntity {
  
  public long Report_time;
  
  public long Alarm_Start_Time;
  
  public java.lang.String Asset_Code;
  
  public java.lang.String Reported_Failure_Class;
  
  public java.lang.String Reported_Problem_Code;
  
  public java.lang.String Alarm_ID;
  
  public java.lang.String WO_Desc;
  
  public java.lang.String Remarks;
  
  public java.lang.String Reported_By;
  
  public short Origin;
  
  public java.lang.String Caller_Name;
  
  public java.lang.String Caller_Contact_No;
  
  public long Caller_Time;
  
  public java.lang.String CSO_Name;
  
  public boolean Confirm_Flag;
  
  public short Work_Order_Priority;
  
  public int unique_id;

  public ITPT_UMH_ITSAlarmOpen () {
    Asset_Code = "";
    Reported_Failure_Class = "";
    Reported_Problem_Code = "";
    Alarm_ID = "";
    WO_Desc = "";
    Remarks = "";
    Reported_By = "";
    Caller_Name = "";
    Caller_Contact_No = "";
    CSO_Name = "";
  }

  public ITPT_UMH_ITSAlarmOpen (final long Report_time, 
                                final long Alarm_Start_Time, 
                                final java.lang.String Asset_Code, 
                                final java.lang.String Reported_Failure_Class, 
                                final java.lang.String Reported_Problem_Code, 
                                final java.lang.String Alarm_ID, 
                                final java.lang.String WO_Desc, 
                                final java.lang.String Remarks, 
                                final java.lang.String Reported_By, 
                                final short Origin, 
                                final java.lang.String Caller_Name, 
                                final java.lang.String Caller_Contact_No, 
                                final long Caller_Time, 
                                final java.lang.String CSO_Name, 
                                final boolean Confirm_Flag, 
                                final short Work_Order_Priority, 
                                final int unique_id) {
    this.Report_time = Report_time;
    this.Alarm_Start_Time = Alarm_Start_Time;
    this.Asset_Code = Asset_Code;
    this.Reported_Failure_Class = Reported_Failure_Class;
    this.Reported_Problem_Code = Reported_Problem_Code;
    this.Alarm_ID = Alarm_ID;
    this.WO_Desc = WO_Desc;
    this.Remarks = Remarks;
    this.Reported_By = Reported_By;
    this.Origin = Origin;
    this.Caller_Name = Caller_Name;
    this.Caller_Contact_No = Caller_Contact_No;
    this.Caller_Time = Caller_Time;
    this.CSO_Name = CSO_Name;
    this.Confirm_Flag = Confirm_Flag;
    this.Work_Order_Priority = Work_Order_Priority;
    this.unique_id = unique_id;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ITPT_UMH_ITSAlarmOpen {");
    _ret.append("\n");
    _ret.append("long Report_time=");
    _ret.append(Report_time);
    _ret.append(",\n");
    _ret.append("long Alarm_Start_Time=");
    _ret.append(Alarm_Start_Time);
    _ret.append(",\n");
    _ret.append("java.lang.String Asset_Code=");
    _ret.append(Asset_Code != null?'\"' + Asset_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Reported_Failure_Class=");
    _ret.append(Reported_Failure_Class != null?'\"' + Reported_Failure_Class + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Reported_Problem_Code=");
    _ret.append(Reported_Problem_Code != null?'\"' + Reported_Problem_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Alarm_ID=");
    _ret.append(Alarm_ID != null?'\"' + Alarm_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String WO_Desc=");
    _ret.append(WO_Desc != null?'\"' + WO_Desc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Remarks=");
    _ret.append(Remarks != null?'\"' + Remarks + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Reported_By=");
    _ret.append(Reported_By != null?'\"' + Reported_By + '\"':null);
    _ret.append(",\n");
    _ret.append("short Origin=");
    _ret.append(Origin);
    _ret.append(",\n");
    _ret.append("java.lang.String Caller_Name=");
    _ret.append(Caller_Name != null?'\"' + Caller_Name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Caller_Contact_No=");
    _ret.append(Caller_Contact_No != null?'\"' + Caller_Contact_No + '\"':null);
    _ret.append(",\n");
    _ret.append("long Caller_Time=");
    _ret.append(Caller_Time);
    _ret.append(",\n");
    _ret.append("java.lang.String CSO_Name=");
    _ret.append(CSO_Name != null?'\"' + CSO_Name + '\"':null);
    _ret.append(",\n");
    _ret.append("boolean Confirm_Flag=");
    _ret.append(Confirm_Flag);
    _ret.append(",\n");
    _ret.append("short Work_Order_Priority=");
    _ret.append(Work_Order_Priority);
    _ret.append(",\n");
    _ret.append("int unique_id=");
    _ret.append(unique_id);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ITPT_UMH_ITSAlarmOpen) {
      final itransport.ITPT_UMH_ITSAlarmOpen obj = (itransport.ITPT_UMH_ITSAlarmOpen)o;
      boolean res = true;
      do {
        res = this.Report_time == obj.Report_time;
        if (!res) break;
        res = this.Alarm_Start_Time == obj.Alarm_Start_Time;
        if (!res) break;
        res = this.Asset_Code == obj.Asset_Code ||
         (this.Asset_Code != null && obj.Asset_Code != null && this.Asset_Code.equals(obj.Asset_Code));
        if (!res) break;
        res = this.Reported_Failure_Class == obj.Reported_Failure_Class ||
         (this.Reported_Failure_Class != null && obj.Reported_Failure_Class != null && this.Reported_Failure_Class.equals(obj.Reported_Failure_Class));
        if (!res) break;
        res = this.Reported_Problem_Code == obj.Reported_Problem_Code ||
         (this.Reported_Problem_Code != null && obj.Reported_Problem_Code != null && this.Reported_Problem_Code.equals(obj.Reported_Problem_Code));
        if (!res) break;
        res = this.Alarm_ID == obj.Alarm_ID ||
         (this.Alarm_ID != null && obj.Alarm_ID != null && this.Alarm_ID.equals(obj.Alarm_ID));
        if (!res) break;
        res = this.WO_Desc == obj.WO_Desc ||
         (this.WO_Desc != null && obj.WO_Desc != null && this.WO_Desc.equals(obj.WO_Desc));
        if (!res) break;
        res = this.Remarks == obj.Remarks ||
         (this.Remarks != null && obj.Remarks != null && this.Remarks.equals(obj.Remarks));
        if (!res) break;
        res = this.Reported_By == obj.Reported_By ||
         (this.Reported_By != null && obj.Reported_By != null && this.Reported_By.equals(obj.Reported_By));
        if (!res) break;
        res = this.Origin == obj.Origin;
        if (!res) break;
        res = this.Caller_Name == obj.Caller_Name ||
         (this.Caller_Name != null && obj.Caller_Name != null && this.Caller_Name.equals(obj.Caller_Name));
        if (!res) break;
        res = this.Caller_Contact_No == obj.Caller_Contact_No ||
         (this.Caller_Contact_No != null && obj.Caller_Contact_No != null && this.Caller_Contact_No.equals(obj.Caller_Contact_No));
        if (!res) break;
        res = this.Caller_Time == obj.Caller_Time;
        if (!res) break;
        res = this.CSO_Name == obj.CSO_Name ||
         (this.CSO_Name != null && obj.CSO_Name != null && this.CSO_Name.equals(obj.CSO_Name));
        if (!res) break;
        res = this.Confirm_Flag == obj.Confirm_Flag;
        if (!res) break;
        res = this.Work_Order_Priority == obj.Work_Order_Priority;
        if (!res) break;
        res = this.unique_id == obj.unique_id;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
