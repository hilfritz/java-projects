package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Diversion
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Diversion:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Diversion {
  ...
};
 * </pre>
 */
public final class T_ELS_Diversion implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;

  public T_ELS_Diversion () {
  }

  public T_ELS_Diversion (final int ELSID) {
    this.ELSID = ELSID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_Diversion {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_Diversion) {
      final itransport.T_ELS_Diversion obj = (itransport.T_ELS_Diversion)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
