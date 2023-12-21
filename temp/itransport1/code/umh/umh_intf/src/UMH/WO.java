package UMH;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "ITPT_UMH.idl"
 * <li> <b>IDL Name</b>      ::UMH::WO
 * <li> <b>Repository Id</b> IDL:UMH/WO:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct WO {
  ...
};
 * </pre>
 */
public final class WO implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String WOID;
  
  public java.lang.String ParentWOID;
  
  public short WOHierarchy;
  
  public java.lang.String Status;
  
  public long StatusTime;
  
  public java.lang.String EqptCode;
  
  public java.lang.String LocCode;
  
  public java.lang.String RptFailureClass;
  
  public java.lang.String RptProblemCode;
  
  public java.lang.String FailureClass;
  
  public java.lang.String ProblemCode;
  
  public java.lang.String WODesc;
  
  public java.lang.String AlarmID;
  
  public java.lang.String Remarks;
  
  public long ProblemOccuredTime;
  
  public java.lang.String ContractorID;
  
  public short WOPriority;
  
  public int FaultOnsiteIndicator;
  
  public java.lang.String Caller_Name;
  
  public java.lang.String Caller_Contact_No;
  
  public long Caller_Time;
  
  public java.lang.String CSO_Name;
  
  public long Alarm_Close_Time;

  public WO () {
  }

  public WO (final java.lang.String WOID, 
             final java.lang.String ParentWOID, 
             final short WOHierarchy, 
             final java.lang.String Status, 
             final long StatusTime, 
             final java.lang.String EqptCode, 
             final java.lang.String LocCode, 
             final java.lang.String RptFailureClass, 
             final java.lang.String RptProblemCode, 
             final java.lang.String FailureClass, 
             final java.lang.String ProblemCode, 
             final java.lang.String WODesc, 
             final java.lang.String AlarmID, 
             final java.lang.String Remarks, 
             final long ProblemOccuredTime, 
             final java.lang.String ContractorID, 
             final short WOPriority, 
             final int FaultOnsiteIndicator, 
             final java.lang.String Caller_Name, 
             final java.lang.String Caller_Contact_No, 
             final long Caller_Time, 
             final java.lang.String CSO_Name, 
             final long Alarm_Close_Time) {
    this.WOID = WOID;
    this.ParentWOID = ParentWOID;
    this.WOHierarchy = WOHierarchy;
    this.Status = Status;
    this.StatusTime = StatusTime;
    this.EqptCode = EqptCode;
    this.LocCode = LocCode;
    this.RptFailureClass = RptFailureClass;
    this.RptProblemCode = RptProblemCode;
    this.FailureClass = FailureClass;
    this.ProblemCode = ProblemCode;
    this.WODesc = WODesc;
    this.AlarmID = AlarmID;
    this.Remarks = Remarks;
    this.ProblemOccuredTime = ProblemOccuredTime;
    this.ContractorID = ContractorID;
    this.WOPriority = WOPriority;
    this.FaultOnsiteIndicator = FaultOnsiteIndicator;
    this.Caller_Name = Caller_Name;
    this.Caller_Contact_No = Caller_Contact_No;
    this.Caller_Time = Caller_Time;
    this.CSO_Name = CSO_Name;
    this.Alarm_Close_Time = Alarm_Close_Time;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.WO {");
    _ret.append("\n");
    _ret.append("java.lang.String WOID=");
    _ret.append(WOID != null?'\"' + WOID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ParentWOID=");
    _ret.append(ParentWOID != null?'\"' + ParentWOID + '\"':null);
    _ret.append(",\n");
    _ret.append("short WOHierarchy=");
    _ret.append(WOHierarchy);
    _ret.append(",\n");
    _ret.append("java.lang.String Status=");
    _ret.append(Status != null?'\"' + Status + '\"':null);
    _ret.append(",\n");
    _ret.append("long StatusTime=");
    _ret.append(StatusTime);
    _ret.append(",\n");
    _ret.append("java.lang.String EqptCode=");
    _ret.append(EqptCode != null?'\"' + EqptCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LocCode=");
    _ret.append(LocCode != null?'\"' + LocCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RptFailureClass=");
    _ret.append(RptFailureClass != null?'\"' + RptFailureClass + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RptProblemCode=");
    _ret.append(RptProblemCode != null?'\"' + RptProblemCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FailureClass=");
    _ret.append(FailureClass != null?'\"' + FailureClass + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ProblemCode=");
    _ret.append(ProblemCode != null?'\"' + ProblemCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String WODesc=");
    _ret.append(WODesc != null?'\"' + WODesc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AlarmID=");
    _ret.append(AlarmID != null?'\"' + AlarmID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Remarks=");
    _ret.append(Remarks != null?'\"' + Remarks + '\"':null);
    _ret.append(",\n");
    _ret.append("long ProblemOccuredTime=");
    _ret.append(ProblemOccuredTime);
    _ret.append(",\n");
    _ret.append("java.lang.String ContractorID=");
    _ret.append(ContractorID != null?'\"' + ContractorID + '\"':null);
    _ret.append(",\n");
    _ret.append("short WOPriority=");
    _ret.append(WOPriority);
    _ret.append(",\n");
    _ret.append("int FaultOnsiteIndicator=");
    _ret.append(FaultOnsiteIndicator);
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

    if (o instanceof UMH.WO) {
      final UMH.WO obj = (UMH.WO)o;
      boolean res = true;
      do {
        res = this.WOID == obj.WOID ||
         (this.WOID != null && obj.WOID != null && this.WOID.equals(obj.WOID));
        if (!res) break;
        res = this.ParentWOID == obj.ParentWOID ||
         (this.ParentWOID != null && obj.ParentWOID != null && this.ParentWOID.equals(obj.ParentWOID));
        if (!res) break;
        res = this.WOHierarchy == obj.WOHierarchy;
        if (!res) break;
        res = this.Status == obj.Status ||
         (this.Status != null && obj.Status != null && this.Status.equals(obj.Status));
        if (!res) break;
        res = this.StatusTime == obj.StatusTime;
        if (!res) break;
        res = this.EqptCode == obj.EqptCode ||
         (this.EqptCode != null && obj.EqptCode != null && this.EqptCode.equals(obj.EqptCode));
        if (!res) break;
        res = this.LocCode == obj.LocCode ||
         (this.LocCode != null && obj.LocCode != null && this.LocCode.equals(obj.LocCode));
        if (!res) break;
        res = this.RptFailureClass == obj.RptFailureClass ||
         (this.RptFailureClass != null && obj.RptFailureClass != null && this.RptFailureClass.equals(obj.RptFailureClass));
        if (!res) break;
        res = this.RptProblemCode == obj.RptProblemCode ||
         (this.RptProblemCode != null && obj.RptProblemCode != null && this.RptProblemCode.equals(obj.RptProblemCode));
        if (!res) break;
        res = this.FailureClass == obj.FailureClass ||
         (this.FailureClass != null && obj.FailureClass != null && this.FailureClass.equals(obj.FailureClass));
        if (!res) break;
        res = this.ProblemCode == obj.ProblemCode ||
         (this.ProblemCode != null && obj.ProblemCode != null && this.ProblemCode.equals(obj.ProblemCode));
        if (!res) break;
        res = this.WODesc == obj.WODesc ||
         (this.WODesc != null && obj.WODesc != null && this.WODesc.equals(obj.WODesc));
        if (!res) break;
        res = this.AlarmID == obj.AlarmID ||
         (this.AlarmID != null && obj.AlarmID != null && this.AlarmID.equals(obj.AlarmID));
        if (!res) break;
        res = this.Remarks == obj.Remarks ||
         (this.Remarks != null && obj.Remarks != null && this.Remarks.equals(obj.Remarks));
        if (!res) break;
        res = this.ProblemOccuredTime == obj.ProblemOccuredTime;
        if (!res) break;
        res = this.ContractorID == obj.ContractorID ||
         (this.ContractorID != null && obj.ContractorID != null && this.ContractorID.equals(obj.ContractorID));
        if (!res) break;
        res = this.WOPriority == obj.WOPriority;
        if (!res) break;
        res = this.FaultOnsiteIndicator == obj.FaultOnsiteIndicator;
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
