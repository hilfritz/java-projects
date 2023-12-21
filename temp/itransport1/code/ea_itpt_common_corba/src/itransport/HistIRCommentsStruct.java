package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HistIRCommentsStruct
 * <li> <b>Repository Id</b> IDL:itransport/HistIRCommentsStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HistIRCommentsStruct {
  ...
};
 * </pre>
 */
public final class HistIRCommentsStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int ir_id;
  
  public java.lang.String comments;

  public HistIRCommentsStruct () {
    comments = "";
  }

  public HistIRCommentsStruct (final int ir_id, 
                               final java.lang.String comments) {
    this.ir_id = ir_id;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HistIRCommentsStruct {");
    _ret.append("\n");
    _ret.append("int ir_id=");
    _ret.append(ir_id);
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

    if (o instanceof itransport.HistIRCommentsStruct) {
      final itransport.HistIRCommentsStruct obj = (itransport.HistIRCommentsStruct)o;
      boolean res = true;
      do {
        res = this.ir_id == obj.ir_id;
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
