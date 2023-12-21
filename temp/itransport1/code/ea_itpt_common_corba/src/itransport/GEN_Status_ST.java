package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GEN_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/GEN_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GEN_Status_ST {
  ...
};
 * </pre>
 */
public final class GEN_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm;
  
  public java.lang.String state;
  
  public java.lang.String cont_hr;
  
  public java.lang.String maint_hr;
  
  public short tagging;
  
  public java.lang.String comments;

  public GEN_Status_ST () {
    alarm = "";
    state = "";
    cont_hr = "";
    maint_hr = "";
    comments = "";
  }

  public GEN_Status_ST (final java.lang.String alarm, 
                        final java.lang.String state, 
                        final java.lang.String cont_hr, 
                        final java.lang.String maint_hr, 
                        final short tagging, 
                        final java.lang.String comments) {
    this.alarm = alarm;
    this.state = state;
    this.cont_hr = cont_hr;
    this.maint_hr = maint_hr;
    this.tagging = tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GEN_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm=");
    _ret.append(alarm != null?'\"' + alarm + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String state=");
    _ret.append(state != null?'\"' + state + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cont_hr=");
    _ret.append(cont_hr != null?'\"' + cont_hr + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String maint_hr=");
    _ret.append(maint_hr != null?'\"' + maint_hr + '\"':null);
    _ret.append(",\n");
    _ret.append("short tagging=");
    _ret.append(tagging);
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

    if (o instanceof itransport.GEN_Status_ST) {
      final itransport.GEN_Status_ST obj = (itransport.GEN_Status_ST)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
        res = this.state == obj.state ||
         (this.state != null && obj.state != null && this.state.equals(obj.state));
        if (!res) break;
        res = this.cont_hr == obj.cont_hr ||
         (this.cont_hr != null && obj.cont_hr != null && this.cont_hr.equals(obj.cont_hr));
        if (!res) break;
        res = this.maint_hr == obj.maint_hr ||
         (this.maint_hr != null && obj.maint_hr != null && this.maint_hr.equals(obj.maint_hr));
        if (!res) break;
        res = this.tagging == obj.tagging;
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
