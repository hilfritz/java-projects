package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PTZ_Status
 * <li> <b>Repository Id</b> IDL:itransport/PTZ_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PTZ_Status {
  ...
};
 * </pre>
 */
public final class PTZ_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String stat;
  
  public short Locked;

  public PTZ_Status () {
    stat = "";
  }

  public PTZ_Status (final java.lang.String stat, 
                     final short Locked) {
    this.stat = stat;
    this.Locked = Locked;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PTZ_Status {");
    _ret.append("\n");
    _ret.append("java.lang.String stat=");
    _ret.append(stat != null?'\"' + stat + '\"':null);
    _ret.append(",\n");
    _ret.append("short Locked=");
    _ret.append(Locked);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PTZ_Status) {
      final itransport.PTZ_Status obj = (itransport.PTZ_Status)o;
      boolean res = true;
      do {
        res = this.stat == obj.stat ||
         (this.stat != null && obj.stat != null && this.stat.equals(obj.stat));
        if (!res) break;
        res = this.Locked == obj.Locked;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
