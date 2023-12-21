package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structTravelTime
 * <li> <b>Repository Id</b> IDL:itransport/structTravelTime:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structTravelTime {
  ...
};
 * </pre>
 */
public final class structTravelTime implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String entrance_name;
  
  public java.lang.String exit_name;
  
  public int travel_time;

  public structTravelTime () {
    entrance_name = "";
    exit_name = "";
  }

  public structTravelTime (final java.lang.String entrance_name, 
                           final java.lang.String exit_name, 
                           final int travel_time) {
    this.entrance_name = entrance_name;
    this.exit_name = exit_name;
    this.travel_time = travel_time;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structTravelTime {");
    _ret.append("\n");
    _ret.append("java.lang.String entrance_name=");
    _ret.append(entrance_name != null?'\"' + entrance_name + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String exit_name=");
    _ret.append(exit_name != null?'\"' + exit_name + '\"':null);
    _ret.append(",\n");
    _ret.append("int travel_time=");
    _ret.append(travel_time);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structTravelTime) {
      final itransport.structTravelTime obj = (itransport.structTravelTime)o;
      boolean res = true;
      do {
        res = this.entrance_name == obj.entrance_name ||
         (this.entrance_name != null && obj.entrance_name != null && this.entrance_name.equals(obj.entrance_name));
        if (!res) break;
        res = this.exit_name == obj.exit_name ||
         (this.exit_name != null && obj.exit_name != null && this.exit_name.equals(obj.exit_name));
        if (!res) break;
        res = this.travel_time == obj.travel_time;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
