package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "C:/workspaces/lta.rp147/itpt_main/itpt_common_corba/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structNEAAmbientPSI
 * <li> <b>Repository Id</b> IDL:itransport/structNEAAmbientPSI:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structNEAAmbientPSI {
  ...
};
 * </pre>
 */
public final class structNEAAmbientPSI implements org.omg.CORBA.portable.IDLEntity {
  
  public long record_datetime;
  
  public java.lang.String id;
  
  public java.lang.String name;
  
  public java.lang.String status;
  
  public float latitude;
  
  public float longitude;
  
  public float npsi;
  
  public float npsi_co;
  
  public float npsi_so2;
  
  public float npsi_no2;
  
  public float npsi_o3;
  
  public float npsi_pm10;
  
  public float npsi_pm25;
  
  public float npsi_pm25_3hr;
  
  public float no2_1hr_max;
  
  public java.lang.String no2_1hr_max_unit;
  
  public float o3_8hr_max;
  
  public java.lang.String o3_8hr_max_unit;
  
  public float so2_24hr;
  
  public java.lang.String so2_24hr_unit;
  
  public float pm25_24hr;
  
  public java.lang.String pm25_24hr_unit;
  
  public float pm10_24hr;
  
  public java.lang.String pm10_24hr_unit;
  
  public float co_8hr_max;
  
  public java.lang.String co_8hr_max_unit;

  public structNEAAmbientPSI () {
    id = "";
    name = "";
    status = "";
    no2_1hr_max_unit = "";
    o3_8hr_max_unit = "";
    so2_24hr_unit = "";
    pm25_24hr_unit = "";
    pm10_24hr_unit = "";
    co_8hr_max_unit = "";
  }

