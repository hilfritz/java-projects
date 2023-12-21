package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_FailureClass
 * <li> <b>Repository Id</b> IDL:itransport/UMH_FailureClass:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_FailureClass {
  ...
};
 * </pre>
 */
public final class UMH_FailureClass implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String source_id;
  
  public java.lang.String FailureClass;
  
  public java.lang.String desc;

  public UMH_FailureClass () {
    source_id = "";
    FailureClass = "";
    desc = "";
  }

  public UMH_FailureClass (final java.lang.String source_id, 
                           final java.lang.String FailureClass, 
                           final java.lang.String desc) {
    this.source_id = source_id;
    this.FailureClass = FailureClass;
    this.desc = desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_FailureClass {");
    _ret.append("\n");
    _ret.append("java.lang.String source_id=");
    _ret.append(source_id != null?'\"' + source_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FailureClass=");
    _ret.append(FailureClass != null?'\"' + FailureClass + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String desc=");
    _ret.append(desc != null?'\"' + desc + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.UMH_FailureClass) {
      final itransport.UMH_FailureClass obj = (itransport.UMH_FailureClass)o;
      boolean res = true;
      do {
        res = this.source_id == obj.source_id ||
         (this.source_id != null && obj.source_id != null && this.source_id.equals(obj.source_id));
        if (!res) break;
        res = this.FailureClass == obj.FailureClass ||
         (this.FailureClass != null && obj.FailureClass != null && this.FailureClass.equals(obj.FailureClass));
        if (!res) break;
        res = this.desc == obj.desc ||
         (this.desc != null && obj.desc != null && this.desc.equals(obj.desc));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
