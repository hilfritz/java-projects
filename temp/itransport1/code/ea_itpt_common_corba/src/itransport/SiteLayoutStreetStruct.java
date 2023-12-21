package itransport;

/**
 * <ul>
 * <li> <b>IDL Source</b>    "/usr/local/itransport/idl/oi_glide_data.idl"
 * <li> <b>IDL Name</b>      ::itransport::SiteLayoutStreetStruct
 * <li> <b>Repository Id</b> IDL:itransport/SiteLayoutStreetStruct:1.0
 * </ul>
 * <b>IDL definition:</b>
 * <pre>
 * struct SiteLayoutStreetStruct {
  ...
};
 * </pre>
 */
public final class SiteLayoutStreetStruct implements org.omg.CORBA.portable.IDLEntity {
  
  public short index;
  
  public java.lang.String streetName;

  public SiteLayoutStreetStruct () {
    streetName = "";
  }

  public SiteLayoutStreetStruct (final short index, 
                                 final java.lang.String streetName) {
    this.index = index;
    this.streetName = streetName;
  }

  public java.lang.String toString() {
    final java.lang.StringBuffer _ret = new java.lang.StringBuffer("struct itransport.SiteLayoutStreetStruct {");
    _ret.append("\n");
    _ret.append("short index=");
    _ret.append(index);
    _ret.append(",\n");
    _ret.append("java.lang.String streetName=");
    _ret.append(streetName != null?'\"' + streetName + '\"':null);
    _ret.append("\n");
    _ret.append("}");
    return _ret.toString();
  }

  public boolean equals (java.lang.Object o) {
    if (this == o) return true;
    if (o == null) return false;

    if (o instanceof itransport.SiteLayoutStreetStruct) {
      final itransport.SiteLayoutStreetStruct obj = (itransport.SiteLayoutStreetStruct)o;
      boolean res = true;
      do {
        res = this.index == obj.index;
        if (!res) break;
        res = this.streetName == obj.streetName ||
         (this.streetName != null && obj.streetName != null && this.streetName.equals(obj.streetName));
      } while (false);
      return res;
    }
    else {
      return false;
    }
  }
}
