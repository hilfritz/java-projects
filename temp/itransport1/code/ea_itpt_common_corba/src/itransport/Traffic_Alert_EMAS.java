package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Traffic_Alert_EMAS
 * <li> <b>Repository Id</b> IDL:itransport/Traffic_Alert_EMAS:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Traffic_Alert_EMAS {
  ...
};
 * </pre>
 */
public final class Traffic_Alert_EMAS implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alert_id;
  
  public java.lang.String userId;
  
  public long detectDate;
  
  public byte zoneId;
  
  public long ackDate;
  
  public java.lang.String equipmentId;
  
  public java.lang.String alertCode;
  
  public java.lang.String alertDescription;
  
  public char qualif;
  
  public java.lang.String roadname;
  
  public float km_mark;

  public Traffic_Alert_EMAS () {
    alert_id = "";
    userId = "";
    equipmentId = "";
    alertCode = "";
    alertDescription = "";
    roadname = "";
  }

  public Traffic_Alert_EMAS (final java.lang.String alert_id, 
                             final java.lang.String userId, 
                             final long detectDate, 
                             final byte zoneId, 
                             final long ackDate, 
                             final java.lang.String equipmentId, 
                             final java.lang.String alertCode, 
                             final java.lang.String alertDescription, 
                             final char qualif, 
                             final java.lang.String roadname, 
                             final float km_mark) {
    this.alert_id = alert_id;
    this.userId = userId;
    this.detectDate = detectDate;
    this.zoneId = zoneId;
    this.ackDate = ackDate;
    this.equipmentId = equipmentId;
    this.alertCode = alertCode;
    this.alertDescription = alertDescription;
    this.qualif = qualif;
    this.roadname = roadname;
    this.km_mark = km_mark;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Traffic_Alert_EMAS {");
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
    _ret.append("java.lang.String equipmentId=");
    _ret.append(equipmentId != null?'\"' + equipmentId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String alertCode=");
    _ret.append(alertCode != null?'\"' + alertCode + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String alertDescription=");
    _ret.append(alertDescription != null?'\"' + alertDescription + '\"':null);
    _ret.append(",\n");
    _ret.append("char qualif=");
    _ret.append('\'' + qualif + '\'');
    _ret.append(",\n");
    _ret.append("java.lang.String roadname=");
    _ret.append(roadname != null?'\"' + roadname + '\"':null);
    _ret.append(",\n");
    _ret.append("float km_mark=");
    _ret.append(km_mark);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Traffic_Alert_EMAS) {
      final itransport.Traffic_Alert_EMAS obj = (itransport.Traffic_Alert_EMAS)o;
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
        res = this.equipmentId == obj.equipmentId ||
         (this.equipmentId != null && obj.equipmentId != null && this.equipmentId.equals(obj.equipmentId));
        if (!res) break;
        res = this.alertCode == obj.alertCode ||
         (this.alertCode != null && obj.alertCode != null && this.alertCode.equals(obj.alertCode));
        if (!res) break;
        res = this.alertDescription == obj.alertDescription ||
         (this.alertDescription != null && obj.alertDescription != null && this.alertDescription.equals(obj.alertDescription));
        if (!res) break;
        res = this.qualif == obj.qualif;
        if (!res) break;
        res = this.roadname == obj.roadname ||
         (this.roadname != null && obj.roadname != null && this.roadname.equals(obj.roadname));
        if (!res) break;
        res = this.km_mark == obj.km_mark;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
