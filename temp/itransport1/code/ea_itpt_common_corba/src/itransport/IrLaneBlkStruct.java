package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrLaneBlkStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrLaneBlkStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrLaneBlkStruct {
  ...
};
 * </pre>
 */
public final class IrLaneBlkStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short LANE_BLOCKAGE_ID;
  
  public java.lang.String LANE_BLOCKAGE_DESC;

  public IrLaneBlkStruct () {
    LANE_BLOCKAGE_DESC = "";
  }

  public IrLaneBlkStruct (final short LANE_BLOCKAGE_ID, 
                          final java.lang.String LANE_BLOCKAGE_DESC) {
    this.LANE_BLOCKAGE_ID = LANE_BLOCKAGE_ID;
    this.LANE_BLOCKAGE_DESC = LANE_BLOCKAGE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrLaneBlkStruct {");
    _ret.append("\n");
    _ret.append("short LANE_BLOCKAGE_ID=");
    _ret.append(LANE_BLOCKAGE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String LANE_BLOCKAGE_DESC=");
    _ret.append(LANE_BLOCKAGE_DESC != null?'\"' + LANE_BLOCKAGE_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrLaneBlkStruct) {
      final itransport.IrLaneBlkStruct obj = (itransport.IrLaneBlkStruct)o;
      boolean res = true;
      do {
        res = this.LANE_BLOCKAGE_ID == obj.LANE_BLOCKAGE_ID;
        if (!res) break;
        res = this.LANE_BLOCKAGE_DESC == obj.LANE_BLOCKAGE_DESC ||
         (this.LANE_BLOCKAGE_DESC != null && obj.LANE_BLOCKAGE_DESC != null && this.LANE_BLOCKAGE_DESC.equals(obj.LANE_BLOCKAGE_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
