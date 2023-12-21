package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrObstacleTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrObstacleTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrObstacleTypeStruct {
  ...
};
 * </pre>
 */
public final class IrObstacleTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short OBSTACLE_TYPE_ID;
  
  public java.lang.String OBSTACLE_TYPE_DESC;
  
  public short DISP_SEQ;

  public IrObstacleTypeStruct () {
    OBSTACLE_TYPE_DESC = "";
  }

  public IrObstacleTypeStruct (final short OBSTACLE_TYPE_ID, 
                               final java.lang.String OBSTACLE_TYPE_DESC, 
                               final short DISP_SEQ) {
    this.OBSTACLE_TYPE_ID = OBSTACLE_TYPE_ID;
    this.OBSTACLE_TYPE_DESC = OBSTACLE_TYPE_DESC;
    this.DISP_SEQ = DISP_SEQ;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrObstacleTypeStruct {");
    _ret.append("\n");
    _ret.append("short OBSTACLE_TYPE_ID=");
    _ret.append(OBSTACLE_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String OBSTACLE_TYPE_DESC=");
    _ret.append(OBSTACLE_TYPE_DESC != null?'\"' + OBSTACLE_TYPE_DESC + '\"':null);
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

    if (o instanceof itransport.IrObstacleTypeStruct) {
      final itransport.IrObstacleTypeStruct obj = (itransport.IrObstacleTypeStruct)o;
      boolean res = true;
      do {
        res = this.OBSTACLE_TYPE_ID == obj.OBSTACLE_TYPE_ID;
        if (!res) break;
        res = this.OBSTACLE_TYPE_DESC == obj.OBSTACLE_TYPE_DESC ||
         (this.OBSTACLE_TYPE_DESC != null && obj.OBSTACLE_TYPE_DESC != null && this.OBSTACLE_TYPE_DESC.equals(obj.OBSTACLE_TYPE_DESC));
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
