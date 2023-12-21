package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structGlideAlarmDissem
 * <li> <b>Repository Id</b> IDL:itransport/structGlideAlarmDissem:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structGlideAlarmDissem {
  ...
};
 * </pre>
 */
public final class structGlideAlarmDissem implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm_id;
  
  public int node_id;
  
  public long start_date;
  
  public long end_date;
  
  public int status;
  
  public double x_coor;
  
  public double y_coor;
  
  public java.lang.String road_name;

  public structGlideAlarmDissem () {
    alarm_id = "";
    road_name = "";
  }

  public structGlideAlarmDissem (final java.lang.String alarm_id, 
                                 final int node_id, 
                                 final long start_date, 
                                 final long end_date, 
                                 final int status, 
                                 final double x_coor, 
                                 final double y_coor, 
                                 final java.lang.String road_name) {
    this.alarm_id = alarm_id;
    this.node_id = node_id;
    this.start_date = start_date;
    this.end_date = end_date;
    this.status = status;
    this.x_coor = x_coor;
    this.y_coor = y_coor;
    this.road_name = road_name;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structGlideAlarmDissem {");
    _ret.append("\n");
    _ret.append("java.lang.String alarm_id=");
    _ret.append(alarm_id != null?'\"' + alarm_id + '\"':null);
    _ret.append(",\n");
    _ret.append("int node_id=");
    _ret.append(node_id);
    _ret.append(",\n");
    _ret.append("long start_date=");
    _ret.append(start_date);
    _ret.append(",\n");
    _ret.append("long end_date=");
    _ret.append(end_date);
    _ret.append(",\n");
    _ret.append("int status=");
    _ret.append(status);
    _ret.append(",\n");
    _ret.append("double x_coor=");
    _ret.append(x_coor);
    _ret.append(",\n");
    _ret.append("double y_coor=");
    _ret.append(y_coor);
    _ret.append(",\n");
    _ret.append("java.lang.String road_name=");
    _ret.append(road_name != null?'\"' + road_name + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structGlideAlarmDissem) {
      final itransport.structGlideAlarmDissem obj = (itransport.structGlideAlarmDissem)o;
      boolean res = true;
      do {
        res = this.alarm_id == obj.alarm_id ||
         (this.alarm_id != null && obj.alarm_id != null && this.alarm_id.equals(obj.alarm_id));
        if (!res) break;
        res = this.node_id == obj.node_id;
        if (!res) break;
        res = this.start_date == obj.start_date;
        if (!res) break;
        res = this.end_date == obj.end_date;
        if (!res) break;
        res = this.status == obj.status;
        if (!res) break;
        res = this.x_coor == obj.x_coor;
        if (!res) break;
        res = this.y_coor == obj.y_coor;
        if (!res) break;
        res = this.road_name == obj.road_name ||
         (this.road_name != null && obj.road_name != null && this.road_name.equals(obj.road_name));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
