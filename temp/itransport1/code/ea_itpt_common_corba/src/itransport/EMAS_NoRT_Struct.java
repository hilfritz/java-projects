package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::EMAS_NoRT_Struct
 * <li> <b>Repository Id</b> IDL:itransport/EMAS_NoRT_Struct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EMAS_NoRT_Struct {
  ...
};
 * </pre>
 */
public final class EMAS_NoRT_Struct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String eqt_id;
  
  public java.lang.String attr_code;
  
  public java.lang.String iw_id;
  
  public java.lang.String ctrl_code;
  
  public java.lang.String ctrl_value;
  
  public byte zone_id;
  
  public long ack_time;

  public EMAS_NoRT_Struct () {
    eqt_id = "";
    attr_code = "";
    iw_id = "";
    ctrl_code = "";
    ctrl_value = "";
  }

  public EMAS_NoRT_Struct (final java.lang.String eqt_id, 
                           final java.lang.String attr_code, 
                           final java.lang.String iw_id, 
                           final java.lang.String ctrl_code, 
                           final java.lang.String ctrl_value, 
                           final byte zone_id, 
                           final long ack_time) {
    this.eqt_id = eqt_id;
    this.attr_code = attr_code;
    this.iw_id = iw_id;
    this.ctrl_code = ctrl_code;
    this.ctrl_value = ctrl_value;
    this.zone_id = zone_id;
    this.ack_time = ack_time;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.EMAS_NoRT_Struct {");
    _ret.append("\n");
    _ret.append("java.lang.String eqt_id=");
    _ret.append(eqt_id != null?'\"' + eqt_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String attr_code=");
    _ret.append(attr_code != null?'\"' + attr_code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String iw_id=");
    _ret.append(iw_id != null?'\"' + iw_id + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ctrl_code=");
    _ret.append(ctrl_code != null?'\"' + ctrl_code + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String ctrl_value=");
    _ret.append(ctrl_value != null?'\"' + ctrl_value + '\"':null);
    _ret.append(",\n");
    _ret.append("byte zone_id=");
    _ret.append(zone_id);
    _ret.append(",\n");
    _ret.append("long ack_time=");
    _ret.append(ack_time);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.EMAS_NoRT_Struct) {
      final itransport.EMAS_NoRT_Struct obj = (itransport.EMAS_NoRT_Struct)o;
      boolean res = true;
      do {
        res = this.eqt_id == obj.eqt_id ||
         (this.eqt_id != null && obj.eqt_id != null && this.eqt_id.equals(obj.eqt_id));
        if (!res) break;
        res = this.attr_code == obj.attr_code ||
         (this.attr_code != null && obj.attr_code != null && this.attr_code.equals(obj.attr_code));
        if (!res) break;
        res = this.iw_id == obj.iw_id ||
         (this.iw_id != null && obj.iw_id != null && this.iw_id.equals(obj.iw_id));
        if (!res) break;
        res = this.ctrl_code == obj.ctrl_code ||
         (this.ctrl_code != null && obj.ctrl_code != null && this.ctrl_code.equals(obj.ctrl_code));
        if (!res) break;
        res = this.ctrl_value == obj.ctrl_value ||
         (this.ctrl_value != null && obj.ctrl_value != null && this.ctrl_value.equals(obj.ctrl_value));
        if (!res) break;
        res = this.zone_id == obj.zone_id;
        if (!res) break;
        res = this.ack_time == obj.ack_time;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
