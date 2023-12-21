package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structAIDTrafficAlert
 * <li> <b>Repository Id</b> IDL:itransport/structAIDTrafficAlert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structAIDTrafficAlert {
  ...
};
 * </pre>
 */
public final class structAIDTrafficAlert implements org.omg.CORBA.portable.IDLEntity {
  
  public int aid_segment_id;
  
  public long det_time;
  
  public boolean eway_flag;
  
  public int start_point;
  
  public int end_point;
  
  public short duration;
  
  public java.lang.String road_name;
  
  public float start_km;
  
  public float end_km;
  
  public short eway_dir;

  public structAIDTrafficAlert () {
    road_name = "";
  }

  public structAIDTrafficAlert (final int aid_segment_id, 
                                final long det_time, 
                                final boolean eway_flag, 
                                final int start_point, 
                                final int end_point, 
                                final short duration, 
                                final java.lang.String road_name, 
                                final float start_km, 
                                final float end_km, 
                                final short eway_dir) {
    this.aid_segment_id = aid_segment_id;
    this.det_time = det_time;
    this.eway_flag = eway_flag;
    this.start_point = start_point;
    this.end_point = end_point;
    this.duration = duration;
    this.road_name = road_name;
    this.start_km = start_km;
    this.end_km = end_km;
    this.eway_dir = eway_dir;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structAIDTrafficAlert {");
    _ret.append("\n");
    _ret.append("int aid_segment_id=");
    _ret.append(aid_segment_id);
    _ret.append(",\n");
    _ret.append("long det_time=");
    _ret.append(det_time);
    _ret.append(",\n");
    _ret.append("boolean eway_flag=");
    _ret.append(eway_flag);
    _ret.append(",\n");
    _ret.append("int start_point=");
    _ret.append(start_point);
    _ret.append(",\n");
    _ret.append("int end_point=");
    _ret.append(end_point);
    _ret.append(",\n");
    _ret.append("short duration=");
    _ret.append(duration);
    _ret.append(",\n");
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append(",\n");
    _ret.append("float start_km=");
    _ret.append(start_km);
    _ret.append(",\n");
    _ret.append("float end_km=");
    _ret.append(end_km);
    _ret.append(",\n");
    _ret.append("short eway_dir=");
    _ret.append(eway_dir);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structAIDTrafficAlert) {
      final itransport.structAIDTrafficAlert obj = (itransport.structAIDTrafficAlert)o;
      boolean res = true;
      do {
        res = this.aid_segment_id == obj.aid_segment_id;
        if (!res) break;
        res = this.det_time == obj.det_time;
        if (!res) break;
        res = this.eway_flag == obj.eway_flag;
        if (!res) break;
        res = this.start_point == obj.start_point;
        if (!res) break;
        res = this.end_point == obj.end_point;
        if (!res) break;
        res = this.duration == obj.duration;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
        if (!res) break;
        res = this.start_km == obj.start_km;
        if (!res) break;
        res = this.end_km == obj.end_km;
        if (!res) break;
        res = this.eway_dir == obj.eway_dir;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