  public structNEAAmbientPSI (final long record_datetime, 
                              final java.lang.String id, 
                              final java.lang.String name, 
                              final java.lang.String status, 
                              final float latitude, 
                              final float longitude, 
                              final float npsi, 
                              final float npsi_co, 
                              final float npsi_so2, 
                              final float npsi_no2, 
                              final float npsi_o3, 
                              final float npsi_pm10, 
                              final float npsi_pm25, 
                              final float npsi_pm25_3hr, 
                              final float no2_1hr_max, 
                              final java.lang.String no2_1hr_max_unit, 
                              final float o3_8hr_max, 
                              final java.lang.String o3_8hr_max_unit, 
                              final float so2_24hr, 
                              final java.lang.String so2_24hr_unit, 
                              final float pm25_24hr, 
                              final java.lang.String pm25_24hr_unit, 
                              final float pm10_24hr, 
                              final java.lang.String pm10_24hr_unit, 
                              final float co_8hr_max, 
                              final java.lang.String co_8hr_max_unit) {
    this.record_datetime = record_datetime;
    this.id = id;
    this.name = name;
    this.status = status;
    this.latitude = latitude;
    this.longitude = longitude;
    this.npsi = npsi;
    this.npsi_co = npsi_co;
    this.npsi_so2 = npsi_so2;
    this.npsi_no2 = npsi_no2;
    this.npsi_o3 = npsi_o3;
    this.npsi_pm10 = npsi_pm10;
    this.npsi_pm25 = npsi_pm25;
    this.npsi_pm25_3hr = npsi_pm25_3hr;
    this.no2_1hr_max = no2_1hr_max;
    this.no2_1hr_max_unit = no2_1hr_max_unit;
    this.o3_8hr_max = o3_8hr_max;
    this.o3_8hr_max_unit = o3_8hr_max_unit;
    this.so2_24hr = so2_24hr;
    this.so2_24hr_unit = so2_24hr_unit;
    this.pm25_24hr = pm25_24hr;
    this.pm25_24hr_unit = pm25_24hr_unit;
    this.pm10_24hr = pm10_24hr;
    this.pm10_24hr_unit = pm10_24hr_unit;
    this.co_8hr_max = co_8hr_max;
    this.co_8hr_max_unit = co_8hr_max_unit;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structNEAAmbientPSI {");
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
    _ret.append("float npsi=");
    _ret.append(npsi);
    _ret.append(",\n");
    _ret.append("float npsi_co=");
    _ret.append(npsi_co);
    _ret.append(",\n");
    _ret.append("float npsi_so2=");
    _ret.append(npsi_so2);
    _ret.append(",\n");
    _ret.append("float npsi_no2=");
    _ret.append(npsi_no2);
    _ret.append(",\n");
    _ret.append("float npsi_o3=");
    _ret.append(npsi_o3);
    _ret.append(",\n");
    _ret.append("float npsi_pm10=");
    _ret.append(npsi_pm10);
    _ret.append(",\n");
    _ret.append("float npsi_pm25=");
    _ret.append(npsi_pm25);
    _ret.append(",\n");
    _ret.append("float npsi_pm25_3hr=");
    _ret.append(npsi_pm25_3hr);
    _ret.append(",\n");
    _ret.append("float no2_1hr_max=");
    _ret.append(no2_1hr_max);
    _ret.append(",\n");
    _ret.append("java.lang.String no2_1hr_max_unit=");
    _ret.append(no2_1hr_max_unit != null?'\"' + no2_1hr_max_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float o3_8hr_max=");
    _ret.append(o3_8hr_max);
    _ret.append(",\n");
    _ret.append("java.lang.String o3_8hr_max_unit=");
    _ret.append(o3_8hr_max_unit != null?'\"' + o3_8hr_max_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float so2_24hr=");
    _ret.append(so2_24hr);
    _ret.append(",\n");
    _ret.append("java.lang.String so2_24hr_unit=");
    _ret.append(so2_24hr_unit != null?'\"' + so2_24hr_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float pm25_24hr=");
    _ret.append(pm25_24hr);
    _ret.append(",\n");
    _ret.append("java.lang.String pm25_24hr_unit=");
    _ret.append(pm25_24hr_unit != null?'\"' + pm25_24hr_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float pm10_24hr=");
    _ret.append(pm10_24hr);
    _ret.append(",\n");
    _ret.append("java.lang.String pm10_24hr_unit=");
    _ret.append(pm10_24hr_unit != null?'\"' + pm10_24hr_unit + '\"':null);
    _ret.append(",\n");
    _ret.append("float co_8hr_max=");
    _ret.append(co_8hr_max);
    _ret.append(",\n");
    _ret.append("java.lang.String co_8hr_max_unit=");
    _ret.append(co_8hr_max_unit != null?'\"' + co_8hr_max_unit + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structNEAAmbientPSI) {
      final itransport.structNEAAmbientPSI obj = (itransport.structNEAAmbientPSI)o;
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
        res = this.npsi == obj.npsi;
        if (!res) break;
        res = this.npsi_co == obj.npsi_co;
        if (!res) break;
        res = this.npsi_so2 == obj.npsi_so2;
        if (!res) break;
        res = this.npsi_no2 == obj.npsi_no2;
        if (!res) break;
        res = this.npsi_o3 == obj.npsi_o3;
        if (!res) break;
        res = this.npsi_pm10 == obj.npsi_pm10;
        if (!res) break;
        res = this.npsi_pm25 == obj.npsi_pm25;
        if (!res) break;
        res = this.npsi_pm25_3hr == obj.npsi_pm25_3hr;
        if (!res) break;
        res = this.no2_1hr_max == obj.no2_1hr_max;
        if (!res) break;
        res = this.no2_1hr_max_unit == obj.no2_1hr_max_unit ||
         (this.no2_1hr_max_unit != null && obj.no2_1hr_max_unit != null && this.no2_1hr_max_unit.equals(obj.no2_1hr_max_unit));
        if (!res) break;
        res = this.o3_8hr_max == obj.o3_8hr_max;
        if (!res) break;
        res = this.o3_8hr_max_unit == obj.o3_8hr_max_unit ||
         (this.o3_8hr_max_unit != null && obj.o3_8hr_max_unit != null && this.o3_8hr_max_unit.equals(obj.o3_8hr_max_unit));
        if (!res) break;
        res = this.so2_24hr == obj.so2_24hr;
        if (!res) break;
        res = this.so2_24hr_unit == obj.so2_24hr_unit ||
         (this.so2_24hr_unit != null && obj.so2_24hr_unit != null && this.so2_24hr_unit.equals(obj.so2_24hr_unit));
        if (!res) break;
        res = this.pm25_24hr == obj.pm25_24hr;
        if (!res) break;
        res = this.pm25_24hr_unit == obj.pm25_24hr_unit ||
         (this.pm25_24hr_unit != null && obj.pm25_24hr_unit != null && this.pm25_24hr_unit.equals(obj.pm25_24hr_unit));
        if (!res) break;
        res = this.pm10_24hr == obj.pm10_24hr;
        if (!res) break;
        res = this.pm10_24hr_unit == obj.pm10_24hr_unit ||
         (this.pm10_24hr_unit != null && obj.pm10_24hr_unit != null && this.pm10_24hr_unit.equals(obj.pm10_24hr_unit));
        if (!res) break;
        res = this.co_8hr_max == obj.co_8hr_max;
        if (!res) break;
        res = this.co_8hr_max_unit == obj.co_8hr_max_unit ||
         (this.co_8hr_max_unit != null && obj.co_8hr_max_unit != null && this.co_8hr_max_unit.equals(obj.co_8hr_max_unit));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
