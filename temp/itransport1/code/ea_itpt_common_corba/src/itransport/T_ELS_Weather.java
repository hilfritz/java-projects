package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Weather
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Weather:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Weather {
  ...
};
 * </pre>
 */
public final class T_ELS_Weather implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int Condition;
  
  public int Event;
  
  public int Opinion;
  
  public int Visibility;

  public T_ELS_Weather () {
  }

  public T_ELS_Weather (final int ELSID, 
                        final int Condition, 
                        final int Event, 
                        final int Opinion, 
                        final int Visibility) {
    this.ELSID = ELSID;
    this.Condition = Condition;
    this.Event = Event;
    this.Opinion = Opinion;
    this.Visibility = Visibility;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_Weather {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int Condition=");
    _ret.append(Condition);
    _ret.append(",\n");
    _ret.append("int Event=");
    _ret.append(Event);
    _ret.append(",\n");
    _ret.append("int Opinion=");
    _ret.append(Opinion);
    _ret.append(",\n");
    _ret.append("int Visibility=");
    _ret.append(Visibility);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_Weather) {
      final itransport.T_ELS_Weather obj = (itransport.T_ELS_Weather)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.Condition == obj.Condition;
        if (!res) break;
        res = this.Event == obj.Event;
        if (!res) break;
        res = this.Opinion == obj.Opinion;
        if (!res) break;
        res = this.Visibility == obj.Visibility;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
