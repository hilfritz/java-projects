package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VTR_Status
 * <li> <b>Repository Id</b> IDL:itransport/VTR_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VTR_Status {
  ...
};
 * </pre>
 */
public final class VTR_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;

  public VTR_Status () {
    stat = "";
  }

  public VTR_Status (final java.lang.String stat) {
    this.stat = stat;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.VTR_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.VTR_Status) {
      final itransport.VTR_Status obj = (itransport.VTR_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
