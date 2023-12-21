package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TechAlarmDesc
 * <li> <b>Repository Id</b> IDL:itransport/TechAlarmDesc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TechAlarmDesc {
  ...
};
 * </pre>
 */
public final class TechAlarmDesc implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String ALARM_CODE;
  
  public java.lang.String ALARM_DESC;

  public TechAlarmDesc () {
    ALARM_CODE = "";
    ALARM_DESC = "";
  }

  public TechAlarmDesc (final java.lang.String ALARM_CODE, 
                        final java.lang.String ALARM_DESC) {
    this.ALARM_CODE = ALARM_CODE;
    this.ALARM_DESC = ALARM_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TechAlarmDesc {");
    _ret.append("\n");
    _ret.append("java.lang.String ALARM_CODE=");
    _ret.append(ALARM_CODE != null?'\"' + ALARM_CODE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ALARM_DESC=");
    _ret.append(ALARM_DESC != null?'\"' + ALARM_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TechAlarmDesc) {
      final itransport.TechAlarmDesc obj = (itransport.TechAlarmDesc)o;
      boolean res = true;
      do {
        res = this.ALARM_CODE == obj.ALARM_CODE ||
         (this.ALARM_CODE != null && obj.ALARM_CODE != null && this.ALARM_CODE.equals(obj.ALARM_CODE));
        if (!res) break;
        res = this.ALARM_DESC == obj.ALARM_DESC ||
         (this.ALARM_DESC != null && obj.ALARM_DESC != null && this.ALARM_DESC.equals(obj.ALARM_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
