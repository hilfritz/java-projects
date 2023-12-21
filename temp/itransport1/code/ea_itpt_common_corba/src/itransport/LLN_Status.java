package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LLN_Status
 * <li> <b>Repository Id</b> IDL:itransport/LLN_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LLN_Status {
  ...
};
 * </pre>
 */
public final class LLN_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dim_Enable;
  
  public short Tagging;
  
  public java.lang.String comments;

  public LLN_Status () {
    stat = "";
    comments = "";
  }

  public LLN_Status (final java.lang.String stat, 
                     final int Dim_Enable, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dim_Enable = Dim_Enable;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LLN_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dim_Enable=");
    _ret.append(Dim_Enable);
    _ret.append(",\n");
    _ret.append("short Tagging=");
    _ret.append(Tagging);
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

    if (o instanceof itransport.LLN_Status) {
      final itransport.LLN_Status obj = (itransport.LLN_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dim_Enable == obj.Dim_Enable;
        if (!res) break;
        res = this.Tagging == obj.Tagging;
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
