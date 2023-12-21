package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_Inference
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_Inference:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_Inference {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_Inference implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alert_id;
  
  public java.lang.String userId;
  
  public long detectDate;
  
  public byte zoneId;
  
  public long ackDate;
  
  public int startPoint;
  
  public int endPoint;
  
  public boolean eway_Flag;
  
  public int duration;
  
  public java.lang.String roadname;
  
  public int segment_id;
  
  public char qualif;
  
  public float start_km_mark;
  
  public float end_km_mark;
  
  public java.lang.String start_point_desc;
  
  public java.lang.String end_point_desc;
  
  public short eway_dir;

  public Traffic_Alert_Inference () {
    alert_id = "";
    userId = "";
    roadname = "";
    start_point_desc = "";
    end_point_desc = "";
  }

  public Traffic_Alert_Inference (final java.lang.String alert_id, 
                                  final java.lang.String userId, 
                                  final long detectDate, 
                                  final byte zoneId, 
                                  final long ackDate, 
                                  final int startPoint, 
                                  final int endPoint, 
                                  final boolean eway_Flag, 
                                  final int duration, 
                                  final java.lang.String roadname, 
                                  final int segment_id, 
                                  final char qualif, 
                                  final float start_km_mark, 
                                  final float end_km_mark, 
                                  final java.lang.String start_point_desc, 
                                  final java.lang.String end_point_desc, 
                                  final short eway_dir) {
    this.alert_id = alert_id;
    this.userId = userId;
    this.detectDate = detectDate;
    this.zoneId = zoneId;
    this.ackDate = ackDate;
    this.startPoint = startPoint;
    this.endPoint = endPoint;
    this.eway_Flag = eway_Flag;
    this.duration = duration;
    this.roadname = roadname;
    this.segment_id = segment_id;
    this.qualif = qualif;
    this.start_km_mark = start_km_mark;
    this.end_km_mark = end_km_mark;
    this.start_point_desc = start_point_desc;
    this.end_point_desc = end_point_desc;
    this.eway_dir = eway_dir;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Traffic_Alert_Inference {");
    _ret.append("\n");
    _ret.append("java.lang.String alert_id=");
    _ret.append(alert_id != null?'\"' + alert_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String userId=");
    _ret.append(userId != null?'\"' + userId + '\"':null);
    _ret.append(",\n");
    _ret.append("long detectDate=");
    _ret.append(detectDate);
    _ret.append(",\n");
    _ret.append("byte zoneId=");
    _ret.append(zoneId);
    _ret.append(",\n");
    _ret.append("long ackDate=");
    _ret.append(ackDate);
    _ret.append(",\n");
    _ret.append("int startPoint=");
    _ret.append(startPoint);
    _ret.append(",\n");
    _ret.append("int endPoint=");
    _ret.append(endPoint);
    _ret.append(",\n");
    _ret.append("boolean eway_Flag=");
    _ret.append(eway_Flag);
    _ret.append(",\n");
    _ret.append("int duration=");
    _ret.append(duration);
    _ret.append(",\n");
    _ret.append("java.lang.String roadname=");
    _ret.append(roadname != null?'\"' + roadname + '\"':null);
    _ret.append(",\n");
    _ret.append("int segment_id=");
    _ret.append(segment_id);
    _ret.append(",\n");
    _ret.append("char qualif=");
    _ret.append('\'' + qualif + '\'');
    _ret.append(",\n");
    _ret.append("float start_km_mark=");
    _ret.append(start_km_mark);
    _ret.append(",\n");
    _ret.append("float end_km_mark=");
    _ret.append(end_km_mark);
    _ret.append(",\n");
    _ret.append("java.lang.String start_point_desc=");
    _ret.append(start_point_desc != null?'\"' + start_point_desc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String end_point_desc=");
    _ret.append(end_point_desc != null?'\"' + end_point_desc + '\"':null);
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

    if (o instanceof itransport.Traffic_Alert_Inference) {
      final itransport.Traffic_Alert_Inference obj = (itransport.Traffic_Alert_Inference)o;
      boolean res = true;
      do {
        res = this.alert_id == obj.alert_id ||
         (this.alert_id != null && obj.alert_id != null && this.alert_id.equals(obj.alert_id));
        if (!res) break;
        res = this.userId == obj.userId ||
         (this.userId != null && obj.userId != null && this.userId.equals(obj.userId));
        if (!res) break;
        res = this.detectDate == obj.detectDate;
        if (!res) break;
        res = this.zoneId == obj.zoneId;
        if (!res) break;
        res = this.ackDate == obj.ackDate;
        if (!res) break;
        res = this.startPoint == obj.startPoint;
        if (!res) break;
        res = this.endPoint == obj.endPoint;
        if (!res) break;
        res = this.eway_Flag == obj.eway_Flag;
        if (!res) break;
        res = this.duration == obj.duration;
        if (!res) break;
        res = this.roadname == obj.roadname ||
         (this.roadname != null && obj.roadname != null && this.roadname.equals(obj.roadname));
        if (!res) break;
        res = this.segment_id == obj.segment_id;
        if (!res) break;
        res = this.qualif == obj.qualif;
        if (!res) break;
        res = this.start_km_mark == obj.start_km_mark;
        if (!res) break;
        res = this.end_km_mark == obj.end_km_mark;
        if (!res) break;
        res = this.start_point_desc == obj.start_point_desc ||
         (this.start_point_desc != null && obj.start_point_desc != null && this.start_point_desc.equals(obj.start_point_desc));
        if (!res) break;
        res = this.end_point_desc == obj.end_point_desc ||
         (this.end_point_desc != null && obj.end_point_desc != null && this.end_point_desc.equals(obj.end_point_desc));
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
