package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA4DaysOutlook
 * <li> <b>Repository Id</b> IDL:itransport/structNEA4DaysOutlook:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA4DaysOutlook {
  ...
};
 * </pre>
 */
public final class structNEA4DaysOutlook implements org.omg.CORBA.portable.IDLEntity {
  
  public long FORECAST_DATETIME;
  
  public java.lang.String DAY1;
  
  public java.lang.String DAY1_FORECAST_TEXT;
  
  public java.lang.String DAY1_FORECAST;
  
  public float DAY1_TEMPERATURE_HIGH;
  
  public float DAY1_TEMPERATURE_LOW;
  
  public java.lang.String DAY1_TEMPERATURE_UNIT;
  
  public float DAY1_RELATIVE_HUMIDITY_HIGH;
  
  public float DAY1_RELATIVE_HUMIDITY_LOW;
  
  public java.lang.String DAY1_RELATIVE_HUMIDITY_UNIT;
  
  public java.lang.String DAY1_WIND_DIRECTION;
  
  public java.lang.String DAY1_WIND_SPEED;
  
  public java.lang.String DAY2;
  
  public java.lang.String DAY2_FORECAST_TEXT;
  
  public java.lang.String DAY2_FORECAST;
  
  public float DAY2_TEMPERATURE_HIGH;
  
  public float DAY2_TEMPERATURE_LOW;
  
  public java.lang.String DAY2_TEMPERATURE_UNIT;
  
  public float DAY2_RELATIVE_HUMIDITY_HIGH;
  
  public float DAY2_RELATIVE_HUMIDITY_LOW;
  
  public java.lang.String DAY2_RELATIVE_HUMIDITY_UNIT;
  
  public java.lang.String DAY2_WIND_DIRECTION;
  
  public java.lang.String DAY2_WIND_SPEED;
  
  public java.lang.String DAY3;
  
  public java.lang.String DAY3_FORECAST_TEXT;
  
  public java.lang.String DAY3_FORECAST;
  
  public float DAY3_TEMPERATURE_HIGH;
  
  public float DAY3_TEMPERATURE_LOW;
  
  public java.lang.String DAY3_TEMPERATURE_UNIT;
  
  public float DAY3_RELATIVE_HUMIDITY_HIGH;
  
  public float DAY3_RELATIVE_HUMIDITY_LOW;
  
  public java.lang.String DAY3_RELATIVE_HUMIDITY_UNIT;
  
  public java.lang.String DAY3_WIND_DIRECTION;
  
  public java.lang.String DAY3_WIND_SPEED;
  
  public java.lang.String DAY4;
  
  public java.lang.String DAY4_FORECAST_TEXT;
  
  public java.lang.String DAY4_FORECAST;
  
  public float DAY4_TEMPERATURE_HIGH;
  
  public float DAY4_TEMPERATURE_LOW;
  
  public java.lang.String DAY4_TEMPERATURE_UNIT;
  
  public float DAY4_RELATIVE_HUMIDITY_HIGH;
  
  public float DAY4_RELATIVE_HUMIDITY_LOW;
  
  public java.lang.String DAY4_RELATIVE_HUMIDITY_UNIT;
  
  public java.lang.String DAY4_WIND_DIRECTION;
  
  public java.lang.String DAY4_WIND_SPEED;

  public structNEA4DaysOutlook () {
    DAY1 = "";
    DAY1_FORECAST_TEXT = "";
    DAY1_FORECAST = "";
    DAY1_TEMPERATURE_UNIT = "";
    DAY1_RELATIVE_HUMIDITY_UNIT = "";
    DAY1_WIND_DIRECTION = "";
    DAY1_WIND_SPEED = "";
    DAY2 = "";
    DAY2_FORECAST_TEXT = "";
    DAY2_FORECAST = "";
    DAY2_TEMPERATURE_UNIT = "";
    DAY2_RELATIVE_HUMIDITY_UNIT = "";
    DAY2_WIND_DIRECTION = "";
    DAY2_WIND_SPEED = "";
    DAY3 = "";
    DAY3_FORECAST_TEXT = "";
    DAY3_FORECAST = "";
    DAY3_TEMPERATURE_UNIT = "";
    DAY3_RELATIVE_HUMIDITY_UNIT = "";
    DAY3_WIND_DIRECTION = "";
    DAY3_WIND_SPEED = "";
    DAY4 = "";
    DAY4_FORECAST_TEXT = "";
    DAY4_FORECAST = "";
    DAY4_TEMPERATURE_UNIT = "";
    DAY4_RELATIVE_HUMIDITY_UNIT = "";
    DAY4_WIND_DIRECTION = "";
    DAY4_WIND_SPEED = "";
  }

