package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class GlideTechAlarmDescStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short ALARM_CODE;
  
  public java.lang.String ALARM_MNEMONIC;
  
  public java.lang.String ALARM_DESC;

  public GlideTechAlarmDescStruct () {
    ALARM_MNEMONIC = "";
    ALARM_DESC = "";
  }

  public GlideTechAlarmDescStruct (final short ALARM_CODE, 
                                   final java.lang.String ALARM_MNEMONIC, 
                                   final java.lang.String ALARM_DESC) {
    this.ALARM_CODE = ALARM_CODE;
    this.ALARM_MNEMONIC = ALARM_MNEMONIC;
    this.ALARM_DESC = ALARM_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GlideTechAlarmDescStruct {");
    _ret.append("\n");
    _ret.append("short ALARM_CODE=");
    _ret.append(ALARM_CODE);
    _ret.append(",\n");
    _ret.append("java.lang.String ALARM_MNEMONIC=");
    _ret.append(ALARM_MNEMONIC != null?'\"' + ALARM_MNEMONIC + '\"':null);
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

    if (o instanceof itransport.GlideTechAlarmDescStruct) {
      final itransport.GlideTechAlarmDescStruct obj = (itransport.GlideTechAlarmDescStruct)o;
      boolean res = true;
      do {
        res = this.ALARM_CODE == obj.ALARM_CODE;
        if (!res) break;
        res = this.ALARM_MNEMONIC == obj.ALARM_MNEMONIC ||
         (this.ALARM_MNEMONIC != null && obj.ALARM_MNEMONIC != null && this.ALARM_MNEMONIC.equals(obj.ALARM_MNEMONIC));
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
