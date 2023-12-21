package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Recipient_Struct
 * <li> <b>Repository Id</b> IDL:itransport/Recipient_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Recipient_Struct {
  ...
};
 * </pre>
 */
public final class Recipient_Struct implements org.omg.CORBA.portable.IDLEntity {
  
  public int mr;
  
  public java.lang.String name;
  
  public java.lang.String fname;
  
  public java.lang.String nbfax;
  
  public java.lang.String nbpager;
  
  public java.lang.String nbtel1;
  
  public java.lang.String nbtel2;
  
  public java.lang.String nbtel3;
  
  public java.lang.String grplabel;
  
  public java.lang.String diflabel;

  public Recipient_Struct () {
    name = "";
    fname = "";
    nbfax = "";
    nbpager = "";
    nbtel1 = "";
    nbtel2 = "";
    nbtel3 = "";
    grplabel = "";
    diflabel = "";
  }

  public Recipient_Struct (final int mr, 
                           final java.lang.String name, 
                           final java.lang.String fname, 
                           final java.lang.String nbfax, 
                           final java.lang.String nbpager, 
                           final java.lang.String nbtel1, 
                           final java.lang.String nbtel2, 
                           final java.lang.String nbtel3, 
                           final java.lang.String grplabel, 
                           final java.lang.String diflabel) {
    this.mr = mr;
    this.name = name;
    this.fname = fname;
    this.nbfax = nbfax;
    this.nbpager = nbpager;
    this.nbtel1 = nbtel1;
    this.nbtel2 = nbtel2;
    this.nbtel3 = nbtel3;
    this.grplabel = grplabel;
    this.diflabel = diflabel;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Recipient_Struct {");
    _ret.append("\n");
    _ret.append("int mr=");
    _ret.append(mr);
    _ret.append(",\n");
    _ret.append("java.lang.String name=");
    _ret.append(name != null?'\"' + name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String fname=");
    _ret.append(fname != null?'\"' + fname + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String nbfax=");
    _ret.append(nbfax != null?'\"' + nbfax + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String nbpager=");
    _ret.append(nbpager != null?'\"' + nbpager + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String nbtel1=");
    _ret.append(nbtel1 != null?'\"' + nbtel1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String nbtel2=");
    _ret.append(nbtel2 != null?'\"' + nbtel2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String nbtel3=");
    _ret.append(nbtel3 != null?'\"' + nbtel3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String grplabel=");
    _ret.append(grplabel != null?'\"' + grplabel + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String diflabel=");
    _ret.append(diflabel != null?'\"' + diflabel + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Recipient_Struct) {
      final itransport.Recipient_Struct obj = (itransport.Recipient_Struct)o;
      boolean res = true;
      do {
        res = this.mr == obj.mr;
        if (!res) break;
        res = this.name == obj.name ||
         (this.name != null && obj.name != null && this.name.equals(obj.name));
        if (!res) break;
        res = this.fname == obj.fname ||
         (this.fname != null && obj.fname != null && this.fname.equals(obj.fname));
        if (!res) break;
        res = this.nbfax == obj.nbfax ||
         (this.nbfax != null && obj.nbfax != null && this.nbfax.equals(obj.nbfax));
        if (!res) break;
        res = this.nbpager == obj.nbpager ||
         (this.nbpager != null && obj.nbpager != null && this.nbpager.equals(obj.nbpager));
        if (!res) break;
        res = this.nbtel1 == obj.nbtel1 ||
         (this.nbtel1 != null && obj.nbtel1 != null && this.nbtel1.equals(obj.nbtel1));
        if (!res) break;
        res = this.nbtel2 == obj.nbtel2 ||
         (this.nbtel2 != null && obj.nbtel2 != null && this.nbtel2.equals(obj.nbtel2));
        if (!res) break;
        res = this.nbtel3 == obj.nbtel3 ||
         (this.nbtel3 != null && obj.nbtel3 != null && this.nbtel3.equals(obj.nbtel3));
        if (!res) break;
        res = this.grplabel == obj.grplabel ||
         (this.grplabel != null && obj.grplabel != null && this.grplabel.equals(obj.grplabel));
        if (!res) break;
        res = this.diflabel == obj.diflabel ||
         (this.diflabel != null && obj.diflabel != null && this.diflabel.equals(obj.diflabel));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
