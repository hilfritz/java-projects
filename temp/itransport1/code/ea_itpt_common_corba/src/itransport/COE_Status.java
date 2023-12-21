package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::COE_Status
 * <li> <b>Repository Id</b> IDL:itransport/COE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct COE_Status {
  ...
};
 * </pre>
 */
public final class COE_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsm;
  
  public short Tagging;
  
  public java.lang.String comments;

  public COE_Status () {
    stat = "";
    comments = "";
  }

  public COE_Status (final java.lang.String stat, 
                     final int Dsm, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsm = Dsm;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.COE_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsm=");
    _ret.append(Dsm);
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

    if (o instanceof itransport.COE_Status) {
      final itransport.COE_Status obj = (itransport.COE_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsm == obj.Dsm;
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
