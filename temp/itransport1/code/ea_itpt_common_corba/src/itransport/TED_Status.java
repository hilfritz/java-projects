package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TED_Status
 * <li> <b>Repository Id</b> IDL:itransport/TED_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TED_Status {
  ...
};
 * </pre>
 */
public final class TED_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public java.lang.String Type;
  
  public int Brightness;
  
  public int Ds1;
  
  public int Ds2;
  
  public int Ds3;
  
  public java.lang.String Line1;
  
  public java.lang.String Line1a;
  
  public java.lang.String Line2;
  
  public java.lang.String Line2a;
  
  public java.lang.String Line3;
  
  public java.lang.String Line3a;

  public TED_Status () {
    stat = "";
    Type = "";
    Line1 = "";
    Line1a = "";
    Line2 = "";
    Line2a = "";
    Line3 = "";
    Line3a = "";
  }

  public TED_Status (final java.lang.String stat, 
                     final java.lang.String Type, 
                     final int Brightness, 
                     final int Ds1, 
                     final int Ds2, 
                     final int Ds3, 
                     final java.lang.String Line1, 
                     final java.lang.String Line1a, 
                     final java.lang.String Line2, 
                     final java.lang.String Line2a, 
                     final java.lang.String Line3, 
                     final java.lang.String Line3a) {
    this.stat = stat;
    this.Type = Type;
    this.Brightness = Brightness;
    this.Ds1 = Ds1;
    this.Ds2 = Ds2;
    this.Ds3 = Ds3;
    this.Line1 = Line1;
    this.Line1a = Line1a;
    this.Line2 = Line2;
    this.Line2a = Line2a;
    this.Line3 = Line3;
    this.Line3a = Line3a;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TED_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Type=");
    _ret.append(Type != null?'\"' + Type + '\"':null);
    _ret.append(",\n");
    _ret.append("int Brightness=");
    _ret.append(Brightness);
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
    _ret.append(",\n");
    _ret.append("java.lang.String Line3=");
    _ret.append(Line3 != null?'\"' + Line3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line3a=");
    _ret.append(Line3a != null?'\"' + Line3a + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TED_Status) {
      final itransport.TED_Status obj = (itransport.TED_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Type == obj.Type ||
         (this.Type != null && obj.Type != null && this.Type.equals(obj.Type));
        if (!res) break;
        res = this.Brightness == obj.Brightness;
        if (!res) break;
        res = this.Ds1 == obj.Ds1;
        if (!res) break;
        res = this.Ds2 == obj.Ds2;
        if (!res) break;
        res = this.Ds3 == obj.Ds3;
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
        if (!res) break;
        res = this.Line3 == obj.Line3 ||
         (this.Line3 != null && obj.Line3 != null && this.Line3.equals(obj.Line3));
        if (!res) break;
        res = this.Line3a == obj.Line3a ||
         (this.Line3a != null && obj.Line3a != null && this.Line3a.equals(obj.Line3a));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
