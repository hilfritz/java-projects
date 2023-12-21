package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TravelTimeData
 * <li> <b>Repository Id</b> IDL:itransport/TravelTimeData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TravelTimeData {
  ...
};
 * </pre>
 */
public final class TravelTimeData implements org.omg.CORBA.portable.IDLEntity {
  
  public int ODID;
  
  public byte travelTime;
  
  public byte confidenceLevel;
  
  public short measureType;
  
  public long timeStamp;

  public TravelTimeData () {
  }

  public TravelTimeData (final int ODID, 
                         final byte travelTime, 
                         final byte confidenceLevel, 
                         final short measureType, 
                         final long timeStamp) {
    this.ODID = ODID;
    this.travelTime = travelTime;
    this.confidenceLevel = confidenceLevel;
    this.measureType = measureType;
    this.timeStamp = timeStamp;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TravelTimeData {");
    _ret.append("\n");
    _ret.append("int ODID=");
    _ret.append(ODID);
    _ret.append(",\n");
    _ret.append("byte travelTime=");
    _ret.append(travelTime);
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

    if (o instanceof itransport.TravelTimeData) {
      final itransport.TravelTimeData obj = (itransport.TravelTimeData)o;
      boolean res = true;
      do {
        res = this.ODID == obj.ODID;
        if (!res) break;
        res = this.travelTime == obj.travelTime;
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
