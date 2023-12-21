package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::JEyeEquipment
 * <li> <b>Repository Id</b> IDL:itransport/JEyeEquipment:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct JEyeEquipment {
  ...
};
 * </pre>
 */
public final class JEyeEquipment implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String eqt_code;
  
  public java.lang.String eqt_type;
  
  public java.lang.String desc;
  
  public java.lang.String loc_code;
  
  public java.lang.String loc_desc;

  public JEyeEquipment () {
    eqt_code = "";
    eqt_type = "";
    desc = "";
    loc_code = "";
    loc_desc = "";
  }

  public JEyeEquipment (final java.lang.String eqt_code, 
                        final java.lang.String eqt_type, 
                        final java.lang.String desc, 
                        final java.lang.String loc_code, 
                        final java.lang.String loc_desc) {
    this.eqt_code = eqt_code;
    this.eqt_type = eqt_type;
    this.desc = desc;
    this.loc_code = loc_code;
    this.loc_desc = loc_desc;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.JEyeEquipment {");
    _ret.append("\n");
    _ret.append("java.lang.String eqt_code=");
    _ret.append(eqt_code != null?'\"' + eqt_code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String eqt_type=");
    _ret.append(eqt_type != null?'\"' + eqt_type + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String desc=");
    _ret.append(desc != null?'\"' + desc + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String loc_code=");
    _ret.append(loc_code != null?'\"' + loc_code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String loc_desc=");
    _ret.append(loc_desc != null?'\"' + loc_desc + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.JEyeEquipment) {
      final itransport.JEyeEquipment obj = (itransport.JEyeEquipment)o;
      boolean res = true;
      do {
        res = this.eqt_code == obj.eqt_code ||
         (this.eqt_code != null && obj.eqt_code != null && this.eqt_code.equals(obj.eqt_code));
        if (!res) break;
        res = this.eqt_type == obj.eqt_type ||
         (this.eqt_type != null && obj.eqt_type != null && this.eqt_type.equals(obj.eqt_type));
        if (!res) break;
        res = this.desc == obj.desc ||
         (this.desc != null && obj.desc != null && this.desc.equals(obj.desc));
        if (!res) break;
        res = this.loc_code == obj.loc_code ||
         (this.loc_code != null && obj.loc_code != null && this.loc_code.equals(obj.loc_code));
        if (!res) break;
        res = this.loc_desc == obj.loc_desc ||
         (this.loc_desc != null && obj.loc_desc != null && this.loc_desc.equals(obj.loc_desc));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
