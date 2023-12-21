package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrRoadStateStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrRoadStateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrRoadStateStruct {
  ...
};
 * </pre>
 */
public final class IrRoadStateStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short ROAD_STATE_ID;
  
  public java.lang.String ROAD_STATE_DESC;
  
  public short DISP_SEQ;

  public IrRoadStateStruct () {
    ROAD_STATE_DESC = "";
  }

  public IrRoadStateStruct (final short ROAD_STATE_ID, 
                            final java.lang.String ROAD_STATE_DESC, 
                            final short DISP_SEQ) {
    this.ROAD_STATE_ID = ROAD_STATE_ID;
    this.ROAD_STATE_DESC = ROAD_STATE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrRoadStateStruct {");
    _ret.append("\n");
    _ret.append("short ROAD_STATE_ID=");
    _ret.append(ROAD_STATE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String ROAD_STATE_DESC=");
    _ret.append(ROAD_STATE_DESC != null?'\"' + ROAD_STATE_DESC + '\"':null);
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

    if (o instanceof itransport.IrRoadStateStruct) {
      final itransport.IrRoadStateStruct obj = (itransport.IrRoadStateStruct)o;
      boolean res = true;
      do {
        res = this.ROAD_STATE_ID == obj.ROAD_STATE_ID;
        if (!res) break;
        res = this.ROAD_STATE_DESC == obj.ROAD_STATE_DESC ||
         (this.ROAD_STATE_DESC != null && obj.ROAD_STATE_DESC != null && this.ROAD_STATE_DESC.equals(obj.ROAD_STATE_DESC));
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
