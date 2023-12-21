package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LMO_Status
 * <li> <b>Repository Id</b> IDL:itransport/LMO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LMO_Status {
  ...
};
 * </pre>
 */
public final class LMO_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dst;
  
  public int Dsc;
  
  public int Dsb;
  
  public int Dsf;
  
  public int Cir_Brk;
  
  public int Key_Switch;
  
  public short Tagging;
  
  public java.lang.String comments;

  public LMO_Status () {
    stat = "";
    comments = "";
  }

  public LMO_Status (final java.lang.String stat, 
                     final int Dst, 
                     final int Dsc, 
                     final int Dsb, 
                     final int Dsf, 
                     final int Cir_Brk, 
                     final int Key_Switch, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dst = Dst;
    this.Dsc = Dsc;
    this.Dsb = Dsb;
    this.Dsf = Dsf;
    this.Cir_Brk = Cir_Brk;
    this.Key_Switch = Key_Switch;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LMO_Status {");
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
    _ret.append("int Dsb=");
    _ret.append(Dsb);
    _ret.append(",\n");
    _ret.append("int Dsf=");
    _ret.append(Dsf);
    _ret.append(",\n");
    _ret.append("int Cir_Brk=");
    _ret.append(Cir_Brk);
    _ret.append(",\n");
    _ret.append("int Key_Switch=");
    _ret.append(Key_Switch);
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

    if (o instanceof itransport.LMO_Status) {
      final itransport.LMO_Status obj = (itransport.LMO_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dst == obj.Dst;
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Dsb == obj.Dsb;
        if (!res) break;
        res = this.Dsf == obj.Dsf;
        if (!res) break;
        res = this.Cir_Brk == obj.Cir_Brk;
        if (!res) break;
        res = this.Key_Switch == obj.Key_Switch;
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
