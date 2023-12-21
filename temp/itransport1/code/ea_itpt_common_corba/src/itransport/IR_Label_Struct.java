package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Label_Struct
 * <li> <b>Repository Id</b> IDL:itransport/IR_Label_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Label_Struct {
  ...
};
 * </pre>
 */
public final class IR_Label_Struct implements org.omg.CORBA.portable.IDLEntity {
  
  public short label_id;
  
  public short label_pos;
  
  public java.lang.String label_desc;

  public IR_Label_Struct () {
    label_desc = "";
  }

  public IR_Label_Struct (final short label_id, 
                          final short label_pos, 
                          final java.lang.String label_desc) {
    this.label_id = label_id;
    this.label_pos = label_pos;
    this.label_desc = label_desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Label_Struct {");
    _ret.append("\n");
    _ret.append("short label_id=");
    _ret.append(label_id);
    _ret.append(",\n");
    _ret.append("short label_pos=");
    _ret.append(label_pos);
    _ret.append(",\n");
    _ret.append("java.lang.String label_desc=");
    _ret.append(label_desc != null?'\"' + label_desc + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_Label_Struct) {
      final itransport.IR_Label_Struct obj = (itransport.IR_Label_Struct)o;
      boolean res = true;
      do {
        res = this.label_id == obj.label_id;
        if (!res) break;
        res = this.label_pos == obj.label_pos;
        if (!res) break;
        res = this.label_desc == obj.label_desc ||
         (this.label_desc != null && obj.label_desc != null && this.label_desc.equals(obj.label_desc));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
