package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::HVM_Status
 * <li> <b>Repository Id</b> IDL:itransport/HVM_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct HVM_Status {
  ...
};
 * </pre>
 */
public final class HVM_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsh;
  
  public int Dsv;
  
  public short Tagging;
  
  public java.lang.String comments;

  public HVM_Status () {
    stat = "";
    comments = "";
  }

  public HVM_Status (final java.lang.String stat, 
                     final int Dsh, 
                     final int Dsv, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsh = Dsh;
    this.Dsv = Dsv;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.HVM_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsh=");
    _ret.append(Dsh);
    _ret.append(",\n");
    _ret.append("int Dsv=");
    _ret.append(Dsv);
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

    if (o instanceof itransport.HVM_Status) {
      final itransport.HVM_Status obj = (itransport.HVM_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsh == obj.Dsh;
        if (!res) break;
        res = this.Dsv == obj.Dsv;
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
