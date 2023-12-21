package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas2_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::T_ELS_Accident
 * <li> <b>Repository Id</b> IDL:itransport/T_ELS_Accident:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct T_ELS_Accident {
  ...
};
 * </pre>
 */
public final class T_ELS_Accident implements org.omg.CORBA.portable.IDLEntity {
  
  public int ELSID;
  
  public int RoadState;
  
  public int AccType;
  
  public java.lang.String AccTypeOther;
  
  public int NumKilled;
  
  public int NumSeriousInjury;
  
  public int NumSlightInjury;
  
  public java.lang.String DamageGov;
  
  public int AccDangerType;
  
  public java.lang.String AccDangerOTher;
  
  public long DTRemShd;

  public T_ELS_Accident () {
    AccTypeOther = "";
    DamageGov = "";
    AccDangerOTher = "";
  }

  public T_ELS_Accident (final int ELSID, 
                         final int RoadState, 
                         final int AccType, 
                         final java.lang.String AccTypeOther, 
                         final int NumKilled, 
                         final int NumSeriousInjury, 
                         final int NumSlightInjury, 
                         final java.lang.String DamageGov, 
                         final int AccDangerType, 
                         final java.lang.String AccDangerOTher, 
                         final long DTRemShd) {
    this.ELSID = ELSID;
    this.RoadState = RoadState;
    this.AccType = AccType;
    this.AccTypeOther = AccTypeOther;
    this.NumKilled = NumKilled;
    this.NumSeriousInjury = NumSeriousInjury;
    this.NumSlightInjury = NumSlightInjury;
    this.DamageGov = DamageGov;
    this.AccDangerType = AccDangerType;
    this.AccDangerOTher = AccDangerOTher;
    this.DTRemShd = DTRemShd;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.T_ELS_Accident {");
    _ret.append("\n");
    _ret.append("int ELSID=");
    _ret.append(ELSID);
    _ret.append(",\n");
    _ret.append("int RoadState=");
    _ret.append(RoadState);
    _ret.append(",\n");
    _ret.append("int AccType=");
    _ret.append(AccType);
    _ret.append(",\n");
    _ret.append("java.lang.String AccTypeOther=");
    _ret.append(AccTypeOther != null?'\"' + AccTypeOther + '\"':null);
    _ret.append(",\n");
    _ret.append("int NumKilled=");
    _ret.append(NumKilled);
    _ret.append(",\n");
    _ret.append("int NumSeriousInjury=");
    _ret.append(NumSeriousInjury);
    _ret.append(",\n");
    _ret.append("int NumSlightInjury=");
    _ret.append(NumSlightInjury);
    _ret.append(",\n");
    _ret.append("java.lang.String DamageGov=");
    _ret.append(DamageGov != null?'\"' + DamageGov + '\"':null);
    _ret.append(",\n");
    _ret.append("int AccDangerType=");
    _ret.append(AccDangerType);
    _ret.append(",\n");
    _ret.append("java.lang.String AccDangerOTher=");
    _ret.append(AccDangerOTher != null?'\"' + AccDangerOTher + '\"':null);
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

    if (o instanceof itransport.T_ELS_Accident) {
      final itransport.T_ELS_Accident obj = (itransport.T_ELS_Accident)o;
      boolean res = true;
      do {
        res = this.ELSID == obj.ELSID;
        if (!res) break;
        res = this.RoadState == obj.RoadState;
        if (!res) break;
        res = this.AccType == obj.AccType;
        if (!res) break;
        res = this.AccTypeOther == obj.AccTypeOther ||
         (this.AccTypeOther != null && obj.AccTypeOther != null && this.AccTypeOther.equals(obj.AccTypeOther));
        if (!res) break;
        res = this.NumKilled == obj.NumKilled;
        if (!res) break;
        res = this.NumSeriousInjury == obj.NumSeriousInjury;
        if (!res) break;
        res = this.NumSlightInjury == obj.NumSlightInjury;
        if (!res) break;
        res = this.DamageGov == obj.DamageGov ||
         (this.DamageGov != null && obj.DamageGov != null && this.DamageGov.equals(obj.DamageGov));
        if (!res) break;
        res = this.AccDangerType == obj.AccDangerType;
        if (!res) break;
        res = this.AccDangerOTher == obj.AccDangerOTher ||
         (this.AccDangerOTher != null && obj.AccDangerOTher != null && this.AccDangerOTher.equals(obj.AccDangerOTher));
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
