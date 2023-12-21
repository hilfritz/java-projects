package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TLS_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/TLS_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TLS_Status_ST {
  ...
};
 * </pre>
 */
public final class TLS_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm;
  
  public short tagging;
  
  public java.lang.String override_mode;
  
  public java.lang.String switch_stage;
  
  public java.lang.String light_reading;
  
  public java.lang.String comments;

  public TLS_Status_ST () {
    alarm = "";
    override_mode = "";
    switch_stage = "";
    light_reading = "";
    comments = "";
  }

  public TLS_Status_ST (final java.lang.String alarm, 
                        final short tagging, 
                        final java.lang.String override_mode, 
                        final java.lang.String switch_stage, 
                        final java.lang.String light_reading, 
                        final java.lang.String comments) {
    this.alarm = alarm;
    this.tagging = tagging;
    this.override_mode = override_mode;
    this.switch_stage = switch_stage;
    this.light_reading = light_reading;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TLS_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm=");
    _ret.append(alarm != null?'\"' + alarm + '\"':null);
    _ret.append(",\n");
    _ret.append("short tagging=");
    _ret.append(tagging);
    _ret.append(",\n");
    _ret.append("java.lang.String override_mode=");
    _ret.append(override_mode != null?'\"' + override_mode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String switch_stage=");
    _ret.append(switch_stage != null?'\"' + switch_stage + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String light_reading=");
    _ret.append(light_reading != null?'\"' + light_reading + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String comments=");
    _ret.append(comments != null?'\"' + comments + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TLS_Status_ST) {
      final itransport.TLS_Status_ST obj = (itransport.TLS_Status_ST)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
        res = this.tagging == obj.tagging;
        if (!res) break;
        res = this.override_mode == obj.override_mode ||
         (this.override_mode != null && obj.override_mode != null && this.override_mode.equals(obj.override_mode));
        if (!res) break;
        res = this.switch_stage == obj.switch_stage ||
         (this.switch_stage != null && obj.switch_stage != null && this.switch_stage.equals(obj.switch_stage));
        if (!res) break;
        res = this.light_reading == obj.light_reading ||
         (this.light_reading != null && obj.light_reading != null && this.light_reading.equals(obj.light_reading));
        if (!res) break;
        res = this.comments == obj.comments ||
         (this.comments != null && obj.comments != null && this.comments.equals(obj.comments));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
