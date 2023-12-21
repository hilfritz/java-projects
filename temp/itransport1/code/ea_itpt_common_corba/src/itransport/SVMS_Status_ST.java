package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SVMS_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/SVMS_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SVMS_Status_ST {
  ...
};
 * </pre>
 */
public final class SVMS_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm;
  
  public java.lang.String type;
  
  public java.lang.String flash_mode;
  
  public java.lang.String dim_level;
  
  public java.lang.String dim_mode;
  
  public java.lang.String page_flag;
  
  public java.lang.String page_msg;
  
  public short tagging;
  
  public java.lang.String comments;

  public SVMS_Status_ST () {
    alarm = "";
    type = "";
    flash_mode = "";
    dim_level = "";
    dim_mode = "";
    page_flag = "";
    page_msg = "";
    comments = "";
  }

  public SVMS_Status_ST (final java.lang.String alarm, 
                         final java.lang.String type, 
                         final java.lang.String flash_mode, 
                         final java.lang.String dim_level, 
                         final java.lang.String dim_mode, 
                         final java.lang.String page_flag, 
                         final java.lang.String page_msg, 
                         final short tagging, 
                         final java.lang.String comments) {
    this.alarm = alarm;
    this.type = type;
    this.flash_mode = flash_mode;
    this.dim_level = dim_level;
    this.dim_mode = dim_mode;
    this.page_flag = page_flag;
    this.page_msg = page_msg;
    this.tagging = tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SVMS_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm=");
    _ret.append(alarm != null?'\"' + alarm + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String type=");
    _ret.append(type != null?'\"' + type + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String flash_mode=");
    _ret.append(flash_mode != null?'\"' + flash_mode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dim_level=");
    _ret.append(dim_level != null?'\"' + dim_level + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String dim_mode=");
    _ret.append(dim_mode != null?'\"' + dim_mode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String page_flag=");
    _ret.append(page_flag != null?'\"' + page_flag + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String page_msg=");
    _ret.append(page_msg != null?'\"' + page_msg + '\"':null);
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

    if (o instanceof itransport.SVMS_Status_ST) {
      final itransport.SVMS_Status_ST obj = (itransport.SVMS_Status_ST)o;
      boolean res = true;
      do {
        res = this.alarm == obj.alarm ||
         (this.alarm != null && obj.alarm != null && this.alarm.equals(obj.alarm));
        if (!res) break;
        res = this.type == obj.type ||
         (this.type != null && obj.type != null && this.type.equals(obj.type));
        if (!res) break;
        res = this.flash_mode == obj.flash_mode ||
         (this.flash_mode != null && obj.flash_mode != null && this.flash_mode.equals(obj.flash_mode));
        if (!res) break;
        res = this.dim_level == obj.dim_level ||
         (this.dim_level != null && obj.dim_level != null && this.dim_level.equals(obj.dim_level));
        if (!res) break;
        res = this.dim_mode == obj.dim_mode ||
         (this.dim_mode != null && obj.dim_mode != null && this.dim_mode.equals(obj.dim_mode));
        if (!res) break;
        res = this.page_flag == obj.page_flag ||
         (this.page_flag != null && obj.page_flag != null && this.page_flag.equals(obj.page_flag));
        if (!res) break;
        res = this.page_msg == obj.page_msg ||
         (this.page_msg != null && obj.page_msg != null && this.page_msg.equals(obj.page_msg));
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
