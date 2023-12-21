package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GEN_Status
 * <li> <b>Repository Id</b> IDL:itransport/GEN_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GEN_Status {
  ...
};
 * </pre>
 */
public final class GEN_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dst;
  
  public int Dsu;
  
  public int Dsg;
  
  public int Dsc;
  
  public int Cir_Brk;
  
  public int Gen_Mode;
  
  public int Gen_Running;
  
  public short Tagging;
  
  public java.lang.String comments;

  public GEN_Status () {
    stat = "";
    comments = "";
  }

  public GEN_Status (final java.lang.String stat, 
                     final int Dst, 
                     final int Dsu, 
                     final int Dsg, 
                     final int Dsc, 
                     final int Cir_Brk, 
                     final int Gen_Mode, 
                     final int Gen_Running, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dst = Dst;
    this.Dsu = Dsu;
    this.Dsg = Dsg;
    this.Dsc = Dsc;
    this.Cir_Brk = Cir_Brk;
    this.Gen_Mode = Gen_Mode;
    this.Gen_Running = Gen_Running;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GEN_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dst=");
    _ret.append(Dst);
    _ret.append(",\n");
    _ret.append("int Dsu=");
    _ret.append(Dsu);
    _ret.append(",\n");
    _ret.append("int Dsg=");
    _ret.append(Dsg);
    _ret.append(",\n");
    _ret.append("int Dsc=");
    _ret.append(Dsc);
    _ret.append(",\n");
    _ret.append("int Cir_Brk=");
    _ret.append(Cir_Brk);
    _ret.append(",\n");
    _ret.append("int Gen_Mode=");
    _ret.append(Gen_Mode);
    _ret.append(",\n");
    _ret.append("int Gen_Running=");
    _ret.append(Gen_Running);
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

    if (o instanceof itransport.GEN_Status) {
      final itransport.GEN_Status obj = (itransport.GEN_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dst == obj.Dst;
        if (!res) break;
        res = this.Dsu == obj.Dsu;
        if (!res) break;
        res = this.Dsg == obj.Dsg;
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Cir_Brk == obj.Cir_Brk;
        if (!res) break;
        res = this.Gen_Mode == obj.Gen_Mode;
        if (!res) break;
        res = this.Gen_Running == obj.Gen_Running;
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
