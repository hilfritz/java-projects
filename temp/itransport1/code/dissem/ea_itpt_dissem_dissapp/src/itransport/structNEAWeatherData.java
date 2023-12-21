package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEAWeatherData
 * <li> <b>Repository Id</b> IDL:itransport/structNEAWeatherData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEAWeatherData {
  ...
};
 * </pre>
 */
public final class structNEAWeatherData implements org.omg.CORBA.portable.IDLEntity {
  
  public long record_datetime;
  
  public java.lang.String id;
  
  public java.lang.String name;
  
  public java.lang.String status;
  
  public float latitude;
  
  public float longitude;
  
  public float dbt_1m_f;
  
  public java.lang.String dbt_1m_f_unit;
  
  public float tb1_rainfall_5min_total_f;
  
  public java.lang.String tb1_rainfall_5min_total_f_unit;
  
  public float tb1_rainfall_30min_total_f;
  
  public java.lang.String tb1_rainfall_30min_total_f_unit;
  
  public float tb1_rainfall_1hr_total_f;
  
  public java.lang.String tb1_rainfall_1hr_total_f_unit;

  public structNEAWeatherData () {
    id = "";
    name = "";
    status = "";
    dbt_1m_f_unit = "";
    tb1_rainfall_5min_total_f_unit = "";
    tb1_rainfall_30min_total_f_unit = "";
    tb1_rainfall_1hr_total_f_unit = "";
  }

  public structNEAWeatherData (final long record_datetime, 
                               final java.lang.String id, 
                               final java.lang.String name, 
                               final java.lang.String status, 
                               final float latitude, 
                               final float longitude, 
                               final float dbt_1m_f, 
                               final java.lang.String dbt_1m_f_unit, 
                               final float tb1_rainfall_5min_total_f, 
                               final java.lang.String tb1_rainfall_5min_total_f_unit, 
                               final float tb1_rainfall_30min_total_f, 
                               final java.lang.String tb1_rainfall_30min_total_f_unit, 
                               final float tb1_rainfall_1hr_total_f, 
                               final java.lang.String tb1_rainfall_1hr_total_f_unit) {
    this.record_datetime = record_datetime;
    this.id = id;
    this.name = name;
    this.status = status;
    this.latitude = latitude;
    this.longitude = longitude;
    this.dbt_1m_f = dbt_1m_f;
    this.dbt_1m_f_unit = dbt_1m_f_unit;
    this.tb1_rainfall_5min_total_f = tb1_rainfall_5min_total_f;
    this.tb1_rainfall_5min_total_f_unit = tb1_rainfall_5min_total_f_unit;
    this.tb1_rainfall_30min_total_f = tb1_rainfall_30min_total_f;
    this.tb1_rainfall_30min_total_f_unit = tb1_rainfall_30min_total_f_unit;
    this.tb1_rainfall_1hr_total_f = tb1_rainfall_1hr_total_f;
    this.tb1_rainfall_1hr_total_f_unit = tb1_rainfall_1hr_total_f_unit;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structNEAWeatherData {");
    _ret.append("\n");
    _ret.append("long record_datetime=");
    _ret.append(record_datetime);
    _ret.append(",\n");
    _ret.append("java.lang.String id=");
    _ret.append(id != null?'\"' + id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String name=");
    _ret.append(name != null?'\"' + name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String status=");
    _ret.append(status != null?'\"' + status + '\"':null);
    _ret.append(",\n");
    _ret.append("float latitude=");
    _ret.append(latitude);
    _ret.append(",\n");
    _ret.append("float longitude=");
    _ret.append(longitude);
    _ret.append(",\n");
    _ret.append("float dbt_1m_f=");
    _ret.append(dbt_1m_f);
    _ret.append(",\n");
    _ret.append("java.lang.String dbt_1m_f_unit=");
    _ret.append(dbt_1m_f_unit != null?'\"' + dbt_1m_f_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float tb1_rainfall_5min_total_f=");
    _ret.append(tb1_rainfall_5min_total_f);
    _ret.append(",\n");
    _ret.append("java.lang.String tb1_rainfall_5min_total_f_unit=");
    _ret.append(tb1_rainfall_5min_total_f_unit != null?'\"' + tb1_rainfall_5min_total_f_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float tb1_rainfall_30min_total_f=");
    _ret.append(tb1_rainfall_30min_total_f);
    _ret.append(",\n");
    _ret.append("java.lang.String tb1_rainfall_30min_total_f_unit=");
    _ret.append(tb1_rainfall_30min_total_f_unit != null?'\"' + tb1_rainfall_30min_total_f_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float tb1_rainfall_1hr_total_f=");
    _ret.append(tb1_rainfall_1hr_total_f);
    _ret.append(",\n");
    _ret.append("java.lang.String tb1_rainfall_1hr_total_f_unit=");
    _ret.append(tb1_rainfall_1hr_total_f_unit != null?'\"' + tb1_rainfall_1hr_total_f_unit + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structNEAWeatherData) {
      final itransport.structNEAWeatherData obj = (itransport.structNEAWeatherData)o;
      boolean res = true;
      do {
        res = this.record_datetime == obj.record_datetime;
        if (!res) break;
        res = this.id == obj.id ||
         (this.id != null && obj.id != null && this.id.equals(obj.id));
        if (!res) break;
        res = this.name == obj.name ||
         (this.name != null && obj.name != null && this.name.equals(obj.name));
        if (!res) break;
        res = this.status == obj.status ||
         (this.status != null && obj.status != null && this.status.equals(obj.status));
        if (!res) break;
        res = this.latitude == obj.latitude;
        if (!res) break;
        res = this.longitude == obj.longitude;
        if (!res) break;
        res = this.dbt_1m_f == obj.dbt_1m_f;
        if (!res) break;
        res = this.dbt_1m_f_unit == obj.dbt_1m_f_unit ||
         (this.dbt_1m_f_unit != null && obj.dbt_1m_f_unit != null && this.dbt_1m_f_unit.equals(obj.dbt_1m_f_unit));
        if (!res) break;
        res = this.tb1_rainfall_5min_total_f == obj.tb1_rainfall_5min_total_f;
        if (!res) break;
        res = this.tb1_rainfall_5min_total_f_unit == obj.tb1_rainfall_5min_total_f_unit ||
         (this.tb1_rainfall_5min_total_f_unit != null && obj.tb1_rainfall_5min_total_f_unit != null && this.tb1_rainfall_5min_total_f_unit.equals(obj.tb1_rainfall_5min_total_f_unit));
        if (!res) break;
        res = this.tb1_rainfall_30min_total_f == obj.tb1_rainfall_30min_total_f;
        if (!res) break;
        res = this.tb1_rainfall_30min_total_f_unit == obj.tb1_rainfall_30min_total_f_unit ||
         (this.tb1_rainfall_30min_total_f_unit != null && obj.tb1_rainfall_30min_total_f_unit != null && this.tb1_rainfall_30min_total_f_unit.equals(obj.tb1_rainfall_30min_total_f_unit));
        if (!res) break;
        res = this.tb1_rainfall_1hr_total_f == obj.tb1_rainfall_1hr_total_f;
        if (!res) break;
        res = this.tb1_rainfall_1hr_total_f_unit == obj.tb1_rainfall_1hr_total_f_unit ||
         (this.tb1_rainfall_1hr_total_f_unit != null && obj.tb1_rainfall_1hr_total_f_unit != null && this.tb1_rainfall_1hr_total_f_unit.equals(obj.tb1_rainfall_1hr_total_f_unit));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
