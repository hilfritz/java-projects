package itransport.ea;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/itransportIDL_ea.idl"
 * <li> <b>IDL Name</b>      ::itransport::ea::EaEqtLinkMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/ea/EaEqtLinkMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct EaEqtLinkMappingStruct {
  ...
};
 * </pre>
 */
public final class EaEqtLinkMappingStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String EQT_ID;
  
  public int LINK_ID;

  public EaEqtLinkMappingStruct () {
    EQT_ID = "";
  }

  public EaEqtLinkMappingStruct (final java.lang.String EQT_ID, 
                                 final int LINK_ID) {
    this.EQT_ID = EQT_ID;
    this.LINK_ID = LINK_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ea.EaEqtLinkMappingStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String EQT_ID=");
    _ret.append(EQT_ID != null?'\"' + EQT_ID + '\"':null);
    _ret.append(",\n");
    _ret.append("int LINK_ID=");
    _ret.append(LINK_ID);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ea.EaEqtLinkMappingStruct) {
      final itransport.ea.EaEqtLinkMappingStruct obj = (itransport.ea.EaEqtLinkMappingStruct)o;
      boolean res = true;
      do {
        res = this.EQT_ID == obj.EQT_ID ||
         (this.EQT_ID != null && obj.EQT_ID != null && this.EQT_ID.equals(obj.EQT_ID));
        if (!res) break;
        res = this.LINK_ID == obj.LINK_ID;
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
