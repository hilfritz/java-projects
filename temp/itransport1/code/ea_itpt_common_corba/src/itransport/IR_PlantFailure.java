package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_emas_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IR_PlantFailure
 * <li> <b>Repository Id</b> IDL:itransport/IR_PlantFailure:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IR_PlantFailure {
  ...
};
 * </pre>
 */
public final class IR_PlantFailure implements org.omg.CORBA.portable.IDLEntity {
  
  public int IR_ID;
  
  public long START_TIME;
  
  public short failure_type;

  public IR_PlantFailure () {
  }

  public IR_PlantFailure (final int IR_ID, 
                          final long START_TIME, 
                          final short failure_type) {
    this.IR_ID = IR_ID;
    this.START_TIME = START_TIME;
    this.failure_type = failure_type;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IR_PlantFailure {");
    _ret.append("\n");
    _ret.append("int IR_ID=");
    _ret.append(IR_ID);
    _ret.append(",\n");
    _ret.append("long START_TIME=");
    _ret.append(START_TIME);
    _ret.append(",\n");
    _ret.append("short failure_type=");
    _ret.append(failure_type);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IR_PlantFailure) {
      final itransport.IR_PlantFailure obj = (itransport.IR_PlantFailure)o;
      boolean res = true;
      do {
        res = this.IR_ID == obj.IR_ID;
        if (!res) break;
        res = this.START_TIME == obj.START_TIME;
        if (!res) break;
        res = this.failure_type == obj.failure_type;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
