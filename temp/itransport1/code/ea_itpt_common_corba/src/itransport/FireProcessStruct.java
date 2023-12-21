package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireProcessStruct
 * <li> <b>Repository Id</b> IDL:itransport/FireProcessStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireProcessStruct {
  ...
};
 * </pre>
 */
public final class FireProcessStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int exits;
  
  public int fire_zone;
  
  public int pp_id;
  
  public java.lang.String pp;
  
  public java.lang.String exec_id;

  public FireProcessStruct () {
    pp = "";
    exec_id = "";
  }

  public FireProcessStruct (final int exits, 
                            final int fire_zone, 
                            final int pp_id, 
                            final java.lang.String pp, 
                            final java.lang.String exec_id) {
    this.exits = exits;
    this.fire_zone = fire_zone;
    this.pp_id = pp_id;
    this.pp = pp;
    this.exec_id = exec_id;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.FireProcessStruct {");
    _ret.append("\n");
    _ret.append("int exits=");
    _ret.append(exits);
    _ret.append(",\n");
    _ret.append("int fire_zone=");
    _ret.append(fire_zone);
    _ret.append(",\n");
    _ret.append("int pp_id=");
    _ret.append(pp_id);
    _ret.append(",\n");
    _ret.append("java.lang.String pp=");
    _ret.append(pp != null?'\"' + pp + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String exec_id=");
    _ret.append(exec_id != null?'\"' + exec_id + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.FireProcessStruct) {
      final itransport.FireProcessStruct obj = (itransport.FireProcessStruct)o;
      boolean res = true;
      do {
        res = this.exits == obj.exits;
        if (!res) break;
        res = this.fire_zone == obj.fire_zone;
        if (!res) break;
        res = this.pp_id == obj.pp_id;
        if (!res) break;
        res = this.pp == obj.pp ||
         (this.pp != null && obj.pp != null && this.pp.equals(obj.pp));
        if (!res) break;
        res = this.exec_id == obj.exec_id ||
         (this.exec_id != null && obj.exec_id != null && this.exec_id.equals(obj.exec_id));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
