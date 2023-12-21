package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneCoverage
 * <li> <b>Repository Id</b> IDL:itransport/ZoneCoverage:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ZoneCoverage {
  ...
};
 * </pre>
 */
public final class ZoneCoverage implements org.omg.CORBA.portable.IDLEntity {
  
  public byte COVERING_ZONE;
  
  public byte COVERED_ZONE;

  public ZoneCoverage () {
  }

  public ZoneCoverage (final byte COVERING_ZONE, 
                       final byte COVERED_ZONE) {
    this.COVERING_ZONE = COVERING_ZONE;
    this.COVERED_ZONE = COVERED_ZONE;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ZoneCoverage {");
    _ret.append("\n");
    _ret.append("byte COVERING_ZONE=");
    _ret.append(COVERING_ZONE);
    _ret.append(",\n");
    _ret.append("byte COVERED_ZONE=");
    _ret.append(COVERED_ZONE);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ZoneCoverage) {
      final itransport.ZoneCoverage obj = (itransport.ZoneCoverage)o;
      boolean res = true;
      do {
        res = this.COVERING_ZONE == obj.COVERING_ZONE;
        if (!res) break;
        res = this.COVERED_ZONE == obj.COVERED_ZONE;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
