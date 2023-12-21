package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::VMSMsgCateStruct
 * <li> <b>Repository Id</b> IDL:itransport/VMSMsgCateStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct VMSMsgCateStruct {
  ...
};
 * </pre>
 */
public final class VMSMsgCateStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int CATEGORY_LABEL;
  
  public java.lang.String CATEGORY_NAME;

  public VMSMsgCateStruct () {
    CATEGORY_NAME = "";
  }

  public VMSMsgCateStruct (final int CATEGORY_LABEL, 
                           final java.lang.String CATEGORY_NAME) {
    this.CATEGORY_LABEL = CATEGORY_LABEL;
    this.CATEGORY_NAME = CATEGORY_NAME;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.VMSMsgCateStruct {");
    _ret.append("\n");
    _ret.append("int CATEGORY_LABEL=");
    _ret.append(CATEGORY_LABEL);
    _ret.append(",\n");
    _ret.append("java.lang.String CATEGORY_NAME=");
    _ret.append(CATEGORY_NAME != null?'\"' + CATEGORY_NAME + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.VMSMsgCateStruct) {
      final itransport.VMSMsgCateStruct obj = (itransport.VMSMsgCateStruct)o;
      boolean res = true;
      do {
        res = this.CATEGORY_LABEL == obj.CATEGORY_LABEL;
        if (!res) break;
        res = this.CATEGORY_NAME == obj.CATEGORY_NAME ||
         (this.CATEGORY_NAME != null && obj.CATEGORY_NAME != null && this.CATEGORY_NAME.equals(obj.CATEGORY_NAME));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
