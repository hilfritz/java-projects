package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TSD_Status
 * <li> <b>Repository Id</b> IDL:itransport/TSD_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TSD_Status {
  ...
};
 * </pre>
 */
public final class TSD_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public int Flashing_Mode;
  
  public int Brightness;
  
  public java.lang.String Type;
  
  public int Dsp;
  
  public java.lang.String Graphic_Code;

  public TSD_Status () {
    stat = "";
    Type = "";
    Graphic_Code = "";
  }

  public TSD_Status (final java.lang.String stat, 
                     final int Flashing_Mode, 
                     final int Brightness, 
                     final java.lang.String Type, 
                     final int Dsp, 
                     final java.lang.String Graphic_Code) {
    this.stat = stat;
    this.Flashing_Mode = Flashing_Mode;
    this.Brightness = Brightness;
    this.Type = Type;
    this.Dsp = Dsp;
    this.Graphic_Code = Graphic_Code;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TSD_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("int Flashing_Mode=");
    _ret.append(Flashing_Mode);
    _ret.append(",\n");
    _ret.append("int Brightness=");
    _ret.append(Brightness);
    _ret.append(",\n");
    _ret.append("java.lang.String Type=");
    _ret.append(Type != null?'\"' + Type + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsp=");
    _ret.append(Dsp);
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

    if (o instanceof itransport.TSD_Status) {
      final itransport.TSD_Status obj = (itransport.TSD_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Flashing_Mode == obj.Flashing_Mode;
        if (!res) break;
        res = this.Brightness == obj.Brightness;
        if (!res) break;
        res = this.Type == obj.Type ||
         (this.Type != null && obj.Type != null && this.Type.equals(obj.Type));
        if (!res) break;
        res = this.Dsp == obj.Dsp;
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
