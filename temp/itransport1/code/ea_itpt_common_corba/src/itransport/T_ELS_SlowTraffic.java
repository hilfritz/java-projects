package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_SlowTraffic
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_SlowTraffic:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_SlowTraffic {
  ...
};
 * </pre>
 */
public final class T_ELS_SlowTraffic implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int TrafficState;
  
  public int CongestionLength;

  public T_ELS_SlowTraffic () {
  }

  public T_ELS_SlowTraffic (final int ELSID, 
                            final int TrafficState, 
                            final int CongestionLength) {
    this.ELSID = ELSID;
    this.TrafficState = TrafficState;
    this.CongestionLength = CongestionLength;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_SlowTraffic {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int TrafficState=");
    _ret.append(TrafficState);
    _ret.append(",\n");
    _ret.append("int CongestionLength=");
    _ret.append(CongestionLength);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_SlowTraffic) {
      final itransport.T_ELS_SlowTraffic obj = (itransport.T_ELS_SlowTraffic)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.TrafficState == obj.TrafficState;
        if (!res) break;
        res = this.CongestionLength == obj.CongestionLength;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
