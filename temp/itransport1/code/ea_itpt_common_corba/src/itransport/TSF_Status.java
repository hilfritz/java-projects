package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSF_Status
 * <li> <b>Repository Id</b> IDL:itransport/TSF_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSF_Status {
  ...
};
 * </pre>
 */
public final class TSF_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dss;
  
  public int Vlevel;
  
  public short Tagging;
  
  public java.lang.String comments;

  public TSF_Status () {
    stat = "";
    comments = "";
  }

  public TSF_Status (final java.lang.String stat, 
                     final int Dss, 
                     final int Vlevel, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dss = Dss;
    this.Vlevel = Vlevel;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TSF_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dss=");
    _ret.append(Dss);
    _ret.append(",\n");
    _ret.append("int Vlevel=");
    _ret.append(Vlevel);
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

    if (o instanceof itransport.TSF_Status) {
      final itransport.TSF_Status obj = (itransport.TSF_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dss == obj.Dss;
        if (!res) break;
        res = this.Vlevel == obj.Vlevel;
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
