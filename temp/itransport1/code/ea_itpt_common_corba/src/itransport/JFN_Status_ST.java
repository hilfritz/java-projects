package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JFN_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/JFN_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JFN_Status_ST {
  ...
};
 * </pre>
 */
public final class JFN_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm;
  
  public java.lang.String dir_status;
  
  public java.lang.String local_mode;
  
  public java.lang.String maint_mode;
  
  public java.lang.String cont_hr;
  
  public java.lang.String freq_start;
  
  public java.lang.String maint_hr;
  
  public short tagging;
  
  public java.lang.String comments;

  public JFN_Status_ST () {
    alarm = "";
    dir_status = "";
    local_mode = "";
    maint_mode = "";
    cont_hr = "";
    freq_start = "";
    maint_hr = "";
    comments = "";
  }

  public JFN_Status_ST (final java.lang.String alarm, 
                        final java.lang.String dir_status, 
                        final java.lang.String local_mode, 
                        final java.lang.String maint_mode, 
                        final java.lang.String cont_hr, 
                        final java.lang.String freq_start, 
                        final java.lang.String maint_hr, 
                        final short tagging, 
                        final java.lang.String comments) {
    this.alarm = alarm;
    this.dir_status = dir_status;
    this.local_mode = local_mode;
    this.maint_mode = maint_mode;
    this.cont_hr = cont_hr;
    this.freq_start = freq_start;
    this.maint_hr = maint_hr;
    this.tagging = tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.JFN_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm=");
    _ret.append(alarm != null?'\"' + alarm + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dir_status=");
    _ret.append(dir_status != null?'\"' + dir_status + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String local_mode=");
    _ret.append(local_mode != null?'\"' + local_mode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String maint_mode=");
    _ret.append(maint_mode != null?'\"' + maint_mode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String cont_hr=");
    _ret.append(cont_hr != null?'\"' + cont_hr + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String freq_start=");
    _ret.append(freq_start != null?'\"' + freq_start + '\"':null);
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

    if (o instanceof itransport.JFN_Status_ST) {
      final itransport.JFN_Status_ST obj = (itransport.JFN_Status_ST)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
        res = this.dir_status == obj.dir_status ||
         (this.dir_status != null && obj.dir_status != null && this.dir_status.equals(obj.dir_status));
        if (!res) break;
        res = this.local_mode == obj.local_mode ||
         (this.local_mode != null && obj.local_mode != null && this.local_mode.equals(obj.local_mode));
        if (!res) break;
        res = this.maint_mode == obj.maint_mode ||
         (this.maint_mode != null && obj.maint_mode != null && this.maint_mode.equals(obj.maint_mode));
        if (!res) break;
        res = this.cont_hr == obj.cont_hr ||
         (this.cont_hr != null && obj.cont_hr != null && this.cont_hr.equals(obj.cont_hr));
        if (!res) break;
        res = this.freq_start == obj.freq_start ||
         (this.freq_start != null && obj.freq_start != null && this.freq_start.equals(obj.freq_start));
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
