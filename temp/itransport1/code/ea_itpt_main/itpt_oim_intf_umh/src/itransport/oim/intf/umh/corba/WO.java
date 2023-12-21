package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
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
  
  public long ProblemOccurredTime;
  
  public java.lang.String ContractorID;
  
  public short WOPriority;
  
  public int FaultOnsiteIndicator;
  
  public java.lang.String CallerName;
  
  public java.lang.String CallerContactNo;
  
  public long CallerTime;
  
  public java.lang.String CSOName;
  
  public long AlarmCloseTime;

  public WO () {
    WOID = "";
    ParentWOID = "";
    Status = "";
    EqptCode = "";
    LocCode = "";
    RptFailureClass = "";
    RptProblemCode = "";
    FailureClass = "";
    ProblemCode = "";
    WODesc = "";
    AlarmID = "";
    Remarks = "";
    ContractorID = "";
    CallerName = "";
    CallerContactNo = "";
    CSOName = "";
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
             final long ProblemOccurredTime, 
             final java.lang.String ContractorID, 
             final short WOPriority, 
             final int FaultOnsiteIndicator, 
             final java.lang.String CallerName, 
             final java.lang.String CallerContactNo, 
             final long CallerTime, 
             final java.lang.String CSOName, 
             final long AlarmCloseTime) {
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
    this.ProblemOccurredTime = ProblemOccurredTime;
    this.ContractorID = ContractorID;
    this.WOPriority = WOPriority;
    this.FaultOnsiteIndicator = FaultOnsiteIndicator;
    this.CallerName = CallerName;
    this.CallerContactNo = CallerContactNo;
    this.CallerTime = CallerTime;
    this.CSOName = CSOName;
    this.AlarmCloseTime = AlarmCloseTime;
  }

  @Override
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
    _ret.append("long ProblemOccurredTime=");
    _ret.append(ProblemOccurredTime);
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
    _ret.append("java.lang.String CallerName=");
    _ret.append(CallerName != null?'\"' + CallerName + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String CallerContactNo=");
    _ret.append(CallerContactNo != null?'\"' + CallerContactNo + '\"':null);
    _ret.append(",\n");
    _ret.append("long CallerTime=");
    _ret.append(CallerTime);
    _ret.append(",\n");
    _ret.append("java.lang.String CSOName=");
    _ret.append(CSOName != null?'\"' + CSOName + '\"':null);
    _ret.append(",\n");
    _ret.append("long AlarmCloseTime=");
    _ret.append(AlarmCloseTime);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  @Override
public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.oim.intf.umh.corba.WO) {
      final itransport.oim.intf.umh.corba.WO obj = (itransport.oim.intf.umh.corba.WO)o;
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
        res = this.ProblemOccurredTime == obj.ProblemOccurredTime;
        if (!res) break;
        res = this.ContractorID == obj.ContractorID ||
         (this.ContractorID != null && obj.ContractorID != null && this.ContractorID.equals(obj.ContractorID));
        if (!res) break;
        res = this.WOPriority == obj.WOPriority;
        if (!res) break;
        res = this.FaultOnsiteIndicator == obj.FaultOnsiteIndicator;
        if (!res) break;
        res = this.CallerName == obj.CallerName ||
         (this.CallerName != null && obj.CallerName != null && this.CallerName.equals(obj.CallerName));
        if (!res) break;
        res = this.CallerContactNo == obj.CallerContactNo ||
         (this.CallerContactNo != null && obj.CallerContactNo != null && this.CallerContactNo.equals(obj.CallerContactNo));
        if (!res) break;
        res = this.CallerTime == obj.CallerTime;
        if (!res) break;
        res = this.CSOName == obj.CSOName ||
         (this.CSOName != null && obj.CSOName != null && this.CSOName.equals(obj.CSOName));
        if (!res) break;
        res = this.AlarmCloseTime == obj.AlarmCloseTime;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
