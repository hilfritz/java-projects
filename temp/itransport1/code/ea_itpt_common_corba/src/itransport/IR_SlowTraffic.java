package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_SlowTraffic
 * <li> <b>Repository Id</b> IDL:itransport/IR_SlowTraffic:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_SlowTraffic {
  ...
};
 * </pre>
 */
public final class IR_SlowTraffic implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public byte TRAFFIC_STATE;
  
  public int CUMU_CONGT;

  public IR_SlowTraffic () {
  }

  public IR_SlowTraffic (final int IR_ID, 
                         final long START_TIME, 
                         final byte TRAFFIC_STATE, 
                         final int CUMU_CONGT) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.TRAFFIC_STATE = TRAFFIC_STATE;
    this.CUMU_CONGT = CUMU_CONGT;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_SlowTraffic {");
    _ret.append("\n");
    _ret.append("int IR_ID=");
    _ret.append(IR_ID);
    _ret.append(",\n");
    _ret.append("long START_TIME=");
    _ret.append(START_TIME);
    _ret.append(",\n");
    _ret.append("byte TRAFFIC_STATE=");
    _ret.append(TRAFFIC_STATE);
    _ret.append(",\n");
    _ret.append("int CUMU_CONGT=");
    _ret.append(CUMU_CONGT);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_SlowTraffic) {
      final itransport.IR_SlowTraffic obj = (itransport.IR_SlowTraffic)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.TRAFFIC_STATE == obj.TRAFFIC_STATE;
        if (!res) break;
        res = this.CUMU_CONGT == obj.CUMU_CONGT;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
