package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_WO_Priority
 * <li> <b>Repository Id</b> IDL:itransport/UMH_WO_Priority:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_WO_Priority {
  ...
};
 * </pre>
 */
public final class UMH_WO_Priority implements org.omg.CORBA.portable.IDLEntity {
  
  public int priority_code;
  
  public java.lang.String desc;

  public UMH_WO_Priority () {
    desc = "";
  }

  public UMH_WO_Priority (final int priority_code, 
                          final java.lang.String desc) {
    this.priority_code = priority_code;
    this.desc = desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_WO_Priority {");
    _ret.append("\n");
    _ret.append("int priority_code=");
    _ret.append(priority_code);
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

    if (o instanceof itransport.UMH_WO_Priority) {
      final itransport.UMH_WO_Priority obj = (itransport.UMH_WO_Priority)o;
      boolean res = true;
      do {
        res = this.priority_code == obj.priority_code;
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
