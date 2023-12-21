package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockChangeStruct
 * <li> <b>Repository Id</b> IDL:itransport/LockChangeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LockChangeStruct {
  ...
};
 * </pre>
 */
public final class LockChangeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int SITE_ID;
  
  public java.lang.String USER_ID;
  
  public java.lang.String IW_ID;
  
  public short CYCLE_TIME_LOCKED;
  
  public short SPLIT_PLAN_LOCKED;
  
  public short OFFSET_PLAN_LOCKED;
  
  public short LINK_PLAN_LOCKED;
  
  public short ACTIVE_PHASE_SPLIT_LOCKED;
  
  public short MD_LOCKED;

  public LockChangeStruct () {
    USER_ID = "";
    IW_ID = "";
  }

  public LockChangeStruct (final int SITE_ID, 
                           final java.lang.String USER_ID, 
                           final java.lang.String IW_ID, 
                           final short CYCLE_TIME_LOCKED, 
                           final short SPLIT_PLAN_LOCKED, 
                           final short OFFSET_PLAN_LOCKED, 
                           final short LINK_PLAN_LOCKED, 
                           final short ACTIVE_PHASE_SPLIT_LOCKED, 
                           final short MD_LOCKED) {
    this.SITE_ID = SITE_ID;
    this.USER_ID = USER_ID;
    this.IW_ID = IW_ID;
    this.CYCLE_TIME_LOCKED = CYCLE_TIME_LOCKED;
    this.SPLIT_PLAN_LOCKED = SPLIT_PLAN_LOCKED;
    this.OFFSET_PLAN_LOCKED = OFFSET_PLAN_LOCKED;
    this.LINK_PLAN_LOCKED = LINK_PLAN_LOCKED;
    this.ACTIVE_PHASE_SPLIT_LOCKED = ACTIVE_PHASE_SPLIT_LOCKED;
    this.MD_LOCKED = MD_LOCKED;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LockChangeStruct {");
    _ret.append("\n");
    _ret.append("int SITE_ID=");
    _ret.append(SITE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String USER_ID=");
    _ret.append(USER_ID != null?'\"' + USER_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String IW_ID=");
    _ret.append(IW_ID != null?'\"' + IW_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("short CYCLE_TIME_LOCKED=");
    _ret.append(CYCLE_TIME_LOCKED);
    _ret.append(",\n");
    _ret.append("short SPLIT_PLAN_LOCKED=");
    _ret.append(SPLIT_PLAN_LOCKED);
    _ret.append(",\n");
    _ret.append("short OFFSET_PLAN_LOCKED=");
    _ret.append(OFFSET_PLAN_LOCKED);
    _ret.append(",\n");
    _ret.append("short LINK_PLAN_LOCKED=");
    _ret.append(LINK_PLAN_LOCKED);
    _ret.append(",\n");
    _ret.append("short ACTIVE_PHASE_SPLIT_LOCKED=");
    _ret.append(ACTIVE_PHASE_SPLIT_LOCKED);
    _ret.append(",\n");
    _ret.append("short MD_LOCKED=");
    _ret.append(MD_LOCKED);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LockChangeStruct) {
      final itransport.LockChangeStruct obj = (itransport.LockChangeStruct)o;
      boolean res = true;
      do {
        res = this.SITE_ID == obj.SITE_ID;
        if (!res) break;
        res = this.USER_ID == obj.USER_ID ||
         (this.USER_ID != null && obj.USER_ID != null && this.USER_ID.equals(obj.USER_ID));
        if (!res) break;
        res = this.IW_ID == obj.IW_ID ||
         (this.IW_ID != null && obj.IW_ID != null && this.IW_ID.equals(obj.IW_ID));
        if (!res) break;
        res = this.CYCLE_TIME_LOCKED == obj.CYCLE_TIME_LOCKED;
        if (!res) break;
        res = this.SPLIT_PLAN_LOCKED == obj.SPLIT_PLAN_LOCKED;
        if (!res) break;
        res = this.OFFSET_PLAN_LOCKED == obj.OFFSET_PLAN_LOCKED;
        if (!res) break;
        res = this.LINK_PLAN_LOCKED == obj.LINK_PLAN_LOCKED;
        if (!res) break;
        res = this.ACTIVE_PHASE_SPLIT_LOCKED == obj.ACTIVE_PHASE_SPLIT_LOCKED;
        if (!res) break;
        res = this.MD_LOCKED == obj.MD_LOCKED;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
