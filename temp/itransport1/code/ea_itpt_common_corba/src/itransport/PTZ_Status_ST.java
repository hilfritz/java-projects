package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::PTZ_Status_ST
 * <li> <b>Repository Id</b> IDL:itransport/PTZ_Status_ST:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct PTZ_Status_ST {
  ...
};
 * </pre>
 */
public final class PTZ_Status_ST implements org.omg.CORBA.portable.IDLEntity {
  
  public short Locked;

  public PTZ_Status_ST () {
  }

  public PTZ_Status_ST (final short Locked) {
    this.Locked = Locked;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.PTZ_Status_ST {");
    _ret.append("\n");
    _ret.append("short Locked=");
    _ret.append(Locked);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.PTZ_Status_ST) {
      final itransport.PTZ_Status_ST obj = (itransport.PTZ_Status_ST)o;
      boolean res = true;
      do {
        res = this.Locked == obj.Locked;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
