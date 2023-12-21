package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TBF_Status
 * <li> <b>Repository Id</b> IDL:itransport/TBF_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TBF_Status {
  ...
};
 * </pre>
 */
public final class TBF_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public int Vlevel;

  public TBF_Status () {
  }

  public TBF_Status (final int Vlevel) {
    this.Vlevel = Vlevel;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TBF_Status {");
    _ret.append("\n");
    _ret.append("int Vlevel=");
    _ret.append(Vlevel);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TBF_Status) {
      final itransport.TBF_Status obj = (itransport.TBF_Status)o;
      boolean res = true;
      do {
        res = this.Vlevel == obj.Vlevel;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
