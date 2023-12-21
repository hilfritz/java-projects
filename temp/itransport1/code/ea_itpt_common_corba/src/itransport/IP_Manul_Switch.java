package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IP_Manul_Switch
 * <li> <b>Repository Id</b> IDL:itransport/IP_Manul_Switch:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IP_Manul_Switch {
  ...
};
 * </pre>
 */
public final class IP_Manul_Switch implements org.omg.CORBA.portable.IDLEntity {
  
  public boolean manual;
  
  public int ir_id;

  public IP_Manul_Switch () {
  }

  public IP_Manul_Switch (final boolean manual, 
                          final int ir_id) {
    this.manual = manual;
    this.ir_id = ir_id;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IP_Manul_Switch {");
    _ret.append("\n");
    _ret.append("boolean manual=");
    _ret.append(manual);
    _ret.append(",\n");
    _ret.append("int ir_id=");
    _ret.append(ir_id);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IP_Manul_Switch) {
      final itransport.IP_Manul_Switch obj = (itransport.IP_Manul_Switch)o;
      boolean res = true;
      do {
        res = this.manual == obj.manual;
        if (!res) break;
        res = this.ir_id == obj.ir_id;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
