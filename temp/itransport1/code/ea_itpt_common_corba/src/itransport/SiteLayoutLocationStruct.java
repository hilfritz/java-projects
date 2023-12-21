package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutLocationStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutLocationStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutLocationStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutLocationStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public java.lang.String suburb;
  
  public java.lang.String division;
  
  public java.lang.String mapRef;

  public SiteLayoutLocationStruct () {
    suburb = "";
    division = "";
    mapRef = "";
  }

  public SiteLayoutLocationStruct (final java.lang.String suburb, 
                                   final java.lang.String division, 
                                   final java.lang.String mapRef) {
    this.suburb = suburb;
    this.division = division;
    this.mapRef = mapRef;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutLocationStruct {");
    _ret.append("\n");
    _ret.append("java.lang.String suburb=");
    _ret.append(suburb != null?'\"' + suburb + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String division=");
    _ret.append(division != null?'\"' + division + '\"':null);
    _ret.append(",\n");
    _ret.append("java.lang.String mapRef=");
    _ret.append(mapRef != null?'\"' + mapRef + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteLayoutLocationStruct) {
      final itransport.SiteLayoutLocationStruct obj = (itransport.SiteLayoutLocationStruct)o;
      boolean res = true;
      do {
        res = this.suburb == obj.suburb ||
         (this.suburb != null && obj.suburb != null && this.suburb.equals(obj.suburb));
        if (!res) break;
        res = this.division == obj.division ||
         (this.division != null && obj.division != null && this.division.equals(obj.division));
        if (!res) break;
        res = this.mapRef == obj.mapRef ||
         (this.mapRef != null && obj.mapRef != null && this.mapRef.equals(obj.mapRef));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
