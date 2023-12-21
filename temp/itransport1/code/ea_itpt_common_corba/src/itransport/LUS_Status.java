package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LUS_Status
 * <li> <b>Repository Id</b> IDL:itransport/LUS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LUS_Status {
  ...
};
 * </pre>
 */
public final class LUS_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public java.lang.String Graphic_Code;

  public LUS_Status () {
    stat = "";
    Graphic_Code = "";
  }

  public LUS_Status (final java.lang.String stat, 
                     final java.lang.String Graphic_Code) {
    this.stat = stat;
    this.Graphic_Code = Graphic_Code;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LUS_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Graphic_Code=");
    _ret.append(Graphic_Code != null?'\"' + Graphic_Code + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LUS_Status) {
      final itransport.LUS_Status obj = (itransport.LUS_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Graphic_Code == obj.Graphic_Code ||
         (this.Graphic_Code != null && obj.Graphic_Code != null && this.Graphic_Code.equals(obj.Graphic_Code));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
