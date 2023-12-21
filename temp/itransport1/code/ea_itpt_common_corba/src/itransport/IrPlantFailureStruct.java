package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrPlantFailureStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrPlantFailureStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrPlantFailureStruct {
  ...
};
 * </pre>
 */
public final class IrPlantFailureStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short Failure_TYPE_ID;
  
  public java.lang.String TYPE_DESC;

  public IrPlantFailureStruct () {
    TYPE_DESC = "";
  }

  public IrPlantFailureStruct (final short Failure_TYPE_ID, 
                               final java.lang.String TYPE_DESC) {
    this.Failure_TYPE_ID = Failure_TYPE_ID;
    this.TYPE_DESC = TYPE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrPlantFailureStruct {");
    _ret.append("\n");
    _ret.append("short Failure_TYPE_ID=");
    _ret.append(Failure_TYPE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String TYPE_DESC=");
    _ret.append(TYPE_DESC != null?'\"' + TYPE_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IrPlantFailureStruct) {
      final itransport.IrPlantFailureStruct obj = (itransport.IrPlantFailureStruct)o;
      boolean res = true;
      do {
        res = this.Failure_TYPE_ID == obj.Failure_TYPE_ID;
        if (!res) break;
        res = this.TYPE_DESC == obj.TYPE_DESC ||
         (this.TYPE_DESC != null && obj.TYPE_DESC != null && this.TYPE_DESC.equals(obj.TYPE_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
