package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TMD
 * <li> <b>Repository Id</b> IDL:itransport/T_TMD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TMD {
  ...
};
 * </pre>
 */
public final class T_TMD implements org.omg.CORBA.portable.IDLEntity {
  
  public int expway_code;
  
  public int category_label;
  
  public int Inhibition;
  
  public int seq_No;
  
  public java.lang.String Line1;
  
  public java.lang.String Line2;
  
  public java.lang.String Line1A;
  
  public java.lang.String Line2A;
  
  public short GraphicCode;
  
  public short Flashing;

  public T_TMD () {
    Line1 = "";
    Line2 = "";
    Line1A = "";
    Line2A = "";
  }

  public T_TMD (final int expway_code, 
                final int category_label, 
                final int Inhibition, 
                final int seq_No, 
                final java.lang.String Line1, 
                final java.lang.String Line2, 
                final java.lang.String Line1A, 
                final java.lang.String Line2A, 
                final short GraphicCode, 
                final short Flashing) {
    this.expway_code = expway_code;
    this.category_label = category_label;
    this.Inhibition = Inhibition;
    this.seq_No = seq_No;
    this.Line1 = Line1;
    this.Line2 = Line2;
    this.Line1A = Line1A;
    this.Line2A = Line2A;
    this.GraphicCode = GraphicCode;
    this.Flashing = Flashing;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_TMD {");
    _ret.append("\n");
    _ret.append("int expway_code=");
    _ret.append(expway_code);
    _ret.append(",\n");
    _ret.append("int category_label=");
    _ret.append(category_label);
    _ret.append(",\n");
    _ret.append("int Inhibition=");
    _ret.append(Inhibition);
    _ret.append(",\n");
    _ret.append("int seq_No=");
    _ret.append(seq_No);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1=");
    _ret.append(Line1 != null?'\"' + Line1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line2=");
    _ret.append(Line2 != null?'\"' + Line2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1A=");
    _ret.append(Line1A != null?'\"' + Line1A + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line2A=");
    _ret.append(Line2A != null?'\"' + Line2A + '\"':null);
    _ret.append(",\n");
    _ret.append("short GraphicCode=");
    _ret.append(GraphicCode);
    _ret.append(",\n");
    _ret.append("short Flashing=");
    _ret.append(Flashing);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_TMD) {
      final itransport.T_TMD obj = (itransport.T_TMD)o;
      boolean res = true;
      do {
        res = this.expway_code == obj.expway_code;
        if (!res) break;
        res = this.category_label == obj.category_label;
        if (!res) break;
        res = this.Inhibition == obj.Inhibition;
        if (!res) break;
        res = this.seq_No == obj.seq_No;
        if (!res) break;
        res = this.Line1 == obj.Line1 ||
         (this.Line1 != null && obj.Line1 != null && this.Line1.equals(obj.Line1));
        if (!res) break;
        res = this.Line2 == obj.Line2 ||
         (this.Line2 != null && obj.Line2 != null && this.Line2.equals(obj.Line2));
        if (!res) break;
        res = this.Line1A == obj.Line1A ||
         (this.Line1A != null && obj.Line1A != null && this.Line1A.equals(obj.Line1A));
        if (!res) break;
        res = this.Line2A == obj.Line2A ||
         (this.Line2A != null && obj.Line2A != null && this.Line2A.equals(obj.Line2A));
        if (!res) break;
        res = this.GraphicCode == obj.GraphicCode;
        if (!res) break;
        res = this.Flashing == obj.Flashing;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
