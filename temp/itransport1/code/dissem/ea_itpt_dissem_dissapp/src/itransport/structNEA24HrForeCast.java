package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/Users/tphang/Documents/itpt_workspace/OIM_main/ea_itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEA24HrForeCast
 * <li> <b>Repository Id</b> IDL:itransport/structNEA24HrForeCast:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEA24HrForeCast {
  ...
};
 * </pre>
 */
public final class structNEA24HrForeCast implements org.omg.CORBA.portable.IDLEntity {
  
  public long FORECAST_DATETIME;
  
  public float TEMPERATURE_HIGH;
  
  public float TEMPERATURE_LOW;
  
  public java.lang.String TEMPERATURE_UNIT;
  
  public float RELATIVE_HUMIDITY_HIGH;
  
  public float RELATIVE_HUMIDITY_LOW;
  
  public java.lang.String RELATIVE_HUMIDITY_UNIT;
  
  public java.lang.String WIND_DIRECTION;
  
  public java.lang.String WIND_SPEED;
  
  public java.lang.String FORECAST_WHOLE_SINGPAORE;
  
  public java.lang.String FORECAST_TEXT;
  
  public java.lang.String FORECAST_PAST;
  
  public java.lang.String NIGHT_PERIOD;
  
  public java.lang.String NIGHT_WF_EAST;
  
  public java.lang.String NIGHT_WF_WEST;
  
  public java.lang.String NIGHT_WF_NORTH;
  
  public java.lang.String NIGHT_WF_SOUTH;
  
  public java.lang.String NIGHT_WF_CENTRAL;
  
  public java.lang.String MORNING_PERIOD;
  
  public java.lang.String MORNING_WF_EAST;
  
  public java.lang.String MORNING_WF_WEST;
  
  public java.lang.String MORNING_WF_NORTH;
  
  public java.lang.String MORNING_WF_SOUTH;
  
  public java.lang.String MORNING_WF_CENTRAL;
  
  public java.lang.String AFTERNOON_WF_PERIOD;
  
  public java.lang.String AFTERNOON_WF_EAST;
  
  public java.lang.String AFTERNOON_WF_WEST;
  
  public java.lang.String AFTERNOON_WF_NORTH;
  
  public java.lang.String AFTERNOON_WF_SOUTH;
  
  public java.lang.String AFTERNOON_WF_CENTRAL;
  
  public java.lang.String NEXT_NIGHT_WF_PERIOD;
  
  public java.lang.String NEXT_NIGHT_WF_EAST;
  
  public java.lang.String NEXT_NIGHT_WF_WEST;
  
  public java.lang.String NEXT_NIGHT_WF_NORTH;
  
  public java.lang.String NEXT_NIGHT_WF_SOUTH;
  
  public java.lang.String NEXT_NIGHT_WF_CENTRAL;

  public structNEA24HrForeCast () {
    TEMPERATURE_UNIT = "";
    RELATIVE_HUMIDITY_UNIT = "";
    WIND_DIRECTION = "";
    WIND_SPEED = "";
    FORECAST_WHOLE_SINGPAORE = "";
    FORECAST_TEXT = "";
    FORECAST_PAST = "";
    NIGHT_PERIOD = "";
    NIGHT_WF_EAST = "";
    NIGHT_WF_WEST = "";
    NIGHT_WF_NORTH = "";
    NIGHT_WF_SOUTH = "";
    NIGHT_WF_CENTRAL = "";
    MORNING_PERIOD = "";
    MORNING_WF_EAST = "";
    MORNING_WF_WEST = "";
    MORNING_WF_NORTH = "";
    MORNING_WF_SOUTH = "";
    MORNING_WF_CENTRAL = "";
    AFTERNOON_WF_PERIOD = "";
    AFTERNOON_WF_EAST = "";
    AFTERNOON_WF_WEST = "";
    AFTERNOON_WF_NORTH = "";
    AFTERNOON_WF_SOUTH = "";
    AFTERNOON_WF_CENTRAL = "";
    NEXT_NIGHT_WF_PERIOD = "";
    NEXT_NIGHT_WF_EAST = "";
    NEXT_NIGHT_WF_WEST = "";
    NEXT_NIGHT_WF_NORTH = "";
    NEXT_NIGHT_WF_SOUTH = "";
    NEXT_NIGHT_WF_CENTRAL = "";
  }

