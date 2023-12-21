package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmData
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TechAlarmData {
  ...
};
 * </pre>
 */
public final class TechAlarmData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarmID;
  
  public java.lang.String equipID;
  
  public java.lang.String failureClass;
  
  public short alarmCode;
  
  public long detTime;
  
  public short status;

  public TechAlarmData () {
    alarmID = "";
    equipID = "";
    failureClass = "";
  }

  public TechAlarmData (final java.lang.String alarmID, 
                        final java.lang.String equipID, 
                        final java.lang.String failureClass, 
                        final short alarmCode, 
                        final long detTime, 
                        final short status) {
    this.alarmID = alarmID;
    this.equipID = equipID;
    this.failureClass = failureClass;
    this.alarmCode = alarmCode;
    this.detTime = detTime;
    this.status = status;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TechAlarmData {");
    _ret.append("\n");
    _ret.append("java.lang.String alarmID=");
    _ret.append(alarmID != null?'\"' + alarmID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String failureClass=");
    _ret.append(failureClass != null?'\"' + failureClass + '\"':null);
    _ret.append(",\n");
    _ret.append("short alarmCode=");
    _ret.append(alarmCode);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append(",\n");
    _ret.append("short status=");
    _ret.append(status);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TechAlarmData) {
      final itransport.TechAlarmData obj = (itransport.TechAlarmData)o;
      boolean res = true;
      do {
        res = this.alarmID == obj.alarmID ||
         (this.alarmID != null && obj.alarmID != null && this.alarmID.equals(obj.alarmID));
        if (!res) break;
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.failureClass == obj.failureClass ||
         (this.failureClass != null && obj.failureClass != null && this.failureClass.equals(obj.failureClass));
        if (!res) break;
        res = this.alarmCode == obj.alarmCode;
        if (!res) break;
        res = this.detTime == obj.detTime;
        if (!res) break;
        res = this.status == obj.status;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
