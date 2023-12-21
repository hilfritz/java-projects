package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::IWFuncConfigStruct
 * <li> <b>Repository Id</b> IDL:itransport/IWFuncConfigStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct IWFuncConfigStruct {
  ...
};
 * </pre>
 */
public final class IWFuncConfigStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String FUNC_ID;
  
  public java.lang.String FUNC_DESC;

  public IWFuncConfigStruct () {
    FUNC_ID = "";
    FUNC_DESC = "";
  }

  public IWFuncConfigStruct (final java.lang.String FUNC_ID, 
                             final java.lang.String FUNC_DESC) {
    this.FUNC_ID = FUNC_ID;
    this.FUNC_DESC = FUNC_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.IWFuncConfigStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String FUNC_ID=");
    _ret.append(FUNC_ID != null?'\"' + FUNC_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String FUNC_DESC=");
    _ret.append(FUNC_DESC != null?'\"' + FUNC_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.IWFuncConfigStruct) {
      final itransport.IWFuncConfigStruct obj = (itransport.IWFuncConfigStruct)o;
      boolean res = true;
      do {
        res = this.FUNC_ID == obj.FUNC_ID ||
         (this.FUNC_ID != null && obj.FUNC_ID != null && this.FUNC_ID.equals(obj.FUNC_ID));
        if (!res) break;
        res = this.FUNC_DESC == obj.FUNC_DESC ||
         (this.FUNC_DESC != null && obj.FUNC_DESC != null && this.FUNC_DESC.equals(obj.FUNC_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
