package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::FireAreaPlanMapping
 * <li> <b>Repository Id</b> IDL:itransport/FireAreaPlanMapping:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct FireAreaPlanMapping {
  ...
};
 * </pre>
 */
public final class FireAreaPlanMapping implements org.omg.CORBA.portable.IDLEntity {
  
  public short FIREAREA_ID;
  
  public java.lang.String FIRE_PLANT_PLAN;
  
  public java.lang.String TRAFFIC_FIRE_PLAN;
  
  public java.lang.String DEACT_VD_PLAN;
  
  public java.lang.String DEACT_PD_PLAN;
  
  public java.lang.String DEACT_EME_PLAN;
  
  public java.lang.String DEACT_VENT_PLAN;

  public FireAreaPlanMapping () {
    FIRE_PLANT_PLAN = "";
    TRAFFIC_FIRE_PLAN = "";
    DEACT_VD_PLAN = "";
    DEACT_PD_PLAN = "";
    DEACT_EME_PLAN = "";
    DEACT_VENT_PLAN = "";
  }

  public FireAreaPlanMapping (final short FIREAREA_ID, 
                              final java.lang.String FIRE_PLANT_PLAN, 
                              final java.lang.String TRAFFIC_FIRE_PLAN, 
                              final java.lang.String DEACT_VD_PLAN, 
                              final java.lang.String DEACT_PD_PLAN, 
                              final java.lang.String DEACT_EME_PLAN, 
                              final java.lang.String DEACT_VENT_PLAN) {
    this.FIREAREA_ID = FIREAREA_ID;
    this.FIRE_PLANT_PLAN = FIRE_PLANT_PLAN;
    this.TRAFFIC_FIRE_PLAN = TRAFFIC_FIRE_PLAN;
    this.DEACT_VD_PLAN = DEACT_VD_PLAN;
    this.DEACT_PD_PLAN = DEACT_PD_PLAN;
    this.DEACT_EME_PLAN = DEACT_EME_PLAN;
    this.DEACT_VENT_PLAN = DEACT_VENT_PLAN;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.FireAreaPlanMapping {");
    _ret.append("\n");
    _ret.append("short FIREAREA_ID=");
    _ret.append(FIREAREA_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String FIRE_PLANT_PLAN=");
    _ret.append(FIRE_PLANT_PLAN != null?'\"' + FIRE_PLANT_PLAN + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String TRAFFIC_FIRE_PLAN=");
    _ret.append(TRAFFIC_FIRE_PLAN != null?'\"' + TRAFFIC_FIRE_PLAN + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DEACT_VD_PLAN=");
    _ret.append(DEACT_VD_PLAN != null?'\"' + DEACT_VD_PLAN + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DEACT_PD_PLAN=");
    _ret.append(DEACT_PD_PLAN != null?'\"' + DEACT_PD_PLAN + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DEACT_EME_PLAN=");
    _ret.append(DEACT_EME_PLAN != null?'\"' + DEACT_EME_PLAN + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String DEACT_VENT_PLAN=");
    _ret.append(DEACT_VENT_PLAN != null?'\"' + DEACT_VENT_PLAN + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.FireAreaPlanMapping) {
      final itransport.FireAreaPlanMapping obj = (itransport.FireAreaPlanMapping)o;
      boolean res = true;
      do {
        res = this.FIREAREA_ID == obj.FIREAREA_ID;
        if (!res) break;
        res = this.FIRE_PLANT_PLAN == obj.FIRE_PLANT_PLAN ||
         (this.FIRE_PLANT_PLAN != null && obj.FIRE_PLANT_PLAN != null && this.FIRE_PLANT_PLAN.equals(obj.FIRE_PLANT_PLAN));
        if (!res) break;
        res = this.TRAFFIC_FIRE_PLAN == obj.TRAFFIC_FIRE_PLAN ||
         (this.TRAFFIC_FIRE_PLAN != null && obj.TRAFFIC_FIRE_PLAN != null && this.TRAFFIC_FIRE_PLAN.equals(obj.TRAFFIC_FIRE_PLAN));
        if (!res) break;
        res = this.DEACT_VD_PLAN == obj.DEACT_VD_PLAN ||
         (this.DEACT_VD_PLAN != null && obj.DEACT_VD_PLAN != null && this.DEACT_VD_PLAN.equals(obj.DEACT_VD_PLAN));
        if (!res) break;
        res = this.DEACT_PD_PLAN == obj.DEACT_PD_PLAN ||
         (this.DEACT_PD_PLAN != null && obj.DEACT_PD_PLAN != null && this.DEACT_PD_PLAN.equals(obj.DEACT_PD_PLAN));
        if (!res) break;
        res = this.DEACT_EME_PLAN == obj.DEACT_EME_PLAN ||
         (this.DEACT_EME_PLAN != null && obj.DEACT_EME_PLAN != null && this.DEACT_EME_PLAN.equals(obj.DEACT_EME_PLAN));
        if (!res) break;
        res = this.DEACT_VENT_PLAN == obj.DEACT_VENT_PLAN ||
         (this.DEACT_VENT_PLAN != null && obj.DEACT_VENT_PLAN != null && this.DEACT_VENT_PLAN.equals(obj.DEACT_VENT_PLAN));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
