package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IrTypeStruct
 * <li> <b>Repository Id</b> IDL:itransport/IrTypeStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IrTypeStruct {
  ...
};
 * </pre>
 */
public final class IrTypeStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short TYPE_ID;
  
  public java.lang.String TYPE_DESC;

  public IrTypeStruct () {
    TYPE_DESC = "";
  }

  public IrTypeStruct (final short TYPE_ID, 
                       final java.lang.String TYPE_DESC) {
    this.TYPE_ID = TYPE_ID;
    this.TYPE_DESC = TYPE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IrTypeStruct {");
    _ret.append("\n");
    _ret.append("short TYPE_ID=");
    _ret.append(TYPE_ID);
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

    if (o instanceof itransport.IrTypeStruct) {
      final itransport.IrTypeStruct obj = (itransport.IrTypeStruct)o;
      boolean res = true;
      do {
        res = this.TYPE_ID == obj.TYPE_ID;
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
