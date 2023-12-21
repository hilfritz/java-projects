package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::UMH_ProblemCode
 * <li> <b>Repository Id</b> IDL:itransport/UMH_ProblemCode:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct UMH_ProblemCode {
  ...
};
 * </pre>
 */
public final class UMH_ProblemCode implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String FailureClass;
  
  public java.lang.String Problem_Code;
  
  public java.lang.String desc;

  public UMH_ProblemCode () {
    FailureClass = "";
    Problem_Code = "";
    desc = "";
  }

  public UMH_ProblemCode (final java.lang.String FailureClass, 
                          final java.lang.String Problem_Code, 
                          final java.lang.String desc) {
    this.FailureClass = FailureClass;
    this.Problem_Code = Problem_Code;
    this.desc = desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.UMH_ProblemCode {");
    _ret.append("\n");
    _ret.append("java.lang.String FailureClass=");
    _ret.append(FailureClass != null?'\"' + FailureClass + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Problem_Code=");
    _ret.append(Problem_Code != null?'\"' + Problem_Code + '\"':null);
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

    if (o instanceof itransport.UMH_ProblemCode) {
      final itransport.UMH_ProblemCode obj = (itransport.UMH_ProblemCode)o;
      boolean res = true;
      do {
        res = this.FailureClass == obj.FailureClass ||
         (this.FailureClass != null && obj.FailureClass != null && this.FailureClass.equals(obj.FailureClass));
        if (!res) break;
        res = this.Problem_Code == obj.Problem_Code ||
         (this.Problem_Code != null && obj.Problem_Code != null && this.Problem_Code.equals(obj.Problem_Code));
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
