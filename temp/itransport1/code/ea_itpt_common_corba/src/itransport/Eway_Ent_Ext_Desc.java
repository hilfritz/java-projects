package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::Eway_Ent_Ext_Desc
 * <li> <b>Repository Id</b> IDL:itransport/Eway_Ent_Ext_Desc:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct Eway_Ent_Ext_Desc {
  ...
};
 * </pre>
 */
public final class Eway_Ent_Ext_Desc implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String obj_id;
  
  public java.lang.String obj_desc;
  
  public java.lang.String eway_name;
  
  public short dir;
  
  public float ref_point;

  public Eway_Ent_Ext_Desc () {
    obj_id = "";
    obj_desc = "";
    eway_name = "";
  }

  public Eway_Ent_Ext_Desc (final java.lang.String obj_id, 
                            final java.lang.String obj_desc, 
                            final java.lang.String eway_name, 
                            final short dir, 
                            final float ref_point) {
    this.obj_id = obj_id;
    this.obj_desc = obj_desc;
    this.eway_name = eway_name;
    this.dir = dir;
    this.ref_point = ref_point;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.Eway_Ent_Ext_Desc {");
    _ret.append("\n");
    _ret.append("java.lang.String obj_id=");
    _ret.append(obj_id != null?'\"' + obj_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String obj_desc=");
    _ret.append(obj_desc != null?'\"' + obj_desc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String eway_name=");
    _ret.append(eway_name != null?'\"' + eway_name + '\"':null);
    _ret.append(",\n");
    _ret.append("short dir=");
    _ret.append(dir);
    _ret.append(",\n");
    _ret.append("float ref_point=");
    _ret.append(ref_point);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.Eway_Ent_Ext_Desc) {
      final itransport.Eway_Ent_Ext_Desc obj = (itransport.Eway_Ent_Ext_Desc)o;
      boolean res = true;
      do {
        res = this.obj_id == obj.obj_id ||
         (this.obj_id != null && obj.obj_id != null && this.obj_id.equals(obj.obj_id));
        if (!res) break;
        res = this.obj_desc == obj.obj_desc ||
         (this.obj_desc != null && obj.obj_desc != null && this.obj_desc.equals(obj.obj_desc));
        if (!res) break;
        res = this.eway_name == obj.eway_name ||
         (this.eway_name != null && obj.eway_name != null && this.eway_name.equals(obj.eway_name));
        if (!res) break;
        res = this.dir == obj.dir;
        if (!res) break;
        res = this.ref_point == obj.ref_point;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
