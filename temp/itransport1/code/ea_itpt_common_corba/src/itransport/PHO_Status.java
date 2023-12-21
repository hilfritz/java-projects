package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PHO_Status
 * <li> <b>Repository Id</b> IDL:itransport/PHO_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PHO_Status {
  ...
};
 * </pre>
 */
public final class PHO_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Dsg;
  
  public int Dsl;
  
  public java.lang.String WW_Indicator;
  
  public java.lang.String Lighting_Status;
  
  public short Tagging;
  
  public java.lang.String comments;

  public PHO_Status () {
    stat = "";
    WW_Indicator = "";
    Lighting_Status = "";
    comments = "";
  }

  public PHO_Status (final java.lang.String stat, 
                     final int Dsg, 
                     final int Dsl, 
                     final java.lang.String WW_Indicator, 
                     final java.lang.String Lighting_Status, 
                     final short Tagging, 
                     final java.lang.String comments) {
    this.stat = stat;
    this.Dsg = Dsg;
    this.Dsl = Dsl;
    this.WW_Indicator = WW_Indicator;
    this.Lighting_Status = Lighting_Status;
    this.Tagging = Tagging;
    this.comments = comments;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PHO_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsg=");
    _ret.append(Dsg);
    _ret.append(",\n");
    _ret.append("int Dsl=");
    _ret.append(Dsl);
    _ret.append(",\n");
    _ret.append("java.lang.String WW_Indicator=");
    _ret.append(WW_Indicator != null?'\"' + WW_Indicator + '\"':null);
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

    if (o instanceof itransport.PHO_Status) {
      final itransport.PHO_Status obj = (itransport.PHO_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Dsg == obj.Dsg;
        if (!res) break;
        res = this.Dsl == obj.Dsl;
        if (!res) break;
        res = this.WW_Indicator == obj.WW_Indicator ||
         (this.WW_Indicator != null && obj.WW_Indicator != null && this.WW_Indicator.equals(obj.WW_Indicator));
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
