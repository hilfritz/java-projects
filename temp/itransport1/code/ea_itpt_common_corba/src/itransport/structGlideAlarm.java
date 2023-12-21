package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structGlideAlarm
 * <li> <b>Repository Id</b> IDL:itransport/structGlideAlarm:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structGlideAlarm {
  ...
};
 * </pre>
 */
public final class structGlideAlarm implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String alarm_id;
  
  public int node_id;
  
  public long start_date;
  
  public long end_date;
  
  public int status;

  public structGlideAlarm () {
    alarm_id = "";
  }

  public structGlideAlarm (final java.lang.String alarm_id, 
                           final int node_id, 
                           final long start_date, 
                           final long end_date, 
                           final int status) {
    this.alarm_id = alarm_id;
    this.node_id = node_id;
    this.start_date = start_date;
    this.end_date = end_date;
    this.status = status;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structGlideAlarm {");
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
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structGlideAlarm) {
      final itransport.structGlideAlarm obj = (itransport.structGlideAlarm)o;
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
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
