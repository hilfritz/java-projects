package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_GLIDE
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_GLIDE:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_GLIDE {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_GLIDE implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alert_id;
  
  public java.lang.String userId;
  
  public long detectDate;
  
  public byte zoneId;
  
  public long ackDate;
  
  public java.lang.String region_Name;
  
  public short ss_No;
  
  public short sa_No;
  
  public short site_Id;
  
  public char dir;
  
  public short duration;
  
  public java.lang.String minutes_Flag;
  
  public int link_id;
  
  public java.lang.String roadname;
  
  public char qualif;

  public Traffic_Alert_GLIDE () {
    alert_id = "";
    userId = "";
    region_Name = "";
    minutes_Flag = "";
    roadname = "";
  }

  public Traffic_Alert_GLIDE (final java.lang.String alert_id, 
                              final java.lang.String userId, 
                              final long detectDate, 
                              final byte zoneId, 
                              final long ackDate, 
                              final java.lang.String region_Name, 
                              final short ss_No, 
                              final short sa_No, 
                              final short site_Id, 
                              final char dir, 
                              final short duration, 
                              final java.lang.String minutes_Flag, 
                              final int link_id, 
                              final java.lang.String roadname, 
                              final char qualif) {
    this.alert_id = alert_id;
    this.userId = userId;
    this.detectDate = detectDate;
    this.zoneId = zoneId;
    this.ackDate = ackDate;
    this.region_Name = region_Name;
    this.ss_No = ss_No;
    this.sa_No = sa_No;
    this.site_Id = site_Id;
    this.dir = dir;
    this.duration = duration;
    this.minutes_Flag = minutes_Flag;
    this.link_id = link_id;
    this.roadname = roadname;
    this.qualif = qualif;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Traffic_Alert_GLIDE {");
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
    _ret.append("java.lang.String region_Name=");
    _ret.append(region_Name != null?'\"' + region_Name + '\"':null);
    _ret.append(",\n");
    _ret.append("short ss_No=");
    _ret.append(ss_No);
    _ret.append(",\n");
    _ret.append("short sa_No=");
    _ret.append(sa_No);
    _ret.append(",\n");
    _ret.append("short site_Id=");
    _ret.append(site_Id);
    _ret.append(",\n");
    _ret.append("char dir=");
    _ret.append('\'' + dir + '\'');
    _ret.append(",\n");
    _ret.append("short duration=");
    _ret.append(duration);
    _ret.append(",\n");
    _ret.append("java.lang.String minutes_Flag=");
    _ret.append(minutes_Flag != null?'\"' + minutes_Flag + '\"':null);
    _ret.append(",\n");
    _ret.append("int link_id=");
    _ret.append(link_id);
    _ret.append(",\n");
    _ret.append("java.lang.String roadname=");
    _ret.append(roadname != null?'\"' + roadname + '\"':null);
    _ret.append(",\n");
    _ret.append("char qualif=");
    _ret.append('\'' + qualif + '\'');
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Traffic_Alert_GLIDE) {
      final itransport.Traffic_Alert_GLIDE obj = (itransport.Traffic_Alert_GLIDE)o;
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
        res = this.region_Name == obj.region_Name ||
         (this.region_Name != null && obj.region_Name != null && this.region_Name.equals(obj.region_Name));
        if (!res) break;
        res = this.ss_No == obj.ss_No;
        if (!res) break;
        res = this.sa_No == obj.sa_No;
        if (!res) break;
        res = this.site_Id == obj.site_Id;
        if (!res) break;
        res = this.dir == obj.dir;
        if (!res) break;
        res = this.duration == obj.duration;
        if (!res) break;
        res = this.minutes_Flag == obj.minutes_Flag ||
         (this.minutes_Flag != null && obj.minutes_Flag != null && this.minutes_Flag.equals(obj.minutes_Flag));
        if (!res) break;
        res = this.link_id == obj.link_id;
        if (!res) break;
        res = this.roadname == obj.roadname ||
         (this.roadname != null && obj.roadname != null && this.roadname.equals(obj.roadname));
        if (!res) break;
        res = this.qualif == obj.qualif;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
