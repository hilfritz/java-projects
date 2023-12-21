package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TMS_Status
 * <li> <b>Repository Id</b> IDL:itransport/TMS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TMS_Status {
  ...
};
 * </pre>
 */
public final class TMS_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsp;
  
  public int Dss;
  
  public int Dsc;
  
  public int Eqt_On;
  
  public int Wlevel;
  
  public int Clevel;
  
  public int Running_Mode;
  
  public short Tagging;
  
  public java.lang.String comments;

  public TMS_Status () {
    stat = "";
    comments = "";
  }

  public TMS_Status (final java.lang.String stat, 
                     final int Dsp, 
                     final int Dss, 
                     final int Dsc, 
                     final int Eqt_On, 
                     final int Wlevel, 
                     final int Clevel, 
                     final int Running_Mode, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsp = Dsp;
    this.Dss = Dss;
    this.Dsc = Dsc;
    this.Eqt_On = Eqt_On;
    this.Wlevel = Wlevel;
    this.Clevel = Clevel;
    this.Running_Mode = Running_Mode;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TMS_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsp=");
    _ret.append(Dsp);
    _ret.append(",\n");
    _ret.append("int Dss=");
    _ret.append(Dss);
    _ret.append(",\n");
    _ret.append("int Dsc=");
    _ret.append(Dsc);
    _ret.append(",\n");
    _ret.append("int Eqt_On=");
    _ret.append(Eqt_On);
    _ret.append(",\n");
    _ret.append("int Wlevel=");
    _ret.append(Wlevel);
    _ret.append(",\n");
    _ret.append("int Clevel=");
    _ret.append(Clevel);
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

    if (o instanceof itransport.TMS_Status) {
      final itransport.TMS_Status obj = (itransport.TMS_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsp == obj.Dsp;
        if (!res) break;
        res = this.Dss == obj.Dss;
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Eqt_On == obj.Eqt_On;
        if (!res) break;
        res = this.Wlevel == obj.Wlevel;
        if (!res) break;
        res = this.Clevel == obj.Clevel;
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
