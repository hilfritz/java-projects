package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SitePlan_Status
 * <li> <b>Repository Id</b> IDL:itransport/SitePlan_Status:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SitePlan_Status {
  ...
};
 * </pre>
 */
public final class SitePlan_Status implements org.omg.CORBA.portable.IDLEntity {
  
  public short SITE_ID;
  
  public short SPLIT_PLAN_NO;
  
  public short OFFSET_PLAN_NO;
  
  public short LINK_PLAN_NO;
  
  public short CYCLE_TIME;
  
  public short CTL_MODE;
  
  public byte SP_LOCKED;
  
  public byte OP_LOCKED;
  
  public byte SS_LOCKS;

  public SitePlan_Status () {
  }

  public SitePlan_Status (final short SITE_ID, 
                          final short SPLIT_PLAN_NO, 
                          final short OFFSET_PLAN_NO, 
                          final short LINK_PLAN_NO, 
                          final short CYCLE_TIME, 
                          final short CTL_MODE, 
                          final byte SP_LOCKED, 
                          final byte OP_LOCKED, 
                          final byte SS_LOCKS) {
    this.SITE_ID = SITE_ID;
    this.SPLIT_PLAN_NO = SPLIT_PLAN_NO;
    this.OFFSET_PLAN_NO = OFFSET_PLAN_NO;
    this.LINK_PLAN_NO = LINK_PLAN_NO;
    this.CYCLE_TIME = CYCLE_TIME;
    this.CTL_MODE = CTL_MODE;
    this.SP_LOCKED = SP_LOCKED;
    this.OP_LOCKED = OP_LOCKED;
    this.SS_LOCKS = SS_LOCKS;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SitePlan_Status {");
    _ret.append("\n");
    _ret.append("short SITE_ID=");
    _ret.append(SITE_ID);
    _ret.append(",\n");
    _ret.append("short SPLIT_PLAN_NO=");
    _ret.append(SPLIT_PLAN_NO);
    _ret.append(",\n");
    _ret.append("short OFFSET_PLAN_NO=");
    _ret.append(OFFSET_PLAN_NO);
    _ret.append(",\n");
    _ret.append("short LINK_PLAN_NO=");
    _ret.append(LINK_PLAN_NO);
    _ret.append(",\n");
    _ret.append("short CYCLE_TIME=");
    _ret.append(CYCLE_TIME);
    _ret.append(",\n");
    _ret.append("short CTL_MODE=");
    _ret.append(CTL_MODE);
    _ret.append(",\n");
    _ret.append("byte SP_LOCKED=");
    _ret.append(SP_LOCKED);
    _ret.append(",\n");
    _ret.append("byte OP_LOCKED=");
    _ret.append(OP_LOCKED);
    _ret.append(",\n");
    _ret.append("byte SS_LOCKS=");
    _ret.append(SS_LOCKS);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SitePlan_Status) {
      final itransport.SitePlan_Status obj = (itransport.SitePlan_Status)o;
      boolean res = true;
      do {
        res = this.SITE_ID == obj.SITE_ID;
        if (!res) break;
        res = this.SPLIT_PLAN_NO == obj.SPLIT_PLAN_NO;
        if (!res) break;
        res = this.OFFSET_PLAN_NO == obj.OFFSET_PLAN_NO;
        if (!res) break;
        res = this.LINK_PLAN_NO == obj.LINK_PLAN_NO;
        if (!res) break;
        res = this.CYCLE_TIME == obj.CYCLE_TIME;
        if (!res) break;
        res = this.CTL_MODE == obj.CTL_MODE;
        if (!res) break;
        res = this.SP_LOCKED == obj.SP_LOCKED;
        if (!res) break;
        res = this.OP_LOCKED == obj.OP_LOCKED;
        if (!res) break;
        res = this.SS_LOCKS == obj.SS_LOCKS;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
