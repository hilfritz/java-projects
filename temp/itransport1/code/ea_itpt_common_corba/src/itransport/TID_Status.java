package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TID_Status
 * <li> <b>Repository Id</b> IDL:itransport/TID_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TID_Status {
  ...
};
 * </pre>
 */
public final class TID_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public java.lang.String Graphic_Code;
  
  public int Brightness;
  
  public int Flashing_Mode;
  
  public java.lang.String Type;
  
  public int Dsp;
  
  public int Ds1;
  
  public int Ds2;
  
  public java.lang.String Line1;
  
  public java.lang.String Line1a;
  
  public java.lang.String Line2;
  
  public java.lang.String Line2a;

  public TID_Status () {
    stat = "";
    Graphic_Code = "";
    Type = "";
    Line1 = "";
    Line1a = "";
    Line2 = "";
    Line2a = "";
  }

  public TID_Status (final java.lang.String stat, 
                     final java.lang.String Graphic_Code, 
                     final int Brightness, 
                     final int Flashing_Mode, 
                     final java.lang.String Type, 
                     final int Dsp, 
                     final int Ds1, 
                     final int Ds2, 
                     final java.lang.String Line1, 
                     final java.lang.String Line1a, 
                     final java.lang.String Line2, 
                     final java.lang.String Line2a) {
    this.stat = stat;
    this.Graphic_Code = Graphic_Code;
    this.Brightness = Brightness;
    this.Flashing_Mode = Flashing_Mode;
    this.Type = Type;
    this.Dsp = Dsp;
    this.Ds1 = Ds1;
    this.Ds2 = Ds2;
    this.Line1 = Line1;
    this.Line1a = Line1a;
    this.Line2 = Line2;
    this.Line2a = Line2a;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TID_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Graphic_Code=");
    _ret.append(Graphic_Code != null?'\"' + Graphic_Code + '\"':null);
    _ret.append(",\n");
    _ret.append("int Brightness=");
    _ret.append(Brightness);
    _ret.append(",\n");
    _ret.append("int Flashing_Mode=");
    _ret.append(Flashing_Mode);
    _ret.append(",\n");
    _ret.append("java.lang.String Type=");
    _ret.append(Type != null?'\"' + Type + '\"':null);
    _ret.append(",\n");
    _ret.append("int Dsp=");
    _ret.append(Dsp);
    _ret.append(",\n");
    _ret.append("int Ds1=");
    _ret.append(Ds1);
    _ret.append(",\n");
    _ret.append("int Ds2=");
    _ret.append(Ds2);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1=");
    _ret.append(Line1 != null?'\"' + Line1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1a=");
    _ret.append(Line1a != null?'\"' + Line1a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line2=");
    _ret.append(Line2 != null?'\"' + Line2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line2a=");
    _ret.append(Line2a != null?'\"' + Line2a + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TID_Status) {
      final itransport.TID_Status obj = (itransport.TID_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Graphic_Code == obj.Graphic_Code ||
         (this.Graphic_Code != null && obj.Graphic_Code != null && this.Graphic_Code.equals(obj.Graphic_Code));
        if (!res) break;
        res = this.Brightness == obj.Brightness;
        if (!res) break;
        res = this.Flashing_Mode == obj.Flashing_Mode;
        if (!res) break;
        res = this.Type == obj.Type ||
         (this.Type != null && obj.Type != null && this.Type.equals(obj.Type));
        if (!res) break;
        res = this.Dsp == obj.Dsp;
        if (!res) break;
        res = this.Ds1 == obj.Ds1;
        if (!res) break;
        res = this.Ds2 == obj.Ds2;
        if (!res) break;
        res = this.Line1 == obj.Line1 ||
         (this.Line1 != null && obj.Line1 != null && this.Line1.equals(obj.Line1));
        if (!res) break;
        res = this.Line1a == obj.Line1a ||
         (this.Line1a != null && obj.Line1a != null && this.Line1a.equals(obj.Line1a));
        if (!res) break;
        res = this.Line2 == obj.Line2 ||
         (this.Line2 != null && obj.Line2 != null && this.Line2.equals(obj.Line2));
        if (!res) break;
        res = this.Line2a == obj.Line2a ||
         (this.Line2a != null && obj.Line2a != null && this.Line2a.equals(obj.Line2a));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
