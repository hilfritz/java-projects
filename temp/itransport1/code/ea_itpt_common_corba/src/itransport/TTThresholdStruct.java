package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TTThresholdStruct
 * <li> <b>Repository Id</b> IDL:itransport/TTThresholdStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TTThresholdStruct {
  ...
};
 * </pre>
 */
public final class TTThresholdStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String DESTINATION;
  
  public short THRESHOLD;

  public TTThresholdStruct () {
    DESTINATION = "";
  }

  public TTThresholdStruct (final java.lang.String DESTINATION, 
                            final short THRESHOLD) {
    this.DESTINATION = DESTINATION;
    this.THRESHOLD = THRESHOLD;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TTThresholdStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String DESTINATION=");
    _ret.append(DESTINATION != null?'\"' + DESTINATION + '\"':null);
    _ret.append(",\n");
    _ret.append("short THRESHOLD=");
    _ret.append(THRESHOLD);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TTThresholdStruct) {
      final itransport.TTThresholdStruct obj = (itransport.TTThresholdStruct)o;
      boolean res = true;
      do {
        res = this.DESTINATION == obj.DESTINATION ||
         (this.DESTINATION != null && obj.DESTINATION != null && this.DESTINATION.equals(obj.DESTINATION));
        if (!res) break;
        res = this.THRESHOLD == obj.THRESHOLD;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
