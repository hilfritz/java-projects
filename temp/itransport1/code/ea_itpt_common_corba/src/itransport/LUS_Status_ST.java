package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LUS_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/LUS_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LUS_Status_ST {
  ...
};
 * </pre>
 */
public final class LUS_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm;
  
  public java.lang.String no_lane;
  
  public java.lang.String dim_level;
  
  public java.lang.String dim_mode;
  
  public java.lang.String disp_status;
  
  public short tagging;
  
  public java.lang.String comments;

  public LUS_Status_ST () {
    alarm = "";
    no_lane = "";
    dim_level = "";
    dim_mode = "";
    disp_status = "";
    comments = "";
  }

  public LUS_Status_ST (final java.lang.String alarm, 
                        final java.lang.String no_lane, 
                        final java.lang.String dim_level, 
                        final java.lang.String dim_mode, 
                        final java.lang.String disp_status, 
                        final short tagging, 
                        final java.lang.String comments) {
    this.alarm = alarm;
    this.no_lane = no_lane;
    this.dim_level = dim_level;
    this.dim_mode = dim_mode;
    this.disp_status = disp_status;
    this.tagging = tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LUS_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm=");
    _ret.append(alarm != null?'\"' + alarm + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String no_lane=");
    _ret.append(no_lane != null?'\"' + no_lane + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dim_level=");
    _ret.append(dim_level != null?'\"' + dim_level + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dim_mode=");
    _ret.append(dim_mode != null?'\"' + dim_mode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String disp_status=");
    _ret.append(disp_status != null?'\"' + disp_status + '\"':null);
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

    if (o instanceof itransport.LUS_Status_ST) {
      final itransport.LUS_Status_ST obj = (itransport.LUS_Status_ST)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
        res = this.no_lane == obj.no_lane ||
         (this.no_lane != null && obj.no_lane != null && this.no_lane.equals(obj.no_lane));
        if (!res) break;
        res = this.dim_level == obj.dim_level ||
         (this.dim_level != null && obj.dim_level != null && this.dim_level.equals(obj.dim_level));
        if (!res) break;
        res = this.dim_mode == obj.dim_mode ||
         (this.dim_mode != null && obj.dim_mode != null && this.dim_mode.equals(obj.dim_mode));
        if (!res) break;
        res = this.disp_status == obj.disp_status ||
         (this.disp_status != null && obj.disp_status != null && this.disp_status.equals(obj.disp_status));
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
