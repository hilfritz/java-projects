package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EPO_Status
 * <li> <b>Repository Id</b> IDL:itransport/EPO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EPO_Status {
  ...
};
 * </pre>
 */
public final class EPO_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsc;
  
  public int Dsb;
  
  public int Cir_Brk;
  
  public short Tagging;
  
  public java.lang.String comments;

  public EPO_Status () {
    stat = "";
    comments = "";
  }

  public EPO_Status (final java.lang.String stat, 
                     final int Dsc, 
                     final int Dsb, 
                     final int Cir_Brk, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsc = Dsc;
    this.Dsb = Dsb;
    this.Cir_Brk = Cir_Brk;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EPO_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsc=");
    _ret.append(Dsc);
    _ret.append(",\n");
    _ret.append("int Dsb=");
    _ret.append(Dsb);
    _ret.append(",\n");
    _ret.append("int Cir_Brk=");
    _ret.append(Cir_Brk);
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

    if (o instanceof itransport.EPO_Status) {
      final itransport.EPO_Status obj = (itransport.EPO_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Dsb == obj.Dsb;
        if (!res) break;
        res = this.Cir_Brk == obj.Cir_Brk;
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
