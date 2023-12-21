package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UPS_Status
 * <li> <b>Repository Id</b> IDL:itransport/UPS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UPS_Status {
  ...
};
 * </pre>
 */
public final class UPS_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dst;
  
  public int Dsc;
  
  public int Dss;
  
  public int Ups_Op;
  
  public int Ups_Main_Op;
  
  public short Tagging;
  
  public java.lang.String comments;

  public UPS_Status () {
    stat = "";
    comments = "";
  }

  public UPS_Status (final java.lang.String stat, 
                     final int Dst, 
                     final int Dsc, 
                     final int Dss, 
                     final int Ups_Op, 
                     final int Ups_Main_Op, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dst = Dst;
    this.Dsc = Dsc;
    this.Dss = Dss;
    this.Ups_Op = Ups_Op;
    this.Ups_Main_Op = Ups_Main_Op;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UPS_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dst=");
    _ret.append(Dst);
    _ret.append(",\n");
    _ret.append("int Dsc=");
    _ret.append(Dsc);
    _ret.append(",\n");
    _ret.append("int Dss=");
    _ret.append(Dss);
    _ret.append(",\n");
    _ret.append("int Ups_Op=");
    _ret.append(Ups_Op);
    _ret.append(",\n");
    _ret.append("int Ups_Main_Op=");
    _ret.append(Ups_Main_Op);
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

    if (o instanceof itransport.UPS_Status) {
      final itransport.UPS_Status obj = (itransport.UPS_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dst == obj.Dst;
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Dss == obj.Dss;
        if (!res) break;
        res = this.Ups_Op == obj.Ups_Op;
        if (!res) break;
        res = this.Ups_Main_Op == obj.Ups_Main_Op;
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
