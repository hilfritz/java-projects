package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_Weather
 * <li> <b>Repository Id</b> IDL:itransport/IR_Weather:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_Weather {
  ...
};
 * </pre>
 */
public final class IR_Weather implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public byte WEATHER_EVENT;
  
  public byte WEATHER_DETAIL;
  
  public byte OPINION;
  
  public byte VISIBILITY;

  public IR_Weather () {
  }

  public IR_Weather (final int IR_ID, 
                     final long START_TIME, 
                     final byte WEATHER_EVENT, 
                     final byte WEATHER_DETAIL, 
                     final byte OPINION, 
                     final byte VISIBILITY) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.WEATHER_EVENT = WEATHER_EVENT;
    this.WEATHER_DETAIL = WEATHER_DETAIL;
    this.OPINION = OPINION;
    this.VISIBILITY = VISIBILITY;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_Weather {");
    _ret.append("\n");
    _ret.append("int IR_ID=");
    _ret.append(IR_ID);
    _ret.append(",\n");
    _ret.append("long START_TIME=");
    _ret.append(START_TIME);
    _ret.append(",\n");
    _ret.append("byte WEATHER_EVENT=");
    _ret.append(WEATHER_EVENT);
    _ret.append(",\n");
    _ret.append("byte WEATHER_DETAIL=");
    _ret.append(WEATHER_DETAIL);
    _ret.append(",\n");
    _ret.append("byte OPINION=");
    _ret.append(OPINION);
    _ret.append(",\n");
    _ret.append("byte VISIBILITY=");
    _ret.append(VISIBILITY);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_Weather) {
      final itransport.IR_Weather obj = (itransport.IR_Weather)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.WEATHER_EVENT == obj.WEATHER_EVENT;
        if (!res) break;
        res = this.WEATHER_DETAIL == obj.WEATHER_DETAIL;
        if (!res) break;
        res = this.OPINION == obj.OPINION;
        if (!res) break;
        res = this.VISIBILITY == obj.VISIBILITY;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
