package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrWeatherDetailStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrWeatherDetailStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrWeatherDetailStruct {
  ...
};
 * </pre>
 */
public final class IrWeatherDetailStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short WEATHER_DETAIL_ID;
  
  public short WEATHER_EVENT_ID;
  
  public java.lang.String WEATHER_DETAIL_DESC;
  
  public short DISP_SEQ;

  public IrWeatherDetailStruct () {
    WEATHER_DETAIL_DESC = "";
  }

  public IrWeatherDetailStruct (final short WEATHER_DETAIL_ID, 
                                final short WEATHER_EVENT_ID, 
                                final java.lang.String WEATHER_DETAIL_DESC, 
                                final short DISP_SEQ) {
    this.WEATHER_DETAIL_ID = WEATHER_DETAIL_ID;
    this.WEATHER_EVENT_ID = WEATHER_EVENT_ID;
    this.WEATHER_DETAIL_DESC = WEATHER_DETAIL_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrWeatherDetailStruct {");
    _ret.append("\n");
    _ret.append("short WEATHER_DETAIL_ID=");
    _ret.append(WEATHER_DETAIL_ID);
    _ret.append(",\n");
    _ret.append("short WEATHER_EVENT_ID=");
    _ret.append(WEATHER_EVENT_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String WEATHER_DETAIL_DESC=");
    _ret.append(WEATHER_DETAIL_DESC != null?'\"' + WEATHER_DETAIL_DESC + '\"':null);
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

    if (o instanceof itransport.IrWeatherDetailStruct) {
      final itransport.IrWeatherDetailStruct obj = (itransport.IrWeatherDetailStruct)o;
      boolean res = true;
      do {
        res = this.WEATHER_DETAIL_ID == obj.WEATHER_DETAIL_ID;
        if (!res) break;
        res = this.WEATHER_EVENT_ID == obj.WEATHER_EVENT_ID;
        if (!res) break;
        res = this.WEATHER_DETAIL_DESC == obj.WEATHER_DETAIL_DESC ||
         (this.WEATHER_DETAIL_DESC != null && obj.WEATHER_DETAIL_DESC != null && this.WEATHER_DETAIL_DESC.equals(obj.WEATHER_DETAIL_DESC));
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