  public structNEA4DaysOutlook (final long FORECAST_DATETIME, 
                                final java.lang.String DAY1, 
                                final java.lang.String DAY1_FORECAST_TEXT, 
                                final java.lang.String DAY1_FORECAST, 
                                final float DAY1_TEMPERATURE_HIGH, 
                                final float DAY1_TEMPERATURE_LOW, 
                                final java.lang.String DAY1_TEMPERATURE_UNIT, 
                                final float DAY1_RELATIVE_HUMIDITY_HIGH, 
                                final float DAY1_RELATIVE_HUMIDITY_LOW, 
                                final java.lang.String DAY1_RELATIVE_HUMIDITY_UNIT, 
                                final java.lang.String DAY1_WIND_DIRECTION, 
                                final java.lang.String DAY1_WIND_SPEED, 
                                final java.lang.String DAY2, 
                                final java.lang.String DAY2_FORECAST_TEXT, 
                                final java.lang.String DAY2_FORECAST, 
                                final float DAY2_TEMPERATURE_HIGH, 
                                final float DAY2_TEMPERATURE_LOW, 
                                final java.lang.String DAY2_TEMPERATURE_UNIT, 
                                final float DAY2_RELATIVE_HUMIDITY_HIGH, 
                                final float DAY2_RELATIVE_HUMIDITY_LOW, 
                                final java.lang.String DAY2_RELATIVE_HUMIDITY_UNIT, 
                                final java.lang.String DAY2_WIND_DIRECTION, 
                                final java.lang.String DAY2_WIND_SPEED, 
                                final java.lang.String DAY3, 
                                final java.lang.String DAY3_FORECAST_TEXT, 
                                final java.lang.String DAY3_FORECAST, 
                                final float DAY3_TEMPERATURE_HIGH, 
                                final float DAY3_TEMPERATURE_LOW, 
                                final java.lang.String DAY3_TEMPERATURE_UNIT, 
                                final float DAY3_RELATIVE_HUMIDITY_HIGH, 
                                final float DAY3_RELATIVE_HUMIDITY_LOW, 
                                final java.lang.String DAY3_RELATIVE_HUMIDITY_UNIT, 
                                final java.lang.String DAY3_WIND_DIRECTION, 
                                final java.lang.String DAY3_WIND_SPEED, 
                                final java.lang.String DAY4, 
                                final java.lang.String DAY4_FORECAST_TEXT, 
                                final java.lang.String DAY4_FORECAST, 
                                final float DAY4_TEMPERATURE_HIGH, 
                                final float DAY4_TEMPERATURE_LOW, 
                                final java.lang.String DAY4_TEMPERATURE_UNIT, 
                                final float DAY4_RELATIVE_HUMIDITY_HIGH, 
                                final float DAY4_RELATIVE_HUMIDITY_LOW, 
                                final java.lang.String DAY4_RELATIVE_HUMIDITY_UNIT, 
                                final java.lang.String DAY4_WIND_DIRECTION, 
                                final java.lang.String DAY4_WIND_SPEED) {
    this.FORECAST_DATETIME = FORECAST_DATETIME;
    this.DAY1 = DAY1;
    this.DAY1_FORECAST_TEXT = DAY1_FORECAST_TEXT;
    this.DAY1_FORECAST = DAY1_FORECAST;
    this.DAY1_TEMPERATURE_HIGH = DAY1_TEMPERATURE_HIGH;
    this.DAY1_TEMPERATURE_LOW = DAY1_TEMPERATURE_LOW;
    this.DAY1_TEMPERATURE_UNIT = DAY1_TEMPERATURE_UNIT;
    this.DAY1_RELATIVE_HUMIDITY_HIGH = DAY1_RELATIVE_HUMIDITY_HIGH;
    this.DAY1_RELATIVE_HUMIDITY_LOW = DAY1_RELATIVE_HUMIDITY_LOW;
    this.DAY1_RELATIVE_HUMIDITY_UNIT = DAY1_RELATIVE_HUMIDITY_UNIT;
    this.DAY1_WIND_DIRECTION = DAY1_WIND_DIRECTION;
    this.DAY1_WIND_SPEED = DAY1_WIND_SPEED;
    this.DAY2 = DAY2;
    this.DAY2_FORECAST_TEXT = DAY2_FORECAST_TEXT;
    this.DAY2_FORECAST = DAY2_FORECAST;
    this.DAY2_TEMPERATURE_HIGH = DAY2_TEMPERATURE_HIGH;
    this.DAY2_TEMPERATURE_LOW = DAY2_TEMPERATURE_LOW;
    this.DAY2_TEMPERATURE_UNIT = DAY2_TEMPERATURE_UNIT;
    this.DAY2_RELATIVE_HUMIDITY_HIGH = DAY2_RELATIVE_HUMIDITY_HIGH;
    this.DAY2_RELATIVE_HUMIDITY_LOW = DAY2_RELATIVE_HUMIDITY_LOW;
    this.DAY2_RELATIVE_HUMIDITY_UNIT = DAY2_RELATIVE_HUMIDITY_UNIT;
    this.DAY2_WIND_DIRECTION = DAY2_WIND_DIRECTION;
    this.DAY2_WIND_SPEED = DAY2_WIND_SPEED;
    this.DAY3 = DAY3;
    this.DAY3_FORECAST_TEXT = DAY3_FORECAST_TEXT;
    this.DAY3_FORECAST = DAY3_FORECAST;
    this.DAY3_TEMPERATURE_HIGH = DAY3_TEMPERATURE_HIGH;
    this.DAY3_TEMPERATURE_LOW = DAY3_TEMPERATURE_LOW;
    this.DAY3_TEMPERATURE_UNIT = DAY3_TEMPERATURE_UNIT;
    this.DAY3_RELATIVE_HUMIDITY_HIGH = DAY3_RELATIVE_HUMIDITY_HIGH;
    this.DAY3_RELATIVE_HUMIDITY_LOW = DAY3_RELATIVE_HUMIDITY_LOW;
    this.DAY3_RELATIVE_HUMIDITY_UNIT = DAY3_RELATIVE_HUMIDITY_UNIT;
    this.DAY3_WIND_DIRECTION = DAY3_WIND_DIRECTION;
    this.DAY3_WIND_SPEED = DAY3_WIND_SPEED;
    this.DAY4 = DAY4;
    this.DAY4_FORECAST_TEXT = DAY4_FORECAST_TEXT;
    this.DAY4_FORECAST = DAY4_FORECAST;
    this.DAY4_TEMPERATURE_HIGH = DAY4_TEMPERATURE_HIGH;
    this.DAY4_TEMPERATURE_LOW = DAY4_TEMPERATURE_LOW;
    this.DAY4_TEMPERATURE_UNIT = DAY4_TEMPERATURE_UNIT;
    this.DAY4_RELATIVE_HUMIDITY_HIGH = DAY4_RELATIVE_HUMIDITY_HIGH;
    this.DAY4_RELATIVE_HUMIDITY_LOW = DAY4_RELATIVE_HUMIDITY_LOW;
    this.DAY4_RELATIVE_HUMIDITY_UNIT = DAY4_RELATIVE_HUMIDITY_UNIT;
    this.DAY4_WIND_DIRECTION = DAY4_WIND_DIRECTION;
    this.DAY4_WIND_SPEED = DAY4_WIND_SPEED;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structNEA4DaysOutlook {");
    _ret.append("\n");
    _ret.append("long FORECAST_DATETIME=");
    _ret.append(FORECAST_DATETIME);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1=");
    _ret.append(DAY1 != null?'\"' + DAY1 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1_FORECAST_TEXT=");
    _ret.append(DAY1_FORECAST_TEXT != null?'\"' + DAY1_FORECAST_TEXT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1_FORECAST=");
    _ret.append(DAY1_FORECAST != null?'\"' + DAY1_FORECAST + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY1_TEMPERATURE_HIGH=");
    _ret.append(DAY1_TEMPERATURE_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY1_TEMPERATURE_LOW=");
    _ret.append(DAY1_TEMPERATURE_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1_TEMPERATURE_UNIT=");
    _ret.append(DAY1_TEMPERATURE_UNIT != null?'\"' + DAY1_TEMPERATURE_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY1_RELATIVE_HUMIDITY_HIGH=");
    _ret.append(DAY1_RELATIVE_HUMIDITY_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY1_RELATIVE_HUMIDITY_LOW=");
    _ret.append(DAY1_RELATIVE_HUMIDITY_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1_RELATIVE_HUMIDITY_UNIT=");
    _ret.append(DAY1_RELATIVE_HUMIDITY_UNIT != null?'\"' + DAY1_RELATIVE_HUMIDITY_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1_WIND_DIRECTION=");
    _ret.append(DAY1_WIND_DIRECTION != null?'\"' + DAY1_WIND_DIRECTION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY1_WIND_SPEED=");
    _ret.append(DAY1_WIND_SPEED != null?'\"' + DAY1_WIND_SPEED + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2=");
    _ret.append(DAY2 != null?'\"' + DAY2 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2_FORECAST_TEXT=");
    _ret.append(DAY2_FORECAST_TEXT != null?'\"' + DAY2_FORECAST_TEXT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2_FORECAST=");
    _ret.append(DAY2_FORECAST != null?'\"' + DAY2_FORECAST + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY2_TEMPERATURE_HIGH=");
    _ret.append(DAY2_TEMPERATURE_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY2_TEMPERATURE_LOW=");
    _ret.append(DAY2_TEMPERATURE_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2_TEMPERATURE_UNIT=");
    _ret.append(DAY2_TEMPERATURE_UNIT != null?'\"' + DAY2_TEMPERATURE_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY2_RELATIVE_HUMIDITY_HIGH=");
    _ret.append(DAY2_RELATIVE_HUMIDITY_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY2_RELATIVE_HUMIDITY_LOW=");
    _ret.append(DAY2_RELATIVE_HUMIDITY_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2_RELATIVE_HUMIDITY_UNIT=");
    _ret.append(DAY2_RELATIVE_HUMIDITY_UNIT != null?'\"' + DAY2_RELATIVE_HUMIDITY_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2_WIND_DIRECTION=");
    _ret.append(DAY2_WIND_DIRECTION != null?'\"' + DAY2_WIND_DIRECTION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY2_WIND_SPEED=");
    _ret.append(DAY2_WIND_SPEED != null?'\"' + DAY2_WIND_SPEED + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3=");
    _ret.append(DAY3 != null?'\"' + DAY3 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3_FORECAST_TEXT=");
    _ret.append(DAY3_FORECAST_TEXT != null?'\"' + DAY3_FORECAST_TEXT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3_FORECAST=");
    _ret.append(DAY3_FORECAST != null?'\"' + DAY3_FORECAST + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY3_TEMPERATURE_HIGH=");
    _ret.append(DAY3_TEMPERATURE_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY3_TEMPERATURE_LOW=");
    _ret.append(DAY3_TEMPERATURE_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3_TEMPERATURE_UNIT=");
    _ret.append(DAY3_TEMPERATURE_UNIT != null?'\"' + DAY3_TEMPERATURE_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY3_RELATIVE_HUMIDITY_HIGH=");
    _ret.append(DAY3_RELATIVE_HUMIDITY_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY3_RELATIVE_HUMIDITY_LOW=");
    _ret.append(DAY3_RELATIVE_HUMIDITY_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3_RELATIVE_HUMIDITY_UNIT=");
    _ret.append(DAY3_RELATIVE_HUMIDITY_UNIT != null?'\"' + DAY3_RELATIVE_HUMIDITY_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3_WIND_DIRECTION=");
    _ret.append(DAY3_WIND_DIRECTION != null?'\"' + DAY3_WIND_DIRECTION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY3_WIND_SPEED=");
    _ret.append(DAY3_WIND_SPEED != null?'\"' + DAY3_WIND_SPEED + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4=");
    _ret.append(DAY4 != null?'\"' + DAY4 + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4_FORECAST_TEXT=");
    _ret.append(DAY4_FORECAST_TEXT != null?'\"' + DAY4_FORECAST_TEXT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4_FORECAST=");
    _ret.append(DAY4_FORECAST != null?'\"' + DAY4_FORECAST + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY4_TEMPERATURE_HIGH=");
    _ret.append(DAY4_TEMPERATURE_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY4_TEMPERATURE_LOW=");
    _ret.append(DAY4_TEMPERATURE_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4_TEMPERATURE_UNIT=");
    _ret.append(DAY4_TEMPERATURE_UNIT != null?'\"' + DAY4_TEMPERATURE_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("float DAY4_RELATIVE_HUMIDITY_HIGH=");
    _ret.append(DAY4_RELATIVE_HUMIDITY_HIGH);
    _ret.append(",\n");
    _ret.append("float DAY4_RELATIVE_HUMIDITY_LOW=");
    _ret.append(DAY4_RELATIVE_HUMIDITY_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4_RELATIVE_HUMIDITY_UNIT=");
    _ret.append(DAY4_RELATIVE_HUMIDITY_UNIT != null?'\"' + DAY4_RELATIVE_HUMIDITY_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4_WIND_DIRECTION=");
    _ret.append(DAY4_WIND_DIRECTION != null?'\"' + DAY4_WIND_DIRECTION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DAY4_WIND_SPEED=");
    _ret.append(DAY4_WIND_SPEED != null?'\"' + DAY4_WIND_SPEED + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structNEA4DaysOutlook) {
      final itransport.structNEA4DaysOutlook obj = (itransport.structNEA4DaysOutlook)o;
      boolean res = true;
      do {
        res = this.FORECAST_DATETIME == obj.FORECAST_DATETIME;
        if (!res) break;
        res = this.DAY1 == obj.DAY1 ||
         (this.DAY1 != null && obj.DAY1 != null && this.DAY1.equals(obj.DAY1));
        if (!res) break;
        res = this.DAY1_FORECAST_TEXT == obj.DAY1_FORECAST_TEXT ||
         (this.DAY1_FORECAST_TEXT != null && obj.DAY1_FORECAST_TEXT != null && this.DAY1_FORECAST_TEXT.equals(obj.DAY1_FORECAST_TEXT));
        if (!res) break;
        res = this.DAY1_FORECAST == obj.DAY1_FORECAST ||
         (this.DAY1_FORECAST != null && obj.DAY1_FORECAST != null && this.DAY1_FORECAST.equals(obj.DAY1_FORECAST));
        if (!res) break;
        res = this.DAY1_TEMPERATURE_HIGH == obj.DAY1_TEMPERATURE_HIGH;
        if (!res) break;
        res = this.DAY1_TEMPERATURE_LOW == obj.DAY1_TEMPERATURE_LOW;
        if (!res) break;
        res = this.DAY1_TEMPERATURE_UNIT == obj.DAY1_TEMPERATURE_UNIT ||
         (this.DAY1_TEMPERATURE_UNIT != null && obj.DAY1_TEMPERATURE_UNIT != null && this.DAY1_TEMPERATURE_UNIT.equals(obj.DAY1_TEMPERATURE_UNIT));
        if (!res) break;
        res = this.DAY1_RELATIVE_HUMIDITY_HIGH == obj.DAY1_RELATIVE_HUMIDITY_HIGH;
        if (!res) break;
        res = this.DAY1_RELATIVE_HUMIDITY_LOW == obj.DAY1_RELATIVE_HUMIDITY_LOW;
        if (!res) break;
        res = this.DAY1_RELATIVE_HUMIDITY_UNIT == obj.DAY1_RELATIVE_HUMIDITY_UNIT ||
         (this.DAY1_RELATIVE_HUMIDITY_UNIT != null && obj.DAY1_RELATIVE_HUMIDITY_UNIT != null && this.DAY1_RELATIVE_HUMIDITY_UNIT.equals(obj.DAY1_RELATIVE_HUMIDITY_UNIT));
        if (!res) break;
        res = this.DAY1_WIND_DIRECTION == obj.DAY1_WIND_DIRECTION ||
         (this.DAY1_WIND_DIRECTION != null && obj.DAY1_WIND_DIRECTION != null && this.DAY1_WIND_DIRECTION.equals(obj.DAY1_WIND_DIRECTION));
        if (!res) break;
        res = this.DAY1_WIND_SPEED == obj.DAY1_WIND_SPEED ||
         (this.DAY1_WIND_SPEED != null && obj.DAY1_WIND_SPEED != null && this.DAY1_WIND_SPEED.equals(obj.DAY1_WIND_SPEED));
        if (!res) break;
        res = this.DAY2 == obj.DAY2 ||
         (this.DAY2 != null && obj.DAY2 != null && this.DAY2.equals(obj.DAY2));
        if (!res) break;
        res = this.DAY2_FORECAST_TEXT == obj.DAY2_FORECAST_TEXT ||
         (this.DAY2_FORECAST_TEXT != null && obj.DAY2_FORECAST_TEXT != null && this.DAY2_FORECAST_TEXT.equals(obj.DAY2_FORECAST_TEXT));
        if (!res) break;
        res = this.DAY2_FORECAST == obj.DAY2_FORECAST ||
         (this.DAY2_FORECAST != null && obj.DAY2_FORECAST != null && this.DAY2_FORECAST.equals(obj.DAY2_FORECAST));
        if (!res) break;
        res = this.DAY2_TEMPERATURE_HIGH == obj.DAY2_TEMPERATURE_HIGH;
        if (!res) break;
        res = this.DAY2_TEMPERATURE_LOW == obj.DAY2_TEMPERATURE_LOW;
        if (!res) break;
        res = this.DAY2_TEMPERATURE_UNIT == obj.DAY2_TEMPERATURE_UNIT ||
         (this.DAY2_TEMPERATURE_UNIT != null && obj.DAY2_TEMPERATURE_UNIT != null && this.DAY2_TEMPERATURE_UNIT.equals(obj.DAY2_TEMPERATURE_UNIT));
        if (!res) break;
        res = this.DAY2_RELATIVE_HUMIDITY_HIGH == obj.DAY2_RELATIVE_HUMIDITY_HIGH;
        if (!res) break;
        res = this.DAY2_RELATIVE_HUMIDITY_LOW == obj.DAY2_RELATIVE_HUMIDITY_LOW;
        if (!res) break;
        res = this.DAY2_RELATIVE_HUMIDITY_UNIT == obj.DAY2_RELATIVE_HUMIDITY_UNIT ||
         (this.DAY2_RELATIVE_HUMIDITY_UNIT != null && obj.DAY2_RELATIVE_HUMIDITY_UNIT != null && this.DAY2_RELATIVE_HUMIDITY_UNIT.equals(obj.DAY2_RELATIVE_HUMIDITY_UNIT));
        if (!res) break;
        res = this.DAY2_WIND_DIRECTION == obj.DAY2_WIND_DIRECTION ||
         (this.DAY2_WIND_DIRECTION != null && obj.DAY2_WIND_DIRECTION != null && this.DAY2_WIND_DIRECTION.equals(obj.DAY2_WIND_DIRECTION));
        if (!res) break;
        res = this.DAY2_WIND_SPEED == obj.DAY2_WIND_SPEED ||
         (this.DAY2_WIND_SPEED != null && obj.DAY2_WIND_SPEED != null && this.DAY2_WIND_SPEED.equals(obj.DAY2_WIND_SPEED));
        if (!res) break;
        res = this.DAY3 == obj.DAY3 ||
         (this.DAY3 != null && obj.DAY3 != null && this.DAY3.equals(obj.DAY3));
        if (!res) break;
        res = this.DAY3_FORECAST_TEXT == obj.DAY3_FORECAST_TEXT ||
         (this.DAY3_FORECAST_TEXT != null && obj.DAY3_FORECAST_TEXT != null && this.DAY3_FORECAST_TEXT.equals(obj.DAY3_FORECAST_TEXT));
        if (!res) break;
        res = this.DAY3_FORECAST == obj.DAY3_FORECAST ||
         (this.DAY3_FORECAST != null && obj.DAY3_FORECAST != null && this.DAY3_FORECAST.equals(obj.DAY3_FORECAST));
        if (!res) break;
        res = this.DAY3_TEMPERATURE_HIGH == obj.DAY3_TEMPERATURE_HIGH;
        if (!res) break;
        res = this.DAY3_TEMPERATURE_LOW == obj.DAY3_TEMPERATURE_LOW;
        if (!res) break;
        res = this.DAY3_TEMPERATURE_UNIT == obj.DAY3_TEMPERATURE_UNIT ||
         (this.DAY3_TEMPERATURE_UNIT != null && obj.DAY3_TEMPERATURE_UNIT != null && this.DAY3_TEMPERATURE_UNIT.equals(obj.DAY3_TEMPERATURE_UNIT));
        if (!res) break;
        res = this.DAY3_RELATIVE_HUMIDITY_HIGH == obj.DAY3_RELATIVE_HUMIDITY_HIGH;
        if (!res) break;
        res = this.DAY3_RELATIVE_HUMIDITY_LOW == obj.DAY3_RELATIVE_HUMIDITY_LOW;
        if (!res) break;
        res = this.DAY3_RELATIVE_HUMIDITY_UNIT == obj.DAY3_RELATIVE_HUMIDITY_UNIT ||
         (this.DAY3_RELATIVE_HUMIDITY_UNIT != null && obj.DAY3_RELATIVE_HUMIDITY_UNIT != null && this.DAY3_RELATIVE_HUMIDITY_UNIT.equals(obj.DAY3_RELATIVE_HUMIDITY_UNIT));
        if (!res) break;
        res = this.DAY3_WIND_DIRECTION == obj.DAY3_WIND_DIRECTION ||
         (this.DAY3_WIND_DIRECTION != null && obj.DAY3_WIND_DIRECTION != null && this.DAY3_WIND_DIRECTION.equals(obj.DAY3_WIND_DIRECTION));
        if (!res) break;
        res = this.DAY3_WIND_SPEED == obj.DAY3_WIND_SPEED ||
         (this.DAY3_WIND_SPEED != null && obj.DAY3_WIND_SPEED != null && this.DAY3_WIND_SPEED.equals(obj.DAY3_WIND_SPEED));
        if (!res) break;
        res = this.DAY4 == obj.DAY4 ||
         (this.DAY4 != null && obj.DAY4 != null && this.DAY4.equals(obj.DAY4));
        if (!res) break;
        res = this.DAY4_FORECAST_TEXT == obj.DAY4_FORECAST_TEXT ||
         (this.DAY4_FORECAST_TEXT != null && obj.DAY4_FORECAST_TEXT != null && this.DAY4_FORECAST_TEXT.equals(obj.DAY4_FORECAST_TEXT));
        if (!res) break;
        res = this.DAY4_FORECAST == obj.DAY4_FORECAST ||
         (this.DAY4_FORECAST != null && obj.DAY4_FORECAST != null && this.DAY4_FORECAST.equals(obj.DAY4_FORECAST));
        if (!res) break;
        res = this.DAY4_TEMPERATURE_HIGH == obj.DAY4_TEMPERATURE_HIGH;
        if (!res) break;
        res = this.DAY4_TEMPERATURE_LOW == obj.DAY4_TEMPERATURE_LOW;
        if (!res) break;
        res = this.DAY4_TEMPERATURE_UNIT == obj.DAY4_TEMPERATURE_UNIT ||
         (this.DAY4_TEMPERATURE_UNIT != null && obj.DAY4_TEMPERATURE_UNIT != null && this.DAY4_TEMPERATURE_UNIT.equals(obj.DAY4_TEMPERATURE_UNIT));
        if (!res) break;
        res = this.DAY4_RELATIVE_HUMIDITY_HIGH == obj.DAY4_RELATIVE_HUMIDITY_HIGH;
        if (!res) break;
        res = this.DAY4_RELATIVE_HUMIDITY_LOW == obj.DAY4_RELATIVE_HUMIDITY_LOW;
        if (!res) break;
        res = this.DAY4_RELATIVE_HUMIDITY_UNIT == obj.DAY4_RELATIVE_HUMIDITY_UNIT ||
         (this.DAY4_RELATIVE_HUMIDITY_UNIT != null && obj.DAY4_RELATIVE_HUMIDITY_UNIT != null && this.DAY4_RELATIVE_HUMIDITY_UNIT.equals(obj.DAY4_RELATIVE_HUMIDITY_UNIT));
        if (!res) break;
        res = this.DAY4_WIND_DIRECTION == obj.DAY4_WIND_DIRECTION ||
         (this.DAY4_WIND_DIRECTION != null && obj.DAY4_WIND_DIRECTION != null && this.DAY4_WIND_DIRECTION.equals(obj.DAY4_WIND_DIRECTION));
        if (!res) break;
        res = this.DAY4_WIND_SPEED == obj.DAY4_WIND_SPEED ||
         (this.DAY4_WIND_SPEED != null && obj.DAY4_WIND_SPEED != null && this.DAY4_WIND_SPEED.equals(obj.DAY4_WIND_SPEED));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
