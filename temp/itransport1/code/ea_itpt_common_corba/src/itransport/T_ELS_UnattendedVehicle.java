package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_UnattendedVehicle
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_UnattendedVehicle:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_UnattendedVehicle {
  ...
};
 * </pre>
 */
public final class T_ELS_UnattendedVehicle implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public java.lang.String Valuables;
  
  public int Clearance;
  
  public java.lang.String TPID;
  
  public int DangerType;
  
  public java.lang.String DangerTypeOther;
  
  public java.lang.String Others;
  
  public java.lang.String DamGov;
  
  public long DTRemShd;

  public T_ELS_UnattendedVehicle () {
    Valuables = "";
    TPID = "";
    DangerTypeOther = "";
    Others = "";
    DamGov = "";
  }

  public T_ELS_UnattendedVehicle (final int ELSID, 
                                  final java.lang.String Valuables, 
                                  final int Clearance, 
                                  final java.lang.String TPID, 
                                  final int DangerType, 
                                  final java.lang.String DangerTypeOther, 
                                  final java.lang.String Others, 
                                  final java.lang.String DamGov, 
                                  final long DTRemShd) {
    this.ELSID = ELSID;
    this.Valuables = Valuables;
    this.Clearance = Clearance;
    this.TPID = TPID;
    this.DangerType = DangerType;
    this.DangerTypeOther = DangerTypeOther;
    this.Others = Others;
    this.DamGov = DamGov;
    this.DTRemShd = DTRemShd;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_UnattendedVehicle {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("java.lang.String Valuables=");
    _ret.append(Valuables != null?'\"' + Valuables + '\"':null);
    _ret.append(",\n");
    _ret.append("int Clearance=");
    _ret.append(Clearance);
    _ret.append(",\n");
    _ret.append("java.lang.String TPID=");
    _ret.append(TPID != null?'\"' + TPID + '\"':null);
    _ret.append(",\n");
    _ret.append("int DangerType=");
    _ret.append(DangerType);
    _ret.append(",\n");
    _ret.append("java.lang.String DangerTypeOther=");
    _ret.append(DangerTypeOther != null?'\"' + DangerTypeOther + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String Others=");
    _ret.append(Others != null?'\"' + Others + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DamGov=");
    _ret.append(DamGov != null?'\"' + DamGov + '\"':null);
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

    if (o instanceof itransport.T_ELS_UnattendedVehicle) {
      final itransport.T_ELS_UnattendedVehicle obj = (itransport.T_ELS_UnattendedVehicle)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.Valuables == obj.Valuables ||
         (this.Valuables != null && obj.Valuables != null && this.Valuables.equals(obj.Valuables));
        if (!res) break;
        res = this.Clearance == obj.Clearance;
        if (!res) break;
        res = this.TPID == obj.TPID ||
         (this.TPID != null && obj.TPID != null && this.TPID.equals(obj.TPID));
        if (!res) break;
        res = this.DangerType == obj.DangerType;
        if (!res) break;
        res = this.DangerTypeOther == obj.DangerTypeOther ||
         (this.DangerTypeOther != null && obj.DangerTypeOther != null && this.DangerTypeOther.equals(obj.DangerTypeOther));
        if (!res) break;
        res = this.Others == obj.Others ||
         (this.Others != null && obj.Others != null && this.Others.equals(obj.Others));
        if (!res) break;
        res = this.DamGov == obj.DamGov ||
         (this.DamGov != null && obj.DamGov != null && this.DamGov.equals(obj.DamGov));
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
