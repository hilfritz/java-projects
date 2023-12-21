package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_TED
 * <li> <b>Repository Id</b> IDL:itransport/T_TED:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_TED {
  ...
};
 * </pre>
 */
public final class T_TED implements org.omg.CORBA.portable.IDLEntity {
  
  public int expway_code;
  
  public int category_label;
  
  public int Inhibition;
  
  public int seq_No;
  
  public java.lang.String Line1;
  
  public java.lang.String Line2;
  
  public java.lang.String Line3;
  
  public java.lang.String Line1A;
  
  public java.lang.String Line2A;
  
  public java.lang.String Line3A;

  public T_TED () {
    Line1 = "";
    Line2 = "";
    Line3 = "";
    Line1A = "";
    Line2A = "";
    Line3A = "";
  }

  public T_TED (final int expway_code, 
                final int category_label, 
                final int Inhibition, 
                final int seq_No, 
                final java.lang.String Line1, 
                final java.lang.String Line2, 
                final java.lang.String Line3, 
                final java.lang.String Line1A, 
                final java.lang.String Line2A, 
                final java.lang.String Line3A) {
    this.expway_code = expway_code;
    this.category_label = category_label;
    this.Inhibition = Inhibition;
    this.seq_No = seq_No;
    this.Line1 = Line1;
    this.Line2 = Line2;
    this.Line3 = Line3;
    this.Line1A = Line1A;
    this.Line2A = Line2A;
    this.Line3A = Line3A;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_TED {");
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
    _ret.append("java.lang.String Line3=");
    _ret.append(Line3 != null?'\"' + Line3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line1A=");
    _ret.append(Line1A != null?'\"' + Line1A + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line2A=");
    _ret.append(Line2A != null?'\"' + Line2A + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Line3A=");
    _ret.append(Line3A != null?'\"' + Line3A + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_TED) {
      final itransport.T_TED obj = (itransport.T_TED)o;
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
        res = this.Line3 == obj.Line3 ||
         (this.Line3 != null && obj.Line3 != null && this.Line3.equals(obj.Line3));
        if (!res) break;
        res = this.Line1A == obj.Line1A ||
         (this.Line1A != null && obj.Line1A != null && this.Line1A.equals(obj.Line1A));
        if (!res) break;
        res = this.Line2A == obj.Line2A ||
         (this.Line2A != null && obj.Line2A != null && this.Line2A.equals(obj.Line2A));
        if (!res) break;
        res = this.Line3A == obj.Line3A ||
         (this.Line3A != null && obj.Line3A != null && this.Line3A.equals(obj.Line3A));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
