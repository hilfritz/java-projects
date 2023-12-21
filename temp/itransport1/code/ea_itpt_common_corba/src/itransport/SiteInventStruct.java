package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteInventStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteInventStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteInventStruct {
  ...
};
 * </pre>
 */
public final class SiteInventStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short siteId;
  
  public java.lang.String mapRef;
  
  public java.lang.String lineId;
  
  public java.lang.String controllerType;

  public SiteInventStruct () {
    mapRef = "";
    lineId = "";
    controllerType = "";
  }

  public SiteInventStruct (final short siteId, 
                           final java.lang.String mapRef, 
                           final java.lang.String lineId, 
                           final java.lang.String controllerType) {
    this.siteId = siteId;
    this.mapRef = mapRef;
    this.lineId = lineId;
    this.controllerType = controllerType;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteInventStruct {");
    _ret.append("\n");
    _ret.append("short siteId=");
    _ret.append(siteId);
    _ret.append(",\n");
    _ret.append("java.lang.String mapRef=");
    _ret.append(mapRef != null?'\"' + mapRef + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String lineId=");
    _ret.append(lineId != null?'\"' + lineId + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String controllerType=");
    _ret.append(controllerType != null?'\"' + controllerType + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteInventStruct) {
      final itransport.SiteInventStruct obj = (itransport.SiteInventStruct)o;
      boolean res = true;
      do {
        res = this.siteId == obj.siteId;
        if (!res) break;
        res = this.mapRef == obj.mapRef ||
         (this.mapRef != null && obj.mapRef != null && this.mapRef.equals(obj.mapRef));
        if (!res) break;
        res = this.lineId == obj.lineId ||
         (this.lineId != null && obj.lineId != null && this.lineId.equals(obj.lineId));
        if (!res) break;
        res = this.controllerType == obj.controllerType ||
         (this.controllerType != null && obj.controllerType != null && this.controllerType.equals(obj.controllerType));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
