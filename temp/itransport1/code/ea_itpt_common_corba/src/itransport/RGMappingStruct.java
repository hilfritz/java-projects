package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RGMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/RGMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RGMappingStruct {
  ...
};
 * </pre>
 */
public final class RGMappingStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String RECIPIENT_NAME;
  
  public java.lang.String GROUP_ID;

  public RGMappingStruct () {
    RECIPIENT_NAME = "";
    GROUP_ID = "";
  }

  public RGMappingStruct (final java.lang.String RECIPIENT_NAME, 
                          final java.lang.String GROUP_ID) {
    this.RECIPIENT_NAME = RECIPIENT_NAME;
    this.GROUP_ID = GROUP_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RGMappingStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String RECIPIENT_NAME=");
    _ret.append(RECIPIENT_NAME != null?'\"' + RECIPIENT_NAME + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String GROUP_ID=");
    _ret.append(GROUP_ID != null?'\"' + GROUP_ID + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RGMappingStruct) {
      final itransport.RGMappingStruct obj = (itransport.RGMappingStruct)o;
      boolean res = true;
      do {
        res = this.RECIPIENT_NAME == obj.RECIPIENT_NAME ||
         (this.RECIPIENT_NAME != null && obj.RECIPIENT_NAME != null && this.RECIPIENT_NAME.equals(obj.RECIPIENT_NAME));
        if (!res) break;
        res = this.GROUP_ID == obj.GROUP_ID ||
         (this.GROUP_ID != null && obj.GROUP_ID != null && this.GROUP_ID.equals(obj.GROUP_ID));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
