package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTD_Status
 * <li> <b>Repository Id</b> IDL:itransport/TTD_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTD_Status {
  ...
};
 * </pre>
 */
public final class TTD_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public java.lang.String Type;
  
  public int Flashing_Mode;
  
  public int Brightness;
  
  public int Dsp;
  
  public int Ds1;
  
  public int Ds2;
  
  public int Ds3;
  
  public int Ds4;
  
  public java.lang.String Line1;
  
  public java.lang.String Line1a;
  
  public java.lang.String Line1b;
  
  public java.lang.String Dest1;
  
  public java.lang.String Dest1a;
  
  public java.lang.String Dest2;
  
  public java.lang.String Dest2a;
  
  public java.lang.String Dest3;
  
  public java.lang.String Dest3a;
  
  public java.lang.String Time1;
  
  public java.lang.String Time1a;
  
  public java.lang.String Time2;
  
  public java.lang.String Time2a;
  
  public java.lang.String Time3;
  
  public java.lang.String Time3a;

  public TTD_Status () {
    stat = "";
    Type = "";
    Line1 = "";
    Line1a = "";
    Line1b = "";
    Dest1 = "";
    Dest1a = "";
    Dest2 = "";
    Dest2a = "";
    Dest3 = "";
    Dest3a = "";
    Time1 = "";
    Time1a = "";
    Time2 = "";
    Time2a = "";
    Time3 = "";
    Time3a = "";
  }

  public TTD_Status (final java.lang.String stat, 
                     final java.lang.String Type, 
                     final int Flashing_Mode, 
                     final int Brightness, 
                     final int Dsp, 
                     final int Ds1, 
                     final int Ds2, 
                     final int Ds3, 
                     final int Ds4, 
                     final java.lang.String Line1, 
                     final java.lang.String Line1a, 
                     final java.lang.String Line1b, 
                     final java.lang.String Dest1, 
                     final java.lang.String Dest1a, 
                     final java.lang.String Dest2, 
                     final java.lang.String Dest2a, 
                     final java.lang.String Dest3, 
                     final java.lang.String Dest3a, 
                     final java.lang.String Time1, 
                     final java.lang.String Time1a, 
                     final java.lang.String Time2, 
                     final java.lang.String Time2a, 
                     final java.lang.String Time3, 
                     final java.lang.String Time3a) {
    this.stat = stat;
    this.Type = Type;
    this.Flashing_Mode = Flashing_Mode;
    this.Brightness = Brightness;
    this.Dsp = Dsp;
    this.Ds1 = Ds1;
    this.Ds2 = Ds2;
    this.Ds3 = Ds3;
    this.Ds4 = Ds4;
    this.Line1 = Line1;
    this.Line1a = Line1a;
    this.Line1b = Line1b;
    this.Dest1 = Dest1;
    this.Dest1a = Dest1a;
    this.Dest2 = Dest2;
    this.Dest2a = Dest2a;
    this.Dest3 = Dest3;
    this.Dest3a = Dest3a;
    this.Time1 = Time1;
    this.Time1a = Time1a;
    this.Time2 = Time2;
    this.Time2a = Time2a;
    this.Time3 = Time3;
    this.Time3a = Time3a;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TTD_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Type=");
    _ret.append(Type != null?'\"' + Type + '\"':null);
    _ret.append(",\n");
    _ret.append("int Flashing_Mode=");
    _ret.append(Flashing_Mode);
    _ret.append(",\n");
    _ret.append("int Brightness=");
    _ret.append(Brightness);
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
    _ret.append("int Ds3=");
    _ret.append(Ds3);
    _ret.append(",\n");
    _ret.append("int Ds4=");
    _ret.append(Ds4);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1=");
    _ret.append(Line1 != null?'\"' + Line1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1a=");
    _ret.append(Line1a != null?'\"' + Line1a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1b=");
    _ret.append(Line1b != null?'\"' + Line1b + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Dest1=");
    _ret.append(Dest1 != null?'\"' + Dest1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Dest1a=");
    _ret.append(Dest1a != null?'\"' + Dest1a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Dest2=");
    _ret.append(Dest2 != null?'\"' + Dest2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Dest2a=");
    _ret.append(Dest2a != null?'\"' + Dest2a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Dest3=");
    _ret.append(Dest3 != null?'\"' + Dest3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Dest3a=");
    _ret.append(Dest3a != null?'\"' + Dest3a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Time1=");
    _ret.append(Time1 != null?'\"' + Time1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Time1a=");
    _ret.append(Time1a != null?'\"' + Time1a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Time2=");
    _ret.append(Time2 != null?'\"' + Time2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Time2a=");
    _ret.append(Time2a != null?'\"' + Time2a + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Time3=");
    _ret.append(Time3 != null?'\"' + Time3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Time3a=");
    _ret.append(Time3a != null?'\"' + Time3a + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TTD_Status) {
      final itransport.TTD_Status obj = (itransport.TTD_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Type == obj.Type ||
         (this.Type != null && obj.Type != null && this.Type.equals(obj.Type));
        if (!res) break;
        res = this.Flashing_Mode == obj.Flashing_Mode;
        if (!res) break;
        res = this.Brightness == obj.Brightness;
        if (!res) break;
        res = this.Dsp == obj.Dsp;
        if (!res) break;
        res = this.Ds1 == obj.Ds1;
        if (!res) break;
        res = this.Ds2 == obj.Ds2;
        if (!res) break;
        res = this.Ds3 == obj.Ds3;
        if (!res) break;
        res = this.Ds4 == obj.Ds4;
        if (!res) break;
        res = this.Line1 == obj.Line1 ||
         (this.Line1 != null && obj.Line1 != null && this.Line1.equals(obj.Line1));
        if (!res) break;
        res = this.Line1a == obj.Line1a ||
         (this.Line1a != null && obj.Line1a != null && this.Line1a.equals(obj.Line1a));
        if (!res) break;
        res = this.Line1b == obj.Line1b ||
         (this.Line1b != null && obj.Line1b != null && this.Line1b.equals(obj.Line1b));
        if (!res) break;
        res = this.Dest1 == obj.Dest1 ||
         (this.Dest1 != null && obj.Dest1 != null && this.Dest1.equals(obj.Dest1));
        if (!res) break;
        res = this.Dest1a == obj.Dest1a ||
         (this.Dest1a != null && obj.Dest1a != null && this.Dest1a.equals(obj.Dest1a));
        if (!res) break;
        res = this.Dest2 == obj.Dest2 ||
         (this.Dest2 != null && obj.Dest2 != null && this.Dest2.equals(obj.Dest2));
        if (!res) break;
        res = this.Dest2a == obj.Dest2a ||
         (this.Dest2a != null && obj.Dest2a != null && this.Dest2a.equals(obj.Dest2a));
        if (!res) break;
        res = this.Dest3 == obj.Dest3 ||
         (this.Dest3 != null && obj.Dest3 != null && this.Dest3.equals(obj.Dest3));
        if (!res) break;
        res = this.Dest3a == obj.Dest3a ||
         (this.Dest3a != null && obj.Dest3a != null && this.Dest3a.equals(obj.Dest3a));
        if (!res) break;
        res = this.Time1 == obj.Time1 ||
         (this.Time1 != null && obj.Time1 != null && this.Time1.equals(obj.Time1));
        if (!res) break;
        res = this.Time1a == obj.Time1a ||
         (this.Time1a != null && obj.Time1a != null && this.Time1a.equals(obj.Time1a));
        if (!res) break;
        res = this.Time2 == obj.Time2 ||
         (this.Time2 != null && obj.Time2 != null && this.Time2.equals(obj.Time2));
        if (!res) break;
        res = this.Time2a == obj.Time2a ||
         (this.Time2a != null && obj.Time2a != null && this.Time2a.equals(obj.Time2a));
        if (!res) break;
        res = this.Time3 == obj.Time3 ||
         (this.Time3 != null && obj.Time3 != null && this.Time3.equals(obj.Time3));
        if (!res) break;
        res = this.Time3a == obj.Time3a ||
         (this.Time3a != null && obj.Time3a != null && this.Time3a.equals(obj.Time3a));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
