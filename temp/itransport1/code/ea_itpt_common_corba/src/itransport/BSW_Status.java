package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::BSW_Status
 * <li> <b>Repository Id</b> IDL:itransport/BSW_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct BSW_Status {
  ...
};
 * </pre>
 */
public final class BSW_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsc;
  
  public int Dsp;
  
  public java.lang.String Lighting_Status;
  
  public short Tagging;
  
  public java.lang.String comments;

  public BSW_Status () {
    stat = "";
    Lighting_Status = "";
    comments = "";
  }

  public BSW_Status (final java.lang.String stat, 
                     final int Dsc, 
                     final int Dsp, 
                     final java.lang.String Lighting_Status, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsc = Dsc;
    this.Dsp = Dsp;
    this.Lighting_Status = Lighting_Status;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.BSW_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsc=");
    _ret.append(Dsc);
    _ret.append(",\n");
    _ret.append("int Dsp=");
    _ret.append(Dsp);
    _ret.append(",\n");
    _ret.append("java.lang.String Lighting_Status=");
    _ret.append(Lighting_Status != null?'\"' + Lighting_Status + '\"':null);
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

    if (o instanceof itransport.BSW_Status) {
      final itransport.BSW_Status obj = (itransport.BSW_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsc == obj.Dsc;
        if (!res) break;
        res = this.Dsp == obj.Dsp;
        if (!res) break;
        res = this.Lighting_Status == obj.Lighting_Status ||
         (this.Lighting_Status != null && obj.Lighting_Status != null && this.Lighting_Status.equals(obj.Lighting_Status));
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
