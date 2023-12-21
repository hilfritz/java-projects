package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structPoint
 * <li> <b>Repository Id</b> IDL:itransport/structPoint:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structPoint {
  ...
};
 * </pre>
 */
public final class structPoint implements org.omg.CORBA.portable.IDLEntity {
  
  public double x_coor;
  
  public double y_corr;

  public structPoint () {
  }

  public structPoint (final double x_coor, 
                      final double y_corr) {
    this.x_coor = x_coor;
    this.y_corr = y_corr;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structPoint {");
    _ret.append("\n");
    _ret.append("double x_coor=");
    _ret.append(x_coor);
    _ret.append(",\n");
    _ret.append("double y_corr=");
    _ret.append(y_corr);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structPoint) {
      final itransport.structPoint obj = (itransport.structPoint)o;
      boolean res = true;
      do {
        res = this.x_coor == obj.x_coor;
        if (!res) break;
        res = this.y_corr == obj.y_corr;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
