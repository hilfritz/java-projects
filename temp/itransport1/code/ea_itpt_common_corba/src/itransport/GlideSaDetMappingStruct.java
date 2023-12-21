package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_iw_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::GlideSaDetMappingStruct
 * <li> <b>Repository Id</b> IDL:itransport/GlideSaDetMappingStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct GlideSaDetMappingStruct {
  ...
};
 * </pre>
 */
public final class GlideSaDetMappingStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String REGION;
  
  public int SITE_ID;
  
  public short DET_ID;
  
  public short SA;
  
  public int LINK_ID;

  public GlideSaDetMappingStruct () {
    REGION = "";
  }

  public GlideSaDetMappingStruct (final java.lang.String REGION, 
                                  final int SITE_ID, 
                                  final short DET_ID, 
                                  final short SA, 
                                  final int LINK_ID) {
    this.REGION = REGION;
    this.SITE_ID = SITE_ID;
    this.DET_ID = DET_ID;
    this.SA = SA;
    this.LINK_ID = LINK_ID;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.GlideSaDetMappingStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String REGION=");
    _ret.append(REGION != null?'\"' + REGION + '\"':null);
    _ret.append(",\n");
    _ret.append("int SITE_ID=");
    _ret.append(SITE_ID);
    _ret.append(",\n");
    _ret.append("short DET_ID=");
    _ret.append(DET_ID);
    _ret.append(",\n");
    _ret.append("short SA=");
    _ret.append(SA);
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

    if (o instanceof itransport.GlideSaDetMappingStruct) {
      final itransport.GlideSaDetMappingStruct obj = (itransport.GlideSaDetMappingStruct)o;
      boolean res = true;
      do {
        res = this.REGION == obj.REGION ||
         (this.REGION != null && obj.REGION != null && this.REGION.equals(obj.REGION));
        if (!res) break;
        res = this.SITE_ID == obj.SITE_ID;
        if (!res) break;
        res = this.DET_ID == obj.DET_ID;
        if (!res) break;
        res = this.SA == obj.SA;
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
