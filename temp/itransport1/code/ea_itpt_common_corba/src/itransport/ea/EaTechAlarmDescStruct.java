package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaTechAlarmDescStruct
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaTechAlarmDescStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaTechAlarmDescStruct {
  ...
};
 * </pre>
 */
public final class EaTechAlarmDescStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_TYPE;
  
  public java.lang.String ALARM_CODE;
  
  public java.lang.String ALARM_DESC;

  public EaTechAlarmDescStruct () {
    EQT_TYPE = "";
    ALARM_CODE = "";
    ALARM_DESC = "";
  }

  public EaTechAlarmDescStruct (final java.lang.String EQT_TYPE, 
                                final java.lang.String ALARM_CODE, 
                                final java.lang.String ALARM_DESC) {
    this.EQT_TYPE = EQT_TYPE;
    this.ALARM_CODE = ALARM_CODE;
    this.ALARM_DESC = ALARM_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.EaTechAlarmDescStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_TYPE=");
    _ret.append(EQT_TYPE != null?'\"' + EQT_TYPE + '\"':null);
    _ret.append(",\n");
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

    if (o instanceof itransport.ea.EaTechAlarmDescStruct) {
      final itransport.ea.EaTechAlarmDescStruct obj = (itransport.ea.EaTechAlarmDescStruct)o;
      boolean res = true;
      do {
        res = this.EQT_TYPE == obj.EQT_TYPE ||
         (this.EQT_TYPE != null && obj.EQT_TYPE != null && this.EQT_TYPE.equals(obj.EQT_TYPE));
        if (!res) break;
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
