package itransport.oim.intf.umh.corba;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "itpt_umh.idl"
 * <li> <b>IDL Name</b>      ::UMH::GenericAlarmOpen
 * <li> <b>Repository Id</b> IDL:UMH/GenericAlarmOpen:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GenericAlarmOpen {
  ...
};
 * </pre>
 */
public final class GenericAlarmOpen implements org.omg.CORBA.portable.IDLEntity {
  
  public long RptTime;
  
  public long AlarmStartTime;
  
  public java.lang.String AssetCode;
  
  public java.lang.String RptFailureClass;
  
  public java.lang.String RptProblemCode;
  
  public java.lang.String AlarmID;
  
  public java.lang.String WODesc;
  
  public java.lang.String Remarks;
  
  public java.lang.String RptBy;
  
  public short Origin;
  
  public java.lang.String CallerName;
  
  public java.lang.String CallerContactNo;
  
  public long CallerTime;
  
  public java.lang.String CSOName;
  
  public boolean ConfirmFlag;
  
  public short WOPriority;

  public GenericAlarmOpen () {
    AssetCode = "";
    RptFailureClass = "";
    RptProblemCode = "";
    AlarmID = "";
    WODesc = "";
    Remarks = "";
    RptBy = "";
    CallerName = "";
    CallerContactNo = "";
    CSOName = "";
  }

  public GenericAlarmOpen (final long RptTime, 
                           final long AlarmStartTime, 
                           final java.lang.String AssetCode, 
                           final java.lang.String RptFailureClass, 
                           final java.lang.String RptProblemCode, 
                           final java.lang.String AlarmID, 
                           final java.lang.String WODesc, 
                           final java.lang.String Remarks, 
                           final java.lang.String RptBy, 
                           final short Origin, 
                           final java.lang.String CallerName, 
                           final java.lang.String CallerContactNo, 
                           final long CallerTime, 
                           final java.lang.String CSOName, 
                           final boolean ConfirmFlag, 
                           final short WOPriority) {
    this.RptTime = RptTime;
    this.AlarmStartTime = AlarmStartTime;
    this.AssetCode = AssetCode;
    this.RptFailureClass = RptFailureClass;
    this.RptProblemCode = RptProblemCode;
    this.AlarmID = AlarmID;
    this.WODesc = WODesc;
    this.Remarks = Remarks;
    this.RptBy = RptBy;
    this.Origin = Origin;
    this.CallerName = CallerName;
    this.CallerContactNo = CallerContactNo;
    this.CallerTime = CallerTime;
    this.CSOName = CSOName;
    this.ConfirmFlag = ConfirmFlag;
    this.WOPriority = WOPriority;
  }

  @Override
public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct UMH.GenericAlarmOpen {");
    _ret.append("\n");
    _ret.append("long RptTime=");
    _ret.append(RptTime);
    _ret.append(",\n");
    _ret.append("long AlarmStartTime=");
    _ret.append(AlarmStartTime);
    _ret.append(",\n");
    _ret.append("java.lang.String AssetCode=");
    _ret.append(AssetCode != null?'\"' + AssetCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RptFailureClass=");
    _ret.append(RptFailureClass != null?'\"' + RptFailureClass + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RptProblemCode=");
    _ret.append(RptProblemCode != null?'\"' + RptProblemCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AlarmID=");
    _ret.append(AlarmID != null?'\"' + AlarmID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String WODesc=");
    _ret.append(WODesc != null?'\"' + WODesc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Remarks=");
    _ret.append(Remarks != null?'\"' + Remarks + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String RptBy=");
    _ret.append(RptBy != null?'\"' + RptBy + '\"':null);
    _ret.append(",\n");
    _ret.append("short Origin=");
    _ret.append(Origin);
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
    _ret.append("boolean ConfirmFlag=");
    _ret.append(ConfirmFlag);
    _ret.append(",\n");
    _ret.append("short WOPriority=");
    _ret.append(WOPriority);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  @Override
public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.oim.intf.umh.corba.GenericAlarmOpen) {
      final itransport.oim.intf.umh.corba.GenericAlarmOpen obj = (itransport.oim.intf.umh.corba.GenericAlarmOpen)o;
      boolean res = true;
      do {
        res = this.RptTime == obj.RptTime;
        if (!res) break;
        res = this.AlarmStartTime == obj.AlarmStartTime;
        if (!res) break;
        res = this.AssetCode == obj.AssetCode ||
         (this.AssetCode != null && obj.AssetCode != null && this.AssetCode.equals(obj.AssetCode));
        if (!res) break;
        res = this.RptFailureClass == obj.RptFailureClass ||
         (this.RptFailureClass != null && obj.RptFailureClass != null && this.RptFailureClass.equals(obj.RptFailureClass));
        if (!res) break;
        res = this.RptProblemCode == obj.RptProblemCode ||
         (this.RptProblemCode != null && obj.RptProblemCode != null && this.RptProblemCode.equals(obj.RptProblemCode));
        if (!res) break;
        res = this.AlarmID == obj.AlarmID ||
         (this.AlarmID != null && obj.AlarmID != null && this.AlarmID.equals(obj.AlarmID));
        if (!res) break;
        res = this.WODesc == obj.WODesc ||
         (this.WODesc != null && obj.WODesc != null && this.WODesc.equals(obj.WODesc));
        if (!res) break;
        res = this.Remarks == obj.Remarks ||
         (this.Remarks != null && obj.Remarks != null && this.Remarks.equals(obj.Remarks));
        if (!res) break;
        res = this.RptBy == obj.RptBy ||
         (this.RptBy != null && obj.RptBy != null && this.RptBy.equals(obj.RptBy));
        if (!res) break;
        res = this.Origin == obj.Origin;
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
        res = this.ConfirmFlag == obj.ConfirmFlag;
        if (!res) break;
        res = this.WOPriority == obj.WOPriority;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
