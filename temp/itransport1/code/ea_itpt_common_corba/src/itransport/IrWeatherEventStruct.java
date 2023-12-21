package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherEventStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherEventStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrWeatherEventStruct {
  ...
};
 * </pre>
 */
public final class IrWeatherEventStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short WEATHER_EVENT_ID;
  
  public java.lang.String WEATHER_EVENT_DESC;
  
  public short DISP_SEQ;

  public IrWeatherEventStruct () {
    WEATHER_EVENT_DESC = "";
  }

  public IrWeatherEventStruct (final short WEATHER_EVENT_ID, 
                               final java.lang.String WEATHER_EVENT_DESC, 
                               final short DISP_SEQ) {
    this.WEATHER_EVENT_ID = WEATHER_EVENT_ID;
    this.WEATHER_EVENT_DESC = WEATHER_EVENT_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrWeatherEventStruct {");
    _ret.append("\n");
    _ret.append("short WEATHER_EVENT_ID=");
    _ret.append(WEATHER_EVENT_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String WEATHER_EVENT_DESC=");
    _ret.append(WEATHER_EVENT_DESC != null?'\"' + WEATHER_EVENT_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("short DISP_SEQ=");
    _ret.append(DISP_SEQ);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrWeatherEventStruct) {
      final itransport.IrWeatherEventStruct obj = (itransport.IrWeatherEventStruct)o;
      boolean res = true;
      do {
        res = this.WEATHER_EVENT_ID == obj.WEATHER_EVENT_ID;
        if (!res) break;
        res = this.WEATHER_EVENT_DESC == obj.WEATHER_EVENT_DESC ||
         (this.WEATHER_EVENT_DESC != null && obj.WEATHER_EVENT_DESC != null && this.WEATHER_EVENT_DESC.equals(obj.WEATHER_EVENT_DESC));
        if (!res) break;
        res = this.DISP_SEQ == obj.DISP_SEQ;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
