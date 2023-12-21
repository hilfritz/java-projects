package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_umh_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ITPT_WO
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ITPT_WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_ITPT_WO {
  ...
};
 * </pre>
 */
public final class UMH_ITPT_WO implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String Work_Order_ID;
  
  public java.lang.String Parent_Work_Order_ID;
  
  public short Work_Order_Hierarchy;
  
  public java.lang.String Status;
  
  public long Status_Time;
  
  public java.lang.String Equipment_Code;
  
  public java.lang.String Location_Code;
  
  public java.lang.String Reported_Failure_Class;
  
  public java.lang.String Reported_Problem_Code;
  
  public java.lang.String Failure_Class;
  
  public java.lang.String Problem_Code;
  
  public java.lang.String WO_Description;
  
  public java.lang.String Alarm_ID;
  
  public java.lang.String Remarks;
  
  public long Problem_Occurred_Time;
  
  public java.lang.String Contractor_ID;
  
  public short Work_Order_Priority;
  
  public int Fault_Onsite_Indicator;
  
  public java.lang.String Caller_Name;
  
  public java.lang.String Caller_Contact_No;
  
  public long Caller_Time;
  
  public java.lang.String CSO_Name;
  
  public long Alarm_Close_Time;

  public UMH_ITPT_WO () {
    Work_Order_ID = "";
    Parent_Work_Order_ID = "";
    Status = "";
    Equipment_Code = "";
    Location_Code = "";
    Reported_Failure_Class = "";
    Reported_Problem_Code = "";
    Failure_Class = "";
    Problem_Code = "";
    WO_Description = "";
    Alarm_ID = "";
    Remarks = "";
    Contractor_ID = "";
    Caller_Name = "";
    Caller_Contact_No = "";
    CSO_Name = "";
  }

  public UMH_ITPT_WO (final java.lang.String Work_Order_ID, 
                      final java.lang.String Parent_Work_Order_ID, 
                      final short Work_Order_Hierarchy, 
                      final java.lang.String Status, 
                      final long Status_Time, 
                      final java.lang.String Equipment_Code, 
                      final java.lang.String Location_Code, 
                      final java.lang.String Reported_Failure_Class, 
                      final java.lang.String Reported_Problem_Code, 
                      final java.lang.String Failure_Class, 
                      final java.lang.String Problem_Code, 
                      final java.lang.String WO_Description, 
                      final java.lang.String Alarm_ID, 
                      final java.lang.String Remarks, 
                      final long Problem_Occurred_Time, 
                      final java.lang.String Contractor_ID, 
                      final short Work_Order_Priority, 
                      final int Fault_Onsite_Indicator, 
                      final java.lang.String Caller_Name, 
                      final java.lang.String Caller_Contact_No, 
                      final long Caller_Time, 
                      final java.lang.String CSO_Name, 
                      final long Alarm_Close_Time) {
    this.Work_Order_ID = Work_Order_ID;
    this.Parent_Work_Order_ID = Parent_Work_Order_ID;
    this.Work_Order_Hierarchy = Work_Order_Hierarchy;
    this.Status = Status;
    this.Status_Time = Status_Time;
    this.Equipment_Code = Equipment_Code;
    this.Location_Code = Location_Code;
    this.Reported_Failure_Class = Reported_Failure_Class;
    this.Reported_Problem_Code = Reported_Problem_Code;
    this.Failure_Class = Failure_Class;
    this.Problem_Code = Problem_Code;
    this.WO_Description = WO_Description;
    this.Alarm_ID = Alarm_ID;
    this.Remarks = Remarks;
    this.Problem_Occurred_Time = Problem_Occurred_Time;
    this.Contractor_ID = Contractor_ID;
    this.Work_Order_Priority = Work_Order_Priority;
    this.Fault_Onsite_Indicator = Fault_Onsite_Indicator;
    this.Caller_Name = Caller_Name;
    this.Caller_Contact_No = Caller_Contact_No;
    this.Caller_Time = Caller_Time;
    this.CSO_Name = CSO_Name;
    this.Alarm_Close_Time = Alarm_Close_Time;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_ITPT_WO {");
    _ret.append("\n");
    _ret.append("java.lang.String Work_Order_ID=");
    _ret.append(Work_Order_ID != null?'\"' + Work_Order_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Parent_Work_Order_ID=");
    _ret.append(Parent_Work_Order_ID != null?'\"' + Parent_Work_Order_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("short Work_Order_Hierarchy=");
    _ret.append(Work_Order_Hierarchy);
    _ret.append(",\n");
    _ret.append("java.lang.String Status=");
    _ret.append(Status != null?'\"' + Status + '\"':null);
    _ret.append(",\n");
    _ret.append("long Status_Time=");
    _ret.append(Status_Time);
    _ret.append(",\n");
    _ret.append("java.lang.String Equipment_Code=");
    _ret.append(Equipment_Code != null?'\"' + Equipment_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Location_Code=");
    _ret.append(Location_Code != null?'\"' + Location_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Reported_Failure_Class=");
    _ret.append(Reported_Failure_Class != null?'\"' + Reported_Failure_Class + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Reported_Problem_Code=");
    _ret.append(Reported_Problem_Code != null?'\"' + Reported_Problem_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Failure_Class=");
    _ret.append(Failure_Class != null?'\"' + Failure_Class + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Problem_Code=");
    _ret.append(Problem_Code != null?'\"' + Problem_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String WO_Description=");
    _ret.append(WO_Description != null?'\"' + WO_Description + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Alarm_ID=");
    _ret.append(Alarm_ID != null?'\"' + Alarm_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Remarks=");
    _ret.append(Remarks != null?'\"' + Remarks + '\"':null);
    _ret.append(",\n");
    _ret.append("long Problem_Occurred_Time=");
    _ret.append(Problem_Occurred_Time);
    _ret.append(",\n");
    _ret.append("java.lang.String Contractor_ID=");
    _ret.append(Contractor_ID != null?'\"' + Contractor_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("short Work_Order_Priority=");
    _ret.append(Work_Order_Priority);
    _ret.append(",\n");
    _ret.append("int Fault_Onsite_Indicator=");
    _ret.append(Fault_Onsite_Indicator);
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
    _ret.append("long Alarm_Close_Time=");
    _ret.append(Alarm_Close_Time);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_ITPT_WO) {
      final itransport.UMH_ITPT_WO obj = (itransport.UMH_ITPT_WO)o;
      boolean res = true;
      do {
        res = this.Work_Order_ID == obj.Work_Order_ID ||
         (this.Work_Order_ID != null && obj.Work_Order_ID != null && this.Work_Order_ID.equals(obj.Work_Order_ID));
        if (!res) break;
        res = this.Parent_Work_Order_ID == obj.Parent_Work_Order_ID ||
         (this.Parent_Work_Order_ID != null && obj.Parent_Work_Order_ID != null && this.Parent_Work_Order_ID.equals(obj.Parent_Work_Order_ID));
        if (!res) break;
        res = this.Work_Order_Hierarchy == obj.Work_Order_Hierarchy;
        if (!res) break;
        res = this.Status == obj.Status ||
         (this.Status != null && obj.Status != null && this.Status.equals(obj.Status));
        if (!res) break;
        res = this.Status_Time == obj.Status_Time;
        if (!res) break;
        res = this.Equipment_Code == obj.Equipment_Code ||
         (this.Equipment_Code != null && obj.Equipment_Code != null && this.Equipment_Code.equals(obj.Equipment_Code));
        if (!res) break;
        res = this.Location_Code == obj.Location_Code ||
         (this.Location_Code != null && obj.Location_Code != null && this.Location_Code.equals(obj.Location_Code));
        if (!res) break;
        res = this.Reported_Failure_Class == obj.Reported_Failure_Class ||
         (this.Reported_Failure_Class != null && obj.Reported_Failure_Class != null && this.Reported_Failure_Class.equals(obj.Reported_Failure_Class));
        if (!res) break;
        res = this.Reported_Problem_Code == obj.Reported_Problem_Code ||
         (this.Reported_Problem_Code != null && obj.Reported_Problem_Code != null && this.Reported_Problem_Code.equals(obj.Reported_Problem_Code));
        if (!res) break;
        res = this.Failure_Class == obj.Failure_Class ||
         (this.Failure_Class != null && obj.Failure_Class != null && this.Failure_Class.equals(obj.Failure_Class));
        if (!res) break;
        res = this.Problem_Code == obj.Problem_Code ||
         (this.Problem_Code != null && obj.Problem_Code != null && this.Problem_Code.equals(obj.Problem_Code));
        if (!res) break;
        res = this.WO_Description == obj.WO_Description ||
         (this.WO_Description != null && obj.WO_Description != null && this.WO_Description.equals(obj.WO_Description));
        if (!res) break;
        res = this.Alarm_ID == obj.Alarm_ID ||
         (this.Alarm_ID != null && obj.Alarm_ID != null && this.Alarm_ID.equals(obj.Alarm_ID));
        if (!res) break;
        res = this.Remarks == obj.Remarks ||
         (this.Remarks != null && obj.Remarks != null && this.Remarks.equals(obj.Remarks));
        if (!res) break;
        res = this.Problem_Occurred_Time == obj.Problem_Occurred_Time;
        if (!res) break;
        res = this.Contractor_ID == obj.Contractor_ID ||
         (this.Contractor_ID != null && obj.Contractor_ID != null && this.Contractor_ID.equals(obj.Contractor_ID));
        if (!res) break;
        res = this.Work_Order_Priority == obj.Work_Order_Priority;
        if (!res) break;
        res = this.Fault_Onsite_Indicator == obj.Fault_Onsite_Indicator;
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
        res = this.Alarm_Close_Time == obj.Alarm_Close_Time;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