  public structNEA24HrForeCast (final long FORECAST_DATETIME, 
                                final float TEMPERATURE_HIGH, 
                                final float TEMPERATURE_LOW, 
                                final java.lang.String TEMPERATURE_UNIT, 
                                final float RELATIVE_HUMIDITY_HIGH, 
                                final float RELATIVE_HUMIDITY_LOW, 
                                final java.lang.String RELATIVE_HUMIDITY_UNIT, 
                                final java.lang.String WIND_DIRECTION, 
                                final java.lang.String WIND_SPEED, 
                                final java.lang.String FORECAST_WHOLE_SINGPAORE, 
                                final java.lang.String FORECAST_TEXT, 
                                final java.lang.String FORECAST_PAST, 
                                final java.lang.String NIGHT_PERIOD, 
                                final java.lang.String NIGHT_WF_EAST, 
                                final java.lang.String NIGHT_WF_WEST, 
                                final java.lang.String NIGHT_WF_NORTH, 
                                final java.lang.String NIGHT_WF_SOUTH, 
                                final java.lang.String NIGHT_WF_CENTRAL, 
                                final java.lang.String MORNING_PERIOD, 
                                final java.lang.String MORNING_WF_EAST, 
                                final java.lang.String MORNING_WF_WEST, 
                                final java.lang.String MORNING_WF_NORTH, 
                                final java.lang.String MORNING_WF_SOUTH, 
                                final java.lang.String MORNING_WF_CENTRAL, 
                                final java.lang.String AFTERNOON_WF_PERIOD, 
                                final java.lang.String AFTERNOON_WF_EAST, 
                                final java.lang.String AFTERNOON_WF_WEST, 
                                final java.lang.String AFTERNOON_WF_NORTH, 
                                final java.lang.String AFTERNOON_WF_SOUTH, 
                                final java.lang.String AFTERNOON_WF_CENTRAL, 
                                final java.lang.String NEXT_NIGHT_WF_PERIOD, 
                                final java.lang.String NEXT_NIGHT_WF_EAST, 
                                final java.lang.String NEXT_NIGHT_WF_WEST, 
                                final java.lang.String NEXT_NIGHT_WF_NORTH, 
                                final java.lang.String NEXT_NIGHT_WF_SOUTH, 
                                final java.lang.String NEXT_NIGHT_WF_CENTRAL) {
    this.FORECAST_DATETIME = FORECAST_DATETIME;
    this.TEMPERATURE_HIGH = TEMPERATURE_HIGH;
    this.TEMPERATURE_LOW = TEMPERATURE_LOW;
    this.TEMPERATURE_UNIT = TEMPERATURE_UNIT;
    this.RELATIVE_HUMIDITY_HIGH = RELATIVE_HUMIDITY_HIGH;
    this.RELATIVE_HUMIDITY_LOW = RELATIVE_HUMIDITY_LOW;
    this.RELATIVE_HUMIDITY_UNIT = RELATIVE_HUMIDITY_UNIT;
    this.WIND_DIRECTION = WIND_DIRECTION;
    this.WIND_SPEED = WIND_SPEED;
    this.FORECAST_WHOLE_SINGPAORE = FORECAST_WHOLE_SINGPAORE;
    this.FORECAST_TEXT = FORECAST_TEXT;
    this.FORECAST_PAST = FORECAST_PAST;
    this.NIGHT_PERIOD = NIGHT_PERIOD;
    this.NIGHT_WF_EAST = NIGHT_WF_EAST;
    this.NIGHT_WF_WEST = NIGHT_WF_WEST;
    this.NIGHT_WF_NORTH = NIGHT_WF_NORTH;
    this.NIGHT_WF_SOUTH = NIGHT_WF_SOUTH;
    this.NIGHT_WF_CENTRAL = NIGHT_WF_CENTRAL;
    this.MORNING_PERIOD = MORNING_PERIOD;
    this.MORNING_WF_EAST = MORNING_WF_EAST;
    this.MORNING_WF_WEST = MORNING_WF_WEST;
    this.MORNING_WF_NORTH = MORNING_WF_NORTH;
    this.MORNING_WF_SOUTH = MORNING_WF_SOUTH;
    this.MORNING_WF_CENTRAL = MORNING_WF_CENTRAL;
    this.AFTERNOON_WF_PERIOD = AFTERNOON_WF_PERIOD;
    this.AFTERNOON_WF_EAST = AFTERNOON_WF_EAST;
    this.AFTERNOON_WF_WEST = AFTERNOON_WF_WEST;
    this.AFTERNOON_WF_NORTH = AFTERNOON_WF_NORTH;
    this.AFTERNOON_WF_SOUTH = AFTERNOON_WF_SOUTH;
    this.AFTERNOON_WF_CENTRAL = AFTERNOON_WF_CENTRAL;
    this.NEXT_NIGHT_WF_PERIOD = NEXT_NIGHT_WF_PERIOD;
    this.NEXT_NIGHT_WF_EAST = NEXT_NIGHT_WF_EAST;
    this.NEXT_NIGHT_WF_WEST = NEXT_NIGHT_WF_WEST;
    this.NEXT_NIGHT_WF_NORTH = NEXT_NIGHT_WF_NORTH;
    this.NEXT_NIGHT_WF_SOUTH = NEXT_NIGHT_WF_SOUTH;
    this.NEXT_NIGHT_WF_CENTRAL = NEXT_NIGHT_WF_CENTRAL;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structNEA24HrForeCast {");
    _ret.append("\n");
    _ret.append("long FORECAST_DATETIME=");
    _ret.append(FORECAST_DATETIME);
    _ret.append(",\n");
    _ret.append("float TEMPERATURE_HIGH=");
    _ret.append(TEMPERATURE_HIGH);
    _ret.append(",\n");
    _ret.append("float TEMPERATURE_LOW=");
    _ret.append(TEMPERATURE_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String TEMPERATURE_UNIT=");
    _ret.append(TEMPERATURE_UNIT != null?'\"' + TEMPERATURE_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("float RELATIVE_HUMIDITY_HIGH=");
    _ret.append(RELATIVE_HUMIDITY_HIGH);
    _ret.append(",\n");
    _ret.append("float RELATIVE_HUMIDITY_LOW=");
    _ret.append(RELATIVE_HUMIDITY_LOW);
    _ret.append(",\n");
    _ret.append("java.lang.String RELATIVE_HUMIDITY_UNIT=");
    _ret.append(RELATIVE_HUMIDITY_UNIT != null?'\"' + RELATIVE_HUMIDITY_UNIT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String WIND_DIRECTION=");
    _ret.append(WIND_DIRECTION != null?'\"' + WIND_DIRECTION + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String WIND_SPEED=");
    _ret.append(WIND_SPEED != null?'\"' + WIND_SPEED + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FORECAST_WHOLE_SINGPAORE=");
    _ret.append(FORECAST_WHOLE_SINGPAORE != null?'\"' + FORECAST_WHOLE_SINGPAORE + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FORECAST_TEXT=");
    _ret.append(FORECAST_TEXT != null?'\"' + FORECAST_TEXT + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FORECAST_PAST=");
    _ret.append(FORECAST_PAST != null?'\"' + FORECAST_PAST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NIGHT_PERIOD=");
    _ret.append(NIGHT_PERIOD != null?'\"' + NIGHT_PERIOD + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NIGHT_WF_EAST=");
    _ret.append(NIGHT_WF_EAST != null?'\"' + NIGHT_WF_EAST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NIGHT_WF_WEST=");
    _ret.append(NIGHT_WF_WEST != null?'\"' + NIGHT_WF_WEST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NIGHT_WF_NORTH=");
    _ret.append(NIGHT_WF_NORTH != null?'\"' + NIGHT_WF_NORTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NIGHT_WF_SOUTH=");
    _ret.append(NIGHT_WF_SOUTH != null?'\"' + NIGHT_WF_SOUTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NIGHT_WF_CENTRAL=");
    _ret.append(NIGHT_WF_CENTRAL != null?'\"' + NIGHT_WF_CENTRAL + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String MORNING_PERIOD=");
    _ret.append(MORNING_PERIOD != null?'\"' + MORNING_PERIOD + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String MORNING_WF_EAST=");
    _ret.append(MORNING_WF_EAST != null?'\"' + MORNING_WF_EAST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String MORNING_WF_WEST=");
    _ret.append(MORNING_WF_WEST != null?'\"' + MORNING_WF_WEST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String MORNING_WF_NORTH=");
    _ret.append(MORNING_WF_NORTH != null?'\"' + MORNING_WF_NORTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String MORNING_WF_SOUTH=");
    _ret.append(MORNING_WF_SOUTH != null?'\"' + MORNING_WF_SOUTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String MORNING_WF_CENTRAL=");
    _ret.append(MORNING_WF_CENTRAL != null?'\"' + MORNING_WF_CENTRAL + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AFTERNOON_WF_PERIOD=");
    _ret.append(AFTERNOON_WF_PERIOD != null?'\"' + AFTERNOON_WF_PERIOD + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AFTERNOON_WF_EAST=");
    _ret.append(AFTERNOON_WF_EAST != null?'\"' + AFTERNOON_WF_EAST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AFTERNOON_WF_WEST=");
    _ret.append(AFTERNOON_WF_WEST != null?'\"' + AFTERNOON_WF_WEST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AFTERNOON_WF_NORTH=");
    _ret.append(AFTERNOON_WF_NORTH != null?'\"' + AFTERNOON_WF_NORTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AFTERNOON_WF_SOUTH=");
    _ret.append(AFTERNOON_WF_SOUTH != null?'\"' + AFTERNOON_WF_SOUTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String AFTERNOON_WF_CENTRAL=");
    _ret.append(AFTERNOON_WF_CENTRAL != null?'\"' + AFTERNOON_WF_CENTRAL + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NEXT_NIGHT_WF_PERIOD=");
    _ret.append(NEXT_NIGHT_WF_PERIOD != null?'\"' + NEXT_NIGHT_WF_PERIOD + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NEXT_NIGHT_WF_EAST=");
    _ret.append(NEXT_NIGHT_WF_EAST != null?'\"' + NEXT_NIGHT_WF_EAST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NEXT_NIGHT_WF_WEST=");
    _ret.append(NEXT_NIGHT_WF_WEST != null?'\"' + NEXT_NIGHT_WF_WEST + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NEXT_NIGHT_WF_NORTH=");
    _ret.append(NEXT_NIGHT_WF_NORTH != null?'\"' + NEXT_NIGHT_WF_NORTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NEXT_NIGHT_WF_SOUTH=");
    _ret.append(NEXT_NIGHT_WF_SOUTH != null?'\"' + NEXT_NIGHT_WF_SOUTH + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String NEXT_NIGHT_WF_CENTRAL=");
    _ret.append(NEXT_NIGHT_WF_CENTRAL != null?'\"' + NEXT_NIGHT_WF_CENTRAL + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structNEA24HrForeCast) {
      final itransport.structNEA24HrForeCast obj = (itransport.structNEA24HrForeCast)o;
      boolean res = true;
      do {
        res = this.FORECAST_DATETIME == obj.FORECAST_DATETIME;
        if (!res) break;
        res = this.TEMPERATURE_HIGH == obj.TEMPERATURE_HIGH;
        if (!res) break;
        res = this.TEMPERATURE_LOW == obj.TEMPERATURE_LOW;
        if (!res) break;
        res = this.TEMPERATURE_UNIT == obj.TEMPERATURE_UNIT ||
         (this.TEMPERATURE_UNIT != null && obj.TEMPERATURE_UNIT != null && this.TEMPERATURE_UNIT.equals(obj.TEMPERATURE_UNIT));
        if (!res) break;
        res = this.RELATIVE_HUMIDITY_HIGH == obj.RELATIVE_HUMIDITY_HIGH;
        if (!res) break;
        res = this.RELATIVE_HUMIDITY_LOW == obj.RELATIVE_HUMIDITY_LOW;
        if (!res) break;
        res = this.RELATIVE_HUMIDITY_UNIT == obj.RELATIVE_HUMIDITY_UNIT ||
         (this.RELATIVE_HUMIDITY_UNIT != null && obj.RELATIVE_HUMIDITY_UNIT != null && this.RELATIVE_HUMIDITY_UNIT.equals(obj.RELATIVE_HUMIDITY_UNIT));
        if (!res) break;
        res = this.WIND_DIRECTION == obj.WIND_DIRECTION ||
         (this.WIND_DIRECTION != null && obj.WIND_DIRECTION != null && this.WIND_DIRECTION.equals(obj.WIND_DIRECTION));
        if (!res) break;
        res = this.WIND_SPEED == obj.WIND_SPEED ||
         (this.WIND_SPEED != null && obj.WIND_SPEED != null && this.WIND_SPEED.equals(obj.WIND_SPEED));
        if (!res) break;
        res = this.FORECAST_WHOLE_SINGPAORE == obj.FORECAST_WHOLE_SINGPAORE ||
         (this.FORECAST_WHOLE_SINGPAORE != null && obj.FORECAST_WHOLE_SINGPAORE != null && this.FORECAST_WHOLE_SINGPAORE.equals(obj.FORECAST_WHOLE_SINGPAORE));
        if (!res) break;
        res = this.FORECAST_TEXT == obj.FORECAST_TEXT ||
         (this.FORECAST_TEXT != null && obj.FORECAST_TEXT != null && this.FORECAST_TEXT.equals(obj.FORECAST_TEXT));
        if (!res) break;
        res = this.FORECAST_PAST == obj.FORECAST_PAST ||
         (this.FORECAST_PAST != null && obj.FORECAST_PAST != null && this.FORECAST_PAST.equals(obj.FORECAST_PAST));
        if (!res) break;
        res = this.NIGHT_PERIOD == obj.NIGHT_PERIOD ||
         (this.NIGHT_PERIOD != null && obj.NIGHT_PERIOD != null && this.NIGHT_PERIOD.equals(obj.NIGHT_PERIOD));
        if (!res) break;
        res = this.NIGHT_WF_EAST == obj.NIGHT_WF_EAST ||
         (this.NIGHT_WF_EAST != null && obj.NIGHT_WF_EAST != null && this.NIGHT_WF_EAST.equals(obj.NIGHT_WF_EAST));
        if (!res) break;
        res = this.NIGHT_WF_WEST == obj.NIGHT_WF_WEST ||
         (this.NIGHT_WF_WEST != null && obj.NIGHT_WF_WEST != null && this.NIGHT_WF_WEST.equals(obj.NIGHT_WF_WEST));
        if (!res) break;
        res = this.NIGHT_WF_NORTH == obj.NIGHT_WF_NORTH ||
         (this.NIGHT_WF_NORTH != null && obj.NIGHT_WF_NORTH != null && this.NIGHT_WF_NORTH.equals(obj.NIGHT_WF_NORTH));
        if (!res) break;
        res = this.NIGHT_WF_SOUTH == obj.NIGHT_WF_SOUTH ||
         (this.NIGHT_WF_SOUTH != null && obj.NIGHT_WF_SOUTH != null && this.NIGHT_WF_SOUTH.equals(obj.NIGHT_WF_SOUTH));
        if (!res) break;
        res = this.NIGHT_WF_CENTRAL == obj.NIGHT_WF_CENTRAL ||
         (this.NIGHT_WF_CENTRAL != null && obj.NIGHT_WF_CENTRAL != null && this.NIGHT_WF_CENTRAL.equals(obj.NIGHT_WF_CENTRAL));
        if (!res) break;
        res = this.MORNING_PERIOD == obj.MORNING_PERIOD ||
         (this.MORNING_PERIOD != null && obj.MORNING_PERIOD != null && this.MORNING_PERIOD.equals(obj.MORNING_PERIOD));
        if (!res) break;
        res = this.MORNING_WF_EAST == obj.MORNING_WF_EAST ||
         (this.MORNING_WF_EAST != null && obj.MORNING_WF_EAST != null && this.MORNING_WF_EAST.equals(obj.MORNING_WF_EAST));
        if (!res) break;
        res = this.MORNING_WF_WEST == obj.MORNING_WF_WEST ||
         (this.MORNING_WF_WEST != null && obj.MORNING_WF_WEST != null && this.MORNING_WF_WEST.equals(obj.MORNING_WF_WEST));
        if (!res) break;
        res = this.MORNING_WF_NORTH == obj.MORNING_WF_NORTH ||
         (this.MORNING_WF_NORTH != null && obj.MORNING_WF_NORTH != null && this.MORNING_WF_NORTH.equals(obj.MORNING_WF_NORTH));
        if (!res) break;
        res = this.MORNING_WF_SOUTH == obj.MORNING_WF_SOUTH ||
         (this.MORNING_WF_SOUTH != null && obj.MORNING_WF_SOUTH != null && this.MORNING_WF_SOUTH.equals(obj.MORNING_WF_SOUTH));
        if (!res) break;
        res = this.MORNING_WF_CENTRAL == obj.MORNING_WF_CENTRAL ||
         (this.MORNING_WF_CENTRAL != null && obj.MORNING_WF_CENTRAL != null && this.MORNING_WF_CENTRAL.equals(obj.MORNING_WF_CENTRAL));
        if (!res) break;
        res = this.AFTERNOON_WF_PERIOD == obj.AFTERNOON_WF_PERIOD ||
         (this.AFTERNOON_WF_PERIOD != null && obj.AFTERNOON_WF_PERIOD != null && this.AFTERNOON_WF_PERIOD.equals(obj.AFTERNOON_WF_PERIOD));
        if (!res) break;
        res = this.AFTERNOON_WF_EAST == obj.AFTERNOON_WF_EAST ||
         (this.AFTERNOON_WF_EAST != null && obj.AFTERNOON_WF_EAST != null && this.AFTERNOON_WF_EAST.equals(obj.AFTERNOON_WF_EAST));
        if (!res) break;
        res = this.AFTERNOON_WF_WEST == obj.AFTERNOON_WF_WEST ||
         (this.AFTERNOON_WF_WEST != null && obj.AFTERNOON_WF_WEST != null && this.AFTERNOON_WF_WEST.equals(obj.AFTERNOON_WF_WEST));
        if (!res) break;
        res = this.AFTERNOON_WF_NORTH == obj.AFTERNOON_WF_NORTH ||
         (this.AFTERNOON_WF_NORTH != null && obj.AFTERNOON_WF_NORTH != null && this.AFTERNOON_WF_NORTH.equals(obj.AFTERNOON_WF_NORTH));
        if (!res) break;
        res = this.AFTERNOON_WF_SOUTH == obj.AFTERNOON_WF_SOUTH ||
         (this.AFTERNOON_WF_SOUTH != null && obj.AFTERNOON_WF_SOUTH != null && this.AFTERNOON_WF_SOUTH.equals(obj.AFTERNOON_WF_SOUTH));
        if (!res) break;
        res = this.AFTERNOON_WF_CENTRAL == obj.AFTERNOON_WF_CENTRAL ||
         (this.AFTERNOON_WF_CENTRAL != null && obj.AFTERNOON_WF_CENTRAL != null && this.AFTERNOON_WF_CENTRAL.equals(obj.AFTERNOON_WF_CENTRAL));
        if (!res) break;
        res = this.NEXT_NIGHT_WF_PERIOD == obj.NEXT_NIGHT_WF_PERIOD ||
         (this.NEXT_NIGHT_WF_PERIOD != null && obj.NEXT_NIGHT_WF_PERIOD != null && this.NEXT_NIGHT_WF_PERIOD.equals(obj.NEXT_NIGHT_WF_PERIOD));
        if (!res) break;
        res = this.NEXT_NIGHT_WF_EAST == obj.NEXT_NIGHT_WF_EAST ||
         (this.NEXT_NIGHT_WF_EAST != null && obj.NEXT_NIGHT_WF_EAST != null && this.NEXT_NIGHT_WF_EAST.equals(obj.NEXT_NIGHT_WF_EAST));
        if (!res) break;
        res = this.NEXT_NIGHT_WF_WEST == obj.NEXT_NIGHT_WF_WEST ||
         (this.NEXT_NIGHT_WF_WEST != null && obj.NEXT_NIGHT_WF_WEST != null && this.NEXT_NIGHT_WF_WEST.equals(obj.NEXT_NIGHT_WF_WEST));
        if (!res) break;
        res = this.NEXT_NIGHT_WF_NORTH == obj.NEXT_NIGHT_WF_NORTH ||
         (this.NEXT_NIGHT_WF_NORTH != null && obj.NEXT_NIGHT_WF_NORTH != null && this.NEXT_NIGHT_WF_NORTH.equals(obj.NEXT_NIGHT_WF_NORTH));
        if (!res) break;
        res = this.NEXT_NIGHT_WF_SOUTH == obj.NEXT_NIGHT_WF_SOUTH ||
         (this.NEXT_NIGHT_WF_SOUTH != null && obj.NEXT_NIGHT_WF_SOUTH != null && this.NEXT_NIGHT_WF_SOUTH.equals(obj.NEXT_NIGHT_WF_SOUTH));
        if (!res) break;
        res = this.NEXT_NIGHT_WF_CENTRAL == obj.NEXT_NIGHT_WF_CENTRAL ||
         (this.NEXT_NIGHT_WF_CENTRAL != null && obj.NEXT_NIGHT_WF_CENTRAL != null && this.NEXT_NIGHT_WF_CENTRAL.equals(obj.NEXT_NIGHT_WF_CENTRAL));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
