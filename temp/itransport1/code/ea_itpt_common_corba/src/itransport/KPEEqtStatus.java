package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_kpe_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::KPEEqtStatus
 * <li> <b>Repository Id</b> IDL:itransport/KPEEqtStatus:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct KPEEqtStatus {
  ...
};
 * </pre>
 */
public final class KPEEqtStatus implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String eqt_id;
  
  public long detectTime;

  public KPEEqtStatus () {
    eqt_id = "";
  }

  public KPEEqtStatus (final java.lang.String eqt_id, 
                       final long detectTime) {
    this.eqt_id = eqt_id;
    this.detectTime = detectTime;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.KPEEqtStatus {");
    _ret.append("\n");
    _ret.append("java.lang.String eqt_id=");
    _ret.append(eqt_id != null?'\"' + eqt_id + '\"':null);
    _ret.append(",\n");
    _ret.append("long detectTime=");
    _ret.append(detectTime);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.KPEEqtStatus) {
      final itransport.KPEEqtStatus obj = (itransport.KPEEqtStatus)o;
      boolean res = true;
      do {
        res = this.eqt_id == obj.eqt_id ||
         (this.eqt_id != null && obj.eqt_id != null && this.eqt_id.equals(obj.eqt_id));
        if (!res) break;
        res = this.detectTime == obj.detectTime;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
