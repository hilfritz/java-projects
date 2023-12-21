package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_ReverseFlow
 * <li> <b>Repository Id</b> IDL:itransport/IR_ReverseFlow:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_ReverseFlow {
  ...
};
 * </pre>
 */
public final class IR_ReverseFlow implements org.omg.CORBA.portable.IDLEntity {
  
  public byte nouse;

  public IR_ReverseFlow () {
  }

  public IR_ReverseFlow (final byte nouse) {
    this.nouse = nouse;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_ReverseFlow {");
    _ret.append("\n");
    _ret.append("byte nouse=");
    _ret.append(nouse);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_ReverseFlow) {
      final itransport.IR_ReverseFlow obj = (itransport.IR_ReverseFlow)o;
      boolean res = true;
      do {
        res = this.nouse == obj.nouse;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
