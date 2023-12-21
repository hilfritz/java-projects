package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::LockListStruct
 * <li> <b>Repository Id</b> IDL:itransport/LockListStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct LockListStruct {
  ...
};
 * </pre>
 */
public final class LockListStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int SITE_ID;
  
  public short CYCLE_TIME_LOCKED;
  
  public long CYCLE_TIME_LOCK_TIME;
  
  public short SPLIT_PLAN_LOCKED;
  
  public long SPLIT_PLAN_LOCK_TIME;
  
  public short OFFSET_PLAN_LOCKED;
  
  public long OFFSET_PLAN_LOCK_TIME;
  
  public short LINK_PLAN_LOCKED;
  
  public long LINK_PLAN_LOCK_TIME;
  
  public short ACTIVE_PHASE_SPLIT_LOCKED;
  
  public long ACTIVE_PHASE_SPLIT_LOCK_TIME;
  
  public short MD_LOCKED;
  
  public long MD_LOCK_TIME;

  public LockListStruct () {
  }

  public LockListStruct (final int SITE_ID, 
                         final short CYCLE_TIME_LOCKED, 
                         final long CYCLE_TIME_LOCK_TIME, 
                         final short SPLIT_PLAN_LOCKED, 
                         final long SPLIT_PLAN_LOCK_TIME, 
                         final short OFFSET_PLAN_LOCKED, 
                         final long OFFSET_PLAN_LOCK_TIME, 
                         final short LINK_PLAN_LOCKED, 
                         final long LINK_PLAN_LOCK_TIME, 
                         final short ACTIVE_PHASE_SPLIT_LOCKED, 
                         final long ACTIVE_PHASE_SPLIT_LOCK_TIME, 
                         final short MD_LOCKED, 
                         final long MD_LOCK_TIME) {
    this.SITE_ID = SITE_ID;
    this.CYCLE_TIME_LOCKED = CYCLE_TIME_LOCKED;
    this.CYCLE_TIME_LOCK_TIME = CYCLE_TIME_LOCK_TIME;
    this.SPLIT_PLAN_LOCKED = SPLIT_PLAN_LOCKED;
    this.SPLIT_PLAN_LOCK_TIME = SPLIT_PLAN_LOCK_TIME;
    this.OFFSET_PLAN_LOCKED = OFFSET_PLAN_LOCKED;
    this.OFFSET_PLAN_LOCK_TIME = OFFSET_PLAN_LOCK_TIME;
    this.LINK_PLAN_LOCKED = LINK_PLAN_LOCKED;
    this.LINK_PLAN_LOCK_TIME = LINK_PLAN_LOCK_TIME;
    this.ACTIVE_PHASE_SPLIT_LOCKED = ACTIVE_PHASE_SPLIT_LOCKED;
    this.ACTIVE_PHASE_SPLIT_LOCK_TIME = ACTIVE_PHASE_SPLIT_LOCK_TIME;
    this.MD_LOCKED = MD_LOCKED;
    this.MD_LOCK_TIME = MD_LOCK_TIME;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.LockListStruct {");
    _ret.append("\n");
    _ret.append("int SITE_ID=");
    _ret.append(SITE_ID);
    _ret.append(",\n");
    _ret.append("short CYCLE_TIME_LOCKED=");
    _ret.append(CYCLE_TIME_LOCKED);
    _ret.append(",\n");
    _ret.append("long CYCLE_TIME_LOCK_TIME=");
    _ret.append(CYCLE_TIME_LOCK_TIME);
    _ret.append(",\n");
    _ret.append("short SPLIT_PLAN_LOCKED=");
    _ret.append(SPLIT_PLAN_LOCKED);
    _ret.append(",\n");
    _ret.append("long SPLIT_PLAN_LOCK_TIME=");
    _ret.append(SPLIT_PLAN_LOCK_TIME);
    _ret.append(",\n");
    _ret.append("short OFFSET_PLAN_LOCKED=");
    _ret.append(OFFSET_PLAN_LOCKED);
    _ret.append(",\n");
    _ret.append("long OFFSET_PLAN_LOCK_TIME=");
    _ret.append(OFFSET_PLAN_LOCK_TIME);
    _ret.append(",\n");
    _ret.append("short LINK_PLAN_LOCKED=");
    _ret.append(LINK_PLAN_LOCKED);
    _ret.append(",\n");
    _ret.append("long LINK_PLAN_LOCK_TIME=");
    _ret.append(LINK_PLAN_LOCK_TIME);
    _ret.append(",\n");
    _ret.append("short ACTIVE_PHASE_SPLIT_LOCKED=");
    _ret.append(ACTIVE_PHASE_SPLIT_LOCKED);
    _ret.append(",\n");
    _ret.append("long ACTIVE_PHASE_SPLIT_LOCK_TIME=");
    _ret.append(ACTIVE_PHASE_SPLIT_LOCK_TIME);
    _ret.append(",\n");
    _ret.append("short MD_LOCKED=");
    _ret.append(MD_LOCKED);
    _ret.append(",\n");
    _ret.append("long MD_LOCK_TIME=");
    _ret.append(MD_LOCK_TIME);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.LockListStruct) {
      final itransport.LockListStruct obj = (itransport.LockListStruct)o;
      boolean res = true;
      do {
        res = this.SITE_ID == obj.SITE_ID;
        if (!res) break;
        res = this.CYCLE_TIME_LOCKED == obj.CYCLE_TIME_LOCKED;
        if (!res) break;
        res = this.CYCLE_TIME_LOCK_TIME == obj.CYCLE_TIME_LOCK_TIME;
        if (!res) break;
        res = this.SPLIT_PLAN_LOCKED == obj.SPLIT_PLAN_LOCKED;
        if (!res) break;
        res = this.SPLIT_PLAN_LOCK_TIME == obj.SPLIT_PLAN_LOCK_TIME;
        if (!res) break;
        res = this.OFFSET_PLAN_LOCKED == obj.OFFSET_PLAN_LOCKED;
        if (!res) break;
        res = this.OFFSET_PLAN_LOCK_TIME == obj.OFFSET_PLAN_LOCK_TIME;
        if (!res) break;
        res = this.LINK_PLAN_LOCKED == obj.LINK_PLAN_LOCKED;
        if (!res) break;
        res = this.LINK_PLAN_LOCK_TIME == obj.LINK_PLAN_LOCK_TIME;
        if (!res) break;
        res = this.ACTIVE_PHASE_SPLIT_LOCKED == obj.ACTIVE_PHASE_SPLIT_LOCKED;
        if (!res) break;
        res = this.ACTIVE_PHASE_SPLIT_LOCK_TIME == obj.ACTIVE_PHASE_SPLIT_LOCK_TIME;
        if (!res) break;
        res = this.MD_LOCKED == obj.MD_LOCKED;
        if (!res) break;
        res = this.MD_LOCK_TIME == obj.MD_LOCK_TIME;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
