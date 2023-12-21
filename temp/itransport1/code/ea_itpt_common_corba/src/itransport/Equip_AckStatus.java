package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Equip_AckStatus
 * <li> <b>Repository Id</b> IDL:itransport/Equip_AckStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Equip_AckStatus {
  ...
};
 * </pre>
 */
public final class Equip_AckStatus implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String ctrlType;
  
  public java.lang.String ctrlValue;
  
  public java.lang.String iw_id;
  
  public long ackTime;
  
  public int ackStatus;

  public Equip_AckStatus () {
    ctrlType = "";
    ctrlValue = "";
    iw_id = "";
  }

  public Equip_AckStatus (final java.lang.String ctrlType, 
                          final java.lang.String ctrlValue, 
                          final java.lang.String iw_id, 
                          final long ackTime, 
                          final int ackStatus) {
    this.ctrlType = ctrlType;
    this.ctrlValue = ctrlValue;
    this.iw_id = iw_id;
    this.ackTime = ackTime;
    this.ackStatus = ackStatus;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Equip_AckStatus {");
    _ret.append("\n");
    _ret.append("java.lang.String ctrlType=");
    _ret.append(ctrlType != null?'\"' + ctrlType + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ctrlValue=");
    _ret.append(ctrlValue != null?'\"' + ctrlValue + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String iw_id=");
    _ret.append(iw_id != null?'\"' + iw_id + '\"':null);
    _ret.append(",\n");
    _ret.append("long ackTime=");
    _ret.append(ackTime);
    _ret.append(",\n");
    _ret.append("int ackStatus=");
    _ret.append(ackStatus);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Equip_AckStatus) {
      final itransport.Equip_AckStatus obj = (itransport.Equip_AckStatus)o;
      boolean res = true;
      do {
        res = this.ctrlType == obj.ctrlType ||
         (this.ctrlType != null && obj.ctrlType != null && this.ctrlType.equals(obj.ctrlType));
        if (!res) break;
        res = this.ctrlValue == obj.ctrlValue ||
         (this.ctrlValue != null && obj.ctrlValue != null && this.ctrlValue.equals(obj.ctrlValue));
        if (!res) break;
        res = this.iw_id == obj.iw_id ||
         (this.iw_id != null && obj.iw_id != null && this.iw_id.equals(obj.iw_id));
        if (!res) break;
        res = this.ackTime == obj.ackTime;
        if (!res) break;
        res = this.ackStatus == obj.ackStatus;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
