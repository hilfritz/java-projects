package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "oi_ea_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::TrafficAlertData
 * <li> <b>Repository Id</b> IDL:itransport/TrafficAlertData:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct TrafficAlertData {
  ...
};
 * </pre>
 */
public final class TrafficAlertData implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alertID;
  
  public long detTime;
  
  public java.lang.String equipID;
  
  public short laneAffected;
  
  public java.lang.String incidentType;

  public TrafficAlertData () {
    alertID = "";
    equipID = "";
    incidentType = "";
  }

  public TrafficAlertData (final java.lang.String alertID, 
                           final long detTime, 
                           final java.lang.String equipID, 
                           final short laneAffected, 
                           final java.lang.String incidentType) {
    this.alertID = alertID;
    this.detTime = detTime;
    this.equipID = equipID;
    this.laneAffected = laneAffected;
    this.incidentType = incidentType;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.TrafficAlertData {");
    _ret.append("\n");
    _ret.append("java.lang.String alertID=");
    _ret.append(alertID != null?'\"' + alertID + '\"':null);
    _ret.append(",\n");
    _ret.append("long detTime=");
    _ret.append(detTime);
    _ret.append(",\n");
    _ret.append("java.lang.String equipID=");
    _ret.append(equipID != null?'\"' + equipID + '\"':null);
    _ret.append(",\n");
    _ret.append("short laneAffected=");
    _ret.append(laneAffected);
    _ret.append(",\n");
    _ret.append("java.lang.String incidentType=");
    _ret.append(incidentType != null?'\"' + incidentType + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.TrafficAlertData) {
      final itransport.TrafficAlertData obj = (itransport.TrafficAlertData)o;
      boolean res = true;
      do {
        res = this.alertID == obj.alertID ||
         (this.alertID != null && obj.alertID != null && this.alertID.equals(obj.alertID));
        if (!res) break;
        res = this.detTime == obj.detTime;
        if (!res) break;
        res = this.equipID == obj.equipID ||
         (this.equipID != null && obj.equipID != null && this.equipID.equals(obj.equipID));
        if (!res) break;
        res = this.laneAffected == obj.laneAffected;
        if (!res) break;
        res = this.incidentType == obj.incidentType ||
         (this.incidentType != null && obj.incidentType != null && this.incidentType.equals(obj.incidentType));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
