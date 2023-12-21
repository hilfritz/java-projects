package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::TravelTime
 * <li> <b>Repository Id</b> IDL:itransport/ea/TravelTime:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TravelTime {
  ...
};
 * </pre>
 */
public final class TravelTime implements org.omg.CORBA.portable.IDLEntity {
  
  public int ODID;
  
  public byte travelTimeValue;
  
  public byte confidenceLevel;
  
  public short measureType;
  
  public long timeStamp;

  public TravelTime () {
  }

  public TravelTime (final int ODID, 
                     final byte travelTimeValue, 
                     final byte confidenceLevel, 
                     final short measureType, 
                     final long timeStamp) {
    this.ODID = ODID;
    this.travelTimeValue = travelTimeValue;
    this.confidenceLevel = confidenceLevel;
    this.measureType = measureType;
    this.timeStamp = timeStamp;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.TravelTime {");
    _ret.append("\n");
    _ret.append("int ODID=");
    _ret.append(ODID);
    _ret.append(",\n");
    _ret.append("byte travelTimeValue=");
    _ret.append(travelTimeValue);
    _ret.append(",\n");
    _ret.append("byte confidenceLevel=");
    _ret.append(confidenceLevel);
    _ret.append(",\n");
    _ret.append("short measureType=");
    _ret.append(measureType);
    _ret.append(",\n");
    _ret.append("long timeStamp=");
    _ret.append(timeStamp);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.TravelTime) {
      final itransport.ea.TravelTime obj = (itransport.ea.TravelTime)o;
      boolean res = true;
      do {
        res = this.ODID == obj.ODID;
        if (!res) break;
        res = this.travelTimeValue == obj.travelTimeValue;
        if (!res) break;
        res = this.confidenceLevel == obj.confidenceLevel;
        if (!res) break;
        res = this.measureType == obj.measureType;
        if (!res) break;
        res = this.timeStamp == obj.timeStamp;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
