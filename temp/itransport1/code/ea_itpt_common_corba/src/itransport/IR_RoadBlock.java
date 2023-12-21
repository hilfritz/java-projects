package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_RoadBlock
 * <li> <b>Repository Id</b> IDL:itransport/IR_RoadBlock:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_RoadBlock {
  ...
};
 * </pre>
 */
public final class IR_RoadBlock implements org.omg.CORBA.portable.IDLEntity {
  
  public byte nouse;

  public IR_RoadBlock () {
  }

  public IR_RoadBlock (final byte nouse) {
    this.nouse = nouse;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_RoadBlock {");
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

    if (o instanceof itransport.IR_RoadBlock) {
      final itransport.IR_RoadBlock obj = (itransport.IR_RoadBlock)o;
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
