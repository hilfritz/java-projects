package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SchedulePrdPlanStruct
 * <li> <b>Repository Id</b> IDL:itransport/SchedulePrdPlanStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SchedulePrdPlanStruct {
  ...
};
 * </pre>
 */
public final class SchedulePrdPlanStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int SCHEDULE_ID;
  
  public int PP_ID;
  
  public long SCHEDULE_DATE;
  
  public short FREQUENCY_TYPE;
  
  public int FREQUENCY;

  public SchedulePrdPlanStruct () {
  }

  public SchedulePrdPlanStruct (final int SCHEDULE_ID, 
                                final int PP_ID, 
                                final long SCHEDULE_DATE, 
                                final short FREQUENCY_TYPE, 
                                final int FREQUENCY) {
    this.SCHEDULE_ID = SCHEDULE_ID;
    this.PP_ID = PP_ID;
    this.SCHEDULE_DATE = SCHEDULE_DATE;
    this.FREQUENCY_TYPE = FREQUENCY_TYPE;
    this.FREQUENCY = FREQUENCY;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SchedulePrdPlanStruct {");
    _ret.append("\n");
    _ret.append("int SCHEDULE_ID=");
    _ret.append(SCHEDULE_ID);
    _ret.append(",\n");
    _ret.append("int PP_ID=");
    _ret.append(PP_ID);
    _ret.append(",\n");
    _ret.append("long SCHEDULE_DATE=");
    _ret.append(SCHEDULE_DATE);
    _ret.append(",\n");
    _ret.append("short FREQUENCY_TYPE=");
    _ret.append(FREQUENCY_TYPE);
    _ret.append(",\n");
    _ret.append("int FREQUENCY=");
    _ret.append(FREQUENCY);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SchedulePrdPlanStruct) {
      final itransport.SchedulePrdPlanStruct obj = (itransport.SchedulePrdPlanStruct)o;
      boolean res = true;
      do {
        res = this.SCHEDULE_ID == obj.SCHEDULE_ID;
        if (!res) break;
        res = this.PP_ID == obj.PP_ID;
        if (!res) break;
        res = this.SCHEDULE_DATE == obj.SCHEDULE_DATE;
        if (!res) break;
        res = this.FREQUENCY_TYPE == obj.FREQUENCY_TYPE;
        if (!res) break;
        res = this.FREQUENCY == obj.FREQUENCY;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
