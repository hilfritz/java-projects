package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::StrategyClass_Status
 * <li> <b>Repository Id</b> IDL:itransport/StrategyClass_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct StrategyClass_Status {
  ...
};
 * </pre>
 */
public final class StrategyClass_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public short Activation_Flag;

  public StrategyClass_Status () {
  }

  public StrategyClass_Status (final short Activation_Flag) {
    this.Activation_Flag = Activation_Flag;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.StrategyClass_Status {");
    _ret.append("\n");
    _ret.append("short Activation_Flag=");
    _ret.append(Activation_Flag);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.StrategyClass_Status) {
      final itransport.StrategyClass_Status obj = (itransport.StrategyClass_Status)o;
      boolean res = true;
      do {
        res = this.Activation_Flag == obj.Activation_Flag;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
