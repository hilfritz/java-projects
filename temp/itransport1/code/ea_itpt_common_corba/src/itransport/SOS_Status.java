package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SOS_Status
 * <li> <b>Repository Id</b> IDL:itransport/SOS_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SOS_Status {
  ...
};
 * </pre>
 */
public final class SOS_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;

  public SOS_Status () {
    stat = "";
  }

  public SOS_Status (final java.lang.String stat) {
    this.stat = stat;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SOS_Status {");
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

    if (o instanceof itransport.SOS_Status) {
      final itransport.SOS_Status obj = (itransport.SOS_Status)o;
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
