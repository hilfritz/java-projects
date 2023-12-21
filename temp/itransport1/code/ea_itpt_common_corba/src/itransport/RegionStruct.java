package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::RegionStruct
 * <li> <b>Repository Id</b> IDL:itransport/RegionStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct RegionStruct {
  ...
};
 * </pre>
 */
public final class RegionStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public int SITE_ID;
  
  public short SS_NO;
  
  public java.lang.String REGION_NAME;

  public RegionStruct () {
    REGION_NAME = "";
  }

  public RegionStruct (final int SITE_ID, 
                       final short SS_NO, 
                       final java.lang.String REGION_NAME) {
    this.SITE_ID = SITE_ID;
    this.SS_NO = SS_NO;
    this.REGION_NAME = REGION_NAME;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.RegionStruct {");
    _ret.append("\n");
    _ret.append("int SITE_ID=");
    _ret.append(SITE_ID);
    _ret.append(",\n");
    _ret.append("short SS_NO=");
    _ret.append(SS_NO);
    _ret.append(",\n");
    _ret.append("java.lang.String REGION_NAME=");
    _ret.append(REGION_NAME != null?'\"' + REGION_NAME + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.RegionStruct) {
      final itransport.RegionStruct obj = (itransport.RegionStruct)o;
      boolean res = true;
      do {
        res = this.SITE_ID == obj.SITE_ID;
        if (!res) break;
        res = this.SS_NO == obj.SS_NO;
        if (!res) break;
        res = this.REGION_NAME == obj.REGION_NAME ||
         (this.REGION_NAME != null && obj.REGION_NAME != null && this.REGION_NAME.equals(obj.REGION_NAME));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
