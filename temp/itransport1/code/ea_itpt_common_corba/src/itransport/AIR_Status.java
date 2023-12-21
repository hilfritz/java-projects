package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::AIR_Status
 * <li> <b>Repository Id</b> IDL:itransport/AIR_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct AIR_Status {
  ...
};
 * </pre>
 */
public final class AIR_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsf;
  
  public int Dst;
  
  public int Eqt_On;
  
  public int Running;
  
  public short Tagging;
  
  public java.lang.String comments;

  public AIR_Status () {
    stat = "";
    comments = "";
  }

  public AIR_Status (final java.lang.String stat, 
                     final int Dsf, 
                     final int Dst, 
                     final int Eqt_On, 
                     final int Running, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsf = Dsf;
    this.Dst = Dst;
    this.Eqt_On = Eqt_On;
    this.Running = Running;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.AIR_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsf=");
    _ret.append(Dsf);
    _ret.append(",\n");
    _ret.append("int Dst=");
    _ret.append(Dst);
    _ret.append(",\n");
    _ret.append("int Eqt_On=");
    _ret.append(Eqt_On);
    _ret.append(",\n");
    _ret.append("int Running=");
    _ret.append(Running);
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

    if (o instanceof itransport.AIR_Status) {
      final itransport.AIR_Status obj = (itransport.AIR_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsf == obj.Dsf;
        if (!res) break;
        res = this.Dst == obj.Dst;
        if (!res) break;
        res = this.Eqt_On == obj.Eqt_On;
        if (!res) break;
        res = this.Running == obj.Running;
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
