package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTrafficStateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTrafficStateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTrafficStateStruct {
  ...
};
 * </pre>
 */
public final class IrTrafficStateStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short TRAFFIC_STATE_ID;
  
  public java.lang.String TRAFFIC_STATE_DESC;
  
  public short DISP_SEQ;

  public IrTrafficStateStruct () {
    TRAFFIC_STATE_DESC = "";
  }

  public IrTrafficStateStruct (final short TRAFFIC_STATE_ID, 
                               final java.lang.String TRAFFIC_STATE_DESC, 
                               final short DISP_SEQ) {
    this.TRAFFIC_STATE_ID = TRAFFIC_STATE_ID;
    this.TRAFFIC_STATE_DESC = TRAFFIC_STATE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrTrafficStateStruct {");
    _ret.append("\n");
    _ret.append("short TRAFFIC_STATE_ID=");
    _ret.append(TRAFFIC_STATE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String TRAFFIC_STATE_DESC=");
    _ret.append(TRAFFIC_STATE_DESC != null?'\"' + TRAFFIC_STATE_DESC + '\"':null);
    _ret.append(",\n");
    _ret.append("short DISP_SEQ=");
    _ret.append(DISP_SEQ);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrTrafficStateStruct) {
      final itransport.IrTrafficStateStruct obj = (itransport.IrTrafficStateStruct)o;
      boolean res = true;
      do {
        res = this.TRAFFIC_STATE_ID == obj.TRAFFIC_STATE_ID;
        if (!res) break;
        res = this.TRAFFIC_STATE_DESC == obj.TRAFFIC_STATE_DESC ||
         (this.TRAFFIC_STATE_DESC != null && obj.TRAFFIC_STATE_DESC != null && this.TRAFFIC_STATE_DESC.equals(obj.TRAFFIC_STATE_DESC));
        if (!res) break;
        res = this.DISP_SEQ == obj.DISP_SEQ;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
