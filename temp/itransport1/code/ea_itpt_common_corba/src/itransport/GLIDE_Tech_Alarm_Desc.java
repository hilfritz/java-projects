package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GLIDE_Tech_Alarm_Desc
 * <li> <b>Repository Id</b> IDL:itransport/GLIDE_Tech_Alarm_Desc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GLIDE_Tech_Alarm_Desc {
  ...
};
 * </pre>
 */
public final class GLIDE_Tech_Alarm_Desc implements org.omg.CORBA.portable.IDLEntity {
  
  public int alarm_code;
  
  public java.lang.String alarm_memonic;
  
  public java.lang.String alarm_desc;

  public GLIDE_Tech_Alarm_Desc () {
    alarm_memonic = "";
    alarm_desc = "";
  }

  public GLIDE_Tech_Alarm_Desc (final int alarm_code, 
                                final java.lang.String alarm_memonic, 
                                final java.lang.String alarm_desc) {
    this.alarm_code = alarm_code;
    this.alarm_memonic = alarm_memonic;
    this.alarm_desc = alarm_desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GLIDE_Tech_Alarm_Desc {");
    _ret.append("\n");
    _ret.append("int alarm_code=");
    _ret.append(alarm_code);
    _ret.append(",\n");
    _ret.append("java.lang.String alarm_memonic=");
    _ret.append(alarm_memonic != null?'\"' + alarm_memonic + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String alarm_desc=");
    _ret.append(alarm_desc != null?'\"' + alarm_desc + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.GLIDE_Tech_Alarm_Desc) {
      final itransport.GLIDE_Tech_Alarm_Desc obj = (itransport.GLIDE_Tech_Alarm_Desc)o;
      boolean res = true;
      do {
        res = this.alarm_code == obj.alarm_code;
        if (!res) break;
        res = this.alarm_memonic == obj.alarm_memonic ||
         (this.alarm_memonic != null && obj.alarm_memonic != null && this.alarm_memonic.equals(obj.alarm_memonic));
        if (!res) break;
        res = this.alarm_desc == obj.alarm_desc ||
         (this.alarm_desc != null && obj.alarm_desc != null && this.alarm_desc.equals(obj.alarm_desc));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
