package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::DWS_Status
 * <li> <b>Repository Id</b> IDL:itransport/DWS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct DWS_Status {
  ...
};
 * </pre>
 */
public final class DWS_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Wlevel;
  
  public int Running_Mode;
  
  public short Tagging;
  
  public java.lang.String comments;

  public DWS_Status () {
    stat = "";
    comments = "";
  }

  public DWS_Status (final java.lang.String stat, 
                     final int Wlevel, 
                     final int Running_Mode, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Wlevel = Wlevel;
    this.Running_Mode = Running_Mode;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.DWS_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Wlevel=");
    _ret.append(Wlevel);
    _ret.append(",\n");
    _ret.append("int Running_Mode=");
    _ret.append(Running_Mode);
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

    if (o instanceof itransport.DWS_Status) {
      final itransport.DWS_Status obj = (itransport.DWS_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Wlevel == obj.Wlevel;
        if (!res) break;
        res = this.Running_Mode == obj.Running_Mode;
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
