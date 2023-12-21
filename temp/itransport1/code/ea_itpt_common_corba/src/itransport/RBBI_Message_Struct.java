package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RBBI_Message_Struct
 * <li> <b>Repository Id</b> IDL:itransport/RBBI_Message_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RBBI_Message_Struct {
  ...
};
 * </pre>
 */
public final class RBBI_Message_Struct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String msg_id;
  
  public java.lang.String msg_title;
  
  public java.lang.String msg_text;
  
  public java.lang.String msg_zone;
  
  public java.lang.String msg_filename;

  public RBBI_Message_Struct () {
    msg_id = "";
    msg_title = "";
    msg_text = "";
    msg_zone = "";
    msg_filename = "";
  }

  public RBBI_Message_Struct (final java.lang.String msg_id, 
                              final java.lang.String msg_title, 
                              final java.lang.String msg_text, 
                              final java.lang.String msg_zone, 
                              final java.lang.String msg_filename) {
    this.msg_id = msg_id;
    this.msg_title = msg_title;
    this.msg_text = msg_text;
    this.msg_zone = msg_zone;
    this.msg_filename = msg_filename;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RBBI_Message_Struct {");
    _ret.append("\n");
    _ret.append("java.lang.String msg_id=");
    _ret.append(msg_id != null?'\"' + msg_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_title=");
    _ret.append(msg_title != null?'\"' + msg_title + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_text=");
    _ret.append(msg_text != null?'\"' + msg_text + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_zone=");
    _ret.append(msg_zone != null?'\"' + msg_zone + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String msg_filename=");
    _ret.append(msg_filename != null?'\"' + msg_filename + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RBBI_Message_Struct) {
      final itransport.RBBI_Message_Struct obj = (itransport.RBBI_Message_Struct)o;
      boolean res = true;
      do {
        res = this.msg_id == obj.msg_id ||
         (this.msg_id != null && obj.msg_id != null && this.msg_id.equals(obj.msg_id));
        if (!res) break;
        res = this.msg_title == obj.msg_title ||
         (this.msg_title != null && obj.msg_title != null && this.msg_title.equals(obj.msg_title));
        if (!res) break;
        res = this.msg_text == obj.msg_text ||
         (this.msg_text != null && obj.msg_text != null && this.msg_text.equals(obj.msg_text));
        if (!res) break;
        res = this.msg_zone == obj.msg_zone ||
         (this.msg_zone != null && obj.msg_zone != null && this.msg_zone.equals(obj.msg_zone));
        if (!res) break;
        res = this.msg_filename == obj.msg_filename ||
         (this.msg_filename != null && obj.msg_filename != null && this.msg_filename.equals(obj.msg_filename));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
