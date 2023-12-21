package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ANE_Status
 * <li> <b>Repository Id</b> IDL:itransport/ANE_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ANE_Status {
  ...
};
 * </pre>
 */
public final class ANE_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public java.lang.String Start_Dir;
  
  public short Tagging;
  
  public java.lang.String comments;

  public ANE_Status () {
    stat = "";
    Start_Dir = "";
    comments = "";
  }

  public ANE_Status (final java.lang.String stat, 
                     final java.lang.String Start_Dir, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Start_Dir = Start_Dir;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ANE_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Start_Dir=");
    _ret.append(Start_Dir != null?'\"' + Start_Dir + '\"':null);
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

    if (o instanceof itransport.ANE_Status) {
      final itransport.ANE_Status obj = (itransport.ANE_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Start_Dir == obj.Start_Dir ||
         (this.Start_Dir != null && obj.Start_Dir != null && this.Start_Dir.equals(obj.Start_Dir));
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
