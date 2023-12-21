package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL.idl"
 * <li> <b>IDL Name</b>      ::itransport::structalert
 * <li> <b>Repository Id</b> IDL:itransport/structalert:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct structalert {
  ...
};
 * </pre>
 */
public final class structalert implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String id;
  
  public int s_date;
  
  public int s_time;
  
  public int e_date;
  
  public int e_time;
  
  public java.lang.String equip_id;
  
  public int link_id;
  
  public int node_id;
  
  public byte status;

  public structalert () {
    id = "";
    equip_id = "";
  }

  public structalert (final java.lang.String id, 
                      final int s_date, 
                      final int s_time, 
                      final int e_date, 
                      final int e_time, 
                      final java.lang.String equip_id, 
                      final int link_id, 
                      final int node_id, 
                      final byte status) {
    this.id = id;
    this.s_date = s_date;
    this.s_time = s_time;
    this.e_date = e_date;
    this.e_time = e_time;
    this.equip_id = equip_id;
    this.link_id = link_id;
    this.node_id = node_id;
    this.status = status;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.structalert {");
    _ret.append("\n");
    _ret.append("java.lang.String id=");
    _ret.append(id != null?'\"' + id + '\"':null);
    _ret.append(",\n");
    _ret.append("int s_date=");
    _ret.append(s_date);
    _ret.append(",\n");
    _ret.append("int s_time=");
    _ret.append(s_time);
    _ret.append(",\n");
    _ret.append("int e_date=");
    _ret.append(e_date);
    _ret.append(",\n");
    _ret.append("int e_time=");
    _ret.append(e_time);
    _ret.append(",\n");
    _ret.append("java.lang.String equip_id=");
    _ret.append(equip_id != null?'\"' + equip_id + '\"':null);
    _ret.append(",\n");
    _ret.append("int link_id=");
    _ret.append(link_id);
    _ret.append(",\n");
    _ret.append("int node_id=");
    _ret.append(node_id);
    _ret.append(",\n");
    _ret.append("byte status=");
    _ret.append(status);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.structalert) {
      final itransport.structalert obj = (itransport.structalert)o;
      boolean res = true;
      do {
        res = this.id == obj.id ||
         (this.id != null && obj.id != null && this.id.equals(obj.id));
        if (!res) break;
        res = this.s_date == obj.s_date;
        if (!res) break;
        res = this.s_time == obj.s_time;
        if (!res) break;
        res = this.e_date == obj.e_date;
        if (!res) break;
        res = this.e_time == obj.e_time;
        if (!res) break;
        res = this.equip_id == obj.equip_id ||
         (this.equip_id != null && obj.equip_id != null && this.equip_id.equals(obj.equip_id));
        if (!res) break;
        res = this.link_id == obj.link_id;
        if (!res) break;
        res = this.node_id == obj.node_id;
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
