package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA2HrNowCast
 * <li> <b>Repository Id</b> IDL:itransport/structNEA2HrNowCast:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA2HrNowCast {
  ...
};
 * </pre>
 */
public final class structNEA2HrNowCast implements org.omg.CORBA.portable.IDLEntity {
  
  public long FORECAST_DATETIME;
  
  public java.lang.String VALID_TIME;
  
  public java.lang.String LOCATION_NAME;
  
  public float LOCATION_LAT;
  
  public float LOCATION_LON;
  
  public java.lang.String FORECAST;

  public structNEA2HrNowCast () {
    VALID_TIME = "";
    LOCATION_NAME = "";
    FORECAST = "";
  }

  public structNEA2HrNowCast (final long FORECAST_DATETIME, 
                              final java.lang.String VALID_TIME, 
                              final java.lang.String LOCATION_NAME, 
                              final float LOCATION_LAT, 
                              final float LOCATION_LON, 
                              final java.lang.String FORECAST) {
    this.FORECAST_DATETIME = FORECAST_DATETIME;
    this.VALID_TIME = VALID_TIME;
    this.LOCATION_NAME = LOCATION_NAME;
    this.LOCATION_LAT = LOCATION_LAT;
    this.LOCATION_LON = LOCATION_LON;
    this.FORECAST = FORECAST;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structNEA2HrNowCast {");
    _ret.append("\n");
    _ret.append("long FORECAST_DATETIME=");
    _ret.append(FORECAST_DATETIME);
    _ret.append(",\n");
    _ret.append("java.lang.String VALID_TIME=");
    _ret.append(VALID_TIME != null?'\"' + VALID_TIME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String LOCATION_NAME=");
    _ret.append(LOCATION_NAME != null?'\"' + LOCATION_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("float LOCATION_LAT=");
    _ret.append(LOCATION_LAT);
    _ret.append(",\n");
    _ret.append("float LOCATION_LON=");
    _ret.append(LOCATION_LON);
    _ret.append(",\n");
    _ret.append("java.lang.String FORECAST=");
    _ret.append(FORECAST != null?'\"' + FORECAST + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structNEA2HrNowCast) {
      final itransport.structNEA2HrNowCast obj = (itransport.structNEA2HrNowCast)o;
      boolean res = true;
      do {
        res = this.FORECAST_DATETIME == obj.FORECAST_DATETIME;
        if (!res) break;
        res = this.VALID_TIME == obj.VALID_TIME ||
         (this.VALID_TIME != null && obj.VALID_TIME != null && this.VALID_TIME.equals(obj.VALID_TIME));
        if (!res) break;
        res = this.LOCATION_NAME == obj.LOCATION_NAME ||
         (this.LOCATION_NAME != null && obj.LOCATION_NAME != null && this.LOCATION_NAME.equals(obj.LOCATION_NAME));
        if (!res) break;
        res = this.LOCATION_LAT == obj.LOCATION_LAT;
        if (!res) break;
        res = this.LOCATION_LON == obj.LOCATION_LON;
        if (!res) break;
        res = this.FORECAST == obj.FORECAST ||
         (this.FORECAST != null && obj.FORECAST != null && this.FORECAST.equals(obj.FORECAST));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
