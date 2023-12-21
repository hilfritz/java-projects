package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_VehicleBreakdown
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_VehicleBreakdown:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_VehicleBreakdown {
  ...
};
 * </pre>
 */
public final class T_ELS_VehicleBreakdown implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int BreakType;
  
  public java.lang.String BreakTypeOther;
  
  public int DangerType;
  
  public java.lang.String DangerTypeOther;
  
  public java.lang.String DamageVeh;
  
  public long DTRemShd;

  public T_ELS_VehicleBreakdown () {
    BreakTypeOther = "";
    DangerTypeOther = "";
    DamageVeh = "";
  }

  public T_ELS_VehicleBreakdown (final int ELSID, 
                                 final int BreakType, 
                                 final java.lang.String BreakTypeOther, 
                                 final int DangerType, 
                                 final java.lang.String DangerTypeOther, 
                                 final java.lang.String DamageVeh, 
                                 final long DTRemShd) {
    this.ELSID = ELSID;
    this.BreakType = BreakType;
    this.BreakTypeOther = BreakTypeOther;
    this.DangerType = DangerType;
    this.DangerTypeOther = DangerTypeOther;
    this.DamageVeh = DamageVeh;
    this.DTRemShd = DTRemShd;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_VehicleBreakdown {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int BreakType=");
    _ret.append(BreakType);
    _ret.append(",\n");
    _ret.append("java.lang.String BreakTypeOther=");
    _ret.append(BreakTypeOther != null?'\"' + BreakTypeOther + '\"':null);
    _ret.append(",\n");
    _ret.append("int DangerType=");
    _ret.append(DangerType);
    _ret.append(",\n");
    _ret.append("java.lang.String DangerTypeOther=");
    _ret.append(DangerTypeOther != null?'\"' + DangerTypeOther + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DamageVeh=");
    _ret.append(DamageVeh != null?'\"' + DamageVeh + '\"':null);
    _ret.append(",\n");
    _ret.append("long DTRemShd=");
    _ret.append(DTRemShd);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.T_ELS_VehicleBreakdown) {
      final itransport.T_ELS_VehicleBreakdown obj = (itransport.T_ELS_VehicleBreakdown)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.BreakType == obj.BreakType;
        if (!res) break;
        res = this.BreakTypeOther == obj.BreakTypeOther ||
         (this.BreakTypeOther != null && obj.BreakTypeOther != null && this.BreakTypeOther.equals(obj.BreakTypeOther));
        if (!res) break;
        res = this.DangerType == obj.DangerType;
        if (!res) break;
        res = this.DangerTypeOther == obj.DangerTypeOther ||
         (this.DangerTypeOther != null && obj.DangerTypeOther != null && this.DangerTypeOther.equals(obj.DangerTypeOther));
        if (!res) break;
        res = this.DamageVeh == obj.DamageVeh ||
         (this.DamageVeh != null && obj.DamageVeh != null && this.DamageVeh.equals(obj.DamageVeh));
        if (!res) break;
        res = this.DTRemShd == obj.DTRemShd;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
