package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::ZoneStruct
 * <li> <b>Repository Id</b> IDL:itransport/ZoneStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct ZoneStruct {
  ...
};
 * </pre>
 */
public final class ZoneStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public byte ZONE_ID;
  
  public java.lang.String ZONE_DESC;

  public ZoneStruct () {
    ZONE_DESC = "";
  }

  public ZoneStruct (final byte ZONE_ID, 
                     final java.lang.String ZONE_DESC) {
    this.ZONE_ID = ZONE_ID;
    this.ZONE_DESC = ZONE_DESC;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.ZoneStruct {");
    _ret.append("\n");
    _ret.append("byte ZONE_ID=");
    _ret.append(ZONE_ID);
    _ret.append(",\n");
    _ret.append("java.lang.String ZONE_DESC=");
    _ret.append(ZONE_DESC != null?'\"' + ZONE_DESC + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.ZoneStruct) {
      final itransport.ZoneStruct obj = (itransport.ZoneStruct)o;
      boolean res = true;
      do {
        res = this.ZONE_ID == obj.ZONE_ID;
        if (!res) break;
        res = this.ZONE_DESC == obj.ZONE_DESC ||
         (this.ZONE_DESC != null && obj.ZONE_DESC != null && this.ZONE_DESC.equals(obj.ZONE_DESC));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
