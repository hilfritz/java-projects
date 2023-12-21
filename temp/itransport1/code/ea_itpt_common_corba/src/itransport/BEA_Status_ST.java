package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::BEA_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/BEA_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct BEA_Status_ST {
  ...
};
 * </pre>
 */
public final class BEA_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String state;
  
  public short tagging;
  
  public java.lang.String comments;

  public BEA_Status_ST () {
    state = "";
    comments = "";
  }

  public BEA_Status_ST (final java.lang.String state, 
                        final short tagging, 
                        final java.lang.String comments) {
    this.state = state;
    this.tagging = tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.BEA_Status_ST {");
    _ret.append("\n");
    _ret.append("java.lang.String state=");
    _ret.append(state != null?'\"' + state + '\"':null);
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

    if (o instanceof itransport.BEA_Status_ST) {
      final itransport.BEA_Status_ST obj = (itransport.BEA_Status_ST)o;
      boolean res = true;
      do {
        res = this.state == obj.state ||
         (this.state != null && obj.state != null && this.state.equals(obj.state));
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
