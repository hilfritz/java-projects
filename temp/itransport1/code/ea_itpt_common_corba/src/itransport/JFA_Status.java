package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JFA_Status
 * <li> <b>Repository Id</b> IDL:itransport/JFA_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JFA_Status {
  ...
};
 * </pre>
 */
public final class JFA_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dst;
  
  public int Dso;
  
  public int Dsc;
  
  public int Dsb;
  
  public int Dsr;
  
  public int Eqt_On;
  
  public int Stn;
  
  public short Tagging;
  
  public java.lang.String comments;

  public JFA_Status () {
    stat = "";
    comments = "";
  }

  public JFA_Status (final java.lang.String stat, 
                     final int Dst, 
                     final int Dso, 
                     final int Dsc, 
                     final int Dsb, 
                     final int Dsr, 
                     final int Eqt_On, 
                     final int Stn, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dst = Dst;
    this.Dso = Dso;
    this.Dsc = Dsc;
    this.Dsb = Dsb;
    this.Dsr = Dsr;
    this.Eqt_On = Eqt_On;
    this.Stn = Stn;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.JFA_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dst=");
    _ret.append(Dst);
    _ret.append(",\n");
    _ret.append("int Dso=");
    _ret.append(Dso);
    _ret.append(",\n");
    _ret.append("int Dsc=");
    _ret.append(Dsc);
    _ret.append(",\n");
    _ret.append("int Dsb=");
    _ret.append(Dsb);
    _ret.append(",\n");
    _ret.append("int Dsr=");
    _ret.append(Dsr);
    _ret.append(",\n");
    _ret.append("int Eqt_On=");
    _ret.append(Eqt_On);
    _ret.append(",\n");
    _ret.append("int Stn=");
    _ret.append(Stn);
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

    if (o instanceof itransport.JFA_Status) {
      final itransport.JFA_Status obj = (itransport.JFA_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dst == obj.Dst;
        if (!res) break;
        res = this.Dso == obj.Dso;
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Dsb == obj.Dsb;
        if (!res) break;
        res = this.Dsr == obj.Dsr;
        if (!res) break;
        res = this.Eqt_On == obj.Eqt_On;
        if (!res) break;
        res = this.Stn == obj.Stn;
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
