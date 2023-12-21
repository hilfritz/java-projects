package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TTD
 * <li> <b>Repository Id</b> IDL:itransport/T_TTD:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TTD {
  ...
};
 * </pre>
 */
public final class T_TTD implements org.omg.CORBA.portable.IDLEntity {
  
  public int expway_code;
  
  public int category_label;
  
  public int Inhibition;
  
  public int seq_No;
  
  public java.lang.String Line1;
  
  public java.lang.String Line1A;
  
  public java.lang.String Line1B;

  public T_TTD () {
    Line1 = "";
    Line1A = "";
    Line1B = "";
  }

  public T_TTD (final int expway_code, 
                final int category_label, 
                final int Inhibition, 
                final int seq_No, 
                final java.lang.String Line1, 
                final java.lang.String Line1A, 
                final java.lang.String Line1B) {
    this.expway_code = expway_code;
    this.category_label = category_label;
    this.Inhibition = Inhibition;
    this.seq_No = seq_No;
    this.Line1 = Line1;
    this.Line1A = Line1A;
    this.Line1B = Line1B;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_TTD {");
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
    _ret.append("java.lang.String Line1A=");
    _ret.append(Line1A != null?'\"' + Line1A + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1B=");
    _ret.append(Line1B != null?'\"' + Line1B + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_TTD) {
      final itransport.T_TTD obj = (itransport.T_TTD)o;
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
        res = this.Line1A == obj.Line1A ||
         (this.Line1A != null && obj.Line1A != null && this.Line1A.equals(obj.Line1A));
        if (!res) break;
        res = this.Line1B == obj.Line1B ||
         (this.Line1B != null && obj.Line1B != null && this.Line1B.equals(obj.Line1B));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
